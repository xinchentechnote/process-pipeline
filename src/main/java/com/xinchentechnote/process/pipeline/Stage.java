package com.xinchentechnote.process.pipeline;

public enum Stage {
    PROCESSABLE,// ready to be processed
    PENDING,// should be pending for PROCESSABLE
    PROCESSING, // currently being processed
    FINISHED,// processing finished
    FAILED // processing failed
}

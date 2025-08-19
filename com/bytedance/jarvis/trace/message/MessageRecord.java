package com.bytedance.jarvis.trace.message;

/* loaded from: classes21.dex */
public class MessageRecord {
    public long actualStartMs;
    public long durationMs;
    public long expectedStartMs;
    public int hasSyncBarrier;
    public long id;
    public String javaCallback;
    public String javaHandler = "unknown";
    public long nativeHandlerPtr;
    public long senderStackIndex;
    public int type;
    public int what;

    public long getActualStartMs() {
        return this.actualStartMs;
    }

    public long getDurationMs() {
        return this.durationMs;
    }

    public long getExpectedStartMs() {
        return this.expectedStartMs;
    }

    public int getHasSyncBarrier() {
        return this.hasSyncBarrier;
    }

    public long getId() {
        return this.id;
    }

    public String getJavaCallback() {
        return this.javaCallback;
    }

    public String getJavaHandler() {
        return this.javaHandler;
    }

    public long getNativeHandlerPtr() {
        return this.nativeHandlerPtr;
    }

    public long getSenderStackIndex() {
        return this.senderStackIndex;
    }

    public int getType() {
        return this.type;
    }

    public int getWhat() {
        return this.what;
    }

    public boolean isIdleHandler() {
        if (this.type == 5) {
            return true;
        }
        return false;
    }

    public boolean isJavaMessage() {
        int i = this.type;
        if (i == 1 || i == 2) {
            return true;
        }
        return false;
    }

    public boolean isNativeMessage() {
        int i = this.type;
        if (i != 3 && i != 4) {
            return false;
        }
        return true;
    }

    public void updateJavaExtra(String str, String str2, int i, long j) {
        if (str != null) {
            this.javaHandler = str;
        }
        this.javaCallback = str2;
        this.hasSyncBarrier = i;
        this.senderStackIndex = j;
    }

    public static MessageRecord make(int i, long j, long j2, int i2, long j3, long j4, long j5) {
        MessageRecord messageRecord = new MessageRecord();
        messageRecord.type = i;
        messageRecord.id = j;
        messageRecord.nativeHandlerPtr = j2;
        messageRecord.what = i2;
        messageRecord.durationMs = j3;
        messageRecord.expectedStartMs = j4;
        messageRecord.actualStartMs = j5;
        if (i == 1 || i == 2 || i == 5) {
            MessageMonitor.completeJavaMessage(messageRecord);
        }
        return messageRecord;
    }
}

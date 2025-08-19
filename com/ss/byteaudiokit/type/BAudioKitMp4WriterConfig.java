package com.ss.byteaudiokit.type;

/* loaded from: classes49.dex */
public class BAudioKitMp4WriterConfig {
    public String filePath = "";
    public boolean isRealtimeRecording;
    public int mdatOffset;
    public int offset;
    public int startTimeOffsetMs;
    public boolean use32BitOffset;
    public boolean use4ByteNalLength;

    public String getFilePath() {
        return this.filePath;
    }

    public boolean getIsRealtimeRecording() {
        return this.isRealtimeRecording;
    }

    public int getMdatOffset() {
        return this.mdatOffset;
    }

    public int getOffset() {
        return this.offset;
    }

    public int getStartTimeOffsetMs() {
        return this.startTimeOffsetMs;
    }

    public boolean getUse32BitOffset() {
        return this.use32BitOffset;
    }

    public boolean getUse4ByteNalLength() {
        return this.use4ByteNalLength;
    }
}

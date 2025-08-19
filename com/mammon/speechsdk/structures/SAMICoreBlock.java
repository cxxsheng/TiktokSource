package com.mammon.speechsdk.structures;

import com.mammon.speechsdk.enums.SAMICoreDataType;

/* loaded from: classes20.dex */
public class SAMICoreBlock {
    public Object[] audioData;
    public SAMICoreDataType dataType;
    public int numberAudioData = 1;
    public Object userContext;

    public int getDataType() {
        return this.dataType.getValue();
    }

    public void setDataType(int i) {
        this.dataType = SAMICoreDataType.fromInt(i);
    }
}

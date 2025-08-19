package com.bytedance.timon.log.codec_v2;

import X.C1250410iXE;
import X.C1296300jjF;
import X.C1296360jjL;

/* loaded from: classes21.dex */
public final class AppModeUpdate implements TagBody {
    public static final C1296360jjL Companion = new Object() { // from class: X.0jjL
    };
    public final byte appMode;
    public final int timestamp;

    public final byte getAppMode() {
        return this.appMode;
    }

    @Override // com.bytedance.timon.log.codec_v2.TagBody
    public Tag getTag() {
        return Tag.AppModeChange;
    }

    public final int getTimestamp() {
        return this.timestamp;
    }

    @Override // com.bytedance.timon.log.codec_v2.TagBody
    public int length() {
        return C1250410iXE.LIZ(this);
    }

    @Override // com.bytedance.timon.log.codec_v2.TagBody
    public void pack(C1296300jjF c1296300jjF) {
        c1296300jjF.LJI(this.timestamp);
        c1296300jjF.LJ(this.appMode);
    }

    public AppModeUpdate(int i, byte b) {
        this.timestamp = i;
        this.appMode = b;
    }
}

package com.bytedance.timon.log.codec_v2;

import X.C1250410iXE;
import X.C1296300jjF;
import X.C1296350jjK;

/* loaded from: classes21.dex */
public final class AppLaunch implements TagBody {
    public static final C1296350jjK Companion = new Object() { // from class: X.0jjK
    };
    public final long startTime;

    public final long getStartTime() {
        return this.startTime;
    }

    @Override // com.bytedance.timon.log.codec_v2.TagBody
    public Tag getTag() {
        return Tag.AppLaunch;
    }

    @Override // com.bytedance.timon.log.codec_v2.TagBody
    public int length() {
        return C1250410iXE.LIZ(this);
    }

    public AppLaunch(long j) {
        this.startTime = j;
    }

    @Override // com.bytedance.timon.log.codec_v2.TagBody
    public void pack(C1296300jjF c1296300jjF) {
        c1296300jjF.LJIIIIZZ(this.startTime);
    }
}

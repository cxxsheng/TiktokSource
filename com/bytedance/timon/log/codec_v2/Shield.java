package com.bytedance.timon.log.codec_v2;

import X.C1250410iXE;
import X.C1296300jjF;
import X.C1296410jjQ;

/* loaded from: classes21.dex */
public final class Shield implements TagBody {
    public static final C1296410jjQ Companion = new Object() { // from class: X.0jjQ
    };
    public final int apiId;
    public final int count;
    public final boolean isDowngrade;
    public final int timestamp;

    public final int getApiId() {
        return this.apiId;
    }

    public final int getCount() {
        return this.count;
    }

    @Override // com.bytedance.timon.log.codec_v2.TagBody
    public Tag getTag() {
        return Tag.Shield;
    }

    public final int getTimestamp() {
        return this.timestamp;
    }

    public final boolean isDowngrade() {
        return this.isDowngrade;
    }

    @Override // com.bytedance.timon.log.codec_v2.TagBody
    public int length() {
        return C1250410iXE.LIZ(this);
    }

    @Override // com.bytedance.timon.log.codec_v2.TagBody
    public void pack(C1296300jjF c1296300jjF) {
        c1296300jjF.LJI(this.timestamp);
        c1296300jjF.LJI(this.apiId);
        c1296300jjF.LJI(this.count);
        c1296300jjF.LIZLLL(this.isDowngrade);
    }

    public Shield(int i, int i2, int i3, boolean z) {
        this.timestamp = i;
        this.apiId = i2;
        this.count = i3;
        this.isDowngrade = z;
    }
}

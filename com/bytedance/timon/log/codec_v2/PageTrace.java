package com.bytedance.timon.log.codec_v2;

import X.C1250410iXE;
import X.C1296300jjF;
import X.C1296380jjN;

/* loaded from: classes21.dex */
public final class PageTrace implements TagBody {
    public static final C1296380jjN Companion = new Object() { // from class: X.0jjN
    };
    public final Lifecycle lifecycle;
    public final String pageName;
    public final int timestamp;

    public enum Lifecycle {
        unknown,
        onStart,
        onResume,
        onStop
    }

    public final Lifecycle getLifecycle() {
        return this.lifecycle;
    }

    public final String getPageName() {
        return this.pageName;
    }

    @Override // com.bytedance.timon.log.codec_v2.TagBody
    public Tag getTag() {
        return Tag.Page;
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
        c1296300jjF.LJIIIZ(this.pageName);
        c1296300jjF.LJ((byte) this.lifecycle.ordinal());
    }

    public PageTrace(int i, String str, Lifecycle lifecycle) {
        this.timestamp = i;
        this.pageName = str;
        this.lifecycle = lifecycle;
    }
}

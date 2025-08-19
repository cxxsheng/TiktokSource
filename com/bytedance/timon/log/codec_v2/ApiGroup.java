package com.bytedance.timon.log.codec_v2;

import X.C1250410iXE;
import X.C1296300jjF;
import X.C1296340jjJ;

/* loaded from: classes21.dex */
public final class ApiGroup implements TagBody {
    public static final C1296340jjJ Companion = new Object() { // from class: X.0jjJ
    };
    public final TagBody body;
    public final int count;

    public final TagBody getBody() {
        return this.body;
    }

    public final int getCount() {
        return this.count;
    }

    @Override // com.bytedance.timon.log.codec_v2.TagBody
    public Tag getTag() {
        return Tag.ApiGroup;
    }

    @Override // com.bytedance.timon.log.codec_v2.TagBody
    public int length() {
        return C1250410iXE.LIZ(this);
    }

    @Override // com.bytedance.timon.log.codec_v2.TagBody
    public void pack(C1296300jjF c1296300jjF) {
        c1296300jjF.LJI(this.count);
        this.body.pack(c1296300jjF);
    }

    public ApiGroup(int i, TagBody tagBody) {
        this.count = i;
        this.body = tagBody;
    }
}

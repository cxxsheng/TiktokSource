package com.bytedance.timon.log.codec_v2;

import X.C1250410iXE;
import X.C1296300jjF;
import X.C1296370jjM;

/* loaded from: classes21.dex */
public final class AppPermission implements TagBody {
    public static final C1296370jjM Companion = new Object() { // from class: X.0jjM
    };
    public final String permission;
    public final String[] scene;
    public final byte[] values;

    public final String getPermission() {
        return this.permission;
    }

    public final String[] getScene() {
        return this.scene;
    }

    @Override // com.bytedance.timon.log.codec_v2.TagBody
    public Tag getTag() {
        return Tag.AppPermission;
    }

    public final byte[] getValues() {
        return this.values;
    }

    @Override // com.bytedance.timon.log.codec_v2.TagBody
    public int length() {
        return C1250410iXE.LIZ(this);
    }

    @Override // com.bytedance.timon.log.codec_v2.TagBody
    public void pack(C1296300jjF c1296300jjF) {
        c1296300jjF.LJIIIZ(this.permission);
        c1296300jjF.LJIIJ(this.scene);
        c1296300jjF.LJFF(this.values);
    }

    public AppPermission(String str, String[] strArr, byte[] bArr) {
        this.permission = str;
        this.scene = strArr;
        this.values = bArr;
    }
}

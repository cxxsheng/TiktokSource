package com.bytedance.timon.log.codec_v2;

import X.C1250410iXE;
import X.C1296300jjF;
import X.C1296390jjO;

/* loaded from: classes21.dex */
public final class PermissionChange implements TagBody {
    public static final C1296390jjO Companion = new Object() { // from class: X.0jjO
    };
    public final boolean granted;
    public final String permission;
    public final String scene;
    public final Type type;

    public enum Type {
        unknown,
        system,
        app
    }

    public final boolean getGranted() {
        return this.granted;
    }

    public final String getPermission() {
        return this.permission;
    }

    public final String getScene() {
        return this.scene;
    }

    @Override // com.bytedance.timon.log.codec_v2.TagBody
    public Tag getTag() {
        return Tag.PermissionChange;
    }

    public final Type getType() {
        return this.type;
    }

    @Override // com.bytedance.timon.log.codec_v2.TagBody
    public int length() {
        return C1250410iXE.LIZ(this);
    }

    @Override // com.bytedance.timon.log.codec_v2.TagBody
    public void pack(C1296300jjF c1296300jjF) {
        c1296300jjF.LJIIIZ(this.permission);
        c1296300jjF.LIZLLL(this.granted);
        c1296300jjF.LJ((byte) this.type.ordinal());
        c1296300jjF.LJIIIZ(this.scene);
    }

    public PermissionChange(String str, boolean z, Type type, String str2) {
        this.permission = str;
        this.granted = z;
        this.type = type;
        this.scene = str2;
    }
}

package com.bytedance.codecx.video;

/* loaded from: classes43.dex */
public class CodecXVideoCodecDesc {
    public final CodecXVideoCodecProfile profile;
    public final CodecXVideoCodecStandard standard;

    public CodecXVideoCodecProfile getProfile() {
        return this.profile;
    }

    public CodecXVideoCodecStandard getStandard() {
        return this.standard;
    }

    public int GetProfileInt() {
        return this.profile.toInt();
    }

    public int GetStandardInt() {
        return this.standard.toInt();
    }

    public String getName() {
        return this.standard.mimeType();
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CodecXVideoCodecDesc)) {
            return false;
        }
        CodecXVideoCodecDesc codecXVideoCodecDesc = (CodecXVideoCodecDesc) obj;
        if (this.standard != codecXVideoCodecDesc.standard || this.profile != codecXVideoCodecDesc.profile) {
            return false;
        }
        return true;
    }

    public CodecXVideoCodecDesc(CodecXVideoCodecStandard codecXVideoCodecStandard, CodecXVideoCodecProfile codecXVideoCodecProfile) {
        this.standard = codecXVideoCodecStandard;
        this.profile = codecXVideoCodecProfile;
    }

    public CodecXVideoCodecDesc(int i, int i2) {
        this.standard = CodecXVideoCodecStandard.fromValue(i);
        this.profile = CodecXVideoCodecProfile.fromValue(i2);
    }
}

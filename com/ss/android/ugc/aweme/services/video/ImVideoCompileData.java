package com.ss.android.ugc.aweme.services.video;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.VEUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ImVideoCompileData {
    public VECallInfo errorInfo;
    public VECallInfo hwFailedInfo;
    public VEUtils.VEVideoFileInfo originFileInfo;
    public VEUtils.VEVideoFileInfo outputFileInfo;
    public VECallInfo remuxInfo;

    public static final class VECallInfo {
        public int ext;
        public float f;
        public String msg;
        public int type;

        public final VECallInfo copy(int i, int i2, float f, String str) {
            return new VECallInfo(i, i2, f, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VECallInfo)) {
                return false;
            }
            VECallInfo vECallInfo = (VECallInfo) obj;
            return this.type == vECallInfo.type && this.ext == vECallInfo.ext && Float.compare(this.f, vECallInfo.f) == 0 && Intrinsics.areEqual(this.msg, vECallInfo.msg);
        }

        public int hashCode() {
            int iFloatToIntBits = ((((this.type * 31) + this.ext) * 31) + Float.floatToIntBits(this.f)) * 31;
            String str = this.msg;
            return iFloatToIntBits + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VECallInfo(type=");
            sb.append(this.type);
            sb.append(", ext=");
            sb.append(this.ext);
            sb.append(", f=");
            sb.append(this.f);
            sb.append(", msg=");
            sb.append(this.msg);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final int getExt() {
            return this.ext;
        }

        public final float getF() {
            return this.f;
        }

        public final String getMsg() {
            return this.msg;
        }

        public final int getType() {
            return this.type;
        }

        public final void setExt(int i) {
            this.ext = i;
        }

        public final void setF(float f) {
            this.f = f;
        }

        public final void setMsg(String str) {
            this.msg = str;
        }

        public final void setType(int i) {
            this.type = i;
        }

        public VECallInfo(int i, int i2, float f, String str) {
            this.type = i;
            this.ext = i2;
            this.f = f;
            this.msg = str;
        }
    }

    public final VECallInfo getErrorInfo() {
        return this.errorInfo;
    }

    public final VECallInfo getHwFailedInfo() {
        return this.hwFailedInfo;
    }

    public final VEUtils.VEVideoFileInfo getOriginFileInfo() {
        return this.originFileInfo;
    }

    public final VEUtils.VEVideoFileInfo getOutputFileInfo() {
        return this.outputFileInfo;
    }

    public final VECallInfo getRemuxInfo() {
        return this.remuxInfo;
    }

    public final void setErrorInfo(VECallInfo vECallInfo) {
        this.errorInfo = vECallInfo;
    }

    public final void setHwFailedInfo(VECallInfo vECallInfo) {
        this.hwFailedInfo = vECallInfo;
    }

    public final void setOriginFileInfo(VEUtils.VEVideoFileInfo vEVideoFileInfo) {
        this.originFileInfo = vEVideoFileInfo;
    }

    public final void setOutputFileInfo(VEUtils.VEVideoFileInfo vEVideoFileInfo) {
        this.outputFileInfo = vEVideoFileInfo;
    }

    public final void setRemuxInfo(VECallInfo vECallInfo) {
        this.remuxInfo = vECallInfo;
    }
}

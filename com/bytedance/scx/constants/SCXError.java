package com.bytedance.scx.constants;

import X.C19761212Df;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scx.constants.SCXError;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class SCXError implements Parcelable {
    public final boolean engineResult;
    public final int errCode;
    public final String errMsg;
    public final String extraData;
    public final Integer subErrCode;
    public static final C19761212Df Companion = new C19761212Df();
    public static final SCXError ErrCreateEngineInitBefore = new SCXError(1000, "The environment is not initialized", null, 0, true);
    public static final SCXError ErrCreateEngineUnknownParam = new SCXError(1001, "create game proxy error，an unknown parameter", null, 0, true);
    public static final SCXError ErrParamIllegal = new SCXError(1003, "parameter illegal", null, 0, true);
    public static final SCXError ErrScSinglePkgDirEmpty = new SCXError(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, "create sc game proxy error， single package mode pkgDir cannot be empty", null, 0, true);
    public static final SCXError ErrScSinglePkgFileNotExist = new SCXError(2001, "create sc game proxy error， single package mode pkgDir file not exists", null, 0, true);
    public static final SCXError ErrScMultiPkgParamError = new SCXError(2002, "create sc game proxy error， multi package mode pkgDir/gameLibDir/commonLibDir cannot be empty", null, 0, true);
    public static final SCXError ErrScMultiPkgFileNotExist = new SCXError(2003, "create sc game proxy error， multi package mode pkgDir/gameLibDir/commonLibDir file not exists", null, 0, true);
    public static final SCXError ErrScPreparingRes = new SCXError(2004, "error in preparing resources", null, 0, true);
    public static final SCXError ErrScInitUpError = new SCXError(2005, "init UnityPlayer error", null, 0, true);
    public static final SCXError ErrScProcessDieError = new SCXError(2006, "sub process died", null, 0, true);
    public static final SCXError ErrXplayParamEmpty = new SCXError(3001, "create xplay game proxy error， parameter gameId/channelId cannot be empty", null, 0, true);
    public static final SCXError ErrXplayPluginNotReady = new SCXError(3002, "create xplay entity error, xplay plugin not ready", null, 0, true);
    public static final SCXError ErrXplayInitError = new SCXError(3003, "create xplay entity error, init xplay error", null, 0, true);
    public static final Parcelable.Creator<SCXError> CREATOR = new Parcelable.Creator<SCXError>() { // from class: X.0zxy
        @Override // android.os.Parcelable.Creator
        public final SCXError[] newArray(int i) {
            return new SCXError[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SCXError createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SCXError(parcel);
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final boolean getEngineResult() {
        return this.engineResult;
    }

    public final int getErrCode() {
        return this.errCode;
    }

    public final String getErrMsg() {
        return this.errMsg;
    }

    public final String getExtraData() {
        return this.extraData;
    }

    public final Integer getSubErrCode() {
        return this.subErrCode;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SCXError(errCode:");
        sb.append(this.errCode);
        sb.append(", errMsg:");
        sb.append(this.errMsg);
        sb.append(", extraData:");
        sb.append(this.extraData);
        sb.append(",subErrCode:");
        sb.append(this.subErrCode);
        sb.append(",engineResult:");
        sb.append(this.engineResult);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SCXError(Parcel parcel) {
        boolean z;
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        int i = parcel.readInt();
        String string = parcel.readString();
        string = string == null ? "" : string;
        String string2 = parcel.readString();
        Integer numValueOf = Integer.valueOf(parcel.readInt());
        if (parcel.readInt() == 1) {
            z = true;
        } else {
            z = false;
        }
        this(i, string, string2, numValueOf, z);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.errCode);
        parcel.writeString(this.errMsg);
        parcel.writeString(this.extraData);
        Integer num = this.subErrCode;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        parcel.writeInt(iIntValue);
        parcel.writeInt(this.engineResult ? 1 : 0);
    }

    public SCXError(int i, String errMsg, String str, Integer num, boolean z) {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        this.errCode = i;
        this.errMsg = errMsg;
        this.extraData = str;
        this.subErrCode = num;
        this.engineResult = z;
    }
}

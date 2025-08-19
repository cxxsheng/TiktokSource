package com.ss.android.ugc.aweme.shortvideo.upload;

import X.C2317371Fga;
import X.C753890Tay;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.shortvideo.net.NetUtils;
import com.ss.bduploader.BDImageInfo;
import com.ss.bduploader.BDVideoInfo;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class UploadException extends RuntimeException {
    public static final C753890Tay Companion = new C753890Tay();
    public static final Integer[] USER_NETWORK_BAD_CODES = {-5, -110, 120000};
    public int errorCode;
    public String errorMsg;

    @JvmStatic
    public static final RuntimeException resolveException(BDImageInfo bDImageInfo, String str) {
        Companion.getClass();
        return C753890Tay.LIZ(bDImageInfo, str);
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final void setErrorCode(int i) {
        this.errorCode = i;
    }

    public final void setErrorMsg(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.errorMsg = str;
    }

    @JvmStatic
    public static final boolean isUserNetworkBad(int i) {
        Companion.getClass();
        return ArraysKt___ArraysKt.contains(USER_NETWORK_BAD_CODES, Integer.valueOf(i));
    }

    public UploadException(int i) {
        this.errorMsg = "";
        this.errorCode = i;
    }

    public UploadException(BDImageInfo bDImageInfo) {
        int i;
        String string;
        this.errorMsg = "";
        if (bDImageInfo != null) {
            i = (int) bDImageInfo.mErrorCode;
        } else {
            i = 0;
        }
        this.errorCode = i;
        this.errorMsg = (bDImageInfo == null || (string = Long.valueOf(bDImageInfo.mErrorCode).toString()) == null) ? "0" : string;
    }

    @JvmStatic
    public static final int resolveErrorCode(Throwable t2) {
        int i;
        Companion.getClass();
        Intrinsics.checkNotNullParameter(t2, "t");
        if (!(t2 instanceof ApiServerException) && !NetUtils.LIZJ(C2317371Fga.LIZ)) {
            i = 120000;
        } else {
            i = 12;
        }
        if (t2 instanceof UploadException) {
            UploadException uploadException = (UploadException) t2;
            if (uploadException.getErrorCode() != 0) {
                return uploadException.getErrorCode();
            }
            return i;
        }
        return i;
    }

    public UploadException(BDVideoInfo bDVideoInfo) {
        int i;
        JSONObject jSONObject;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        this.errorMsg = "";
        if (bDVideoInfo != null) {
            i = (int) bDVideoInfo.mErrorCode;
        } else {
            i = 0;
        }
        this.errorCode = i;
        this.errorMsg = (bDVideoInfo == null || (jSONObject = bDVideoInfo.mLog) == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) == null) ? "0" : strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public UploadException(int i, String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.errorCode = i;
        this.errorMsg = errorMsg;
    }
}

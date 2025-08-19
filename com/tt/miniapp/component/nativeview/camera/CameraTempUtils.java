package com.tt.miniapp.component.nativeview.camera;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.tt.frontendapiinterface.ApiCallResult;
import com.tt.frontendapiinterface.ApiCallResultHelper;

/* loaded from: classes4.dex */
public class CameraTempUtils {

    public static final class ErrCode {
    }

    public static final class ErrMsg {
    }

    public static final class TakePhotoErrCode {
    }

    public static final class TakePhotoErrMsg {
    }

    public static String makeFailMsg(String str, Throwable th, int i) {
        return ApiCallResult.Builder.createFail(str, ApiCallResultHelper.generateThrowableExtraInfo(th), i).build().toString();
    }

    public static String makeFailMsg(String str, String str2, int i) {
        return ApiCallResult.Builder.createFail(str, str2, i).build().toString();
    }

    public static String makeFailMsg(String str, String str2, int i, String str3) {
        return ApiCallbackData.Builder.createFail(str, str2, 0, i, str3).build().toString();
    }

    public static String makeFailMsg(String str, Throwable th, int i, String str2) {
        return ApiCallbackData.Builder.createFail(str, ApiCallResultHelper.generateThrowableExtraInfo(th), 0, i, str2).build().toString();
    }
}

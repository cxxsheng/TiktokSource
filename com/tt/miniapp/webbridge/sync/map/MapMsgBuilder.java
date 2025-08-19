package com.tt.miniapp.webbridge.sync.map;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.tt.miniapp.webbridge.sync.map.MapConstants;

/* loaded from: classes4.dex */
public class MapMsgBuilder {

    public static class MapErrMsg {
    }

    public static class MapErrNo {
    }

    public static String buildLocateFail(String str) {
        return ApiCallbackData.Builder.createFail(str, "obtain location fail", 21100, 2, "D").build().toString();
    }

    public static String buildShowLocationFalse(String str) {
        return ApiCallbackData.Builder.createFail(str, "map is not show location", 21101, 1, "D").build().toString();
    }

    public static String buildInvalidError(String str, MapConstants.MapParam mapParam) {
        return ApiCallbackData.Builder.createFail(str, String.format("%s is invalid", mapParam.getKey()), 20000, 99, "D").build().toString();
    }
}

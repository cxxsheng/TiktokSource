package com.ss.android.ugc.aweme.plugin.xground.player.api;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface BusinessListener {

    public static final class DefaultImpls {
        public static void cloudFileTransfer(BusinessListener businessListener, String transferId, String[] urls, String str, Function2<? super Boolean, ? super String, Unit> function2) {
            Intrinsics.checkNotNullParameter(transferId, "transferId");
            Intrinsics.checkNotNullParameter(urls, "urls");
        }

        public static void onCommonBizEvent(BusinessListener businessListener, CloudGameBizEvent cloudGameBizEvent) {
            Intrinsics.checkNotNullParameter(cloudGameBizEvent, "cloudGameBizEvent");
        }

        public static void onCommonNotify(BusinessListener businessListener, Map<String, Object> map) {
        }

        public static void onReceiveAuthRequest(BusinessListener businessListener) {
        }

        public static void onReceiveCustomMsg(BusinessListener businessListener, String str) {
        }

        public static void onReceiveMiddlewareCustomMsg(BusinessListener businessListener, JSONObject jSONObject) {
        }

        public static void onReceivePodInfo(BusinessListener businessListener, JSONObject jSONObject) {
        }

        public static void onReceiveRealNameAuthRequest(BusinessListener businessListener) {
        }

        public static void showShareImageDialog(BusinessListener businessListener, String imagePath, boolean z) {
            Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        }
    }

    void cloudFileTransfer(String str, String[] strArr, String str2, Function2<? super Boolean, ? super String, Unit> function2);

    void onCommonBizEvent(CloudGameBizEvent cloudGameBizEvent);

    void onCommonNotify(Map<String, Object> map);

    void onReceiveAuthRequest();

    void onReceiveCustomMsg(String str);

    void onReceiveExitGameRequest();

    void onReceiveMiddlewareCustomMsg(JSONObject jSONObject);

    void onReceivePodInfo(JSONObject jSONObject);

    void onReceiveRealNameAuthRequest();

    void showShareImageDialog(String str, boolean z);
}

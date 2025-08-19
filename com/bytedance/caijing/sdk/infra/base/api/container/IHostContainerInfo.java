package com.bytedance.caijing.sdk.infra.base.api.container;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.webkit.WebView;
import com.bytedance.caijing.sdk.infra.base.api.container.bean.BtmInfo;
import com.bytedance.caijing.sdk.infra.base.api.container.jsworker.CJJSWorkerModel;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public interface IHostContainerInfo extends ICJService {
    String appendSourceBtmTokenToSchema(Activity activity, String str, BtmInfo btmInfo);

    IHostBulletHelper getBulletHelper();

    JSONObject getH5Perfermance(WebView webView);

    IHostJSWorker getHostJSWorker(CJJSWorkerModel cJJSWorkerModel);

    String getHostUA(Context context, WebView webView);

    ILivePluginHelper getLivePluginHelper();

    IPolarisHelper getPolarisHelper();

    Object getStorageItem(String str, String str2);

    boolean openSchema(String str, Context context);

    void preRender(Uri uri, Context context, long j, ICJPreRenderCallback iCJPreRenderCallback);

    void registerSpecificEventListener(String str, Function1<? super JSONObject, Unit> function1);

    boolean setStorageItem(String str, Object obj, String str2);

    boolean shouldOverrideUrlLoading(WebView webView, String str, Function0<Unit> function0);

    void unregisterSpecificEventListener(String str, Function1<? super JSONObject, Unit> function1);

    public static final class DefaultImpls {
        public static String appendSourceBtmTokenToSchema(IHostContainerInfo iHostContainerInfo, Activity activity, String schema, BtmInfo btmInfo) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(schema, "schema");
            Intrinsics.checkNotNullParameter(btmInfo, "btmInfo");
            return "";
        }

        public static IHostBulletHelper getBulletHelper(IHostContainerInfo iHostContainerInfo) {
            return null;
        }

        public static String getHostUA(IHostContainerInfo iHostContainerInfo, Context context, WebView webView) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(webView, "webView");
            return "";
        }

        public static Object getStorageItem(IHostContainerInfo iHostContainerInfo, String key, String biz) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(biz, "biz");
            return null;
        }

        public static void preRender(IHostContainerInfo iHostContainerInfo, Uri schema, Context context, long j, ICJPreRenderCallback callback) {
            Intrinsics.checkNotNullParameter(schema, "schema");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(callback, "callback");
        }

        public static void registerSpecificEventListener(IHostContainerInfo iHostContainerInfo, String eventName, Function1<? super JSONObject, Unit> callback) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(callback, "callback");
        }

        public static boolean setStorageItem(IHostContainerInfo iHostContainerInfo, String key, Object data, String biz) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(biz, "biz");
            return false;
        }

        public static void unregisterSpecificEventListener(IHostContainerInfo iHostContainerInfo, String eventName, Function1<? super JSONObject, Unit> callback) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(callback, "callback");
        }

        public static JSONObject getH5Perfermance(IHostContainerInfo iHostContainerInfo, WebView webView) {
            Intrinsics.checkNotNullParameter(webView, "webView");
            return new JSONObject();
        }
    }
}

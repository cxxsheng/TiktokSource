package com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.CJPayBasicExtensionKt;
import com.bytedance.caijing.sdk.infra.base.api.container.IBulletService;
import com.bytedance.caijing.sdk.infra.base.api.container.IJSBMethod;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.IPluginJSBHelper;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.PlugInContainerService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base.IXPayBaseMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayPreRenderMethod;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS44S2200000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class XPayPreRenderMethod extends IXPayBaseMethod {
    public final String h = "ttcjpay.preRender";

    static {
        new Companion(0);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ActionType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ActionType[] $VALUES;
        public static final ActionType ONLY_PRERENDER;
        public static final ActionType PRERENDER_AND_OPEN;
        public final String type;

        public static EnumEntries<ActionType> getEntries() {
            return $ENTRIES;
        }

        public final String getType() {
            return this.type;
        }

        public static ActionType[] values() {
            return (ActionType[]) $VALUES.clone();
        }

        static {
            ActionType actionType = new ActionType("ONLY_PRERENDER", 0, "onlyPreRender");
            ONLY_PRERENDER = actionType;
            ActionType actionType2 = new ActionType("PRERENDER_AND_OPEN", 1, "preRenderAndOpen");
            PRERENDER_AND_OPEN = actionType2;
            ActionType[] actionTypeArr = {actionType, actionType2};
            $VALUES = actionTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(actionTypeArr);
        }

        public static ActionType valueOf(String str) {
            return (ActionType) Enum.valueOf(ActionType.class, str);
        }

        public ActionType(String str, int i, String str2) {
            this.type = str2;
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.h;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base.IXPayBaseMethod
    public final void LIZ(Context context, JSONObject params, final IXPayBaseMethod.AnonymousClass2 callback) {
        IJSBMethod xjsb;
        IPluginJSBHelper jSBHelper;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        CJServiceManager cJServiceManager = CJServiceManager.INSTANCE;
        PlugInContainerService plugInContainerService = (PlugInContainerService) cJServiceManager.getService(PlugInContainerService.class);
        String strAnniexDispatchFlow = null;
        if (plugInContainerService != null && (jSBHelper = plugInContainerService.getJSBHelper()) != null) {
            xjsb = jSBHelper.getXJSB(this.h);
        } else {
            xjsb = null;
        }
        if (xjsb != null) {
            xjsb.handle(context, params, LIZJ(callback, false));
        }
        if (params.optBoolean("is_anniex_flow", false)) {
            Activity activity = CJPayBasicExtensionKt.toActivity(context);
            String strOptString = params.optString("schema", "");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String strOptString2 = params.optString("bid", "");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            if (activity != null && strOptString.length() != 0 && strOptString2.length() != 0) {
                IBulletService iBulletService = (IBulletService) cJServiceManager.getService(IBulletService.class);
                if (iBulletService != null) {
                    Application application = activity.getApplication();
                    Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
                    Uri uri = Uri.parse(strOptString);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                    strAnniexDispatchFlow = iBulletService.anniexDispatchFlow(application, strOptString2, uri);
                }
                callback.success(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("render_result", ProfileManager.VERSION), TuplesKt.to("session_id", String.valueOf(strAnniexDispatchFlow))));
                return;
            }
            String strRelease = "invalid ";
            if (activity == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("invalid ");
                sb.append("activity ");
                strRelease = StringBuilderCache.release(sb);
            }
            if (strOptString.length() == 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append("schema ");
                strRelease = StringBuilderCache.release(sb2);
            }
            if (strOptString2.length() == 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append("bid ");
                strRelease = StringBuilderCache.release(sb3);
            }
            callback.fail(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("render_result", "0"), TuplesKt.to("render_error_msg", strRelease)));
            return;
        }
        if (xjsb != null) {
            return;
        }
        Activity activity2 = CJPayBasicExtensionKt.toActivity(context);
        String strOptString3 = params.optString("schema");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        long jOptLong = params.optLong("cache_time", ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        String strOptString4 = params.optString("action_type", "onlyPreRender");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
        final ActionType actionType = ActionType.ONLY_PRERENDER;
        if (!Intrinsics.areEqual(strOptString4, actionType.getType())) {
            ActionType actionType2 = ActionType.PRERENDER_AND_OPEN;
            if (Intrinsics.areEqual(strOptString4, actionType2.getType())) {
                actionType = actionType2;
            }
        }
        long jOptLong2 = params.optLong("wait_render_time", 5000L);
        String strOptString5 = params.optString("openSchema", "");
        Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
        final ALambdaS44S2200000_31 aLambdaS44S2200000_31 = new ALambdaS44S2200000_31(new AtomicBoolean(false), strOptString5, context, strOptString3, 1);
        if (activity2 != null) {
            IBulletService iBulletService2 = (IBulletService) cJServiceManager.getService(IBulletService.class);
            if (iBulletService2 != null) {
                iBulletService2.preRender(strOptString3, activity2, jOptLong, new IBulletService.IPreRenderCallback() { // from class: com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayPreRenderMethod$callNative$2$1
                    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IBulletService.IPreRenderCallback
                    public final void onSuccess() {
                        if (actionType == XPayPreRenderMethod.ActionType.PRERENDER_AND_OPEN) {
                            aLambdaS44S2200000_31.invoke();
                        }
                        callback.success(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("render_result", ProfileManager.VERSION)));
                    }

                    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IBulletService.IPreRenderCallback
                    public final void onFail(String errorMsg) {
                        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                        if (actionType == XPayPreRenderMethod.ActionType.PRERENDER_AND_OPEN) {
                            aLambdaS44S2200000_31.invoke();
                        }
                        callback.fail(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("render_result", "0"), TuplesKt.to("render_error_msg", errorMsg)));
                    }
                });
            }
            if (actionType != ActionType.PRERENDER_AND_OPEN) {
                return;
            }
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "XPayPreRenderMethod_callNative");
            transmitHandler.postDelayed(new Runnable() { // from class: com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayPreRenderMethod$callNative$2$2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    aLambdaS44S2200000_31.invoke();
                }
            }, jOptLong2);
            callback.fail(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("render_result", "0"), TuplesKt.to("render_error_msg", "preRender timeout")));
            return;
        }
        aLambdaS44S2200000_31.invoke();
        callback.fail(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("render_result", "0"), TuplesKt.to("render_error_msg", "context is not activity")));
    }
}

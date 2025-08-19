package com.tt.miniapphost.ad.video.handler;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.bdp.appbase.service.protocol.ad.model.MiniAppAdModel;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.tt.miniapp.ad.model.AdResultModel;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapphost.ad.video.MiniAppAdModelProxy;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class AbsAdHandler {
    public static final Companion Companion = new Companion();
    public static final Lazy<Boolean> bdpAdShareConfigIsOpen$delegate;
    public static final HashSet<String> requestErrMsgs;
    public Function2<? super MiniAppAdModel, ? super AdCallback, Boolean> action;
    public BdpAppContext appContext;
    public AbsAdHandler mNextHandler;
    public AdCallback showCallback;
    public MiniAppAdModel showModel;

    public static final class Companion {
        public final HashSet<String> getRequestErrMsgs() {
            return AbsAdHandler.requestErrMsgs;
        }

        public final boolean getBdpAdShareConfigIsOpen() {
            return AbsAdHandler.bdpAdShareConfigIsOpen$delegate.getValue().booleanValue();
        }
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public final AdCallback getShowCallback() {
        return this.showCallback;
    }

    public final MiniAppAdModel getShowModel() {
        return this.showModel;
    }

    public final synchronized void removeNextHandler() {
        this.mNextHandler = null;
    }

    public final void triggerHandleDirectly() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final AdCallback adCallback = this.showCallback;
        AdCallback.AdCallbackProxy adCallbackProxy = new AdCallback.AdCallbackProxy(adCallback) { // from class: com.tt.miniapphost.ad.video.handler.AbsAdHandler$triggerHandleDirectly$showCallbackProxy$1
            @Override // com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback.AdCallbackProxy, com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback
            public void onContextException() {
                super.onContextException();
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback.AdCallbackProxy, com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback
            public void onNotSupported() {
                super.onNotSupported();
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback.AdCallbackProxy, com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback
            public void onNotSupported(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.onNotSupported(msg);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Boolean] */
            /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Boolean] */
            @Override // com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback.AdCallbackProxy, com.bytedance.bdp.appbase.service.protocol.ad.callback.AdCallback
            public void onFailure(int i, String message, Throwable th, int i2, String errorType) {
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                for (AbsAdHandler absAdHandler = this.$handler.mNextHandler; absAdHandler != null; absAdHandler = absAdHandler.mNextHandler) {
                    if (absAdHandler.canDeal(new AdResultModel(i, message, i2, errorType))) {
                        absAdHandler.triggerHandleDirectly();
                        objectRef.element = Boolean.TRUE;
                        return;
                    }
                }
                objectRef.element = Boolean.FALSE;
                super.onFailure(i, message, th, i2, errorType);
            }
        };
        final MiniAppAdModel miniAppAdModel = this.showModel;
        MiniAppAdModelProxy miniAppAdModelProxy = new MiniAppAdModelProxy(miniAppAdModel) { // from class: com.tt.miniapphost.ad.video.handler.AbsAdHandler$triggerHandleDirectly$showModelProxy$1
            @Override // com.tt.miniapphost.ad.video.MiniAppAdModelProxy, com.bytedance.bdp.appbase.service.protocol.ad.model.MiniAppAdModel
            public void onAdStateChanged(String state, JSONObject jSONObject) {
                int iOptInt;
                String strOptString;
                int iOptInt2;
                Intrinsics.checkNotNullParameter(state, "state");
                if (Intrinsics.areEqual("error", state)) {
                    Boolean bool = objectRef.element;
                    if (bool == null) {
                        for (AbsAdHandler absAdHandler = this.mNextHandler; absAdHandler != null; absAdHandler = absAdHandler.mNextHandler) {
                            if (jSONObject != null) {
                                iOptInt = jSONObject.optInt("errCode", 0);
                            } else {
                                iOptInt = 0;
                            }
                            String str = "";
                            if (jSONObject == null || (strOptString = jSONObject.optString(BgAudioManagerClient.API_CALLBACK_ERRMSG, "")) == null) {
                                strOptString = "";
                            }
                            if (jSONObject != null) {
                                iOptInt2 = jSONObject.optInt("errorCode", 0);
                                String strOptString2 = jSONObject.optString("errorType", "");
                                if (strOptString2 != null) {
                                    str = strOptString2;
                                }
                            } else {
                                iOptInt2 = 0;
                            }
                            if (absAdHandler.canDeal(new AdResultModel(iOptInt, strOptString, iOptInt2, str))) {
                                return;
                            }
                        }
                        super.onAdStateChanged(state, jSONObject);
                        return;
                    }
                    if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
                        super.onAdStateChanged(state, jSONObject);
                        return;
                    }
                    return;
                }
                super.onAdStateChanged(state, jSONObject);
            }
        };
        Function2<? super MiniAppAdModel, ? super AdCallback, Boolean> function2 = this.action;
        if (function2 != null) {
            function2.invoke(miniAppAdModelProxy, adCallbackProxy);
        }
    }

    static {
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add("request ad failed @");
        hashSet.add("network is unavailable @");
        requestErrMsgs = hashSet;
        bdpAdShareConfigIsOpen$delegate = LazyKt__LazyJVMKt.lazy((AbsAdHandler$Companion$bdpAdShareConfigIsOpen$2) new Function0<Boolean>() { // from class: com.tt.miniapphost.ad.video.handler.AbsAdHandler$Companion$bdpAdShareConfigIsOpen$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_ad_share_config");
                boolean z = false;
                if (settingJson != null && settingJson.optInt("type", 0) == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        });
    }

    public final void setAppContext(BdpAppContext bdpAppContext) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "<set-?>");
        this.appContext = bdpAppContext;
    }

    public final void setShowCallback(AdCallback adCallback) {
        Intrinsics.checkNotNullParameter(adCallback, "<set-?>");
        this.showCallback = adCallback;
    }

    public final void setShowModel(MiniAppAdModel miniAppAdModel) {
        Intrinsics.checkNotNullParameter(miniAppAdModel, "<set-?>");
        this.showModel = miniAppAdModel;
    }

    public final synchronized void setAction(Function2<? super MiniAppAdModel, ? super AdCallback, Boolean> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.action = action;
    }

    public final synchronized void addHandlerAtLast(AbsAdHandler absAdHandler) {
        AbsAdHandler absAdHandler2 = this.mNextHandler;
        if (absAdHandler2 == null) {
            this.mNextHandler = absAdHandler;
            return;
        }
        while (true) {
            if (absAdHandler2.mNextHandler != null) {
                absAdHandler2 = absAdHandler2.mNextHandler;
                if (absAdHandler2 == null) {
                    break;
                }
            } else if (absAdHandler2 != null) {
                absAdHandler2.mNextHandler = absAdHandler;
            }
        }
    }

    public boolean canDeal(AdResultModel adResultModel) {
        if (adResultModel != null) {
            Iterator<String> it = requestErrMsgs.iterator();
            while (it.hasNext()) {
                String next = it.next();
                String str = adResultModel.message;
                Intrinsics.checkNotNullExpressionValue(str, "adResultModel.message");
                if (StringsKt__StringsJVMKt.startsWith$default(str, next, false, 2, null)) {
                    if (next == null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public AbsAdHandler(BdpAppContext appContext, MiniAppAdModel showModel, AdCallback showCallback) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(showModel, "showModel");
        Intrinsics.checkNotNullParameter(showCallback, "showCallback");
        this.appContext = appContext;
        this.showModel = showModel;
        this.showCallback = showCallback;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbsAdHandler(BdpAppContext appContext, MiniAppAdModel showModel, AdCallback showCallback, Function2<? super MiniAppAdModel, ? super AdCallback, Boolean> action) {
        this(appContext, showModel, showCallback);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(showModel, "showModel");
        Intrinsics.checkNotNullParameter(showCallback, "showCallback");
        Intrinsics.checkNotNullParameter(action, "action");
        this.action = action;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbsAdHandler(BdpAppContext appContext, MiniAppAdModel showModel, AdCallback showCallback, Function2<? super MiniAppAdModel, ? super AdCallback, Boolean> action, AbsAdHandler absAdHandler) {
        this(appContext, showModel, showCallback, action);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(showModel, "showModel");
        Intrinsics.checkNotNullParameter(showCallback, "showCallback");
        Intrinsics.checkNotNullParameter(action, "action");
        this.mNextHandler = absAdHandler;
    }
}

package com.ss.android.ugc.aweme.fund.redpacket.schema;

import X.C1723930uqy;
import X.C1728510uyM;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SendRedPacketRoute extends BaseActionbarRoute {
    public static final C1728510uyM Companion = new Object() { // from class: X.0uyM
    };

    private final EventMapBuilder getCommonLogParams() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("merchant_id", "1200006765");
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        eventMapBuilderNewBuilder.appendParam("aid", String.valueOf(appContextManager.getAppId()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Android");
        sb.append(Build.VERSION.RELEASE);
        eventMapBuilderNewBuilder.appendParam("os_name", StringBuilderCache.release(sb));
        eventMapBuilderNewBuilder.appendParam("app_platform", "native");
        eventMapBuilderNewBuilder.appendParam("params_for_special", "tppp");
        eventMapBuilderNewBuilder.appendParam("tea_source", "action_bar");
        eventMapBuilderNewBuilder.appendParam(Constants.EXTRA_KEY_APP_VERSION, String.valueOf(appContextManager.getVersionCode()));
        return eventMapBuilderNewBuilder;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public boolean doIsSupport(String schema, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        String param = getParam("type");
        if (param == null) {
            param = "";
        }
        if (Intrinsics.areEqual(param, "birthday")) {
            return true;
        }
        return super.doIsSupport(schema, sessionInfo);
    }

    private final void logRedPacketActionBar(String str, SessionInfo sessionInfo) {
        String str2;
        String str3 = "";
        if (sessionInfo == null) {
            str2 = "";
        } else if (sessionInfo.isGroupChat()) {
            str2 = "group";
        } else {
            str2 = "private";
        }
        EventMapBuilder commonLogParams = getCommonLogParams();
        commonLogParams.appendParam("conversation_id", getParam("conversation_id"));
        commonLogParams.appendParam("chat_type", str2);
        String param = getParam("config_id");
        if (param != null) {
            str3 = param;
        }
        commonLogParams.appendParam("action_id", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, commonLogParams.builder(), "com.ss.android.ugc.aweme.fund.redpacket.schema.SendRedPacketRoute", "com.ss.android.ugc.aweme.fund.redpacket.schema.SendRedPacketRoute", "logRedPacketActionBar", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/im/sdk/chat/SessionInfo;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        InputPanelParams inputPanelParams;
        SessionInfo sessionInfo;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (context == null) {
            return Boolean.FALSE;
        }
        String param = getParam("config_id");
        if (param == null) {
            param = "";
        }
        InjectionAware injectionAwareClosestInjectionAware = RipsDslKt.closestInjectionAware(context, RipsScene.ChatRoom);
        if ((injectionAwareClosestInjectionAware == null || (inputPanelParams = (InputPanelParams) injectionAwareClosestInjectionAware.get(InputPanelParams.class, null)) == null) && (inputPanelParams = (InputPanelParams) InjectionViewModelKt.LIZIZ(context, "input_param")) == null) {
            sessionInfo = null;
        } else {
            sessionInfo = inputPanelParams.LIZ;
        }
        logRedPacketActionBar("im_redpacket_acb_send_button_click", sessionInfo);
        if (inputPanelParams == null) {
            return Boolean.FALSE;
        }
        C1723930uqy c1723930uqy = new C1723930uqy(inputPanelParams, param);
        c1723930uqy.LJ = "action_bar";
        c1723930uqy.LJII(context, null);
        return c1723930uqy;
    }
}

package com.ss.android.ugc.aweme.services.social.push;

import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushConfig;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMobParams;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.aweme.services.IExternalService;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class AsyncEffectInnerPushHandler extends AbsBaseInnerPushHandler {
    public final String imageUrl;
    public final Lazy pushService$delegate;

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public String businessType() {
        return "async_effect_inner_push";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler, com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public void receiveInnerPush(InnerPushMessage message, boolean z) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public AsyncEffectInnerPushHandler() {
        this("");
    }

    private final IInnerPushService getPushService() {
        return (IInnerPushService) this.pushService$delegate.getValue();
    }

    private final void logInnerPush() {
        InnerPushMobParams innerPushMobParams = new InnerPushMobParams("show", new LinkedHashMap(), "");
        innerPushMobParams.setExtra(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("chat_type", "ai_generate_loading")));
        InnerPushService.createIInnerPushServicebyMonsterPlugin(false).logInnerPush(innerPushMobParams, null);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler, com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public CheckResult shouldShowAssembleInnerPush(List<InnerPushMessage> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        return new CheckResult(true, "");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler, com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public CheckResult shouldShowInnerPush(InnerPushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new CheckResult(true, "");
    }

    public AsyncEffectInnerPushHandler(String str) {
        this.imageUrl = str;
        this.pushService$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS323S0000000_25.get$arr$(443));
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public void showAssembleInnerPush(List<InnerPushMessage> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        Iterator<T> it = messages.iterator();
        while (it.hasNext()) {
            showInnerPush((InnerPushMessage) it.next());
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public void showInnerPush(InnerPushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        getPushService().showLocalInnerPush(new InnerPushConfig(new AIGCPushData("ai_generate_loading", "AI 生成中...", "已存入草稿，生成之后提醒你", this.imageUrl, null, null), IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).avInnerPushService().getAsyncEffectPushWidget(), businessType(), InnerPushPriority.Priority50, 5000, true, KickInnerPushPolicy.None, false, true, false, 180000, 30, 0, AFLambdaS346S0000000_48.get$arr$(359)), this);
        logInnerPush();
    }
}

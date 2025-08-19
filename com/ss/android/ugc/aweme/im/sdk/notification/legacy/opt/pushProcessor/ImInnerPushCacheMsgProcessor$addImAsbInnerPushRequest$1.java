package com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushProcessor;

import X.C2246851Cq8;
import X.InterfaceC2246311CpG;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushIntensifyActionAreaExperiment;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes44.dex */
public final class ImInnerPushCacheMsgProcessor$addImAsbInnerPushRequest$1 extends Lambda implements Function1<BannerWindowConfig, Unit> {
    public final /* synthetic */ NotificationContent $content;
    public final /* synthetic */ boolean $isColdStart;
    public final /* synthetic */ boolean $isFromAppStart;
    public final /* synthetic */ long $start;
    public final /* synthetic */ TraceLog $traceLog;
    public final /* synthetic */ ImInnerPushCacheMsgProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImInnerPushCacheMsgProcessor$addImAsbInnerPushRequest$1(NotificationContent notificationContent, ImInnerPushCacheMsgProcessor imInnerPushCacheMsgProcessor, boolean z, long j, TraceLog traceLog, boolean z2) {
        super(1);
        this.$content = notificationContent;
        this.this$0 = imInnerPushCacheMsgProcessor;
        this.$isFromAppStart = z;
        this.$start = j;
        this.$traceLog = traceLog;
        this.$isColdStart = z2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(BannerWindowConfig bannerWindowConfig) {
        boolean z;
        long j;
        String str;
        BannerWindowConfig config = bannerWindowConfig;
        Intrinsics.checkNotNullParameter(config, "config");
        if (InnerPushIntensifyActionAreaExperiment.canSlidePullDown() && this.$content.isImPush() && Intrinsics.areEqual(this.$content.isSameUserPush(), Boolean.TRUE)) {
            z = true;
        } else {
            z = false;
        }
        config.setCanSlidePullDown(z);
        InterfaceC2246311CpG interfaceC2246311CpG = this.this$0.LIZ;
        NotificationContent notificationContent = this.$content;
        if (this.$isFromAppStart) {
            j = 17547;
            str = "immessage_launch_aggregate";
        } else {
            j = 17548;
            str = "immessage_aggregate";
        }
        InnerPushMessage innerPushMessageLJII = interfaceC2246311CpG.LJII(notificationContent, j, str);
        innerPushMessageLJII.setTraceLog(this.$traceLog);
        InnerPushRequest innerPushRequest = new InnerPushRequest(config.getBannerType(), InnerPushPriority.PriorityMax, config, KickInnerPushPolicy.ReplaceOwn, innerPushMessageLJII, new ALambdaS879S0100000_48(this.this$0, 306));
        boolean z2 = this.$isColdStart;
        TraceLog traceLog = this.$traceLog;
        innerPushRequest.setMaxOverTime(120000);
        innerPushRequest.setAdaptOldPush(true);
        if (z2) {
            innerPushRequest.setDynamicOptLayer(false);
        }
        innerPushRequest.setTraceLog(traceLog);
        if (this.$content.isImPush() && this.$content.getImMessage() != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.$start;
            IInnerPushService iInnerPushService = this.this$0.LIZLLL;
            Message imMessage = this.$content.getImMessage();
            Intrinsics.checkNotNull(imMessage);
            IInnerPushService.DefaultImpls.reportImChatPushPerformance$default(iInnerPushService, imMessage, "stage_build_request", jCurrentTimeMillis, null, innerPushMessageLJII, 8, null);
        }
        String strLIZIZ = this.this$0.LIZ.LIZIZ(innerPushRequest);
        Message imMessage2 = this.$content.getImMessage();
        if (imMessage2 != null) {
            C2246851Cq8.LIZ.LIZ(imMessage2);
        }
        IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "ImInnerPushCacheMsgProcessor_addImAsbInnerPushRequest success", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(this.$traceLog.LIZ)), TuplesKt.to("isFromAppStart", Boolean.valueOf(this.$isFromAppStart)), TuplesKt.to("type", Integer.valueOf(this.$content.getType())), TuplesKt.to("addBannerRequest", strLIZIZ)));
        return Unit.INSTANCE;
    }
}

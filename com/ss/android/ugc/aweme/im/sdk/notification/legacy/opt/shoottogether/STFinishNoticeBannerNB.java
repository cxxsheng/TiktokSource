package com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.shoottogether;

import X.C0XNL;
import X.C1729700v0H;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative;
import com.ss.android.ugc.aweme.innerpush.api.model.NormativeBannerMobParams;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;

/* loaded from: classes44.dex */
public final class STFinishNoticeBannerNB extends BaseBannerViewNormative {
    public static final /* synthetic */ int c = 0;
    public STFinishNoticeBannerInfo a;
    public final Function0<Unit> b;

    public static final class STFinishNoticeBannerInfo extends BannerInfo {
        public final String btnText;
        public final View.OnClickListener clickListener;
        public final String conversationId;
        public final Message currentMessage;

        public final String getBtnText() {
            return this.btnText;
        }

        public final View.OnClickListener getClickListener() {
            return this.clickListener;
        }

        public final String getConversationId() {
            return this.conversationId;
        }

        public final Message getCurrentMessage() {
            return this.currentMessage;
        }

        public STFinishNoticeBannerInfo(String conversationId, View.OnClickListener clickListener, String btnText, Message currentMessage) {
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            Intrinsics.checkNotNullParameter(clickListener, "clickListener");
            Intrinsics.checkNotNullParameter(btnText, "btnText");
            Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
            this.conversationId = conversationId;
            this.clickListener = clickListener;
            this.btnText = btnText;
            this.currentMessage = currentMessage;
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public Function0<Unit> getMRootViewClickListener() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void onWindowShow() {
        super.onWindowShow();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public final NormativeBannerMobParams providerMobParams() {
        return new NormativeBannerMobParams(true, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public STFinishNoticeBannerNB(STFinishNoticeHelper handler) {
        super(handler);
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.b = new ALambdaS879S0100000_48(this, 308);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.op.sho19.STFinishNoticeBannerNB", "com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_shoottogether_STFinishNoticeBannerNB_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.shoottogether.STFinishNoticeBannerNB$bindBannerContent$3", f = "STFinishNoticeBannerNB.kt", i = {}, l = {BaseNotice.CREATOR}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.shoottogether.STFinishNoticeBannerNB$bindBannerContent$3, reason: invalid class name */
    /* loaded from: classes6.dex */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ long $peerUid;
        public int label;
        public final /* synthetic */ STFinishNoticeBannerNB this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(long j, STFinishNoticeBannerNB sTFinishNoticeBannerNB, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$peerUid = j;
            this.this$0 = sTFinishNoticeBannerNB;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$peerUid, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                ImThreadManager imThreadManager = ImThreadManager.LIZ;
                ExecutorCoroutineDispatcher executorCoroutineDispatcherLIZIZ = ImThreadManager.LIZIZ();
                STFinishNoticeBannerNB$bindBannerContent$3$user$1 sTFinishNoticeBannerNB$bindBannerContent$3$user$1 = new STFinishNoticeBannerNB$bindBannerContent$3$user$1(this.$peerUid, null);
                this.label = 1;
                obj = BuildersKt.withContext(executorCoroutineDispatcherLIZIZ, sTFinishNoticeBannerNB$bindBannerContent$3$user$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            IMUser iMUser = (IMUser) obj;
            if (iMUser != null) {
                STFinishNoticeBannerNB sTFinishNoticeBannerNB = this.this$0;
                String strLIZ = C1729700v0H.LIZ(iMUser);
                UrlModel avatarThumb = iMUser.getAvatarThumb();
                if (strLIZ != null) {
                    BaseBannerViewNormative.setTitleMain$default(sTFinishNoticeBannerNB, strLIZ, 0, 2, null);
                }
                if (avatarThumb != null) {
                    sTFinishNoticeBannerNB.setAvatarLeftImgRes(avatarThumb, "STFinishNoticeBannerNB");
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003f  */
    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bindBannerContent(com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo r16) {
        /*
            r15 = this;
            r2 = r16
            java.lang.String r0 = "content"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.shoottogether.STFinishNoticeBannerNB.STFinishNoticeBannerInfo
            r7 = 0
            if (r0 == 0) goto Ld0
            com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.shoottogether.STFinishNoticeBannerNB$STFinishNoticeBannerInfo r2 = (com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.shoottogether.STFinishNoticeBannerNB.STFinishNoticeBannerInfo) r2
            if (r2 == 0) goto Ld0
            r6 = r15
            r6.a = r2
            X.14qf r1 = X.C1723450uqC.LIZ()
            java.lang.String r0 = r2.getConversationId()
            com.bytedance.im.core.model.Conversation r4 = r1.LJII(r0)
            com.bytedance.im.core.model.Message r3 = r2.getCurrentMessage()
            r5 = 1
            r8 = 0
            if (r4 == 0) goto L70
            boolean r0 = r4.isGroupChat()
            if (r0 != r5) goto Lb1
            com.bytedance.im.core.model.ConversationCoreInfo r0 = r4.getCoreInfo()
            if (r0 == 0) goto L3f
            java.lang.String r1 = r0.getName()
            if (r1 == 0) goto L3d
            r0 = 2
            com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative.setTitleMain$default(r6, r1, r8, r0, r7)
        L3d:
            if (r4 == 0) goto L70
        L3f:
            com.bytedance.im.core.model.ConversationCoreInfo r0 = r4.getCoreInfo()
            if (r0 == 0) goto L70
            java.util.Map r1 = r0.getExt()
            if (r1 == 0) goto L70
            java.lang.String r0 = "a:ab_avatar"
            java.lang.Object r4 = r1.get(r0)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 == 0) goto L70
            int r0 = r4.length()
            if (r0 == 0) goto L70
            com.ss.android.ugc.aweme.base.model.UrlModel r1 = new com.ss.android.ugc.aweme.base.model.UrlModel
            r1.<init>()
            java.lang.String[] r0 = new java.lang.String[r5]
            r0[r8] = r4
            java.util.List r0 = kotlin.collections.CollectionsKt.mutableListOf(r0)
            r1.setUrlList(r0)
            java.lang.String r0 = "STFinishNoticeBannerNB"
            r6.setAvatarLeftImgRes(r1, r0)
        L70:
            java.lang.Class<com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent> r0 = com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent.class
            java.lang.Object r1 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJJJZ(r3, r0, r8)
            com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent r1 = (com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent) r1
            if (r1 == 0) goto La5
            java.lang.String r0 = r1.getPushDetail()
            if (r0 == 0) goto La5
            int r0 = r0.length()
            if (r0 == 0) goto La5
            if (r1 == 0) goto L8c
            java.lang.String r7 = r1.getPushDetail()
        L8c:
            r10 = 6
            r11 = 0
            r9 = r8
            com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative.setDescriptionMain$default(r6, r7, r8, r9, r10, r11)
            java.lang.String r7 = r2.getBtnText()
            r9 = r8
            com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative.setTailText$default(r6, r7, r8, r9, r10, r11)
            kotlin.jvm.internal.ALambdaS1030S0100000_48 r1 = new kotlin.jvm.internal.ALambdaS1030S0100000_48
            r0 = 15
            r1.<init>(r6, r0)
            r6.setTailTextClickListener(r1)
            return
        La5:
            android.content.Context r1 = r6.getContext()
            r0 = 2131846046(0x7f11639e, float:1.932553E38)
            java.lang.String r7 = r1.getString(r0)
            goto L8c
        Lb1:
            boolean r0 = r4.isSingleChat()
            if (r0 != r5) goto L70
            java.lang.String r0 = r4.getConversationId()
            long r0 = X.C1754620veT.LJ(r0)
            kotlinx.coroutines.CoroutineScope r9 = kotlinx.coroutines.CoroutineScopeKt.MainScope()
            com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.shoottogether.STFinishNoticeBannerNB$bindBannerContent$3 r12 = new com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.shoottogether.STFinishNoticeBannerNB$bindBannerContent$3
            r12.<init>(r0, r6, r7)
            r13 = 3
            r10 = r7
            r11 = r7
            r14 = r7
            kotlinx.coroutines.BuildersKt.launch$default(r9, r10, r11, r12, r13, r14)
            goto L70
        Ld0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.shoottogether.STFinishNoticeBannerNB.bindBannerContent(com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo):void");
    }
}

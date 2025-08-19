package com.ss.android.ugc.aweme.enterprise.commentlink.handler;

import X.C0LKR;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMChatExt;
import com.ss.android.ugc.aweme.im.service.model.IMFloatModeExt;
import com.ss.android.ugc.aweme.im.service.service.IExternalConversationService;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.enterprise.commentlink.handler.ConsultationHandler$handle$1", f = "ConsultationHandler.kt", i = {}, l = {61}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ConsultationHandler$handle$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ IIMService $im;
    public final /* synthetic */ IMChatExt $imChatExt;
    public int label;
    public final /* synthetic */ ConsultationHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConsultationHandler$handle$1(IIMService iIMService, ConsultationHandler consultationHandler, IMChatExt iMChatExt, Continuation<? super ConsultationHandler$handle$1> continuation) {
        super(2, continuation);
        this.$im = iIMService;
        this.this$0 = consultationHandler;
        this.$imChatExt = iMChatExt;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ConsultationHandler$handle$1(this.$im, this.this$0, this.$imChatExt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserStruct userStruct;
        User user;
        boolean z;
        Object objWithContext = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objWithContext);
            } else {
                ResultKt.throwOnFailure(objWithContext);
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                ConsultationHandler$handle$1$userStruct$1 consultationHandler$handle$1$userStruct$1 = new ConsultationHandler$handle$1$userStruct$1(this.this$0, null);
                this.label = 1;
                objWithContext = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, consultationHandler$handle$1$userStruct$1, this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            userStruct = (UserStruct) objWithContext;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.com124.ha.ConsultationHandler$handle$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            userStruct = null;
        }
        if (userStruct != null && (user = userStruct.getUser()) != null) {
            String uid = user.getUid();
            boolean z2 = false;
            if (uid != null && uid.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                String secUid = user.getSecUid();
                if (secUid == null || secUid.length() == 0) {
                    z2 = true;
                }
                if (!z2) {
                    IExternalConversationService conversationService = this.$im.getConversationService();
                    Context context = this.this$0.LIZ;
                    C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
                    c0lkr.LIZIZ = user.getUid();
                    c0lkr.LJI = "video_comment_link";
                    c0lkr.LJII = "comment_link";
                    EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
                    IMChatExt iMChatExt = this.$imChatExt;
                    businessExtra.setNeedHalfScreen(true);
                    businessExtra.setChatExt(iMChatExt);
                    IMFloatModeExt iMFloatModeExt = new IMFloatModeExt();
                    iMFloatModeExt.setFloatPageHeightBias(0.9f);
                    iMFloatModeExt.setExpandToFullWhenInput(true);
                    businessExtra.setFloatModeExt(iMFloatModeExt);
                    c0lkr.LJIIIIZZ = businessExtra;
                    conversationService.LJIILL(context, c0lkr.LIZ(), null);
                    return Unit.INSTANCE;
                }
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}

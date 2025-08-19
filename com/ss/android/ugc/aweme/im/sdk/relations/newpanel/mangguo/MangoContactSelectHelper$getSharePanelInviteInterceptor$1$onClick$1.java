package com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo;

import X.C575850MbU;
import X.InterfaceC1838970xqW;
import X.InterfaceC1840100xsL;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.im.service.model.PanelEvent;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoContactSelectHelper$getSharePanelInviteInterceptor$1$onClick$1", f = "MangoContactSelectHelper.kt", i = {}, l = {498}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes31.dex */
public final class MangoContactSelectHelper$getSharePanelInviteInterceptor$1$onClick$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC1838970xqW $callback;
    public final /* synthetic */ BottomSheetDialog $dialog;
    public final /* synthetic */ InterfaceC1840100xsL $openChatHandler;
    public final /* synthetic */ PanelEvent $panelEventBeforeInterceptor;
    public final /* synthetic */ C575850MbU $params;
    public int label;
    public final /* synthetic */ MangoContactSelectHelper$getSharePanelInviteInterceptor$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MangoContactSelectHelper$getSharePanelInviteInterceptor$1$onClick$1(C575850MbU c575850MbU, PanelEvent panelEvent, BottomSheetDialog bottomSheetDialog, InterfaceC1838970xqW interfaceC1838970xqW, InterfaceC1840100xsL interfaceC1840100xsL, MangoContactSelectHelper$getSharePanelInviteInterceptor$1 mangoContactSelectHelper$getSharePanelInviteInterceptor$1, Continuation<? super MangoContactSelectHelper$getSharePanelInviteInterceptor$1$onClick$1> continuation) {
        super(2, continuation);
        this.$params = c575850MbU;
        this.$panelEventBeforeInterceptor = panelEvent;
        this.$dialog = bottomSheetDialog;
        this.$callback = interfaceC1838970xqW;
        this.$openChatHandler = interfaceC1840100xsL;
        this.this$0 = mangoContactSelectHelper$getSharePanelInviteInterceptor$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MangoContactSelectHelper$getSharePanelInviteInterceptor$1$onClick$1(this.$params, this.$panelEventBeforeInterceptor, this.$dialog, this.$callback, this.$openChatHandler, this.this$0, continuation);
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
            MangoContactSelectHelper mangoContactSelectHelper = MangoContactSelectHelper.LIZ;
            C575850MbU c575850MbU = this.$params;
            PanelEvent panelEvent = this.$panelEventBeforeInterceptor;
            BottomSheetDialog bottomSheetDialog = this.$dialog;
            InterfaceC1838970xqW interfaceC1838970xqW = this.$callback;
            InterfaceC1840100xsL interfaceC1840100xsL = this.$openChatHandler;
            this.label = 1;
            if (mangoContactSelectHelper.LJI(c575850MbU, panelEvent, bottomSheetDialog, interfaceC1838970xqW, interfaceC1840100xsL, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.this$0.LIZ.set(false);
        return Unit.INSTANCE;
    }
}

package com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo;

import X.C1740710vI2;
import X.C1840110xsM;
import X.InterfaceC1838970xqW;
import X.InterfaceC1840100xsL;
import android.content.Context;
import com.bytedance.dux.toast.DuxToastV2;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.model.SharePanelInviteAction;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.PanelEvent;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoContactSelectHelper$selectClick$2", f = "MangoContactSelectHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes31.dex */
public final class MangoContactSelectHelper$selectClick$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ SharePanelInviteAction $action;
    public final /* synthetic */ InterfaceC1838970xqW $callback;
    public final /* synthetic */ IMContact $contact;
    public final /* synthetic */ BottomSheetDialog $dialog;
    public final /* synthetic */ InterfaceC1840100xsL $openChatHandler;
    public final /* synthetic */ PanelEvent $panelEventBeforeInterceptor;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MangoContactSelectHelper$selectClick$2(SharePanelInviteAction sharePanelInviteAction, InterfaceC1838970xqW interfaceC1838970xqW, IMContact iMContact, InterfaceC1840100xsL interfaceC1840100xsL, PanelEvent panelEvent, BottomSheetDialog bottomSheetDialog, Continuation<? super MangoContactSelectHelper$selectClick$2> continuation) {
        super(2, continuation);
        this.$action = sharePanelInviteAction;
        this.$callback = interfaceC1838970xqW;
        this.$contact = iMContact;
        this.$openChatHandler = interfaceC1840100xsL;
        this.$panelEventBeforeInterceptor = panelEvent;
        this.$dialog = bottomSheetDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MangoContactSelectHelper$selectClick$2(this.$action, this.$callback, this.$contact, this.$openChatHandler, this.$panelEventBeforeInterceptor, this.$dialog, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C1840110xsM c1840110xsMLIZ;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String strLIZIZ = this.$action.LIZIZ();
            if (strLIZIZ != null && strLIZIZ.length() > 0) {
                DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                Context applicationContext = C1740710vI2.LIZJ().getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                DuxToastV2.makeShowSystemToast$default(duxToastV2, applicationContext, strLIZIZ, null, null, 0, false, null, false, 252, null);
            }
            int iLIZ = this.$action.LIZ();
            if (iLIZ != 0) {
                if (iLIZ != 1) {
                    if (iLIZ != 2) {
                        if (iLIZ == 3) {
                            BottomSheetDialog bottomSheetDialog = this.$dialog;
                            if (bottomSheetDialog == null) {
                                return null;
                            }
                            bottomSheetDialog.dismiss();
                        }
                    } else {
                        this.$openChatHandler.LIZIZ(this.$panelEventBeforeInterceptor.getImContact());
                        return Unit.INSTANCE;
                    }
                } else {
                    InterfaceC1838970xqW interfaceC1838970xqW = this.$callback;
                    if (interfaceC1838970xqW == null || (c1840110xsMLIZ = interfaceC1838970xqW.LIZ()) == null) {
                        return null;
                    }
                    c1840110xsMLIZ.LJ(this.$contact);
                    return Unit.INSTANCE;
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

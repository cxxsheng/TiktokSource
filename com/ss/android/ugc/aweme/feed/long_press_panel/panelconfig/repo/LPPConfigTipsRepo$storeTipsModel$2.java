package com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.repo;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.repo.LPPConfigTipsRepo$storeTipsModel$2", f = "LPPConfigTipsRepo.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class LPPConfigTipsRepo$storeTipsModel$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Keva>, Object> {
    public int label;
    public final /* synthetic */ LPPConfigTipsRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LPPConfigTipsRepo$storeTipsModel$2(LPPConfigTipsRepo lPPConfigTipsRepo, Continuation<? super LPPConfigTipsRepo$storeTipsModel$2> continuation) {
        super(2, continuation);
        this.this$0 = lPPConfigTipsRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LPPConfigTipsRepo$storeTipsModel$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Keva> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Keva kevaLIZJ = this.this$0.LIZJ();
            try {
                objCreateFailure = GsonUtil.getGson().toJson(new ArrayList(this.this$0.LIZJ.values()), List.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.lon1.pan1.rep3.LPPConfigTipsRepo$storeTipsModel$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            String str = (String) objCreateFailure;
            if (str != null) {
                kevaLIZJ.storeString("lpp_tips_list", str);
            }
            return kevaLIZJ;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

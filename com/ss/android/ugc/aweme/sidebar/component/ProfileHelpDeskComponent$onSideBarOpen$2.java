package com.ss.android.ugc.aweme.sidebar.component;

import X.C084V;
import X.C084W;
import X.C0XP7;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sidebar.component.base.ProfileSideBarApi;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.sidebar.component.ProfileHelpDeskComponent$onSideBarOpen$2", f = "ProfileHelpDeskComponent.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ProfileHelpDeskComponent$onSideBarOpen$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public int label;
    public final /* synthetic */ ProfileHelpDeskComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileHelpDeskComponent$onSideBarOpen$2(ProfileHelpDeskComponent profileHelpDeskComponent, Continuation<? super ProfileHelpDeskComponent$onSideBarOpen$2> continuation) {
        super(2, continuation);
        this.this$0 = profileHelpDeskComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProfileHelpDeskComponent$onSideBarOpen$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        ProfileHelpDeskComponent profileHelpDeskComponent;
        String strLIZ;
        String strLIZ2;
        C084V c084vLIZ;
        C084V c084vLIZ2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    profileHelpDeskComponent = (ProfileHelpDeskComponent) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                profileHelpDeskComponent = this.this$0;
                this.L$0 = profileHelpDeskComponent;
                this.label = 1;
                obj = ProfileSideBarApi.LIZ(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            C084W c084w = (C084W) obj;
            if (c084w != null && (c084vLIZ2 = c084w.LIZ()) != null) {
                strLIZ = c084vLIZ2.LIZ();
            } else {
                strLIZ = null;
            }
            if (!TextUtils.isEmpty(strLIZ)) {
                if (c084w == null || (c084vLIZ = c084w.LIZ()) == null || (strLIZ2 = c084vLIZ.LIZ()) == null) {
                    strLIZ2 = "";
                }
                profileHelpDeskComponent.s = strLIZ2;
            } else {
                C0XP7.LIZIZ.LIZ("ProfileHelpDeskComponent", "fetch schema failed. response:" + c084w);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.si.com3.ProfileHelpDeskComponent$onSideBarOpen$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C0XP7.LIZIZ.LIZIZ("ProfileHelpDeskComponent", "fetch schema failed.", thM1869exceptionOrNullimpl);
        }
        return Unit.INSTANCE;
    }
}

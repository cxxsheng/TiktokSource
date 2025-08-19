package com.ss.android.ugc.aweme.social.relation.avatar.logic;

import X.C536360Ktz;
import X.C536370Ku0;
import X.C536430Ku6;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import bytedance.util.BdFileUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Pair;
import kotlin.Result;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.relation.avatar.logic.AvatarFileSelectEditController$onChoose$1$fileProcessResult$1", f = "AvatarFileSelectEditController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class AvatarFileSelectEditController$onChoose$1$fileProcessResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C536430Ku6>, Object> {
    public final /* synthetic */ Activity $activityContext;
    public final /* synthetic */ C536370Ku0 $fileResult;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvatarFileSelectEditController$onChoose$1$fileProcessResult$1(Activity activity, C536370Ku0 c536370Ku0, Continuation<? super AvatarFileSelectEditController$onChoose$1$fileProcessResult$1> continuation) {
        super(2, continuation);
        this.$activityContext = activity;
        this.$fileResult = c536370Ku0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AvatarFileSelectEditController$onChoose$1$fileProcessResult$1(this.$activityContext, this.$fileResult, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C536430Ku6> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Object objCreateFailure;
        String str;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C536360Ktz c536360Ktz = new C536360Ktz(this.$activityContext, this.$fileResult);
            C536370Ku0 c536370Ku0 = c536360Ktz.LIZIZ;
            boolean z2 = true;
            if (c536370Ku0.LIZIZ == 1) {
                z = true;
            } else {
                z = false;
            }
            Object second = "";
            if (z) {
                Context context = c536360Ktz.LIZ;
                c536370Ku0.getClass();
                Intrinsics.checkNotNullParameter(context, "context");
                if (c536370Ku0.LIZJ.length() > 0) {
                    str = c536370Ku0.LIZJ;
                } else {
                    try {
                        objCreateFailure = BdFileUtils.convertUriToPath(context, Uri.parse(c536370Ku0.LIZLLL));
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.rel1.ava.ava9", "gvalfipat", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    str = (String) objCreateFailure;
                    if (str == null) {
                        str = "";
                    }
                }
                String str2 = c536360Ktz.LIZIZ.LJ;
                Pair pairLIZ = C536360Ktz.LIZ(c536360Ktz.LIZ, str, "head.data");
                boolean zBooleanValue = ((Boolean) pairLIZ.getFirst()).booleanValue();
                String str3 = (String) pairLIZ.getSecond();
                if (zBooleanValue && str2.length() > 0) {
                    Pair pairLIZ2 = C536360Ktz.LIZ(c536360Ktz.LIZ, str2, "head_no_effect.data");
                    if (((Boolean) pairLIZ2.getFirst()).booleanValue()) {
                        second = pairLIZ2.getSecond();
                    }
                }
                if (str3.length() <= 0 || (str2.length() != 0 && ((CharSequence) second).length() <= 0)) {
                    z2 = false;
                }
                return new C536430Ku6(z2, str3, (String) second, false);
            }
            return new C536430Ku6(true, c536370Ku0.LIZLLL, "", true);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

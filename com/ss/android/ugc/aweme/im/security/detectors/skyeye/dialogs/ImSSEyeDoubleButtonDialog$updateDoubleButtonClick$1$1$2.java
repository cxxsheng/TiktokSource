package com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs;

import X.InterfaceC20541715Jk;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.ImSSEyeDoubleButtonDialog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import java.util.Map;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.ImSSEyeDoubleButtonDialog$updateDoubleButtonClick$1$1$2", f = "ImSSEyeDoubleButtonDialog.kt", i = {}, l = {109}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class ImSSEyeDoubleButtonDialog$updateDoubleButtonClick$1$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FragmentActivity $act;
    public final /* synthetic */ int $nextId;
    public final /* synthetic */ List<String> $schemeList;
    public int label;
    public final /* synthetic */ ImSSEyeDoubleButtonDialog this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImSSEyeDoubleButtonDialog$updateDoubleButtonClick$1$1$2(List<String> list, ImSSEyeDoubleButtonDialog imSSEyeDoubleButtonDialog, FragmentActivity fragmentActivity, int i, Continuation<? super ImSSEyeDoubleButtonDialog$updateDoubleButtonClick$1$1$2> continuation) {
        super(2, continuation);
        this.$schemeList = list;
        this.this$0 = imSSEyeDoubleButtonDialog;
        this.$act = fragmentActivity;
        this.$nextId = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImSSEyeDoubleButtonDialog$updateDoubleButtonClick$1$1$2(this.$schemeList, this.this$0, this.$act, this.$nextId, continuation);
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
            IMSecuritySchemeHelper iMSecuritySchemeHelper = IMSecuritySchemeHelper.LIZ;
            List<String> list = this.$schemeList;
            final ImSSEyeDoubleButtonDialog imSSEyeDoubleButtonDialog = this.this$0;
            final FragmentActivity fragmentActivity = this.$act;
            final int i2 = this.$nextId;
            InterfaceC20541715Jk interfaceC20541715Jk = new InterfaceC20541715Jk() { // from class: X.15Jx
                @Override // X.InterfaceC20541715Jk
                public final void LIZ(Map<String, C11A7> rMap) {
                    String strLIZ;
                    Intrinsics.checkNotNullParameter(rMap, "rMap");
                    if (imSSEyeDoubleButtonDialog.isAdded()) {
                        Context context = imSSEyeDoubleButtonDialog.getContext();
                        if (context == null || (strLIZ = C11A6.LIZ(context, rMap)) == null) {
                            strLIZ = "";
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("toast String ");
                        sb.append(strLIZ);
                        IMLog.i(StringBuilderCache.release(sb));
                        if (strLIZ.length() > 0) {
                            C1745020vOz.LJIIIIZZ(fragmentActivity, strLIZ, 0, 12);
                        }
                        ImSSEyeDoubleButtonDialog imSSEyeDoubleButtonDialog2 = imSSEyeDoubleButtonDialog;
                        imSSEyeDoubleButtonDialog2.goNextDialog(fragmentActivity, imSSEyeDoubleButtonDialog2.getCurId(), i2);
                    }
                }
            };
            this.label = 1;
            if (iMSecuritySchemeHelper.LIZIZ(list, interfaceC20541715Jk, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}

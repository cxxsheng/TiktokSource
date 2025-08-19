package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.module;

import X.C1314250kCC;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.model.PreviewVideoConfig;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.viewmodel.VideoSelectVM;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.module.SelectVideoModule$initView$4", f = "SelectVideoModule.kt", i = {}, l = {101}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes22.dex */
public final class SelectVideoModule$initView$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ C1314250kCC this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectVideoModule$initView$4(C1314250kCC c1314250kCC, Continuation<? super SelectVideoModule$initView$4> continuation) {
        super(2, continuation);
        this.this$0 = c1314250kCC;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SelectVideoModule$initView$4(this.this$0, continuation);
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
            C1314250kCC c1314250kCC = this.this$0;
            if (c1314250kCC.j != null) {
                PreviewVideoConfig previewVideoConfig = c1314250kCC.c;
                String str = c1314250kCC.d;
                this.label = 1;
                obj = VideoSelectVM.Yk1(previewVideoConfig, str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        Pair pair = (Pair) obj;
        if (pair != null) {
            C1314250kCC c1314250kCC2 = this.this$0;
            String str2 = (String) pair.getFirst();
            String str3 = (String) pair.getSecond();
            c1314250kCC2.k = true;
            DmtTextView dmtTextView = c1314250kCC2.g;
            if (dmtTextView != null) {
                dmtTextView.setText(str2);
            }
            DmtTextView dmtTextView2 = c1314250kCC2.h;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(str3);
            }
        }
        return Unit.INSTANCE;
    }
}

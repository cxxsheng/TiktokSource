package com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel;

import X.C617950O5m;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.helper.GenerateCoverDiagnoseWithHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel.CoverDiagnosePanelContentView$pollQualityResponse$1", f = "CoverDiagnosePanelContentView.kt", i = {}, l = {195, 199}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CoverDiagnosePanelContentView$pollQualityResponse$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public int label;
    public final /* synthetic */ CoverDiagnosePanelContentView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverDiagnosePanelContentView$pollQualityResponse$1(CoverDiagnosePanelContentView coverDiagnosePanelContentView, Continuation<? super CoverDiagnosePanelContentView$pollQualityResponse$1> continuation) {
        super(2, continuation);
        this.this$0 = coverDiagnosePanelContentView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CoverDiagnosePanelContentView$pollQualityResponse$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel.CoverDiagnosePanelContentView$pollQualityResponse$1$1", f = "CoverDiagnosePanelContentView.kt", i = {}, l = {196}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel.CoverDiagnosePanelContentView$pollQualityResponse$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C617950O5m>, Object> {
        public int label;
        public final /* synthetic */ CoverDiagnosePanelContentView this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CoverDiagnosePanelContentView coverDiagnosePanelContentView, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = coverDiagnosePanelContentView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C617950O5m> continuation) {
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
                CoverDiagnosePanelContentView coverDiagnosePanelContentView = this.this$0;
                GenerateCoverDiagnoseWithHelper generateCoverDiagnoseWithHelper = coverDiagnosePanelContentView.f12441t;
                if (generateCoverDiagnoseWithHelper != null) {
                    long j = coverDiagnosePanelContentView.f;
                    this.label = 1;
                    obj = generateCoverDiagnoseWithHelper.LIZIZ(j, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    return null;
                }
            }
            return obj;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel.CoverDiagnosePanelContentView$pollQualityResponse$1$2", f = "CoverDiagnosePanelContentView.kt", i = {}, l = {CameraPositionSearchWaitTime.DEFAULT}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel.CoverDiagnosePanelContentView$pollQualityResponse$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C617950O5m>, Object> {
        public int label;
        public final /* synthetic */ CoverDiagnosePanelContentView this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(CoverDiagnosePanelContentView coverDiagnosePanelContentView, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = coverDiagnosePanelContentView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C617950O5m> continuation) {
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
                CoverDiagnosePanelContentView coverDiagnosePanelContentView = this.this$0;
                String str = coverDiagnosePanelContentView.s;
                this.label = 1;
                obj = coverDiagnosePanelContentView.T1(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f4  */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.03yc, android.view.View, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel.CoverDiagnosePanelContentView$pollQualityResponse$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

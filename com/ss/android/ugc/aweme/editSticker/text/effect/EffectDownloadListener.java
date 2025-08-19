package com.ss.android.ugc.aweme.editSticker.text.effect;

import X.C0L6V;
import X.C1FSL;
import X.C1FSO;
import X.C1FSP;
import X.C1FSQ;
import X.C744200T1b;
import X.C744690T2y;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.editSticker.downloader.persistence.PrioritySerialTaskScheduler;
import com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextBean;
import com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextFontBean;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes47.dex */
public final class EffectDownloadListener<T extends C744200T1b> extends C0L6V {
    public final C1FSQ<T, Void> a;
    public final Function2<T, Continuation<? super Unit>, Object> b;
    public final C1FSO<T, Void> c;
    public final Lazy d;

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onSuccessed(DownloadInfo downloadInfo) {
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.d.getValue(), null, null, new AnonymousClass1(this, null), 3, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.editSticker.text.effect.EffectDownloadListener$onSuccessed$1", f = "EffectTextResDownloader.kt", i = {}, l = {BaseNotice.CREATOR, IMOptSubThreadExperiment.ALL_OPEN}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.editSticker.text.effect.EffectDownloadListener$onSuccessed$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ EffectDownloadListener<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(EffectDownloadListener<T> effectDownloadListener, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = effectDownloadListener;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r4.label
                r2 = 2
                r1 = 1
                if (r0 == 0) goto L45
                if (r0 == r1) goto L5b
                if (r0 != r2) goto L71
                kotlin.ResultKt.throwOnFailure(r5)
            L11:
                com.ss.android.ugc.aweme.editSticker.text.effect.EffectDownloadListener<T extends X.0T1b> r0 = r4.this$0
                X.1FSQ<T extends X.0T1b, java.lang.Void> r1 = r0.a
                r0 = 3
                r1.LIZ(r0)
                com.ss.android.ugc.aweme.editSticker.text.effect.EffectDownloadListener<T extends X.0T1b> r2 = r4.this$0
                X.1FSQ<T extends X.0T1b, java.lang.Void> r1 = r2.a
                r0 = 0
                r1.LJFF = r0
                X.1FSO<T extends X.0T1b, java.lang.Void> r0 = r2.c
                r0.LIZ(r1)
                com.ss.android.ugc.aweme.editSticker.text.effect.EffectDownloadListener<T extends X.0T1b> r0 = r4.this$0
                X.1FSQ<T extends X.0T1b, java.lang.Void> r0 = r0.a
                Param r1 = r0.LIZIZ
                boolean r0 = r1 instanceof com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextBean
                if (r0 == 0) goto L39
                X.1FSP r0 = X.C744690T2y.LIZJ
                if (r0 == 0) goto L36
                r0.LIZIZ()
            L36:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L39:
                boolean r0 = r1 instanceof com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextFontBean
                if (r0 == 0) goto L36
                X.1FSP r0 = X.C744690T2y.LIZJ
                if (r0 == 0) goto L36
                r0.LIZJ()
                goto L36
            L45:
                kotlin.ResultKt.throwOnFailure(r5)
                com.ss.android.ugc.aweme.editSticker.text.effect.EffectDownloadListener<T extends X.0T1b> r0 = r4.this$0
                X.1FSQ<T extends X.0T1b, java.lang.Void> r0 = r0.a
                Param r0 = r0.LIZIZ
                X.0T1b r0 = (X.C744200T1b) r0
                com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.LIZ
                r4.label = r1
                java.lang.Object r0 = com.ss.android.ugc.aweme.editSticker.effectPlatform.EffectExtKt.LIZJ(r0, r4)
                if (r0 != r3) goto L5e
                return r3
            L5b:
                kotlin.ResultKt.throwOnFailure(r5)
            L5e:
                com.ss.android.ugc.aweme.editSticker.text.effect.EffectDownloadListener<T extends X.0T1b> r0 = r4.this$0
                kotlin.jvm.functions.Function2<T extends X.0T1b, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = r0.b
                if (r1 == 0) goto L11
                X.1FSQ<T extends X.0T1b, java.lang.Void> r0 = r0.a
                Param r0 = r0.LIZIZ
                r4.label = r2
                java.lang.Object r0 = r1.invoke(r0, r4)
                if (r0 != r3) goto L11
                return r3
            L71:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.editSticker.text.effect.EffectDownloadListener.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
        String message;
        C1FSP c1fsp;
        this.a.LIZ(4);
        C1FSQ<T, Void> c1fsq = this.a;
        if (baseException != null) {
            message = baseException.getMessage();
        } else {
            message = null;
        }
        new C1FSL(baseException, -1, message);
        c1fsq.getClass();
        this.c.LIZIZ(this.a);
        T t2 = this.a.LIZIZ;
        if (t2 instanceof EffectTextBean) {
            C1FSP c1fsp2 = C744690T2y.LIZJ;
            if (c1fsp2 != null) {
                c1fsp2.LIZ(t2.LIZ.getEffectId(), baseException);
                return;
            }
            return;
        }
        if (!(t2 instanceof EffectTextFontBean) || (c1fsp = C744690T2y.LIZJ) == null) {
            return;
        }
        c1fsp.LIZLLL(t2.LIZ.getEffectId(), baseException);
    }

    public EffectDownloadListener(C1FSQ task, Function2 function2, PrioritySerialTaskScheduler callback) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = task;
        this.b = function2;
        this.c = callback;
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(35));
    }
}

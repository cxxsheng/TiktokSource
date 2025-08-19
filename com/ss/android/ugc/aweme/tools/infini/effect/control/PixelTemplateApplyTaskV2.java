package com.ss.android.ugc.aweme.tools.infini.effect.control;

import X.C0U7G;
import X.C0U7U;
import X.C429930Gmi;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PixelTemplateApplyTaskV2 implements C0U7U {
    public final LifecycleOwner LIZ;
    public final InterfaceC741680SwN LIZIZ;
    public final ObjectContainer LIZJ;
    public final PackEditorRuntime LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;

    @Override // X.C0U7U
    public final void cancel() {
    }

    public final InterfaceC756950Tfu LIZJ() {
        return (InterfaceC756950Tfu) this.LJ.getValue();
    }

    public PixelTemplateApplyTaskV2(LifecycleOwner lifecycleOwner, InterfaceC741680SwN pack, ObjectContainer diContainer) {
        MutableLiveData mutableLiveDataSA0;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = pack;
        this.LIZJ = diContainer;
        this.LIZLLL = pack.getEditor();
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 507));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 506));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 509));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 505));
        this.LJII = lazy;
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 508));
        C0U7G c0u7g = (C0U7G) lazy.getValue();
        if (c0u7g != null && (mutableLiveDataSA0 = c0u7g.SA0()) != null) {
            mutableLiveDataSA0.observe(lifecycleOwner, new C429930Gmi(new ALambdaS902S0100000_18(this, 549)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(com.bytedance.ies.nle.editor_jni.NLEModel r12, com.ss.android.ugc.aweme.sticker.template.GenericTemplate r13, kotlin.coroutines.Continuation<? super java.lang.Boolean> r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof com.ss.android.ugc.aweme.tools.infini.effect.control.PixelTemplateApplyTaskV2$checkAIGCImage$1
            r9 = r11
            if (r0 == 0) goto L76
            r4 = r14
            com.ss.android.ugc.aweme.tools.infini.effect.control.PixelTemplateApplyTaskV2$checkAIGCImage$1 r4 = (com.ss.android.ugc.aweme.tools.infini.effect.control.PixelTemplateApplyTaskV2$checkAIGCImage$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L76
            int r2 = r2 - r1
            r4.label = r2
        L13:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L2e
            if (r0 != r2) goto L7c
            kotlin.ResultKt.throwOnFailure(r1)
        L23:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r0 = r1.booleanValue()
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            return r0
        L2e:
            kotlin.ResultKt.throwOnFailure(r1)
            boolean r0 = X.C0U83.LIZLLL(r13)
            if (r0 == 0) goto L84
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r1 = r13.getGenericTemplateModel()
            r10 = 0
            if (r1 == 0) goto L74
            r0 = 0
            java.util.List r7 = com.ss.android.ugc.aweme.tools.infini.launch.PixelPlasticPackComposer2NLEModelKt.LIZJ(r1, r0)
        L43:
            r4.label = r2
            kotlin.coroutines.SafeContinuation r8 = new kotlin.coroutines.SafeContinuation
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r4)
            r8.<init>(r0)
            if (r7 != 0) goto L6a
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
            kotlin.Result.m1866constructorimpl(r0)
            r8.resumeWith(r0)
        L5a:
            java.lang.Object r1 = r8.getOrThrow()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto L67
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r4)
        L67:
            if (r1 != r3) goto L23
            return r3
        L6a:
            com.ss.android.ugc.aweme.tools.infini.effect.control.PixelTemplateApplyTaskV2$detectFace$2$1 r5 = new com.ss.android.ugc.aweme.tools.infini.effect.control.PixelTemplateApplyTaskV2$detectFace$2$1
            r6 = r12
            r5.<init>(r6, r7, r8, r9, r10)
            kotlinx.coroutines.BuildersKt.runBlocking$default(r10, r5, r2, r10)
            goto L5a
        L74:
            r7 = r10
            goto L43
        L76:
            com.ss.android.ugc.aweme.tools.infini.effect.control.PixelTemplateApplyTaskV2$checkAIGCImage$1 r4 = new com.ss.android.ugc.aweme.tools.infini.effect.control.PixelTemplateApplyTaskV2$checkAIGCImage$1
            r4.<init>(r9, r14)
            goto L13
        L7c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L84:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.control.PixelTemplateApplyTaskV2.LIZIZ(com.bytedance.ies.nle.editor_jni.NLEModel, com.ss.android.ugc.aweme.sticker.template.GenericTemplate, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0072  */
    @Override // X.C0U7U
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.sticker.template.GenericTemplate r21, com.ss.android.ugc.aweme.sticker.template.GenericTemplate r22, X.InterfaceC771180U6v r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.control.PixelTemplateApplyTaskV2.LIZ(com.ss.android.ugc.aweme.sticker.template.GenericTemplate, com.ss.android.ugc.aweme.sticker.template.GenericTemplate, X.0U6v, boolean):void");
    }
}

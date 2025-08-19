package com.ss.android.ugc.aweme.photo.jump.tasks;

import X.C1339120kqJ;
import X.C1759690vme;
import X.C698100RJt;
import X.C698110RJu;
import X.InterfaceC1756390vhK;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.photo.jump.tasks.HDRenderFrameTask;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.vesdk.VEGetFrameSettings;
import com.ss.android.vesdk.VEQualityScoreType;
import com.ss.android.vesdk.VESize;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.photo.jump.tasks.HDRenderFrameTask$run$1$hdPhotoResult$1$1", f = "HDRenderFrameTask.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class HDRenderFrameTask$run$1$hdPhotoResult$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C698100RJt>, Object> {
    public final /* synthetic */ VEFrame $frame;
    public final /* synthetic */ C698110RJu $hdPhotoVEFrame;
    public final /* synthetic */ String $photoPath;
    public final /* synthetic */ ShortVideoContext $shortVideoContext;
    public final /* synthetic */ VESize $targetResolution;
    public final /* synthetic */ boolean $useGLCache;
    public int label;
    public final /* synthetic */ HDRenderFrameTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HDRenderFrameTask$run$1$hdPhotoResult$1$1(HDRenderFrameTask hDRenderFrameTask, VEFrame vEFrame, String str, VESize vESize, boolean z, ShortVideoContext shortVideoContext, C698110RJu c698110RJu, Continuation<? super HDRenderFrameTask$run$1$hdPhotoResult$1$1> continuation) {
        super(2, continuation);
        this.this$0 = hDRenderFrameTask;
        this.$frame = vEFrame;
        this.$photoPath = str;
        this.$targetResolution = vESize;
        this.$useGLCache = z;
        this.$shortVideoContext = shortVideoContext;
        this.$hdPhotoVEFrame = c698110RJu;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HDRenderFrameTask$run$1$hdPhotoResult$1$1(this.this$0, this.$frame, this.$photoPath, this.$targetResolution, this.$useGLCache, this.$shortVideoContext, this.$hdPhotoVEFrame, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C698100RJt> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object orThrow = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(orThrow);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(orThrow);
            final HDRenderFrameTask hDRenderFrameTask = this.this$0;
            final VEFrame vEFrame = this.$frame;
            final String str = this.$photoPath;
            final VESize vESize = this.$targetResolution;
            boolean z = this.$useGLCache;
            final String str2 = this.$shortVideoContext.F;
            Intrinsics.checkNotNullExpressionValue(str2, "getCreationId(...)");
            this.label = 1;
            hDRenderFrameTask.getClass();
            final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HDRenderFrameTask start render, useGLCache: ");
            sb.append(z);
            sb.append(", photoPath: ");
            sb.append(str);
            ToolsLogUtil.i(c1339120kqJ, "PhotoShoot", StringBuilderCache.release(sb));
            final long jCurrentTimeMillis = System.currentTimeMillis();
            if (z) {
                ToolsLogUtil.i(c1339120kqJ, "PhotoShoot", "HDRenderFrameTask start render by gl cache");
                hDRenderFrameTask.LIZLLL();
                IEffectController iEffectController = hDRenderFrameTask.a;
                if (iEffectController != null) {
                    C1759690vme c1759690vme = new C1759690vme();
                    VEGetFrameSettings vEGetFrameSettings = c1759690vme.LIZ;
                    vEGetFrameSettings.LIZIZ = vESize;
                    vEGetFrameSettings.LIZ = VEGetFrameSettings.VEGetFrameType.RENDER_PICTURE_MODE;
                    vEGetFrameSettings.LJ = VEGetFrameSettings.VEGetFrameEffectType.FULL_EFFECT;
                    vEGetFrameSettings.LJI = VEGetFrameSettings.VEGetFrameFitMode.CENTER_CROP;
                    vEGetFrameSettings.LJFF = false;
                    boolean zIsFromFrontCamera = vEFrame.isFromFrontCamera();
                    VEGetFrameSettings vEGetFrameSettings2 = c1759690vme.LIZ;
                    vEGetFrameSettings2.LJJI = zIsFromFrontCamera ? 1 : 0;
                    vEGetFrameSettings2.LJIIZILJ = VEGetFrameSettings.VEResultType.TEXTURE;
                    vEGetFrameSettings2.LJIJI = str;
                    vEGetFrameSettings2.LJII = new InterfaceC1756390vhK(str, jCurrentTimeMillis, safeContinuation, vEFrame, vESize, str2) { // from class: X.0RLu
                        public final /* synthetic */ String LIZIZ;
                        public final /* synthetic */ long LIZJ;
                        public final /* synthetic */ Continuation<C698100RJt> LIZLLL;
                        public final /* synthetic */ VEFrame LJ;
                        public final /* synthetic */ VESize LJFF;

                        @Override // X.InterfaceC1756390vhK
                        public final void LIZ(VEFrame vEFrame2, int i2) {
                            VEFrame.FrameBase frame;
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("HDRenderFrameTask sharedTexRenderFrame, VEFrame: ");
                            sb2.append(vEFrame2);
                            sb2.append(", ret: ");
                            sb2.append(i2);
                            ToolsLogUtil.i(c1339120kqJ2, "PhotoShoot", StringBuilderCache.release(sb2));
                            if (vEFrame2 != null) {
                                frame = vEFrame2.getFrame();
                            } else {
                                frame = null;
                            }
                            if (frame instanceof VEFrame.TextureDescFrame) {
                                Continuation<C698100RJt> continuation = this.LIZLLL;
                                int width = vEFrame2.getWidth();
                                int height = vEFrame2.getHeight();
                                String str3 = this.LIZIZ;
                                VEFrame.FrameBase frame2 = vEFrame2.getFrame();
                                Intrinsics.checkNotNull(frame2, "null cannot be cast to non-null type com.ss.android.ttve.model.VEFrame.TextureDescFrame");
                                String str4 = ((VEFrame.TextureDescFrame) frame2).a;
                                long j = this.LIZJ;
                                C698100RJt c698100RJt = new C698100RJt(width, height, str3, null, str4, "gl_cache", j, jCurrentTimeMillis2, jCurrentTimeMillis2 - j);
                                Result.m1866constructorimpl(c698100RJt);
                                continuation.resumeWith(c698100RJt);
                                return;
                            }
                            this.LIZ.LJI(this.LJ, this.LIZIZ, this.LJFF, this.LIZJ, this.LIZLLL);
                        }

                        @Override // X.InterfaceC1756390vhK
                        public final void onResult(int[] iArr, int i2, int i3) {
                            HDRenderFrameTask hDRenderFrameTask2 = this.LIZ;
                            String str3 = this.LIZIZ;
                            long j = this.LIZJ;
                            Continuation<C698100RJt> continuation = this.LIZLLL;
                            hDRenderFrameTask2.getClass();
                            HDRenderFrameTask.LJ(iArr, i2, i3, str3, j, continuation);
                        }
                    };
                    if (StringExtKt.isNotNullOrEmpty(HDRenderFrameTask.LJFF())) {
                        VEQualityScoreType vEQualityScoreType = VEQualityScoreType.VQScoreOmni;
                        String strLJFF = HDRenderFrameTask.LJFF();
                        VEGetFrameSettings vEGetFrameSettings3 = c1759690vme.LIZ;
                        vEGetFrameSettings3.LJJIII = vEQualityScoreType;
                        vEGetFrameSettings3.LJJIIJ = str;
                        vEGetFrameSettings3.LJJIIJZLJL = strLJFF;
                    }
                    VEGetFrameSettings vEGetFrameSettings4 = c1759690vme.LIZ;
                    Intrinsics.checkNotNullExpressionValue(vEGetFrameSettings4, "build(...)");
                    iEffectController.LJIL(vEFrame, vEGetFrameSettings4);
                }
            } else {
                ToolsLogUtil.i(c1339120kqJ, "PhotoShoot", "HDRenderFrameTask start render");
                hDRenderFrameTask.LJI(vEFrame, str, vESize, jCurrentTimeMillis, safeContinuation);
            }
            orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (orThrow == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C698100RJt c698100RJt = (C698100RJt) orThrow;
        if (c698100RJt != null) {
            c698100RJt.LJIIIZ = this.$hdPhotoVEFrame.LJFF;
            return c698100RJt;
        }
        return null;
    }
}

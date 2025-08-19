package com.ss.android.ugc.aweme.tools.imagetemplate;

import X.C0SD9;
import X.C0U52;
import X.C0UBI;
import X.C0UBK;
import X.C0UC3;
import X.C719870S5m;
import android.os.Handler;
import com.bytedance.ies.nleimage.jni.RedrawCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.imgtemplate.ExtraData;
import com.ss.android.ugc.aweme.tools.imagetemplate.SimpleImageTemplateComponent;
import com.ss.android.ugc.aweme.tools.imagetemplate.bean.TemplateData;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.ImageTemplateUtils;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.MobHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.imagetemplate.SimpleImageTemplateComponent$realApplyTemplateOpti$1", f = "SimpleImageTemplateComponent.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 3, 3}, l = {196, 197, 201, 201, 202}, m = "invokeSuspend", n = {"mediaId", "templateId", "adjustJob", "templateDownloadJob", "start", "mediaId", "templateId", "adjustJob", "start", "mediaId", "templateId", "mediaId", "templateId"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes5.dex */
public final class SimpleImageTemplateComponent$realApplyTemplateOpti$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0UC3<Boolean> $callback;
    public final /* synthetic */ String $imgUri;
    public final /* synthetic */ C0U52 $template;
    public long J$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public final /* synthetic */ SimpleImageTemplateComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleImageTemplateComponent$realApplyTemplateOpti$1(C0U52 c0u52, SimpleImageTemplateComponent simpleImageTemplateComponent, String str, C0UC3<Boolean> c0uc3, Continuation<? super SimpleImageTemplateComponent$realApplyTemplateOpti$1> continuation) {
        super(2, continuation);
        this.$template = c0u52;
        this.this$0 = simpleImageTemplateComponent;
        this.$imgUri = str;
        this.$callback = c0uc3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SimpleImageTemplateComponent$realApplyTemplateOpti$1 simpleImageTemplateComponent$realApplyTemplateOpti$1 = new SimpleImageTemplateComponent$realApplyTemplateOpti$1(this.$template, this.this$0, this.$imgUri, this.$callback, continuation);
        simpleImageTemplateComponent$realApplyTemplateOpti$1.L$0 = obj;
        return simpleImageTemplateComponent$realApplyTemplateOpti$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.imagetemplate.SimpleImageTemplateComponent$realApplyTemplateOpti$1$1", f = "SimpleImageTemplateComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.imagetemplate.SimpleImageTemplateComponent$realApplyTemplateOpti$1$1, reason: invalid class name */
    /* loaded from: classes11.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C0UC3<Boolean> $callback;
        public final /* synthetic */ C0UBK $data;
        public final /* synthetic */ String $mediaId;
        public final /* synthetic */ String $templateId;
        public int label;
        public final /* synthetic */ SimpleImageTemplateComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SimpleImageTemplateComponent simpleImageTemplateComponent, String str, String str2, C0UBK c0ubk, C0UC3<Boolean> c0uc3, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = simpleImageTemplateComponent;
            this.$templateId = str;
            this.$mediaId = str2;
            this.$data = c0ubk;
            this.$callback = c0uc3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$templateId, this.$mediaId, this.$data, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String enterFrom;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                final SimpleImageTemplateComponent simpleImageTemplateComponent = this.this$0;
                final TemplateData templateData = new TemplateData(this.$templateId, this.$mediaId);
                C0UBK c0ubk = this.$data;
                C0UC3<Boolean> c0uc3 = this.$callback;
                final C0SD9 c0sd9Invoke = simpleImageTemplateComponent.d.LIZJ().invoke();
                if (c0sd9Invoke != null) {
                    if (c0ubk != null && c0sd9Invoke.LJIIIIZZ()) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        String str = simpleImageTemplateComponent.u0().LIZIZ;
                        simpleImageTemplateComponent.u0().LIZIZ = c0ubk.LIZIZ;
                        boolean zLJIILIIL = c0sd9Invoke.LJIILIIL(c0ubk.LIZ);
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        String templateId = templateData.getTemplateId();
                        ExtraData extraData = simpleImageTemplateComponent.c.getExtraData();
                        if (extraData != null) {
                            enterFrom = extraData.getEnterFrom();
                        } else {
                            enterFrom = null;
                        }
                        MobHelper.LJIILJJIL(jCurrentTimeMillis2, templateId, enterFrom);
                        ImageTemplateUtils.LIZ.getClass();
                        C0UBI c0ubi = ImageTemplateUtils.LIZIZ;
                        System.currentTimeMillis();
                        c0ubi.getClass();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[TemplateComponent:readApplyTemplate] click to apply cost:");
                        sb.append(System.currentTimeMillis() - c0ubi.LIZ);
                        ImageTemplateUtils.LJI(StringBuilderCache.release(sb));
                        final long jCurrentTimeMillis3 = System.currentTimeMillis();
                        if (zLJIILIIL) {
                            ((Handler) simpleImageTemplateComponent.g.getValue()).post(new Runnable() { // from class: X.0UBy
                                public CallbackRunnable _d_p;

                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r0v5, types: [X.0UBz] */
                                @Override // java.lang.Runnable
                                public final void run() {
                                    long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                    ImageTemplateUtils.LIZ.getClass();
                                    ImageTemplateUtils.LIZIZ.getClass();
                                    C544310LGg c544310LGg = C544310LGg.LIZJ;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("[TemplateComponent:readApplyTemplate] post cost:");
                                    sb2.append(jCurrentTimeMillis4);
                                    c544310LGg.LIZ(StringBuilderCache.release(sb2));
                                    final long jCurrentTimeMillis5 = System.currentTimeMillis();
                                    final C0SD9 c0sd9 = c0sd9Invoke;
                                    final long j = jCurrentTimeMillis3;
                                    final TemplateData templateData2 = templateData;
                                    final SimpleImageTemplateComponent simpleImageTemplateComponent2 = simpleImageTemplateComponent;
                                    c0sd9.LJJIIZ(new RedrawCallback() { // from class: X.0UBz
                                        @Override // com.bytedance.ies.nleimage.jni.RedrawCallback
                                        public final void onRedrawFinish(String str2) {
                                            String enterFrom2;
                                            long jCurrentTimeMillis6 = System.currentTimeMillis() - j;
                                            long jCurrentTimeMillis7 = System.currentTimeMillis() - jCurrentTimeMillis5;
                                            ImageTemplateUtils.LIZ.getClass();
                                            C0UBI c0ubi2 = ImageTemplateUtils.LIZIZ;
                                            c0ubi2.getClass();
                                            C544310LGg c544310LGg2 = C544310LGg.LIZJ;
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("[TemplateComponent:readApplyTemplate] redraw cost:");
                                            sb3.append(jCurrentTimeMillis7);
                                            c544310LGg2.LIZ(StringBuilderCache.release(sb3));
                                            String templateId2 = templateData2.getTemplateId();
                                            ExtraData extraData2 = simpleImageTemplateComponent2.c.getExtraData();
                                            String enterFrom3 = null;
                                            if (extraData2 != null) {
                                                enterFrom2 = extraData2.getEnterFrom();
                                            } else {
                                                enterFrom2 = null;
                                            }
                                            MobHelper.LJIJ(jCurrentTimeMillis6, templateId2, enterFrom2, c0sd9);
                                            long jCurrentTimeMillis8 = System.currentTimeMillis() - c0ubi2.LIZ;
                                            c0ubi2.getClass();
                                            String templateId3 = templateData2.getTemplateId();
                                            ExtraData extraData3 = simpleImageTemplateComponent2.c.getExtraData();
                                            if (extraData3 != null) {
                                                enterFrom3 = extraData3.getEnterFrom();
                                            }
                                            MobHelper.LJIJI(jCurrentTimeMillis8, templateId3, enterFrom3);
                                        }
                                    });
                                    c0sd9Invoke.LJIIJ(false);
                                }
                            });
                            simpleImageTemplateComponent.l = templateData;
                        } else {
                            simpleImageTemplateComponent.u0().LIZIZ = str;
                            C719870S5m c719870S5m = C719870S5m.LIZJ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("apply ImageTemplate = ");
                            sb2.append(templateData.getTemplateId());
                            sb2.append(" failed, due to imageEditor applyTemplate failed.");
                            c719870S5m.LJ(StringBuilderCache.release(sb2));
                        }
                        c0uc3.onComplete(Boolean.valueOf(zLJIILIIL));
                    } else {
                        C719870S5m c719870S5m2 = C719870S5m.LIZJ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("apply ImageTemplate = ");
                        sb3.append(templateData.getTemplateId());
                        sb3.append(" failed, due to imageEditor is not usable or result is null.");
                        c719870S5m2.LJ(StringBuilderCache.release(sb3));
                        c0uc3.onComplete(Boolean.FALSE);
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x014e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0168 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0192 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.imagetemplate.SimpleImageTemplateComponent$realApplyTemplateOpti$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

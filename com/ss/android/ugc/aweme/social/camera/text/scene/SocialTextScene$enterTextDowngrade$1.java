package com.ss.android.ugc.aweme.social.camera.text.scene;

import com.ss.android.ugc.aweme.social.camera.text.SocialTextBgFileUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.camera.text.scene.SocialTextScene$enterTextDowngrade$1", f = "SocialTextScene.kt", i = {}, l = {93, 97}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class SocialTextScene$enterTextDowngrade$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ SocialTextScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialTextScene$enterTextDowngrade$1(SocialTextScene socialTextScene, Continuation<? super SocialTextScene$enterTextDowngrade$1> continuation) {
        super(2, continuation);
        this.this$0 = socialTextScene;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SocialTextScene$enterTextDowngrade$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.social.camera.text.scene.SocialTextScene$enterTextDowngrade$1$1", f = "SocialTextScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.social.camera.text.scene.SocialTextScene$enterTextDowngrade$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ SocialTextScene this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SocialTextScene socialTextScene, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = socialTextScene;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                SocialTextScene socialTextScene = this.this$0;
                socialTextScene.getClass();
                if (!SocialTextBgFileUtil.LIZ()) {
                    SocialTextBgFileUtil.LIZIZ(socialTextScene.getActivity());
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ac  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            r3 = 0
            r4 = 2
            r1 = 1
            if (r0 == 0) goto Laf
            if (r0 == r1) goto Lbd
            if (r0 != r4) goto Ldf
            kotlin.ResultKt.throwOnFailure(r9)
        L12:
            com.ss.android.ugc.aweme.social.camera.text.scene.SocialTextScene r7 = r8.this$0
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r7.getShortVideoContext()
            if (r0 == 0) goto Lac
            com.ss.android.ugc.aweme.services.composer.common.Creation r0 = r0.U6
            if (r0 == 0) goto Lac
            com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig r0 = r0.getFeatureConfig()
            if (r0 == 0) goto Lac
            java.lang.Boolean r4 = r0.getInMainShoot()
        L28:
            X.0Tfl r2 = X.C756860Tfl.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "SocialTextScene, enterTextDirect, inMainShoot = "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ", creationId = "
            r1.append(r0)
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r7.getShortVideoContext()
            if (r0 == 0) goto Laa
            java.lang.String r0 = r0.F
        L43:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1G59.LJIILIIL(r2, r0)
            android.app.Activity r6 = r7.getActivity()
            if (r6 == 0) goto La5
            X.1Cz3 r0 = X.C2252381Cz3.LIZIZ
            X.0GZq r5 = r0.LIZJ()
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r7.getShortVideoContext()
            java.lang.String r4 = ""
            if (r0 == 0) goto L6d
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r0.getEditReportModel()
            if (r0 == 0) goto L6d
            java.lang.String r2 = r0.getEnterFrom()
            if (r2 != 0) goto L6e
        L6d:
            r2 = r4
        L6e:
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r7.getShortVideoContext()
            if (r0 == 0) goto L81
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r0.getEditReportModel()
            if (r0 == 0) goto L81
            java.lang.String r0 = r0.getShootWay()
            if (r0 == 0) goto L81
            r4 = r0
        L81:
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r7.getShortVideoContext()
            if (r0 == 0) goto La8
            java.lang.String r1 = r0.F
        L89:
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r7.getShortVideoContext()
            if (r0 == 0) goto L9d
            com.ss.android.ugc.aweme.services.composer.common.Creation r0 = r0.U6
            if (r0 == 0) goto L9d
            com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig r0 = r0.getFeatureConfig()
            if (r0 == 0) goto L9d
            java.lang.Boolean r3 = r0.getInMainShoot()
        L9d:
            X.0GZk r0 = new X.0GZk
            r0.<init>(r4, r2, r1, r3)
            r5.LJI(r6, r0)
        La5:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        La8:
            r1 = r3
            goto L89
        Laa:
            r0 = r3
            goto L43
        Lac:
            r4 = r3
            goto L28
        Laf:
            kotlin.ResultKt.throwOnFailure(r9)
            com.ss.android.ugc.aweme.social.camera.text.scene.SocialTextScene r0 = r8.this$0
            r8.label = r1
            java.lang.Object r9 = r0.LLJJJIL(r8)
            if (r9 != r5) goto Lc0
            return r5
        Lbd:
            kotlin.ResultKt.throwOnFailure(r9)
        Lc0:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r0 = r9.booleanValue()
            if (r0 == 0) goto Lcb
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lcb:
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.social.camera.text.scene.SocialTextScene$enterTextDowngrade$1$1 r1 = new com.ss.android.ugc.aweme.social.camera.text.scene.SocialTextScene$enterTextDowngrade$1$1
            com.ss.android.ugc.aweme.social.camera.text.scene.SocialTextScene r0 = r8.this$0
            r1.<init>(r0, r3)
            r8.label = r4
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r8)
            if (r0 != r5) goto L12
            return r5
        Ldf:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.camera.text.scene.SocialTextScene$enterTextDowngrade$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

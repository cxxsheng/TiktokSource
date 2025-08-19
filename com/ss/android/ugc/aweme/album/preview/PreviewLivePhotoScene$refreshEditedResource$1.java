package com.ss.android.ugc.aweme.album.preview;

import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.creativex.mediaimport.widget.gesture.ScaleGestureLayout;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene$refreshEditedResource$1", f = "PreviewLivePhotoScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class PreviewLivePhotoScene$refreshEditedResource$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ PreviewLivePhotoScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewLivePhotoScene$refreshEditedResource$1(PreviewLivePhotoScene previewLivePhotoScene, Continuation<? super PreviewLivePhotoScene$refreshEditedResource$1> continuation) {
        super(2, continuation);
        this.this$0 = previewLivePhotoScene;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PreviewLivePhotoScene$refreshEditedResource$1 previewLivePhotoScene$refreshEditedResource$1 = new PreviewLivePhotoScene$refreshEditedResource$1(this.this$0, continuation);
        previewLivePhotoScene$refreshEditedResource$1.L$0 = obj;
        return previewLivePhotoScene$refreshEditedResource$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene$refreshEditedResource$1$1", f = "PreviewLivePhotoScene.kt", i = {}, l = {446}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene$refreshEditedResource$1$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ PreviewLivePhotoScene this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PreviewLivePhotoScene previewLivePhotoScene, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = previewLivePhotoScene;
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
                this.this$0.LLLILZLLLI();
                MainCoroutineDispatcher main = Dispatchers.getMain();
                C02221 c02221 = new C02221(this.this$0, null);
                this.label = 1;
                if (BuildersKt.withContext(main, c02221, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene$refreshEditedResource$1$1$1", f = "PreviewLivePhotoScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene$refreshEditedResource$1$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C02221 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int label;
            public final /* synthetic */ PreviewLivePhotoScene this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02221(PreviewLivePhotoScene previewLivePhotoScene, Continuation<? super C02221> continuation) {
                super(2, continuation);
                this.this$0 = previewLivePhotoScene;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02221(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Removed duplicated region for block: B:18:0x0066  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x0078  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                /*
                    r2 = this;
                    kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r0 = r2.label
                    if (r0 != 0) goto L82
                    kotlin.ResultKt.throwOnFailure(r3)
                    com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene r0 = r2.this$0
                    r0.LLLJL()
                    com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene r0 = r2.this$0
                    com.facebook.drawee.view.SimpleDraweeView r0 = r0.LLLIIIIL()
                    r1 = 0
                    r0.setVisibility(r1)
                    boolean r0 = com.ss.android.ugc.aweme.album.settings.AlbumChangeLivePhotoState.LIZ()
                    if (r0 == 0) goto L34
                    com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene r0 = r2.this$0
                    r0.LLLILZJ()
                    com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene r0 = r2.this$0
                    r0.LLLJIL()
                    com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene r0 = r2.this$0
                    android.view.View r0 = r0.LLJLLIL()
                    if (r0 == 0) goto L34
                    r0.setVisibility(r1)
                L34:
                    com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene r0 = r2.this$0
                    android.view.TextureView r0 = r0.LLLII()
                    r0.setVisibility(r1)
                    com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene r0 = r2.this$0
                    com.ss.ttvideoengine.TTVideoEngine r1 = r0.LLLIIL()
                    com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene r0 = r2.this$0
                    java.lang.String r0 = r0.LLLIILIL()
                    r1.setLocalURL(r0)
                    com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene r0 = r2.this$0
                    boolean r0 = r0.getUserVisibleHint()
                    if (r0 == 0) goto L78
                    boolean r0 = com.ss.android.ugc.aweme.album.settings.AlbumChangeLivePhotoState.LIZ()
                    if (r0 == 0) goto L66
                    com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene r0 = r2.this$0
                    com.ss.android.ugc.aweme.album.model.MyMediaModel r0 = r0.b
                    if (r0 == 0) goto L76
                    com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode r1 = r0.y
                L62:
                    com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode r0 = com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode.LIVE
                    if (r1 == r0) goto L6c
                L66:
                    boolean r0 = com.ss.android.ugc.aweme.album.settings.AlbumChangeLivePhotoState.LIZ()
                    if (r0 != 0) goto L78
                L6c:
                    com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene r1 = r2.this$0
                    java.lang.String r0 = "refreshEditedResource"
                    r1.LLJJL(r0)
                L73:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                L76:
                    r1 = 0
                    goto L62
                L78:
                    com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene r0 = r2.this$0
                    com.ss.ttvideoengine.TTVideoEngine r0 = r0.LLLIIL()
                    r0.prepare()
                    goto L73
                L82:
                    java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r1.<init>(r0)
                    throw r1
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene$refreshEditedResource$1.AnonymousClass1.C02221.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            PreviewLivePhotoScene previewLivePhotoScene = this.this$0;
            previewLivePhotoScene.x = null;
            previewLivePhotoScene.LLLII().setVisibility(8);
            this.this$0.LLLIIIIL().setVisibility(8);
            View viewLLJLLIL = this.this$0.LLJLLIL();
            if (viewLLJLLIL != null) {
                viewLLJLLIL.setVisibility(8);
            }
            ((ImageView) this.this$0.f8577m.getValue()).setVisibility(8);
            PreviewLivePhotoScene previewLivePhotoScene2 = this.this$0;
            if (previewLivePhotoScene2.e) {
                previewLivePhotoScene2.LLJJJIL("refreshEditedResource");
                this.this$0.LLLIIL().stop();
            }
            PreviewLivePhotoScene previewLivePhotoScene3 = this.this$0;
            previewLivePhotoScene3.e = false;
            previewLivePhotoScene3.f = false;
            previewLivePhotoScene3.u = false;
            this.this$0.q = false;
            PreviewLivePhotoScene previewLivePhotoScene4 = this.this$0;
            previewLivePhotoScene4.v = false;
            previewLivePhotoScene4.w = false;
            previewLivePhotoScene4.LLLIIIIL().animate().cancel();
            ScaleGestureLayout scaleGestureLayout = this.this$0.k;
            if (scaleGestureLayout != null) {
                scaleGestureLayout.LJIIJ();
            }
            this.this$0.a = DisplayStatus.NORMAL_VIDEO_PLAY;
            BuildersKt__Builders_commonKt.async$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(this.this$0, null), 2, null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

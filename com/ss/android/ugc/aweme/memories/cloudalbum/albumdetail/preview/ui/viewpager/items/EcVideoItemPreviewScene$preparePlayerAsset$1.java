package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.ui.viewpager.items;

import X.C0MDO;
import X.C14JC;
import X.C1795710wik;
import X.C501180JeL;
import X.C528780Khl;
import X.C765500Tth;
import X.InterfaceC383480Etz;
import android.content.Context;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.android.HandlerDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.ui.viewpager.items.EcVideoItemPreviewScene$preparePlayerAsset$1", f = "EcVideoItemPreviewScene.kt", i = {}, l = {283, 339}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class EcVideoItemPreviewScene$preparePlayerAsset$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C528780Khl $asset;
    public int label;
    public final /* synthetic */ EcVideoItemPreviewScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcVideoItemPreviewScene$preparePlayerAsset$1(C528780Khl c528780Khl, EcVideoItemPreviewScene ecVideoItemPreviewScene, Continuation<? super EcVideoItemPreviewScene$preparePlayerAsset$1> continuation) {
        super(2, continuation);
        this.$asset = c528780Khl;
        this.this$0 = ecVideoItemPreviewScene;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EcVideoItemPreviewScene$preparePlayerAsset$1(this.$asset, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.ui.viewpager.items.EcVideoItemPreviewScene$preparePlayerAsset$1$3", f = "EcVideoItemPreviewScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.ui.viewpager.items.EcVideoItemPreviewScene$preparePlayerAsset$1$3, reason: invalid class name */
    /* loaded from: classes17.dex */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ EcVideoItemPreviewScene this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(EcVideoItemPreviewScene ecVideoItemPreviewScene, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = ecVideoItemPreviewScene;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, continuation);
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
                EcVideoItemPreviewScene ecVideoItemPreviewScene = this.this$0;
                ecVideoItemPreviewScene.f11216m = 2;
                if (ecVideoItemPreviewScene.e && ecVideoItemPreviewScene.h) {
                    ecVideoItemPreviewScene.LLJJL();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.ui.viewpager.items.EcVideoItemPreviewScene$preparePlayerAsset$1$1", f = "EcVideoItemPreviewScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.ui.viewpager.items.EcVideoItemPreviewScene$preparePlayerAsset$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C528780Khl $asset;
        public int label;
        public final /* synthetic */ EcVideoItemPreviewScene this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(EcVideoItemPreviewScene ecVideoItemPreviewScene, C528780Khl c528780Khl, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = ecVideoItemPreviewScene;
            this.$asset = c528780Khl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$asset, continuation);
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
                EcVideoItemPreviewScene ecVideoItemPreviewScene = this.this$0;
                ecVideoItemPreviewScene.f11216m = 1;
                SurfaceView surfaceView = ecVideoItemPreviewScene.k;
                if (surfaceView != null) {
                    C528780Khl c528780Khl = this.$asset;
                    Context contextLIZIZ = C765500Tth.LIZIZ();
                    SurfaceHolder holder = surfaceView.getHolder();
                    Intrinsics.checkNotNullExpressionValue(holder, "getHolder(...)");
                    C14JC c14jc = new C14JC(contextLIZIZ, holder);
                    ecVideoItemPreviewScene.l = c14jc;
                    c14jc.LJ((C1795710wik) ecVideoItemPreviewScene.f11217t.getValue());
                    C14JC c14jc2 = ecVideoItemPreviewScene.l;
                    if (c14jc2 != null) {
                        String strLIZJ = c528780Khl.LIZJ();
                        Intrinsics.checkNotNull(strLIZJ);
                        Boxing.boxBoolean(c14jc2.LIZLLL(strLIZJ));
                    }
                    ecVideoItemPreviewScene.LLJLIL();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            if (this.$asset.LJI()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("EcVideoItemPreviewScene: ");
                sb.append(this.$asset.LIZIZ);
                sb.append(", [playVideo]: to play with local path ");
                String strLIZJ = this.$asset.LIZJ();
                Intrinsics.checkNotNull(strLIZJ);
                sb.append(strLIZJ);
                C501180JeL.LIZ(StringBuilderCache.release(sb));
                HandlerDispatcher handlerDispatcher = C0MDO.LIZ;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$asset, null);
                this.label = 1;
                if (BuildersKt.withContext(handlerDispatcher, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (this.$asset.LJFF()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("EcVideoItemPreviewScene: ");
                sb2.append(this.this$0.a.LIZIZ);
                sb2.append(", [playVideo]: fetch remote videoInfo");
                C501180JeL.LIZ(StringBuilderCache.release(sb2));
                EcVideoItemPreviewScene ecVideoItemPreviewScene = this.this$0;
                InterfaceC383480Etz interfaceC383480Etz = ecVideoItemPreviewScene.c;
                C528780Khl c528780Khl = this.$asset;
                interfaceC383480Etz.DF(c528780Khl.LIZIZ, new ALambdaS502S0200000_29(c528780Khl, ecVideoItemPreviewScene, 39));
            } else {
                HandlerDispatcher handlerDispatcher2 = C0MDO.LIZ;
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, null);
                this.label = 2;
                if (BuildersKt.withContext(handlerDispatcher2, anonymousClass3, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}

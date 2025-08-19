package com.ss.android.ugc.aweme.lvideo.web;

import X.InterfaceC373400Edj;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.lvideo.web.bullet.LVTBulletContainerView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.web.LVTBulletContainerFragment$loadData$1$1", f = "LVTBulletContainerFragment.kt", i = {}, l = {95, 98}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LVTBulletContainerFragment$loadData$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ LVTBulletContainerView $bulletView;
    public int label;
    public final /* synthetic */ LVTBulletContainerFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LVTBulletContainerFragment$loadData$1$1(LVTBulletContainerFragment lVTBulletContainerFragment, LVTBulletContainerView lVTBulletContainerView, Continuation<? super LVTBulletContainerFragment$loadData$1$1> continuation) {
        super(2, continuation);
        this.this$0 = lVTBulletContainerFragment;
        this.$bulletView = lVTBulletContainerView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LVTBulletContainerFragment$loadData$1$1(this.this$0, this.$bulletView, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.web.LVTBulletContainerFragment$loadData$1$1$1", f = "LVTBulletContainerFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.lvideo.web.LVTBulletContainerFragment$loadData$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Uri $bulletUri;
        public final /* synthetic */ LVTBulletContainerView $bulletView;
        public int label;
        public final /* synthetic */ LVTBulletContainerFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Uri uri, LVTBulletContainerView lVTBulletContainerView, LVTBulletContainerFragment lVTBulletContainerFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$bulletUri = uri;
            this.$bulletView = lVTBulletContainerView;
            this.this$0 = lVTBulletContainerFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$bulletUri, this.$bulletView, this.this$0, continuation);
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
                Uri uri = this.$bulletUri;
                if (uri != null) {
                    LVTBulletContainerView lVTBulletContainerView = this.$bulletView;
                    LVTBulletContainerFragment lVTBulletContainerFragment = this.this$0;
                    ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
                    contextProviderFactory.registerHolder(InterfaceC373400Edj.class, lVTBulletContainerFragment);
                    lVTBulletContainerView.loadUri(uri, null, contextProviderFactory, lVTBulletContainerFragment);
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
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            if (((String) this.this$0.g.getValue()).length() == 0) {
                return Unit.INSTANCE;
            }
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            LVTBulletContainerFragment$loadData$1$1$bulletUri$1 lVTBulletContainerFragment$loadData$1$1$bulletUri$1 = new LVTBulletContainerFragment$loadData$1$1$bulletUri$1(this.this$0, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, lVTBulletContainerFragment$loadData$1$1$bulletUri$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1((Uri) obj, this.$bulletView, this.this$0, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}

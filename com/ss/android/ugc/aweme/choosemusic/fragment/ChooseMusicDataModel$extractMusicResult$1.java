package com.ss.android.ugc.aweme.choosemusic.fragment;

import X.C376250EiK;
import X.C532600Knv;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel$extractMusicResult$1", f = "ChooseMusicDataModel.kt", i = {}, l = {814}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ChooseMusicDataModel$extractMusicResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $path;
    public int label;
    public final /* synthetic */ ChooseMusicDataModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChooseMusicDataModel$extractMusicResult$1(String str, ChooseMusicDataModel chooseMusicDataModel, Continuation<? super ChooseMusicDataModel$extractMusicResult$1> continuation) {
        super(2, continuation);
        this.$path = str;
        this.this$0 = chooseMusicDataModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChooseMusicDataModel$extractMusicResult$1(this.$path, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel$extractMusicResult$1$1", f = "ChooseMusicDataModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel$extractMusicResult$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C532600Knv $bean;
        public int label;
        public final /* synthetic */ ChooseMusicDataModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ChooseMusicDataModel chooseMusicDataModel, C532600Knv c532600Knv, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = chooseMusicDataModel;
            this.$bean = c532600Knv;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$bean, continuation);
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
                C376250EiK c376250EiK = this.this$0.p;
                if (c376250EiK.LIZJ == null) {
                    c376250EiK.LIZJ = new ArrayList();
                }
                List<C532600Knv> list = this.this$0.p.LIZJ;
                Intrinsics.checkNotNull(list);
                list.add(0, this.$bean);
                this.this$0.ll1(false);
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
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            File file = new File(this.$path);
            ChooseMusicDataModel chooseMusicDataModel = this.this$0;
            if (!file.exists()) {
                return Unit.INSTANCE;
            }
            chooseMusicDataModel.getClass();
            C532600Knv c532600KnvYk1 = ChooseMusicDataModel.Yk1(file);
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, c532600KnvYk1, null);
            this.label = 1;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}

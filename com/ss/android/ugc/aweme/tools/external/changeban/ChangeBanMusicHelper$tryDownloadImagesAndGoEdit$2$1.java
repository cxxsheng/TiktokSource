package com.ss.android.ugc.aweme.tools.external.changeban;

import X.RunnableC415170G9o;
import com.GlobalProxyLancet;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.external.changeban.ChangeBanMusicHelper$tryDownloadImagesAndGoEdit$2$1", f = "ChangeBanMusicHelper.kt", i = {}, l = {560}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ChangeBanMusicHelper$tryDownloadImagesAndGoEdit$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<Deferred<String>> $deferredResults;
    public final /* synthetic */ List<ImageUrlStruct> $imageUrlStructs;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ChangeBanMusicHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChangeBanMusicHelper$tryDownloadImagesAndGoEdit$2$1(List<ImageUrlStruct> list, List<Deferred<String>> list2, ChangeBanMusicHelper changeBanMusicHelper, Continuation<? super ChangeBanMusicHelper$tryDownloadImagesAndGoEdit$2$1> continuation) {
        super(2, continuation);
        this.$imageUrlStructs = list;
        this.$deferredResults = list2;
        this.this$0 = changeBanMusicHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ChangeBanMusicHelper$tryDownloadImagesAndGoEdit$2$1 changeBanMusicHelper$tryDownloadImagesAndGoEdit$2$1 = new ChangeBanMusicHelper$tryDownloadImagesAndGoEdit$2$1(this.$imageUrlStructs, this.$deferredResults, this.this$0, continuation);
        changeBanMusicHelper$tryDownloadImagesAndGoEdit$2$1.L$0 = obj;
        return changeBanMusicHelper$tryDownloadImagesAndGoEdit$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.external.changeban.ChangeBanMusicHelper$tryDownloadImagesAndGoEdit$2$1$1", f = "ChangeBanMusicHelper.kt", i = {}, l = {558}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.external.changeban.ChangeBanMusicHelper$tryDownloadImagesAndGoEdit$2$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        public final /* synthetic */ ImageUrlStruct $image;
        public int label;
        public final /* synthetic */ ChangeBanMusicHelper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ChangeBanMusicHelper changeBanMusicHelper, ImageUrlStruct imageUrlStruct, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = changeBanMusicHelper;
            this.$image = imageUrlStruct;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$image, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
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
                ChangeBanMusicHelper changeBanMusicHelper = this.this$0;
                ImageUrlStruct imageUrlStruct = this.$image;
                this.label = 1;
                obj = changeBanMusicHelper.LIZIZ(imageUrlStruct, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<String> list;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                list = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Iterator<ImageUrlStruct> it = this.$imageUrlStructs.iterator();
            while (it.hasNext()) {
                this.$deferredResults.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(this.this$0, it.next(), null), 2, null));
            }
            list = this.this$0.LJIIIIZZ;
            List<Deferred<String>> list2 = this.$deferredResults;
            this.L$0 = list;
            this.label = 1;
            obj = AwaitKt.awaitAll(list2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        list.addAll(CollectionsKt___CollectionsKt.filterNotNull((Iterable) obj));
        ChangeBanMusicHelper changeBanMusicHelper = this.this$0;
        changeBanMusicHelper.getClass();
        Worker.postWorker(new RunnableC415170G9o(changeBanMusicHelper));
        return Unit.INSTANCE;
    }
}

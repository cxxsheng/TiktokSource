package com.ss.android.ugc.aweme.tools.external.changeban;

import X.RunnableC415170G9o;
import com.GlobalProxyLancet;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.services.external.ui.SlidesConfig;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.external.changeban.ChangeBanMusicHelper$tryDownloadSlidesMaterialsAndGoEdit$2$1", f = "ChangeBanMusicHelper.kt", i = {}, l = {458}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ChangeBanMusicHelper$tryDownloadSlidesMaterialsAndGoEdit$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<Deferred<SlidesConfig>> $deferredResults;
    public final /* synthetic */ List<ImageUrlStruct> $imageUrlStructs;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ChangeBanMusicHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChangeBanMusicHelper$tryDownloadSlidesMaterialsAndGoEdit$2$1(List<ImageUrlStruct> list, List<Deferred<SlidesConfig>> list2, ChangeBanMusicHelper changeBanMusicHelper, Continuation<? super ChangeBanMusicHelper$tryDownloadSlidesMaterialsAndGoEdit$2$1> continuation) {
        super(2, continuation);
        this.$imageUrlStructs = list;
        this.$deferredResults = list2;
        this.this$0 = changeBanMusicHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ChangeBanMusicHelper$tryDownloadSlidesMaterialsAndGoEdit$2$1 changeBanMusicHelper$tryDownloadSlidesMaterialsAndGoEdit$2$1 = new ChangeBanMusicHelper$tryDownloadSlidesMaterialsAndGoEdit$2$1(this.$imageUrlStructs, this.$deferredResults, this.this$0, continuation);
        changeBanMusicHelper$tryDownloadSlidesMaterialsAndGoEdit$2$1.L$0 = obj;
        return changeBanMusicHelper$tryDownloadSlidesMaterialsAndGoEdit$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<SlidesConfig> list;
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
                this.$deferredResults.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(it.next(), this.this$0, null), 2, null));
            }
            list = this.this$0.LJIIIZ;
            List<Deferred<SlidesConfig>> list2 = this.$deferredResults;
            this.L$0 = list;
            this.label = 1;
            obj = AwaitKt.awaitAll(list2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        list.addAll(CollectionsKt___CollectionsKt.filterNotNull((Iterable) obj));
        if (((ArrayList) this.this$0.LJIIIZ).size() < this.$imageUrlStructs.size()) {
            this.this$0.LJFF(null);
        } else {
            ChangeBanMusicHelper changeBanMusicHelper = this.this$0;
            changeBanMusicHelper.getClass();
            Worker.postWorker(new RunnableC415170G9o(changeBanMusicHelper));
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.external.changeban.ChangeBanMusicHelper$tryDownloadSlidesMaterialsAndGoEdit$2$1$1", f = "ChangeBanMusicHelper.kt", i = {3}, l = {410, 422, 437, 438}, m = "invokeSuspend", n = {"imgPath"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.tools.external.changeban.ChangeBanMusicHelper$tryDownloadSlidesMaterialsAndGoEdit$2$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SlidesConfig>, Object> {
        public final /* synthetic */ ImageUrlStruct $image;
        public Object L$0;
        public int label;
        public final /* synthetic */ ChangeBanMusicHelper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ImageUrlStruct imageUrlStruct, ChangeBanMusicHelper changeBanMusicHelper, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$image = imageUrlStruct;
            this.this$0 = changeBanMusicHelper;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$image, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SlidesConfig> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x005e  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x007c  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0096  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0098  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x00c7  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00d5 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:78:0x014d  */
        /* JADX WARN: Removed duplicated region for block: B:81:0x016b  */
        /* JADX WARN: Removed duplicated region for block: B:84:0x0184  */
        /* JADX WARN: Removed duplicated region for block: B:85:0x0186  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instructions count: 393
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.external.changeban.ChangeBanMusicHelper$tryDownloadSlidesMaterialsAndGoEdit$2$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}

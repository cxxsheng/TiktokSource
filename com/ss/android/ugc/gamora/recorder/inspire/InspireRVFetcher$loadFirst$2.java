package com.ss.android.ugc.gamora.recorder.inspire;

import X.C0MDL;
import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import com.ss.android.ugc.aweme.inspire.model.InspirePanel;
import com.ss.android.ugc.aweme.inspire.model.MaterialDetail;
import com.ss.android.ugc.aweme.rv.IFetcherCallback;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.inspire.InspireRVFetcher$loadFirst$2", f = "InspireRVFetcher.kt", i = {5}, l = {112, 130, 132, 136, 138, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO, 149, 151}, m = "invokeSuspend", n = {"it"}, s = {"L$1"})
/* loaded from: classes2.dex */
public final class InspireRVFetcher$loadFirst$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ IFetcherCallback<InspirePanel> $callback;
    public final /* synthetic */ InspireCategory $category;
    public final /* synthetic */ String $searchClickType;
    public final /* synthetic */ String $searchWord;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ InspireRVFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InspireRVFetcher$loadFirst$2(InspireCategory inspireCategory, InspireRVFetcher inspireRVFetcher, String str, String str2, IFetcherCallback<? super InspirePanel> iFetcherCallback, Continuation<? super InspireRVFetcher$loadFirst$2> continuation) {
        super(2, continuation);
        this.$category = inspireCategory;
        this.this$0 = inspireRVFetcher;
        this.$searchWord = str;
        this.$searchClickType = str2;
        this.$callback = iFetcherCallback;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InspireRVFetcher$loadFirst$2(this.$category, this.this$0, this.$searchWord, this.$searchClickType, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.inspire.InspireRVFetcher$loadFirst$2$1", f = "InspireRVFetcher.kt", i = {1, 1, 2}, l = {114, BuildConfig.VERSION_CODE, 123, 126}, m = "invokeSuspend", n = {"response", "it", "response"}, s = {"L$0", "L$2", "L$0"})
    /* renamed from: com.ss.android.ugc.gamora.recorder.inspire.InspireRVFetcher$loadFirst$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ IFetcherCallback<InspirePanel> $callback;
        public final /* synthetic */ InspireCategory $category;
        public final /* synthetic */ String $searchClickType;
        public final /* synthetic */ String $searchWord;
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public int label;
        public final /* synthetic */ InspireRVFetcher this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(String str, String str2, InspireRVFetcher inspireRVFetcher, InspireCategory inspireCategory, IFetcherCallback<? super InspirePanel> iFetcherCallback, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$searchWord = str;
            this.$searchClickType = str2;
            this.this$0 = inspireRVFetcher;
            this.$category = inspireCategory;
            this.$callback = iFetcherCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$searchWord, this.$searchClickType, this.this$0, this.$category, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:56:0x013f  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x0146  */
        /* JADX WARN: Removed duplicated region for block: B:66:0x0159  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instructions count: 392
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.inspire.InspireRVFetcher$loadFirst$2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01a4  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.inspire.InspireRVFetcher$loadFirst$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public static final Object invokeSuspend$handleFailure(IFetcherCallback<? super InspirePanel> iFetcherCallback, Integer num, String str, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(C0MDL.LIZ, new InspireRVFetcher$loadFirst$2$handleFailure$2(iFetcherCallback, num, str, null), continuation);
        if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objWithContext;
        }
        return Unit.INSTANCE;
    }

    public static final Object invokeSuspend$handleSuccess(IFetcherCallback<? super InspirePanel> iFetcherCallback, List<MaterialDetail> list, boolean z, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(C0MDL.LIZ, new InspireRVFetcher$loadFirst$2$handleSuccess$2(iFetcherCallback, list, z, null), continuation);
        if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objWithContext;
        }
        return Unit.INSTANCE;
    }
}

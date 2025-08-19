package com.ss.android.ugc.aweme.watchlater.quick.presenter;

import X.C1504205nx;
import X.C543701xQ;
import android.content.Context;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.watchlater.network.model.response.WatchLaterStruct;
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
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;

@DebugMetadata(c = "com.ss.android.ugc.aweme.watchlater.quick.presenter.WatchLaterRecDataPresenter$upsertWatchLater$1", f = "WatchLaterRecDataPresenter.kt", i = {}, l = {87, 129}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class WatchLaterRecDataPresenter$upsertWatchLater$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<Aweme> $awemeList;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ boolean $scrollToTop;
    public int label;
    public final /* synthetic */ C1504205nx this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public WatchLaterRecDataPresenter$upsertWatchLater$1(List<? extends Aweme> list, C1504205nx c1504205nx, boolean z, Context context, Continuation<? super WatchLaterRecDataPresenter$upsertWatchLater$1> continuation) {
        super(2, continuation);
        this.$awemeList = list;
        this.this$0 = c1504205nx;
        this.$scrollToTop = z;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WatchLaterRecDataPresenter$upsertWatchLater$1(this.$awemeList, this.this$0, this.$scrollToTop, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.watchlater.quick.presenter.WatchLaterRecDataPresenter$upsertWatchLater$1$3", f = "WatchLaterRecDataPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.watchlater.quick.presenter.WatchLaterRecDataPresenter$upsertWatchLater$1$3, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ List<Aweme> $awemeList;
        public final /* synthetic */ WatchLaterStruct $watchLaterResp;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(List<? extends Aweme> list, WatchLaterStruct watchLaterStruct, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$awemeList = list;
            this.$watchLaterResp = watchLaterStruct;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$awemeList, this.$watchLaterResp, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            String statusMsg;
            int i;
            String uid;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Iterator<T> it = this.$awemeList.iterator();
                while (true) {
                    statusMsg = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    Aweme aweme = (Aweme) it.next();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_method", "recommend");
                    eventMapBuilderNewBuilder.appendParam("enter_from", "watch_later_list");
                    String aid = aweme.getAid();
                    String str = "";
                    if (aid == null) {
                        aid = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("group_id", aid);
                    User author = aweme.getAuthor();
                    if (author != null && (uid = author.getUid()) != null) {
                        str = uid;
                    }
                    eventMapBuilderNewBuilder.appendParam("author_id", str);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("watch_later_add", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.watchlater.quick.presenter.WatchLaterRecDataPresenter", "com.ss.android.ugc.aweme.watchlater.quick.presenter.WatchLaterRecDataPresenter$upsertWatchLater$1$3", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
                }
                WatchLaterStruct watchLaterStruct = this.$watchLaterResp;
                if (watchLaterStruct != null && watchLaterStruct.getStatusCode() == 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                int i2 = i ^ 1;
                Aweme aweme2 = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) this.$awemeList);
                WatchLaterStruct watchLaterStruct2 = this.$watchLaterResp;
                if (watchLaterStruct2 != null) {
                    statusMsg = watchLaterStruct2.getStatusMsg();
                }
                C543701xQ.LIZ("watch_later_list", aweme2, statusMsg, i2, 1);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00ce  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.watchlater.quick.presenter.WatchLaterRecDataPresenter$upsertWatchLater$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

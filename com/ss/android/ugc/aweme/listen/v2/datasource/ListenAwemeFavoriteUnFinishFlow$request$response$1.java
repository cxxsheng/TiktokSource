package com.ss.android.ugc.aweme.listen.v2.datasource;

import X.C1231120i27;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeFavoriteUnFinishFlow$request$response$1", f = "ListenAwemeFavoriteUnFinishFlow.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes20.dex */
public final class ListenAwemeFavoriteUnFinishFlow$request$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super FeedItemList>, Object> {
    public final /* synthetic */ HashMap<String, Object> $extras;
    public final /* synthetic */ String $type;
    public int label;
    public final /* synthetic */ ListenAwemeFavoriteUnFinishFlow this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenAwemeFavoriteUnFinishFlow$request$response$1(ListenAwemeFavoriteUnFinishFlow listenAwemeFavoriteUnFinishFlow, String str, HashMap<String, Object> map, Continuation<? super ListenAwemeFavoriteUnFinishFlow$request$response$1> continuation) {
        super(2, continuation);
        this.this$0 = listenAwemeFavoriteUnFinishFlow;
        this.$type = str;
        this.$extras = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ListenAwemeFavoriteUnFinishFlow$request$response$1(this.this$0, this.$type, this.$extras, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super FeedItemList> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String string;
        String string2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1231120i27 c1231120i27 = (C1231120i27) this.this$0.B.getValue();
            String str = this.$type;
            HashMap<String, Object> map = this.$extras;
            String string3 = null;
            if (map != null) {
                string = FormatExtensionKtKt.getString(map, "enter_from");
            } else {
                string = null;
            }
            HashMap<String, Object> map2 = this.$extras;
            if (map2 != null) {
                string2 = FormatExtensionKtKt.getString(map2, "previous_page");
            } else {
                string2 = null;
            }
            HashMap<String, Object> map3 = this.$extras;
            if (map3 != null) {
                string3 = FormatExtensionKtKt.getString(map3, "is_preload");
            }
            c1231120i27.LIZIZ(str, string, string2, string3);
            CollectUnFinishFeedApi collectUnFinishFeedApi = (CollectUnFinishFeedApi) this.this$0.x.getValue();
            long j = this.this$0.z;
            String uid = AccountProxyService.userService().getCurUser().getUid();
            if (uid == null) {
                uid = "";
            }
            String secUid = AccountProxyService.userService().getCurUser().getSecUid();
            if (secUid == null) {
                secUid = "";
            }
            return collectUnFinishFeedApi.getCollectUnFinishFeedList(j, uid, secUid, 20).execute().body();
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

package com.ss.android.ugc.aweme.pinch.independency.presenter;

import X.C1674330tYy;
import X.C202515145u;
import X.InterfaceC2386409Gp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pinch.independency.presenter.PinchRelatedModel$refresh$1", f = "PinchRelatedModel.kt", i = {}, l = {BaseNotice.CREATOR, 77}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PinchRelatedModel$refresh$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public int label;
    public final /* synthetic */ C1674330tYy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinchRelatedModel$refresh$1(C1674330tYy c1674330tYy, Aweme aweme, Continuation<? super PinchRelatedModel$refresh$1> continuation) {
        super(2, continuation);
        this.this$0 = c1674330tYy;
        this.$aweme = aweme;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PinchRelatedModel$refresh$1(this.this$0, this.$aweme, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.pinch.independency.presenter.PinchRelatedModel$refresh$1$1", f = "PinchRelatedModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.pinch.independency.presenter.PinchRelatedModel$refresh$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ FeedItemList $feedItemList;
        public int label;
        public final /* synthetic */ C1674330tYy this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C1674330tYy c1674330tYy, FeedItemList feedItemList, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = c1674330tYy;
            this.$feedItemList = feedItemList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$feedItemList, continuation);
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
                this.this$0.handleResponse(this.$feedItemList);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objLIZIZ = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(objLIZIZ);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objLIZIZ);
        } else {
            ResultKt.throwOnFailure(objLIZIZ);
            InterfaceC2386409Gp<C202515145u, FeedItemList> interfaceC2386409Gp = this.this$0.d;
            String aid = this.$aweme.getAid();
            String str = "";
            if (aid == null) {
                aid = "";
            }
            String aid2 = this.$aweme.getAid();
            if (aid2 == null) {
                aid2 = "";
            }
            String aid3 = this.$aweme.getAid();
            if (aid3 != null) {
                str = aid3;
            }
            String secAuthorUid = this.$aweme.getSecAuthorUid();
            Intrinsics.checkNotNullExpressionValue(secAuthorUid, "getSecAuthorUid(...)");
            HashMap map = new HashMap();
            map.put("related_item_entrance_source", "pinch_view");
            map.put("related_item_jump_count", Boxing.boxInt(0));
            String json = GsonUtil.toJson(map);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            C202515145u c202515145u = new C202515145u(aid, secAuthorUid, str, aid2, !this.$aweme.isAwemeFromXiGua() ? 1 : 0, json, "medium_video", this.$aweme, 1568);
            this.label = 1;
            objLIZIZ = interfaceC2386409Gp.LIZIZ(c202515145u, this);
            if (objLIZIZ == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, (FeedItemList) objLIZIZ, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}

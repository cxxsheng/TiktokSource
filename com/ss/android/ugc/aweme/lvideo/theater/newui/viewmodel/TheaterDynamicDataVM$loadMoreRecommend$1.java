package com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel;

import X.C09L5;
import X.C2388209Hh;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDynamicDataVM$loadMoreRecommend$1", f = "TheaterDynamicDataVM.kt", i = {0}, l = {263, 287}, m = "invokeSuspend", n = {"st"}, s = {"J$0"})
/* loaded from: classes45.dex */
public final class TheaterDynamicDataVM$loadMoreRecommend$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function0<Unit> $afterRequest;
    public long J$0;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ TheaterDynamicDataVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TheaterDynamicDataVM$loadMoreRecommend$1(TheaterDynamicDataVM theaterDynamicDataVM, Function0<Unit> function0, Continuation<? super TheaterDynamicDataVM$loadMoreRecommend$1> continuation) {
        super(2, continuation);
        this.this$0 = theaterDynamicDataVM;
        this.$afterRequest = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TheaterDynamicDataVM$loadMoreRecommend$1 theaterDynamicDataVM$loadMoreRecommend$1 = new TheaterDynamicDataVM$loadMoreRecommend$1(this.this$0, this.$afterRequest, continuation);
        theaterDynamicDataVM$loadMoreRecommend$1.L$0 = obj;
        return theaterDynamicDataVM$loadMoreRecommend$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDynamicDataVM$loadMoreRecommend$1$1", f = "TheaterDynamicDataVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDynamicDataVM$loadMoreRecommend$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function0<Unit> $afterRequest;
        public final /* synthetic */ Ref.ObjectRef<List<C09L5>> $recommendItemList;
        public final /* synthetic */ Object $recommendResp;
        public int label;
        public final /* synthetic */ TheaterDynamicDataVM this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TheaterDynamicDataVM theaterDynamicDataVM, Object obj, Function0<Unit> function0, Ref.ObjectRef<List<C09L5>> objectRef, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = theaterDynamicDataVM;
            this.$recommendResp = obj;
            this.$afterRequest = function0;
            this.$recommendItemList = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$recommendResp, this.$afterRequest, this.$recommendItemList, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                TheaterDynamicDataVM theaterDynamicDataVM = this.this$0;
                Object obj2 = this.$recommendResp;
                C2388209Hh c2388209Hh = C2388209Hh.LIZ;
                JSONObject jSONObject = theaterDynamicDataVM.l;
                c2388209Hh.getClass();
                if (C2388209Hh.LIZJ(jSONObject)) {
                    z = true;
                } else {
                    z = false;
                }
                theaterDynamicDataVM.el1(false, obj2, z, this.$afterRequest, this.$recommendItemList.element);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00f0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f3  */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11, types: [T, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r4v21 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDynamicDataVM$loadMoreRecommend$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

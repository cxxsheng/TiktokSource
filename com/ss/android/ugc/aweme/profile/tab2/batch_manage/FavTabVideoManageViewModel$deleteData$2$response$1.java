package com.ss.android.ugc.aweme.profile.tab2.batch_manage;

import X.C084B;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.tab2.fav_tab.FavAwemeModel;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab2.batch_manage.FavTabVideoManageViewModel$deleteData$2$response$1", f = "FavTabVideoManageViewModel.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class FavTabVideoManageViewModel$deleteData$2$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C084B>, Object> {
    public final /* synthetic */ List<Aweme> $data;
    public final /* synthetic */ FavAwemeModel $model;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FavTabVideoManageViewModel$deleteData$2$response$1(FavAwemeModel favAwemeModel, List<? extends Aweme> list, Continuation<? super FavTabVideoManageViewModel$deleteData$2$response$1> continuation) {
        super(2, continuation);
        this.$model = favAwemeModel;
        this.$data = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FavTabVideoManageViewModel$deleteData$2$response$1(this.$model, this.$data, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C084B> continuation) {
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
            FavAwemeModel favAwemeModel = this.$model;
            List<Aweme> list = this.$data;
            this.label = 1;
            obj = favAwemeModel.LJJJJJL(list, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}

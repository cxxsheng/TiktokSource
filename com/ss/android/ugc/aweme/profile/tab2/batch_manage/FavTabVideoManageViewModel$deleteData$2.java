package com.ss.android.ugc.aweme.profile.tab2.batch_manage;

import X.C084B;
import X.C0LRZ;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab2.batch_manage.FavTabVideoManageViewModel$deleteData$2", f = "FavTabVideoManageViewModel.kt", i = {}, l = {BalanceExecutionNormalHighType0.ID}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class FavTabVideoManageViewModel$deleteData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<Aweme> $data;
    public final /* synthetic */ FavAwemeModel $model;
    public int label;
    public final /* synthetic */ FavTabVideoManageViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FavTabVideoManageViewModel$deleteData$2(FavTabVideoManageViewModel favTabVideoManageViewModel, FavAwemeModel favAwemeModel, List<? extends Aweme> list, Continuation<? super FavTabVideoManageViewModel$deleteData$2> continuation) {
        super(2, continuation);
        this.this$0 = favTabVideoManageViewModel;
        this.$model = favAwemeModel;
        this.$data = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FavTabVideoManageViewModel$deleteData$2(this.this$0, this.$model, this.$data, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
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
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            FavTabVideoManageViewModel$deleteData$2$response$1 favTabVideoManageViewModel$deleteData$2$response$1 = new FavTabVideoManageViewModel$deleteData$2$response$1(this.$model, this.$data, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, favTabVideoManageViewModel$deleteData$2$response$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C084B c084b = (C084B) obj;
        if (c084b.LIZ() == 0) {
            this.this$0.a.setValue(new C0LRZ(LoadStatus.LOADING_DELETE_SUCCESS, this.$model.getItems(), "", this.$data));
        } else {
            this.this$0.a.setValue(new C0LRZ(LoadStatus.LOADING_DELETE_FAILED, this.$model.getItems(), c084b.LIZIZ(), this.$data));
        }
        return Unit.INSTANCE;
    }
}

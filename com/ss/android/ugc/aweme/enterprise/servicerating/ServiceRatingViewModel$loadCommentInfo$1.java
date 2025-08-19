package com.ss.android.ugc.aweme.enterprise.servicerating;

import X.C0G9T;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import java.util.Collection;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.enterprise.servicerating.ServiceRatingViewModel$loadCommentInfo$1", f = "ServiceRatingViewModel.kt", i = {}, l = {IMOptSubThreadExperiment.ALL_OPEN}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ServiceRatingViewModel$loadCommentInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $aid;
    public final /* synthetic */ String $componentId;
    public final /* synthetic */ LoadType $loadType;
    public int label;
    public final /* synthetic */ ServiceRatingViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServiceRatingViewModel$loadCommentInfo$1(ServiceRatingViewModel serviceRatingViewModel, LoadType loadType, String str, String str2, Continuation<? super ServiceRatingViewModel$loadCommentInfo$1> continuation) {
        super(2, continuation);
        this.this$0 = serviceRatingViewModel;
        this.$loadType = loadType;
        this.$aid = str;
        this.$componentId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ServiceRatingViewModel$loadCommentInfo$1(this.this$0, this.$loadType, this.$aid, this.$componentId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LoadStatus loadStatus;
        int i;
        boolean zBooleanValue;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            MutableLiveData<LoadStatus> mutableLiveData = this.this$0.d;
            LoadType loadType = this.$loadType;
            int[] iArr = C0G9T.LIZ;
            int i3 = iArr[loadType.ordinal()];
            if (i3 != 1) {
                if (i3 == 2) {
                    loadStatus = LoadStatus.LOAD_MORE_LOADING;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                loadStatus = LoadStatus.REFRESH_LOADING;
            }
            mutableLiveData.setValue(loadStatus);
            int i4 = iArr[this.$loadType.ordinal()];
            if (i4 != 1) {
                if (i4 == 2) {
                    i = this.this$0.b;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i = 0;
            }
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            ServiceRatingViewModel$loadCommentInfo$1$result$1 serviceRatingViewModel$loadCommentInfo$1$result$1 = new ServiceRatingViewModel$loadCommentInfo$1$result$1(this.this$0, this.$aid, i, this.$componentId, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, serviceRatingViewModel$loadCommentInfo$1$result$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        ServiceRatingDataModel serviceRatingDataModel = (ServiceRatingDataModel) obj;
        if (serviceRatingDataModel.getStatusCode() != 0 && serviceRatingDataModel.getStatusCode() != 8) {
            this.this$0.Yk1(this.$loadType);
            return Unit.INSTANCE;
        }
        long total = serviceRatingDataModel.getTotal();
        Long value = this.this$0.e.getValue();
        if (value == null || total != value.longValue()) {
            this.this$0.e.setValue(Boxing.boxLong(serviceRatingDataModel.getTotal()));
        }
        this.this$0.b = serviceRatingDataModel.getNextCursor();
        ServiceRatingViewModel serviceRatingViewModel = this.this$0;
        Boolean hasMore = serviceRatingDataModel.getHasMore();
        if (hasMore != null) {
            zBooleanValue = hasMore.booleanValue();
        } else {
            zBooleanValue = false;
        }
        serviceRatingViewModel.c = zBooleanValue;
        int i5 = C0G9T.LIZ[this.$loadType.ordinal()];
        if (i5 != 1) {
            if (i5 == 2) {
                List<ServiceRatingCommentInfo> commentList = serviceRatingDataModel.getCommentList();
                if (commentList != null && !commentList.isEmpty()) {
                    ServiceRatingViewModel serviceRatingViewModel2 = this.this$0;
                    serviceRatingViewModel2.f = CollectionsKt___CollectionsKt.plus((Collection) serviceRatingViewModel2.f, (Iterable) serviceRatingDataModel.getCommentList());
                    this.this$0.d.setValue(LoadStatus.LOAD_MORE_FINISHED);
                } else {
                    this.this$0.d.setValue(LoadStatus.LOAD_MORE_EMPTY);
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            List<ServiceRatingCommentInfo> commentList2 = serviceRatingDataModel.getCommentList();
            if (commentList2 != null && !commentList2.isEmpty()) {
                if (Intrinsics.areEqual(serviceRatingDataModel.getHasMore(), Boxing.boxBoolean(true))) {
                    this.this$0.f = serviceRatingDataModel.getCommentList();
                    this.this$0.d.setValue(LoadStatus.REFRESH_HAS_MORE);
                } else {
                    this.this$0.f = serviceRatingDataModel.getCommentList();
                    this.this$0.d.setValue(LoadStatus.REFRESH_NO_MORE);
                }
            } else {
                this.this$0.d.setValue(LoadStatus.REFRESH_EMPTY);
            }
        }
        return Unit.INSTANCE;
    }
}

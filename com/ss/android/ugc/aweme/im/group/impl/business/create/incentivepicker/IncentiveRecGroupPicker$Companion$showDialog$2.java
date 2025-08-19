package com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker;

import X.AbstractC1838200xpH;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bd.im.model.group.join.GetGroupNormalRecommendResponse;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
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
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker.IncentiveRecGroupPicker$Companion$showDialog$2", f = "IncentiveRecGroupPicker.kt", i = {}, l = {74, 77}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class IncentiveRecGroupPicker$Companion$showDialog$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ Function2<AbstractC1838200xpH, BottomSheetDialog, Unit> $createGroupCallback;
    public final /* synthetic */ IncentiveGroupRecommendDataSource $recommendDataSource;
    public final /* synthetic */ GetGroupNormalRecommendResponse.RecommendNormalGroupStruct $recommendStruct;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public IncentiveRecGroupPicker$Companion$showDialog$2(IncentiveGroupRecommendDataSource incentiveGroupRecommendDataSource, Context context, GetGroupNormalRecommendResponse.RecommendNormalGroupStruct recommendNormalGroupStruct, Function2<? super AbstractC1838200xpH, ? super BottomSheetDialog, Unit> function2, Continuation<? super IncentiveRecGroupPicker$Companion$showDialog$2> continuation) {
        super(2, continuation);
        this.$recommendDataSource = incentiveGroupRecommendDataSource;
        this.$context = context;
        this.$recommendStruct = recommendNormalGroupStruct;
        this.$createGroupCallback = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IncentiveRecGroupPicker$Companion$showDialog$2(this.$recommendDataSource, this.$context, this.$recommendStruct, this.$createGroupCallback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker.IncentiveRecGroupPicker$Companion$showDialog$2$1", f = "IncentiveRecGroupPicker.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker.IncentiveRecGroupPicker$Companion$showDialog$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends IMContact>>, Object> {
        public final /* synthetic */ IncentiveGroupRecommendDataSource $recommendDataSource;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(IncentiveGroupRecommendDataSource incentiveGroupRecommendDataSource, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$recommendDataSource = incentiveGroupRecommendDataSource;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$recommendDataSource, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends IMContact>> continuation) {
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
                IncentiveGroupRecommendDataSource incentiveGroupRecommendDataSource = this.$recommendDataSource;
                this.label = 1;
                obj = incentiveGroupRecommendDataSource.LJII(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker.IncentiveRecGroupPicker$Companion$showDialog$2$2", f = "IncentiveRecGroupPicker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker.IncentiveRecGroupPicker$Companion$showDialog$2$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Context $context;
        public final /* synthetic */ Function2<AbstractC1838200xpH, BottomSheetDialog, Unit> $createGroupCallback;
        public final /* synthetic */ IncentiveGroupRecommendDataSource $recommendDataSource;
        public final /* synthetic */ GetGroupNormalRecommendResponse.RecommendNormalGroupStruct $recommendStruct;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Context context, GetGroupNormalRecommendResponse.RecommendNormalGroupStruct recommendNormalGroupStruct, IncentiveGroupRecommendDataSource incentiveGroupRecommendDataSource, Function2<? super AbstractC1838200xpH, ? super BottomSheetDialog, Unit> function2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$recommendStruct = recommendNormalGroupStruct;
            this.$recommendDataSource = incentiveGroupRecommendDataSource;
            this.$createGroupCallback = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$context, this.$recommendStruct, this.$recommendDataSource, this.$createGroupCallback, continuation);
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
                new IncentiveRecGroupPicker(this.$context, this.$recommendStruct, this.$recommendDataSource, this.$createGroupCallback).LJIIIIZZ(this.$context);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$recommendDataSource, null);
            this.label = 1;
            if (BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$context, this.$recommendStruct, this.$recommendDataSource, this.$createGroupCallback, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}

package com.ss.android.ugc.campaign.coin.caption;

import X.C0XUX;
import X.C0XV2;
import X.C961950b1y;
import X.C961960b1z;
import com.ss.android.ugc.campaign.coin.sidebar.EnterTo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.campaign.coin.caption.DailyRedOpeningCaption$tryGetAndShowCaption$2$2", f = "DailyRedOpeningCaption.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class DailyRedOpeningCaption$tryGetAndShowCaption$2$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $businessId;
    public final /* synthetic */ String $componentId;
    public final /* synthetic */ EnterTo $enterTo;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DailyRedOpeningCaption$tryGetAndShowCaption$2$2(EnterTo enterTo, String str, String str2, Continuation<? super DailyRedOpeningCaption$tryGetAndShowCaption$2$2> continuation) {
        super(2, continuation);
        this.$enterTo = enterTo;
        this.$componentId = str;
        this.$businessId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DailyRedOpeningCaption$tryGetAndShowCaption$2$2(this.$enterTo, this.$componentId, this.$businessId, continuation);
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
            DailyRedOpeningCaption dailyRedOpeningCaption = DailyRedOpeningCaption.LIZ;
            EnterTo enterTo = this.$enterTo;
            dailyRedOpeningCaption.getClass();
            C961960b1z c961960b1zLIZ = DailyRedOpeningCaption.LIZ(enterTo, 2);
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(c961960b1zLIZ, this.$componentId, this.$businessId, null);
            this.label = 1;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.campaign.coin.caption.DailyRedOpeningCaption$tryGetAndShowCaption$2$2$1", f = "DailyRedOpeningCaption.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.campaign.coin.caption.DailyRedOpeningCaption$tryGetAndShowCaption$2$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $businessId;
        public final /* synthetic */ String $componentId;
        public final /* synthetic */ C961960b1z $result;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C961960b1z c961960b1z, String str, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$result = c961960b1z;
            this.$componentId = str;
            this.$businessId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$result, this.$componentId, this.$businessId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String strLIZ;
            String strLIZIZ;
            C961950b1y c961950b1yLIZ;
            C961950b1y c961950b1yLIZ2;
            C961950b1y c961950b1yLIZ3;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                C961960b1z c961960b1z = this.$result;
                String strLIZIZ2 = null;
                if (c961960b1z != null && (c961950b1yLIZ3 = c961960b1z.LIZ()) != null) {
                    strLIZ = c961950b1yLIZ3.LIZ();
                } else {
                    strLIZ = null;
                }
                C961960b1z c961960b1z2 = this.$result;
                if (c961960b1z2 != null && (c961950b1yLIZ2 = c961960b1z2.LIZ()) != null) {
                    strLIZIZ = c961950b1yLIZ2.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                C961960b1z c961960b1z3 = this.$result;
                if (c961960b1z3 != null && (c961950b1yLIZ = c961960b1z3.LIZ()) != null) {
                    strLIZIZ2 = c961950b1yLIZ.LIZIZ();
                }
                C0XV2 c0xv2 = new C0XV2(strLIZ, strLIZIZ, strLIZIZ2, this.$componentId, this.$businessId, null, null, 0, 0, null, null, null);
                DailyRedOpeningCaption.LIZ.getClass();
                DailyRedOpeningCaption.LIZLLL(c0xv2, (C0XUX) DailyRedOpeningCaption.LIZIZ.getValue());
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

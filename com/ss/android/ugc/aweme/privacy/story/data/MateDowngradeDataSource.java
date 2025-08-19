package com.ss.android.ugc.aweme.privacy.story.data;

import X.C2332508yG;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.ArrayList;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes45.dex */
public final class MateDowngradeDataSource extends C2332508yG {
    public final List<String> LIZ;

    public MateDowngradeDataSource(List<String> list) {
        this.LIZ = list;
    }

    @Override // X.C2332508yG, com.ss.android.ugc.aweme.privacy.model.DataSource
    public final Object loadData(Continuation<? super List<? extends IMUser>> continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new AnonymousClass2(null), continuation);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.privacy.story.data.MateDowngradeDataSource$loadData$2", f = "MateDowngradeDataSource.kt", i = {}, l = {13}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.privacy.story.data.MateDowngradeDataSource$loadData$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends IMUser>>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MateDowngradeDataSource.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends IMUser>> continuation) {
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
                MateDowngradeDataSource mateDowngradeDataSource = MateDowngradeDataSource.this;
                this.label = 1;
                obj = MateDowngradeDataSource.super.loadData(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            MateDowngradeDataSource mateDowngradeDataSource2 = MateDowngradeDataSource.this;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : (List) obj) {
                IMUser iMUser = (IMUser) obj2;
                List<String> list = mateDowngradeDataSource2.LIZ;
                if (list != null && CollectionsKt___CollectionsKt.contains(list, iMUser.getUid())) {
                    arrayList.add(obj2);
                }
            }
            return arrayList;
        }
    }
}

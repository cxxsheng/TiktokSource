package com.ss.android.ugc.aweme.localize.service.init;

import X.C376620Eiv;
import X.InterfaceC376580Eir;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.localize.core.datacheck.report.LocalizeDataReportManager;
import com.ss.android.ugc.aweme.localize.core.storage.db.LocalizeDbManager;
import com.ss.android.ugc.aweme.localize.dependecy.OutAbilityKt;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.service.init.LocalizeInitServiceImpl$onAccountStateChange$1", f = "LocalizeInitServiceImpl.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_10}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LocalizeInitServiceImpl$onAccountStateChange$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public LocalizeInitServiceImpl$onAccountStateChange$1(Continuation<? super LocalizeInitServiceImpl$onAccountStateChange$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocalizeInitServiceImpl$onAccountStateChange$1(continuation);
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
            LocalizeInitServiceImpl localizeInitServiceImpl = LocalizeInitServiceImpl.LIZ;
            C376620Eiv.LIZJ();
            ConcurrentHashMap<String, InterfaceC376580Eir> concurrentHashMap = LocalizeDbManager.LIZ;
            Set<Map.Entry<String, InterfaceC376580Eir>> setEntrySet = concurrentHashMap.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            List<Map.Entry> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) setEntrySet);
            concurrentHashMap.clear();
            for (Map.Entry entry : mutableList) {
                if (!Intrinsics.areEqual(entry.getKey(), OutAbilityKt.LIZ().LIZ())) {
                    ((InterfaceC376580Eir) entry.getValue()).close();
                }
            }
            LocalizeDataReportManager.LIZ.getClass();
            LocalizeDataReportManager.LIZ();
            LocalizeInitServiceImpl localizeInitServiceImpl2 = LocalizeInitServiceImpl.LIZ;
            LocalizeLaunchTask localizeLaunchTask = (LocalizeLaunchTask) LocalizeInitServiceImpl.LIZIZ.getValue();
            InitTaskFrom initTaskFrom = InitTaskFrom.SwitchAccount;
            this.label = 1;
            localizeLaunchTask.getClass();
            Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new LocalizeLaunchTask$initData$2(localizeLaunchTask, initTaskFrom, false, null), this);
            if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objWithContext = Unit.INSTANCE;
            }
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}

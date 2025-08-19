package com.ss.android.ugc.aweme.usercenter.internal.logic.query;

import X.AbstractC380560EpH;
import X.C379160En1;
import X.C379170En2;
import X.C379360EnL;
import X.C379400EnP;
import X.C403401an;
import X.InterfaceC379550Ene;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.usercenter.experiment.UserCenterConfigDowngradeSettings;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCGetResponse;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.internal.net.UserCenterNetRepo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.usercenter.internal.logic.query.SingleTableQueryRemoteTask$queryAndCacheFromRemoteWithIds$result$1", f = "SingleTableQueryRemoteTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SingleTableQueryRemoteTask$queryAndCacheFromRemoteWithIds$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends C379360EnL>>, Object> {
    public final /* synthetic */ List<String> $ids;
    public final /* synthetic */ UCTable $primaryTable;
    public int label;
    public final /* synthetic */ SingleTableQueryRemoteTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleTableQueryRemoteTask$queryAndCacheFromRemoteWithIds$result$1(SingleTableQueryRemoteTask singleTableQueryRemoteTask, List<String> list, UCTable uCTable, Continuation<? super SingleTableQueryRemoteTask$queryAndCacheFromRemoteWithIds$result$1> continuation) {
        super(2, continuation);
        this.this$0 = singleTableQueryRemoteTask;
        this.$ids = list;
        this.$primaryTable = uCTable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SingleTableQueryRemoteTask$queryAndCacheFromRemoteWithIds$result$1(this.this$0, this.$ids, this.$primaryTable, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends C379360EnL>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<C379360EnL>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<C379360EnL>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [T, com.ss.android.ugc.aweme.usercenter.internal.model.UCGetResponse, com.ss.android.ugc.aweme.usercenter.internal.model.api.UCBaseSyncResp] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        List<AbstractC380560EpH> listEmptyList;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            SingleTableQueryRemoteTask singleTableQueryRemoteTask = this.this$0;
            List<String> list = this.$ids;
            singleTableQueryRemoteTask.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator it = CollectionsKt___CollectionsKt.chunked(list, RangesKt___RangesKt.coerceAtLeast(UserCenterConfigDowngradeSettings.LIZ().LIZJ(), 1)).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                List list2 = (List) it.next();
                if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                    break;
                }
                InterfaceC379550Ene interfaceC379550Ene = (InterfaceC379550Ene) singleTableQueryRemoteTask.LIZJ.getValue();
                Intrinsics.checkNotNullParameter(interfaceC379550Ene, "<this>");
                if (!Intrinsics.areEqual(interfaceC379550Ene.getTargetUid(), AccountProxyService.userService().getCurUserId())) {
                    break;
                }
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                try {
                    UserCenterNetRepo userCenterNetRepo = UserCenterNetRepo.LIZ;
                    ?? LIZLLL = UserCenterNetRepo.LIZLLL(list2, singleTableQueryRemoteTask.LIZ);
                    C379170En2.LIZ(LIZLLL, new C379160En1(FetchV3Method.METHOD_GET, ((InterfaceC379550Ene) singleTableQueryRemoteTask.LIZJ.getValue()).getTargetUid()));
                    objectRef.element = LIZLLL;
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.use.in.log1.que1.sin22", "loandcawids", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("call getRows api error:");
                    sb.append(thM1869exceptionOrNullimpl.getMessage());
                    singleTableQueryRemoteTask.LIZ(StringBuilderCache.release(sb));
                    break;
                }
                UCGetResponse uCGetResponse = (UCGetResponse) objectRef.element;
                if (uCGetResponse == null || (listEmptyList = C379400EnP.LIZIZ(uCGetResponse, singleTableQueryRemoteTask.LIZ)) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                C403401an.LIZ(new ALambdaS533S0200000_8((List) listEmptyList, (List<? extends AbstractC380560EpH>) singleTableQueryRemoteTask, (SingleTableQueryRemoteTask) 59));
                arrayList.addAll(listEmptyList);
            }
            UCTable table = this.$primaryTable;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                C379360EnL c379360EnL = new C379360EnL();
                Intrinsics.checkNotNullParameter(table, "table");
                c379360EnL.LIZ.put(table, next);
                arrayList2.add(c379360EnL);
            }
            return arrayList2;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

package com.ss.android.ugc.aweme.usercenter.service;

import X.AbstractC380560EpH;
import X.C376460Eif;
import X.C378150ElO;
import X.C378450Els;
import X.C379010Emm;
import X.C379200En5;
import X.C379270EnC;
import X.C379350EnK;
import X.C379450EnU;
import X.C379460EnV;
import X.C379490EnY;
import X.C379590Eni;
import X.C379600Enj;
import X.C379610Enk;
import X.C379630Enm;
import X.C379650Eno;
import X.C379670Enq;
import X.C381450Eqi;
import X.C381520Eqp;
import X.C382090Erk;
import X.InterfaceC378990Emk;
import X.InterfaceC379220En7;
import X.InterfaceC379390EnO;
import X.InterfaceC379550Ene;
import X.InterfaceC379560Enf;
import X.InterfaceC380860Epl;
import X.InterfaceC381890ErQ;
import Y.AConsumerS96S0100000_8;
import Y.AFunctionS442S0100000_8;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.usercenter.experiment.EnableUserCenterExp;
import com.ss.android.ugc.aweme.usercenter.internal.logic.TableUnifyStateManager;
import com.ss.android.ugc.aweme.usercenter.internal.logic.query.DynamicQueryTask;
import com.ss.android.ugc.aweme.usercenter.internal.logic.query.SuspendQueryTask;
import com.ss.android.ugc.aweme.usercenter.internal.model.SyncRequestType;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCRowStruct;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorageIns;
import com.ss.android.ugc.aweme.usercenter.model.ApiTable;
import com.ss.android.ugc.aweme.usercenter.model.CloseFriendModel;
import com.ss.android.ugc.aweme.usercenter.model.ColorRingModel;
import com.ss.android.ugc.aweme.usercenter.model.FamiliarModel;
import com.ss.android.ugc.aweme.usercenter.model.MateIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.RequestSource;
import com.ss.android.ugc.aweme.usercenter.model.UserCenterResponse;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS184S1100000_8;
import kotlin.jvm.internal.ALambdaS231S0300000_8;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes54.dex */
public final class UserCenterRequestServiceImpl implements IUserCenterRequestService {
    public static volatile UserCenterRequestServiceImpl LIZ;

    public static UserCenterRequestServiceImpl LJJIIJ() {
        if (LIZ == null) {
            synchronized (UserCenterRequestServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new UserCenterRequestServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final InterfaceC381890ErQ LJIIIZ() {
        return UCFriendServiceImpl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final InterfaceC378990Emk<UserCenterResponse<List<ColorRingModel>>> LJ() {
        return new DynamicQueryTask(new ALambdaS839S0100000_8(this, 429));
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final Observable<C379590Eni> LJIILJJIL() {
        PublishSubject<List<UCRowStruct>> publishSubject = C379270EnC.LIZ;
        Observable map = C379270EnC.LIZ.map(new AFunctionS442S0100000_8((Function1) AFLambdaS360S0000000_8.get$arr$(340), 19));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final UserCenterResponse<Integer> LJIILIIL() {
        Object objLIZIZ = TableStorageIns.LIZ.LJIIIIZZ().LJFF().LIZIZ();
        if (Result.m1873isSuccessimpl(objLIZIZ)) {
            if (Result.m1872isFailureimpl(objLIZIZ)) {
                objLIZIZ = null;
            }
            Map map = (Map) objLIZIZ;
            int i = 0;
            if (map != null && !map.isEmpty()) {
                Iterator it = map.entrySet().iterator();
                i = 0;
                while (it.hasNext()) {
                    if (((MateIdlModel) ((Map.Entry) it.next()).getValue()).getStatus() == 3) {
                        i++;
                    }
                }
            }
            C379670Enq c379670Enq = UserCenterResponse.Companion;
            Integer numValueOf = Integer.valueOf(i);
            c379670Enq.getClass();
            return C379670Enq.LIZIZ(numValueOf);
        }
        C379670Enq c379670Enq2 = UserCenterResponse.Companion;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objLIZIZ);
        if (thM1869exceptionOrNullimpl == null) {
            thM1869exceptionOrNullimpl = new RuntimeException("getRowsCacheCount failed");
        }
        c379670Enq2.getClass();
        return C379670Enq.LIZ(thM1869exceptionOrNullimpl);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final UserCenterResponse<Map<String, CloseFriendModel>> LJJ() {
        String message;
        Object objLIZIZ = TableStorageIns.LIZ.LIZLLL().LJFF().LIZIZ();
        if (Result.m1873isSuccessimpl(objLIZIZ)) {
            C379670Enq c379670Enq = UserCenterResponse.Companion;
            if (Result.m1872isFailureimpl(objLIZIZ) || objLIZIZ == null) {
                objLIZIZ = MapsKt__MapsKt.emptyMap();
            }
            c379670Enq.getClass();
            return C379670Enq.LIZIZ(objLIZIZ);
        }
        C379670Enq c379670Enq2 = UserCenterResponse.Companion;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objLIZIZ);
        if (thM1869exceptionOrNullimpl == null || (message = thM1869exceptionOrNullimpl.getMessage()) == null) {
            message = "error";
        }
        RuntimeException runtimeException = new RuntimeException(message);
        c379670Enq2.getClass();
        return C379670Enq.LIZ(runtimeException);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final boolean LJIIJ(String str) {
        if (str != null && str.length() != 0 && TableStorageIns.LIZ.LJ().LJFF().query(str) != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final boolean LJIIJJI(ApiTable apiTable) {
        Intrinsics.checkNotNullParameter(apiTable, "apiTable");
        UCTable uCTableLIZ = C379010Emm.LIZ(apiTable);
        if (uCTableLIZ != null) {
            return uCTableLIZ.hasSync();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final boolean LJIJ(ApiTable apiTable) {
        Intrinsics.checkNotNullParameter(apiTable, "apiTable");
        UCTable uCTableLIZ = C379010Emm.LIZ(apiTable);
        if (uCTableLIZ == null || !uCTableLIZ.getDelegate().LIZ() || !EnableUserCenterExp.LIZ()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final ApiTable LJIJJ(String table) {
        Intrinsics.checkNotNullParameter(table, "table");
        UCTable.Companion.getClass();
        UCTable uCTableLIZIZ = C376460Eif.LIZIZ(table);
        if (uCTableLIZIZ != null) {
            return uCTableLIZIZ.getApiTable();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final InterfaceC378990Emk LIZIZ(ApiTable primaryTable) {
        Intrinsics.checkNotNullParameter(primaryTable, "primaryTable");
        UCTable uCTableLIZ = C379010Emm.LIZ(primaryTable);
        if (uCTableLIZ == null) {
            return new DynamicQueryTask(AFLambdaS304S0000000_8.get$arr$(397));
        }
        return new DynamicQueryTask(new ALambdaS184S1100000_8(uCTableLIZ, "follow_status = 2", 16));
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final Map<String, FamiliarModel> LJI(String[] uids) {
        Intrinsics.checkNotNullParameter(uids, "uids");
        if (uids.length == 0) {
            return null;
        }
        InterfaceC379390EnO interfaceC379390EnOLJFF = TableStorageIns.LIZ.LJ().LJFF();
        ArrayList arrayList = new ArrayList();
        for (String str : uids) {
            if (str != null) {
                arrayList.add(str);
            }
        }
        return interfaceC379390EnOLJFF.LJII(arrayList);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final Observable<Unit> LJIL(ApiTable table) {
        Intrinsics.checkNotNullParameter(table, "table");
        UCTable uCTableLIZ = C379010Emm.LIZ(table);
        if (uCTableLIZ == null) {
            Observable<Unit> observableEmpty = Observable.empty();
            Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
            return observableEmpty;
        }
        PublishSubject<C379650Eno> publishSubject = TableUnifyStateManager.LIZ;
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        return TableUnifyStateManager.LIZLLL(uCTableLIZ, curUserId);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final boolean LJJIFFI(ApiTable apiTable) {
        Intrinsics.checkNotNullParameter(apiTable, "apiTable");
        UCTable uCTableLIZ = C379010Emm.LIZ(apiTable);
        if (uCTableLIZ == null || !uCTableLIZ.hasSync() || !uCTableLIZ.getStorage().LJFF().isLoaded()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final Observable<C379200En5> LJJII(ApiTable apiTable) {
        Intrinsics.checkNotNullParameter(apiTable, "apiTable");
        UCTable uCTableLIZ = C379010Emm.LIZ(apiTable);
        if (uCTableLIZ == null) {
            Observable<C379200En5> observableEmpty = Observable.empty();
            Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
            return observableEmpty;
        }
        Observable<C379200En5> observableObserveOn = TableUnifyStateManager.LIZJ(uCTableLIZ).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final UserCenterResponse<Integer> LJIJJLI(ApiTable primaryTable) {
        int size;
        Intrinsics.checkNotNullParameter(primaryTable, "primaryTable");
        UCTable uCTableLIZ = C379010Emm.LIZ(primaryTable);
        if (uCTableLIZ == null) {
            C379670Enq c379670Enq = UserCenterResponse.Companion;
            RuntimeException runtimeException = new RuntimeException("table error");
            c379670Enq.getClass();
            return C379670Enq.LIZ(runtimeException);
        }
        Object objLIZIZ = uCTableLIZ.getStorage().LJFF().LIZIZ();
        if (Result.m1873isSuccessimpl(objLIZIZ)) {
            C379670Enq c379670Enq2 = UserCenterResponse.Companion;
            if (Result.m1872isFailureimpl(objLIZIZ)) {
                objLIZIZ = null;
            }
            Map map = (Map) objLIZIZ;
            if (map != null) {
                size = map.size();
            } else {
                size = 0;
            }
            Integer numValueOf = Integer.valueOf(size);
            c379670Enq2.getClass();
            return C379670Enq.LIZIZ(numValueOf);
        }
        C379670Enq c379670Enq3 = UserCenterResponse.Companion;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objLIZIZ);
        if (thM1869exceptionOrNullimpl == null) {
            thM1869exceptionOrNullimpl = new RuntimeException("getRowsCacheCount failed");
        }
        c379670Enq3.getClass();
        return C379670Enq.LIZ(thM1869exceptionOrNullimpl);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final C379610Enk LJJI(ApiTable apiTable) {
        Intrinsics.checkNotNullParameter(apiTable, "apiTable");
        UCTable uCTableLIZ = C379010Emm.LIZ(apiTable);
        if (uCTableLIZ != null && uCTableLIZ.getDelegate().LIZ()) {
            InterfaceC379550Ene<?, ?> storage = uCTableLIZ.getStorage();
            if (uCTableLIZ.getConfig().LIZ && uCTableLIZ.hasSync()) {
                if (storage.LJII()) {
                    return new C379610Enk(true, false);
                }
                return new C379610Enk(storage.LJII(), storage.LJIIIZ());
            }
            return new C379610Enk(false, false);
        }
        return new C379610Enk(false, false);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final UserCenterResponse<Map<String, FamiliarModel>> LJII(C379490EnY p) {
        Intrinsics.checkNotNullParameter(p, "p");
        String[] strArr = p.LIZ;
        if (strArr != null && strArr.length != 0) {
            for (String str : strArr) {
                if (str != null && str.length() != 0) {
                    InterfaceC379390EnO<E> interfaceC379390EnOLJI = TableStorageIns.LIZ.LJ().LJI();
                    String[] strArr2 = p.LIZ;
                    ArrayList arrayList = new ArrayList();
                    for (String str2 : strArr2) {
                        if (str2 != null) {
                            arrayList.add(str2);
                        }
                    }
                    Object objLJIIJJI = interfaceC379390EnOLJI.LJIIJJI(arrayList);
                    if (Result.m1872isFailureimpl(objLJIIJJI)) {
                        C379670Enq c379670Enq = UserCenterResponse.Companion;
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objLJIIJJI);
                        if (thM1869exceptionOrNullimpl == null) {
                            thM1869exceptionOrNullimpl = new RuntimeException("");
                        }
                        c379670Enq.getClass();
                        return C379670Enq.LIZ(thM1869exceptionOrNullimpl);
                    }
                    if (Result.m1872isFailureimpl(objLJIIJJI)) {
                        objLJIIJJI = null;
                    }
                    Map mapEmptyMap = (Map) objLJIIJJI;
                    if (mapEmptyMap == null) {
                        mapEmptyMap = MapsKt__MapsKt.emptyMap();
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : mapEmptyMap.entrySet()) {
                        if (!((AbstractC380560EpH) entry.getValue()).LIZIZ()) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap.size()));
                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                        Object key = entry2.getKey();
                        C381450Eqi c381450Eqi = (C381450Eqi) entry2.getValue();
                        Intrinsics.checkNotNullParameter(c381450Eqi, "<this>");
                        linkedHashMap2.put(key, C381520Eqp.LJIIIZ(C381520Eqp.LJIIIIZZ(c381450Eqi)));
                    }
                    UserCenterResponse.Companion.getClass();
                    return C379670Enq.LIZIZ(linkedHashMap2);
                }
            }
        }
        C379670Enq c379670Enq2 = UserCenterResponse.Companion;
        RuntimeException runtimeException = new RuntimeException("param invalid");
        c379670Enq2.getClass();
        return C379670Enq.LIZ(runtimeException);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final Observable<Boolean> LJFF(C379600Enj config) {
        Intrinsics.checkNotNullParameter(config, "config");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call ensureTableLoaded start, [");
        UCTable uCTable = null;
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(config.LIZIZ, null, null, null, 0, null, AFLambdaS360S0000000_8.get$arr$(334), 31, null));
        sb.append(']');
        C379450EnU.LIZIZ(StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList();
        Iterator<ApiTable> it = config.LIZIZ.iterator();
        while (it.hasNext()) {
            UCTable uCTableLIZ = C379010Emm.LIZ(it.next());
            if (uCTableLIZ != null) {
                if (uCTableLIZ.getConfig().LIZJ == SyncRequestType.Single) {
                    arrayList.add(uCTableLIZ);
                } else if (uCTableLIZ.getConfig().LIZJ == SyncRequestType.Multiple && uCTableLIZ.isTableAndUCEnable()) {
                    uCTable = uCTableLIZ;
                }
            }
        }
        if (uCTable != null) {
            arrayList.add(uCTable);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("inner ensureTableListLoaded target: [");
        sb2.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, AFLambdaS360S0000000_8.get$arr$(331), 31, null));
        sb2.append(']');
        C379450EnU.LIZIZ(StringBuilderCache.release(sb2));
        Observable observableJust = Observable.just(Boolean.TRUE);
        Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            observableJust = observableJust.flatMap(new AFunctionS442S0100000_8(new ALambdaS231S0300000_8((UCTable) it2.next(), (UCTable) config, (C379600Enj) arrayList2, (List<UCTable>) 39), 20));
            Intrinsics.checkNotNullExpressionValue(observableJust, "flatMap(...)");
        }
        long j = config.LIZJ;
        if (j > 0) {
            observableJust = observableJust.timeout(j, TimeUnit.MILLISECONDS);
        }
        Observable<Boolean> observableObserveOn = observableJust.onErrorReturn(new AFunctionS442S0100000_8(AFLambdaS356S0000000_4.get$arr$(617), 20)).doOnNext(new AConsumerS96S0100000_8(new ALambdaS481S0200000_8(arrayList, arrayList2, 109), 43)).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final void LJIJI(List params, Function1 onSuccess) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        C382090Erk.LIZ(params, onSuccess);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final Flow<C378450Els<Object>> LIZ(ApiTable apiTable, C378150ElO config) {
        Intrinsics.checkNotNullParameter(apiTable, "apiTable");
        Intrinsics.checkNotNullParameter(config, "config");
        PublishSubject<C379650Eno> publishSubject = TableUnifyStateManager.LIZ;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) TableUnifyStateManager.LIZLLL;
        Object objMutableSharedFlow$default = concurrentHashMap.get(apiTable);
        if (objMutableSharedFlow$default == null) {
            objMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
            concurrentHashMap.put(apiTable, objMutableSharedFlow$default);
        }
        final MutableSharedFlow mutableSharedFlow = (MutableSharedFlow) objMutableSharedFlow$default;
        if (config.LIZ) {
            return new Flow<C378450Els<Object>>() { // from class: com.ss.android.ugc.aweme.usercenter.internal.logic.TableUnifyStateManager$observeTableChangeDetail$$inlined$filter$1
                @Override // kotlinx.coroutines.flow.Flow
                public final Object collect(FlowCollector<? super C378450Els<Object>> flowCollector, Continuation continuation) {
                    Object objCollect = mutableSharedFlow.collect(new AnonymousClass2(flowCollector), continuation);
                    if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return objCollect;
                    }
                    return Unit.INSTANCE;
                }

                /* renamed from: com.ss.android.ugc.aweme.usercenter.internal.logic.TableUnifyStateManager$observeTableChangeDetail$$inlined$filter$1$2, reason: invalid class name */
                public static final class AnonymousClass2<T> implements FlowCollector {
                    public final /* synthetic */ FlowCollector a;

                    @DebugMetadata(c = "com.ss.android.ugc.aweme.usercenter.internal.logic.TableUnifyStateManager$observeTableChangeDetail$$inlined$filter$1$2", f = "TableUnifyStateManager.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                    /* renamed from: com.ss.android.ugc.aweme.usercenter.internal.logic.TableUnifyStateManager$observeTableChangeDetail$$inlined$filter$1$2$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        public Object L$0;
                        public Object L$1;
                        public int label;
                        public /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(FlowCollector flowCollector) {
                        this.a = flowCollector;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                        /*
                            r6 = this;
                            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.usercenter.internal.logic.TableUnifyStateManager$observeTableChangeDetail$$inlined$filter$1.AnonymousClass2.AnonymousClass1
                            if (r0 == 0) goto L46
                            r5 = r8
                            com.ss.android.ugc.aweme.usercenter.internal.logic.TableUnifyStateManager$observeTableChangeDetail$$inlined$filter$1$2$1 r5 = (com.ss.android.ugc.aweme.usercenter.internal.logic.TableUnifyStateManager$observeTableChangeDetail$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r5
                            int r2 = r5.label
                            r1 = -2147483648(0xffffffff80000000, float:-0.0)
                            r0 = r2 & r1
                            if (r0 == 0) goto L46
                            int r2 = r2 - r1
                            r5.label = r2
                        L12:
                            java.lang.Object r1 = r5.result
                            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                            int r0 = r5.label
                            r3 = 1
                            if (r0 == 0) goto L25
                            if (r0 != r3) goto L4c
                            kotlin.ResultKt.throwOnFailure(r1)
                        L22:
                            kotlin.Unit r0 = kotlin.Unit.INSTANCE
                            return r0
                        L25:
                            kotlin.ResultKt.throwOnFailure(r1)
                            kotlinx.coroutines.flow.FlowCollector r2 = r6.a
                            r0 = r7
                            X.0Els r0 = (X.C378450Els) r0
                            java.lang.String r1 = r0.LIZ
                            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
                            java.lang.String r0 = r0.getCurUserId()
                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                            if (r0 == 0) goto L22
                            r5.label = r3
                            java.lang.Object r0 = r2.emit(r7, r5)
                            if (r0 != r4) goto L22
                            return r4
                        L46:
                            com.ss.android.ugc.aweme.usercenter.internal.logic.TableUnifyStateManager$observeTableChangeDetail$$inlined$filter$1$2$1 r5 = new com.ss.android.ugc.aweme.usercenter.internal.logic.TableUnifyStateManager$observeTableChangeDetail$$inlined$filter$1$2$1
                            r5.<init>(r8)
                            goto L12
                        L4c:
                            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                            r1.<init>(r0)
                            throw r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.usercenter.internal.logic.TableUnifyStateManager$observeTableChangeDetail$$inlined$filter$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }
            };
        }
        return mutableSharedFlow;
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final InterfaceC378990Emk<UserCenterResponse<List<C379630Enm>>> LIZJ(ApiTable primaryTable, C379460EnV p) {
        Intrinsics.checkNotNullParameter(primaryTable, "primaryTable");
        Intrinsics.checkNotNullParameter(p, "p");
        UCTable uCTableLIZ = C379010Emm.LIZ(primaryTable);
        if (uCTableLIZ == null) {
            return new DynamicQueryTask(AFLambdaS304S0000000_8.get$arr$(399));
        }
        return new DynamicQueryTask(new ALambdaS533S0200000_8(p, uCTableLIZ, 76));
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final InterfaceC378990Emk<UserCenterResponse<C379630Enm>> LJIIIIZZ(ApiTable primaryTable, C379460EnV p) {
        Intrinsics.checkNotNullParameter(primaryTable, "primaryTable");
        Intrinsics.checkNotNullParameter(p, "p");
        UCTable uCTableLIZ = C379010Emm.LIZ(primaryTable);
        if (uCTableLIZ == null) {
            return new DynamicQueryTask(AFLambdaS304S0000000_8.get$arr$(398));
        }
        return new DynamicQueryTask(new ALambdaS533S0200000_8(p, uCTableLIZ, 75));
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final InterfaceC380860Epl<UserCenterResponse<List<C379630Enm>>> LJJIII(ApiTable primaryTable, List<String> ids) {
        Intrinsics.checkNotNullParameter(primaryTable, "primaryTable");
        Intrinsics.checkNotNullParameter(ids, "ids");
        UCTable uCTableLIZ = C379010Emm.LIZ(primaryTable);
        if (uCTableLIZ == null) {
            return new SuspendQueryTask(new UserCenterRequestServiceImpl$getRowsFromRemote$table$1(null));
        }
        return new SuspendQueryTask(new UserCenterRequestServiceImpl$getRowsFromRemote$1(uCTableLIZ, ids, null));
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final UserCenterResponse<C379630Enm> LIZLLL(ApiTable primaryTable, String str) {
        C379630Enm c379630EnmTransferUserRow;
        Intrinsics.checkNotNullParameter(primaryTable, "primaryTable");
        UCTable uCTableLIZ = C379010Emm.LIZ(primaryTable);
        if (uCTableLIZ == null) {
            C379670Enq c379670Enq = UserCenterResponse.Companion;
            RuntimeException runtimeException = new RuntimeException("table error");
            c379670Enq.getClass();
            return C379670Enq.LIZ(runtimeException);
        }
        if (str != null && str.length() != 0) {
            InterfaceC379560Enf<M> interfaceC379560EnfLJFF = uCTableLIZ.getStorage().LJFF();
            if (interfaceC379560EnfLJFF.isLoaded()) {
                InterfaceC379220En7 interfaceC379220En7 = (InterfaceC379220En7) interfaceC379560EnfLJFF.query(str);
                if (interfaceC379220En7 != null) {
                    c379630EnmTransferUserRow = interfaceC379220En7.transferUserRow();
                } else {
                    c379630EnmTransferUserRow = null;
                }
                UserCenterResponse.Companion.getClass();
                return C379670Enq.LIZIZ(c379630EnmTransferUserRow);
            }
            C379670Enq c379670Enq2 = UserCenterResponse.Companion;
            RuntimeException runtimeException2 = new RuntimeException("memory not loaded");
            c379670Enq2.getClass();
            return C379670Enq.LIZ(runtimeException2);
        }
        C379670Enq c379670Enq3 = UserCenterResponse.Companion;
        RuntimeException runtimeException3 = new RuntimeException("primaryKey empty");
        c379670Enq3.getClass();
        return C379670Enq.LIZ(runtimeException3);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final Observable<Boolean> LJIIZILJ(ApiTable apiTable, long j) {
        Intrinsics.checkNotNullParameter(apiTable, "apiTable");
        UCTable uCTableLIZ = C379010Emm.LIZ(apiTable);
        if (uCTableLIZ != null && uCTableLIZ.getDelegate().LIZ()) {
            Observable observableLIZ = C379450EnU.LIZ(uCTableLIZ);
            if (j > 0) {
                observableLIZ = observableLIZ.timeout(j, TimeUnit.MILLISECONDS);
            }
            Observable<Boolean> observableDoOnNext = observableLIZ.onErrorReturn(new AFunctionS442S0100000_8(AFLambdaS356S0000000_4.get$arr$(616), 20)).observeOn(AndroidSchedulers.mainThread()).doOnNext(new AConsumerS96S0100000_8(new ALambdaS892S0100000_8(apiTable, 404), 43));
            Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
            return observableDoOnNext;
        }
        Observable<Boolean> observableJust = Observable.just(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
        return observableJust;
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final List<String> LJIIL(ApiTable primaryTable, List<String> primaryKeys) {
        Intrinsics.checkNotNullParameter(primaryTable, "primaryTable");
        Intrinsics.checkNotNullParameter(primaryKeys, "primaryKeys");
        UCTable uCTableLIZ = C379010Emm.LIZ(primaryTable);
        if (uCTableLIZ == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List keyList = CollectionsKt___CollectionsKt.filterNotNull(primaryKeys);
        Intrinsics.checkNotNullParameter(keyList, "keyList");
        Object objLIZIZ = uCTableLIZ.getStorage().LJFF().LIZIZ();
        if (Result.m1872isFailureimpl(objLIZIZ)) {
            objLIZIZ = null;
        }
        Map map = (Map) objLIZIZ;
        if (map == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : keyList) {
            if (map.containsKey(obj)) {
                arrayList.add(obj);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkContainsFromCache: ");
        sb.append(uCTableLIZ);
        sb.append(", keyList size: ");
        sb.append(keyList.size());
        sb.append(", result list size: ");
        sb.append(arrayList.size());
        C379350EnK.LIZIZ(StringBuilderCache.release(sb));
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.ArrayList] */
    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final UserCenterResponse<List<C379630Enm>> LJIILLIIL(ApiTable primaryTable, C379460EnV p) {
        InterfaceC379220En7 interfaceC379220En7;
        C379630Enm c379630EnmTransferUserRow;
        Object objEmptyList;
        Intrinsics.checkNotNullParameter(primaryTable, "primaryTable");
        Intrinsics.checkNotNullParameter(p, "p");
        UCTable uCTableLIZ = C379010Emm.LIZ(primaryTable);
        if (uCTableLIZ == null) {
            C379670Enq c379670Enq = UserCenterResponse.Companion;
            RuntimeException runtimeException = new RuntimeException("table error");
            c379670Enq.getClass();
            return C379670Enq.LIZ(runtimeException);
        }
        InterfaceC379390EnO interfaceC379390EnOLJFF = uCTableLIZ.getStorage().LJFF();
        Object obj = null;
        if (p.LIZ) {
            Object objLJIIJ = interfaceC379390EnOLJFF.LJIIJ();
            if (Result.m1872isFailureimpl(objLJIIJ)) {
                C379670Enq c379670Enq2 = UserCenterResponse.Companion;
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objLJIIJ);
                if (thM1869exceptionOrNullimpl == null) {
                    thM1869exceptionOrNullimpl = new RuntimeException("getRowsFromCache error");
                }
                c379670Enq2.getClass();
                return C379670Enq.LIZ(thM1869exceptionOrNullimpl);
            }
            if (!Result.m1872isFailureimpl(objLJIIJ)) {
                obj = objLJIIJ;
            }
            List list = (List) obj;
            if (list != null) {
                objEmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    objEmptyList.add(((InterfaceC379220En7) it.next()).transferUserRow());
                }
            } else {
                objEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            UserCenterResponse.Companion.getClass();
            return C379670Enq.LIZIZ(objEmptyList);
        }
        List<String> listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(p.LIZIZ);
        Object objLJIIJJI = interfaceC379390EnOLJFF.LJIIJJI(listFilterNotNull);
        if (Result.m1872isFailureimpl(objLJIIJJI)) {
            C379670Enq c379670Enq3 = UserCenterResponse.Companion;
            Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objLJIIJJI);
            if (thM1869exceptionOrNullimpl2 == null) {
                thM1869exceptionOrNullimpl2 = new RuntimeException("getRowsFromCache error");
            }
            c379670Enq3.getClass();
            return C379670Enq.LIZ(thM1869exceptionOrNullimpl2);
        }
        if (Result.m1872isFailureimpl(objLJIIJJI)) {
            objLJIIJJI = null;
        }
        Map map = (Map) objLJIIJJI;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listFilterNotNull) {
            if (map != null && (interfaceC379220En7 = (InterfaceC379220En7) map.get(obj2)) != null && (c379630EnmTransferUserRow = interfaceC379220En7.transferUserRow()) != null) {
                arrayList.add(c379630EnmTransferUserRow);
            }
        }
        UserCenterResponse.Companion.getClass();
        return C379670Enq.LIZIZ(arrayList);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final Observable<Boolean> LJIILL(ApiTable apiTable, RequestSource source, long j) {
        Intrinsics.checkNotNullParameter(apiTable, "apiTable");
        Intrinsics.checkNotNullParameter(source, "source");
        C379600Enj c379600Enj = new C379600Enj(source, ArraysKt___ArraysKt.toList(new ApiTable[]{apiTable}));
        c379600Enj.LIZJ = j;
        return LJFF(c379600Enj);
    }
}

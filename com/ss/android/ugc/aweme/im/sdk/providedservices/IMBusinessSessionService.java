package com.ss.android.ugc.aweme.im.sdk.providedservices;

import X.C1738730vEq;
import X.C1750190vXK;
import X.InterfaceC1738710vEo;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.homepage.ILegouMessageBizService;
import com.ss.android.ugc.aweme.homepage.ILegouMessageServiceDefaultImpl;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.bizCell.stickTop.BizStickTopCommonAbility;
import com.ss.android.ugc.aweme.im.sdk.utils.bizCell.stickTop.BusinessSessionStickTopManager;
import com.ss.android.ugc.aweme.im.service.sessionlist.IIMBusinessSessionService;
import com.ss.android.ugc.aweme.im.service.sessionlist.model.BaseCellModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class IMBusinessSessionService implements IIMBusinessSessionService {
    public static final Companion Companion = new Companion();
    public static volatile IMBusinessSessionService singletonServiceImplInstanceOfSPI;

    public static IMBusinessSessionService createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (IMBusinessSessionService.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new IMBusinessSessionService();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    /* renamed from: com.ss.android.ugc.aweme.im.sdk.providedservices.IMBusinessSessionService$observeUnreadMessageCount$1, reason: invalid class name */
    /* loaded from: classes29.dex */
    public static final class AnonymousClass1 implements DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
        public final IMBusinessSessionService$observeUnreadMessageCount$1$observer$1 observer;

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public final /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
            Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public final /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
            Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public final /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
            Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
        }

        @Override // androidx.lifecycle.LifecycleEventObserver
        public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public final /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
            Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
        }

        public final IMBusinessSessionService$observeUnreadMessageCount$1$observer$1 getObserver() {
            return this.observer;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [com.ss.android.ugc.aweme.im.sdk.providedservices.IMBusinessSessionService$observeUnreadMessageCount$1$observer$1] */
        public AnonymousClass1(final Function1<? super Integer, Unit> function1) {
            this.observer = new InterfaceC1738710vEo() { // from class: com.ss.android.ugc.aweme.im.sdk.providedservices.IMBusinessSessionService$observeUnreadMessageCount$1$observer$1
                @Override // X.InterfaceC1738710vEo
                public void refreshUnReadCount(int i) {
                    function1.invoke(Integer.valueOf(i));
                }
            };
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onCreate(LifecycleOwner owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            int i = C1738730vEq.LIZ;
            C1738730vEq.LIZIZ(this.observer);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onDestroy(LifecycleOwner owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            int i = C1738730vEq.LIZ;
            C1738730vEq.LIZJ(this.observer);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.sessionlist.IIMBusinessSessionService
    public int getUnreadMessageCount() {
        return C1738730vEq.LIZ();
    }

    public static final class Companion {
        public final IIMBusinessSessionService get() {
            IIMBusinessSessionService iIMBusinessSessionServiceCreateIIMBusinessSessionServicebyMonsterPlugin = IMBusinessSessionService.createIIMBusinessSessionServicebyMonsterPlugin(false);
            Intrinsics.checkNotNullExpressionValue(iIMBusinessSessionServiceCreateIIMBusinessSessionServicebyMonsterPlugin, "getService(...)");
            return iIMBusinessSessionServiceCreateIIMBusinessSessionServicebyMonsterPlugin;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.sessionlist.IIMBusinessSessionService
    public void tryLoadStickTopKevaData() {
        if (BizStickTopCommonAbility.e && !BizStickTopCommonAbility.b) {
            ConcurrentHashMap<String, Integer> concurrentHashMap = BizStickTopCommonAbility.f;
            if (!(!concurrentHashMap.isEmpty())) {
                BizStickTopCommonAbility.b = true;
                IMKevaConfig.Companion.getClass();
                Map<String, Integer> bizSessionStickTopStatus = C1750190vXK.LIZ().getBizSessionStickTopStatus();
                if (bizSessionStickTopStatus != null && (true ^ bizSessionStickTopStatus.isEmpty())) {
                    concurrentHashMap.putAll(bizSessionStickTopStatus);
                }
            }
        }
    }

    public static IIMBusinessSessionService createIIMBusinessSessionServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIMBusinessSessionService.class, z);
        if (serviceFromMap != null) {
            return (IIMBusinessSessionService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.im.service.sessionlist.IIMBusinessSessionService
    public boolean isBusinessSessionExpOpen(IIMBusinessSessionService.Source from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (isShowEcomSession(from)) {
            return true;
        }
        return from == IIMBusinessSessionService.Source.ECOM ? false : false;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.util.LinkedHashMap] */
    @Override // com.ss.android.ugc.aweme.im.service.sessionlist.IIMBusinessSessionService
    public Map<String, Object> getBusinessInfoExtra(IIMBusinessSessionService.Source from) {
        Intrinsics.checkNotNullParameter(from, "from");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = new LinkedHashMap();
        }
        return (Map) callScope.getCallResult().value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.im.service.sessionlist.IIMBusinessSessionService
    public boolean isShowEcomSession(IIMBusinessSessionService.Source from) {
        Intrinsics.checkNotNullParameter(from, "from");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.im.service.sessionlist.IIMBusinessSessionService
    public boolean isBusinessSessionTop(String sessionId, BaseCellModel model) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(model, "model");
        return BusinessSessionStickTopManager.LIZIZ(sessionId, model);
    }

    @Override // com.ss.android.ugc.aweme.im.service.sessionlist.IIMBusinessSessionService
    public void observeUnreadMessageCount(Lifecycle lifecycle, Function1<? super Integer, Unit> updateCallback) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(updateCallback, "updateCallback");
        lifecycle.addObserver(new AnonymousClass1(updateCallback));
    }

    @Override // com.ss.android.ugc.aweme.im.service.sessionlist.IIMBusinessSessionService
    public BaseCellModel getConversation(String conversationId, IIMBusinessSessionService.Source from) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(from, "from");
        if (isShowEcomSession(from)) {
            ILegouMessageServiceDefaultImpl.LJIJ().getConversation(conversationId);
            return null;
        }
        BaseSessionListLogic.Companion.getClass();
        return BaseSessionListLogic.businessSessionMapGlobal.get(conversationId);
    }

    @Override // com.ss.android.ugc.aweme.im.service.sessionlist.IIMBusinessSessionService
    public <T extends BaseCellModel> void addConversations(List<T> list, IIMBusinessSessionService.Source from) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(from, "from");
        TraceLog traceLog = new TraceLog(System.currentTimeMillis());
        traceLog.LIZIZ("IMBusinessSessionService_addConversations", true);
        IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "IMBusinessSessionService_addConversations", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog.LIZ)), TuplesKt.to("from", from.toString()), TuplesKt.to("size", Integer.valueOf(list.size()))));
        if (isShowEcomSession(from)) {
            ILegouMessageServiceDefaultImpl.LJIJ().LJIILJJIL(list);
        } else {
            BaseSessionListLogic.Companion.getClass();
            BaseSessionListLogic.Companion.LJIILIIL(list, traceLog);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.sessionlist.IIMBusinessSessionService
    public <T extends BaseCellModel> void deleteConversations(List<T> list, IIMBusinessSessionService.Source from) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(from, "from");
        TraceLog traceLog = new TraceLog(System.currentTimeMillis());
        traceLog.LIZIZ("IMBusinessSessionService_deleteConversations", true);
        IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "IMBusinessSessionService_deleteConversations", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog.LIZ)), TuplesKt.to("from", from.toString()), TuplesKt.to("size", Integer.valueOf(list.size()))));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((BaseCellModel) it.next()).setDelete(Boolean.TRUE);
        }
        if (isShowEcomSession(from)) {
            ILegouMessageServiceDefaultImpl.LJIJ().LJIIIZ(list);
        } else {
            BaseSessionListLogic.Companion.getClass();
            BaseSessionListLogic.Companion.LJIILIIL(list, traceLog);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.sessionlist.IIMBusinessSessionService
    public Map<String, BaseCellModel> getConversation(int i, IIMBusinessSessionService.Source from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (isShowEcomSession(from)) {
            return ILegouMessageServiceDefaultImpl.LJIJ().getConversation();
        }
        BaseSessionListLogic.Companion.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, BaseCellModel> entry : BaseSessionListLogic.businessSessionMapGlobal.entrySet()) {
            Integer cardType = entry.getValue().getCardType();
            if (cardType != null && cardType.intValue() == i) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.im.service.sessionlist.IIMBusinessSessionService
    public <T extends BaseCellModel> void updateConversation(T model, IIMBusinessSessionService.Source from) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(from, "from");
        TraceLog traceLog = new TraceLog(System.currentTimeMillis());
        traceLog.LIZIZ("IMBusinessSessionService_updateConversation", true);
        IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "IMBusinessSessionService_updateConversation", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog.LIZ)), TuplesKt.to("from", from.toString()), TuplesKt.to("model", model.toString())));
        if (isShowEcomSession(from)) {
            ILegouMessageServiceDefaultImpl.LJIJ().LJIIL(model);
            return;
        }
        BaseSessionListLogic.Companion companion = BaseSessionListLogic.Companion;
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(model);
        companion.getClass();
        BaseSessionListLogic.Companion.LJIILIIL(listMutableListOf, traceLog);
    }

    @Override // com.ss.android.ugc.aweme.im.service.sessionlist.IIMBusinessSessionService
    public <T extends BaseCellModel> void deleteAndAddConversations(List<T> deleteList, List<T> addList, IIMBusinessSessionService.Source from) {
        Intrinsics.checkNotNullParameter(deleteList, "deleteList");
        Intrinsics.checkNotNullParameter(addList, "addList");
        Intrinsics.checkNotNullParameter(from, "from");
        TraceLog traceLog = new TraceLog(System.currentTimeMillis());
        traceLog.LIZIZ("IMBusinessSessionService_deleteAndAddConversations", true);
        IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "IMBusinessSessionService_deleteAndAddConversations", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog.LIZ)), TuplesKt.to("from", from.toString()), TuplesKt.to("add_size", Integer.valueOf(addList.size())), TuplesKt.to("delete_size", Integer.valueOf(deleteList.size()))));
        Iterator<T> it = deleteList.iterator();
        while (it.hasNext()) {
            ((BaseCellModel) it.next()).setDelete(Boolean.TRUE);
        }
        if (isShowEcomSession(from)) {
            ILegouMessageBizService iLegouMessageBizServiceLJIJ = ILegouMessageServiceDefaultImpl.LJIJ();
            iLegouMessageBizServiceLJIJ.LJIIIZ(deleteList);
            iLegouMessageBizServiceLJIJ.LJIILJJIL(addList);
        } else {
            BaseSessionListLogic.Companion companion = BaseSessionListLogic.Companion;
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(deleteList);
            arrayList.addAll(addList);
            companion.getClass();
            BaseSessionListLogic.Companion.LJIILIIL(arrayList, traceLog);
        }
    }
}

package com.ss.android.ugc.aweme.im.ecom.ui.list;

import X.AbstractC1861480yQp;
import X.C1831510xeU;
import X.C1861850yRQ;
import X.C1861980yRd;
import X.C1862140yRt;
import X.InterfaceC1861440yQl;
import X.InterfaceC1861800yRL;
import X.InterfaceC1862120yRr;
import Y.AConsumerS123S0100000_36;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.ecom.api.EcomListApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.ServiceTabListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListState;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.BusinessSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.loadingstatus.LoadingStatusApi;
import com.ss.android.ugc.aweme.im.sdk.providedservices.BusinessSessionProxyManager;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.sessionlist.model.BaseCellModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes31.dex */
public final class EcomSessionListLogic extends ServiceTabListLogic implements EcomSessionListApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1861850yRQ Companion;
    public static final HashSet<String> whiteListNoticeId;
    public final ReadOnlyProperty ecomSessionListUiApi$delegate;
    public long enterPageTs;
    public final ReadOnlyProperty loadingStatusApi$delegate;
    public final C1861980yRd redPointListener;

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.ServiceTabListLogic, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi
    public int getTag() {
        return 13;
    }

    public final long getEnterPageTs() {
        return this.enterPageTs;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic
    public void handleNoticeListUpdate() {
        fetchList();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.ServiceTabListLogic, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic
    public List<SessionInteract> assembleListData() {
        return super.assembleListData();
    }

    public final EcomSessionListUiApi getEcomSessionListUiApi() {
        return (EcomSessionListUiApi) this.ecomSessionListUiApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final LoadingStatusApi getLoadingStatusApi() {
        return (LoadingStatusApi) this.loadingStatusApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final void fetchList() {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1861440yQl awemeNotice = platformAbility.getAwemeNotice();
        if (awemeNotice != null) {
            platformAbility.getAwemeNotice().LJJIJLIJ();
            awemeNotice.LJI(801);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0yRQ] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EcomSessionListLogic.class, "loadingStatusApi", "getLoadingStatusApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/sessioncontent/loadingstatus/LoadingStatusApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EcomSessionListLogic.class, "ecomSessionListUiApi", "getEcomSessionListUiApi()Lcom/ss/android/ugc/aweme/im/ecom/ui/list/EcomSessionListUiApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        Companion = new Object() { // from class: X.0yRQ
        };
        whiteListNoticeId = new HashSet<>();
        BusinessSessionProxyManager.INSTANCE.registerEcom();
    }

    @Override // com.ss.android.ugc.aweme.im.ecom.ui.list.EcomSessionListApi
    public void clearAllUnRead() {
        Iterator<Map.Entry<String, BusinessSessionInteract>> it = getBusinessInteractMap().entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().h.setUnreadCnt(0L);
        }
        BaseSessionListLogic.Companion.getClass();
        for (Map.Entry<String, AbstractC1861480yQp> entry : BaseSessionListLogic.externalInteractMapGlobal.entrySet()) {
            if (acceptThisExternalInteract(entry.getValue())) {
                entry.getValue().LJIJ();
            }
        }
        SessionListLogic.onRefreshUI$default(this, assembleListData(), null, false, false, null, null, "clearAllUnRead", 62, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.ServiceTabListLogic, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic
    public void doOnInit() {
        fetchList();
        BaseSessionListLogic.Companion.getClass();
        ConcurrentHashMap<String, AbstractC1861480yQp> concurrentHashMap = BaseSessionListLogic.externalInteractMapGlobal;
        if (!concurrentHashMap.isEmpty()) {
            Collection<AbstractC1861480yQp> collectionValues = concurrentHashMap.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            for (AbstractC1861480yQp abstractC1861480yQp : collectionValues) {
                Intrinsics.checkNotNull(abstractC1861480yQp);
                if (acceptThisExternalInteract(abstractC1861480yQp)) {
                    abstractC1861480yQp.k = "2";
                    BaseSessionListLogic.Companion companion = BaseSessionListLogic.Companion;
                    Context context = (Context) getInjectionAware().get(Context.class, null);
                    InterfaceC1861800yRL interactContext = getInteractContext();
                    companion.getClass();
                    BaseSessionListLogic.Companion.LJIIIIZZ(abstractC1861480yQp, context, interactContext);
                    getNoticeInteracts().put(abstractC1861480yQp.a, abstractC1861480yQp);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.ServiceTabListLogic, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getAwemeNotice().LJIILLIIL(this.redPointListener);
        Class clsLIZIZ = platformAbility.getBizSession().LIZIZ();
        if (clsLIZIZ != null) {
            BusinessSessionProxyManager.INSTANCE.onLogout("EcomSession", clsLIZIZ);
        }
        TraceLog traceLog = new TraceLog(System.currentTimeMillis());
        traceLog.LIZIZ("EcomSessionListLogic_onDestroy", true);
        BaseSessionListLogic.Companion.getClass();
        for (Map.Entry<String, AbstractC1861480yQp> entry : BaseSessionListLogic.externalInteractMapGlobal.entrySet()) {
            if (whiteListNoticeId.contains(entry.getKey())) {
                entry.getValue().k = null;
                entry.getValue().LJIIL();
                BaseSessionListLogic.Companion companion = BaseSessionListLogic.Companion;
                AbstractC1861480yQp value = entry.getValue();
                companion.getClass();
                BaseSessionListLogic.Companion.LJIILL(value, traceLog);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.ServiceTabListLogic, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getAwemeNotice().LJJIIZI(this.redPointListener);
        Class clsLIZIZ = platformAbility.getBizSession().LIZIZ();
        if (clsLIZIZ != null) {
            BusinessSessionProxyManager.INSTANCE.load(2, clsLIZIZ);
        }
        ArrayList arrayList = new ArrayList();
        List<Integer> listLIZJ = platformAbility.getAwemeNotice().LIZJ();
        if (listLIZJ == null) {
            listLIZJ = CollectionsKt__CollectionsJVMKt.listOf(59);
        }
        arrayList.addAll(listLIZJ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList));
        sb.append(']');
        ((EcomListApi) C1831510xeU.LIZ(EcomListApi.class)).markRead(StringBuilderCache.release(sb)).subscribeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS123S0100000_36((Function1) AFLambdaS394S0000000_36.get$arr$(55), 19), new AConsumerS123S0100000_36((Function1) AFLambdaS383S0000000_25.get$arr$(407), 19), new Action() { // from class: X.0yRZ
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        });
        if (getBusinessInteractMap().isEmpty()) {
            getLoadingStatusApi().showLoading(0L);
        }
    }

    public final void setEnterPageTs(long j) {
        this.enterPageTs = j;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.ServiceTabListLogic, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic
    public boolean acceptThisCellModel(BaseCellModel cellModel) {
        Intrinsics.checkNotNullParameter(cellModel, "cellModel");
        return super.acceptThisCellModel(cellModel);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.ServiceTabListLogic, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic
    public boolean acceptThisExternalInteract(AbstractC1861480yQp external) {
        Intrinsics.checkNotNullParameter(external, "external");
        return whiteListNoticeId.contains(external.a);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFetchMultiEvent(C1862140yRt event) {
        Intrinsics.checkNotNullParameter(event, "event");
        IMLog.i("ecom session list receive fetch multi event");
        fetchList();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0yRd] */
    public EcomSessionListLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.loadingStatusApi$delegate = getInjectionAware().LJIIIZ(this, LoadingStatusApi.class, null);
        this.ecomSessionListUiApi$delegate = getInjectionAware().LJIIIZ(this, EcomSessionListUiApi.class, "114");
        this.redPointListener = new InterfaceC1862120yRr() { // from class: X.0yRd
        };
        this.enterPageTs = System.currentTimeMillis();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.ServiceTabListLogic, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic, X.InterfaceC515840K4t
    public void onUpdateBusinessData(List<BaseCellModel> list, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
        super.onUpdateBusinessData(list, traceLog);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic, X.InterfaceC515840K4t
    public void onUpdateExternalInteract(AbstractC1861480yQp external, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(external, "external");
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
        PlatformAbility.LIZIZ.getAwemeNotice().LJIILIIL();
        if (acceptThisExternalInteract(external)) {
            external.k = "2";
        }
        super.onUpdateExternalInteract(external, traceLog);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.ServiceTabListLogic, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic
    public void onRefreshUI(List<? extends SessionInteract> list, List<? extends SessionInteract> list2, boolean z, boolean z2, SessionListState.LoadMoreStatus loadMoreStatus, TraceLog traceLog, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        boolean z3 = true;
        if (!getBusinessInteractMap().isEmpty()) {
            getLoadingStatusApi().reset();
            getEcomSessionListUiApi().setShowEmptyFlag(false);
        } else if (System.currentTimeMillis() - this.enterPageTs < 2000) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "EcomSessionListLogic_onRefreshUI");
            transmitHandler.postDelayed(new Runnable() { // from class: X.0yRC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SessionListLogic.onRefreshUI$default(this.a, this.a.assembleListData(), null, false, false, null, null, "ecom", 62, null);
                }
            }, 2000L);
            return;
        } else {
            getLoadingStatusApi().reset();
            EcomSessionListUiApi ecomSessionListUiApi = getEcomSessionListUiApi();
            if (list == null || !list.isEmpty()) {
                z3 = false;
            }
            ecomSessionListUiApi.setShowEmptyFlag(z3);
        }
        super.onRefreshUI(list, list2, z, z2, loadMoreStatus, traceLog, "ecom_super");
    }
}

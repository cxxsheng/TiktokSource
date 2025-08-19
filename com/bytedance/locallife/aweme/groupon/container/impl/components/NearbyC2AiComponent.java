package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.AbstractC981210bX2;
import X.C861503Ic;
import X.C979390bU6;
import X.C980760bWJ;
import X.C981220bX3;
import X.C981450bXQ;
import X.C981460bXR;
import X.InterfaceC973680bKt;
import X.InterfaceC980940bWb;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.locallife.aweme.groupon.ai.NearbyClientAiBusiness;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedPrefetchOptExperiment;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class NearbyC2AiComponent extends AbstractC981210bX2 {
    public final C979390bU6 i;
    public final C981460bXR j;

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onDestroy() {
        List<? extends NearbyClientAiBusiness> list;
        this.i.LIZLLL();
        if (this.a.getPageType() == NearbyPageType.TAB_GROUP_BUY && (list = this.j.LIZIZ) != null) {
            for (final NearbyClientAiBusiness nearbyClientAiBusiness : list) {
                ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.0bXU
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId())).removeMessageHandler(nearbyClientAiBusiness.getBusinessName());
                    }
                });
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List<? extends com.bytedance.locallife.aweme.groupon.ai.NearbyClientAiBusiness>] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.List] */
    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onCreate() {
        MutableLiveData<Pair<String, String>> onEnter;
        ?? arrayList;
        this.i.LIZJ();
        if (this.a.getPageType() == NearbyPageType.TAB_GROUP_BUY) {
            final C981460bXR c981460bXR = this.j;
            if (c981460bXR.LIZIZ == null) {
                if (!NearbyC2FeedPrefetchOptExperiment.LIZ().LIZ()) {
                    arrayList = CollectionsKt__CollectionsKt.emptyList();
                } else {
                    ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf("poi_feed_card_preload_galileo", "poi_feed_product_card_preload_galileo");
                    arrayList = new ArrayList();
                    Iterator it = arrayListArrayListOf.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        NearbyClientAiBusiness nearbyClientAiBusiness = NearbyClientAiBusiness.POI_FEED_CARD_PRELOAD_GALILEO;
                        if (!Intrinsics.areEqual(next, nearbyClientAiBusiness.getBusinessName())) {
                            nearbyClientAiBusiness = NearbyClientAiBusiness.POI_FEED_PRODUCT_CARD_PRELOAD_GALILEO;
                            if (Intrinsics.areEqual(next, nearbyClientAiBusiness.getBusinessName())) {
                            }
                        }
                        arrayList.add(nearbyClientAiBusiness);
                    }
                }
                c981460bXR.LIZIZ = arrayList;
                c981460bXR.LIZJ = new C981450bXQ(NearbyC2FeedPrefetchOptExperiment.LIZ().LIZIZ(), 60000L);
                c981460bXR.LIZLLL = new C981450bXQ(NearbyC2FeedPrefetchOptExperiment.LIZ().LIZLLL(), NearbyC2FeedPrefetchOptExperiment.LIZ().LJ() * 1000);
            }
            List<? extends NearbyClientAiBusiness> list = c981460bXR.LIZIZ;
            if (list != null) {
                for (final NearbyClientAiBusiness nearbyClientAiBusiness2 : list) {
                    ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: com.bytedance.locallife.aweme.groupon.container.impl.preload.GrouponClientAiPreloadMsgManager$registerPitayaScene$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
                            String businessName = nearbyClientAiBusiness2.getBusinessName();
                            final C981460bXR c981460bXR2 = c981460bXR;
                            core.registerApplogRunEventCallback(businessName, new PTYTaskResultCallback() { // from class: com.bytedance.locallife.aweme.groupon.container.impl.preload.GrouponClientAiPreloadMsgManager$registerPitayaScene$1.1
                                @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                                public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                                    JSONObject params;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("onResult handleMsg...msg = ");
                                    JSONObject params2 = null;
                                    if (pTYTaskData != null) {
                                        params = pTYTaskData.getParams();
                                    } else {
                                        params = null;
                                    }
                                    sb.append(params);
                                    StringBuilderCache.release(sb);
                                    C981460bXR c981460bXR3 = c981460bXR2;
                                    c981460bXR3.getClass();
                                    try {
                                        Gson gson = c981460bXR3.LIZ;
                                        if (pTYTaskData != null) {
                                            params2 = pTYTaskData.getParams();
                                        }
                                        ClientAiFeedCardInfo clientAiFeedCardInfo = (ClientAiFeedCardInfo) gson.fromJson(String.valueOf(params2), ClientAiFeedCardInfo.class);
                                        if (clientAiFeedCardInfo != null && !Intrinsics.areEqual(clientAiFeedCardInfo.getNeedPreload(), Boolean.FALSE)) {
                                            List<String> poiList = clientAiFeedCardInfo.getPoiList();
                                            if (poiList != null && !poiList.isEmpty()) {
                                                c981460bXR3.LIZ(clientAiFeedCardInfo);
                                            }
                                            List<String> productList = clientAiFeedCardInfo.getProductList();
                                            if (productList != null && !productList.isEmpty()) {
                                                c981460bXR3.LIZIZ(clientAiFeedCardInfo);
                                            }
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.con.im.pre1.gro73", "hms", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                            });
                        }
                    });
                }
            }
        }
        NearbyContainerViewModel nearbyContainerViewModelLJII = this.a.LJII();
        if (nearbyContainerViewModelLJII != null && (onEnter = nearbyContainerViewModelLJII.getOnEnter()) != null) {
            onEnter.observe(this.c, new C861503Ic(new ALambdaS907S0100000_23(this, 109)));
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void LIZIZ(C981220bX3 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.j.LJ = false;
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void LIZJ(C981220bX3 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.j.LJ = true;
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC989880bl1
    public final void LJI(View view) {
        this.i.LIZJ = (C980760bWJ) this.a.LIZJ(C980760bWJ.class);
        this.i.LIZIZ = this.b.Qy();
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2AiComponent(InterfaceC973680bKt nearbyC2Context, InterfaceC980940bWb pageAbility) {
        super(nearbyC2Context, pageAbility);
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        C979390bU6 c979390bU6 = new C979390bU6();
        c979390bU6.LIZ = nearbyC2Context.getPageType();
        this.i = c979390bU6;
        C981460bXR c981460bXR = new C981460bXR();
        c981460bXR.LJFF = nearbyC2Context;
        this.j = c981460bXR;
    }
}

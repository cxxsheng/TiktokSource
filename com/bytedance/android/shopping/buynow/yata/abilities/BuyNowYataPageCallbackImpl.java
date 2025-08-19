package com.bytedance.android.shopping.buynow.yata.abilities;

import X.C0E6E;
import X.C0E6Y;
import X.C350280DhX;
import X.C350410Dhk;
import X.C350460Dhp;
import X.C350490Dhs;
import X.C350500Dht;
import X.C350510Dhu;
import X.C352290Dkm;
import X.C352310Dko;
import X.C352320Dkp;
import X.C352340Dkr;
import X.C352370Dku;
import X.C352810Dlc;
import X.C353200DmF;
import X.C353740Dn7;
import X.C357790Dte;
import X.C357800Dtf;
import X.C357840Dtj;
import X.C358600Dux;
import X.C363140E5l;
import X.ChoreographerFrameCallbackC352330Dkq;
import X.HandlerC361100Dyz;
import X.InterfaceC337280D3z;
import X.InterfaceC363410E6m;
import X.InterfaceC363520E6x;
import Y.AActionS573S0100000_7;
import Y.ASListenerS3S0100000_7;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.model.order.IBuyNowQuery;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.popup.IPopupConfig;
import com.bytedance.android.ec.yata.common.protocol.Strategy;
import com.bytedance.android.ec.yata.common.protocol.YataProtocol;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkData;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.android.ec.yata.common.protocol.data.NodeData;
import com.bytedance.android.ec.yata.store.core.YataStoreData;
import com.bytedance.android.ec.yata.store.node.RenderNode;
import com.bytedance.android.shopping.base.event.EventActionImpl;
import com.bytedance.android.shopping.buynow.cache.UltimateBuyCacheHelper;
import com.bytedance.android.shopping.buynow.cache.UltimateBuyCacheQueryHelper;
import com.bytedance.android.shopping.buynow.container.BuyNowFragment;
import com.bytedance.android.shopping.buynow.monitor.param.BuyNowFirstScreenNode;
import com.bytedance.android.shopping.buynow.tracker.BuyNowLog;
import com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Completable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS128S0400000_7;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class BuyNowYataPageCallbackImpl implements InterfaceC363520E6x {
    public final BuyNowFragment LIZ;
    public final BuyNowViewModel LIZIZ;
    public final BuyNowFragment LIZJ;
    public final Lazy LIZLLL;

    @Override // X.C0E70
    @Deprecated(message = "老版的临时过渡的接口方法，SDK不再深度维护，最好不要使用")
    public final void LIZLLL(RenderNode renderNode) {
    }

    @Override // X.C0E7B
    public final void LJI(C357800Dtf c357800Dtf) {
    }

    @Override // X.C0E6N
    public final void LJIIIIZZ(C0E6Y c0e6y, IPopupConfig iPopupConfig, Map<String, ? extends View> map) {
    }

    @Override // X.C0E70
    public final void LIZ() {
        C350500Dht c350500DhtLIZ;
        C350460Dhp c350460Dhp;
        ConcurrentHashMap<String, Long> concurrentHashMap;
        final C352320Dkp c352320Dkp = (C352320Dkp) this.LIZLLL.getValue();
        if (!c352320Dkp.LIZLLL.get()) {
            if (!c352320Dkp.LIZIZ.a.LIZIZ() || ((c350500DhtLIZ = C350490Dhs.LIZ(c352320Dkp.LIZIZ.a.LIZIZ)) != null && (c350460Dhp = c350500DhtLIZ.LIZ) != null && (concurrentHashMap = c350460Dhp.LJFF) != null && concurrentHashMap.containsKey(BuyNowFirstScreenNode.RENDER_START.getValue()))) {
                if (c352320Dkp.LIZLLL.compareAndSet(false, true)) {
                    final C350500Dht c350500DhtLIZ2 = C350490Dhs.LIZ(c352320Dkp.LIZIZ.a.LIZIZ);
                    Choreographer.getInstance().postFrameCallback(new ChoreographerFrameCallbackC352330Dkq(new C352340Dkr(c352320Dkp.LIZJ, new Runnable() { // from class: X.0Dho
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            IBuyNowQuery iBuyNowQuery;
                            ConcurrentHashMap<String, Long> concurrentHashMap2;
                            String str;
                            String queryParam;
                            C350460Dhp c350460Dhp2;
                            C350460Dhp c350460Dhp3;
                            C350460Dhp c350460Dhp4;
                            C350460Dhp c350460Dhp5;
                            C350460Dhp c350460Dhp6;
                            C350500Dht c350500Dht = c350500DhtLIZ2;
                            if (c350500Dht != null && (c350460Dhp6 = c350500Dht.LIZ) != null) {
                                c350460Dhp6.LIZ(BuyNowFirstScreenNode.RENDER_END, System.currentTimeMillis());
                            }
                            C350500Dht c350500Dht2 = c350500DhtLIZ2;
                            if (c350500Dht2 != null && (c350460Dhp5 = c350500Dht2.LIZ) != null) {
                                c350460Dhp5.LIZ(BuyNowFirstScreenNode.STANDARD_RENDER_END, System.currentTimeMillis());
                            }
                            C350500Dht c350500Dht3 = c350500DhtLIZ2;
                            if (c350500Dht3 != null && (c350460Dhp4 = c350500Dht3.LIZ) != null) {
                                c350460Dhp4.LIZ(BuyNowFirstScreenNode.INTERACTIVE, System.currentTimeMillis());
                            }
                            C350500Dht c350500Dht4 = c350500DhtLIZ2;
                            if (c350500Dht4 != null && (c350460Dhp3 = c350500Dht4.LIZ) != null) {
                                c350460Dhp3.LIZ(BuyNowFirstScreenNode.END, System.currentTimeMillis());
                            }
                            BuyNowLog.LIZLLL("BuyNowFragment", "firstscreen render finish");
                            BuyNowFragment buyNowFragment = c352320Dkp.LIZ;
                            buyNowFragment.getClass();
                            if (ECAppInfoService.INSTANCE.isLocalTest() && (iBuyNowQuery = buyNowFragment.xV().a.LIZ) != null && iBuyNowQuery.getQueryParam("performance_test_id") != null) {
                                C350500Dht c350500Dht5 = buyNowFragment.v;
                                if (c350500Dht5 == null || (c350460Dhp2 = c350500Dht5.LIZ) == null || (concurrentHashMap2 = c350460Dhp2.LJFF) == null) {
                                    concurrentHashMap2 = new ConcurrentHashMap<>();
                                }
                                EventActionImpl eventActionImpl = new EventActionImpl();
                                Pair[] pairArr = new Pair[15];
                                pairArr[0] = TuplesKt.to("type", "PERFORMANCE_TEST");
                                pairArr[1] = TuplesKt.to("btm", C350440Dhn.LIZ(buyNowFragment.xV().a.LJI));
                                pairArr[2] = TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI");
                                pairArr[3] = TuplesKt.to("EVENT_PAGE_TECHNOLOGY", "YATA_ANDROID");
                                if (buyNowFragment.xV().a.LIZ()) {
                                    str = "pay_pad";
                                } else {
                                    str = "submit_orders";
                                }
                                pairArr[4] = TuplesKt.to("page_name", str);
                                pairArr[5] = TuplesKt.to("os", "android");
                                IBuyNowQuery iBuyNowQuery2 = buyNowFragment.xV().a.LIZ;
                                if (iBuyNowQuery2 != null) {
                                    queryParam = iBuyNowQuery2.getQueryParam("performance_test_id");
                                } else {
                                    queryParam = null;
                                }
                                pairArr[6] = TuplesKt.to("taskId", queryParam);
                                pairArr[7] = TuplesKt.to("preContainerTime", -1);
                                BuyNowFirstScreenNode buyNowFirstScreenNode = BuyNowFirstScreenNode.INTERACTIVE;
                                long jLJII = C337620D5h.LJII(concurrentHashMap2.get(buyNowFirstScreenNode.getValue()));
                                BuyNowFirstScreenNode buyNowFirstScreenNode2 = BuyNowFirstScreenNode.CONTAINER_INIT_START;
                                pairArr[8] = TuplesKt.to("ttiTime", Long.valueOf(jLJII - C337620D5h.LJII(concurrentHashMap2.get(buyNowFirstScreenNode2.getValue()))));
                                long jLJII2 = C337620D5h.LJII(concurrentHashMap2.get(buyNowFirstScreenNode.getValue()));
                                BuyNowFirstScreenNode buyNowFirstScreenNode3 = BuyNowFirstScreenNode.RENDER_END;
                                pairArr[9] = TuplesKt.to("renderAfterTime", Long.valueOf(jLJII2 - C337620D5h.LJII(concurrentHashMap2.get(buyNowFirstScreenNode3.getValue()))));
                                pairArr[10] = TuplesKt.to("renderTime", Long.valueOf(C337620D5h.LJII(concurrentHashMap2.get(buyNowFirstScreenNode3.getValue())) - C337620D5h.LJII(concurrentHashMap2.get(BuyNowFirstScreenNode.RENDER_START.getValue()))));
                                long jLJII3 = C337620D5h.LJII(concurrentHashMap2.get(BuyNowFirstScreenNode.REQUEST_END.getValue()));
                                BuyNowFirstScreenNode buyNowFirstScreenNode4 = BuyNowFirstScreenNode.REQUEST_START;
                                pairArr[11] = TuplesKt.to("requestTime", Long.valueOf(jLJII3 - C337620D5h.LJII(concurrentHashMap2.get(buyNowFirstScreenNode4.getValue()))));
                                BuyNowFirstScreenNode buyNowFirstScreenNode5 = BuyNowFirstScreenNode.PAGE_START;
                                pairArr[12] = TuplesKt.to("containerTime", Long.valueOf(C337620D5h.LJII(concurrentHashMap2.get(buyNowFirstScreenNode5.getValue())) - C337620D5h.LJII(concurrentHashMap2.get(buyNowFirstScreenNode2.getValue()))));
                                pairArr[13] = TuplesKt.to("preRequestTime", Long.valueOf(C337620D5h.LJII(concurrentHashMap2.get(buyNowFirstScreenNode4.getValue())) - C337620D5h.LJII(concurrentHashMap2.get(buyNowFirstScreenNode5.getValue()))));
                                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(concurrentHashMap2.size()));
                                Iterator<T> it = concurrentHashMap2.entrySet().iterator();
                                while (it.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it.next();
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                                pairArr[14] = TuplesKt.to("fullInfo", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(linkedHashMap)));
                                eventActionImpl.LIZJ("ies_ecommerce_auto_perf_log", MapsKt__MapsKt.mapOf(pairArr));
                            }
                            BuyNowFragment buyNowFragment2 = c352320Dkp.LIZ;
                            buyNowFragment2.getClass();
                            if (ECSettingKeys.getIESEC_BUY_NOW_CONFIG().getBuynow_yata_check()) {
                                Completable.fromAction(new AActionS573S0100000_7(buyNowFragment2, 3)).subscribeOn(Schedulers.computation()).subscribe();
                            }
                            if (!buyNowFragment2.xV().a.LIZIZ()) {
                                C0DVY.LIZ(null, buyNowFragment2.xV());
                            }
                        }
                    }), c352320Dkp));
                    return;
                }
                return;
            }
            if (!c352320Dkp.LJ.compareAndSet(false, true)) {
                return;
            }
            final C350500Dht c350500DhtLIZ3 = C350490Dhs.LIZ(c352320Dkp.LIZIZ.a.LIZIZ);
            Choreographer.getInstance().postFrameCallback(new ChoreographerFrameCallbackC352330Dkq(new C352340Dkr(c352320Dkp.LIZJ, new Runnable() { // from class: X.0Dhq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C350460Dhp c350460Dhp2;
                    C350500Dht c350500Dht = c350500DhtLIZ3;
                    if (c350500Dht != null && (c350460Dhp2 = c350500Dht.LIZ) != null) {
                        c350460Dhp2.LIZ(BuyNowFirstScreenNode.CACHE_RENDER_END, System.currentTimeMillis());
                    }
                }
            }), c352320Dkp));
        }
    }

    @Override // X.C0E7F
    public final void LJII(YataStoreData storeData) {
        Intrinsics.checkNotNullParameter(storeData, "storeData");
        Strategy strategy = storeData.LIZJ;
        HandlerC361100Dyz handlerC361100Dyz = C350510Dhu.LIZ;
        C350510Dhu.LIZ(new ALambdaS532S0200000_7(this, strategy, 94));
    }

    @Override // X.InterfaceC363150E5m
    public final void LJIILIIL(C358600Dux model) {
        C0E6E source = C0E6E.LIZIZ;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(model, "model");
        HandlerC361100Dyz handlerC361100Dyz = C350510Dhu.LIZ;
        C350510Dhu.LIZ(new ALambdaS281S0300000_7(this, source, model, 22));
    }

    public final void LJ(DownLinkDataResponse downLinkDataResponse) {
        InterfaceC337280D3z cacheKey;
        IBuyNowQuery iBuyNowQuery = this.LIZIZ.a.LIZ;
        if (iBuyNowQuery != null) {
            cacheKey = iBuyNowQuery.getCacheKey();
        } else {
            cacheKey = null;
        }
        String json = GsonUtil.toJson(downLinkDataResponse);
        int length = json.length();
        DownLinkDataResponse downLinkDataResponse2 = (DownLinkDataResponse) GsonUtil.fromJson(json, DownLinkDataResponse.class);
        if (downLinkDataResponse2 != null) {
            C350410Dhk c350410DhkLIZ = C352310Dko.LIZ(downLinkDataResponse2);
            Map<String, UltimateBuyCacheQueryHelper> map = UltimateBuyCacheHelper.LIZIZ;
            UltimateBuyCacheHelper.LJFF(cacheKey, new C350280DhX(c350410DhkLIZ, c350410DhkLIZ.getLogId(), SystemClock.elapsedRealtime(), length), false, true, 4);
        }
    }

    @Override // X.C0E7F
    public final void LJIIIZ(YataStoreData storeData, Object obj) {
        Intrinsics.checkNotNullParameter(storeData, "storeData");
        Strategy strategy = storeData.LIZJ;
        HandlerC361100Dyz handlerC361100Dyz = C350510Dhu.LIZ;
        C350510Dhu.LIZ(new ALambdaS532S0200000_7(this, strategy, 95));
    }

    public BuyNowYataPageCallbackImpl(BuyNowFragment fragment, BuyNowViewModel viewModel) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = fragment;
        this.LIZIZ = viewModel;
        this.LIZJ = fragment;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 519));
    }

    @Override // X.C0E7B
    public final void LJIIL(C357800Dtf requestModel, C352290Dkm result) {
        String strLIZ;
        Object obj;
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        Intrinsics.checkNotNullParameter(result, "result");
        if (!result.LIZ) {
            C357790Dte c357790Dte = result.LIZIZ;
            Object obj2 = null;
            if (c357790Dte != null) {
                strLIZ = c357790Dte.LIZ();
            } else {
                strLIZ = null;
            }
            Map<String, Object> map = result.LIZJ;
            if (map != null) {
                obj = map.get("status_code");
            } else {
                obj = null;
            }
            String strValueOf = String.valueOf(obj);
            Map<String, Object> map2 = result.LIZJ;
            if (map2 != null) {
                obj2 = map2.get("status_msg");
            }
            String strValueOf2 = String.valueOf(obj2);
            C353740Dn7 c353740Dn7 = this.LIZIZ.c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("trigger:");
            sb.append(requestModel.LIZ);
            sb.append("  code:");
            sb.append(strValueOf);
            sb.append("  msg:");
            sb.append(strValueOf2);
            sb.append(" logId:");
            sb.append(strLIZ);
            C352810Dlc.LIZ(c353740Dn7, "yata_request_error", StringBuilderCache.release(sb));
        }
    }

    @Override // X.C0E6N
    public final void LJIIJJI(C0E6Y c0e6y, IPopupConfig config) {
        int iIntValue;
        int iLIZIZ;
        Integer numValueOf;
        InterfaceC363410E6m nodeInfo;
        NodeData nodeData;
        Map<String, Object> fields;
        Object obj;
        Intrinsics.checkNotNullParameter(config, "config");
        String strLIZJ = config.LIZJ();
        if (strLIZJ != null && strLIZJ.length() != 0) {
            YaTaInstance yaTaInstance = this.LIZIZ.e;
            Object obj2 = "";
            if (yaTaInstance != null) {
                String strLIZJ2 = config.LIZJ();
                if (strLIZJ2 == null) {
                    strLIZJ2 = "";
                }
                C0E6Y c0e6yLJIIZILJ = yaTaInstance.LJIIZILJ(strLIZJ2);
                if (c0e6yLJIIZILJ != null && (nodeInfo = c0e6yLJIIZILJ.getNodeInfo()) != null && (nodeData = nodeInfo.getNodeData()) != null && (fields = nodeData.getFields()) != null && (obj = fields.get("popup_code")) != null) {
                    obj2 = obj;
                }
            }
            if (Intrinsics.areEqual(obj2, "PRICE_DETAIL_CARD") && (iIntValue = ((Number) config.getParam("height", -1)).intValue()) > 0) {
                BuyNowFragment buyNowFragment = this.LIZJ;
                if (!(buyNowFragment instanceof BuyNowFragment)) {
                    buyNowFragment = null;
                }
                if (buyNowFragment != null) {
                    try {
                        View childAt = ((LinearLayout) buyNowFragment._$_findCachedViewById(R.id.guv)).getChildAt(r1.getChildCount() - 1);
                        if (childAt != null && (numValueOf = Integer.valueOf(childAt.getMeasuredHeight())) != null) {
                            iLIZIZ = numValueOf.intValue();
                        } else {
                            iLIZIZ = C357840Dtj.LIZIZ(64);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.buy.con.buy7", "gsub3barhe", "java/lang/Throwable", ProfileManager.VERSION);
                        iLIZIZ = C357840Dtj.LIZIZ(64);
                    }
                } else {
                    iLIZIZ = C357840Dtj.LIZIZ(64);
                }
                config.putParam("height", Integer.valueOf(iIntValue - iLIZIZ));
                config.putParam("bottom_offset", Integer.valueOf(iLIZIZ));
            }
        }
    }

    @Override // X.C0E6N
    public final void LIZJ(C0E6Y root, IPopupConfig config, Map<String, ? extends View> containerMap) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(containerMap, "containerMap");
        BuyNowFragment buyNowFragment = this.LIZJ;
        buyNowFragment.getClass();
        NodeData nodeData = root.getNodeInfo().getNodeData();
        Object obj = null;
        if (nodeData != null) {
            Object objLJIIIZ = nodeData.LJIIIZ("popup_code", Reflection.getOrCreateKotlinClass(String.class));
            if (objLJIIIZ instanceof String) {
                obj = objLJIIIZ;
            }
        }
        TypeIntrinsics.asMutableMap(buyNowFragment.s).remove(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0E6N
    public final void LIZIZ(C0E6Y root, IPopupConfig config, Map<String, ? extends View> containerMap) {
        Object objLJIIIZ;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(containerMap, "containerMap");
        BuyNowFragment buyNowFragment = this.LIZJ;
        buyNowFragment.getClass();
        C353740Dn7 c353740Dn7 = buyNowFragment.xV().c;
        c353740Dn7.getClass();
        NodeData nodeData = root.getNodeInfo().getNodeData();
        RecyclerView recyclerView3 = null;
        if (nodeData != null) {
            objLJIIIZ = nodeData.LJIIIZ("popup_code", Reflection.getOrCreateKotlinClass(String.class));
            if (!(objLJIIIZ instanceof String)) {
                objLJIIIZ = null;
            }
        } else {
            objLJIIIZ = null;
        }
        if (Intrinsics.areEqual(objLJIIIZ, "PAY_SWITCH_CARD_POPUP")) {
            View view = containerMap.get("body");
            if ((view instanceof RecyclerView) && (recyclerView2 = (RecyclerView) view) != null) {
                recyclerView2.addOnScrollListener(new ASListenerS3S0100000_7(c353740Dn7, 0));
            }
        }
        NodeData nodeData2 = root.getNodeInfo().getNodeData();
        if (nodeData2 != null) {
            Object objLJIIIZ2 = nodeData2.LJIIIZ("popup_code", Reflection.getOrCreateKotlinClass(String.class));
            if ((objLJIIIZ2 instanceof String) && objLJIIIZ2 != null) {
                Map<String, RecyclerView> map = buyNowFragment.s;
                View view2 = containerMap.get("body");
                if ((view2 instanceof RecyclerView) && (recyclerView = (RecyclerView) view2) != null) {
                    recyclerView.setClipToPadding(false);
                    recyclerView.setClipChildren(false);
                    recyclerView3 = recyclerView;
                }
                map.put(objLJIIIZ2, recyclerView3);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
    @Override // X.C0E6N
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(X.C0E6Y r15, com.bytedance.android.ec.yata.common.popup.IPopupConfig r16, java.util.Map<java.lang.String, ? extends android.view.View> r17) {
        /*
            r14 = this;
            java.lang.String r0 = "root"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            java.lang.String r0 = "config"
            r1 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "containerMap"
            r1 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            X.0E6m r0 = r15.getNodeInfo()
            com.bytedance.android.ec.yata.common.protocol.data.NodeData r2 = r0.getNodeData()
            r6 = 0
            if (r2 == 0) goto L33
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            kotlin.reflect.KClass r1 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            java.lang.String r0 = "popup_code"
            java.lang.Object r2 = r2.LJIIIZ(r0, r1)
            boolean r0 = r2 instanceof java.lang.String
            if (r0 != 0) goto L2f
            r2 = r6
        L2f:
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L35
        L33:
            java.lang.String r2 = ""
        L35:
            int r0 = r2.length()
            if (r0 != 0) goto L3c
            return
        L3c:
            com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel r0 = r14.LIZIZ
            com.bytedance.android.ec.yata.YaTaInstance r0 = r0.e
            if (r0 == 0) goto Le1
            java.util.Map r1 = r0.LJIIIZ()
            if (r1 == 0) goto Le1
            java.lang.String r0 = "popup_mask_click_events"
            java.lang.Object r1 = r1.get(r0)
        L4e:
            boolean r0 = r1 instanceof java.util.Map
            if (r0 == 0) goto L56
            java.util.Map r1 = (java.util.Map) r1
            if (r1 != 0) goto L5a
        L56:
            java.util.Map r1 = kotlin.collections.MapsKt.emptyMap()
        L5a:
            java.lang.Object r1 = r1.get(r2)
            boolean r0 = r1 instanceof java.util.Map
            if (r0 == 0) goto L66
            java.util.Map r1 = (java.util.Map) r1
            if (r1 != 0) goto L6a
        L66:
            java.util.Map r1 = kotlin.collections.MapsKt.emptyMap()
        L6a:
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto Le4
            java.lang.String r0 = "trigger_type"
            java.lang.Object r5 = r1.get(r0)
            java.lang.String r0 = "match_vo"
            java.lang.Object r4 = r1.get(r0)
            boolean r0 = r4 instanceof java.util.Map
            if (r0 == 0) goto Ldf
            java.util.Map r4 = (java.util.Map) r4
        L84:
            java.lang.String r0 = "extra"
            java.lang.Object r3 = r1.get(r0)
            com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel r0 = r14.LIZIZ
            com.bytedance.android.ec.yata.YaTaInstance r2 = r0.e
            if (r2 == 0) goto Ldd
            kotlin.jvm.internal.ALambdaS891S0100000_7 r1 = new kotlin.jvm.internal.ALambdaS891S0100000_7
            r0 = 291(0x123, float:4.08E-43)
            r1.<init>(r4, r0)
            java.util.List r1 = r2.LJIJI(r1)
        L9b:
            com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel r0 = r14.LIZIZ
            com.bytedance.android.ec.yata.YaTaInstance r8 = r0.e
            if (r8 == 0) goto Le4
            if (r1 == 0) goto Le4
            java.util.Iterator r4 = r1.iterator()
        La7:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Le4
            java.lang.Object r2 = r4.next()
            X.0E6Y r2 = (X.C0E6Y) r2
            com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel r0 = r14.LIZIZ
            com.bytedance.android.ec.yata.YaTaInstance r0 = r0.e
            if (r0 == 0) goto La7
            com.bytedance.android.ec.yata.event.common.AbsYataEventCenter r1 = r0.LJIIJJI()
            if (r1 == 0) goto La7
            X.0E63 r7 = X.C0E62.LIZIZ
            r9 = 0
            java.lang.String r10 = r2.LJIJJ()
            java.lang.String r11 = java.lang.String.valueOf(r5)
            boolean r0 = r3 instanceof java.util.Map
            if (r0 == 0) goto Ldb
            r12 = r3
            java.util.Map r12 = (java.util.Map) r12
        Ld1:
            java.lang.String r13 = "BuyNowYataPageCallbackImpl_onClickMask"
            X.0E6k r0 = r7.LIZ(r8, r9, r10, r11, r12, r13)
            r1.LJII(r0)
            goto La7
        Ldb:
            r12 = r6
            goto Ld1
        Ldd:
            r1 = r6
            goto L9b
        Ldf:
            r4 = r6
            goto L84
        Le1:
            r1 = r6
            goto L4e
        Le4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.buynow.yata.abilities.BuyNowYataPageCallbackImpl.LJFF(X.0E6Y, com.bytedance.android.ec.yata.common.popup.IPopupConfig, java.util.Map):void");
    }

    @Override // X.InterfaceC363150E5m
    public final void LJIILL(Strategy source, Object obj, C358600Dux model, C363140E5l c363140E5l, C352370Dku responseInfo, C353200DmF c353200DmF) {
        Boolean bool;
        DownLinkDataResponse downLinkDataResponse;
        DownLinkData yataData;
        Boolean boolLJIIJJI;
        Map linkedHashMap;
        NodeData nodeData;
        DownLinkDataResponse downLinkDataResponse2;
        Object obj2 = obj;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(responseInfo, "responseInfo");
        HandlerC361100Dyz handlerC361100Dyz = C350510Dhu.LIZ;
        C350510Dhu.LIZ(new ALambdaS128S0400000_7(this, source, obj2, c353200DmF, 7));
        Object obj3 = ECSettingKeys.getEC_YATA_SWITCH_CONFIG().get("fix_skubuy_uplink_protocol_cache");
        DownLinkData downLinkDataLIZ = null;
        List listFilterNotNull = null;
        if (obj3 instanceof Boolean) {
            bool = (Boolean) obj3;
        } else {
            bool = null;
        }
        if (bool != null && !bool.booleanValue()) {
            if (this.LIZIZ.a.LIZIZ() && Result.m1873isSuccessimpl(obj2)) {
                if (Result.m1872isFailureimpl(obj2)) {
                    obj2 = null;
                }
                if ((obj2 instanceof DownLinkDataResponse) && (downLinkDataResponse2 = (DownLinkDataResponse) obj2) != null) {
                    LJ(downLinkDataResponse2);
                    return;
                }
                return;
            }
            return;
        }
        if (!this.LIZIZ.a.LIZIZ() || !Result.m1873isSuccessimpl(obj2) || !c353200DmF.LIZ || (downLinkDataResponse = responseInfo.LIZIZ) == null || (yataData = downLinkDataResponse.getYataData()) == null) {
            return;
        }
        YaTaInstance yaTaInstance = this.LIZIZ.e;
        if (yaTaInstance != null) {
            YataProtocol yataProtocolLIZIZ = yaTaInstance.LJIJJ().LIZIZ();
            if (yataProtocolLIZIZ != null && (boolLJIIJJI = yataData.LJIIJJI()) != null && boolLJIIJJI.booleanValue()) {
                List<String> listLJ = yataData.LJ();
                if (listLJ != null) {
                    listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(listLJ);
                }
                Map<String, NodeData> data = yataData.getData();
                if (data == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(data)) == null) {
                    linkedHashMap = new LinkedHashMap();
                }
                if (listFilterNotNull != null) {
                    for (Object obj4 : listFilterNotNull) {
                        Map<String, NodeData> data2 = yataProtocolLIZIZ.getData();
                        if (data2 != null && (nodeData = data2.get(obj4)) != null) {
                            linkedHashMap.put(obj4, nodeData.LIZJ(1));
                        }
                    }
                }
                downLinkDataLIZ = DownLinkData.LIZ(yataData, null, linkedHashMap, null, null, 507);
            } else {
                downLinkDataLIZ = yataData;
            }
        }
        downLinkDataResponse.getClass();
        LJ(new DownLinkDataResponse(downLinkDataLIZ));
    }
}

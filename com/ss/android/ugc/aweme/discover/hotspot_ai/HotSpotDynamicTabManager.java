package com.ss.android.ugc.aweme.discover.hotspot_ai;

import X.AbstractC1184630gp8;
import X.C0Z75;
import X.C0Z8X;
import X.C0Z91;
import X.C0ZCK;
import X.C0ZHL;
import X.C1193460h3N;
import X.C1193490h3Q;
import X.C1193510h3S;
import X.C1193520h3T;
import X.C1193560h3X;
import X.C1193570h3Y;
import X.C1193580h3Z;
import X.C1193610h3c;
import X.C1193650h3g;
import X.C1331610keC;
import X.C283760AxX;
import X.C885760YiB;
import X.C885770YiC;
import X.C897930Z4i;
import X.C898510Z6o;
import X.InterfaceC878920YTf;
import X.InterfaceC884120YfX;
import X.InterfaceC887880Ylb;
import X.InterfaceC891850Ys0;
import X.InterfaceC896970Z0q;
import X.InterfaceC898280Z5r;
import Y.AObjectS164S0100000_26;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.discuss.module.AbstractCommentBottomBarModule;
import com.ss.android.ugc.aweme.discover.hotspot_ai.HotSpotDynamicTab;
import com.ss.android.ugc.aweme.discover.hotspot_ai.HotSpotDynamicTabManager;
import com.ss.android.ugc.aweme.discover.hotspot_ai.core.HotSpotDynamicTabDataProcessor;
import com.ss.android.ugc.aweme.discover.hotspot_ai.core.HotSpotDynamicTabPageController;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService;
import com.ss.android.ugc.aweme.search.ai.api.ISearchAIGenerateHolderService;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.model.UiInfo;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class HotSpotDynamicTabManager {
    public static HotSpotDynamicTab LJIJI;
    public final C0ZHL LIZ;
    public final C1193520h3T LIZIZ;
    public boolean LIZLLL;
    public List<HotSpotDynamicTab> LJ;
    public HotSpotDynamicTab LJFF;
    public final C1193510h3S LJI;
    public final HotSpotDynamicTabPageController LJII;
    public final C885770YiC LJIIIIZZ;
    public final C1193460h3N LJIIIZ;
    public final HotSpotDynamicTabDataProcessor LJIIJJI;
    public final C1193490h3Q LJIIL;
    public final C1193610h3c LJIILIIL;
    public boolean LIZJ = true;
    public final C1193580h3Z LJIIJ = new C1193580h3Z();
    public final C1193650h3g LJIILJJIL = new C1193650h3g();
    public final C283760AxX LJIILL = new LifecycleEventObserver() { // from class: X.0AxX
        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
            Intrinsics.checkNotNullParameter(event, "event");
            int i = C277420AnJ.LIZ[event.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    this.a.getClass();
                    HotSpotDynamicTabManager.LJIJI = null;
                    return;
                }
                return;
            }
            HotSpotDynamicTabManager.LJIJI = this.a.LJFF;
        }
    };
    public final AObjectS164S0100000_26 LJIILLIIL = new AObjectS164S0100000_26(this, 10);
    public final AObjectS164S0100000_26 LJIIZILJ = new AObjectS164S0100000_26(this, 9);
    public final AObjectS164S0100000_26 LJIJ = new AObjectS164S0100000_26(this, 8);

    public final void LJI() {
        Context context;
        C898510Z6o c898510Z6oH;
        C0ZHL c0zhl = this.LIZ;
        if (c0zhl != null && (context = c0zhl.LIZ) != null) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, "加载失败，请稍后重试", null, null, 0, false, null, false, 252, null);
            this.LJII.LIZ(CollectionsKt__CollectionsKt.emptyList());
            InterfaceC887880Ylb<Object, C898510Z6o> interfaceC887880Ylb = this.LJII.LIZ;
            C898510Z6o c898510Z6oH2 = null;
            if (interfaceC887880Ylb != null && (c898510Z6oH = interfaceC887880Ylb.h()) != null) {
                c898510Z6oH.setBusinessConfigJson(null);
            }
            HotSpotDynamicTabPageController hotSpotDynamicTabPageController = this.LJII;
            AbstractCommentBottomBarModule abstractCommentBottomBarModule = (AbstractCommentBottomBarModule) hotSpotDynamicTabPageController.LJFF.getValue();
            if (abstractCommentBottomBarModule != null) {
                InterfaceC887880Ylb<Object, C898510Z6o> interfaceC887880Ylb2 = hotSpotDynamicTabPageController.LIZ;
                if (interfaceC887880Ylb2 != null) {
                    c898510Z6oH2 = interfaceC887880Ylb2.h();
                }
                abstractCommentBottomBarModule.R0(c898510Z6oH2);
            }
            this.LJII.LJI();
            HotSpotDynamicTabPageController hotSpotDynamicTabPageController2 = this.LJII;
            InterfaceC878920YTf interfaceC878920YTf = hotSpotDynamicTabPageController2.LJ;
            if (interfaceC878920YTf != null) {
                InterfaceC887880Ylb<Object, C898510Z6o> interfaceC887880Ylb3 = hotSpotDynamicTabPageController2.LIZ;
                if (interfaceC887880Ylb3 != null) {
                    interfaceC887880Ylb3.h();
                }
                interfaceC878920YTf.LLJI();
            }
            InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0 = this.LJII.LIZIZ;
            if (interfaceC891850Ys0 != null) {
                interfaceC891850Ys0.LJJJJJL(true);
            }
        }
    }

    public final boolean LIZIZ(HotSpotDynamicTab hotSpotDynamicTab) {
        String strLIZLLL;
        HotSpotDynamicTab hotSpotDynamicTab2 = this.LJFF;
        if (hotSpotDynamicTab2 != null) {
            strLIZLLL = hotSpotDynamicTab2.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        return Intrinsics.areEqual(strLIZLLL, hotSpotDynamicTab.LIZLLL());
    }

    public final void LJ(HotSpotDynamicTab targetTab) {
        C1193650h3g c1193650h3g = this.LJIILJJIL;
        c1193650h3g.getClass();
        Intrinsics.checkNotNullParameter(targetTab, "targetTab");
        c1193650h3g.LIZIZ = System.currentTimeMillis();
    }

    public final C1193560h3X LIZ(C898510Z6o c898510Z6o) {
        int iIntValue;
        Integer indexInFlatList;
        List<FeedStructModel> flatList = c898510Z6o.getFlatList();
        C885770YiC c885770YiC = this.LJIIIIZZ;
        c885770YiC.getClass();
        FeedStructModel feedStructModelLIZ = c885770YiC.LIZ();
        if (feedStructModelLIZ != null && (indexInFlatList = feedStructModelLIZ.getIndexInFlatList()) != null) {
            iIntValue = indexInFlatList.intValue();
        } else {
            iIntValue = 0;
        }
        return new C1193560h3X(flatList, new C1193570h3Y(iIntValue, 0, 0), c898510Z6o.getBusinessConfigJson());
    }

    public final void LJIIIIZZ(HotSpotDynamicTab tab) {
        InterfaceC896970Z0q interfaceC896970Z0qA0;
        InterfaceC896970Z0q interfaceC896970Z0qA02;
        InterfaceC898280Z5r interfaceC898280Z5r;
        C0Z91 c0z91O;
        C0Z91 c0z91O2;
        SearchResultParam searchResultParamLJIIIZ;
        HashMap<String, String> map;
        C0Z75 c0z75J;
        InterfaceC898280Z5r interfaceC898280Z5r2;
        this.LJFF = tab;
        LJIJI = tab;
        this.LJII.LIZIZ();
        HotSpotDynamicTabPageController hotSpotDynamicTabPageController = this.LJII;
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0 = hotSpotDynamicTabPageController.LIZIZ;
        if (interfaceC891850Ys0 != null) {
            interfaceC896970Z0qA0 = interfaceC891850Ys0.a0();
        } else {
            interfaceC896970Z0qA0 = null;
        }
        if ((interfaceC896970Z0qA0 instanceof InterfaceC898280Z5r) && (interfaceC898280Z5r2 = (InterfaceC898280Z5r) interfaceC896970Z0qA0) != null) {
            interfaceC898280Z5r2.LJJJJLI();
        }
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys02 = hotSpotDynamicTabPageController.LIZIZ;
        if (interfaceC891850Ys02 != null) {
            interfaceC896970Z0qA02 = interfaceC891850Ys02.a0();
        } else {
            interfaceC896970Z0qA02 = null;
        }
        if (interfaceC896970Z0qA02 instanceof InterfaceC898280Z5r) {
            interfaceC898280Z5r = (InterfaceC898280Z5r) interfaceC896970Z0qA02;
        } else {
            interfaceC898280Z5r = null;
        }
        if (interfaceC898280Z5r != null && (c0z75J = interfaceC898280Z5r.j()) != null) {
            c0z75J.LJFF = Integer.MIN_VALUE;
            c0z75J.LJI = 0;
        }
        IHotSpotFeedService.Companion.getClass();
        if (C1331610keC.LIZIZ.isEnableHotspotSearchAIPullRefresh() && this.LJII.LIZJ()) {
            HotSpotDynamicTabPageController hotSpotDynamicTabPageController2 = this.LJII;
            ALambdaS857S0100000_26 aLambdaS857S0100000_26 = new ALambdaS857S0100000_26(this, 106);
            hotSpotDynamicTabPageController2.getClass();
            Intrinsics.checkNotNullParameter(tab, "tab");
            if (tab.LJII()) {
                C0ZCK c0zck = hotSpotDynamicTabPageController2.LIZJ;
                if (c0zck != null) {
                    c0zck.LLIIJLIL(null);
                }
            } else {
                C0ZCK c0zck2 = hotSpotDynamicTabPageController2.LIZJ;
                if (c0zck2 != null) {
                    c0zck2.LLIIJLIL(aLambdaS857S0100000_26);
                }
            }
        } else {
            HotSpotDynamicTabPageController hotSpotDynamicTabPageController3 = this.LJII;
            hotSpotDynamicTabPageController3.getClass();
            Intrinsics.checkNotNullParameter(tab, "tab");
            if (tab.LJII()) {
                C0ZCK c0zck3 = hotSpotDynamicTabPageController3.LIZJ;
                if (c0zck3 != null && (c0z91O2 = c0zck3.O()) != null) {
                    c0z91O2.L0 = false;
                }
            } else {
                C0ZCK c0zck4 = hotSpotDynamicTabPageController3.LIZJ;
                if (c0zck4 != null && (c0z91O = c0zck4.O()) != null) {
                    c0z91O.L0 = true;
                }
            }
        }
        C1193460h3N c1193460h3N = this.LJIIIZ;
        c1193460h3N.getClass();
        if (tab.LJII()) {
            AbstractC1184630gp8<C898510Z6o> abstractC1184630gp8 = c1193460h3N.LIZIZ;
            if (abstractC1184630gp8 != null) {
                abstractC1184630gp8.LLJJJIL();
            }
        } else {
            AbstractC1184630gp8<C898510Z6o> abstractC1184630gp82 = c1193460h3N.LIZIZ;
            if (abstractC1184630gp82 != null) {
                String strLIZJ = tab.LIZJ();
                if (strLIZJ == null) {
                    strLIZJ = "";
                }
                abstractC1184630gp82.I0(strLIZJ);
            }
        }
        C1193460h3N c1193460h3N2 = this.LJIIIZ;
        c1193460h3N2.getClass();
        C0ZHL c0zhl = c1193460h3N2.LIZ;
        if (c0zhl != null && (searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhl)) != null) {
            String str = (String) ((HashMap) tab.LJ.getValue()).get("client_engine_extra");
            if (str != null) {
                map = C885760YiB.LIZ(str);
            } else {
                map = new HashMap<>();
            }
            C1193460h3N.LIZ(searchResultParamLJIIIZ, map);
        }
    }

    public final void LJFF(C898510Z6o c898510Z6o) {
        boolean z;
        HotSpotDynamicTab hotSpotDynamicTab;
        CopyOnWriteArrayList<BusinessDataItem> businessData;
        DynamicCardData dynamicCardData;
        SearchCardUiInfo uiInfo;
        List<FeedStructModel> flatList;
        Object data;
        DynamicCardData dynamicCardData2;
        int marginStart;
        int marginEnd;
        Context applicationContext;
        String str;
        SearchCardUiInfo uiInfo2;
        SearchCardUiInfo uiInfo3;
        List<FeedStructModel> flatList2;
        Object data2;
        DynamicCardData dynamicCardData3;
        CopyOnWriteArrayList<BusinessDataItem> businessData2;
        DynamicCardData dynamicCardData4;
        HotSpotDynamicTab hotSpotDynamicTab2;
        C1193520h3T c1193520h3T = this.LIZIZ;
        if (c1193520h3T != null && (hotSpotDynamicTab2 = c1193520h3T.b) != null && hotSpotDynamicTab2.LJFF()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.LJIIJJI.getClass();
            if (c898510Z6o != null && (businessData2 = c898510Z6o.getBusinessData()) != null) {
                Iterator<BusinessDataItem> it = businessData2.iterator();
                while (it.hasNext()) {
                    Object data3 = it.next().getData();
                    if ((data3 instanceof DynamicCardData) && (dynamicCardData4 = (DynamicCardData) data3) != null) {
                        dynamicCardData4.setFromAI(true);
                    }
                }
            }
            this.LJIIJJI.getClass();
            if (c898510Z6o != null && (flatList2 = c898510Z6o.getFlatList()) != null) {
                Iterator<T> it2 = flatList2.iterator();
                while (it2.hasNext()) {
                    BusinessDataItem businessDataItem = ((FeedStructModel) it2.next()).getBusinessDataItem();
                    if (businessDataItem != null) {
                        data2 = businessDataItem.getData();
                    } else {
                        data2 = null;
                    }
                    if ((data2 instanceof DynamicCardData) && (dynamicCardData3 = (DynamicCardData) data2) != null) {
                        dynamicCardData3.set_use_client_style(Boolean.TRUE);
                    }
                }
            }
            HotSpotDynamicTabDataProcessor hotSpotDynamicTabDataProcessor = this.LJIIJJI;
            hotSpotDynamicTabDataProcessor.getClass();
            if (c898510Z6o != null && (flatList = c898510Z6o.getFlatList()) != null) {
                for (FeedStructModel feedStructModel : flatList) {
                    BusinessDataItem businessDataItem2 = feedStructModel.getBusinessDataItem();
                    if (businessDataItem2 != null) {
                        data = businessDataItem2.getData();
                    } else {
                        data = null;
                    }
                    if (data instanceof DynamicCardData) {
                        dynamicCardData2 = (DynamicCardData) data;
                    } else {
                        dynamicCardData2 = null;
                    }
                    RenderInfoItem renderInfoItem = feedStructModel.getRenderInfoItem();
                    if (renderInfoItem != null) {
                        UiInfo uiInfoLIZLLL = renderInfoItem.LIZLLL();
                        if (uiInfoLIZLLL == null) {
                            uiInfoLIZLLL = new UiInfo();
                        }
                        if (dynamicCardData2 == null || (uiInfo3 = dynamicCardData2.getUiInfo()) == null || (marginStart = uiInfo3.getMarginStart()) == null) {
                            marginStart = 4;
                        }
                        uiInfoLIZLLL.LJIJ(marginStart);
                        if (dynamicCardData2 == null || (uiInfo2 = dynamicCardData2.getUiInfo()) == null || (marginEnd = uiInfo2.getMarginEnd()) == null) {
                            marginEnd = 4;
                        }
                        uiInfoLIZLLL.LJIIZILJ(marginEnd);
                        C0ZHL c0zhl = hotSpotDynamicTabDataProcessor.LIZ;
                        if (c0zhl == null || (applicationContext = c0zhl.LIZ) == null) {
                            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                        }
                        if (C0Z8X.LIZ(applicationContext)) {
                            str = "#161823";
                        } else {
                            str = "#FFFFFF";
                        }
                        uiInfoLIZLLL.LJIILIIL(str);
                        renderInfoItem.LJII(uiInfoLIZLLL);
                    }
                }
            }
            HotSpotDynamicTabDataProcessor hotSpotDynamicTabDataProcessor2 = this.LJIIJJI;
            if (c898510Z6o == null) {
                hotSpotDynamicTabDataProcessor2.getClass();
            } else {
                ISearchAIGenerateHolderService iSearchAIGenerateHolderService = (ISearchAIGenerateHolderService) hotSpotDynamicTabDataProcessor2.LIZIZ.getValue();
                if (iSearchAIGenerateHolderService != null) {
                    iSearchAIGenerateHolderService.LIZ(c898510Z6o, hotSpotDynamicTabDataProcessor2.LIZ);
                }
            }
        }
        C1193520h3T c1193520h3T2 = this.LIZIZ;
        if (c1193520h3T2 != null && (hotSpotDynamicTab = c1193520h3T2.b) != null && hotSpotDynamicTab.LJI()) {
            this.LJIIJJI.getClass();
            if (c898510Z6o != null && (businessData = c898510Z6o.getBusinessData()) != null) {
                Iterator<BusinessDataItem> it3 = businessData.iterator();
                while (it3.hasNext()) {
                    Object data4 = it3.next().getData();
                    if ((data4 instanceof DynamicCardData) && (dynamicCardData = (DynamicCardData) data4) != null && (uiInfo = dynamicCardData.getUiInfo()) != null) {
                        uiInfo.setActivityCardBottom(1);
                    }
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0AxX] */
    public HotSpotDynamicTabManager(C0ZHL c0zhl, C1193520h3T c1193520h3T) {
        this.LIZ = c0zhl;
        this.LIZIZ = c1193520h3T;
        this.LJI = new C1193510h3S(c0zhl);
        this.LJII = new HotSpotDynamicTabPageController(c0zhl);
        this.LJIIIIZZ = new C885770YiC(c0zhl);
        this.LJIIIZ = new C1193460h3N(c0zhl);
        this.LJIIJJI = new HotSpotDynamicTabDataProcessor(c0zhl);
        this.LJIIL = new C1193490h3Q(c0zhl, c1193520h3T);
        this.LJIILIIL = new C1193610h3c(c0zhl, c1193520h3T);
    }

    public final void LIZLLL(HotSpotDynamicTab hotSpotDynamicTab, HotSpotDynamicTab hotSpotDynamicTab2) {
        String strLIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTabChangedStart lastTab = ");
        String strLIZLLL2 = null;
        if (hotSpotDynamicTab != null) {
            strLIZLLL = hotSpotDynamicTab.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        sb.append(strLIZLLL);
        sb.append(", targetTab = ");
        sb.append(hotSpotDynamicTab2.LIZLLL());
        StringBuilderCache.release(sb);
        C1193490h3Q c1193490h3Q = this.LJIIL;
        if (hotSpotDynamicTab != null) {
            c1193490h3Q.getClass();
            strLIZLLL2 = hotSpotDynamicTab.LIZLLL();
        }
        c1193490h3Q.LIZIZ(strLIZLLL2);
        c1193490h3Q.LJ = System.currentTimeMillis();
        C1193650h3g c1193650h3g = this.LJIILJJIL;
        c1193650h3g.getClass();
        c1193650h3g.LIZ = System.currentTimeMillis();
    }

    public final void LJII(HotSpotDynamicTab hotSpotDynamicTab, C1193560h3X c1193560h3X, C1193560h3X c1193560h3X2) {
        C898510Z6o c898510Z6oH;
        C898510Z6o c898510Z6oH2;
        C1193570h3Y c1193570h3Y;
        Integer indexInFlatList;
        InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ;
        InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ2;
        this.LJII.LIZ(c1193560h3X.LIZ);
        C898510Z6o c898510Z6oH3 = null;
        if (this.LJII.LIZJ()) {
            C885770YiC c885770YiC = this.LJIIIIZZ;
            C1193570h3Y positionInfo = c1193560h3X.LIZIZ;
            if (c1193560h3X2 != null) {
                c1193570h3Y = c1193560h3X2.LIZIZ;
            } else {
                c1193570h3Y = null;
            }
            c885770YiC.getClass();
            Intrinsics.checkNotNullParameter(positionInfo, "positionInfo");
            if (c1193570h3Y != null) {
                if (positionInfo.LIZJ == 0 && c1193570h3Y.LIZJ == 0) {
                    int i = positionInfo.LIZ;
                    int i2 = positionInfo.LIZIZ;
                    InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0 = c885770YiC.LIZIZ;
                    if (interfaceC891850Ys0 != null && (interfaceC884120YfXLJJLIIIJJIZ2 = interfaceC891850Ys0.LJJLIIIJJIZ()) != null) {
                        interfaceC884120YfXLJJLIIIJJIZ2.scrollToPositionWithOffset(i, i2);
                    }
                } else {
                    FeedStructModel feedStructModelLIZ = c885770YiC.LIZ();
                    if (feedStructModelLIZ != null && (indexInFlatList = feedStructModelLIZ.getIndexInFlatList()) != null) {
                        int iIntValue = indexInFlatList.intValue();
                        int i3 = c1193570h3Y.LIZJ;
                        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys02 = c885770YiC.LIZIZ;
                        if (interfaceC891850Ys02 != null && (interfaceC884120YfXLJJLIIIJJIZ = interfaceC891850Ys02.LJJLIIIJJIZ()) != null) {
                            interfaceC884120YfXLJJLIIIJJIZ.scrollToPositionWithOffset(iIntValue, i3);
                        }
                    }
                }
            }
        }
        HotSpotDynamicTabPageController hotSpotDynamicTabPageController = this.LJII;
        JsonObject jsonObject = c1193560h3X.LIZJ;
        InterfaceC887880Ylb<Object, C898510Z6o> interfaceC887880Ylb = hotSpotDynamicTabPageController.LIZ;
        if (interfaceC887880Ylb != null && (c898510Z6oH2 = interfaceC887880Ylb.h()) != null) {
            c898510Z6oH2.setBusinessConfigJson(jsonObject);
        }
        HotSpotDynamicTabPageController hotSpotDynamicTabPageController2 = this.LJII;
        AbstractCommentBottomBarModule abstractCommentBottomBarModule = (AbstractCommentBottomBarModule) hotSpotDynamicTabPageController2.LJFF.getValue();
        if (abstractCommentBottomBarModule != null) {
            InterfaceC887880Ylb<Object, C898510Z6o> interfaceC887880Ylb2 = hotSpotDynamicTabPageController2.LIZ;
            if (interfaceC887880Ylb2 != null) {
                c898510Z6oH = interfaceC887880Ylb2.h();
            } else {
                c898510Z6oH = null;
            }
            abstractCommentBottomBarModule.R0(c898510Z6oH);
        }
        this.LJII.LJI();
        if (hotSpotDynamicTab.LJII()) {
            HotSpotDynamicTabPageController hotSpotDynamicTabPageController3 = this.LJII;
            InterfaceC878920YTf interfaceC878920YTf = hotSpotDynamicTabPageController3.LJ;
            if (interfaceC878920YTf != null) {
                InterfaceC887880Ylb<Object, C898510Z6o> interfaceC887880Ylb3 = hotSpotDynamicTabPageController3.LIZ;
                if (interfaceC887880Ylb3 != null) {
                    c898510Z6oH3 = interfaceC887880Ylb3.h();
                }
                interfaceC878920YTf.LLLLLLLLL(c898510Z6oH3);
            }
        } else {
            HotSpotDynamicTabPageController hotSpotDynamicTabPageController4 = this.LJII;
            InterfaceC878920YTf interfaceC878920YTf2 = hotSpotDynamicTabPageController4.LJ;
            if (interfaceC878920YTf2 != null) {
                InterfaceC887880Ylb<Object, C898510Z6o> interfaceC887880Ylb4 = hotSpotDynamicTabPageController4.LIZ;
                if (interfaceC887880Ylb4 != null) {
                    interfaceC887880Ylb4.h();
                }
                interfaceC878920YTf2.LLJI();
            }
        }
        if (hotSpotDynamicTab.LJFF()) {
            InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys03 = this.LJII.LIZIZ;
            if (interfaceC891850Ys03 != null) {
                interfaceC891850Ys03.LJJJJJL(false);
                return;
            }
            return;
        }
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys04 = this.LJII.LIZIZ;
        if (interfaceC891850Ys04 == null) {
            return;
        }
        interfaceC891850Ys04.LJJJJJL(true);
    }

    public static void LIZJ(HotSpotDynamicTabManager hotSpotDynamicTabManager, final int i, final HotSpotDynamicTab hotSpotDynamicTab, final HotSpotDynamicTab hotSpotDynamicTab2, final int i2, long j, Exception exc, int i3) {
        String strLIZLLL;
        String strLIZLLL2;
        final long j2 = j;
        if ((i3 & 16) != 0) {
            j2 = 0;
        }
        String message = null;
        if ((i3 & 32) != 0) {
            exc = null;
        }
        hotSpotDynamicTabManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTabChangedEnd lastTab = ");
        if (hotSpotDynamicTab != null) {
            strLIZLLL = hotSpotDynamicTab.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        sb.append(strLIZLLL);
        sb.append(", targetTab = ");
        sb.append(hotSpotDynamicTab2.LIZLLL());
        StringBuilderCache.release(sb);
        final C1193650h3g c1193650h3g = hotSpotDynamicTabManager.LJIILJJIL;
        c1193650h3g.getClass();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "HotSpotDynamicTabMonitor_onTabChangedEnd");
        transmitHandler.post(new Runnable() { // from class: X.0h3W
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String strLIZLLL3;
                if (i == 0) {
                    C1193650h3g c1193650h3g2 = c1193650h3g;
                    HotSpotDynamicTab hotSpotDynamicTab3 = hotSpotDynamicTab;
                    HotSpotDynamicTab hotSpotDynamicTab4 = hotSpotDynamicTab2;
                    int i4 = i2;
                    long j3 = j2;
                    c1193650h3g2.getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis() - c1193650h3g2.LIZ;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - c1193650h3g2.LIZIZ;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("request_time", j3);
                    jSONObject.put("render_time", jCurrentTimeMillis2);
                    jSONObject.put("load_time", jCurrentTimeMillis);
                    jSONObject.put("data_from", i4);
                    if (hotSpotDynamicTab3 != null) {
                        strLIZLLL3 = hotSpotDynamicTab3.LIZLLL();
                    } else {
                        strLIZLLL3 = null;
                    }
                    jSONObject.put("current_tab", strLIZLLL3);
                    jSONObject.put("target_tab", hotSpotDynamicTab4.LIZLLL());
                    TrackerAttributionWrapper.appLogNewUtilsOnEventV3("hot_spot_fusion_change_tab_load_time", jSONObject, "com.ss.android.ugc.aweme.discover.hotspot_ai.core.HotSpotDynamicTabMonitor", "com.ss.android.ugc.aweme.discover.hotspot_ai.core.HotSpotDynamicTabMonitor", "onTabChangeLoadTime", "(Lcom/ss/android/ugc/aweme/discover/hotspot_ai/HotSpotDynamicTab;Lcom/ss/android/ugc/aweme/discover/hotspot_ai/HotSpotDynamicTab;IJ)V", "0");
                }
            }
        });
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", i);
        jSONObject.put("data_from", i2);
        if (hotSpotDynamicTab != null) {
            strLIZLLL2 = hotSpotDynamicTab.LIZLLL();
        } else {
            strLIZLLL2 = null;
        }
        jSONObject.put("current_tab", strLIZLLL2);
        jSONObject.put("target_tab", hotSpotDynamicTab2.LIZLLL());
        if (exc != null) {
            message = exc.getMessage();
        }
        jSONObject.put("error_msg", message);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("hot_spot_fusion_change_tab_result", jSONObject, "com.ss.android.ugc.aweme.discover.hotspot_ai.core.HotSpotDynamicTabMonitor", "com.ss.android.ugc.aweme.discover.hotspot_ai.core.HotSpotDynamicTabMonitor", "onTabChangeResult", "(ILcom/ss/android/ugc/aweme/discover/hotspot_ai/HotSpotDynamicTab;Lcom/ss/android/ugc/aweme/discover/hotspot_ai/HotSpotDynamicTab;ILjava/lang/Exception;)V", "0");
    }
}

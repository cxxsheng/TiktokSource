package com.bytedance.android.shopping.infeed.ui.vh;

import X.C0XNL;
import X.C15VZ;
import X.C15W7;
import X.C15WA;
import X.C15ZL;
import X.C15ZN;
import X.C1886380z4z;
import X.C2028807qN;
import X.C20572115Vc;
import X.C20616515f6;
import X.C20616615f7;
import X.C20617515fG;
import X.C20617615fH;
import X.C20617715fI;
import X.C20618315fO;
import X.C20618815fT;
import X.C20619015fV;
import X.C20619115fW;
import X.C20619215fX;
import X.C20619615fb;
import X.C20619715fc;
import X.C20619815fd;
import X.C20620015ff;
import X.C20620215fh;
import X.C20620415fj;
import X.C20620815fn;
import X.C20620915fo;
import X.C20621115fq;
import X.C20621315fs;
import X.C20621915fy;
import X.C2237308iu;
import X.C337620D5h;
import X.C342090DMm;
import X.C342290DNg;
import X.C357840Dtj;
import X.C596270NKc;
import X.InterfaceC342360DNn;
import X.InterfaceC344340DVd;
import Y.ACListenerS79S0100000_42;
import Y.AObjectS331S0100000_42;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.ec.common.api.IECCommonService;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.utils.ECUrlBuilderV3;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.infeed.action.InFeedProductActionHelperV2;
import com.bytedance.android.shopping.infeed.data.InFeedQueryParam;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductPackData;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductPackDataElements;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductV2;
import com.bytedance.android.shopping.infeed.data.idl.InFeedUrlModel;
import com.bytedance.android.shopping.infeed.ui.vh.InFeedProductVH;
import com.bytedance.android.shopping.infeed.viewmodel.InFeedProductViewModel;
import com.bytedance.android.shopping.infeed.weights.InFeedCardProductGlobalRecycler;
import com.bytedance.android.shopping.infeed.weights.InFeedProductHeaderView;
import com.bytedance.android.shopping.inflow.cardui.product.abilitybar.ProductCardAbilityAddCart;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class InFeedProductVH extends JediSimpleViewHolder<InFeedProductV2> implements View.OnClickListener {
    public final LifecycleOwner a;
    public final C20616515f6 b;
    public final HashMap<InFeedProductV2, C20620215fh> c;
    public final C1886380z4z d;
    public final InFeedCardProductGlobalRecycler e;
    public final Lazy f;
    public InFeedProductV2 g;
    public boolean h;
    public boolean i;
    public boolean j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public JSONArray f7136m;
    public Long n;
    public final List<String> o;
    public String p;
    public String q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public String f7137t;
    public String u;
    public final Lazy v;
    public final AObjectS331S0100000_42 w;
    public final C20616615f7 x;
    public final C20619015fV y;

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0565  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x056a  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x05f9  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0602  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x07da  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x07fa  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0980  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0989  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0990  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0993  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0999  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0259 A[PHI: r4
      0x0259: PHI (r4v33 java.lang.Integer) = (r4v32 java.lang.Integer), (r4v32 java.lang.Integer), (r4v47 java.lang.Integer), (r4v47 java.lang.Integer) binds: [B:224:0x060e, B:226:0x0614, B:87:0x0251, B:89:0x0257] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x026f  */
    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(com.bytedance.android.shopping.infeed.data.idl.InFeedProductV2 r32) {
        /*
            Method dump skipped, instructions count: 2489
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.infeed.ui.vh.InFeedProductVH.onBind(java.lang.Object):void");
    }

    public final InFeedProductViewModel k2() {
        return (InFeedProductViewModel) this.f.getValue();
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder
    public final void onPause() {
        super.onPause();
        if (this.i) {
            this.i = false;
            ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.sku.add.cart", this.x);
        }
        if (this.j) {
            this.j = false;
            ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.sku.spec.change", this.y);
        }
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder
    public final void onResume() {
        super.onResume();
        if (this.i) {
            this.i = false;
            ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.sku.add.cart", this.x);
        }
        this.i = true;
        ECLiveHybridUtil.registerJsEventSubscriber("ecom.sku.add.cart", this.x);
        if (this.j) {
            this.j = false;
            ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.sku.spec.change", this.y);
        }
        this.j = true;
        ECLiveHybridUtil.registerJsEventSubscriber("ecom.sku.spec.change", this.y);
    }

    public final String j2(String str) {
        JSONObject jSONObjectLJIJI = C337620D5h.LJIJI(Uri.parse(str).getQueryParameter("client_params"));
        if (jSONObjectLJIJI == null) {
            return "";
        }
        String strOptString = jSONObjectLJIJI.optString("sku_session_id", "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        return strOptString;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            i2(this, view);
        } else {
            OperateMonitor.onClick(view, InFeedProductVH.class.getName());
            i2(this, view);
        }
    }

    public final void h2(int i) {
        C20620215fh c20620215fh;
        C15WA c15wa;
        C20572115Vc c20572115Vc;
        FrameLayout.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        boolean z;
        InFeedProductV2 inFeedProductV2 = this.g;
        if (inFeedProductV2 != null && (c20620215fh = this.c.get(inFeedProductV2)) != null) {
            boolean z2 = true;
            if (c20620215fh.LJFF) {
                C15W7 c15w7 = this.b.getHeaderView().g;
                if (c15w7 != null) {
                    RecyclerView.ViewHolder viewHolder = c15w7.c;
                    if (viewHolder instanceof C15WA) {
                        c15wa = (C15WA) viewHolder;
                    } else {
                        c15wa = null;
                    }
                    if (c15wa != null) {
                        ViewGroup.LayoutParams layoutParams3 = c15wa.b.getLayoutParams();
                        if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams3) != null) {
                            int i2 = layoutParams2.topMargin + (i / 3);
                            int i3 = -C357840Dtj.LIZIZ(8);
                            if (i2 <= C357840Dtj.LIZIZ(Integer.valueOf(c15wa.d)) && i3 <= i2) {
                                c15wa.i2(i2);
                            } else {
                                EventBus eventBus = EventBus.getDefault();
                                if (i2 <= C357840Dtj.LIZIZ(0)) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                eventBus.post(new C2028807qN(z));
                            }
                        }
                    }
                    RecyclerView.ViewHolder viewHolder2 = c15w7.c;
                    if ((viewHolder2 instanceof C15VZ) && viewHolder2 != null) {
                        View view = viewHolder2.itemView;
                        if ((view instanceof C20572115Vc) && (c20572115Vc = (C20572115Vc) view) != null) {
                            ViewGroup.LayoutParams layoutParams4 = c20572115Vc.e.getLayoutParams();
                            if ((layoutParams4 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams4) != null) {
                                int i4 = layoutParams.topMargin + (i / 3);
                                int i5 = -C357840Dtj.LIZIZ(8);
                                if (i4 <= C357840Dtj.LIZIZ(Integer.valueOf(c20572115Vc.j)) && i5 <= i4) {
                                    c20572115Vc.LIZ(i4);
                                    return;
                                }
                                EventBus eventBus2 = EventBus.getDefault();
                                if (i4 > C357840Dtj.LIZIZ(0)) {
                                    z2 = false;
                                }
                                eventBus2.post(new C2028807qN(z2));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (getAdapterPosition() != 4 || i >= 0) {
                return;
            }
            EventBus.getDefault().post(new C2028807qN(true));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:178:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x055f  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x044f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:324:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l2(boolean r15) {
        /*
            Method dump skipped, instructions count: 1536
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.infeed.ui.vh.InFeedProductVH.l2(boolean):void");
    }

    public static void i2(InFeedProductVH inFeedProductVH, View view) throws JSONException {
        InFeedProductPackData packData;
        InFeedProductPackDataElements elements;
        List<C20618315fO> products;
        C20618315fO c20618315fO;
        C20621915fy c20621915fyLIZIZ;
        List<C20620415fj> listLIZ;
        C20620415fj c20620415fj;
        String strLIZ;
        String strLIZIZ;
        InFeedProductPackData packData2;
        InFeedProductPackDataElements elements2;
        List<C20618315fO> products2;
        C20618315fO c20618315fO2;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strRelease;
        String strLIZ2;
        String strLIZ3;
        String strLJ;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String outflowEcomType;
        String str;
        String str2;
        Integer numLJI;
        String strLJII;
        Integer numLIZIZ;
        String strLIZ4;
        C20617515fG c20617515fGLIZLLL;
        String str3;
        String strLIZLLL;
        String strLIZ5;
        C15ZN c15znLIZLLL;
        String strLIZJ;
        C15ZN c15znLIZLLL2;
        List<C15ZL> listLIZJ;
        C15ZL c15zl;
        C20617515fG c20617515fGLIZIZ;
        List<C596270NKc> listLIZ2;
        C596270NKc c596270NKc;
        List<C596270NKc> listLIZ3;
        C596270NKc c596270NKc2;
        List<C15ZL> listLIZJ2;
        List<InFeedUrlModel> listLIZIZ;
        InFeedUrlModel inFeedUrlModel;
        Integer urlType;
        JSONObject jSONObject;
        List<C2237308iu> listLIZ4;
        C2237308iu c2237308iu;
        String strLIZIZ2;
        JSONObject jSONObjectOrNull;
        InFeedProductPackData packData3;
        InFeedProductPackDataElements elements3;
        List<C20618315fO> products3;
        C20618315fO c20618315fO3;
        C20620015ff c20620015ffLIZ;
        InFeedProductPackData packData4;
        InFeedProductPackDataElements elements4;
        List<C20618315fO> products4;
        C20618315fO c20618315fO4;
        C20620815fn c20620815fnLIZJ;
        C20620415fj c20620415fjLIZ;
        String strLIZ6;
        InFeedProductPackData packData5;
        InFeedProductPackDataElements elements5;
        List<C20618315fO> products5;
        C20618315fO c20618315fO5;
        String outflowEcomType2;
        InFeedProductPackData packData6;
        InFeedProductPackDataElements elements6;
        List<C20618315fO> products6;
        C20618315fO c20618315fO6;
        C20620915fo c20620915foLJFF;
        C20620415fj c20620415fjLIZ2;
        String strLIZ7;
        InFeedProductPackData packData7;
        InFeedProductPackDataElements elements7;
        List<C20618315fO> products7;
        C20618315fO c20618315fO7;
        String strLIZ8;
        String outflowEcomType3;
        InFeedProductPackData packData8;
        InFeedProductPackDataElements elements8;
        List<C20618315fO> products8;
        C20618315fO c20618315fO8;
        C20619815fd c20619815fdLJIILL;
        C20619615fb c20619615fbLIZ;
        String strLIZIZ3;
        String prevPage;
        String strLIZ9;
        String strLIZ10;
        String simpleName;
        InFeedProductPackData packData9;
        InFeedProductPackDataElements elements9;
        List<C20618315fO> products9;
        C20618315fO c20618315fO9;
        C20620015ff c20620015ffLIZ2;
        if (Intrinsics.areEqual(view, inFeedProductVH.b.getMuteIcon())) {
            inFeedProductVH.b.getHeaderView().setMute(false);
            inFeedProductVH.b.D1(false);
            Iterator<Map.Entry<InFeedProductV2, C20620215fh>> it = inFeedProductVH.c.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().LJI = false;
            }
            inFeedProductVH.k2().p = false;
        } else if (Intrinsics.areEqual(view, inFeedProductVH.b.getUnmuteIcon())) {
            inFeedProductVH.b.getHeaderView().setMute(true);
            inFeedProductVH.b.D1(true);
            Iterator<Map.Entry<InFeedProductV2, C20620215fh>> it2 = inFeedProductVH.c.entrySet().iterator();
            while (it2.hasNext()) {
                it2.next().getValue().LJI = true;
            }
            inFeedProductVH.k2().p = true;
        } else if (Intrinsics.areEqual(view, inFeedProductVH.b.getInfoView().getPriceSaleV2())) {
            inFeedProductVH.k2().Zk1(inFeedProductVH.g, "价格", inFeedProductVH.p, inFeedProductVH.b, inFeedProductVH.o);
        } else if (Intrinsics.areEqual(view, inFeedProductVH.b.getInfoView().getPriceSaleV2().getSalesTV())) {
            inFeedProductVH.k2().Zk1(inFeedProductVH.g, "销量", inFeedProductVH.p, inFeedProductVH.b, inFeedProductVH.o);
        } else if (Intrinsics.areEqual(view, inFeedProductVH.b.getInfoView().getMaskTitle())) {
            inFeedProductVH.k2().Zk1(inFeedProductVH.g, "标题", inFeedProductVH.p, inFeedProductVH.b, inFeedProductVH.o);
        } else if (Intrinsics.areEqual(view, inFeedProductVH.b.getInfoView().getExtraView())) {
            inFeedProductVH.k2().Zk1(inFeedProductVH.g, "服务保障", inFeedProductVH.p, inFeedProductVH.b, inFeedProductVH.o);
        } else {
            String str4 = "";
            if (Intrinsics.areEqual(view, inFeedProductVH.b.getAbilityView().getAbilityShop())) {
                InFeedProductViewModel inFeedProductViewModelK2 = inFeedProductVH.k2();
                InFeedProductV2 inFeedProductV2 = inFeedProductVH.g;
                String str5 = inFeedProductVH.s;
                C20616515f6 view2 = inFeedProductVH.b;
                inFeedProductViewModelK2.getClass();
                Intrinsics.checkNotNullParameter(view2, "view");
                Integer numAl1 = inFeedProductViewModelK2.al1(inFeedProductV2);
                if (numAl1 != null) {
                    int iIntValue = numAl1.intValue();
                    String strLJII2 = C342290DNg.LJII(view2, null, str5);
                    InFeedProductActionHelperV2 inFeedProductActionHelperV2 = inFeedProductViewModelK2.c;
                    if (inFeedProductActionHelperV2 != null) {
                        InFeedQueryParam inFeedQueryParam = inFeedProductViewModelK2.b;
                        if (inFeedProductV2 != null && (packData8 = inFeedProductV2.getPackData()) != null && (elements8 = packData8.getElements()) != null && (products8 = elements8.getProducts()) != null && (c20618315fO8 = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products8)) != null && (c20619815fdLJIILL = c20618315fO8.LJIILL()) != null && (c20619615fbLIZ = c20619815fdLJIILL.LIZ()) != null && (strLIZIZ3 = c20619615fbLIZ.LIZIZ()) != null && strLIZIZ3.length() != 0) {
                            ECUrlBuilderV3 eCUrlBuilderV3 = new ECUrlBuilderV3(strLIZIZ3);
                            if (inFeedQueryParam == null || (prevPage = inFeedQueryParam.getPrevPage()) == null) {
                                prevPage = "";
                            }
                            eCUrlBuilderV3.addToughParam("store_source_page", prevPage);
                            eCUrlBuilderV3.addToughParam("store_source_method", "guess_you_like");
                            eCUrlBuilderV3.addToughParam("entrance_location", "product_inflow_down");
                            C20620015ff c20620015ffLIZ3 = c20618315fO8.LIZ();
                            if (c20620015ffLIZ3 != null) {
                                strLIZ9 = c20620015ffLIZ3.LIZ();
                            } else {
                                strLIZ9 = null;
                            }
                            eCUrlBuilderV3.addWeakParam("source_product_id", strLIZ9);
                            C342290DNg.LIZLLL(eCUrlBuilderV3, strLJII2);
                            ECRouterService.INSTANCE.openSchema(inFeedProductActionHelperV2.b, eCUrlBuilderV3.build());
                        }
                    }
                    C20617715fI c20617715fI = inFeedProductViewModelK2.d;
                    if (c20617715fI != null) {
                        InFeedQueryParam inFeedQueryParam2 = inFeedProductViewModelK2.b;
                        if (inFeedProductV2 != null && (packData7 = inFeedProductV2.getPackData()) != null && (elements7 = packData7.getElements()) != null && (products7 = elements7.getProducts()) != null && (c20618315fO7 = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products7)) != null) {
                            Pair[] pairArr = new Pair[3];
                            pairArr[0] = TuplesKt.to("inflow_order", Integer.valueOf(iIntValue));
                            C20620015ff c20620015ffLIZ4 = c20618315fO7.LIZ();
                            if (c20620015ffLIZ4 != null) {
                                strLIZ8 = c20620015ffLIZ4.LIZ();
                            } else {
                                strLIZ8 = null;
                            }
                            pairArr[1] = TuplesKt.to("product_id", strLIZ8);
                            if (inFeedQueryParam2 != null && (outflowEcomType3 = inFeedQueryParam2.getOutflowEcomType()) != null) {
                                str4 = outflowEcomType3;
                            }
                            pairArr[2] = TuplesKt.to("outflow_ecom_type", str4);
                            Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                            C342290DNg.LIZ(view2, str5, mapMutableMapOf);
                            c20617715fI.LIZ("click_store_entrance", mapMutableMapOf);
                        }
                    }
                }
            } else if (Intrinsics.areEqual(view, inFeedProductVH.b.getAbilityView().getAbilityComment())) {
                InFeedProductViewModel inFeedProductViewModelK22 = inFeedProductVH.k2();
                InFeedProductV2 inFeedProductV22 = inFeedProductVH.g;
                String str6 = inFeedProductVH.u;
                C20616515f6 view3 = inFeedProductVH.b;
                inFeedProductViewModelK22.getClass();
                Intrinsics.checkNotNullParameter(view3, "view");
                Integer numAl12 = inFeedProductViewModelK22.al1(inFeedProductV22);
                if (numAl12 != null) {
                    int iIntValue2 = numAl12.intValue();
                    String strLIZ11 = null;
                    String strLJII3 = C342290DNg.LJII(view3, null, str6);
                    InFeedProductActionHelperV2 inFeedProductActionHelperV22 = inFeedProductViewModelK22.c;
                    if (inFeedProductActionHelperV22 != null && inFeedProductV22 != null && (packData6 = inFeedProductV22.getPackData()) != null && (elements6 = packData6.getElements()) != null && (products6 = elements6.getProducts()) != null && (c20618315fO6 = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products6)) != null && (c20620915foLJFF = c20618315fO6.LJFF()) != null && (c20620415fjLIZ2 = c20620915foLJFF.LIZ()) != null && (strLIZ7 = c20620415fjLIZ2.LIZ()) != null && strLIZ7.length() != 0) {
                        ECUrlBuilderV3 eCUrlBuilderV32 = new ECUrlBuilderV3(strLIZ7);
                        C342290DNg.LIZLLL(eCUrlBuilderV32, strLJII3);
                        ECRouterService.INSTANCE.openSchema(inFeedProductActionHelperV22.b, eCUrlBuilderV32.build());
                    }
                    C20617715fI c20617715fI2 = inFeedProductViewModelK22.d;
                    if (c20617715fI2 != null) {
                        InFeedQueryParam inFeedQueryParam3 = inFeedProductViewModelK22.b;
                        if (inFeedProductV22 != null && (packData5 = inFeedProductV22.getPackData()) != null && (elements5 = packData5.getElements()) != null && (products5 = elements5.getProducts()) != null && (c20618315fO5 = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products5)) != null) {
                            Pair[] pairArr2 = new Pair[3];
                            pairArr2[0] = TuplesKt.to("inflow_order", Integer.valueOf(iIntValue2));
                            C20620015ff c20620015ffLIZ5 = c20618315fO5.LIZ();
                            if (c20620015ffLIZ5 != null) {
                                strLIZ11 = c20620015ffLIZ5.LIZ();
                            }
                            pairArr2[1] = TuplesKt.to("product_id", strLIZ11);
                            if (inFeedQueryParam3 != null && (outflowEcomType2 = inFeedQueryParam3.getOutflowEcomType()) != null) {
                                str4 = outflowEcomType2;
                            }
                            pairArr2[2] = TuplesKt.to("outflow_ecom_type", str4);
                            Map<String, ? extends Object> mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(pairArr2);
                            C342290DNg.LIZ(view3, str6, mapMutableMapOf2);
                            c20617715fI2.LIZ("click_comment_entrance", mapMutableMapOf2);
                        }
                    }
                }
            } else {
                String strOptString4 = null;
                if (Intrinsics.areEqual(view, inFeedProductVH.b.getAbilityView().getAbilityCollect())) {
                    inFeedProductVH.k2().Yk1(inFeedProductVH.g, inFeedProductVH.f7137t, inFeedProductVH.b, new ALambdaS926S0100000_42(inFeedProductVH, 100));
                } else if (Intrinsics.areEqual(view, inFeedProductVH.b.getAbilityView().getAbilityBuyAndCart().getAbilityAddCart())) {
                    InFeedProductViewModel inFeedProductViewModelK23 = inFeedProductVH.k2();
                    InFeedProductV2 inFeedProductV23 = inFeedProductVH.g;
                    ProductCardAbilityAddCart abilityAddCart = inFeedProductVH.b.getAbilityView().getAbilityBuyAndCart().getAbilityAddCart();
                    JSONArray jSONArray = inFeedProductVH.f7136m;
                    Long l = inFeedProductVH.n;
                    String str7 = inFeedProductVH.q;
                    Integer numAl13 = inFeedProductViewModelK23.al1(inFeedProductV23);
                    if (numAl13 != null) {
                        int iIntValue3 = numAl13.intValue();
                        String strLJII4 = C342290DNg.LJII(abilityAddCart, new BcmParams(), str7);
                        InFeedProductActionHelperV2 inFeedProductActionHelperV23 = inFeedProductViewModelK23.c;
                        if (inFeedProductActionHelperV23 != null) {
                            InFeedQueryParam inFeedQueryParam4 = inFeedProductViewModelK23.b;
                            if (inFeedProductV23 != null && (packData4 = inFeedProductV23.getPackData()) != null && (elements4 = packData4.getElements()) != null && (products4 = elements4.getProducts()) != null && (c20618315fO4 = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products4)) != null && (c20620815fnLIZJ = c20618315fO4.LIZJ()) != null && (c20620415fjLIZ = c20620815fnLIZJ.LIZ()) != null && (strLIZ6 = c20620415fjLIZ.LIZ()) != null && strLIZ6.length() != 0) {
                                ECRouterService.INSTANCE.openSchema(inFeedProductActionHelperV23.b, inFeedProductActionHelperV23.LJFF(inFeedProductV23, inFeedQueryParam4, iIntValue3, strLIZ6, jSONArray, l, strLJII4, true));
                            }
                        }
                        if (inFeedProductV23 != null && (packData3 = inFeedProductV23.getPackData()) != null && (elements3 = packData3.getElements()) != null && (products3 = elements3.getProducts()) != null && (c20618315fO3 = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products3)) != null && (c20620015ffLIZ = c20618315fO3.LIZ()) != null) {
                            strLIZIZ = c20620015ffLIZ.LIZIZ();
                        } else {
                            strLIZIZ = null;
                        }
                        JSONObject jSONObjectLIZ = C342090DMm.LIZ(abilityAddCart, strLIZIZ);
                        C20617715fI c20617715fI3 = inFeedProductViewModelK23.d;
                        if (c20617715fI3 != null) {
                            InFeedQueryParam inFeedQueryParam5 = inFeedProductViewModelK23.b;
                            if (inFeedProductV23 != null && (packData2 = inFeedProductV23.getPackData()) != null && (elements2 = packData2.getElements()) != null && (products2 = elements2.getProducts()) != null && (c20618315fO2 = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products2)) != null) {
                                C20621315fs c20621315fsLJIILLIIL = c20618315fO2.LJIILLIIL();
                                if (c20621315fsLJIILLIIL != null && (listLIZ4 = c20621315fsLJIILLIIL.LIZ()) != null && (c2237308iu = (C2237308iu) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ4)) != null && (strLIZIZ2 = c2237308iu.LIZIZ()) != null && (jSONObjectOrNull = ECHybridGsonUtilKt.toJSONObjectOrNull(strLIZIZ2)) != null) {
                                    strOptString4 = jSONObjectOrNull.optString("ActivityId");
                                    strOptString = jSONObjectOrNull.optString("ActivityType");
                                    strOptString2 = jSONObjectOrNull.optString("discount_label_type");
                                    strOptString3 = jSONObjectOrNull.optString("discount_label_sub_type");
                                } else {
                                    strOptString = null;
                                    strOptString2 = null;
                                    strOptString3 = null;
                                }
                                if (!C337620D5h.LIZJ(strOptString2) || !C337620D5h.LIZJ(strOptString3)) {
                                    strRelease = "";
                                } else {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(strOptString2);
                                    sb.append(':');
                                    sb.append(strOptString3);
                                    strRelease = StringBuilderCache.release(sb);
                                }
                                Pair[] pairArr3 = new Pair[22];
                                pairArr3[0] = TuplesKt.to("inflow_order", Integer.valueOf(iIntValue3));
                                C20620015ff c20620015ffLIZ6 = c20618315fO2.LIZ();
                                if (c20620015ffLIZ6 != null) {
                                    strLIZ2 = c20620015ffLIZ6.LIZ();
                                } else {
                                    strLIZ2 = null;
                                }
                                pairArr3[1] = TuplesKt.to("product_id", strLIZ2);
                                C20621115fq custom = inFeedProductV23.getCustom();
                                if (custom != null) {
                                    strLIZ3 = custom.LIZ();
                                } else {
                                    strLIZ3 = null;
                                }
                                pairArr3[2] = TuplesKt.to("recommend_info", strLIZ3);
                                C20619115fW respExtra = inFeedProductV23.getRespExtra();
                                if (respExtra != null) {
                                    strLJ = respExtra.LJ();
                                } else {
                                    strLJ = null;
                                }
                                pairArr3[3] = TuplesKt.to("request_id", strLJ);
                                C20619715fc c20619715fcLJIIJ = c20618315fO2.LJIIJ();
                                if (c20619715fcLJIIJ != null && (jSONObject = ECHybridGsonUtilKt.toJSONObject(c20619715fcLJIIJ)) != null) {
                                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                                } else {
                                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                                }
                                pairArr3[4] = TuplesKt.to("price_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                if (inFeedQueryParam5 == null || (outflowEcomType = inFeedQueryParam5.getOutflowEcomType()) == null) {
                                    outflowEcomType = "";
                                }
                                pairArr3[5] = TuplesKt.to("outflow_ecom_type", outflowEcomType);
                                C20618815fT c20618815fTLJI = c20618315fO2.LJI();
                                if (c20618815fTLJI != null && (listLIZIZ = c20618815fTLJI.LIZIZ()) != null && (inFeedUrlModel = (InFeedUrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ)) != null && (urlType = inFeedUrlModel.getUrlType()) != null && urlType.intValue() == 2) {
                                    str = "34_long_pic";
                                } else {
                                    str = "11_pic";
                                }
                                pairArr3[6] = TuplesKt.to("prod_pic_type", str);
                                C20618815fT c20618815fTLJI2 = c20618315fO2.LJI();
                                if (c20618815fTLJI2 != null && (listLIZJ2 = c20618815fTLJI2.LIZJ()) != null && !listLIZJ2.isEmpty()) {
                                    str2 = ProfileManager.VERSION;
                                } else {
                                    str2 = "0";
                                }
                                pairArr3[7] = TuplesKt.to("is_show_main_video", str2);
                                C20617615fH c20617615fHLJIIJJI = c20618315fO2.LJIIJJI();
                                if (c20617615fHLJIIJJI != null && (listLIZ3 = c20617615fHLJIIJJI.LIZ()) != null && (c596270NKc2 = (C596270NKc) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ3)) != null) {
                                    numLJI = c596270NKc2.LJI();
                                } else {
                                    numLJI = null;
                                }
                                pairArr3[8] = TuplesKt.to("reason_type", numLJI);
                                C20617615fH c20617615fHLJIIJJI2 = c20618315fO2.LJIIJJI();
                                if (c20617615fHLJIIJJI2 != null && (listLIZ2 = c20617615fHLJIIJJI2.LIZ()) != null && (c596270NKc = (C596270NKc) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ2)) != null) {
                                    strLJII = c596270NKc.LJII();
                                } else {
                                    strLJII = null;
                                }
                                pairArr3[9] = TuplesKt.to("reason_name", strLJII);
                                C20619215fX c20619215fXLJIIL = c20618315fO2.LJIIL();
                                if (c20619215fXLJIIL != null) {
                                    numLIZIZ = c20619215fXLJIIL.LIZIZ();
                                } else {
                                    numLIZIZ = null;
                                }
                                pairArr3[10] = TuplesKt.to("history_sale_cnt", numLIZIZ);
                                C20619715fc c20619715fcLJIIJ2 = c20618315fO2.LJIIJ();
                                if (c20619715fcLJIIJ2 == null || (c20617515fGLIZIZ = c20619715fcLJIIJ2.LIZIZ()) == null || (strLIZ4 = c20617515fGLIZIZ.LIZ()) == null) {
                                    C20619715fc c20619715fcLJIIJ3 = c20618315fO2.LJIIJ();
                                    if (c20619715fcLJIIJ3 != null && (c20617515fGLIZLLL = c20619715fcLJIIJ3.LIZLLL()) != null) {
                                        strLIZ4 = c20617515fGLIZLLL.LIZ();
                                    } else {
                                        strLIZ4 = null;
                                    }
                                }
                                pairArr3[11] = TuplesKt.to("price_type", strLIZ4);
                                pairArr3[12] = TuplesKt.to("discount_label_info", strRelease);
                                pairArr3[13] = TuplesKt.to("discount_activity_type", strOptString);
                                pairArr3[14] = TuplesKt.to("discount_activity_id", strOptString4);
                                C20618815fT c20618815fTLJI3 = c20618315fO2.LJI();
                                if (c20618815fTLJI3 != null && c20618815fTLJI3.LIZJ() != null) {
                                    str3 = "video_playback";
                                } else {
                                    C20618815fT c20618815fTLJI4 = c20618315fO2.LJI();
                                    if (c20618815fTLJI4 == null || c20618815fTLJI4.LIZLLL() == null) {
                                        str3 = "";
                                    } else {
                                        str3 = "live_playback";
                                    }
                                }
                                pairArr3[15] = TuplesKt.to("main_pic_type", str3);
                                C20618815fT c20618815fTLJI5 = c20618315fO2.LJI();
                                if (c20618815fTLJI5 != null && (listLIZJ = c20618815fTLJI5.LIZJ()) != null && (c15zl = (C15ZL) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZJ)) != null) {
                                    strLIZLLL = c15zl.LIZLLL();
                                } else {
                                    strLIZLLL = null;
                                }
                                pairArr3[16] = TuplesKt.to("video_id", strLIZLLL);
                                C20618815fT c20618815fTLJI6 = c20618315fO2.LJI();
                                if (c20618815fTLJI6 == null || (c15znLIZLLL2 = c20618815fTLJI6.LIZLLL()) == null || (strLIZ5 = c15znLIZLLL2.LIZ()) == null) {
                                    strLIZ5 = "";
                                }
                                pairArr3[17] = TuplesKt.to("anchor_id", strLIZ5);
                                C20618815fT c20618815fTLJI7 = c20618315fO2.LJI();
                                if (c20618815fTLJI7 != null && (c15znLIZLLL = c20618815fTLJI7.LIZLLL()) != null && (strLIZJ = c15znLIZLLL.LIZJ()) != null) {
                                    str4 = strLIZJ;
                                }
                                pairArr3[18] = TuplesKt.to("room_id", str4);
                                pairArr3[19] = TuplesKt.to("entrance_info", jSONObjectLIZ);
                                pairArr3[20] = TuplesKt.to("source_method", "guess_you_like");
                                pairArr3[21] = TuplesKt.to("is_live_product", 0);
                                Map<String, ? extends Object> mapMutableMapOf3 = MapsKt__MapsKt.mutableMapOf(pairArr3);
                                C342290DNg.LIZ(abilityAddCart, str7, mapMutableMapOf3);
                                c20617715fI3.LIZ("click_add_to_cart", mapMutableMapOf3);
                            }
                        }
                    }
                } else if (Intrinsics.areEqual(view, inFeedProductVH.b.getAbilityView().getAbilityBuyAndCart().getAbilityBuy())) {
                    InFeedProductViewModel inFeedProductViewModelK24 = inFeedProductVH.k2();
                    InFeedProductV2 inFeedProductV24 = inFeedProductVH.g;
                    JSONArray jSONArray2 = inFeedProductVH.f7136m;
                    Long l2 = inFeedProductVH.n;
                    String str8 = inFeedProductVH.r;
                    C20616515f6 view4 = inFeedProductVH.b;
                    inFeedProductViewModelK24.getClass();
                    Intrinsics.checkNotNullParameter(view4, "view");
                    Integer numAl14 = inFeedProductViewModelK24.al1(inFeedProductV24);
                    if (numAl14 != null) {
                        int iIntValue4 = numAl14.intValue();
                        String strLJII5 = C342290DNg.LJII(view4, new BcmParams(), str8);
                        InFeedProductActionHelperV2 inFeedProductActionHelperV24 = inFeedProductViewModelK24.c;
                        if (inFeedProductActionHelperV24 != null) {
                            InFeedQueryParam inFeedQueryParam6 = inFeedProductViewModelK24.b;
                            if (inFeedProductV24 != null && (packData = inFeedProductV24.getPackData()) != null && (elements = packData.getElements()) != null && (products = elements.getProducts()) != null && (c20618315fO = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products)) != null && (c20621915fyLIZIZ = c20618315fO.LIZIZ()) != null && (listLIZ = c20621915fyLIZIZ.LIZ()) != null && (c20620415fj = (C20620415fj) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) != null && (strLIZ = c20620415fj.LIZ()) != null && strLIZ.length() != 0) {
                                ECRouterService.INSTANCE.openSchema(inFeedProductActionHelperV24.b, inFeedProductActionHelperV24.LJFF(inFeedProductV24, inFeedQueryParam6, iIntValue4, strLIZ, jSONArray2, l2, strLJII5, false));
                            }
                        }
                        C20617715fI c20617715fI4 = inFeedProductViewModelK24.d;
                        if (c20617715fI4 != null) {
                            c20617715fI4.LIZJ(iIntValue4, inFeedProductV24, "立即购买", str8, view4, inFeedProductViewModelK24.b, null);
                        }
                    }
                }
            }
        }
        InFeedProductV2 inFeedProductV25 = inFeedProductVH.g;
        if (inFeedProductV25 != null && (packData9 = inFeedProductV25.getPackData()) != null && (elements9 = packData9.getElements()) != null && (products9 = elements9.getProducts()) != null && (c20618315fO9 = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products9)) != null && (c20620015ffLIZ2 = c20618315fO9.LIZ()) != null) {
            strLIZ10 = c20620015ffLIZ2.LIZ();
        } else {
            strLIZ10 = null;
        }
        InFeedQueryParam inFeedQueryParam7 = inFeedProductVH.k2().b;
        if (inFeedQueryParam7 != null) {
            inFeedQueryParam7.appendInnerAction(strLIZ10);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ12 = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(inFeedProductVH.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ12);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.inf8.ui.vh.inf144", "com_bytedance_android_shopping_infeed_ui_vh_InFeedProductVH_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.15f7] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.15fV] */
    public InFeedProductVH(LifecycleOwner owner, C20616515f6 inFeedProductView, HashMap<InFeedProductV2, C20620215fh> productViewsStatusMap, C1886380z4z imageCallerContext, InFeedCardProductGlobalRecycler feedViewRecycler) {
        super(inFeedProductView);
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(inFeedProductView, "inFeedProductView");
        Intrinsics.checkNotNullParameter(productViewsStatusMap, "productViewsStatusMap");
        Intrinsics.checkNotNullParameter(imageCallerContext, "imageCallerContext");
        Intrinsics.checkNotNullParameter(feedViewRecycler, "feedViewRecycler");
        this.a = owner;
        this.b = inFeedProductView;
        this.c = productViewsStatusMap;
        this.d = imageCallerContext;
        this.e = feedViewRecycler;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(InFeedProductViewModel.class);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS281S0300000_7(this, orCreateKotlinClass, orCreateKotlinClass, 35));
        this.k = "";
        this.l = "";
        this.o = new ArrayList();
        this.v = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(212));
        ACListenerS79S0100000_42 aCListenerS79S0100000_42 = new ACListenerS79S0100000_42(this, 18);
        InterfaceC342360DNn interfaceC342360DNn = new InterfaceC342360DNn() { // from class: X.15f4
            @Override // X.InterfaceC342360DNn
            public final void LIZ(int i, boolean z, boolean z2) {
                String str;
                String outflowEcomType;
                C20620215fh c20620215fh;
                InFeedProductVH inFeedProductVH = this.LIZ;
                InFeedProductV2 inFeedProductV2 = inFeedProductVH.g;
                if (inFeedProductV2 != null && (c20620215fh = inFeedProductVH.c.get(inFeedProductV2)) != null) {
                    c20620215fh.LIZ = i;
                    c20620215fh.LIZIZ = z2;
                }
                if (this.LIZ.b.getHeaderView().LIZIZ()) {
                    if (i == 0) {
                        InFeedProductVH inFeedProductVH2 = this.LIZ;
                        inFeedProductVH2.b.D1(inFeedProductVH2.k2().p);
                    } else {
                        C20616515f6 c20616515f6 = this.LIZ.b;
                        c20616515f6.d.setVisibility(4);
                        c20616515f6.e.setVisibility(4);
                    }
                }
                Integer numAl1 = this.LIZ.k2().al1(this.LIZ.g);
                if (numAl1 != null) {
                    int iIntValue = numAl1.intValue();
                    int currentSelected = this.LIZ.b.getHeaderView().getCurrentSelected();
                    C20617715fI c20617715fI = this.LIZ.k2().d;
                    if (c20617715fI != null) {
                        InFeedProductVH inFeedProductVH3 = this.LIZ;
                        String str2 = inFeedProductVH3.p;
                        C20616515f6 view = inFeedProductVH3.b;
                        InFeedQueryParam inFeedQueryParam = inFeedProductVH3.k2().b;
                        Intrinsics.checkNotNullParameter(view, "view");
                        Pair[] pairArr = new Pair[4];
                        pairArr[0] = TuplesKt.to("inflow_order", Integer.valueOf(iIntValue));
                        if (z2) {
                            str = "slide";
                        } else {
                            str = "default";
                        }
                        pairArr[1] = TuplesKt.to("slide_type", str);
                        pairArr[2] = TuplesKt.to("item_order", Integer.valueOf(currentSelected));
                        if (inFeedQueryParam == null || (outflowEcomType = inFeedQueryParam.getOutflowEcomType()) == null) {
                            outflowEcomType = "";
                        }
                        pairArr[3] = TuplesKt.to("outflow_ecom_type", outflowEcomType);
                        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                        C342290DNg.LIZ(view, str2, mapMutableMapOf);
                        c20617715fI.LIZ("slide_product_big_picture", mapMutableMapOf);
                    }
                }
            }
        };
        InterfaceC344340DVd interfaceC344340DVd = new InterfaceC344340DVd() { // from class: X.15f5
            @Override // X.InterfaceC344340DVd
            public final void LIZ() throws JSONException {
                InFeedProductViewModel inFeedProductViewModelK2 = this.LIZ.k2();
                InFeedProductVH inFeedProductVH = this.LIZ;
                InFeedProductV2 inFeedProductV2 = inFeedProductVH.g;
                String str = inFeedProductVH.p;
                C20616515f6 view = inFeedProductVH.b;
                inFeedProductViewModelK2.getClass();
                Intrinsics.checkNotNullParameter(view, "view");
                Integer numAl1 = inFeedProductViewModelK2.al1(inFeedProductV2);
                if (numAl1 != null) {
                    int iIntValue = numAl1.intValue();
                    String strLJII = C342290DNg.LJII(view, new BcmParams(), str);
                    InFeedProductActionHelperV2 inFeedProductActionHelperV2 = inFeedProductViewModelK2.c;
                    if (inFeedProductActionHelperV2 != null) {
                        inFeedProductActionHelperV2.LIZJ(inFeedProductV2, iIntValue, inFeedProductViewModelK2.b, strLJII);
                    }
                }
            }
        };
        this.w = new AObjectS331S0100000_42(this, 1);
        this.x = new IECJsEventSubscriber() { // from class: X.15f7
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Integer numValueOf;
                InFeedProductActionHelperV2 inFeedProductActionHelperV2;
                View view;
                IECCommonService iECCommonService;
                Intrinsics.checkNotNullParameter(params, "params");
                JSONObject jSONObjectLJIJI = C337620D5h.LJIJI(params.optString("response", "{}"));
                String toast = null;
                if (jSONObjectLJIJI != null) {
                    numValueOf = Integer.valueOf(jSONObjectLJIJI.optInt("status_code", -1));
                } else {
                    numValueOf = null;
                }
                if (jSONObjectLJIJI != null) {
                    toast = jSONObjectLJIJI.optString("status_msg", "");
                }
                if (numValueOf != null && numValueOf.intValue() == 0) {
                    if (Intrinsics.areEqual(params.optString("sku_session_id", ""), this.LIZ.k)) {
                        ProductCardAbilityAddCart abilityAddCart = this.LIZ.b.getAbilityView().getAbilityBuyAndCart().getAbilityAddCart();
                        InFeedProductVH inFeedProductVH = this.LIZ;
                        WeakReference<View> weakReference = C0DNT.LIZ;
                        if (weakReference != null && (view = weakReference.get()) != null && (iECCommonService = (IECCommonService) ECSdk.INSTANCE.getService(IECCommonService.class)) != null) {
                            IECCommonService.DefaultImpls.addCartMotion$default(iECCommonService, abilityAddCart, view, 50L, null, Boolean.TRUE, null, null, null, null, null, 992, null);
                        }
                        InFeedProductActionHelperV2 inFeedProductActionHelperV22 = inFeedProductVH.k2().c;
                        if (inFeedProductActionHelperV22 != null) {
                            UIUtils.displayToast(inFeedProductActionHelperV22.b, "添加成功，在购物车等你");
                            return;
                        }
                        return;
                    }
                    return;
                }
                InFeedProductVH inFeedProductVH2 = this.LIZ;
                if (!inFeedProductVH2.h || (inFeedProductActionHelperV2 = inFeedProductVH2.k2().c) == null) {
                    return;
                }
                if (toast == null || toast.length() == 0) {
                    toast = "当前商品无法加购";
                }
                Intrinsics.checkNotNullParameter(toast, "toast");
                UIUtils.displayToast(inFeedProductActionHelperV2.b, toast);
            }
        };
        this.y = new IECJsEventSubscriber() { // from class: X.15fV
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                String strOptString = params.optString("sku_session_id", "");
                if (Intrinsics.areEqual(strOptString, this.LIZ.k) || Intrinsics.areEqual(strOptString, this.LIZ.l)) {
                    this.LIZ.f7136m = params.optJSONArray("select_spec_ids");
                    this.LIZ.n = Long.valueOf(params.optLong("combo_num", 1L));
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(inFeedProductView, this);
        InFeedProductHeaderView headerView = inFeedProductView.getHeaderView();
        headerView.getClass();
        headerView.f7139m = interfaceC342360DNn;
        headerView.n = aCListenerS79S0100000_42;
        headerView.h.LIZ = interfaceC344340DVd;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(inFeedProductView.getMuteIcon(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(inFeedProductView.getUnmuteIcon(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(inFeedProductView.getInfoView().getPriceSaleV2(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(inFeedProductView.getInfoView().getPriceSaleV2().getSalesTV(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(inFeedProductView.getInfoView().getMaskTitle(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(inFeedProductView.getInfoView().getExtraView(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(inFeedProductView.getAbilityView().getAbilityShop(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(inFeedProductView.getAbilityView().getAbilityCollect(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(inFeedProductView.getAbilityView().getAbilityComment(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(inFeedProductView.getAbilityView().getAbilityBuyAndCart().getAbilityAddCart(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(inFeedProductView.getAbilityView().getAbilityBuyAndCart().getAbilityBuy(), this);
    }
}

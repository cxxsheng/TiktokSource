package com.bytedance.android.shopping.deepfeed.ui.vh;

import X.C0DQO;
import X.C0E6F;
import X.C0XNL;
import X.C15W6;
import X.C15W8;
import X.C15W9;
import X.C15WB;
import X.C15ZL;
import X.C15ZU;
import X.C1886380z4z;
import X.C2028807qN;
import X.C20616715f8;
import X.C20617415fF;
import X.C20617515fG;
import X.C20617615fH;
import X.C20618315fO;
import X.C20618815fT;
import X.C20618915fU;
import X.C20619115fW;
import X.C20619615fb;
import X.C20619715fc;
import X.C20619815fd;
import X.C20620015ff;
import X.C20620215fh;
import X.C20620415fj;
import X.C20620515fk;
import X.C20620615fl;
import X.C20620715fm;
import X.C20620815fn;
import X.C20620915fo;
import X.C20621115fq;
import X.C20621915fy;
import X.C20622315g2;
import X.C337620D5h;
import X.C338990DAo;
import X.C342090DMm;
import X.C342250DNc;
import X.C342290DNg;
import X.C345150DYg;
import X.C357840Dtj;
import X.C437740GzJ;
import X.C964090b5Q;
import X.InterfaceC20615715ey;
import X.InterfaceC342360DNn;
import X.InterfaceC344340DVd;
import Y.ACListenerS79S0100000_42;
import Y.AConsumerS129S0100000_42;
import Y.AObjectS331S0100000_42;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bst.api.BstItem;
import com.bytedance.android.bst.api.BstItemBuilder;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.bst.api.IBstReporter;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.utils.ECUrlBuilderV3;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.sdk.helper.ECHostUIService;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.deepfeed.action.DeepFeedProductActionHelper;
import com.bytedance.android.shopping.deepfeed.data.DeepFeedQueryParam;
import com.bytedance.android.shopping.deepfeed.data.api.DeepFeedImpressionApi;
import com.bytedance.android.shopping.deepfeed.data.repo.DeepFeedProductRepository;
import com.bytedance.android.shopping.deepfeed.ui.DeepFeedProductBannerIndicatorAnimator;
import com.bytedance.android.shopping.deepfeed.ui.vh.DeepFeedProductVH;
import com.bytedance.android.shopping.deepfeed.viewmodel.DeepFeedProductViewModel;
import com.bytedance.android.shopping.deepfeed.weights.DeepFeedProductHeaderView;
import com.bytedance.android.shopping.deepfeed.weights.common.ProductTextView;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductPackData;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductPackDataElements;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductV2;
import com.bytedance.android.shopping.infeed.data.idl.InFeedUrlModel;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import defpackage.v2;
import io.reactivex.Single;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class DeepFeedProductVH extends JediSimpleViewHolder<InFeedProductV2> implements View.OnClickListener {
    public final LifecycleOwner a;
    public final C15ZU b;
    public final HashMap<InFeedProductV2, C20620215fh> c;
    public final C1886380z4z d;
    public final InterfaceC20615715ey e;
    public final Lazy f;
    public InFeedProductV2 g;
    public boolean h;
    public boolean i;
    public boolean j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public JSONArray f7105m;
    public Long n;
    public final List<String> o;
    public String p;
    public String q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public String f7106t;
    public String u;
    public String v;
    public boolean w;
    public final AObjectS331S0100000_42 x;
    public final C20616715f8 y;
    public final C20618915fU z;

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x019d, code lost:
    
        if (r4 != null) goto L101;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x019f A[PHI: r4
      0x019f: PHI (r4v138 java.util.List<X.15WD>) = (r4v4 java.util.List<X.15WD>), (r4v142 java.util.List<X.15WD>) binds: [B:422:0x0799, B:100:0x019d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x0781  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x0789  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x079b A[PHI: r4
      0x079b: PHI (r4v5 java.util.List<X.15WD>) = (r4v4 java.util.List<X.15WD>), (r4v138 java.util.List<X.15WD>), (r4v138 java.util.List<X.15WD>) binds: [B:422:0x0799, B:102:0x01a3, B:104:0x01ab] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:424:0x079e  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x07a0  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x07ea  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x08ab  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x08b3  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x091b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x019b  */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [boolean, int] */
    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(com.bytedance.android.shopping.infeed.data.idl.InFeedProductV2 r27) {
        /*
            Method dump skipped, instructions count: 2341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.deepfeed.ui.vh.DeepFeedProductVH.onBind(java.lang.Object):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l2(boolean z) {
        C15WB c15wb;
        Object objCreateFailure;
        DeepFeedProductRepository deepFeedProductRepository;
        InFeedProductPackData packData;
        InFeedProductPackDataElements elements;
        List<C20618315fO> products;
        C20618315fO c20618315fO;
        C20620015ff c20620015ffLIZ;
        String strLIZ;
        InFeedProductPackData packData2;
        InFeedProductPackDataElements elements2;
        List<C20618315fO> products2;
        C20618315fO c20618315fO2;
        C20617415fF c20617415fF;
        InFeedProductPackData packData3;
        InFeedProductPackDataElements elements3;
        List<C20618315fO> products3;
        C20618315fO c20618315fO3;
        C20617415fF c20617415fF2;
        InFeedProductPackData packData4;
        InFeedProductPackDataElements elements4;
        List<C20618315fO> products4;
        C20618315fO c20618315fO4;
        C20617415fF c20617415fF3;
        InFeedProductPackData packData5;
        InFeedProductPackDataElements elements5;
        List<C20618315fO> products5;
        C20618315fO c20618315fO5;
        C20617415fF c20617415fF4;
        InFeedProductPackData packData6;
        InFeedProductPackDataElements elements6;
        List<C20618315fO> products6;
        C20618315fO c20618315fO6;
        C20617415fF c20617415fF5;
        InFeedProductPackData packData7;
        InFeedProductPackDataElements elements7;
        List<C20618315fO> products7;
        C20618315fO c20618315fO7;
        List<C20620515fk> listLIZ;
        C20620515fk c20620515fk;
        C20622315g2 c20622315g2LIZJ;
        C20620715fm c20620715fmLIZ;
        List<C20620515fk> listLIZ2;
        C20620515fk c20620515fk2;
        C20622315g2 c20622315g2LIZJ2;
        C20620715fm c20620715fmLIZ2;
        List<C20620515fk> listLIZ3;
        C20620515fk c20620515fk3;
        C20622315g2 c20622315g2LIZJ3;
        C20620715fm c20620715fmLIZ3;
        List<C20620515fk> listLIZ4;
        C20620515fk c20620515fk4;
        C20617415fF c20617415fF6;
        InFeedProductPackData packData8;
        InFeedProductPackDataElements elements8;
        List<C20618315fO> products8;
        C20618315fO c20618315fO8;
        Single singleIo2main;
        InFeedProductPackData packData9;
        InFeedProductPackDataElements elements9;
        List<C20618315fO> products9;
        C20618315fO c20618315fO9;
        C20620015ff c20620015ffLIZ2;
        InFeedProductV2 inFeedProductV2;
        InFeedProductPackData packData10;
        InFeedProductPackDataElements elements10;
        List<C20618315fO> products10;
        C20618315fO c20618315fO10;
        C20620015ff c20620015ffLIZ3;
        this.h = z;
        final boolean z2 = false;
        if (z) {
            DeepFeedProductViewModel deepFeedProductViewModelK2 = k2();
            Integer numAl1 = deepFeedProductViewModelK2.al1(this.g);
            final boolean z3 = true;
            if (numAl1 != null) {
                int iIntValue = numAl1.intValue();
                int i = deepFeedProductViewModelK2.l;
                if (i == -1) {
                    deepFeedProductViewModelK2.l = iIntValue;
                } else {
                    if (iIntValue > i) {
                        List list = (List) deepFeedProductViewModelK2.g.getValue();
                        String strLIZ2 = (list == null || (inFeedProductV2 = (InFeedProductV2) CollectionsKt___CollectionsKt.getOrNull(list, deepFeedProductViewModelK2.l)) == null || (packData10 = inFeedProductV2.getPackData()) == null || (elements10 = packData10.getElements()) == null || (products10 = elements10.getProducts()) == null || (c20618315fO10 = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products10)) == null || (c20620015ffLIZ3 = c20618315fO10.LIZ()) == null) ? null : c20620015ffLIZ3.LIZ();
                        C20617415fF c20617415fF7 = deepFeedProductViewModelK2.d;
                        if (c20617415fF7 != null) {
                            c20617415fF7.doEventAction("ecom_card_slide_down", TuplesKt.to("inflow_order", Integer.valueOf(deepFeedProductViewModelK2.l)), TuplesKt.to("product_id", strLIZ2));
                        }
                    } else {
                        C20617415fF c20617415fF8 = deepFeedProductViewModelK2.d;
                        if (c20617415fF8 != null) {
                            c20617415fF8.doEventAction("ecom_card_slide_up", TuplesKt.to("inflow_order", Integer.valueOf(i)));
                        }
                    }
                    deepFeedProductViewModelK2.l = iIntValue;
                }
            }
            InFeedProductV2 inFeedProductV22 = this.g;
            if (inFeedProductV22 != null) {
                C20620215fh c20620215fh = this.c.get(inFeedProductV22);
                if (this.b.getHeaderView().LIZIZ()) {
                    final DeepFeedProductHeaderView headerView = this.b.getHeaderView();
                    headerView.k = 0;
                    headerView.a.scrollToPosition(0);
                    TimonTransmit.android_view_View_post(headerView, new Runnable() { // from class: X.15fv
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            headerView.LIZJ(0, z3);
                        }
                    });
                    TimonTransmit.android_view_View_post(headerView.a, new Runnable() { // from class: X.15f0
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            headerView.LIZLLL();
                        }
                    });
                } else {
                    boolean z4 = (c20620215fh == null || c20620215fh.LIZIZ) ? false : true;
                    this.b.getHeaderView().getProgressIndicator().setFillCurrent(false);
                    this.b.getHeaderView().getProgressIndicator().LIZIZ(0.0f, 0);
                    if (z4) {
                        this.b.getHeaderView().LJFF();
                    }
                }
                if (c20620215fh != null) {
                    if (c20620215fh.LJFF) {
                        c20620215fh.LJ = false;
                    }
                    DeepFeedProductHeaderView headerView2 = this.b.getHeaderView();
                    boolean z5 = c20620215fh.LJFF;
                    boolean z6 = c20620215fh.LJ;
                    C15W6 c15w6 = headerView2.f;
                    if (c15w6 != null) {
                        c15w6.h = z5;
                        c15w6.i = z6;
                    }
                }
            }
            if (this.b.getHeaderView().LIZIZ()) {
                this.b.getHeaderView().setMute(C437740GzJ.LIZIZ);
                this.b.getHeaderView().LIZ(C437740GzJ.LIZIZ);
            }
            this.b.getHeaderView().LJ();
            C20620615fl c20620615fl = new C20620615fl(null, null);
            InFeedProductV2 inFeedProductV23 = this.g;
            c20620615fl.LIZ((inFeedProductV23 == null || (packData9 = inFeedProductV23.getPackData()) == null || (elements9 = packData9.getElements()) == null || (products9 = elements9.getProducts()) == null || (c20618315fO9 = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products9)) == null || (c20620015ffLIZ2 = c20618315fO9.LIZ()) == null) ? null : c20620015ffLIZ2.LIZ());
            c20620615fl.LIZIZ(2);
            ArrayList arrayList = new ArrayList();
            arrayList.add(0, c20620615fl);
            DeepFeedImpressionApi.LIZ.getClass();
            try {
                objCreateFailure = (DeepFeedImpressionApi) ECNetworkService.INSTANCE.create("https://ecom.snssdk.com", DeepFeedImpressionApi.class);
                if (objCreateFailure == null) {
                    C0DQO.LIZJ("deep_feed_impression_api");
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.deepfeed.dat.api.DeepFeedImpressionApi$Companion", "c", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            DeepFeedImpressionApi deepFeedImpressionApi = (DeepFeedImpressionApi) objCreateFailure;
            if (deepFeedImpressionApi != null) {
                DeepFeedQueryParam deepFeedQueryParam = k2().b;
                String bizCode = deepFeedQueryParam != null ? deepFeedQueryParam.getBizCode() : null;
                DeepFeedQueryParam deepFeedQueryParam2 = k2().b;
                Single<CommerceBaseResponse> singleImpressionReport = deepFeedImpressionApi.impressionReport(new C345150DYg(new C0E6F(bizCode, deepFeedQueryParam2 != null ? deepFeedQueryParam2.getSceneCode() : null), arrayList));
                if (singleImpressionReport != null && (singleIo2main = SchedulerUtilKt.io2main(singleImpressionReport)) != null) {
                    singleIo2main.subscribe(new AConsumerS129S0100000_42((Function1) AFLambdaS401S0000000_42.get$arr$(11), 16), new AConsumerS129S0100000_42((Function1) AFLambdaS383S0000000_25.get$arr$(184), 16));
                }
            }
            C20617415fF c20617415fF9 = k2().d;
            if (c20617415fF9 != null) {
                InFeedProductV2 inFeedProductV24 = this.g;
                if (inFeedProductV24 != null && !c20617415fF9.b.contains(inFeedProductV24)) {
                    c20617415fF9.b.add(inFeedProductV24);
                } else {
                    return;
                }
            }
            Integer numAl12 = k2().al1(this.g);
            if (numAl12 != null) {
                final int iIntValue2 = numAl12.intValue();
                if (C342250DNc.LIZ(this.b.getHeaderView().getShopContainer()) && (c20617415fF6 = k2().d) != null) {
                    InFeedProductV2 inFeedProductV25 = this.g;
                    String str = this.s;
                    C15ZU view = this.b;
                    Intrinsics.checkNotNullParameter(view, "view");
                    if (inFeedProductV25 != null && (packData8 = inFeedProductV25.getPackData()) != null && (elements8 = packData8.getElements()) != null && (products8 = elements8.getProducts()) != null && (c20618315fO8 = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products8)) != null) {
                        Pair[] pairArr = new Pair[3];
                        pairArr[0] = TuplesKt.to("inflow_order", Integer.valueOf(iIntValue2));
                        C20620015ff c20620015ffLIZ4 = c20618315fO8.LIZ();
                        pairArr[1] = TuplesKt.to("product_id", c20620015ffLIZ4 != null ? c20620015ffLIZ4.LIZ() : null);
                        C20619115fW respExtra = inFeedProductV25.getRespExtra();
                        pairArr[2] = TuplesKt.to("inflow_page_number", respExtra != null ? respExtra.LIZIZ() : null);
                        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                        C342290DNg.LIZ(view, str, mapMutableMapOf);
                        c20617415fF6.LIZ("show_store_entrance", mapMutableMapOf);
                    }
                }
                if (C342250DNc.LIZ(this.b.getHeaderView().getSearchContainer()) && (c20617415fF5 = k2().d) != null) {
                    InFeedProductV2 inFeedProductV26 = this.g;
                    String str2 = this.f7106t;
                    C15ZU view2 = this.b;
                    DeepFeedQueryParam deepFeedQueryParam3 = k2().b;
                    Intrinsics.checkNotNullParameter(view2, "view");
                    if (inFeedProductV26 != null && (packData7 = inFeedProductV26.getPackData()) != null && (elements7 = packData7.getElements()) != null && (products7 = elements7.getProducts()) != null && (c20618315fO7 = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products7)) != null) {
                        Pair[] pairArr2 = new Pair[15];
                        pairArr2[0] = TuplesKt.to("inflow_order", Integer.valueOf(iIntValue2));
                        C20619115fW respExtra2 = inFeedProductV26.getRespExtra();
                        pairArr2[1] = TuplesKt.to("inflow_page_number", respExtra2 != null ? respExtra2.LIZIZ() : null);
                        C20620015ff c20620015ffLIZ5 = c20618315fO7.LIZ();
                        pairArr2[2] = TuplesKt.to("product_id", c20620015ffLIZ5 != null ? c20620015ffLIZ5.LIZ() : null);
                        pairArr2[3] = TuplesKt.to("related_product_id", deepFeedQueryParam3 != null ? deepFeedQueryParam3.getFirstCardProductId() : null);
                        C20621115fq custom = inFeedProductV26.getCustom();
                        pairArr2[4] = TuplesKt.to("recommend_info", custom != null ? custom.LIZ() : null);
                        C20619115fW respExtra3 = inFeedProductV26.getRespExtra();
                        pairArr2[5] = TuplesKt.to("request_id", respExtra3 != null ? respExtra3.LJ() : null);
                        pairArr2[6] = TuplesKt.to("enter_from", "search_order_center");
                        pairArr2[7] = TuplesKt.to("words_source", "guess_search");
                        C964090b5Q c964090b5QLJIILIIL = c20618315fO7.LJIILIIL();
                        pairArr2[8] = TuplesKt.to("words_content", (c964090b5QLJIILIIL == null || (listLIZ4 = c964090b5QLJIILIIL.LIZ()) == null || (c20620515fk4 = (C20620515fk) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ4)) == null) ? null : c20620515fk4.LIZ());
                        C20620015ff c20620015ffLIZ6 = c20618315fO7.LIZ();
                        pairArr2[9] = TuplesKt.to("from_gid", c20620015ffLIZ6 != null ? c20620015ffLIZ6.LIZ() : null);
                        C20620015ff c20620015ffLIZ7 = c20618315fO7.LIZ();
                        pairArr2[10] = TuplesKt.to("enter_group_id", c20620015ffLIZ7 != null ? c20620015ffLIZ7.LIZ() : null);
                        C964090b5Q c964090b5QLJIILIIL2 = c20618315fO7.LJIILIIL();
                        pairArr2[11] = TuplesKt.to("group_id", (c964090b5QLJIILIIL2 == null || (listLIZ3 = c964090b5QLJIILIIL2.LIZ()) == null || (c20620515fk3 = (C20620515fk) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ3)) == null || (c20622315g2LIZJ3 = c20620515fk3.LIZJ()) == null || (c20620715fmLIZ3 = c20622315g2LIZJ3.LIZ()) == null) ? null : c20620715fmLIZ3.LIZ());
                        C964090b5Q c964090b5QLJIILIIL3 = c20618315fO7.LJIILIIL();
                        pairArr2[12] = TuplesKt.to("impr_id", (c964090b5QLJIILIIL3 == null || (listLIZ2 = c964090b5QLJIILIIL3.LIZ()) == null || (c20620515fk2 = (C20620515fk) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ2)) == null || (c20622315g2LIZJ2 = c20620515fk2.LIZJ()) == null || (c20620715fmLIZ2 = c20622315g2LIZJ2.LIZ()) == null) ? null : c20620715fmLIZ2.LIZIZ());
                        C964090b5Q c964090b5QLJIILIIL4 = c20618315fO7.LJIILIIL();
                        pairArr2[13] = TuplesKt.to(MiPushCommandMessage.KEY_REASON, (c964090b5QLJIILIIL4 == null || (listLIZ = c964090b5QLJIILIIL4.LIZ()) == null || (c20620515fk = (C20620515fk) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) == null || (c20622315g2LIZJ = c20620515fk.LIZJ()) == null || (c20620715fmLIZ = c20622315g2LIZJ.LIZ()) == null) ? null : c20620715fmLIZ.LIZJ());
                        pairArr2[14] = TuplesKt.to("rank", Integer.valueOf(iIntValue2));
                        Map<String, ? extends Object> mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(pairArr2);
                        C342290DNg.LIZ(view2, str2, mapMutableMapOf2);
                        c20617415fF5.LIZ("trending_words_show", mapMutableMapOf2);
                    }
                }
                if (C342250DNc.LIZ(this.b.getAbilityView().getAbilityCollect()) && (c20617415fF4 = k2().d) != null) {
                    InFeedProductV2 inFeedProductV27 = this.g;
                    String str3 = this.u;
                    C15ZU view3 = this.b;
                    Intrinsics.checkNotNullParameter(view3, "view");
                    if (inFeedProductV27 != null && (packData6 = inFeedProductV27.getPackData()) != null && (elements6 = packData6.getElements()) != null && (products6 = elements6.getProducts()) != null && (c20618315fO6 = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products6)) != null) {
                        Pair[] pairArr3 = new Pair[3];
                        pairArr3[0] = TuplesKt.to("inflow_order", Integer.valueOf(iIntValue2));
                        C20619115fW respExtra4 = inFeedProductV27.getRespExtra();
                        pairArr3[1] = TuplesKt.to("inflow_page_number", respExtra4 != null ? respExtra4.LIZIZ() : null);
                        C20620015ff c20620015ffLIZ8 = c20618315fO6.LIZ();
                        pairArr3[2] = TuplesKt.to("product_id", c20620015ffLIZ8 != null ? c20620015ffLIZ8.LIZ() : null);
                        Map<String, ? extends Object> mapMutableMapOf3 = MapsKt__MapsKt.mutableMapOf(pairArr3);
                        C342290DNg.LIZ(view3, str3, mapMutableMapOf3);
                        c20617415fF4.LIZ("show_wish_button", mapMutableMapOf3);
                    }
                }
                if (C342250DNc.LIZ(this.b.getAbilityView().getAbilityComment()) && (c20617415fF3 = k2().d) != null) {
                    InFeedProductV2 inFeedProductV28 = this.g;
                    String str4 = this.v;
                    C15ZU view4 = this.b;
                    Intrinsics.checkNotNullParameter(view4, "view");
                    if (inFeedProductV28 != null && (packData5 = inFeedProductV28.getPackData()) != null && (elements5 = packData5.getElements()) != null && (products5 = elements5.getProducts()) != null && (c20618315fO5 = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products5)) != null) {
                        Pair[] pairArr4 = new Pair[3];
                        pairArr4[0] = TuplesKt.to("inflow_order", Integer.valueOf(iIntValue2));
                        C20619115fW respExtra5 = inFeedProductV28.getRespExtra();
                        pairArr4[1] = TuplesKt.to("inflow_page_number", respExtra5 != null ? respExtra5.LIZIZ() : null);
                        C20620015ff c20620015ffLIZ9 = c20618315fO5.LIZ();
                        pairArr4[2] = TuplesKt.to("product_id", c20620015ffLIZ9 != null ? c20620015ffLIZ9.LIZ() : null);
                        Map<String, ? extends Object> mapMutableMapOf4 = MapsKt__MapsKt.mutableMapOf(pairArr4);
                        C342290DNg.LIZ(view4, str4, mapMutableMapOf4);
                        c20617415fF3.LIZ("show_comment_entrance", mapMutableMapOf4);
                    }
                }
                if (C342250DNc.LIZ(this.b.getAbilityView().getAbilityBuyAndCart().getAbilityAddCart()) && (c20617415fF2 = k2().d) != null) {
                    InFeedProductV2 inFeedProductV29 = this.g;
                    String str5 = this.q;
                    C15ZU view5 = this.b;
                    Intrinsics.checkNotNullParameter(view5, "view");
                    if (inFeedProductV29 != null && (packData4 = inFeedProductV29.getPackData()) != null && (elements4 = packData4.getElements()) != null && (products4 = elements4.getProducts()) != null && (c20618315fO4 = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products4)) != null) {
                        Pair[] pairArr5 = new Pair[3];
                        pairArr5[0] = TuplesKt.to("inflow_order", Integer.valueOf(iIntValue2));
                        C20619115fW respExtra6 = inFeedProductV29.getRespExtra();
                        pairArr5[1] = TuplesKt.to("inflow_page_number", respExtra6 != null ? respExtra6.LIZIZ() : null);
                        C20620015ff c20620015ffLIZ10 = c20618315fO4.LIZ();
                        pairArr5[2] = TuplesKt.to("product_id", c20620015ffLIZ10 != null ? c20620015ffLIZ10.LIZ() : null);
                        Map<String, ? extends Object> mapMutableMapOf5 = MapsKt__MapsKt.mutableMapOf(pairArr5);
                        C342290DNg.LIZ(view5, str5, mapMutableMapOf5);
                        c20617415fF2.LIZ("show_add_to_cart", mapMutableMapOf5);
                    }
                }
                if (C342250DNc.LIZ(this.b.getAbilityView().getAbilityBuyAndCart().getAbilityBuy()) && (c20617415fF = k2().d) != null) {
                    InFeedProductV2 inFeedProductV210 = this.g;
                    String str6 = this.r;
                    C15ZU view6 = this.b;
                    Intrinsics.checkNotNullParameter(view6, "view");
                    if (inFeedProductV210 != null && (packData3 = inFeedProductV210.getPackData()) != null && (elements3 = packData3.getElements()) != null && (products3 = elements3.getProducts()) != null && (c20618315fO3 = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products3)) != null) {
                        Pair[] pairArr6 = new Pair[3];
                        pairArr6[0] = TuplesKt.to("inflow_order", Integer.valueOf(iIntValue2));
                        C20619115fW respExtra7 = inFeedProductV210.getRespExtra();
                        pairArr6[1] = TuplesKt.to("inflow_page_number", respExtra7 != null ? respExtra7.LIZIZ() : null);
                        C20620015ff c20620015ffLIZ11 = c20618315fO3.LIZ();
                        pairArr6[2] = TuplesKt.to("product_id", c20620015ffLIZ11 != null ? c20620015ffLIZ11.LIZ() : null);
                        Map<String, ? extends Object> mapMutableMapOf6 = MapsKt__MapsKt.mutableMapOf(pairArr6);
                        C342290DNg.LIZ(view6, str6, mapMutableMapOf6);
                        c20617415fF.LIZ("show_buy_button", mapMutableMapOf6);
                    }
                }
                if (!this.b.getInfoView().getRecReasonTagList().isEmpty()) {
                    ((ArrayList) this.o).addAll(this.b.getInfoView().getRecReasonTagList());
                }
                String titleProductTag = this.b.getInfoView().getMaskTitle().getTitleProductTag();
                if (titleProductTag != null) {
                    ((ArrayList) this.o).add(titleProductTag);
                }
                Iterator it = ((ArrayList) this.o).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    C20617415fF c20617415fF10 = k2().d;
                    if (c20617415fF10 != null) {
                        Integer numValueOf = Integer.valueOf(iIntValue2);
                        InFeedProductV2 inFeedProductV211 = this.g;
                        if (inFeedProductV211 != null && (packData2 = inFeedProductV211.getPackData()) != null && (elements2 = packData2.getElements()) != null && (products2 = elements2.getProducts()) != null && (c20618315fO2 = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products2)) != null) {
                            Pair<String, ? extends Object>[] pairArr7 = new Pair[6];
                            pairArr7[0] = TuplesKt.to("inflow_order", numValueOf);
                            C20619115fW respExtra8 = inFeedProductV211.getRespExtra();
                            pairArr7[1] = TuplesKt.to("inflow_page_number", respExtra8 != null ? respExtra8.LIZIZ() : null);
                            C20620015ff c20620015ffLIZ12 = c20618315fO2.LIZ();
                            pairArr7[2] = TuplesKt.to("product_id", c20620015ffLIZ12 != null ? c20620015ffLIZ12.LIZ() : null);
                            pairArr7[3] = TuplesKt.to("tag_show_scene", "guess_you_like");
                            pairArr7[4] = TuplesKt.to("tag_show_page_position", "guessyoulike_deep_feed_card");
                            pairArr7[5] = TuplesKt.to("product_tag", next != 0 ? next : "");
                            c20617415fF10.doEventAction("product_tag_show", pairArr7);
                        }
                    }
                }
                InFeedProductV2 inFeedProductV212 = this.g;
                if (inFeedProductV212 != null && (deepFeedProductRepository = k2().e) != null && (packData = inFeedProductV212.getPackData()) != null && (elements = packData.getElements()) != null && (products = elements.getProducts()) != null && (c20618315fO = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products)) != null && (c20620015ffLIZ = c20618315fO.LIZ()) != null && (strLIZ = c20620015ffLIZ.LIZ()) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("2_");
                    sb.append(strLIZ);
                    String strRelease = StringBuilderCache.release(sb);
                    if (strRelease != null) {
                        deepFeedProductRepository.b.appendFilters(strRelease);
                    }
                }
                final C20617415fF c20617415fF11 = k2().d;
                if (c20617415fF11 != null) {
                    final InFeedProductV2 inFeedProductV213 = this.g;
                    final String str7 = this.p;
                    final C15ZU view7 = this.b;
                    final List<String> list2 = this.o;
                    Intrinsics.checkNotNullParameter(view7, "view");
                    BstItemBuilder bstItemBuilder = new BstItemBuilder(view7);
                    bstItemBuilder.setBtm(str7 != null ? str7 : "");
                    bstItemBuilder.setEvent("show_product");
                    bstItemBuilder.setUniqueKey(inFeedProductV213);
                    bstItemBuilder.setReporter(new IBstReporter() { // from class: X.15f2
                        @Override // com.bytedance.android.bst.api.IBstReporter
                        public final void report(String eventName, Map<Object, ? extends Object> params) {
                            Intrinsics.checkNotNullParameter(eventName, "eventName");
                            Intrinsics.checkNotNullParameter(params, "params");
                            C20617415fF c20617415fF12 = c20617415fF11;
                            int i2 = iIntValue2;
                            InFeedProductV2 inFeedProductV214 = inFeedProductV213;
                            List<String> list3 = list2;
                            c20617415fF12.getClass();
                            Map<String, ? extends Object> mapLIZIZ = C20617415fF.LIZIZ(i2, inFeedProductV214, list3);
                            ArrayList arrayList2 = new ArrayList(params.size());
                            for (Map.Entry<Object, ? extends Object> entry : params.entrySet()) {
                                arrayList2.add(TuplesKt.to(entry.getKey().toString(), entry.getValue()));
                            }
                            MapsKt__MapsKt.putAll(mapLIZIZ, arrayList2);
                            C20617415fF c20617415fF13 = c20617415fF11;
                            C342290DNg.LIZ(view7, str7, mapLIZIZ);
                            c20617415fF13.LIZ(eventName, mapLIZIZ);
                        }
                    });
                    BstItem bstItemBuild = bstItemBuilder.build();
                    if (bstItemBuild != null) {
                        BstSDK.INSTANCE.autoShowTrack(bstItemBuild);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (!this.b.getHeaderView().LIZIZ()) {
            final DeepFeedProductHeaderView headerView3 = this.b.getHeaderView();
            headerView3.k = 0;
            headerView3.a.scrollToPosition(0);
            TimonTransmit.android_view_View_post(headerView3, new Runnable() { // from class: X.15fv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    headerView3.LIZJ(0, z2);
                }
            });
        }
        DeepFeedProductBannerIndicatorAnimator deepFeedProductBannerIndicatorAnimator = this.b.getHeaderView().e;
        deepFeedProductBannerIndicatorAnimator.LIZ().removeAllUpdateListeners();
        deepFeedProductBannerIndicatorAnimator.LIZ().removeAllListeners();
        deepFeedProductBannerIndicatorAnimator.LIZ().cancel();
        InFeedProductV2 inFeedProductV214 = this.g;
        if (inFeedProductV214 != null) {
            C20620215fh c20620215fh2 = this.c.get(inFeedProductV214);
            if (c20620215fh2 != null) {
                c20620215fh2.LIZIZ = false;
            }
            this.b.getHeaderView().setIgnoreAnimCall(false);
            C15W6 bannerAdapter = this.b.getHeaderView().getBannerAdapter();
            if (bannerAdapter != null) {
                bannerAdapter.n = false;
            }
            this.b.getHeaderView().getOverScrollSnapHelper().LIZJ = false;
        }
        if (this.b.getHeaderView().LIZIZ()) {
            this.b.getHeaderView().LJI();
        }
        this.b.getHeaderView().q.setVisibility(8);
        C15W6 bannerAdapter2 = this.b.getHeaderView().getBannerAdapter();
        if (bannerAdapter2 != null) {
            RecyclerView.ViewHolder viewHolder = bannerAdapter2.d;
            if (!(viewHolder instanceof C15WB) || (c15wb = (C15WB) viewHolder) == null) {
                return;
            }
            c15wb.h2();
        }
    }

    public static void i2(DeepFeedProductVH deepFeedProductVH, View view) throws JSONException {
        InFeedProductPackData packData;
        InFeedProductPackDataElements elements;
        List<C20618315fO> products;
        C20618315fO c20618315fO;
        String strLIZ;
        C20617515fG c20617515fGLIZLLL;
        List<InFeedUrlModel> listLIZIZ;
        InFeedUrlModel inFeedUrlModel;
        Integer urlType;
        List<C15ZL> listLIZJ;
        C15ZL c15zl;
        List<C15ZL> listLIZJ2;
        C20617515fG c20617515fGLIZIZ;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        InFeedProductPackData packData2;
        InFeedProductPackDataElements elements2;
        List<C20618315fO> products2;
        C20618315fO c20618315fO2;
        C20620015ff c20620015ffLIZ;
        InFeedProductPackData packData3;
        InFeedProductPackDataElements elements3;
        List<C20618315fO> products3;
        C20618315fO c20618315fO3;
        C20621915fy c20621915fyLIZIZ;
        List<C20620415fj> listLIZ;
        C20620415fj c20620415fj;
        String strLIZ2;
        String string;
        JSONObject jSONObjectOrNull;
        InFeedProductPackData packData4;
        InFeedProductPackDataElements elements4;
        List<C20618315fO> products4;
        C20618315fO c20618315fO4;
        InFeedProductPackData packData5;
        InFeedProductPackDataElements elements5;
        List<C20618315fO> products5;
        C20618315fO c20618315fO5;
        String strLIZ3;
        C20617515fG c20617515fGLIZLLL2;
        List<InFeedUrlModel> listLIZIZ2;
        InFeedUrlModel inFeedUrlModel2;
        Integer urlType2;
        List<C15ZL> listLIZJ3;
        C15ZL c15zl2;
        List<C15ZL> listLIZJ4;
        C20617515fG c20617515fGLIZIZ2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        InFeedProductPackData packData6;
        InFeedProductPackDataElements elements6;
        List<C20618315fO> products6;
        C20618315fO c20618315fO6;
        C20620015ff c20620015ffLIZ2;
        InFeedProductPackData packData7;
        InFeedProductPackDataElements elements7;
        List<C20618315fO> products7;
        C20618315fO c20618315fO7;
        C20620815fn c20620815fnLIZJ;
        C20620415fj c20620415fjLIZ;
        String strLIZ4;
        String string2;
        JSONObject jSONObjectOrNull2;
        InFeedProductPackData packData8;
        InFeedProductPackDataElements elements8;
        List<C20618315fO> products8;
        C20618315fO c20618315fO8;
        InFeedProductPackData packData9;
        InFeedProductPackDataElements elements9;
        List<C20618315fO> products9;
        C20618315fO c20618315fO9;
        InFeedProductPackData packData10;
        InFeedProductPackDataElements elements10;
        List<C20618315fO> products10;
        C20618315fO c20618315fO10;
        C20620915fo c20620915foLJFF;
        C20620415fj c20620415fjLIZ2;
        String strLIZ5;
        InFeedProductPackData packData11;
        InFeedProductPackDataElements elements11;
        List<C20618315fO> products11;
        C20618315fO c20618315fO11;
        List<C20620515fk> listLIZ2;
        C20620515fk c20620515fk;
        C20622315g2 c20622315g2LIZJ;
        C20620715fm c20620715fmLIZ;
        List<C20620515fk> listLIZ3;
        C20620515fk c20620515fk2;
        C20622315g2 c20622315g2LIZJ2;
        C20620715fm c20620715fmLIZ2;
        List<C20620515fk> listLIZ4;
        C20620515fk c20620515fk3;
        C20622315g2 c20622315g2LIZJ3;
        C20620715fm c20620715fmLIZ3;
        List<C20620515fk> listLIZ5;
        C20620515fk c20620515fk4;
        InFeedProductPackData packData12;
        InFeedProductPackDataElements elements12;
        List<C20618315fO> products12;
        C20618315fO c20618315fO12;
        C964090b5Q c964090b5QLJIILIIL;
        List<C20620515fk> listLIZ6;
        C20620515fk c20620515fk5;
        String strLIZIZ;
        InFeedProductPackData packData13;
        InFeedProductPackDataElements elements13;
        List<C20618315fO> products13;
        C20618315fO c20618315fO13;
        InFeedProductPackData packData14;
        InFeedProductPackDataElements elements14;
        List<C20618315fO> products14;
        C20618315fO c20618315fO14;
        C20619815fd c20619815fdLJIILL;
        C20619615fb c20619615fbLIZ;
        String strLIZIZ2;
        String prevPage;
        InFeedProductPackData packData15;
        InFeedProductPackDataElements elements15;
        List<C20618315fO> products15;
        C20618315fO c20618315fO15;
        C20620015ff c20620015ffLIZ3;
        int adapterPosition = deepFeedProductVH.getAdapterPosition();
        InterfaceC20615715ey interfaceC20615715ey = deepFeedProductVH.e;
        if ((interfaceC20615715ey == null || !interfaceC20615715ey.onClick(adapterPosition)) && 0 == 0) {
            if (Intrinsics.areEqual(view, deepFeedProductVH.b.getHeaderView().getMuteIcon())) {
                deepFeedProductVH.b.getHeaderView().setMute(false);
                deepFeedProductVH.b.getHeaderView().LIZ(false);
                C437740GzJ.LIZIZ = false;
            } else if (Intrinsics.areEqual(view, deepFeedProductVH.b.getHeaderView().getUnmuteIcon())) {
                deepFeedProductVH.b.getHeaderView().setMute(true);
                deepFeedProductVH.b.getHeaderView().LIZ(true);
                C437740GzJ.LIZIZ = true;
            } else if (Intrinsics.areEqual(view, deepFeedProductVH.b.getHeaderView().getShopContainer())) {
                DeepFeedProductViewModel deepFeedProductViewModelK2 = deepFeedProductVH.k2();
                InFeedProductV2 inFeedProductV2 = deepFeedProductVH.g;
                String str = deepFeedProductVH.s;
                C15ZU view2 = deepFeedProductVH.b;
                List<String> productTagsList = deepFeedProductVH.o;
                deepFeedProductViewModelK2.getClass();
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(productTagsList, "productTagsList");
                Integer numAl1 = deepFeedProductViewModelK2.al1(inFeedProductV2);
                if (numAl1 != null) {
                    int iIntValue = numAl1.intValue();
                    String strLJII = C342290DNg.LJII(view2, null, str);
                    DeepFeedProductActionHelper deepFeedProductActionHelper = deepFeedProductViewModelK2.c;
                    if (deepFeedProductActionHelper != null) {
                        DeepFeedQueryParam deepFeedQueryParam = deepFeedProductViewModelK2.b;
                        if (inFeedProductV2 != null && (packData14 = inFeedProductV2.getPackData()) != null && (elements14 = packData14.getElements()) != null && (products14 = elements14.getProducts()) != null && (c20618315fO14 = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products14)) != null && (c20619815fdLJIILL = c20618315fO14.LJIILL()) != null && (c20619615fbLIZ = c20619815fdLJIILL.LIZ()) != null && (strLIZIZ2 = c20619615fbLIZ.LIZIZ()) != null && strLIZIZ2.length() != 0) {
                            ECUrlBuilderV3 eCUrlBuilderV3 = new ECUrlBuilderV3(strLIZIZ2);
                            if (deepFeedQueryParam == null || (prevPage = deepFeedQueryParam.getPrevPage()) == null) {
                                prevPage = "";
                            }
                            eCUrlBuilderV3.addToughParam("store_source_page", prevPage);
                            eCUrlBuilderV3.addToughParam("store_source_method", "guess_you_like");
                            eCUrlBuilderV3.addToughParam("entrance_location", "product_inflow_down");
                            C20620015ff c20620015ffLIZ4 = c20618315fO14.LIZ();
                            eCUrlBuilderV3.addWeakParam("source_product_id", c20620015ffLIZ4 != null ? c20620015ffLIZ4.LIZ() : null);
                            C342290DNg.LIZLLL(eCUrlBuilderV3, strLJII);
                            ECRouterService.INSTANCE.openSchema(deepFeedProductActionHelper.b, eCUrlBuilderV3.build());
                        }
                    }
                    C20617415fF c20617415fF = deepFeedProductViewModelK2.d;
                    if (c20617415fF != null && inFeedProductV2 != null && (packData13 = inFeedProductV2.getPackData()) != null && (elements13 = packData13.getElements()) != null && (products13 = elements13.getProducts()) != null && (c20618315fO13 = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products13)) != null) {
                        Pair[] pairArr = new Pair[3];
                        pairArr[0] = TuplesKt.to("inflow_order", Integer.valueOf(iIntValue));
                        C20620015ff c20620015ffLIZ5 = c20618315fO13.LIZ();
                        pairArr[1] = TuplesKt.to("product_id", c20620015ffLIZ5 != null ? c20620015ffLIZ5.LIZ() : null);
                        C20619115fW respExtra = inFeedProductV2.getRespExtra();
                        pairArr[2] = TuplesKt.to("inflow_page_number", respExtra != null ? respExtra.LIZIZ() : null);
                        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                        C342290DNg.LIZ(view2, str, mapMutableMapOf);
                        c20617415fF.LIZ("click_store_entrance", mapMutableMapOf);
                    }
                    C20617415fF c20617415fF2 = deepFeedProductViewModelK2.d;
                    if (c20617415fF2 != null) {
                        c20617415fF2.LIZJ(iIntValue, inFeedProductV2, "进店", str, view2, productTagsList);
                    }
                }
            } else if (Intrinsics.areEqual(view, deepFeedProductVH.b.getHeaderView().getSearchContainer())) {
                DeepFeedProductViewModel deepFeedProductViewModelK22 = deepFeedProductVH.k2();
                InFeedProductV2 inFeedProductV22 = deepFeedProductVH.g;
                String str2 = deepFeedProductVH.f7106t;
                C15ZU view3 = deepFeedProductVH.b;
                List<String> productTagsList2 = deepFeedProductVH.o;
                deepFeedProductViewModelK22.getClass();
                Intrinsics.checkNotNullParameter(view3, "view");
                Intrinsics.checkNotNullParameter(productTagsList2, "productTagsList");
                Integer numAl12 = deepFeedProductViewModelK22.al1(inFeedProductV22);
                if (numAl12 != null) {
                    int iIntValue2 = numAl12.intValue();
                    String strLJII2 = C342290DNg.LJII(view3, null, str2);
                    DeepFeedProductActionHelper deepFeedProductActionHelper2 = deepFeedProductViewModelK22.c;
                    if (deepFeedProductActionHelper2 != null && inFeedProductV22 != null && (packData12 = inFeedProductV22.getPackData()) != null && (elements12 = packData12.getElements()) != null && (products12 = elements12.getProducts()) != null && (c20618315fO12 = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products12)) != null && (c964090b5QLJIILIIL = c20618315fO12.LJIILIIL()) != null && (listLIZ6 = c964090b5QLJIILIIL.LIZ()) != null && (c20620515fk5 = (C20620515fk) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ6)) != null && (strLIZIZ = c20620515fk5.LIZIZ()) != null && strLIZIZ.length() != 0) {
                        ECUrlBuilderV3 eCUrlBuilderV32 = new ECUrlBuilderV3(strLIZIZ);
                        C342290DNg.LIZLLL(eCUrlBuilderV32, strLJII2);
                        ECRouterService.INSTANCE.openSchema(deepFeedProductActionHelper2.b, eCUrlBuilderV32.build());
                    }
                    C20617415fF c20617415fF3 = deepFeedProductViewModelK22.d;
                    if (c20617415fF3 != null) {
                        DeepFeedQueryParam deepFeedQueryParam2 = deepFeedProductViewModelK22.b;
                        if (inFeedProductV22 != null && (packData11 = inFeedProductV22.getPackData()) != null && (elements11 = packData11.getElements()) != null && (products11 = elements11.getProducts()) != null && (c20618315fO11 = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products11)) != null) {
                            Pair[] pairArr2 = new Pair[15];
                            pairArr2[0] = TuplesKt.to("inflow_order", Integer.valueOf(iIntValue2));
                            C20619115fW respExtra2 = inFeedProductV22.getRespExtra();
                            pairArr2[1] = TuplesKt.to("inflow_page_number", respExtra2 != null ? respExtra2.LIZIZ() : null);
                            C20620015ff c20620015ffLIZ6 = c20618315fO11.LIZ();
                            pairArr2[2] = TuplesKt.to("product_id", c20620015ffLIZ6 != null ? c20620015ffLIZ6.LIZ() : null);
                            pairArr2[3] = TuplesKt.to("related_product_id", deepFeedQueryParam2 != null ? deepFeedQueryParam2.getFirstCardProductId() : null);
                            C20621115fq custom = inFeedProductV22.getCustom();
                            pairArr2[4] = TuplesKt.to("recommend_info", custom != null ? custom.LIZ() : null);
                            C20619115fW respExtra3 = inFeedProductV22.getRespExtra();
                            pairArr2[5] = TuplesKt.to("request_id", respExtra3 != null ? respExtra3.LJ() : null);
                            pairArr2[6] = TuplesKt.to("enter_from", "search_order_center");
                            pairArr2[7] = TuplesKt.to("words_source", "guess_search");
                            C964090b5Q c964090b5QLJIILIIL2 = c20618315fO11.LJIILIIL();
                            pairArr2[8] = TuplesKt.to("words_content", (c964090b5QLJIILIIL2 == null || (listLIZ5 = c964090b5QLJIILIIL2.LIZ()) == null || (c20620515fk4 = (C20620515fk) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ5)) == null) ? null : c20620515fk4.LIZ());
                            C20620015ff c20620015ffLIZ7 = c20618315fO11.LIZ();
                            pairArr2[9] = TuplesKt.to("from_gid", c20620015ffLIZ7 != null ? c20620015ffLIZ7.LIZ() : null);
                            C20620015ff c20620015ffLIZ8 = c20618315fO11.LIZ();
                            pairArr2[10] = TuplesKt.to("enter_group_id", c20620015ffLIZ8 != null ? c20620015ffLIZ8.LIZ() : null);
                            C964090b5Q c964090b5QLJIILIIL3 = c20618315fO11.LJIILIIL();
                            pairArr2[11] = TuplesKt.to("group_id", (c964090b5QLJIILIIL3 == null || (listLIZ4 = c964090b5QLJIILIIL3.LIZ()) == null || (c20620515fk3 = (C20620515fk) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ4)) == null || (c20622315g2LIZJ3 = c20620515fk3.LIZJ()) == null || (c20620715fmLIZ3 = c20622315g2LIZJ3.LIZ()) == null) ? null : c20620715fmLIZ3.LIZ());
                            C964090b5Q c964090b5QLJIILIIL4 = c20618315fO11.LJIILIIL();
                            pairArr2[12] = TuplesKt.to("impr_id", (c964090b5QLJIILIIL4 == null || (listLIZ3 = c964090b5QLJIILIIL4.LIZ()) == null || (c20620515fk2 = (C20620515fk) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ3)) == null || (c20622315g2LIZJ2 = c20620515fk2.LIZJ()) == null || (c20620715fmLIZ2 = c20622315g2LIZJ2.LIZ()) == null) ? null : c20620715fmLIZ2.LIZIZ());
                            C964090b5Q c964090b5QLJIILIIL5 = c20618315fO11.LJIILIIL();
                            pairArr2[13] = TuplesKt.to(MiPushCommandMessage.KEY_REASON, (c964090b5QLJIILIIL5 == null || (listLIZ2 = c964090b5QLJIILIIL5.LIZ()) == null || (c20620515fk = (C20620515fk) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ2)) == null || (c20622315g2LIZJ = c20620515fk.LIZJ()) == null || (c20620715fmLIZ = c20622315g2LIZJ.LIZ()) == null) ? null : c20620715fmLIZ.LIZJ());
                            pairArr2[14] = TuplesKt.to("rank", Integer.valueOf(iIntValue2));
                            Map<String, ? extends Object> mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(pairArr2);
                            C342290DNg.LIZ(view3, str2, mapMutableMapOf2);
                            c20617415fF3.LIZ("trending_words_click", mapMutableMapOf2);
                        }
                    }
                    C20617415fF c20617415fF4 = deepFeedProductViewModelK22.d;
                    if (c20617415fF4 != null) {
                        c20617415fF4.LIZJ(iIntValue2, inFeedProductV22, "猜搜", str2, view3, productTagsList2);
                    }
                }
            } else if (Intrinsics.areEqual(view, deepFeedProductVH.b.getInfoView().getDisplayImage())) {
                deepFeedProductVH.k2().Zk1(deepFeedProductVH.g, "缩略图", deepFeedProductVH.p, deepFeedProductVH.b, deepFeedProductVH.o);
            } else if (Intrinsics.areEqual(view, deepFeedProductVH.b.getInfoView().getMaskTitle())) {
                deepFeedProductVH.k2().Zk1(deepFeedProductVH.g, "标题", deepFeedProductVH.p, deepFeedProductVH.b, deepFeedProductVH.o);
            } else if (Intrinsics.areEqual(view, deepFeedProductVH.b.getInfoView().getExtraView())) {
                deepFeedProductVH.k2().Zk1(deepFeedProductVH.g, "价格", deepFeedProductVH.p, deepFeedProductVH.b, deepFeedProductVH.o);
            } else if (Intrinsics.areEqual(view, deepFeedProductVH.b.getAbilityView().getAbilityComment())) {
                DeepFeedProductViewModel deepFeedProductViewModelK23 = deepFeedProductVH.k2();
                InFeedProductV2 inFeedProductV23 = deepFeedProductVH.g;
                String str3 = deepFeedProductVH.v;
                C15ZU view4 = deepFeedProductVH.b;
                List<String> productTagsList3 = deepFeedProductVH.o;
                deepFeedProductViewModelK23.getClass();
                Intrinsics.checkNotNullParameter(view4, "view");
                Intrinsics.checkNotNullParameter(productTagsList3, "productTagsList");
                Integer numAl13 = deepFeedProductViewModelK23.al1(inFeedProductV23);
                if (numAl13 != null) {
                    int iIntValue3 = numAl13.intValue();
                    String strLJII3 = C342290DNg.LJII(view4, null, str3);
                    DeepFeedProductActionHelper deepFeedProductActionHelper3 = deepFeedProductViewModelK23.c;
                    if (deepFeedProductActionHelper3 != null && inFeedProductV23 != null && (packData10 = inFeedProductV23.getPackData()) != null && (elements10 = packData10.getElements()) != null && (products10 = elements10.getProducts()) != null && (c20618315fO10 = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products10)) != null && (c20620915foLJFF = c20618315fO10.LJFF()) != null && (c20620415fjLIZ2 = c20620915foLJFF.LIZ()) != null && (strLIZ5 = c20620415fjLIZ2.LIZ()) != null && strLIZ5.length() != 0) {
                        ECUrlBuilderV3 eCUrlBuilderV33 = new ECUrlBuilderV3(strLIZ5);
                        C342290DNg.LIZLLL(eCUrlBuilderV33, strLJII3);
                        ECRouterService.INSTANCE.openSchema(deepFeedProductActionHelper3.b, eCUrlBuilderV33.build());
                    }
                    C20617415fF c20617415fF5 = deepFeedProductViewModelK23.d;
                    if (c20617415fF5 != null && inFeedProductV23 != null && (packData9 = inFeedProductV23.getPackData()) != null && (elements9 = packData9.getElements()) != null && (products9 = elements9.getProducts()) != null && (c20618315fO9 = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products9)) != null) {
                        Pair[] pairArr3 = new Pair[3];
                        pairArr3[0] = TuplesKt.to("inflow_order", Integer.valueOf(iIntValue3));
                        C20619115fW respExtra4 = inFeedProductV23.getRespExtra();
                        pairArr3[1] = TuplesKt.to("inflow_page_number", respExtra4 != null ? respExtra4.LIZIZ() : null);
                        C20620015ff c20620015ffLIZ9 = c20618315fO9.LIZ();
                        pairArr3[2] = TuplesKt.to("product_id", c20620015ffLIZ9 != null ? c20620015ffLIZ9.LIZ() : null);
                        Map<String, ? extends Object> mapMutableMapOf3 = MapsKt__MapsKt.mutableMapOf(pairArr3);
                        C342290DNg.LIZ(view4, str3, mapMutableMapOf3);
                        c20617415fF5.LIZ("click_comment_entrance", mapMutableMapOf3);
                    }
                    C20617415fF c20617415fF6 = deepFeedProductViewModelK23.d;
                    if (c20617415fF6 != null) {
                        c20617415fF6.LIZJ(iIntValue3, inFeedProductV23, "评价", str3, view4, productTagsList3);
                    }
                }
            } else if (Intrinsics.areEqual(view, deepFeedProductVH.b.getAbilityView().getAbilityCollect())) {
                deepFeedProductVH.k2().Yk1(deepFeedProductVH.g, deepFeedProductVH.u, deepFeedProductVH.b, deepFeedProductVH.o, new ALambdaS926S0100000_42(deepFeedProductVH, 89));
            } else {
                String str4 = "11_pic";
                if (Intrinsics.areEqual(view, deepFeedProductVH.b.getAbilityView().getAbilityBuyAndCart().getAbilityAddCart())) {
                    DeepFeedProductViewModel deepFeedProductViewModelK24 = deepFeedProductVH.k2();
                    InFeedProductV2 inFeedProductV24 = deepFeedProductVH.g;
                    ProductTextView view5 = deepFeedProductVH.b.getAbilityView().getAbilityBuyAndCart().getAbilityAddCart();
                    JSONArray jSONArray = deepFeedProductVH.f7105m;
                    Long l = deepFeedProductVH.n;
                    String str5 = deepFeedProductVH.q;
                    List<String> productTagsList4 = deepFeedProductVH.o;
                    deepFeedProductViewModelK24.getClass();
                    Intrinsics.checkNotNullParameter(view5, "view");
                    Intrinsics.checkNotNullParameter(productTagsList4, "productTagsList");
                    Integer numAl14 = deepFeedProductViewModelK24.al1(inFeedProductV24);
                    if (numAl14 != null) {
                        int iIntValue4 = numAl14.intValue();
                        Map<String, Object> mapLJIJI = (inFeedProductV24 == null || (packData8 = inFeedProductV24.getPackData()) == null || (elements8 = packData8.getElements()) == null || (products8 = elements8.getProducts()) == null || (c20618315fO8 = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products8)) == null) ? null : c20618315fO8.LJIJI();
                        BcmParams bcmParams = new BcmParams();
                        bcmParams.put("bst_group_type", "product");
                        C338990DAo.LIZ(bcmParams, (mapLJIJI == null || (string2 = mapLJIJI.toString()) == null || (jSONObjectOrNull2 = ECHybridGsonUtilKt.toJSONObjectOrNull(string2)) == null) ? null : jSONObjectOrNull2.optString("standard_chain_param"));
                        String strLJII4 = C342290DNg.LJII(view5, bcmParams, str5);
                        DeepFeedProductActionHelper deepFeedProductActionHelper4 = deepFeedProductViewModelK24.c;
                        if (deepFeedProductActionHelper4 != null) {
                            DeepFeedQueryParam deepFeedQueryParam3 = deepFeedProductViewModelK24.b;
                            if (inFeedProductV24 != null && (packData7 = inFeedProductV24.getPackData()) != null && (elements7 = packData7.getElements()) != null && (products7 = elements7.getProducts()) != null && (c20618315fO7 = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products7)) != null && (c20620815fnLIZJ = c20618315fO7.LIZJ()) != null && (c20620415fjLIZ = c20620815fnLIZJ.LIZ()) != null && (strLIZ4 = c20620415fjLIZ.LIZ()) != null && strLIZ4.length() != 0) {
                                ECRouterService.INSTANCE.openSchema(deepFeedProductActionHelper4.b, deepFeedProductActionHelper4.LJFF(inFeedProductV24, deepFeedQueryParam3, iIntValue4, strLIZ4, jSONArray, l, strLJII4, true));
                            }
                        }
                        JSONObject jSONObjectLIZ = C342090DMm.LIZ(view5, (inFeedProductV24 == null || (packData6 = inFeedProductV24.getPackData()) == null || (elements6 = packData6.getElements()) == null || (products6 = elements6.getProducts()) == null || (c20618315fO6 = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products6)) == null || (c20620015ffLIZ2 = c20618315fO6.LIZ()) == null) ? null : c20620015ffLIZ2.LIZIZ());
                        C20617415fF c20617415fF7 = deepFeedProductViewModelK24.d;
                        if (c20617415fF7 != null && inFeedProductV24 != null && (packData5 = inFeedProductV24.getPackData()) != null && (elements5 = packData5.getElements()) != null && (products5 = elements5.getProducts()) != null && (c20618315fO5 = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products5)) != null) {
                            Pair[] pairArr4 = new Pair[13];
                            pairArr4[0] = TuplesKt.to("inflow_order", Integer.valueOf(iIntValue4));
                            C20619115fW respExtra5 = inFeedProductV24.getRespExtra();
                            pairArr4[1] = TuplesKt.to("inflow_page_number", respExtra5 != null ? respExtra5.LIZIZ() : null);
                            C20620015ff c20620015ffLIZ10 = c20618315fO5.LIZ();
                            pairArr4[2] = TuplesKt.to("product_id", c20620015ffLIZ10 != null ? c20620015ffLIZ10.LIZ() : null);
                            C20621115fq custom2 = inFeedProductV24.getCustom();
                            pairArr4[3] = TuplesKt.to("recommend_info", custom2 != null ? custom2.LIZ() : null);
                            C20619115fW respExtra6 = inFeedProductV24.getRespExtra();
                            pairArr4[4] = TuplesKt.to("request_id", respExtra6 != null ? respExtra6.LJ() : null);
                            C20619715fc c20619715fcLJIIJ = c20618315fO5.LJIIJ();
                            pairArr4[5] = TuplesKt.to("price_info", (c20619715fcLJIIJ == null || (jSONObject4 = ECHybridGsonUtilKt.toJSONObject(c20619715fcLJIIJ)) == null) ? null : GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4));
                            C20617615fH c20617615fHLJIIJJI = c20618315fO5.LJIIJJI();
                            pairArr4[6] = TuplesKt.to("rec_reasons", (c20617615fHLJIIJJI == null || (jSONObject3 = ECHybridGsonUtilKt.toJSONObject(c20617615fHLJIIJJI)) == null) ? null : GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
                            C20619715fc c20619715fcLJIIJ2 = c20618315fO5.LJIIJ();
                            if (c20619715fcLJIIJ2 == null || (c20617515fGLIZIZ2 = c20619715fcLJIIJ2.LIZIZ()) == null || (strLIZ3 = c20617515fGLIZIZ2.LIZ()) == null) {
                                C20619715fc c20619715fcLJIIJ3 = c20618315fO5.LJIIJ();
                                strLIZ3 = (c20619715fcLJIIJ3 == null || (c20617515fGLIZLLL2 = c20619715fcLJIIJ3.LIZLLL()) == null) ? null : c20617515fGLIZLLL2.LIZ();
                            }
                            pairArr4[7] = TuplesKt.to("price_type", strLIZ3);
                            C20618815fT c20618815fTLJI = c20618315fO5.LJI();
                            if (c20618815fTLJI == null || (listLIZJ4 = c20618815fTLJI.LIZJ()) == null || listLIZJ4.isEmpty()) {
                                C20618815fT c20618815fTLJI2 = c20618315fO5.LJI();
                                if (c20618815fTLJI2 != null && (listLIZIZ2 = c20618815fTLJI2.LIZIZ()) != null && (inFeedUrlModel2 = (InFeedUrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ2)) != null && (urlType2 = inFeedUrlModel2.getUrlType()) != null && urlType2.intValue() == 2) {
                                    str4 = "34_long_pic";
                                }
                            } else {
                                str4 = UGCMonitor.TYPE_VIDEO;
                            }
                            pairArr4[8] = TuplesKt.to("main_pic_type", str4);
                            C20618815fT c20618815fTLJI3 = c20618315fO5.LJI();
                            pairArr4[9] = TuplesKt.to("video_id", (c20618815fTLJI3 == null || (listLIZJ3 = c20618815fTLJI3.LIZJ()) == null || (c15zl2 = (C15ZL) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZJ3)) == null) ? null : c15zl2.LIZLLL());
                            pairArr4[10] = TuplesKt.to("entrance_info", jSONObjectLIZ);
                            pairArr4[11] = TuplesKt.to("source_method", "guess_you_like");
                            pairArr4[12] = TuplesKt.to("is_live_product", 0);
                            Map<String, ? extends Object> mapMutableMapOf4 = MapsKt__MapsKt.mutableMapOf(pairArr4);
                            C342290DNg.LIZ(view5, str5, mapMutableMapOf4);
                            c20617415fF7.LIZ("click_add_to_cart", mapMutableMapOf4);
                        }
                        C20617415fF c20617415fF8 = deepFeedProductViewModelK24.d;
                        if (c20617415fF8 != null) {
                            c20617415fF8.LIZJ(iIntValue4, inFeedProductV24, "加购", str5, view5, productTagsList4);
                        }
                    }
                } else if (Intrinsics.areEqual(view, deepFeedProductVH.b.getAbilityView().getAbilityBuyAndCart().getAbilityBuy())) {
                    DeepFeedProductViewModel deepFeedProductViewModelK25 = deepFeedProductVH.k2();
                    InFeedProductV2 inFeedProductV25 = deepFeedProductVH.g;
                    JSONArray jSONArray2 = deepFeedProductVH.f7105m;
                    Long l2 = deepFeedProductVH.n;
                    String str6 = deepFeedProductVH.r;
                    C15ZU view6 = deepFeedProductVH.b;
                    List<String> productTagsList5 = deepFeedProductVH.o;
                    deepFeedProductViewModelK25.getClass();
                    Intrinsics.checkNotNullParameter(view6, "view");
                    Intrinsics.checkNotNullParameter(productTagsList5, "productTagsList");
                    Integer numAl15 = deepFeedProductViewModelK25.al1(inFeedProductV25);
                    if (numAl15 != null) {
                        int iIntValue5 = numAl15.intValue();
                        Map<String, Object> mapLJIJI2 = (inFeedProductV25 == null || (packData4 = inFeedProductV25.getPackData()) == null || (elements4 = packData4.getElements()) == null || (products4 = elements4.getProducts()) == null || (c20618315fO4 = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products4)) == null) ? null : c20618315fO4.LJIJI();
                        BcmParams bcmParams2 = new BcmParams();
                        bcmParams2.put("bst_group_type", "product");
                        C338990DAo.LIZ(bcmParams2, (mapLJIJI2 == null || (string = mapLJIJI2.toString()) == null || (jSONObjectOrNull = ECHybridGsonUtilKt.toJSONObjectOrNull(string)) == null) ? null : jSONObjectOrNull.optString("standard_chain_param"));
                        String strLJII5 = C342290DNg.LJII(view6, bcmParams2, str6);
                        DeepFeedProductActionHelper deepFeedProductActionHelper5 = deepFeedProductViewModelK25.c;
                        if (deepFeedProductActionHelper5 != null) {
                            DeepFeedQueryParam deepFeedQueryParam4 = deepFeedProductViewModelK25.b;
                            if (inFeedProductV25 != null && (packData3 = inFeedProductV25.getPackData()) != null && (elements3 = packData3.getElements()) != null && (products3 = elements3.getProducts()) != null && (c20618315fO3 = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products3)) != null && (c20621915fyLIZIZ = c20618315fO3.LIZIZ()) != null && (listLIZ = c20621915fyLIZIZ.LIZ()) != null && (c20620415fj = (C20620415fj) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) != null && (strLIZ2 = c20620415fj.LIZ()) != null && strLIZ2.length() != 0) {
                                ECRouterService.INSTANCE.openSchema(deepFeedProductActionHelper5.b, deepFeedProductActionHelper5.LJFF(inFeedProductV25, deepFeedQueryParam4, iIntValue5, strLIZ2, jSONArray2, l2, strLJII5, false));
                            }
                        }
                        JSONObject jSONObjectLIZ2 = C342090DMm.LIZ(view6, (inFeedProductV25 == null || (packData2 = inFeedProductV25.getPackData()) == null || (elements2 = packData2.getElements()) == null || (products2 = elements2.getProducts()) == null || (c20618315fO2 = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products2)) == null || (c20620015ffLIZ = c20618315fO2.LIZ()) == null) ? null : c20620015ffLIZ.LIZIZ());
                        C20617415fF c20617415fF9 = deepFeedProductViewModelK25.d;
                        if (c20617415fF9 != null && inFeedProductV25 != null && (packData = inFeedProductV25.getPackData()) != null && (elements = packData.getElements()) != null && (products = elements.getProducts()) != null && (c20618315fO = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products)) != null) {
                            Pair[] pairArr5 = new Pair[13];
                            pairArr5[0] = TuplesKt.to("inflow_order", Integer.valueOf(iIntValue5));
                            C20619115fW respExtra7 = inFeedProductV25.getRespExtra();
                            pairArr5[1] = TuplesKt.to("inflow_page_number", respExtra7 != null ? respExtra7.LIZIZ() : null);
                            C20620015ff c20620015ffLIZ11 = c20618315fO.LIZ();
                            pairArr5[2] = TuplesKt.to("product_id", c20620015ffLIZ11 != null ? c20620015ffLIZ11.LIZ() : null);
                            C20621115fq custom3 = inFeedProductV25.getCustom();
                            pairArr5[3] = TuplesKt.to("recommend_info", custom3 != null ? custom3.LIZ() : null);
                            C20619115fW respExtra8 = inFeedProductV25.getRespExtra();
                            pairArr5[4] = TuplesKt.to("request_id", respExtra8 != null ? respExtra8.LJ() : null);
                            C20619715fc c20619715fcLJIIJ4 = c20618315fO.LJIIJ();
                            pairArr5[5] = TuplesKt.to("price_info", (c20619715fcLJIIJ4 == null || (jSONObject2 = ECHybridGsonUtilKt.toJSONObject(c20619715fcLJIIJ4)) == null) ? null : GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                            C20617615fH c20617615fHLJIIJJI2 = c20618315fO.LJIIJJI();
                            pairArr5[6] = TuplesKt.to("rec_reasons", (c20617615fHLJIIJJI2 == null || (jSONObject = ECHybridGsonUtilKt.toJSONObject(c20617615fHLJIIJJI2)) == null) ? null : GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                            C20619715fc c20619715fcLJIIJ5 = c20618315fO.LJIIJ();
                            if (c20619715fcLJIIJ5 == null || (c20617515fGLIZIZ = c20619715fcLJIIJ5.LIZIZ()) == null || (strLIZ = c20617515fGLIZIZ.LIZ()) == null) {
                                C20619715fc c20619715fcLJIIJ6 = c20618315fO.LJIIJ();
                                strLIZ = (c20619715fcLJIIJ6 == null || (c20617515fGLIZLLL = c20619715fcLJIIJ6.LIZLLL()) == null) ? null : c20617515fGLIZLLL.LIZ();
                            }
                            pairArr5[7] = TuplesKt.to("price_type", strLIZ);
                            C20618815fT c20618815fTLJI4 = c20618315fO.LJI();
                            if (c20618815fTLJI4 == null || (listLIZJ2 = c20618815fTLJI4.LIZJ()) == null || listLIZJ2.isEmpty()) {
                                C20618815fT c20618815fTLJI5 = c20618315fO.LJI();
                                if (c20618815fTLJI5 != null && (listLIZIZ = c20618815fTLJI5.LIZIZ()) != null && (inFeedUrlModel = (InFeedUrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ)) != null && (urlType = inFeedUrlModel.getUrlType()) != null && urlType.intValue() == 2) {
                                    str4 = "34_long_pic";
                                }
                            } else {
                                str4 = UGCMonitor.TYPE_VIDEO;
                            }
                            pairArr5[8] = TuplesKt.to("main_pic_type", str4);
                            C20618815fT c20618815fTLJI6 = c20618315fO.LJI();
                            pairArr5[9] = TuplesKt.to("video_id", (c20618815fTLJI6 == null || (listLIZJ = c20618815fTLJI6.LIZJ()) == null || (c15zl = (C15ZL) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZJ)) == null) ? null : c15zl.LIZLLL());
                            pairArr5[10] = TuplesKt.to("entrance_info", jSONObjectLIZ2);
                            pairArr5[11] = TuplesKt.to("source_method", "guess_you_like");
                            pairArr5[12] = TuplesKt.to("is_live_product", 0);
                            Map<String, ? extends Object> mapMutableMapOf5 = MapsKt__MapsKt.mutableMapOf(pairArr5);
                            C342290DNg.LIZ(view6, str6, mapMutableMapOf5);
                            c20617415fF9.LIZ("click_buy_button", mapMutableMapOf5);
                        }
                        C20617415fF c20617415fF10 = deepFeedProductViewModelK25.d;
                        if (c20617415fF10 != null) {
                            c20617415fF10.LIZJ(iIntValue5, inFeedProductV25, "立即购买", str6, view6, productTagsList5);
                        }
                    }
                }
            }
            InFeedProductV2 inFeedProductV26 = deepFeedProductVH.g;
            String strLIZ6 = (inFeedProductV26 == null || (packData15 = inFeedProductV26.getPackData()) == null || (elements15 = packData15.getElements()) == null || (products15 = elements15.getProducts()) == null || (c20618315fO15 = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products15)) == null || (c20620015ffLIZ3 = c20618315fO15.LIZ()) == null) ? null : c20620015ffLIZ3.LIZ();
            DeepFeedQueryParam deepFeedQueryParam5 = deepFeedProductVH.k2().b;
            if (deepFeedQueryParam5 != null) {
                deepFeedQueryParam5.appendInnerAction(strLIZ6);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ7 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(deepFeedProductVH.toString());
                sb.append(',');
                sb.append(view != null ? view.getClass().getSimpleName() : null);
                sb.append(',');
                sb.append(strLIZ7);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.deepfeed.ui.vh.DeepFeedProductVH", "com_bytedance_android_shopping_deepfeed_ui_vh_DeepFeedProductVH_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final DeepFeedProductViewModel k2() {
        return (DeepFeedProductViewModel) this.f.getValue();
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder
    public final void onPause() {
        super.onPause();
        if (this.i) {
            this.i = false;
            ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.sku.add.cart", this.y);
        }
        if (this.j) {
            this.j = false;
            ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.sku.spec.change", this.z);
        }
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder
    public final void onResume() {
        super.onResume();
        if (this.i) {
            this.i = false;
            ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.sku.add.cart", this.y);
        }
        this.i = true;
        ECLiveHybridUtil.registerJsEventSubscriber("ecom.sku.add.cart", this.y);
        if (this.j) {
            this.j = false;
            ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.sku.spec.change", this.z);
        }
        this.j = true;
        ECLiveHybridUtil.registerJsEventSubscriber("ecom.sku.spec.change", this.z);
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
            OperateMonitor.onClick(view, DeepFeedProductVH.class.getName());
            i2(this, view);
        }
    }

    public final void h2(int i) {
        C20620215fh c20620215fh;
        C15W9 c15w9;
        C15W8 c15w8;
        FrameLayout.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        boolean z;
        InFeedProductV2 inFeedProductV2 = this.g;
        if (inFeedProductV2 != null && (c20620215fh = this.c.get(inFeedProductV2)) != null) {
            boolean z2 = true;
            if (c20620215fh.LJFF) {
                C15W6 c15w6 = this.b.getHeaderView().f;
                if (c15w6 != null) {
                    RecyclerView.ViewHolder viewHolder = c15w6.d;
                    if (viewHolder instanceof C15W9) {
                        c15w9 = (C15W9) viewHolder;
                    } else {
                        c15w9 = null;
                    }
                    if (c15w9 != null) {
                        ViewGroup.LayoutParams layoutParams3 = c15w9.b.getLayoutParams();
                        if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams3) != null) {
                            int i2 = layoutParams2.topMargin + (i / 3);
                            int i3 = -C357840Dtj.LIZIZ(8);
                            if (i2 <= C357840Dtj.LIZIZ(Integer.valueOf(c15w9.d)) && i3 <= i2) {
                                c15w9.i2(i2);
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
                    RecyclerView.ViewHolder viewHolder2 = c15w6.d;
                    if ((viewHolder2 instanceof C15WB) && viewHolder2 != null) {
                        View view = viewHolder2.itemView;
                        if ((view instanceof C15W8) && (c15w8 = (C15W8) view) != null) {
                            ViewGroup.LayoutParams layoutParams4 = c15w8.f.getLayoutParams();
                            if ((layoutParams4 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams4) != null) {
                                int i4 = layoutParams.topMargin + (i / 3);
                                int i5 = -C357840Dtj.LIZIZ(8);
                                if (i4 <= C357840Dtj.LIZIZ(Integer.valueOf(c15w8.f4192m)) && i5 <= i4) {
                                    c15w8.LIZ(i4);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.15f8] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.15fU] */
    public DeepFeedProductVH(LifecycleOwner owner, C15ZU inFeedProductView, HashMap<InFeedProductV2, C20620215fh> productViewsStatusMap, C1886380z4z imageCallerContext, InterfaceC20615715ey interfaceC20615715ey) {
        super(inFeedProductView);
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(inFeedProductView, "inFeedProductView");
        Intrinsics.checkNotNullParameter(productViewsStatusMap, "productViewsStatusMap");
        Intrinsics.checkNotNullParameter(imageCallerContext, "imageCallerContext");
        this.a = owner;
        this.b = inFeedProductView;
        this.c = productViewsStatusMap;
        this.d = imageCallerContext;
        this.e = interfaceC20615715ey;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(DeepFeedProductViewModel.class);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS281S0300000_7(this, orCreateKotlinClass, orCreateKotlinClass, 24));
        this.k = "";
        this.l = "";
        this.o = new ArrayList();
        ACListenerS79S0100000_42 aCListenerS79S0100000_42 = new ACListenerS79S0100000_42(this, 16);
        InterfaceC342360DNn interfaceC342360DNn = new InterfaceC342360DNn() { // from class: X.15f3
            @Override // X.InterfaceC342360DNn
            public final void LIZ(int i, boolean z, boolean z2) {
                String str;
                Integer numLIZIZ;
                C20619115fW respExtra;
                C20620215fh c20620215fh;
                DeepFeedProductVH deepFeedProductVH = this.LIZ;
                InFeedProductV2 inFeedProductV2 = deepFeedProductVH.g;
                if (inFeedProductV2 != null && (c20620215fh = deepFeedProductVH.c.get(inFeedProductV2)) != null) {
                    c20620215fh.LIZIZ = z2;
                }
                if (this.LIZ.b.getHeaderView().LIZIZ()) {
                    if (i == 0) {
                        this.LIZ.b.getHeaderView().LIZ(C437740GzJ.LIZIZ);
                    } else {
                        DeepFeedProductHeaderView headerView = this.LIZ.b.getHeaderView();
                        headerView.u.setVisibility(4);
                        headerView.v.setVisibility(4);
                    }
                } else {
                    DeepFeedProductHeaderView headerView2 = this.LIZ.b.getHeaderView();
                    headerView2.u.setVisibility(4);
                    headerView2.v.setVisibility(4);
                }
                Integer numAl1 = this.LIZ.k2().al1(this.LIZ.g);
                if (numAl1 != null) {
                    int iIntValue = numAl1.intValue();
                    int currentSelected = this.LIZ.b.getHeaderView().getCurrentSelected();
                    C20617415fF c20617415fF = this.LIZ.k2().d;
                    if (c20617415fF != null) {
                        DeepFeedProductVH deepFeedProductVH2 = this.LIZ;
                        String str2 = deepFeedProductVH2.p;
                        C15ZU view = deepFeedProductVH2.b;
                        InFeedProductV2 inFeedProductV22 = deepFeedProductVH2.g;
                        Intrinsics.checkNotNullParameter(view, "view");
                        Pair[] pairArr = new Pair[4];
                        pairArr[0] = TuplesKt.to("inflow_order", Integer.valueOf(iIntValue));
                        if (z2) {
                            str = "slide";
                        } else {
                            str = "default";
                        }
                        pairArr[1] = TuplesKt.to("slide_type", str);
                        if (inFeedProductV22 != null && (respExtra = inFeedProductV22.getRespExtra()) != null) {
                            numLIZIZ = respExtra.LIZIZ();
                        } else {
                            numLIZIZ = null;
                        }
                        pairArr[2] = TuplesKt.to("inflow_page_number", numLIZIZ);
                        pairArr[3] = TuplesKt.to("item_order", Integer.valueOf(currentSelected));
                        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                        C342290DNg.LIZ(view, str2, mapMutableMapOf);
                        c20617415fF.LIZ("slide_product_big_picture", mapMutableMapOf);
                    }
                }
            }
        };
        InterfaceC344340DVd interfaceC344340DVd = new InterfaceC344340DVd() { // from class: X.15f9
            @Override // X.InterfaceC344340DVd
            public final void LIZ() throws JSONException {
                Map<String, Object> mapLJIJI;
                String string;
                JSONObject jSONObjectOrNull;
                InFeedProductPackData packData;
                InFeedProductPackDataElements elements;
                List<C20618315fO> products;
                C20618315fO c20618315fO;
                DeepFeedProductViewModel deepFeedProductViewModelK2 = this.LIZ.k2();
                DeepFeedProductVH deepFeedProductVH = this.LIZ;
                InFeedProductV2 inFeedProductV2 = deepFeedProductVH.g;
                String str = deepFeedProductVH.p;
                C15ZU view = deepFeedProductVH.b;
                deepFeedProductViewModelK2.getClass();
                Intrinsics.checkNotNullParameter(view, "view");
                Integer numAl1 = deepFeedProductViewModelK2.al1(inFeedProductV2);
                if (numAl1 != null) {
                    int iIntValue = numAl1.intValue();
                    String strOptString = null;
                    if (inFeedProductV2 != null && (packData = inFeedProductV2.getPackData()) != null && (elements = packData.getElements()) != null && (products = elements.getProducts()) != null && (c20618315fO = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products)) != null) {
                        mapLJIJI = c20618315fO.LJIJI();
                    } else {
                        mapLJIJI = null;
                    }
                    BcmParams bcmParams = new BcmParams();
                    bcmParams.put("bst_group_type", "product");
                    if (mapLJIJI != null && (string = mapLJIJI.toString()) != null && (jSONObjectOrNull = ECHybridGsonUtilKt.toJSONObjectOrNull(string)) != null) {
                        strOptString = jSONObjectOrNull.optString("standard_chain_param");
                    }
                    C338990DAo.LIZ(bcmParams, strOptString);
                    String strLJII = C342290DNg.LJII(view, bcmParams, str);
                    DeepFeedProductActionHelper deepFeedProductActionHelper = deepFeedProductViewModelK2.c;
                    if (deepFeedProductActionHelper != null) {
                        deepFeedProductActionHelper.LIZJ(inFeedProductV2, iIntValue, deepFeedProductViewModelK2.b, strLJII);
                    }
                }
            }
        };
        this.x = new AObjectS331S0100000_42(this, 0);
        this.y = new IECJsEventSubscriber() { // from class: X.15f8
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(params, "params");
                JSONObject jSONObjectLJIJI = C337620D5h.LJIJI(params.optString("response", "{}"));
                String strOptString = null;
                if (jSONObjectLJIJI != null) {
                    numValueOf = Integer.valueOf(jSONObjectLJIJI.optInt("status_code", -1));
                } else {
                    numValueOf = null;
                }
                if (jSONObjectLJIJI != null) {
                    strOptString = jSONObjectLJIJI.optString("status_msg", "");
                }
                if (numValueOf != null && numValueOf.intValue() == 0) {
                    if (Intrinsics.areEqual(params.optString("sku_session_id", ""), this.LIZ.k)) {
                        ECHostUIService.INSTANCE.showToast(this.LIZ.b.getContext(), "添加成功，在购物车等你", false, false);
                        return;
                    }
                    return;
                }
                DeepFeedProductVH deepFeedProductVH = this.LIZ;
                if (!deepFeedProductVH.h) {
                    return;
                }
                ECHostUIService eCHostUIService = ECHostUIService.INSTANCE;
                Context context = deepFeedProductVH.b.getContext();
                if (strOptString == null || strOptString.length() == 0) {
                    strOptString = "当前商品无法加购";
                }
                eCHostUIService.showToast(context, strOptString, false, false);
            }
        };
        this.z = new IECJsEventSubscriber() { // from class: X.15fU
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                String strOptString = params.optString("sku_session_id", "");
                if (Intrinsics.areEqual(strOptString, this.LIZ.k) || Intrinsics.areEqual(strOptString, this.LIZ.l)) {
                    this.LIZ.f7105m = params.optJSONArray("select_spec_ids");
                    this.LIZ.n = Long.valueOf(params.optLong("combo_num", 1L));
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(inFeedProductView, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(inFeedProductView.getHeaderView().getShopContainer(), this);
        ConstraintLayout searchContainer = inFeedProductView.getHeaderView().getSearchContainer();
        if (searchContainer != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(searchContainer, this);
        }
        DeepFeedProductHeaderView headerView = inFeedProductView.getHeaderView();
        headerView.getClass();
        headerView.l = interfaceC342360DNn;
        headerView.f7107m = aCListenerS79S0100000_42;
        headerView.g.LIZ = interfaceC344340DVd;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(inFeedProductView.getHeaderView().getMuteIcon(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(inFeedProductView.getHeaderView().getUnmuteIcon(), this);
        SimpleDraweeView displayImage = inFeedProductView.getInfoView().getDisplayImage();
        if (displayImage != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(displayImage, this);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(inFeedProductView.getInfoView().getMaskTitle(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(inFeedProductView.getInfoView().getExtraView(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(inFeedProductView.getAbilityView().getAbilityCollect(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(inFeedProductView.getAbilityView().getAbilityComment(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(inFeedProductView.getAbilityView().getAbilityBuyAndCart().getAbilityAddCart(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(inFeedProductView.getAbilityView().getAbilityBuyAndCart().getAbilityBuy(), this);
    }
}

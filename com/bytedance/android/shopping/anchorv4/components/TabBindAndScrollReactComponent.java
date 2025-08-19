package com.bytedance.android.shopping.anchorv4.components;

import X.AbstractC333690Cvs;
import X.AbstractC342640DOp;
import X.C08RJ;
import X.C0CTJ;
import X.C0D3Q;
import X.C320890CbE;
import X.C322130CdE;
import X.C323210Cey;
import X.C323260Cf3;
import X.C324600ChD;
import X.C324610ChE;
import X.C325280CiJ;
import X.C325960CjP;
import X.C326810Ckm;
import X.C327300ClZ;
import X.C327330Clc;
import X.C327360Clf;
import X.C327540Clx;
import X.C327560Clz;
import X.C327960Cmd;
import X.C328220Cn3;
import X.C328290CnA;
import X.C330400CqZ;
import X.C330580Cqr;
import X.C330880CrL;
import X.C330910CrO;
import X.C331740Csj;
import X.C332240CtX;
import X.C332600Cu7;
import X.C333640Cvn;
import X.C333840Cw7;
import X.C334320Cwt;
import X.C334970Cxw;
import X.C335350CyY;
import X.C335370Cya;
import X.C337140D3l;
import X.C337150D3m;
import X.C357840Dtj;
import X.InterfaceC317730CQu;
import X.InterfaceC323240Cf1;
import X.InterfaceC327190ClO;
import X.InterfaceC327280ClX;
import X.InterfaceC327380Clh;
import X.InterfaceC327460Clp;
import X.InterfaceC327470Clq;
import X.InterfaceC327480Clr;
import X.InterfaceC327630Cm6;
import X.InterfaceC328310CnC;
import X.InterfaceC328330CnE;
import X.InterfaceC328350CnG;
import X.InterfaceC330420Cqb;
import Y.ACListenerS20S0200000_7;
import Y.ASListenerS3S0100000_7;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.anchorv3.PdpMessageOpt;
import com.bytedance.android.ec.core.anchorv3.PdpTaskManager;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.ecom.arch.slice.adapter.BaseSlcAdapterItem;
import com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.components.TabBindAndScrollReactComponent;
import com.bytedance.android.shopping.anchorv4.containers.page.PdContext;
import com.bytedance.android.shopping.anchorv4.dto.Control;
import com.bytedance.android.shopping.anchorv4.dto.ScrollNode;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.base.Background;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.anchorv4.dto.base.LocalImage;
import com.bytedance.android.shopping.anchorv4.dto.base.Padding;
import com.bytedance.android.shopping.anchorv4.dto.base.Radius;
import com.bytedance.android.shopping.anchorv4.dto.components.LongContentLabelComponent;
import com.bytedance.android.shopping.anchorv4.dto.components.TagsScrollBoxComponent;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.dto.meta.PDPBusinessFlags;
import com.bytedance.android.shopping.anchorv4.dto.meta.SearchItemTrackParams;
import com.bytedance.android.shopping.anchorv4.log.AdLogUtils;
import com.bytedance.android.shopping.anchorv4.log.VisibleLogManager;
import com.bytedance.android.shopping.anchorv4.nav.AnchorV4SearchEditView;
import com.bytedance.android.shopping.anchorv4.nav.controls.TopRightControlsMeta;
import com.bytedance.android.shopping.anchorv4.nav.controls.TopRightControlsVO;
import com.bytedance.android.shopping.anchorv4.topnav.AnchorV4TopNavComponent;
import com.bytedance.android.shopping.anchorv4.topnav.TopNavVO;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$headViewAbility$1;
import com.bytedance.android.shopping.anchorv4.voavhs.base.components.LongContentLabelComponentView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.components.TagsScrollBoxComponentView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.extensions.ExtensionsKt;
import com.bytedance.android.shopping.anchorv4.voavhs.shop.AnchorV4ShopAndStoreBusinessMeta;
import com.bytedance.android.shopping.anchorv4.voavhs.shop.AnchorV4ShopAndStoreMeta;
import com.bytedance.android.shopping.anchorv4.widgets.ECCoordinatorRecyclerView;
import com.bytedance.android.shopping.anchorv4.widgets.TopRoundFrameLayout;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedComponent;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.tabs.TabLayout;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class TabBindAndScrollReactComponent extends AbstractC333690Cvs implements InterfaceC328310CnC, InterfaceC317730CQu, InterfaceC327630Cm6 {
    public static final C327330Clc H = new C327330Clc();
    public static final int I;

    /* renamed from: J, reason: collision with root package name */
    public static final int f7037J;
    public AnchorV4TopNavComponent A;
    public final Lazy B;
    public C08RJ C;
    public int D;
    public Integer E;
    public final int F;
    public final Lazy G;
    public final AnchorV4VM c;
    public final RecyclerView d;
    public C323210Cey e;
    public C327300ClZ f;
    public C325960CjP g;
    public final View h;
    public final TopRoundFrameLayout i;
    public final View j;
    public final LongContentLabelComponentView k;
    public final InterfaceC327280ClX l;

    /* renamed from: m, reason: collision with root package name */
    public final ViewGroup f7038m;
    public final Lifecycle n;
    public final View o;
    public final TopRoundFrameLayout p;
    public final View q;
    public final SlcContext r;
    public final InterfaceC327380Clh s;

    /* renamed from: t, reason: collision with root package name */
    public final InterfaceC327190ClO f7039t;
    public final InterfaceC328330CnE u;
    public int v;
    public final int[] w;
    public boolean x;
    public ShopFloatEntryVO y;
    public C332240CtX z;

    @Override // X.InterfaceC328310CnC
    public final void LJIIJ(boolean z) {
    }

    @Override // X.InterfaceC317730CQu
    public final void LJJJJJL(int i) {
    }

    @Override // X.InterfaceC328310CnC
    public final void LLLLILI(boolean z) {
    }

    @Override // X.InterfaceC328310CnC
    public final void onOffset(float f) {
    }

    @Override // X.InterfaceC327630Cm6
    public final View o6() {
        C327300ClZ c327300ClZ = this.f;
        if (c327300ClZ == null) {
            return this.g;
        }
        return c327300ClZ;
    }

    @Override // X.InterfaceC327630Cm6
    public final void LJIJJLI() {
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new ASListenerS3S0100000_7(this, 7));
        }
    }

    @Override // X.InterfaceC327630Cm6
    public final void LJJIFFI() {
        TopRoundFrameLayout topRoundFrameLayout = this.i;
        if (topRoundFrameLayout != null) {
            topRoundFrameLayout.setBorderRadius(this.F);
        }
    }

    public final C327560Clz LJJLIIIIJ() {
        C331740Csj c331740Csj;
        PdContext pdContext = this.c.L;
        if (pdContext != null && (c331740Csj = pdContext.LJFF) != null) {
            return c331740Csj.LJIIIIZZ;
        }
        return null;
    }

    static {
        int iLIZ = C357840Dtj.LIZ(44);
        I = iLIZ;
        f7037J = C333640Cvn.LIZ(R.dimen.__res_0x7f0702c4) + iLIZ;
    }

    @Override // X.InterfaceC327630Cm6
    public final void LJJJJZ() {
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM = this.c;
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
        if (anchorV4TrackerImplLIZIZ != null) {
            anchorV4TrackerImplLIZIZ.LIZ("back_to_top_button_click", true, "", false, null);
        }
        LJJLIIJ(0, 0);
        LJJLIL();
    }

    public final void LJJLIIIJ() {
        C327560Clz c327560ClzLJJLIIIIJ = LJJLIIIIJ();
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = 0;
        if (c327560ClzLJJLIIIIJ != null && !c327560ClzLJJLIIIIJ.LJFF()) {
            C327560Clz c327560ClzLJJLIIIIJ2 = LJJLIIIIJ();
            if (c327560ClzLJJLIIIIJ2 != null) {
                iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(c327560ClzLJJLIIIIJ2);
            }
        } else {
            iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = 100000;
        }
        this.v = iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
    }

    public final void LJJLIIIJILLIZJL() {
        C327560Clz c327560ClzLJJLIIIIJ;
        C327560Clz c327560ClzLJJLIIIIJ2 = LJJLIIIIJ();
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = 0;
        if (c327560ClzLJJLIIIIJ2 != null && !c327560ClzLJJLIIIIJ2.LJFF() && (c327560ClzLJJLIIIIJ = LJJLIIIIJ()) != null) {
            iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(c327560ClzLJJLIIIIJ);
        }
        this.v = iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        LJJL();
    }

    public final int LJJLI() {
        View viewLIZ;
        int bottom;
        C331740Csj c331740Csj;
        PdContext pdContext = this.c.L;
        if ((pdContext != null && (c331740Csj = pdContext.LJFF) != null && (viewLIZ = c331740Csj.LIZ()) != null) || (viewLIZ = this.d) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(viewLIZ, C332600Cu7.LIZ);
        }
        View view = this.h;
        if (view != null) {
            bottom = view.getBottom();
        } else {
            bottom = 0;
        }
        int i = bottom - C332600Cu7.LIZ[1];
        if (i > 0) {
            return i;
        }
        int[] iArr = new int[2];
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(recyclerView, iArr);
        }
        if (iArr[0] > 0) {
            return I;
        }
        return f7037J;
    }

    public final void LJJLIIIJJI() {
        C327300ClZ c327300ClZ = this.f;
        if (c327300ClZ != null) {
            c327300ClZ.c = new ALambdaS944S0100000_7(this, 27);
        }
        C327300ClZ c327300ClZ2 = this.f;
        if (c327300ClZ2 != null) {
            c327300ClZ2.e = new ALambdaS891S0100000_7(this, 112);
        }
        C327300ClZ c327300ClZ3 = this.f;
        if (c327300ClZ3 != null) {
            c327300ClZ3.d = new ALambdaS944S0100000_7(this, 28);
        }
        C323210Cey c323210Cey = this.e;
        if (c323210Cey != null) {
            c323210Cey.setContainerAbility(this.l);
        }
        C323210Cey c323210Cey2 = this.e;
        if (c323210Cey2 != null) {
            AnchorV4VM anchorV4VM = this.c;
            anchorV4VM.getClass();
            c323210Cey2.setHeadViewAbility(new AnchorV4VM$headViewAbility$1(anchorV4VM));
        }
        C323210Cey c323210Cey3 = this.e;
        if (c323210Cey3 != null) {
            c323210Cey3.setupWithFullMode(this.c.sl1().LIZ);
        }
        C323210Cey c323210Cey4 = this.e;
        if (c323210Cey4 != null) {
            InterfaceC323240Cf1 interfaceC323240Cf1 = new InterfaceC323240Cf1() { // from class: X.0Cla
                /* JADX WARN: Removed duplicated region for block: B:13:0x005c  */
                @Override // X.InterfaceC323240Cf1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZJ() {
                    /*
                        r7 = this;
                        com.bytedance.android.shopping.anchorv4.components.TabBindAndScrollReactComponent r3 = r7.LIZ
                        com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r0 = r3.c     // Catch: java.lang.Throwable -> L5e
                        com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta r0 = r0.bl1()     // Catch: java.lang.Throwable -> L5e
                        if (r0 == 0) goto L5c
                        com.bytedance.android.shopping.anchorv4.dto.meta.SearchItemTrackParams r0 = r0.getSearchItemTrackParams()     // Catch: java.lang.Throwable -> L5e
                        if (r0 == 0) goto L5c
                        java.util.Map r4 = r0.getShowSearch()     // Catch: java.lang.Throwable -> L5e
                        if (r4 == 0) goto L5c
                        r0 = 2
                        kotlin.Pair[] r2 = new kotlin.Pair[r0]     // Catch: java.lang.Throwable -> L5e
                        java.lang.String r1 = "enter_from"
                        java.lang.String r0 = "search_product_detail"
                        kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)     // Catch: java.lang.Throwable -> L5e
                        r0 = 0
                        r2[r0] = r1     // Catch: java.lang.Throwable -> L5e
                        java.lang.String r1 = "btm_id"
                        java.lang.String r0 = "a1.b8094.c9263.d4884"
                        kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)     // Catch: java.lang.Throwable -> L5e
                        r0 = 1
                        r2[r0] = r1     // Catch: java.lang.Throwable -> L5e
                        java.util.Map r2 = kotlin.collections.MapsKt.mutableMapOf(r2)     // Catch: java.lang.Throwable -> L5e
                        r2.putAll(r4)     // Catch: java.lang.Throwable -> L5e
                        X.0Ckm r1 = X.C326810Ckm.LIZ     // Catch: java.lang.Throwable -> L5e
                        com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r0 = r3.c     // Catch: java.lang.Throwable -> L5e
                        r1.getClass()     // Catch: java.lang.Throwable -> L5e
                        com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl r1 = X.C326810Ckm.LIZIZ(r0)     // Catch: java.lang.Throwable -> L5e
                        if (r1 == 0) goto L5c
                        r1.LIZLLL = r2     // Catch: java.lang.Throwable -> L5e
                        java.lang.String r2 = "show_search"
                        r5 = 0
                        com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r0 = r3.c     // Catch: java.lang.Throwable -> L5e
                        java.lang.String r0 = r0.d     // Catch: java.lang.Throwable -> L5e
                        com.bytedance.android.btm.api.model.PageFinder r6 = com.bytedance.android.btm.api.model.PageFinder.via(r0)     // Catch: java.lang.Throwable -> L5e
                        r3 = 0
                        java.lang.String r4 = ""
                        r1.LIZ(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L5e
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L5e
                    L58:
                        kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L5e
                        goto L71
                    L5c:
                        r0 = 0
                        goto L58
                    L5e:
                        r4 = move-exception
                        java.lang.String r3 = "c.b.a.sh.anc1.com7.TabBindAndScrollReactComponent$initNavAndTabArea$4"
                        java.lang.String r2 = "ls"
                        java.lang.String r1 = "java/lang/Throwable"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                        java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
                        kotlin.Result.m1866constructorimpl(r0)
                    L71:
                        java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
                        if (r0 == 0) goto L7a
                        com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r0)
                    L7a:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C327310Cla.LIZJ():void");
                }

                @Override // X.InterfaceC323240Cf1
                public final void LIZ(String str) {
                    Object objCreateFailure;
                    String strOptString;
                    String strLIZIZ;
                    String entranceInfo;
                    JSONObject jSONObjectLJIJI;
                    SearchItemTrackParams searchItemTrackParams;
                    Map<String, Object> clickSearchBar;
                    Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("btm_id", str), TuplesKt.to("page_name", "product_detail"));
                    Map<String, Object> mapLIZ = null;
                    try {
                        CommonMeta commonMetaBl1 = this.LIZ.c.bl1();
                        if (commonMetaBl1 != null && (searchItemTrackParams = commonMetaBl1.getSearchItemTrackParams()) != null && (clickSearchBar = searchItemTrackParams.getClickSearchBar()) != null) {
                            mapMutableMapOf.putAll(clickSearchBar);
                            objCreateFailure = Unit.INSTANCE;
                        } else {
                            objCreateFailure = null;
                        }
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.com7.TabBindAndScrollReactComponent$initNavAndTabArea$4", "lcl", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
                    }
                    C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                    AnchorV4VM anchorV4VM2 = this.LIZ.c;
                    c326810Ckm.getClass();
                    AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM2);
                    if (anchorV4TrackerImplLIZIZ != null) {
                        anchorV4TrackerImplLIZIZ.LIZLLL = mapMutableMapOf;
                        anchorV4TrackerImplLIZIZ.LIZ("click_search_bar", true, "", false, null);
                    }
                    CommonMeta commonMetaBl12 = this.LIZ.c.bl1();
                    if (commonMetaBl12 != null && (entranceInfo = commonMetaBl12.getEntranceInfo()) != null && (jSONObjectLJIJI = C337620D5h.LJIJI(entranceInfo)) != null) {
                        strOptString = jSONObjectLJIJI.optString("log_extra");
                    } else {
                        strOptString = null;
                    }
                    CommonMeta commonMetaBl13 = this.LIZ.c.bl1();
                    if (commonMetaBl13 != null && (strLIZIZ = C328180Cmz.LIZIZ(commonMetaBl13)) != null) {
                        TabBindAndScrollReactComponent tabBindAndScrollReactComponent = this.LIZ;
                        AdLogUtils adLogUtils = AdLogUtils.LIZ;
                        CommonMeta commonMetaBl14 = tabBindAndScrollReactComponent.c.bl1();
                        if (commonMetaBl14 != null) {
                            mapLIZ = C328180Cmz.LIZ(commonMetaBl14);
                        }
                        adLogUtils.getClass();
                        AdLogUtils.LJIIIIZZ(strLIZIZ, strOptString, mapLIZ);
                    }
                }

                @Override // X.InterfaceC323240Cf1
                public final void LIZIZ(String str, C327960Cmd c327960Cmd) {
                    Object obj;
                    Boolean boolValueOf;
                    Boolean boolValueOf2;
                    String productId;
                    String sourcePage;
                    String productId2;
                    if (str != null && str.length() != 0 && c327960Cmd != null) {
                        LinkedTreeMap<String, Object> linkedTreeMapIm1 = this.LIZ.c.im1();
                        if (linkedTreeMapIm1 == null || (obj = linkedTreeMapIm1.get("page_name")) == null) {
                            obj = "";
                        }
                        CommonMeta commonMetaBl1 = this.LIZ.c.bl1();
                        String productId3 = null;
                        if (commonMetaBl1 != null) {
                            boolValueOf = Boolean.valueOf(commonMetaBl1.isLuban());
                        } else {
                            boolValueOf = null;
                        }
                        CommonMeta commonMetaBl12 = this.LIZ.c.bl1();
                        if (commonMetaBl12 != null) {
                            boolValueOf2 = Boolean.valueOf(commonMetaBl12.getThirdParty());
                        } else {
                            boolValueOf2 = null;
                        }
                        CommonMeta commonMetaBl13 = this.LIZ.c.bl1();
                        if (commonMetaBl13 != null) {
                            productId = commonMetaBl13.getProductId();
                        } else {
                            productId = null;
                        }
                        Boolean boolValueOf3 = Boolean.valueOf(this.LIZ.c.pl1().LJFF);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(obj);
                        sb.append('_');
                        CommonMeta commonMetaBl14 = this.LIZ.c.bl1();
                        if (commonMetaBl14 != null) {
                            sourcePage = commonMetaBl14.getSourcePage();
                        } else {
                            sourcePage = null;
                        }
                        sb.append(sourcePage);
                        C327540Clx c327540Clx = new C327540Clx(boolValueOf, boolValueOf2, productId, boolValueOf3, "search_product_detail", "half_screen_recom_search", StringBuilderCache.release(sb), null, null, 800);
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM2 = this.LIZ.c;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM2);
                        if (anchorV4TrackerImplLIZIZ != null && this.LIZ.c.pl1().LJFF) {
                            Pair[] pairArr = new Pair[8];
                            pairArr[0] = TuplesKt.to("words_source", "search_bar_outer");
                            pairArr[1] = TuplesKt.to("words_content", c327960Cmd.LIZ);
                            pairArr[2] = TuplesKt.to("impr_id", c327960Cmd.LIZJ);
                            pairArr[3] = TuplesKt.to("enter_from", "search_product_detail");
                            pairArr[4] = TuplesKt.to("enter_from_second", c327540Clx.LJII);
                            pairArr[5] = TuplesKt.to("group_id", c327960Cmd.LIZIZ);
                            CommonMeta commonMetaBl15 = this.LIZ.c.bl1();
                            if (commonMetaBl15 != null) {
                                productId2 = commonMetaBl15.getProductId();
                            } else {
                                productId2 = null;
                            }
                            pairArr[6] = TuplesKt.to("from_gid", productId2);
                            CommonMeta commonMetaBl16 = this.LIZ.c.bl1();
                            if (commonMetaBl16 != null) {
                                productId3 = commonMetaBl16.getProductId();
                            }
                            pairArr[7] = TuplesKt.to("enter_group_id", productId3);
                            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.mapOf(pairArr);
                            anchorV4TrackerImplLIZIZ.LIZ("trending_words_show", false, "", false, null);
                        }
                    }
                }
            };
            AnchorV4SearchEditView searchEditView = c323210Cey4.getSearchEditView();
            searchEditView.getClass();
            searchEditView.d = interfaceC323240Cf1;
        }
    }

    public final void LJJLIL() {
        RecyclerView recyclerView;
        List<View> children;
        boolean z = C334320Cwt.LIZ;
        if (C334320Cwt.LIZLLL) {
            if (this.C == null && (recyclerView = this.d) != null && (children = ViewKt.getChildren(recyclerView)) != null) {
                for (View view : children) {
                    if (view instanceof C08RJ) {
                        this.C = (C08RJ) view;
                    }
                }
            }
            final C08RJ c08rj = this.C;
            if (c08rj != null) {
                RecyclerView currentRecyclerView = c08rj.getCurrentRecyclerView();
                if (currentRecyclerView != null) {
                    currentRecyclerView.scrollToPosition(0);
                }
                TimonTransmit.android_view_View_post(c08rj, new Runnable() { // from class: X.0Cll
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        IECMallFeedComponent iECMallFeedComponent = c08rj.a;
                        if (iECMallFeedComponent != null) {
                            iECMallFeedComponent.refreshLayout();
                        }
                    }
                });
            }
        }
    }

    @Override // X.InterfaceC317730CQu
    public final void LJJJJJ() {
        boolean z;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        String productId;
        String sourcePage;
        String searchPageSchema;
        Map<String, Object> searchPageParams;
        PDPBusinessFlags pdpBusinessFlags;
        RecyclerView.Adapter adapter;
        AbstractC342640DOp abstractC342640DOp;
        AnchorV4SearchEditView searchEditView;
        ViewGroup lightIconsLayout;
        CommonMeta commonMetaBl1 = this.c.bl1();
        if (commonMetaBl1 != null && commonMetaBl1.getProductDeleted()) {
            z = true;
        } else {
            z = false;
        }
        Integer enablePDPOptimize = null;
        Boolean boolValueOf3 = null;
        enablePDPOptimize = null;
        if (z) {
            C323210Cey c323210Cey = this.e;
            if (c323210Cey != null && (lightIconsLayout = c323210Cey.getLightIconsLayout()) != null) {
                lightIconsLayout.setVisibility(8);
            }
            C323210Cey c323210Cey2 = this.e;
            if (c323210Cey2 != null && (searchEditView = c323210Cey2.getSearchEditView()) != null) {
                searchEditView.setVisibility(8);
            }
            C323210Cey c323210Cey3 = this.e;
            if (c323210Cey3 != null) {
                CommonMeta commonMetaBl12 = this.c.bl1();
                if (commonMetaBl12 != null) {
                    boolValueOf3 = Boolean.valueOf(commonMetaBl12.getProductDeleted());
                }
                c323210Cey3.LJ(boolValueOf3, this.c.sl1().LIZ);
                return;
            }
            return;
        }
        CommonMeta commonMetaBl13 = this.c.bl1();
        if (commonMetaBl13 != null) {
            boolValueOf = Boolean.valueOf(commonMetaBl13.isLuban());
        } else {
            boolValueOf = null;
        }
        CommonMeta commonMetaBl14 = this.c.bl1();
        if (commonMetaBl14 != null) {
            boolValueOf2 = Boolean.valueOf(commonMetaBl14.getThirdParty());
        } else {
            boolValueOf2 = null;
        }
        CommonMeta commonMetaBl15 = this.c.bl1();
        if (commonMetaBl15 != null) {
            productId = commonMetaBl15.getProductId();
        } else {
            productId = null;
        }
        Boolean boolValueOf4 = Boolean.valueOf(this.c.pl1().LJFF);
        CommonMeta commonMetaBl16 = this.c.bl1();
        if (commonMetaBl16 != null) {
            sourcePage = commonMetaBl16.getSourcePage();
        } else {
            sourcePage = null;
        }
        CommonMeta commonMetaBl17 = this.c.bl1();
        if (commonMetaBl17 != null) {
            searchPageSchema = commonMetaBl17.getSearchPageSchema();
        } else {
            searchPageSchema = null;
        }
        CommonMeta commonMetaBl18 = this.c.bl1();
        if (commonMetaBl18 != null) {
            searchPageParams = commonMetaBl18.getSearchPageParams();
        } else {
            searchPageParams = null;
        }
        final C327540Clx c327540Clx = new C327540Clx(boolValueOf, boolValueOf2, productId, boolValueOf4, sourcePage, null, null, searchPageSchema, searchPageParams, 224);
        final C323210Cey c323210Cey4 = this.e;
        if (c323210Cey4 != null) {
            TimonTransmit.android_view_View_post(c323210Cey4, new Runnable() { // from class: X.0Cf2
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
                /* JADX WARN: Removed duplicated region for block: B:26:0x005b  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        r6 = this;
                        X.0Cey r0 = r1
                        com.bytedance.android.shopping.anchorv4.nav.AnchorV4SearchEditView r3 = r0.getSearchEditView()
                        X.0Clx r5 = r2
                        r3.c = r5
                        com.bytedance.android.ec.sdk.helper.ECAppInfoService r0 = com.bytedance.android.ec.sdk.helper.ECAppInfoService.INSTANCE
                        boolean r0 = r0.isSaas()
                        r4 = 0
                        if (r0 == 0) goto L5b
                        if (r5 == 0) goto L59
                        java.lang.String r0 = r5.LJIIIIZZ
                        if (r0 == 0) goto L1f
                        int r0 = r0.length()
                        if (r0 != 0) goto L5b
                    L1f:
                        r2 = 1
                    L20:
                        if (r5 == 0) goto L38
                        java.lang.Boolean r1 = r5.LIZ
                        java.lang.Boolean r0 = java.lang.Boolean.TRUE
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 != 0) goto L59
                        if (r5 == 0) goto L38
                        java.lang.Boolean r1 = r5.LIZIZ
                        java.lang.Boolean r0 = java.lang.Boolean.TRUE
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 != 0) goto L59
                    L38:
                        if (r2 != 0) goto L59
                        if (r5 == 0) goto L4d
                        java.lang.Boolean r1 = r5.LIZLLL
                        java.lang.Boolean r0 = java.lang.Boolean.TRUE
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L4d
                        X.0Cf1 r0 = r3.d
                        if (r0 == 0) goto L4d
                        r0.LIZJ()
                    L4d:
                        r3.setVisibility(r4)
                        X.0CcG r0 = new X.0CcG
                        r0.<init>()
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r3, r0)
                        return
                    L59:
                        r4 = 4
                        goto L4d
                    L5b:
                        r2 = 0
                        goto L20
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC323250Cf2.run():void");
                }
            });
        }
        AnchorV4TopNavComponent anchorV4TopNavComponent = this.A;
        if (anchorV4TopNavComponent != null) {
            anchorV4TopNavComponent.LJIILJJIL = c327540Clx;
        }
        Control control = this.c.v;
        if (control != null && !control.getGulControl()) {
            RecyclerView recyclerView = this.d;
            if (recyclerView != null) {
                adapter = recyclerView.getAdapter();
            } else {
                adapter = null;
            }
            if ((adapter instanceof AbstractC342640DOp) && (abstractC342640DOp = (AbstractC342640DOp) adapter) != null) {
                abstractC342640DOp.LLLLLILLIL();
                abstractC342640DOp.setShowFooter(false);
            }
        }
        C322130CdE c322130CdE = C322130CdE.LIZ;
        CommonMeta commonMetaBl19 = this.c.bl1();
        if (commonMetaBl19 != null && (pdpBusinessFlags = commonMetaBl19.getPdpBusinessFlags()) != null) {
            enablePDPOptimize = pdpBusinessFlags.getEnablePDPOptimize();
        }
        c322130CdE.getClass();
        C322130CdE.LIZJ = enablePDPOptimize;
    }

    public final void LJJL() {
        int iLIZIZ;
        boolean z;
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        boolean z2;
        if (C334320Cwt.LJ == 1) {
            iLIZIZ = C357840Dtj.LIZIZ(340);
        } else {
            C327300ClZ.i.getClass();
            iLIZIZ = C327300ClZ.j;
        }
        float f = this.v / iLIZIZ;
        if (this.c.H3) {
            C323210Cey c323210Cey = this.e;
            if (c323210Cey != null) {
                c323210Cey.LIZLLL(1.0f);
            }
        } else {
            C323210Cey c323210Cey2 = this.e;
            if (c323210Cey2 != null) {
                c323210Cey2.LIZLLL(f);
            }
        }
        C327300ClZ c327300ClZ = this.f;
        if (c327300ClZ != null) {
            c327300ClZ.setAlpha(f);
            if (c327300ClZ.getAlpha() >= 0.1f) {
                z2 = true;
            } else {
                z2 = false;
            }
            c327300ClZ.h = z2;
        }
        AnchorV4TopNavComponent anchorV4TopNavComponent = this.A;
        if (anchorV4TopNavComponent != null) {
            anchorV4TopNavComponent.LJIILIIL(f, this.v);
        }
        if (f >= 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (this.c.pl1().LJ != z) {
            boolean z3 = C324610ChE.LIZ;
        }
        if (this.v > 10) {
            try {
                PageFinder pageFinderVia = PageFinder.via((View) this.d);
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                Intrinsics.checkNotNull(pageFinderVia);
                Map<String, ? extends Object> mapCreateReportParams = btmSDK.createReportParams("a1.b8094.c0.d0", pageFinderVia);
                C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                AnchorV4VM anchorV4VM = this.c;
                c326810Ckm.getClass();
                AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                if (anchorV4TrackerImplLIZIZ != null) {
                    anchorV4TrackerImplLIZIZ.LIZLLL = mapCreateReportParams;
                    AnchorV4TrackerImpl anchorV4TrackerImplLJFF = anchorV4TrackerImplLIZIZ.LJFF("product_detail_draw");
                    if (anchorV4TrackerImplLJFF != null) {
                        anchorV4TrackerImplLJFF.LIZ("product_detail_draw", true, "", false, null);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.com7.TabBindAndScrollReactComponent", "hookTo10PxDetection", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        }
        this.c.pl1().LJ = z;
        RecyclerView recyclerView = this.d;
        RecyclerView.LayoutManager layoutManager = null;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        }
        if ((layoutManager instanceof StaggeredGridLayoutManager) && (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager) != null) {
            if (!C334320Cwt.LJI ? !(this.x || (this.c.pl1().LJIJJ && C334320Cwt.LIZLLL && !this.c.pl1().LJIJJLI)) : !this.x) {
                LJJLJLI(staggeredGridLayoutManager, z);
            }
            this.x = false;
            ((PendantsComponent) this.B.getValue()).LIZLLL.invoke(Integer.valueOf(this.D), Integer.valueOf(this.v));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0135  */
    @Override // X.InterfaceC327630Cm6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View provideTopRightViews() {
        /*
            Method dump skipped, instructions count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.components.TabBindAndScrollReactComponent.provideTopRightViews():android.view.View");
    }

    /* renamed from: com.bytedance.android.shopping.anchorv4.components.TabBindAndScrollReactComponent$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<String, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, TabBindAndScrollReactComponent.class, "pickTheNodeToScroll", "pickTheNodeToScroll(Ljava/lang/String;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((TabBindAndScrollReactComponent) this.receiver).LJJLJ(p0);
        }
    }

    @Override // X.InterfaceC327630Cm6
    public final void LJJJLL(Map<String, PendantsComponentVO> map) {
        ((PendantsComponent) this.B.getValue()).LIZJ = map;
    }

    @Override // X.InterfaceC328310CnC
    public final void LJJIJL(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        TopRoundFrameLayout topRoundFrameLayout = this.i;
        if (topRoundFrameLayout != null) {
            ViewGroup.LayoutParams layoutParams = topRoundFrameLayout.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams2.rightMargin = i;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(topRoundFrameLayout, marginLayoutParams2);
            }
        }
        View view = this.o;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams.rightMargin = i;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            }
        }
    }

    @Override // X.InterfaceC327630Cm6
    public final void LJJJIL(final ShopFloatEntryVO shopFloatEntryVO) {
        if (shopFloatEntryVO == null) {
            return;
        }
        C337150D3m c337150D3m = C337140D3l.LIZ;
        if (PdpMessageOpt.LIZIZ.LJ()) {
            PdpTaskManager pdpTaskManager = this.c.P2;
            C0D3Q c0d3q = new C0D3Q() { // from class: X.0Cje
                @Override // X.C0D3Q
                public final void LIZLLL() {
                    this.LJJJZ(shopFloatEntryVO);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }
            };
            TransmitHandler transmitHandler = PdpTaskManager.LJIIJ;
            pdpTaskManager.LJII(c0d3q, false);
            return;
        }
        LJJJZ(shopFloatEntryVO);
    }

    public final void LJJJZ(ShopFloatEntryVO shopFloatEntryVO) {
        LongContentLabelComponent entryContent;
        this.y = shopFloatEntryVO;
        LongContentLabelComponentView longContentLabelComponentView = this.k;
        if (longContentLabelComponentView != null) {
            ShopFloatEntryDisplay display = shopFloatEntryVO.getDisplay();
            if (display != null) {
                entryContent = display.getEntryContent();
            } else {
                entryContent = null;
            }
            longContentLabelComponentView.bind(entryContent);
        }
        LongContentLabelComponentView longContentLabelComponentView2 = this.k;
        if (longContentLabelComponentView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(longContentLabelComponentView2, new ACListenerS20S0200000_7(this, shopFloatEntryVO, 6));
        }
    }

    @Override // X.InterfaceC328310CnC
    public final void g1(boolean z) throws JSONException {
        C323210Cey c323210Cey = this.e;
        if (c323210Cey != null) {
            c323210Cey.o = z;
        }
        C327300ClZ c327300ClZ = this.f;
        if (c327300ClZ != null) {
            c327300ClZ.h = z;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_full", z);
        jSONObject.put("identifier", this.c.c);
        ECLiveHybridUtil.enqueueEvent("pdp_screen_status_change", jSONObject);
        if (z) {
            TopRoundFrameLayout topRoundFrameLayout = this.i;
            if (topRoundFrameLayout != null) {
                topRoundFrameLayout.setBorderRadius(0);
            }
            TopRoundFrameLayout topRoundFrameLayout2 = this.p;
            if (topRoundFrameLayout2 != null) {
                topRoundFrameLayout2.setBorderRadius(0);
            }
        }
    }

    @Override // X.InterfaceC327630Cm6
    public final void LIZIZ(float f) {
        C323210Cey c323210Cey = this.e;
        if (c323210Cey != null) {
            C333840Cw7.LIZ.getClass();
            if (C333840Cw7.LIZ()) {
                c323210Cey.setAlpha(RangesKt___RangesKt.coerceAtLeast(0.0f, f));
                c323210Cey.setVisibility(0);
            } else if (f >= 1.0f) {
                c323210Cey.setAlpha(1.0f);
                c323210Cey.setVisibility(0);
            } else {
                c323210Cey.setAlpha(0.0f);
                c323210Cey.setVisibility(8);
            }
        }
        AnchorV4TopNavComponent anchorV4TopNavComponent = this.A;
        if (anchorV4TopNavComponent != null) {
            anchorV4TopNavComponent.LJIILJJIL(f);
        }
        int iCoerceAtLeast = (int) (RangesKt___RangesKt.coerceAtLeast(0.0f, 1.0f - RangesKt___RangesKt.coerceAtLeast(0.0f, f)) * this.F);
        TopRoundFrameLayout topRoundFrameLayout = this.i;
        if (topRoundFrameLayout != null) {
            topRoundFrameLayout.setBorderRadius(iCoerceAtLeast);
        }
        TopRoundFrameLayout topRoundFrameLayout2 = this.p;
        if (topRoundFrameLayout2 != null) {
            topRoundFrameLayout2.setBorderRadius(iCoerceAtLeast);
        }
        InterfaceC327380Clh interfaceC327380Clh = this.s;
        if (interfaceC327380Clh != null) {
            interfaceC327380Clh.LIZIZ(f);
        }
        View view = this.q;
        if (view != null) {
            view.setAlpha(1 - f);
        }
    }

    public final void LJJLJ(String str) {
        C0CTJ c0ctj;
        C324600ChD c324600ChDLJJLJ;
        if (Intrinsics.areEqual(str, "id_recommend")) {
            boolean z = C334320Cwt.LIZ;
            if (C334320Cwt.LJI && C334320Cwt.LIZLLL) {
                InterfaceC327480Clr interfaceC327480Clr = (InterfaceC327480Clr) LJJJLZIJ(InterfaceC327480Clr.class);
                if (interfaceC327480Clr != null) {
                    interfaceC327480Clr.LJIIJJI();
                }
                LJJLIIIJ();
                return;
            }
            LJJLIL();
        }
        RecyclerView recyclerView = this.d;
        Object adapter = null;
        if (recyclerView != null) {
            adapter = recyclerView.getAdapter();
        }
        if ((adapter instanceof C0CTJ) && (c0ctj = (C0CTJ) adapter) != null && (c324600ChDLJJLJ = c0ctj.LJJLJ(str)) != null) {
            this.x = true;
            LJJLIIJ(c324600ChDLJJLJ.LIZ, c324600ChDLJJLJ.LIZIZ);
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [X.0Clk] */
    public final void LJJLIIIJJIZ(boolean z) {
        ViewGroup lightIconsLayout;
        TagsScrollBoxComponentView lightIcons;
        TagsScrollBoxComponentView offscreenIcons;
        ViewGroup darkIconsLayout;
        TagsScrollBoxComponentView darkIcons;
        AnchorV4SearchEditView searchEditView;
        if (z) {
            if (this.A != null) {
                return;
            }
        } else if (this.z != null) {
            return;
        }
        TextView titleView = null;
        if (z) {
            this.z = null;
            final AnchorV4TopNavComponent anchorV4TopNavComponent = new AnchorV4TopNavComponent(this.c, this.g, this.r, this.l);
            final ?? r1 = new InterfaceC327470Clq() { // from class: X.0Clk
                @Override // X.InterfaceC327470Clq
                public final void LIZ() {
                }

                @Override // X.InterfaceC327470Clq
                public final void LIZIZ(int i, String groupId, boolean z2) {
                    Intrinsics.checkNotNullParameter(groupId, "groupId");
                    if (z2) {
                        this.LIZ.LJJLIIIJLJLI(i, groupId);
                    } else {
                        this.LIZ.LJJLIIIJLLLLLLLZ(i, groupId);
                    }
                }
            };
            Lazy lazy = UIUtils.LIZ;
            UIUtils.LIZLLL(new Runnable() { // from class: X.0Clg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AnchorV4TopNavComponent anchorV4TopNavComponent2 = anchorV4TopNavComponent;
                    if (anchorV4TopNavComponent2.LJIIIZ == null) {
                        anchorV4TopNavComponent2.LJIIIZ = new ArrayList();
                    }
                    List<InterfaceC327470Clq> list = anchorV4TopNavComponent.LJIIIZ;
                    if (list != null) {
                        list.add(r1);
                    }
                }
            });
            this.A = anchorV4TopNavComponent;
            return;
        }
        AnchorV4TopNavComponent anchorV4TopNavComponent2 = this.A;
        if (anchorV4TopNavComponent2 != null) {
            anchorV4TopNavComponent2.LIZ.P1 = null;
        }
        this.A = null;
        AnchorV4VM anchorV4VM = this.c;
        C323210Cey c323210Cey = this.e;
        if (c323210Cey != null) {
            lightIconsLayout = c323210Cey.getLightIconsLayout();
        } else {
            lightIconsLayout = null;
        }
        C323210Cey c323210Cey2 = this.e;
        if (c323210Cey2 != null) {
            lightIcons = c323210Cey2.getLightIcons();
        } else {
            lightIcons = null;
        }
        C323210Cey c323210Cey3 = this.e;
        if (c323210Cey3 != null) {
            offscreenIcons = c323210Cey3.getOffscreenIcons();
        } else {
            offscreenIcons = null;
        }
        C323210Cey c323210Cey4 = this.e;
        if (c323210Cey4 != null) {
            darkIconsLayout = c323210Cey4.getDarkIconsLayout();
        } else {
            darkIconsLayout = null;
        }
        C323210Cey c323210Cey5 = this.e;
        if (c323210Cey5 != null) {
            darkIcons = c323210Cey5.getDarkIcons();
        } else {
            darkIcons = null;
        }
        C323210Cey c323210Cey6 = this.e;
        if (c323210Cey6 != null) {
            searchEditView = c323210Cey6.getSearchEditView();
        } else {
            searchEditView = null;
        }
        C323210Cey c323210Cey7 = this.e;
        if (c323210Cey7 != null) {
            titleView = c323210Cey7.getTitleView();
        }
        this.z = new C332240CtX(anchorV4VM, lightIconsLayout, lightIcons, offscreenIcons, darkIconsLayout, darkIcons, searchEditView, titleView, this.f7038m, this, this.n);
    }

    public final void LJJLIIIJL(int i) {
        C325280CiJ c325280CiJLIZ;
        C330400CqZ c330400CqZ;
        C330580Cqr headView;
        C330880CrL c330880CrL;
        int i2 = this.v + i;
        this.v = i2;
        if (i2 < 0) {
            this.v = 0;
        }
        this.c.pl1().LJJIII = this.v;
        if (C334320Cwt.LJ == 1) {
            InterfaceC330420Cqb interfaceC330420CqbMl1 = this.c.ml1();
            View itemView = null;
            if (interfaceC330420CqbMl1 != null) {
                itemView = interfaceC330420CqbMl1.getItemView();
            }
            if ((itemView instanceof C330400CqZ) && (c330400CqZ = (C330400CqZ) itemView) != null && (headView = c330400CqZ.getHeadView()) != null) {
                int i3 = this.v;
                C330910CrO c330910CrO = headView.c;
                int childCount = c330910CrO.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = c330910CrO.getChildAt(i4);
                    if ((childAt instanceof C330880CrL) && (c330880CrL = (C330880CrL) childAt) != null) {
                        c330880CrL.LIZ(i3);
                    }
                }
            }
        }
        LJJL();
        C332240CtX c332240CtX = this.z;
        if (c332240CtX != null) {
            int i5 = this.v;
            InterfaceC327460Clp interfaceC327460Clp = c332240CtX.f1475m;
            if (interfaceC327460Clp != null && (c325280CiJLIZ = interfaceC327460Clp.LIZ()) != null) {
                c325280CiJLIZ.LJFF(i5);
            }
        }
        C323210Cey c323210Cey = this.e;
        if (c323210Cey != null) {
            c323210Cey.LIZJ(this.v);
        }
        InterfaceC327380Clh interfaceC327380Clh = this.s;
        if (interfaceC327380Clh != null) {
            interfaceC327380Clh.onScrolled(this.v);
        }
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            int height = recyclerView.getHeight();
            int i6 = this.v;
            int i7 = (int) (i6 / (height * 0.25f));
            Integer num = this.E;
            if (num == null || num.intValue() != i7) {
                this.E = Integer.valueOf(i7);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("identifier", this.c.c);
                jSONObject.put("containerHeight", height);
                jSONObject.put("distance", i6);
                ECLiveHybridUtil.enqueueEvent("ecom.pdp.scroll", jSONObject);
            }
        }
    }

    @Override // X.InterfaceC327630Cm6
    public final void LJJJJI(C327960Cmd c327960Cmd) {
        String productId;
        String string;
        Object obj;
        String strTakeIfNotEmpty;
        if (c327960Cmd == null) {
            return;
        }
        C323210Cey c323210Cey = this.e;
        if (c323210Cey != null) {
            AnchorV4SearchEditView searchEditView = c323210Cey.getSearchEditView();
            String str = c327960Cmd.LIZ;
            searchEditView.b = c327960Cmd;
            if (str != null && (strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(str)) != null) {
                TextView textView = searchEditView.a;
                if (textView != null) {
                    textView.setText(strTakeIfNotEmpty);
                }
                TextView textView2 = searchEditView.a;
                if (textView2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strTakeIfNotEmpty);
                    sb.append(" 搜索栏");
                    textView2.setContentDescription(StringBuilderCache.release(sb));
                }
            }
            searchEditView.LIZIZ();
        }
        AnchorV4TopNavComponent anchorV4TopNavComponent = this.A;
        if (anchorV4TopNavComponent != null) {
            anchorV4TopNavComponent.LJIILIIL = c327960Cmd;
            anchorV4TopNavComponent.LJ.put("search_key", c327960Cmd.LIZ);
            String sourcePage = null;
            anchorV4TopNavComponent.LIZ(null);
            CommonMeta commonMetaBl1 = anchorV4TopNavComponent.LIZ.bl1();
            if (commonMetaBl1 != null && (productId = commonMetaBl1.getProductId()) != null) {
                LinkedTreeMap<String, Object> linkedTreeMapIm1 = anchorV4TopNavComponent.LIZ.im1();
                if (linkedTreeMapIm1 == null || (obj = linkedTreeMapIm1.get("page_name")) == null || (string = obj.toString()) == null) {
                    string = "";
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(string);
                sb2.append('_');
                CommonMeta commonMetaBl12 = anchorV4TopNavComponent.LIZ.bl1();
                if (commonMetaBl12 != null) {
                    sourcePage = commonMetaBl12.getSourcePage();
                }
                sb2.append(sourcePage);
                String strRelease = StringBuilderCache.release(sb2);
                C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                AnchorV4VM anchorV4VM = anchorV4TopNavComponent.LIZ;
                c326810Ckm.getClass();
                AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                if (anchorV4TrackerImplLIZIZ != null && anchorV4TopNavComponent.LIZ.pl1().LJFF) {
                    anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.mapOf(TuplesKt.to("words_source", "search_bar_outer"), TuplesKt.to("words_content", c327960Cmd.LIZ), TuplesKt.to("impr_id", c327960Cmd.LIZJ), TuplesKt.to("enter_from", "search_product_detail"), TuplesKt.to("enter_from_second", strRelease), TuplesKt.to("group_id", c327960Cmd.LIZIZ), TuplesKt.to("from_gid", productId), TuplesKt.to("enter_group_id", productId));
                    anchorV4TrackerImplLIZIZ.LIZ("trending_words_show", false, "", false, null);
                }
            }
        }
    }

    public final void LJJLIIIJLJLI(int i, String str) {
        this.D = i;
        if (Intrinsics.areEqual(str, "id_recommend")) {
            AnchorV4VM anchorV4VM = this.c;
            if (anchorV4VM.g1 == 0 || C334320Cwt.LIZLLL) {
                C328220Cn3 c328220Cn3Pl1 = anchorV4VM.pl1();
                c328220Cn3Pl1.LJJIIZI = true;
                c328220Cn3Pl1.LJJIIZ = true;
                this.c.pl1().LJIJJ = true;
                this.c.hl1();
            }
        }
        if (ECCoordinatorRecyclerView.f7076t || !Intrinsics.areEqual(str, "id_recommend") || !C334320Cwt.LIZLLL || this.c.pl1().LJIJJLI) {
            LJJLJ(str);
        }
        InterfaceC327190ClO interfaceC327190ClO = this.f7039t;
        if (interfaceC327190ClO != null) {
            interfaceC327190ClO.LJI(str);
        }
        InterfaceC328330CnE interfaceC328330CnE = this.u;
        if (interfaceC328330CnE != null) {
            interfaceC328330CnE.LJI(str);
        }
    }

    public final void LJJLIIJ(int i, int i2) {
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        C327560Clz c327560ClzLJJLIIIIJ = LJJLIIIIJ();
        if (c327560ClzLJJLIIIIJ != null) {
            c327560ClzLJJLIIIIJ.scrollTo(0, 0);
            RecyclerView rvBottom = c327560ClzLJJLIIIIJ.getRvBottom();
            if (rvBottom != null) {
                rvBottom.scrollToPosition(0);
            }
        }
        RecyclerView recyclerView = this.d;
        RecyclerView.LayoutManager layoutManager = null;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        }
        if ((layoutManager instanceof StaggeredGridLayoutManager) && (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager) != null) {
            if (C335350CyY.LIZ()) {
                if (i == 0) {
                    i2 = 0;
                } else {
                    i2 = LJJLI();
                }
            }
            staggeredGridLayoutManager.scrollToPositionWithOffset(i, i2);
        }
        if (i == 0) {
            LJJLIIIJILLIZJL();
        } else {
            if (i <= 0) {
                return;
            }
            LJJLIIIJ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.08cq] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Iterable, java.util.Collection, java.util.List, java.util.List<com.bytedance.android.shopping.anchorv4.dto.ScrollNode>] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
    @Override // X.InterfaceC327630Cm6
    public final void LJJJJLL(List<ScrollNode> list, boolean z) {
        boolean z2;
        Control control = this.c.v;
        int i = 0;
        if (control != null && !control.getGulControl()) {
            z2 = true;
        } else {
            z2 = false;
        }
        ?? arrayList = 0;
        if (z2) {
            if (list != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    if (!Intrinsics.areEqual(((ScrollNode) obj).getId(), "id_recommend")) {
                        arrayList2.add(obj);
                    }
                }
                list = arrayList2;
            } else {
                list = null;
            }
        }
        AnchorV4TopNavComponent anchorV4TopNavComponent = this.A;
        if (anchorV4TopNavComponent == null) {
            C327300ClZ c327300ClZ = this.f;
            if (c327300ClZ != null) {
                if (z) {
                    if (list != null) {
                        arrayList = new ArrayList();
                        for (Object obj2 : list) {
                            if (CollectionsKt___CollectionsKt.contains(C320890CbE.LIZ, ((ScrollNode) obj2).getId())) {
                                arrayList.add(obj2);
                            }
                        }
                    }
                } else {
                    arrayList = list;
                }
                c327300ClZ.f = arrayList;
                if (arrayList != 0 && !arrayList.isEmpty()) {
                    c327300ClZ.setVisibility(0);
                    ?? r0 = c327300ClZ.b;
                    if (r0 != 0) {
                        r0.setupNodes(arrayList);
                        return;
                    }
                    TabLayout tabLayout = c327300ClZ.a;
                    if (tabLayout != null) {
                        tabLayout.removeAllTabs();
                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                        for (Object obj3 : arrayList) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            ScrollNode scrollNode = (ScrollNode) obj3;
                            TabLayout.Tab tabNewTab = tabLayout.newTab();
                            tabNewTab.setText(scrollNode.getName());
                            tabNewTab.setTag(new C327360Clf(i, scrollNode.getId(), scrollNode.getLogName()));
                            tabLayout.addTab(tabNewTab);
                            arrayList3.add(scrollNode);
                            i = i2;
                        }
                        return;
                    }
                    return;
                }
                c327300ClZ.setVisibility(8);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(Boolean.valueOf(z), anchorV4TopNavComponent.LJ.get("collapsed"))) {
            anchorV4TopNavComponent.LJ.put("collapsed", Boolean.valueOf(z));
            anchorV4TopNavComponent.LIZ(null);
        }
    }

    public final void LJJLIIIJLLLLLLLZ(int i, String str) {
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ;
        Boolean boolValueOf;
        AnchorV4ShopAndStoreBusinessMeta businessMeta;
        this.D = i;
        if ((i >= 2 || Intrinsics.areEqual(str, "id_recommend")) && C334320Cwt.LJFF == 0) {
            View view = this.j;
            if (view != null) {
                view.setVisibility(0);
            }
            LongContentLabelComponentView longContentLabelComponentView = this.k;
            if (longContentLabelComponentView != null) {
                longContentLabelComponentView.setVisibility(0);
            }
            C326810Ckm c326810Ckm = C326810Ckm.LIZ;
            AnchorV4VM anchorV4VM = this.c;
            c326810Ckm.getClass();
            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ2 = C326810Ckm.LIZIZ(anchorV4VM);
            if (anchorV4TrackerImplLIZIZ2 != null) {
                anchorV4TrackerImplLIZIZ2.LIZ("back_to_top_button_show", false, "", false, null);
            }
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b8094.c45662.d99516", Boolean.FALSE);
            btmItemBuilder.withView(this.k);
            String strCreateBtmId = btmItemBuilder.createBtmId();
            ShopFloatEntryVO shopFloatEntryVO = this.y;
            if (shopFloatEntryVO != null && (anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(this.c)) != null) {
                Pair[] pairArr = new Pair[4];
                pairArr[0] = TuplesKt.to("entrance_location", "product_detail_float");
                AnchorV4ShopAndStoreMeta meta = shopFloatEntryVO.getMeta();
                String productId = null;
                if (meta != null && (businessMeta = meta.getBusinessMeta()) != null) {
                    boolValueOf = Boolean.valueOf(businessMeta.isStore());
                } else {
                    boolValueOf = null;
                }
                pairArr[1] = TuplesKt.to("store_type", String.valueOf(boolValueOf));
                CommonMeta commonMetaBl1 = this.c.bl1();
                if (commonMetaBl1 != null) {
                    productId = commonMetaBl1.getProductId();
                }
                pairArr[2] = TuplesKt.to("pre_product_id", productId);
                pairArr[3] = TuplesKt.to("btm_id", strCreateBtmId);
                anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.mapOf(pairArr);
                AnchorV4TrackerImpl.LJ(anchorV4TrackerImplLIZIZ, "pdp_module_show");
                anchorV4TrackerImplLIZIZ.LIZ("show_store_entrance", false, "product_detail_float", false, null);
            }
        } else {
            View view2 = this.j;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            LongContentLabelComponentView longContentLabelComponentView2 = this.k;
            if (longContentLabelComponentView2 != null) {
                longContentLabelComponentView2.setVisibility(8);
            }
        }
        InterfaceC327190ClO interfaceC327190ClO = this.f7039t;
        if (interfaceC327190ClO != null) {
            interfaceC327190ClO.LJI(str);
        }
        InterfaceC328330CnE interfaceC328330CnE = this.u;
        if (interfaceC328330CnE != null) {
            interfaceC328330CnE.LJI(str);
        }
    }

    public final void LJJLJLI(StaggeredGridLayoutManager staggeredGridLayoutManager, boolean z) {
        C0CTJ c0ctj;
        ISlcAdapterItem iSlcAdapterItemLJJLJLI;
        int iLJJLI;
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        InterfaceC327480Clr interfaceC327480Clr = (InterfaceC327480Clr) LJJJLZIJ(InterfaceC327480Clr.class);
        if (interfaceC327480Clr != null && interfaceC327480Clr.LJJIII()) {
            return;
        }
        int i = staggeredGridLayoutManager.findFirstVisibleItemPositions(this.w)[0];
        if (i == 0) {
            C327560Clz c327560ClzLJJLIIIIJ = LJJLIIIIJ();
            if (c327560ClzLJJLIIIIJ != null && !c327560ClzLJJLIIIIJ.LJFF()) {
                C327560Clz c327560ClzLJJLIIIIJ2 = LJJLIIIIJ();
                if (c327560ClzLJJLIIIIJ2 != null) {
                    iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(c327560ClzLJJLIIIIJ2);
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = 0;
                }
                this.v = iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
            } else {
                View viewFindViewByPosition = staggeredGridLayoutManager.findViewByPosition(i);
                if (viewFindViewByPosition != null) {
                    this.v = Math.abs(viewFindViewByPosition.getTop());
                }
            }
        }
        if (z) {
            int i2 = staggeredGridLayoutManager.findLastVisibleItemPositions(this.w)[0];
            if (i <= i2) {
                while (true) {
                    View viewFindViewByPosition2 = staggeredGridLayoutManager.findViewByPosition(i);
                    if (viewFindViewByPosition2 != null) {
                        int bottom = viewFindViewByPosition2.getBottom();
                        if (C335350CyY.LIZ()) {
                            iLJJLI = LJJLI();
                        } else {
                            C327300ClZ.i.getClass();
                            iLJJLI = C327300ClZ.k;
                        }
                        if (bottom > iLJJLI) {
                            break;
                        }
                    }
                    if (i == i2) {
                        break;
                    } else {
                        i++;
                    }
                }
                i = -1;
            } else {
                i = -1;
            }
        }
        RecyclerView recyclerView = this.d;
        Object adapter = null;
        if (recyclerView != null) {
            adapter = recyclerView.getAdapter();
        }
        if ((adapter instanceof C0CTJ) && (c0ctj = (C0CTJ) adapter) != null && (iSlcAdapterItemLJJLJLI = c0ctj.LJJLJLI(i)) != null) {
            C327300ClZ c327300ClZ = this.f;
            if (c327300ClZ != null) {
                c327300ClZ.setDockTab(iSlcAdapterItemLJJLJLI);
            }
            AnchorV4TopNavComponent anchorV4TopNavComponent = this.A;
            if (anchorV4TopNavComponent != null) {
                anchorV4TopNavComponent.LIZJ(iSlcAdapterItemLJJLJLI);
            }
        }
    }

    @Override // X.InterfaceC327630Cm6
    public final void LJJ(final TopRightControlsVO topRightControlsVO, TopNavVO topNavVO) {
        boolean z;
        CommonMeta commonMetaBl1;
        List<TextWithOneIconElement> buttonList;
        TagsScrollBoxComponent lightElements;
        List<TextWithOneIconElement> buttonList2;
        CommonMeta commonMetaBl12;
        String searchPageSchema;
        int i;
        C334970Cxw c334970CxwLIZ = C328290CnA.LIZ(this.c);
        if (c334970CxwLIZ != null && c334970CxwLIZ.LJI) {
            c334970CxwLIZ.LIZIZ.LJIIIIZZ = Long.valueOf(System.currentTimeMillis());
        }
        AnchorV4TopNavComponent anchorV4TopNavComponent = this.A;
        if (anchorV4TopNavComponent != null) {
            anchorV4TopNavComponent.LIZ(topNavVO);
        }
        final C332240CtX c332240CtX = this.z;
        if (c332240CtX != null) {
            if (topRightControlsVO == null) {
                ViewGroup viewGroup = c332240CtX.e;
                if (viewGroup != null) {
                    viewGroup.setVisibility(8);
                }
                C333840Cw7.LIZ.getClass();
                if (C333840Cw7.LIZ()) {
                    ViewGroup viewGroup2 = c332240CtX.b;
                    if (viewGroup2 != null) {
                        viewGroup2.setVisibility(0);
                    }
                    C323260Cf3 c323260Cf3 = c332240CtX.g;
                    if (c323260Cf3 != null) {
                        c323260Cf3.setVisibility(0);
                    }
                    TagsScrollBoxComponentView tagsScrollBoxComponentView = c332240CtX.c;
                    if (tagsScrollBoxComponentView != null) {
                        tagsScrollBoxComponentView.LIZ(new TagsScrollBoxComponent(null, null, 7, 0, CollectionsKt__CollectionsKt.listOf((Object[]) new TextWithOneIconElement[]{new TextWithOneIconElement(null, new Background(null, new Radius(20, 20, 20, 20), new Padding(7, 7, 7, 7), null, null, null, null), new ImageModel(null, new LocalImage("wire_frame_head_icon_block", 20, 20), null, 0, null, null, null), null, null, 1, 1, null, null, 0, null, null, null, null, true, null), new TextWithOneIconElement(null, new Background(null, new Radius(20, 20, 20, 20), new Padding(7, 7, 7, 7), null, null, null, null), new ImageModel(null, new LocalImage("wire_frame_head_icon_block", 20, 20), null, 0, null, null, null), null, null, 1, 1, null, null, 0, null, null, null, null, true, null)}), false, 0, null, null, null), null, false, null);
                        i = 8;
                    } else {
                        i = 8;
                    }
                } else {
                    ViewGroup viewGroup3 = c332240CtX.b;
                    i = 8;
                    if (viewGroup3 != null) {
                        viewGroup3.setVisibility(8);
                    }
                    C323260Cf3 c323260Cf32 = c332240CtX.g;
                    if (c323260Cf32 != null) {
                        c323260Cf32.setVisibility(8);
                    }
                }
                TextView textView = c332240CtX.h;
                if (textView != null) {
                    textView.setVisibility(i);
                }
            } else {
                c332240CtX.l = topRightControlsVO;
                if (ECAppInfoService.INSTANCE.isSaas() && ((commonMetaBl12 = c332240CtX.a.bl1()) == null || (searchPageSchema = commonMetaBl12.getSearchPageSchema()) == null || searchPageSchema.length() == 0)) {
                    z = true;
                } else {
                    z = false;
                }
                CommonMeta commonMetaBl13 = c332240CtX.a.bl1();
                if ((commonMetaBl13 != null && commonMetaBl13.getThirdParty()) || (((commonMetaBl1 = c332240CtX.a.bl1()) != null && commonMetaBl1.isLuban()) || z)) {
                    C323260Cf3 c323260Cf33 = c332240CtX.g;
                    if (c323260Cf33 != null) {
                        c323260Cf33.setVisibility(4);
                    }
                    C323260Cf3 c323260Cf34 = c332240CtX.g;
                    if (c323260Cf34 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c323260Cf34, null);
                    }
                    TextView textView2 = c332240CtX.h;
                    if (textView2 != null) {
                        textView2.setVisibility(0);
                    }
                } else {
                    C323260Cf3 c323260Cf35 = c332240CtX.g;
                    if (c323260Cf35 != null) {
                        c323260Cf35.setVisibility(0);
                    }
                    TextView textView3 = c332240CtX.h;
                    if (textView3 != null) {
                        textView3.setVisibility(8);
                    }
                }
                if (C337140D3l.LIZJ() && !c332240CtX.a.P2.LIZ) {
                    ViewGroup viewGroup4 = c332240CtX.e;
                    if (viewGroup4 != null) {
                        viewGroup4.setVisibility(8);
                    }
                    ViewGroup viewGroup5 = c332240CtX.b;
                    if (viewGroup5 != null) {
                        viewGroup5.setVisibility(8);
                    }
                    TagsScrollBoxComponent darkElements = topRightControlsVO.getDarkElements();
                    if (darkElements != null && (buttonList = darkElements.getButtonList()) != null && !buttonList.isEmpty() && (lightElements = topRightControlsVO.getLightElements()) != null && (buttonList2 = lightElements.getButtonList()) != null && !buttonList2.isEmpty()) {
                        if (!c332240CtX.a.sl1().LIZ) {
                            PdpTaskManager pdpTaskManager = c332240CtX.a.P2;
                            C0D3Q c0d3q = new C0D3Q() { // from class: X.0Clj
                                @Override // X.C0D3Q
                                public final void LIZLLL() {
                                    c332240CtX.LIZ(topRightControlsVO);
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }
                            };
                            TransmitHandler transmitHandler = PdpTaskManager.LJIIJ;
                            pdpTaskManager.LJII(c0d3q, false);
                        } else {
                            C333840Cw7.LIZ.getClass();
                            if (C333840Cw7.LIZ()) {
                                ViewGroup viewGroup6 = c332240CtX.b;
                                if (viewGroup6 != null) {
                                    viewGroup6.setVisibility(0);
                                }
                                TagsScrollBoxComponentView tagsScrollBoxComponentView2 = c332240CtX.c;
                                if (tagsScrollBoxComponentView2 != null) {
                                    tagsScrollBoxComponentView2.LIZ(topRightControlsVO.getLightElements(), topRightControlsVO.getShowExtraElement(), false, null);
                                }
                            } else {
                                ViewGroup viewGroup7 = c332240CtX.e;
                                if (viewGroup7 != null) {
                                    viewGroup7.setVisibility(0);
                                }
                                TagsScrollBoxComponentView tagsScrollBoxComponentView3 = c332240CtX.f;
                                if (tagsScrollBoxComponentView3 != null) {
                                    tagsScrollBoxComponentView3.LIZ(topRightControlsVO.getDarkElements(), topRightControlsVO.getShowExtraElement(), false, null);
                                }
                            }
                            PdpTaskManager pdpTaskManager2 = c332240CtX.a.P2;
                            C0D3Q c0d3q2 = new C0D3Q() { // from class: X.0CiW
                                @Override // X.C0D3Q
                                public final void LIZLLL() {
                                    List<TextWithOneIconElement> buttonList3;
                                    String id;
                                    String id2;
                                    C333840Cw7.LIZ.getClass();
                                    if (!C333840Cw7.LIZ()) {
                                        ViewGroup viewGroup8 = c332240CtX.b;
                                        if (viewGroup8 != null) {
                                            viewGroup8.setVisibility(0);
                                        }
                                        TagsScrollBoxComponentView tagsScrollBoxComponentView4 = c332240CtX.c;
                                        if (tagsScrollBoxComponentView4 != null) {
                                            tagsScrollBoxComponentView4.LIZ(topRightControlsVO.getLightElements(), topRightControlsVO.getShowExtraElement(), false, null);
                                        }
                                    }
                                    ArrayList arrayList = null;
                                    TagsScrollBoxComponent tagsScrollBoxComponent = new TagsScrollBoxComponent(null, null, 0, 0, null, false, 0, null, null, null);
                                    TopRightControlsVO topRightControlsVO2 = topRightControlsVO;
                                    C332240CtX c332240CtX2 = c332240CtX;
                                    TagsScrollBoxComponent lightElements2 = topRightControlsVO2.getLightElements();
                                    TopRightControlsMeta topRightMeta = null;
                                    if (lightElements2 != null && (buttonList3 = lightElements2.getButtonList()) != null) {
                                        arrayList = new ArrayList();
                                        for (Object obj : buttonList3) {
                                            TextWithOneIconElement textWithOneIconElement = (TextWithOneIconElement) obj;
                                            Action action = textWithOneIconElement.getAction();
                                            if (action != null) {
                                                id = action.getId();
                                            } else {
                                                id = null;
                                            }
                                            if (!Intrinsics.areEqual(id, "action_share")) {
                                                Action action2 = textWithOneIconElement.getAction();
                                                if (action2 != null) {
                                                    id2 = action2.getId();
                                                } else {
                                                    id2 = null;
                                                }
                                                if (Intrinsics.areEqual(id2, "action_collect")) {
                                                }
                                            }
                                            arrayList.add(obj);
                                        }
                                    }
                                    tagsScrollBoxComponent.setButtonList(arrayList);
                                    TagsScrollBoxComponentView tagsScrollBoxComponentView5 = c332240CtX2.d;
                                    if (tagsScrollBoxComponentView5 != null) {
                                        tagsScrollBoxComponentView5.LIZ(tagsScrollBoxComponent, null, false, null);
                                    }
                                    C332240CtX c332240CtX3 = c332240CtX;
                                    TagsScrollBoxComponentView tagsScrollBoxComponentView6 = c332240CtX3.c;
                                    TagsScrollBoxComponent lightElements3 = topRightControlsVO.getLightElements();
                                    TopRightControlsVO topRightControlsVO3 = c332240CtX.l;
                                    if (topRightControlsVO3 != null) {
                                        topRightMeta = topRightControlsVO3.getTopRightMeta();
                                    }
                                    C332240CtX c332240CtX4 = c332240CtX;
                                    C325320CiN c325320CiN = new C325320CiN(tagsScrollBoxComponentView6, lightElements3, topRightMeta, c332240CtX4.k, c332240CtX4.a);
                                    Iterator<T> it = c325320CiN.LIZJ.iterator();
                                    while (it.hasNext()) {
                                        ((InterfaceC325420CiX) it.next()).LIZ();
                                    }
                                    c332240CtX3.f1475m = c325320CiN;
                                    C332240CtX c332240CtX5 = c332240CtX;
                                    TagsScrollBoxComponentView tagsScrollBoxComponentView7 = c332240CtX5.c;
                                    if (tagsScrollBoxComponentView7 != null) {
                                        ExtensionsKt.LJ(tagsScrollBoxComponentView7, c332240CtX5);
                                    }
                                    C332240CtX c332240CtX6 = c332240CtX;
                                    TagsScrollBoxComponentView tagsScrollBoxComponentView8 = c332240CtX6.f;
                                    if (tagsScrollBoxComponentView8 != null) {
                                        ExtensionsKt.LJ(tagsScrollBoxComponentView8, c332240CtX6);
                                    }
                                    C332240CtX c332240CtX7 = c332240CtX;
                                    TagsScrollBoxComponentView tagsScrollBoxComponentView9 = c332240CtX7.d;
                                    if (tagsScrollBoxComponentView9 != null) {
                                        ExtensionsKt.LJ(tagsScrollBoxComponentView9, c332240CtX7);
                                    }
                                    VisibleLogManager.LIZ(c332240CtX.a.tm1(), c332240CtX, topRightControlsVO);
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }
                            };
                            TransmitHandler transmitHandler2 = PdpTaskManager.LJIIJ;
                            pdpTaskManager2.LJII(c0d3q2, false);
                        }
                    }
                } else {
                    c332240CtX.LIZ(topRightControlsVO);
                }
            }
        }
        if (c334970CxwLIZ != null && c334970CxwLIZ.LJI) {
            c334970CxwLIZ.LIZIZ.LJIIIZ = Long.valueOf(System.currentTimeMillis());
        }
    }

    @Override // X.InterfaceC327630Cm6
    public final void LJJIJIIJI(boolean z, C323210Cey c323210Cey, C327300ClZ c327300ClZ, C325960CjP c325960CjP) {
        if (z) {
            this.e = null;
            this.f = null;
            this.g = c325960CjP;
        } else {
            this.e = c323210Cey;
            this.f = c327300ClZ;
            this.g = null;
            LJJLIIIJJI();
        }
        LJJLIIIJJIZ(z);
    }

    public TabBindAndScrollReactComponent(AnchorV4VM anchorV4VM, RecyclerView recyclerView, C323210Cey c323210Cey, C327300ClZ c327300ClZ, C325960CjP c325960CjP, View view, TopRoundFrameLayout topRoundFrameLayout, View view2, LongContentLabelComponentView longContentLabelComponentView, InterfaceC327280ClX interfaceC327280ClX, ViewGroup viewGroup, Lifecycle lifecycle, View view3, TopRoundFrameLayout topRoundFrameLayout2, View view4, SlcContext slcContext, InterfaceC327380Clh interfaceC327380Clh, InterfaceC327190ClO interfaceC327190ClO, InterfaceC328330CnE interfaceC328330CnE) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.c = anchorV4VM;
        this.d = recyclerView;
        this.e = c323210Cey;
        this.f = c327300ClZ;
        this.g = c325960CjP;
        this.h = view;
        this.i = topRoundFrameLayout;
        this.j = view2;
        this.k = longContentLabelComponentView;
        this.l = interfaceC327280ClX;
        this.f7038m = viewGroup;
        this.n = lifecycle;
        this.o = view3;
        this.p = topRoundFrameLayout2;
        this.q = view4;
        this.r = slcContext;
        this.s = interfaceC327380Clh;
        this.f7039t = interfaceC327190ClO;
        this.u = interfaceC328330CnE;
        this.w = new int[2];
        this.B = LazyKt__LazyJVMKt.lazy(new Function0<PendantsComponent>() { // from class: com.bytedance.android.shopping.anchorv4.components.TabBindAndScrollReactComponent$pendantsComponent$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ PendantsComponent invoke() {
                TabBindAndScrollReactComponent tabBindAndScrollReactComponent = this.this$0;
                return new PendantsComponent(tabBindAndScrollReactComponent.f7038m, tabBindAndScrollReactComponent.c);
            }
        });
        InterfaceC328350CnG interfaceC328350CnG = new InterfaceC328350CnG() { // from class: X.0CfO
            @Override // X.InterfaceC328350CnG
            public final void j3(int i, Bitmap bitmap) {
            }

            @Override // X.InterfaceC328350CnG
            public final void l3(int i) {
            }

            @Override // X.InterfaceC328350CnG
            public final void i3() {
                C323210Cey c323210Cey2 = this.LIZ.e;
                if (c323210Cey2 != null) {
                    c323210Cey2.LIZIZ();
                }
            }

            @Override // X.InterfaceC328350CnG
            public final void k3(boolean z) {
                C327330Clc c327330Clc = TabBindAndScrollReactComponent.H;
                TabBindAndScrollReactComponent tabBindAndScrollReactComponent = this.LIZ;
                RecyclerView recyclerView2 = tabBindAndScrollReactComponent.d;
                AnchorV4VM anchorV4VM2 = tabBindAndScrollReactComponent.c;
                boolean z2 = anchorV4VM2.M;
                c327330Clc.getClass();
                C327330Clc.LIZ(z, recyclerView2, z2, anchorV4VM2);
            }

            @Override // X.InterfaceC328350CnG
            public final void h3(int i, Bitmap bitmap) {
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            }

            @Override // X.InterfaceC328350CnG
            public final void m3(boolean z, boolean z2, Integer num, Integer num2) {
                C323210Cey c323210Cey2 = this.LIZ.e;
                if (c323210Cey2 != null) {
                    c323210Cey2.LIZ(z, z2, num, num2);
                }
            }
        };
        this.F = C357840Dtj.LIZIZ(20);
        this.G = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(290));
        LJJLIIIJJI();
        LJJLIIIJJIZ(anchorV4VM.g2.LIZLLL());
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new View.OnClickListener() { // from class: X.04mm
                @Override // android.view.View.OnClickListener
                public final void onClick(View view5) {
                    ViewEventTracker.onViewClick(view5);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view5);
                    } else {
                        OperateMonitor.onClick(view5, ViewOnClickListenerC1242104mm.class.getName());
                        LIZ(this, view5);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1242104mm viewOnClickListenerC1242104mm, View view5) {
                    String simpleName;
                    viewOnClickListenerC1242104mm.a.LJJJJZ();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1242104mm.toString());
                            sb.append(',');
                            if (view5 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view5.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.com7.TabBindAndScrollReactComponent$1", "com_bytedance_android_shopping_anchorv4_components_TabBindAndScrollReactComponent$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        anchorV4VM.vm1(this);
        anchorV4VM.um1(this);
        anchorV4VM.C1 = new AnonymousClass2(this);
        ((ArrayList) anchorV4VM.H1).add(interfaceC328350CnG);
        if (C335370Cya.LIZ() && view4 != null) {
            view4.setVisibility(0);
        }
        final C327560Clz c327560ClzLJJLIIIIJ = LJJLIIIIJ();
        if (c327560ClzLJJLIIIIJ != null) {
            c327560ClzLJJLIIIIJ.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: X.0Clb
                @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
                public final void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
                    StaggeredGridLayoutManager staggeredGridLayoutManager;
                    Intrinsics.checkNotNullParameter(nestedScrollView, "<unused var>");
                    if (!c327560ClzLJJLIIIIJ.LJFF()) {
                        this.LJJLIIIJL(i2 - i4);
                    }
                    InterfaceC327480Clr interfaceC327480Clr = (InterfaceC327480Clr) this.LJJJLZIJ(InterfaceC327480Clr.class);
                    if (interfaceC327480Clr != null && interfaceC327480Clr.LJJIII()) {
                        TabBindAndScrollReactComponent tabBindAndScrollReactComponent = this;
                        C327300ClZ c327300ClZ2 = tabBindAndScrollReactComponent.f;
                        if (c327300ClZ2 != null) {
                            c327300ClZ2.setDockTab((BaseSlcAdapterItem) tabBindAndScrollReactComponent.G.getValue());
                        }
                        TabBindAndScrollReactComponent tabBindAndScrollReactComponent2 = this;
                        AnchorV4TopNavComponent anchorV4TopNavComponent = tabBindAndScrollReactComponent2.A;
                        if (anchorV4TopNavComponent != null) {
                            anchorV4TopNavComponent.LIZJ((BaseSlcAdapterItem) tabBindAndScrollReactComponent2.G.getValue());
                            return;
                        }
                        return;
                    }
                    TabBindAndScrollReactComponent tabBindAndScrollReactComponent3 = this;
                    if (!tabBindAndScrollReactComponent3.x) {
                        RecyclerView recyclerView2 = tabBindAndScrollReactComponent3.d;
                        RecyclerView.LayoutManager layoutManager = null;
                        if (recyclerView2 != null) {
                            layoutManager = recyclerView2.getLayoutManager();
                        }
                        if ((layoutManager instanceof StaggeredGridLayoutManager) && (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager) != null) {
                            this.LJJLJLI(staggeredGridLayoutManager, true);
                        }
                    }
                    this.x = false;
                }
            });
            c327560ClzLJJLIIIIJ.setCoverAreaHeight(new ALambdaS838S0100000_7(this, 290));
        }
    }
}

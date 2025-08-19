package com.bytedance.locallife.pdp.view;

import X.C028N;
import X.C0XNL;
import X.C1189750gxO;
import X.C1299110jnm;
import X.C1539820q41;
import X.C16GP;
import X.C16OB;
import X.C16P8;
import X.C16RG;
import X.C16SN;
import X.C1878450ysC;
import X.C20709715u8;
import X.C207611165u;
import X.C20817416Rl;
import X.C20817616Rn;
import X.C20818716Ry;
import X.InterfaceC1492840oqF;
import X.InterfaceC1914290zo0;
import X.InterfaceC1916910zsE;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS79S0100000_42;
import Y.AObjectS179S0100000_42;
import Y.AObserverS238S0100000_4;
import Y.AObserverS271S0100000_42;
import Y.ASListenerS14S0200000_42;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.locallife.ability.model.AbilityEnum;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.cube.api.model.PublishEvent;
import com.bytedance.locallife.cube.api.model.PublishEventKt;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.locallife.pdp.container.GoodsDetailBizContainerFragment;
import com.bytedance.locallife.pdp.view.MenuGoodsHeaderView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.tabs.TabLayout;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class MenuGoodsHeaderView extends BaseDitoView<C16P8> {
    public SimpleDraweeView A;
    public SimpleDraweeView B;
    public SimpleDraweeView C;
    public final boolean C1;
    public SimpleDraweeView D;
    public TabLayout E;
    public final C16RG F;
    public final C16OB G;
    public final Uri H;
    public boolean H0;
    public final boolean H1;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public String f8029J;
    public int K;
    public float L;
    public int L0;
    public boolean L1;
    public final Set<String> M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f8030O;
    public boolean P;
    public int P0;
    public final Lazy P1;
    public boolean Q;
    public int R;
    public String S;
    public String T;
    public final C20709715u8 T1;
    public String U;
    public boolean V;
    public String V0;
    public final AObjectS179S0100000_42 V1;
    public boolean W;
    public boolean b1;
    public boolean g1;
    public TabLayout p1;
    public C1189750gxO u1;
    public View v;
    public boolean v1;
    public View w;
    public LinearLayout x;
    public boolean x1;
    public TabLayout y;
    public final Lazy y1;
    public DuxTextView z;

    private final Function1<View, Unit> getSearchBtnClickHandler() {
        return new ALambdaS926S0100000_42(this, 142);
    }

    private final InterfaceC1492840oqF getAbilityService() {
        return (InterfaceC1492840oqF) this.y1.getValue();
    }

    public final ObjectAnimator getMAnimator() {
        Object value = this.P1.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-mAnimator>(...)");
        return (ObjectAnimator) value;
    }

    private final boolean getSessionChangedWhenBindData() {
        String traceSessionId = this.F.getTraceSessionId();
        boolean z = !Intrinsics.areEqual(traceSessionId, this.V0);
        this.V0 = traceSessionId;
        return z;
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJJI() {
        super.LJJJI();
        getDataCenter().LJJJJLL().removeObserver(this.V1);
    }

    public final void LJJJJL() {
        if (this.N) {
            return;
        }
        this.N = true;
        this.G.LIZIZ("project_detail_nav_bar_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("bar_name", getTitleTabStr())));
    }

    public final void LJJJJZ() {
        C16SN c16snLIZJ;
        C20817416Rl c20817416RlLJIILL;
        C20817616Rn c20817616RnLIZ;
        String strLIZ;
        C16P8 model = getModel();
        if (model != null && (c16snLIZJ = model.LIZJ()) != null && (c20817416RlLJIILL = c16snLIZJ.LJIILL()) != null && (c20817616RnLIZ = c20817416RlLJIILL.LIZ()) != null && (strLIZ = c20817616RnLIZ.LIZ()) != null) {
            this.P0 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZ);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        setBackground(null);
    }

    public final void LJJJLZIJ() {
        Activity activity;
        Context context = getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            ImmersionBar immersionBarWith = ImmersionBar.with(activity);
            immersionBarWith.autoDarkModeEnable(false);
            immersionBarWith.statusBarColor(R.color.Transparent);
            immersionBarWith.statusBarDarkFont(true);
            immersionBarWith.fitsSystemWindows(false);
            immersionBarWith.init();
        }
    }

    public final void LJJJZ() {
        C16SN c16snLIZJ;
        C20817416Rl c20817416RlLJIILL;
        C20817616Rn c20817616RnLIZLLL;
        String strLIZ;
        C16P8 model = getModel();
        if (model != null && (c16snLIZJ = model.LIZJ()) != null && (c20817416RlLJIILL = c16snLIZJ.LJIILL()) != null && (c20817616RnLIZLLL = c20817416RlLJIILL.LIZLLL()) != null && (strLIZ = c20817616RnLIZLLL.LIZ()) != null) {
            this.P0 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZ);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        setBackground(null);
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        C207611165u.LIZJ(this);
        if (getContext() instanceof Activity) {
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            ImmersionBar.with((Activity) context).destroy();
        }
        EventCenter.unregisterJsEventSubscriber("delivery_goods_detail_collect_button_intent_result", this.T1);
    }

    private final String getTitleTabStr() {
        C16SN c16snLIZJ;
        List<C20818716Ry> listLJIILJJIL;
        String strLIZ;
        StringBuilder sb = new StringBuilder();
        C16P8 model = getModel();
        if (model != null && (c16snLIZJ = model.LIZJ()) != null && (listLJIILJJIL = c16snLIZJ.LJIILJJIL()) != null) {
            for (C20818716Ry c20818716Ry : listLJIILJJIL) {
                if (sb.length() > 0) {
                    sb.append(',');
                }
                if (c20818716Ry != null) {
                    strLIZ = c20818716Ry.LIZ();
                } else {
                    strLIZ = null;
                }
                if (C028N.LIZ(strLIZ)) {
                    sb.append(strLIZ);
                }
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "stringBuilder.toString()");
        return string;
    }

    public final String getLifeHomepageFreshType() {
        boolean z;
        Map<String, String> mapLIZ = this.G.LIZ();
        String str = mapLIZ.get("poi_enter_page");
        boolean z2 = false;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            str = mapLIZ.get("enter_from");
        }
        String strR6 = HostServiceUtilsKt.LJJIJL().R6(str);
        if (strR6 != null) {
            if (strR6.length() > 0) {
                z2 = true;
            }
            if (z2) {
                return strR6;
            }
        }
        String str2 = mapLIZ.get("life_extra_info");
        if (str2 != null) {
            try {
                return new JSONObject(str2).optString("life_homepage_fresh_type");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.pd.v.men6", "glifhomfre2ty", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Result.m1865boximpl(objCreateFailure);
                return null;
            }
        }
        return null;
    }

    public final void LJJL() throws Throwable {
        C16SN c16sn;
        List<C20818716Ry> listLJIILJJIL;
        String strLIZ;
        String strLIZIZ;
        boolean z;
        int iLIZ;
        int iLIZ2;
        String strLIZIZ2;
        String strLIZ2;
        TabLayout tabLayout = this.p1;
        if (tabLayout == null) {
            return;
        }
        tabLayout.removeAllTabs();
        tabLayout.setTabGravity(!this.Q ? 1 : 0);
        tabLayout.setTabMode(1);
        BaseDitoModel model = getModel();
        if (model != null && (c16sn = (C16SN) model.LIZJ()) != null && (listLJIILJJIL = c16sn.LJIILJJIL()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJIILJJIL) {
                C20818716Ry c20818716Ry = (C20818716Ry) obj;
                if (c20818716Ry != null && (strLIZIZ2 = c20818716Ry.LIZIZ()) != null && C028N.LIZ(strLIZIZ2) && (strLIZ2 = c20818716Ry.LIZ()) != null && C028N.LIZ(strLIZ2) && !this.M.contains(c20818716Ry.LIZ())) {
                    arrayList.add(obj);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size = arrayList.size();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                C20818716Ry c20818716Ry2 = (C20818716Ry) arrayList.get(i2);
                if (c20818716Ry2 != null && (strLIZ = c20818716Ry2.LIZ()) != null && (strLIZIZ = c20818716Ry2.LIZIZ()) != null) {
                    TabLayout.Tab tabNewTab = tabLayout.newTab();
                    tabNewTab.setTag(strLIZ);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.F.getFragment().getContext()), R.layout.__res_0x7f0d2d29, this, false);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ViewGroup.LayoutParams(-2, -2));
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0tf_res_0x7f0aae86);
                    textView.setText(strLIZIZ);
                    if (C1878450ysC.LIZJ(getContext(), C1539820q41.LIZIZ() * 1.0f) < C1299110jnm.LIZ(350)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        iLIZ = 0;
                        iLIZ2 = 0;
                    } else {
                        iLIZ = (int) C1299110jnm.LIZ(2);
                        iLIZ2 = (int) C1299110jnm.LIZ(2);
                    }
                    textView.setPadding(iLIZ, 0, iLIZ2, 0);
                    tabNewTab.setCustomView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    tabLayout.addTab(tabNewTab, false);
                    linkedHashMap.put(strLIZ, Integer.valueOf(i));
                    i++;
                }
            }
            RecyclerView recyclerViewRc = this.F.rc();
            if (recyclerViewRc != null) {
                recyclerViewRc.setOnScrollListener(new ASListenerS14S0200000_42(this, linkedHashMap, 6));
            }
            TabLayout tabLayout2 = this.p1;
            if (tabLayout2 != null) {
                tabLayout2.setOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: X.16Rd
                    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                    public final void onTabReselected(TabLayout.Tab tab) {
                        onTabSelected(tab);
                    }

                    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                    public final void onTabUnselected(TabLayout.Tab tab) {
                        View customView;
                        TextView textView2;
                        if (tab != null && (customView = tab.getCustomView()) != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id._0tf_res_0x7f0aae86)) != null) {
                            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#66161823"));
                            textView2.setTypeface(null, 0);
                        }
                    }

                    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                    public final void onTabSelected(TabLayout.Tab tab) {
                        View customView;
                        TextView textView2;
                        Object tag;
                        Object tag2;
                        MenuGoodsHeaderView menuGoodsHeaderView = this.a;
                        if (menuGoodsHeaderView.g1) {
                            C16OB c16ob = menuGoodsHeaderView.G;
                            if (tab != null) {
                                tag = tab.getTag();
                            } else {
                                tag = null;
                            }
                            if (!(tag instanceof String) || tag == null) {
                                tag = "";
                            }
                            c16ob.LIZIZ("project_detail_nav_bar_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_type", tag)));
                            this.a.b1 = true;
                            Pair[] pairArr = new Pair[3];
                            pairArr[0] = TuplesKt.to("eventName", "top_model");
                            pairArr[1] = TuplesKt.to("offset", 8);
                            Pair[] pairArr2 = new Pair[2];
                            pairArr2[0] = TuplesKt.to("trace_session_id", this.a.F.getTraceSessionId());
                            if (tab != null) {
                                tag2 = tab.getTag();
                            } else {
                                tag2 = null;
                            }
                            pairArr2[1] = TuplesKt.to("component_name", tag2);
                            pairArr[2] = TuplesKt.to("params", MapsKt__MapsKt.hashMapOf(pairArr2));
                            C207611165u.LIZ(new PublishEvent(MapsKt__MapsKt.hashMapOf(pairArr)));
                        }
                        if (tab != null && (customView = tab.getCustomView()) != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id._0tf_res_0x7f0aae86)) != null) {
                            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                            textView2.setTypeface(null, 1);
                        }
                        this.a.g1 = true;
                    }
                });
            }
            RecyclerView recyclerViewRc2 = this.F.rc();
            if (recyclerViewRc2 != null) {
                LJJLIIIIJ(recyclerViewRc2, linkedHashMap);
            }
        }
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onCreate() throws Throwable {
        View viewLIZ;
        String str;
        boolean zBooleanValue;
        Boolean bool;
        Boolean bool2;
        List<String> listLJI;
        super.onCreate();
        boolean zBooleanValue2 = false;
        if (this.L1 && ((listLJI = HostServiceUtilsKt.LJJJJJL().LJI()) == null || listLJI.isEmpty())) {
            this.L1 = false;
        }
        C207611165u.LIZIZ(this);
        InterfaceC1914290zo0 interfaceC1914290zo0Ih = this.F.ih();
        View view = null;
        if (interfaceC1914290zo0Ih != null) {
            try {
                viewLIZ = interfaceC1914290zo0Ih.LIZ(R.layout.__res_0x7f0d2d57);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.pd.v.men6", "oc", "java/lang/Exception", ProfileManager.VERSION);
                HostServiceUtilsKt.LIZ().LIZIZ(e);
            }
            if (viewLIZ == null) {
                viewLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2d57, this, false);
            }
        } else {
            viewLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2d57, this, false);
        }
        addView(viewLIZ);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j60);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.goods_detail_search_bar)");
        this.v = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.status_bar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(R.id.status_bar)");
        this.w = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j64);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(R.id.goods_header_container)");
        this.x = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j6z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(R.id.goods_…il_full_title_tab_layout)");
        this.y = (TabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j61);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(R.id.goods_detail_title)");
        this.z = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._04z_res_0x7f0ab057);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(R.id.trade_product_detail_back)");
        this.A = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._040_res_0x7f0ab058);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(R.id.trade_product_search)");
        this.B = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._04w_res_0x7f0ab054);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(R.id.trade_product_collect)");
        this.C = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._042_res_0x7f0ab05a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(R.id.trade_product_share)");
        this.D = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j62);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(R.id.goods_detail_title_tab_layout)");
        this.E = (TabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View view2 = this.v;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("goods_detail_search_bar");
            view2 = null;
        }
        this.u1 = new C1189750gxO(view2);
        View view3 = this.w;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status_bar");
            view3 = null;
        }
        view3.getLayoutParams().height = StatusBarUtils.getStatusBarHeight(getContext());
        SimpleDraweeView simpleDraweeView = this.A;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trade_product_detail_back");
            simpleDraweeView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(simpleDraweeView, new ACListenerS79S0100000_42(this, 20));
        Object obj = getDitoViewModel().B.get("hide_nav_bar");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        this.V = TextUtils.equals(str, ProfileManager.VERSION);
        Object obj2 = getDitoViewModel().A.get("view_screen_include_full_in_popup");
        if ((obj2 instanceof Boolean) && (bool2 = (Boolean) obj2) != null) {
            zBooleanValue2 = bool2.booleanValue();
        }
        this.H0 = zBooleanValue2;
        Object obj3 = getDitoViewModel().A.get("view_screen_is_full");
        if ((obj3 instanceof Boolean) && (bool = (Boolean) obj3) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        this.W = zBooleanValue;
        this.F.X2().e.observe(this, new AObserverS238S0100000_4(this, 4));
        getDataCenter().LJJJJZI(1, "dialog_state_event").observe(this, new AObserverS271S0100000_42(this, 18));
        getDataCenter().LJJJJZI(1, "dialog_top_event").observe(this, new AObserverS271S0100000_42(this, 19));
        getDataCenter().LJJJJZI(1, "share_im_dialog_close_event").observe(this, new AObserverS271S0100000_42(this, 20));
        if (this.H0) {
            View view4 = this.w;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("status_bar");
            } else {
                view = view4;
            }
            view.getLayoutParams().height = (int) C1299110jnm.LIZ(6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x032c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01b2  */
    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIL() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.pdp.view.MenuGoodsHeaderView.LJJIL():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJLL() {
        /*
            Method dump skipped, instructions count: 1153
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.pdp.view.MenuGoodsHeaderView.LJJJJLL():void");
    }

    public final void LJJJJJL(int i) {
        if (i != 6 && i != 7) {
            setEnabled(true);
            setClickable(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS42S0100000_4(this, 103));
        } else {
            setEnabled(false);
            setClickable(false);
        }
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.pd.v.men6", "com_bytedance_locallife_pdp_view_MenuGoodsHeaderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setTitleVisible(boolean r6) {
        /*
            r5 = this;
            com.bytedance.locallife.dito.model.BaseDitoModel r0 = r5.getModel()
            r4 = 0
            if (r0 == 0) goto L20
            java.lang.Object r0 = r0.LIZJ()
            X.16SN r0 = (X.C16SN) r0
            if (r0 == 0) goto L20
            java.lang.String r0 = r0.LJIILIIL()
        L13:
            java.lang.String r3 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto L22
            com.google.android.material.tabs.TabLayout r2 = r5.p1
            if (r2 != 0) goto L2c
            return
        L20:
            r0 = r4
            goto L13
        L22:
            com.bytedance.dux.text.DuxTextView r2 = r5.z
            if (r2 != 0) goto L2c
            java.lang.String r0 = "goods_detail_title"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            return
        L2c:
            if (r6 == 0) goto L5f
            X.16RG r0 = r5.F
            X.16MD r0 = r0.X2()
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.e
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L5a
            com.bytedance.locallife.dito.model.BaseDitoModel r0 = r5.getModel()
            if (r0 == 0) goto L54
            java.lang.Object r0 = r0.LIZJ()
            X.16SN r0 = (X.C16SN) r0
            if (r0 == 0) goto L54
            java.lang.String r4 = r0.LJIILIIL()
        L54:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r3)
            if (r0 == 0) goto L5f
        L5a:
            r0 = 0
        L5b:
            r2.setVisibility(r0)
            return
        L5f:
            r0 = 4
            goto L5b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.pdp.view.MenuGoodsHeaderView.setTitleVisible(boolean):void");
    }

    public final void LJJJJLI(boolean z) {
        String str;
        if (z) {
            if (this.f8030O) {
                return;
            } else {
                this.f8030O = true;
            }
        } else if (this.P) {
            return;
        } else {
            this.P = true;
        }
        C1189750gxO c1189750gxO = this.u1;
        if (c1189750gxO != null) {
            c1189750gxO.LIZJ(null);
        }
        C16OB c16ob = this.G;
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("enter_from", "product_page");
        if (z) {
            str = "product_page_search_icon";
        } else {
            str = "product_page_search_bar";
        }
        pairArr[1] = TuplesKt.to("enter_from_second", str);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        String str2 = this.T;
        if (str2 != null && C028N.LIZ(str2)) {
            mapMutableMapOf.put("spu_id", str2);
        }
        c16ob.LIZIZ("show_search", mapMutableMapOf);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPublishEvent(PublishEvent event) throws Throwable {
        String string;
        Object obj;
        Intrinsics.checkNotNullParameter(event, "event");
        Map<String, Object> mapParams = event.params();
        Object obj2 = null;
        if (mapParams != null) {
            string = PublishEventKt.getString(mapParams, "trace_session_id");
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(string, this.F.getTraceSessionId()) && Intrinsics.areEqual(event.name(), "goods_detail_card_network_finish")) {
            Map<String, Object> mapParams2 = event.params();
            if (mapParams2 != null) {
                obj = mapParams2.get("result");
            } else {
                obj = null;
            }
            if (Intrinsics.areEqual(obj, "no_data") || Intrinsics.areEqual(obj, "error")) {
                Set<String> set = this.M;
                Map<String, Object> mapParams3 = event.params();
                if (mapParams3 != null) {
                    obj2 = mapParams3.get("tag");
                }
                if (!(obj2 instanceof String) || obj2 == null) {
                    obj2 = "";
                }
                set.add(obj2);
                LJJL();
            }
        }
    }

    public final void setCollectButtonSelected(boolean z) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        SimpleDraweeView simpleDraweeView = this.C;
        SimpleDraweeView simpleDraweeView2 = null;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trade_product_collect");
            simpleDraweeView = null;
        }
        simpleDraweeView.setSelected(z);
        SimpleDraweeView simpleDraweeView3 = this.C;
        if (simpleDraweeView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trade_product_collect");
            simpleDraweeView3 = null;
        }
        simpleDraweeView3.setVisibility(0);
        SimpleDraweeView simpleDraweeView4 = this.C;
        if (simpleDraweeView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trade_product_collect");
            simpleDraweeView4 = null;
        }
        if (simpleDraweeView4.isSelected()) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55");
        } else if (this.x1) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF");
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
        }
        SimpleDraweeView simpleDraweeView5 = this.C;
        if (simpleDraweeView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trade_product_collect");
        } else {
            simpleDraweeView2 = simpleDraweeView5;
        }
        Drawable drawable = simpleDraweeView2.getDrawable();
        if (drawable != null) {
            DrawableCompat.setTint(drawable, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        }
    }

    public final void LJJJJJ(boolean z, boolean z2) {
        C16SN c16snLIZJ;
        String str = this.I;
        if (Intrinsics.areEqual(str, "2")) {
            C1189750gxO c1189750gxO = this.u1;
            if (c1189750gxO != null) {
                c1189750gxO.LIZIZ();
            }
            LJJLI(z, z2);
            return;
        }
        SimpleDraweeView simpleDraweeView = null;
        strLJIILIIL = null;
        String strLJIILIIL = null;
        if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
            if (z) {
                SimpleDraweeView simpleDraweeView2 = this.B;
                if (simpleDraweeView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("trade_product_search");
                    simpleDraweeView2 = null;
                }
                simpleDraweeView2.setVisibility(8);
                C16P8 model = getModel();
                if (model != null && (c16snLIZJ = model.LIZJ()) != null) {
                    strLJIILIIL = c16snLIZJ.LJIILIIL();
                }
                if (!Intrinsics.areEqual(strLJIILIIL, ProfileManager.VERSION)) {
                    return;
                }
                C1189750gxO c1189750gxO2 = this.u1;
                if (c1189750gxO2 != null) {
                    c1189750gxO2.LIZ.setVisibility(0);
                }
                LJJJJLI(false);
                return;
            }
            C1189750gxO c1189750gxO3 = this.u1;
            if (c1189750gxO3 != null) {
                c1189750gxO3.LIZIZ();
            }
            LJJLI(false, z2);
            return;
        }
        C1189750gxO c1189750gxO4 = this.u1;
        if (c1189750gxO4 != null) {
            c1189750gxO4.LIZIZ();
        }
        SimpleDraweeView simpleDraweeView3 = this.B;
        if (simpleDraweeView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trade_product_search");
        } else {
            simpleDraweeView = simpleDraweeView3;
        }
        simpleDraweeView.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.15u8] */
    public MenuGoodsHeaderView(Context context, InterfaceC1916910zsE bizContext) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bizContext, "bizContext");
        GoodsDetailBizContainerFragment goodsDetailBizContainerFragmentR0 = bizContext.r0();
        this.F = goodsDetailBizContainerFragmentR0;
        this.G = new C16OB(bizContext);
        this.H = bizContext.getInfo().f8025Y;
        this.I = "0";
        this.K = 1000;
        this.M = new LinkedHashSet();
        goodsDetailBizContainerFragmentR0.getClass();
        this.R = C16GP.LIZJ(goodsDetailBizContainerFragmentR0.getContext(), this.Q, false);
        this.V = true;
        this.W = true;
        this.P0 = -1;
        this.g1 = true;
        this.y1 = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS340S0000000_42.get$arr$(55));
        this.C1 = getAbilityService().LIZ(AbilityEnum.COLLECT_SERVICE);
        this.H1 = getAbilityService().LIZ(AbilityEnum.SHARE_SERVICE);
        this.L1 = getAbilityService().LIZ(AbilityEnum.SEARCH_SERVICE);
        this.P1 = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 114));
        this.T1 = new JsEventSubscriber() { // from class: X.15u8
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String string;
                boolean z;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    string = params.getString("activity_id");
                } else {
                    string = null;
                }
                if (Intrinsics.areEqual(string, this.a.T)) {
                    MenuGoodsHeaderView menuGoodsHeaderView = this.a;
                    XReadableMap params2 = jsEvent.getParams();
                    if (params2 != null) {
                        z = params2.getBoolean("is_collected");
                    } else {
                        z = false;
                    }
                    menuGoodsHeaderView.setCollectButtonSelected(z);
                }
            }
        };
        this.V1 = new AObjectS179S0100000_42(this, 59);
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00a9 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJIZL(int r10, java.util.List r11) {
        /*
            r9 = this;
            com.facebook.drawee.view.SimpleDraweeView r0 = r9.D
            java.lang.String r8 = "trade_product_share"
            r1 = 0
            if (r0 != 0) goto Lb
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r8)
            r0 = r1
        Lb:
            r2 = 8
            r0.setVisibility(r2)
            com.facebook.drawee.view.SimpleDraweeView r0 = r9.B
            java.lang.String r7 = "trade_product_search"
            if (r0 != 0) goto L1a
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r7)
            r0 = r1
        L1a:
            r0.setVisibility(r2)
            com.facebook.drawee.view.SimpleDraweeView r0 = r9.C
            java.lang.String r6 = "trade_product_collect"
            if (r0 != 0) goto L27
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
            r0 = r1
        L27:
            r0.setVisibility(r2)
            if (r11 != 0) goto L2d
            return
        L2d:
            java.util.Iterator r5 = r11.iterator()
        L31:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Lbd
            java.lang.Object r4 = r5.next()
            X.15qf r4 = (X.C20688215qf) r4
            if (r4 == 0) goto L31
            java.lang.String r3 = r4.LJIILL()
            if (r3 == 0) goto L31
            int r1 = r3.hashCode()
            r0 = -906336856(0xffffffffc9fa65a8, float:-2051253.0)
            if (r1 == r0) goto L78
            r0 = 109400031(0x6854fdf, float:5.01464E-35)
            if (r1 == r0) goto L68
            r0 = 949444906(0x3897612a, float:7.218339E-5)
            if (r1 != r0) goto L31
            java.lang.String r0 = "collect"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L31
            com.facebook.drawee.view.SimpleDraweeView r3 = r9.C
            if (r3 != 0) goto L94
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
            goto L31
        L68:
            java.lang.String r0 = "share"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L31
            com.facebook.drawee.view.SimpleDraweeView r3 = r9.D
            if (r3 != 0) goto L94
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r8)
            goto L31
        L78:
            java.lang.String r0 = "search"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L31
            java.lang.String r1 = r4.LJIIJ()
            java.lang.String r0 = "0"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L31
            com.facebook.drawee.view.SimpleDraweeView r3 = r9.B
            if (r3 != 0) goto L94
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r7)
            goto L31
        L94:
            X.16RG r0 = r9.F
            X.16MD r0 = r0.X2()
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.e
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r1 = 0
            if (r0 == 0) goto Lad
            r3.setVisibility(r1)
            goto L31
        Lad:
            r0 = 6
            if (r10 == r0) goto Lb8
            r0 = 7
            if (r10 == r0) goto Lb8
            r3.setVisibility(r2)
            goto L31
        Lb8:
            r3.setVisibility(r1)
            goto L31
        Lbd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.pdp.view.MenuGoodsHeaderView.LJJJJIZL(int, java.util.List):void");
    }

    public final void LJJLI(boolean z, boolean z2) {
        C16SN c16snLIZJ;
        C20817416Rl c20817416RlLJIILL;
        C20817616Rn c20817616RnLIZLLL;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        C16SN c16snLIZJ2;
        C20817416Rl c20817416RlLJIILL2;
        C20817616Rn c20817616RnLIZ;
        if (getAlpha() > 0.0f) {
            LJJJJLI(true);
        }
        SimpleDraweeView simpleDraweeView = this.B;
        String strLIZLLL = null;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trade_product_search");
            simpleDraweeView = null;
        }
        simpleDraweeView.setVisibility(0);
        SimpleDraweeView simpleDraweeView2 = this.B;
        if (simpleDraweeView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trade_product_search");
            simpleDraweeView2 = null;
        }
        if (z) {
            C16P8 model = getModel();
            if (model != null && (c16snLIZJ2 = model.LIZJ()) != null && (c20817416RlLJIILL2 = c16snLIZJ2.LJIILL()) != null && (c20817616RnLIZ = c20817416RlLJIILL2.LIZ()) != null) {
                strLIZLLL = c20817616RnLIZ.LIZLLL();
            }
        } else {
            C16P8 model2 = getModel();
            if (model2 != null && (c16snLIZJ = model2.LIZJ()) != null && (c20817416RlLJIILL = c16snLIZJ.LJIILL()) != null && (c20817616RnLIZLLL = c20817416RlLJIILL.LIZLLL()) != null) {
                strLIZLLL = c20817616RnLIZLLL.LIZLLL();
            }
        }
        if (!z2 || z) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF");
        }
        LJJJLIIL(simpleDraweeView2, strLIZLLL, R.drawable.__res_0x7f082d8b, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, Boolean.FALSE);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIIJ(androidx.recyclerview.widget.RecyclerView r10, java.util.Map<java.lang.String, java.lang.Integer> r11) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.pdp.view.MenuGoodsHeaderView.LJJLIIIIJ(androidx.recyclerview.widget.RecyclerView, java.util.Map):void");
    }

    public final void LJJJJZI(ImageView imageView, String str, int i) {
        if (str != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
            lightenImageRequestBuilderLoad.intoImageView(imageView);
            lightenImageRequestBuilderLoad.LJIJI = i;
            lightenImageRequestBuilderLoad.display();
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        imageView.setImageDrawable(ContextCompat.getDrawable(getContext(), i));
    }

    public final void LJJJLIIL(ImageView imageView, String str, int i, int i2, Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE) && imageView.isSelected()) {
            return;
        }
        if (str != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
            lightenImageRequestBuilderLoad.intoImageView(imageView);
            lightenImageRequestBuilderLoad.LJIJI = i;
            lightenImageRequestBuilderLoad.display();
            return;
        }
        Drawable drawable = imageView.getDrawable();
        if (drawable == null) {
            return;
        }
        DrawableCompat.setTint(drawable, i2);
    }
}

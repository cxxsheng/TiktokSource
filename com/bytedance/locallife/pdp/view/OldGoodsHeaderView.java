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
import X.C207611165u;
import X.C20817416Rl;
import X.C20817616Rn;
import X.C20818716Ry;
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
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.cube.api.model.PublishEvent;
import com.bytedance.locallife.cube.api.model.PublishEventKt;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.locallife.pdp.container.GoodsDetailBizContainerFragment;
import com.bytedance.locallife.pdp.view.OldGoodsHeaderView;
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
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class OldGoodsHeaderView extends BaseDitoView<C16P8> {
    public TabLayout A;
    public TabLayout B;
    public DuxTextView C;
    public SimpleDraweeView D;
    public final C16RG E;
    public final C16OB F;
    public final Uri G;
    public String H;
    public int H0;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public int f8033J;
    public float K;
    public final Set<String> L;
    public int L0;
    public boolean M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f8034O;
    public boolean P;
    public String P0;
    public int Q;
    public String R;
    public String S;
    public String T;
    public boolean U;
    public boolean V;
    public boolean V0;
    public boolean W;
    public boolean b1;
    public TabLayout g1;
    public C1189750gxO p1;
    public boolean u1;
    public View v;
    public final Lazy v1;
    public View w;
    public SimpleDraweeView x;
    public final AObjectS179S0100000_42 x1;
    public SimpleDraweeView y;
    public LinearLayout z;

    private final Function1<View, Unit> getSearchOnClickHandler() {
        return new ALambdaS926S0100000_42(this, 146);
    }

    public final ObjectAnimator getMAnimator() {
        Object value = this.v1.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-mAnimator>(...)");
        return (ObjectAnimator) value;
    }

    private final boolean getSessionChangedWhenBindData() {
        String traceSessionId = this.E.getTraceSessionId();
        boolean z = !Intrinsics.areEqual(traceSessionId, this.P0);
        this.P0 = traceSessionId;
        return z;
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJJI() {
        super.LJJJI();
        getDataCenter().LJJJJLL().removeObserver(this.x1);
    }

    public final void LJJJJL() {
        if (this.M) {
            return;
        }
        this.M = true;
        this.F.LIZIZ("project_detail_nav_bar_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("bar_name", getTitleTabStr())));
    }

    public final void LJJJJZ() {
        C16SN c16snLIZJ;
        C20817416Rl c20817416RlLJIILL;
        C20817616Rn c20817616RnLIZ;
        String strLIZ;
        C16P8 model = getModel();
        if (model != null && (c16snLIZJ = model.LIZJ()) != null && (c20817416RlLJIILL = c16snLIZJ.LJIILL()) != null && (c20817616RnLIZ = c20817416RlLJIILL.LIZ()) != null && (strLIZ = c20817616RnLIZ.LIZ()) != null) {
            this.L0 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZ);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        setBackground(null);
    }

    public final void LJJJLL() {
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

    public final void LJJJLZIJ() {
        C16SN c16snLIZJ;
        C20817416Rl c20817416RlLJIILL;
        C20817616Rn c20817616RnLIZLLL;
        String strLIZ;
        C16P8 model = getModel();
        if (model != null && (c16snLIZJ = model.LIZJ()) != null && (c20817416RlLJIILL = c16snLIZJ.LJIILL()) != null && (c20817616RnLIZLLL = c20817416RlLJIILL.LIZLLL()) != null && (strLIZ = c20817616RnLIZLLL.LIZ()) != null) {
            this.L0 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZ);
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
        Map<String, String> mapLIZ = this.F.LIZ();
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
                CatcherTrace.reportThrowable(th, "c.b.lo.pd.v.old2", "glifhomfre2ty", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Result.m1865boximpl(objCreateFailure);
                return null;
            }
        }
        return null;
    }

    public final void LJJJZ() throws Throwable {
        C16SN c16sn;
        List<C20818716Ry> listLJIILJJIL;
        String strLIZ;
        String strLIZIZ;
        boolean z;
        int iLIZ;
        int iLIZ2;
        String strLIZIZ2;
        String strLIZ2;
        TabLayout tabLayout = this.g1;
        if (tabLayout == null) {
            return;
        }
        tabLayout.removeAllTabs();
        tabLayout.setTabGravity(!this.P ? 1 : 0);
        tabLayout.setTabMode(1);
        BaseDitoModel model = getModel();
        if (model != null && (c16sn = (C16SN) model.LIZJ()) != null && (listLJIILJJIL = c16sn.LJIILJJIL()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJIILJJIL) {
                C20818716Ry c20818716Ry = (C20818716Ry) obj;
                if (c20818716Ry != null && (strLIZIZ2 = c20818716Ry.LIZIZ()) != null && C028N.LIZ(strLIZIZ2) && (strLIZ2 = c20818716Ry.LIZ()) != null && C028N.LIZ(strLIZ2) && !this.L.contains(c20818716Ry.LIZ())) {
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
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.E.getFragment().getContext()), R.layout.__res_0x7f0d2d29, this, false);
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
            RecyclerView recyclerViewRc = this.E.rc();
            if (recyclerViewRc != null) {
                recyclerViewRc.setOnScrollListener(new ASListenerS14S0200000_42(this, linkedHashMap, 7));
            }
            TabLayout tabLayout2 = this.g1;
            if (tabLayout2 != null) {
                tabLayout2.setOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: X.16Re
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
                        OldGoodsHeaderView oldGoodsHeaderView = this.a;
                        if (oldGoodsHeaderView.b1) {
                            C16OB c16ob = oldGoodsHeaderView.F;
                            if (tab != null) {
                                tag = tab.getTag();
                            } else {
                                tag = null;
                            }
                            if (!(tag instanceof String) || tag == null) {
                                tag = "";
                            }
                            c16ob.LIZIZ("project_detail_nav_bar_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_type", tag)));
                            this.a.V0 = true;
                            Pair[] pairArr = new Pair[3];
                            pairArr[0] = TuplesKt.to("eventName", "top_model");
                            pairArr[1] = TuplesKt.to("offset", 8);
                            Pair[] pairArr2 = new Pair[2];
                            pairArr2[0] = TuplesKt.to("trace_session_id", this.a.E.getTraceSessionId());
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
                        this.a.b1 = true;
                    }
                });
            }
            RecyclerView recyclerViewRc2 = this.E.rc();
            if (recyclerViewRc2 != null) {
                LJJLI(recyclerViewRc2, linkedHashMap);
            }
        }
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onCreate() throws Throwable {
        View viewLIZ;
        String str;
        Boolean bool;
        boolean zBooleanValue;
        Boolean bool2;
        super.onCreate();
        C207611165u.LIZIZ(this);
        InterfaceC1914290zo0 interfaceC1914290zo0Ih = this.E.ih();
        View view = null;
        if (interfaceC1914290zo0Ih != null) {
            try {
                viewLIZ = interfaceC1914290zo0Ih.LIZ(R.layout.__res_0x7f0d2d59);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.pd.v.old2", "oc", "java/lang/Exception", ProfileManager.VERSION);
                HostServiceUtilsKt.LIZ().LIZIZ(e);
            }
        } else {
            viewLIZ = null;
        }
        boolean zBooleanValue2 = false;
        if (viewLIZ == null) {
            viewLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2d59, this, false);
        }
        addView(viewLIZ);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j60);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.goods_detail_search_bar)");
        this.v = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.status_bar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(R.id.status_bar)");
        this.w = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._04z_res_0x7f0ab057);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(R.id.trade_product_detail_back)");
        this.x = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._040_res_0x7f0ab058);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(R.id.trade_product_search)");
        this.y = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j64);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(R.id.goods_header_container)");
        this.z = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j6z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(R.id.goods_…il_full_title_tab_layout)");
        this.A = (TabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j62);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(R.id.goods_detail_title_tab_layout)");
        this.B = (TabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j61);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(R.id.goods_detail_title)");
        this.C = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._042_res_0x7f0ab05a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(R.id.trade_product_share)");
        this.D = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View view2 = this.v;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("goods_detail_search_bar");
            view2 = null;
        }
        this.p1 = new C1189750gxO(view2);
        View view3 = this.w;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status_bar");
            view3 = null;
        }
        view3.getLayoutParams().height = StatusBarUtils.getStatusBarHeight(getContext());
        SimpleDraweeView simpleDraweeView = this.x;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trade_product_detail_back");
            simpleDraweeView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(simpleDraweeView, new ACListenerS79S0100000_42(this, 19));
        Object obj = getDitoViewModel().B.get("hide_nav_bar");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        this.U = TextUtils.equals(str, ProfileManager.VERSION);
        Object obj2 = getDitoViewModel().A.get("view_screen_include_full_in_popup");
        if ((obj2 instanceof Boolean) && (bool2 = (Boolean) obj2) != null) {
            zBooleanValue2 = bool2.booleanValue();
        }
        this.W = zBooleanValue2;
        Object obj3 = getDitoViewModel().A.get("view_screen_is_full");
        if (obj3 instanceof Boolean) {
            bool = (Boolean) obj3;
        } else {
            bool = null;
        }
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        this.V = zBooleanValue;
        this.E.X2().e.observe(this, new AObserverS238S0100000_4(this, 7));
        getDataCenter().LJJJJZI(1, "dialog_state_event").observe(this, new AObserverS271S0100000_42(this, 24));
        getDataCenter().LJJJJZI(1, "dialog_top_event").observe(this, new AObserverS271S0100000_42(this, 26));
        getDataCenter().LJJJJZI(1, "share_im_dialog_close_event").observe(this, new AObserverS271S0100000_42(this, 27));
        if (this.W) {
            View view4 = this.w;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("status_bar");
            } else {
                view = view4;
            }
            view.getLayoutParams().height = (int) C1299110jnm.LIZ(6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x0192  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJLL() {
        /*
            Method dump skipped, instructions count: 880
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.pdp.view.OldGoodsHeaderView.LJJJJLL():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02d2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01d1  */
    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIL() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1060
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.pdp.view.OldGoodsHeaderView.LJJIL():void");
    }

    public final void LJJJJJL(int i) {
        if (i != 6 && i != 7) {
            setEnabled(true);
            setClickable(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS42S0100000_4(this, 105));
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
                CatcherTrace.reportThrowable(e, "c.b.lo.pd.v.old2", "com_bytedance_locallife_pdp_view_OldGoodsHeaderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
            com.google.android.material.tabs.TabLayout r2 = r5.g1
            if (r2 != 0) goto L2c
            return
        L20:
            r0 = r4
            goto L13
        L22:
            com.bytedance.dux.text.DuxTextView r2 = r5.C
            if (r2 != 0) goto L2c
            java.lang.String r0 = "goods_detail_title"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            return
        L2c:
            if (r6 == 0) goto L5f
            X.16RG r0 = r5.E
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.pdp.view.OldGoodsHeaderView.setTitleVisible(boolean):void");
    }

    public final void LJJJJLI(boolean z) {
        String str;
        if (z) {
            if (this.N) {
                return;
            } else {
                this.N = true;
            }
        } else if (this.f8034O) {
            return;
        } else {
            this.f8034O = true;
        }
        C1189750gxO c1189750gxO = this.p1;
        if (c1189750gxO != null) {
            c1189750gxO.LIZJ(null);
        }
        C16OB c16ob = this.F;
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("enter_from", "product_page");
        if (z) {
            str = "product_page_search_icon";
        } else {
            str = "product_page_search_bar";
        }
        pairArr[1] = TuplesKt.to("enter_from_second", str);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        String str2 = this.S;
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
        if (Intrinsics.areEqual(string, this.E.getTraceSessionId()) && Intrinsics.areEqual(event.name(), "goods_detail_card_network_finish")) {
            Map<String, Object> mapParams2 = event.params();
            if (mapParams2 != null) {
                obj = mapParams2.get("result");
            } else {
                obj = null;
            }
            if (Intrinsics.areEqual(obj, "no_data") || Intrinsics.areEqual(obj, "error")) {
                Set<String> set = this.L;
                Map<String, Object> mapParams3 = event.params();
                if (mapParams3 != null) {
                    obj2 = mapParams3.get("tag");
                }
                if (!(obj2 instanceof String) || obj2 == null) {
                    obj2 = "";
                }
                set.add(obj2);
                LJJJZ();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OldGoodsHeaderView(Context context, InterfaceC1916910zsE bizContext) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bizContext, "bizContext");
        GoodsDetailBizContainerFragment goodsDetailBizContainerFragmentR0 = bizContext.r0();
        this.E = goodsDetailBizContainerFragmentR0;
        this.F = new C16OB(bizContext);
        this.G = bizContext.getInfo().f8025Y;
        this.H = "0";
        this.f8033J = 1000;
        this.L = new LinkedHashSet();
        goodsDetailBizContainerFragmentR0.getClass();
        this.Q = C16GP.LIZJ(goodsDetailBizContainerFragmentR0.getContext(), this.P, false);
        this.U = true;
        this.V = true;
        this.L0 = -1;
        this.b1 = true;
        this.v1 = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 115));
        this.x1 = new AObjectS179S0100000_42(this, 62);
    }

    public final void LJJJJJ(boolean z, boolean z2) {
        C16SN c16snLIZJ;
        String str = this.H;
        if (Intrinsics.areEqual(str, "2")) {
            C1189750gxO c1189750gxO = this.p1;
            if (c1189750gxO != null) {
                c1189750gxO.LIZIZ();
            }
            LJJL(z, z2);
            return;
        }
        SimpleDraweeView simpleDraweeView = null;
        strLJIILIIL = null;
        String strLJIILIIL = null;
        if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
            if (z) {
                SimpleDraweeView simpleDraweeView2 = this.y;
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
                C1189750gxO c1189750gxO2 = this.p1;
                if (c1189750gxO2 != null) {
                    c1189750gxO2.LIZ.setVisibility(0);
                }
                LJJJJLI(false);
                return;
            }
            C1189750gxO c1189750gxO3 = this.p1;
            if (c1189750gxO3 != null) {
                c1189750gxO3.LIZIZ();
            }
            LJJL(false, z2);
            return;
        }
        C1189750gxO c1189750gxO4 = this.p1;
        if (c1189750gxO4 != null) {
            c1189750gxO4.LIZIZ();
        }
        SimpleDraweeView simpleDraweeView3 = this.y;
        if (simpleDraweeView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trade_product_search");
        } else {
            simpleDraweeView = simpleDraweeView3;
        }
        simpleDraweeView.setVisibility(8);
    }

    public final void LJJL(boolean z, boolean z2) {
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
        SimpleDraweeView simpleDraweeView = this.y;
        String strLIZLLL = null;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trade_product_search");
            simpleDraweeView = null;
        }
        simpleDraweeView.setVisibility(0);
        SimpleDraweeView simpleDraweeView2 = this.y;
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
        LJJJLIIL(simpleDraweeView2, strLIZLLL, R.drawable.__res_0x7f082d8b, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x007b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0077 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJIZL(int r8, java.util.List r9) {
        /*
            r7 = this;
            com.facebook.drawee.view.SimpleDraweeView r0 = r7.D
            java.lang.String r6 = "trade_product_share"
            r1 = 0
            if (r0 != 0) goto Lb
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
            r0 = r1
        Lb:
            r2 = 8
            r0.setVisibility(r2)
            com.facebook.drawee.view.SimpleDraweeView r0 = r7.y
            java.lang.String r5 = "trade_product_search"
            if (r0 != 0) goto L1a
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            r0 = r1
        L1a:
            r0.setVisibility(r2)
            if (r9 != 0) goto L20
            return
        L20:
            java.util.Iterator r4 = r9.iterator()
        L24:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L89
            java.lang.Object r3 = r4.next()
            X.15qf r3 = (X.C20688215qf) r3
            if (r3 == 0) goto L24
            java.lang.String r1 = r3.LJIILL()
            java.lang.String r0 = "share"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L46
            com.facebook.drawee.view.SimpleDraweeView r3 = r7.D
            if (r3 != 0) goto L62
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
            goto L24
        L46:
            java.lang.String r0 = "search"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L24
            java.lang.String r1 = r3.LJIIJ()
            java.lang.String r0 = "0"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L24
            com.facebook.drawee.view.SimpleDraweeView r3 = r7.y
            if (r3 != 0) goto L62
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            goto L24
        L62:
            X.16RG r0 = r7.E
            X.16MD r0 = r0.X2()
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.e
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r1 = 0
            if (r0 == 0) goto L7b
            r3.setVisibility(r1)
            goto L24
        L7b:
            r0 = 6
            if (r8 == r0) goto L85
            r0 = 7
            if (r8 == r0) goto L85
            r3.setVisibility(r2)
            goto L24
        L85:
            r3.setVisibility(r1)
            goto L24
        L89:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.pdp.view.OldGoodsHeaderView.LJJJJIZL(int, java.util.List):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLI(androidx.recyclerview.widget.RecyclerView r10, java.util.Map<java.lang.String, java.lang.Integer> r11) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.pdp.view.OldGoodsHeaderView.LJJLI(androidx.recyclerview.widget.RecyclerView, java.util.Map):void");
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

    public final void LJJJLIIL(ImageView imageView, String str, int i, int i2) {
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

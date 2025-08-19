package com.ss.android.ugc.aweme.trade.goods.view;

import X.C041T;
import X.C0XNL;
import X.C1180380giH;
import X.C1189690gxI;
import X.C1317504yw;
import X.C16GN;
import X.C16OA;
import X.C16QA;
import X.C16RH;
import X.C16SM;
import X.C20709815u9;
import X.C20817516Rm;
import X.C20817716Ro;
import X.C20818816Rz;
import X.C2401111IsM;
import X.C931360aEd;
import X.InterfaceC1918100zu9;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS79S0100000_42;
import Y.AObjectS179S0100000_42;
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
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.cube.api.model.PublishEvent;
import com.bytedance.ies.ugc.aweme.cube.api.model.PublishEventKt;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.tabs.TabLayout;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailBizContainerFragment;
import com.ss.android.ugc.aweme.trade.goods.view.MenuGoodsHeaderView;
import com.ss.android.ugc.aweme.util.ColorUtil;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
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
public final class MenuGoodsHeaderView extends BaseDitoView<C16QA> {
    public String A;
    public int B;
    public int C;
    public final Set<String> D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean H0;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public String f13645J;
    public String K;
    public String L;
    public final Lazy L0;
    public boolean M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f13646O;
    public int P;
    public final C20709815u9 P0;
    public int Q;
    public String R;
    public boolean S;
    public boolean T;
    public TabLayout U;
    public C1189690gxI V;
    public final AObjectS179S0100000_42 V0;
    public boolean W;
    public Map<Integer, View> v;
    public final C16RH w;
    public final C16OA x;
    public final Uri y;
    public String z;

    private final Function1<View, Unit> getSearchBtnClickHandler() {
        return new ALambdaS926S0100000_42(this, 538);
    }

    public final ObjectAnimator getMAnimator() {
        Object value = this.L0.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ObjectAnimator) value;
    }

    private final boolean getSessionChangedWhenBindData() {
        String traceSessionId = this.w.getTraceSessionId();
        boolean z = !Intrinsics.areEqual(traceSessionId, this.R);
        this.R = traceSessionId;
        return z;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJJL() {
        super.LJJJJJL();
        getDataCenter().LJJJJLI().removeObserver(this.V0);
    }

    public final void LJJJZ() {
        if (this.E) {
            return;
        }
        this.E = true;
        this.x.LIZIZ("project_detail_nav_bar_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("bar_name", getTitleTabStr())));
    }

    public final void LJJLIIIIJ() {
        C16SM c16smLIZJ;
        C20817516Rm c20817516RmLJIILL;
        C20817716Ro c20817716RoLIZ;
        String strLIZ;
        C16QA model = getModel();
        if (model != null && (c16smLIZJ = model.LIZJ()) != null && (c20817516RmLJIILL = c16smLIZJ.LJIILL()) != null && (c20817716RoLIZ = c20817516RmLJIILL.LIZ()) != null && (strLIZ = c20817716RoLIZ.LIZ()) != null) {
            this.Q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZ);
        } else {
            setBackground(null);
        }
    }

    public final void LJJLIIIJJIZ() {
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

    public final void LJJLIIIJLJLI() {
        C16SM c16smLIZJ;
        C20817516Rm c20817516RmLJIILL;
        C20817716Ro c20817716RoLIZLLL;
        String strLIZ;
        C16QA model = getModel();
        if (model != null && (c16smLIZJ = model.LIZJ()) != null && (c20817516RmLJIILL = c16smLIZJ.LJIILL()) != null && (c20817716RoLIZLLL = c20817516RmLJIILL.LIZLLL()) != null && (strLIZ = c20817716RoLIZLLL.LIZ()) != null) {
            this.Q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZ);
        } else {
            setBackground(null);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        if (getContext() instanceof Activity) {
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            ImmersionBar.with((Activity) context).destroy();
        }
        EventCenter.unregisterJsEventSubscriber("delivery_goods_detail_collect_button_intent_result", this.P0);
    }

    private final String getTitleTabStr() {
        C16SM c16smLIZJ;
        List<C20818816Rz> listLJIILJJIL;
        String strLIZ;
        StringBuilder sb = new StringBuilder();
        C16QA model = getModel();
        if (model != null && (c16smLIZJ = model.LIZJ()) != null && (listLJIILJJIL = c16smLIZJ.LJIILJJIL()) != null) {
            for (C20818816Rz c20818816Rz : listLJIILJJIL) {
                if (sb.length() > 0) {
                    sb.append(',');
                }
                if (c20818816Rz != null) {
                    strLIZ = c20818816Rz.LIZ();
                } else {
                    strLIZ = null;
                }
                if (C041T.LIZ(strLIZ)) {
                    sb.append(strLIZ);
                }
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String getLifeHomepageFreshType() {
        boolean z;
        Map<String, String> mapLIZ = this.x.LIZ();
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
        String strLIZ = C2401111IsM.LIZIZ.getNearbyDataProvider().LIZ(null, str);
        if (strLIZ != null) {
            if (strLIZ.length() > 0) {
                z2 = true;
            }
            if (z2) {
                return strLIZ;
            }
        }
        String str2 = mapLIZ.get("life_extra_info");
        if (str2 != null) {
            try {
                return new JSONObject(str2).optString("life_homepage_fresh_type");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tra16.goo.v.men6", "glifhomfre2ty", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Result.m1865boximpl(objCreateFailure);
            }
        }
        return null;
    }

    public final void LJJLIIIJLLLLLLLZ() throws Throwable {
        C16SM c16sm;
        List<C20818816Rz> listLJIILJJIL;
        String strLIZ;
        String strLIZIZ;
        boolean z;
        int iLIZIZ;
        int iLIZIZ2;
        String strLIZIZ2;
        String strLIZ2;
        TabLayout tabLayout = this.U;
        if (tabLayout == null) {
            return;
        }
        tabLayout.removeAllTabs();
        tabLayout.setTabGravity(!this.H ? 1 : 0);
        tabLayout.setTabMode(1);
        BaseDitoModel model = getModel();
        if (model != null && (c16sm = (C16SM) model.LIZJ()) != null && (listLJIILJJIL = c16sm.LJIILJJIL()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJIILJJIL) {
                C20818816Rz c20818816Rz = (C20818816Rz) obj;
                if (c20818816Rz != null && (strLIZIZ2 = c20818816Rz.LIZIZ()) != null && C041T.LIZ(strLIZIZ2) && (strLIZ2 = c20818816Rz.LIZ()) != null && C041T.LIZ(strLIZ2) && !this.D.contains(c20818816Rz.LIZ())) {
                    arrayList.add(obj);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size = arrayList.size();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                C20818816Rz c20818816Rz2 = (C20818816Rz) arrayList.get(i2);
                if (c20818816Rz2 != null && (strLIZ = c20818816Rz2.LIZ()) != null && (strLIZIZ = c20818816Rz2.LIZIZ()) != null) {
                    TabLayout.Tab tabNewTab = tabLayout.newTab();
                    tabNewTab.setTag(strLIZ);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.w.getFragment().getContext()), R.layout.__res_0x7f0d290b, this, false);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ViewGroup.LayoutParams(-2, -2));
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0tf_res_0x7f0aae86);
                    textView.setText(strLIZIZ);
                    if (UIUtils.px2dip(getContext(), ScreenUtil.INSTANCE.getScreenWidth() * 1.0f) < C931360aEd.LIZIZ(350)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        iLIZIZ = 0;
                        iLIZIZ2 = 0;
                    } else {
                        iLIZIZ = (int) C931360aEd.LIZIZ(2);
                        iLIZIZ2 = (int) C931360aEd.LIZIZ(2);
                    }
                    textView.setPadding(iLIZIZ, 0, iLIZIZ2, 0);
                    tabNewTab.setCustomView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    tabLayout.addTab(tabNewTab, false);
                    linkedHashMap.put(strLIZ, Integer.valueOf(i));
                    i++;
                }
            }
            RecyclerView recyclerViewRc = this.w.rc();
            if (recyclerViewRc != null) {
                recyclerViewRc.setOnScrollListener(new ASListenerS14S0200000_42(this, linkedHashMap, 14));
            }
            TabLayout tabLayout2 = this.U;
            if (tabLayout2 != null) {
                tabLayout2.setOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: X.16Rf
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
                            ViewExtensionFunctionsKt.setBold(textView2, false, false);
                        }
                    }

                    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                    public final void onTabSelected(TabLayout.Tab tab) {
                        View customView;
                        TextView textView2;
                        Object tag;
                        MenuGoodsHeaderView menuGoodsHeaderView = this.a;
                        Object tag2 = null;
                        if (menuGoodsHeaderView.T) {
                            C16OA c16oa = menuGoodsHeaderView.x;
                            if (tab != null) {
                                tag = tab.getTag();
                            } else {
                                tag = null;
                            }
                            if (!(tag instanceof String) || tag == null) {
                                tag = "";
                            }
                            c16oa.LIZIZ("project_detail_nav_bar_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_type", tag)));
                            this.a.S = true;
                            Pair[] pairArr = new Pair[3];
                            pairArr[0] = TuplesKt.to("eventName", "top_model");
                            pairArr[1] = TuplesKt.to("offset", 8);
                            Pair[] pairArr2 = new Pair[2];
                            pairArr2[0] = TuplesKt.to("trace_session_id", this.a.w.getTraceSessionId());
                            if (tab != null) {
                                tag2 = tab.getTag();
                            }
                            pairArr2[1] = TuplesKt.to("component_name", tag2);
                            pairArr[2] = TuplesKt.to("params", MapsKt__MapsKt.hashMapOf(pairArr2));
                            EventBusWrapper.post(new PublishEvent(MapsKt__MapsKt.hashMapOf(pairArr)));
                        }
                        if (tab != null && (customView = tab.getCustomView()) != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id._0tf_res_0x7f0aae86)) != null) {
                            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                            ViewExtensionFunctionsKt.setBold(textView2, true, false);
                        }
                        this.a.T = true;
                    }
                });
            }
            RecyclerView recyclerViewRc2 = this.w.rc();
            if (recyclerViewRc2 != null) {
                LJJLIL(recyclerViewRc2, linkedHashMap);
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() throws Throwable {
        View viewLIZ;
        String str;
        boolean zBooleanValue;
        Boolean bool;
        super.onCreate();
        EventBusWrapper.register(this);
        C1180380giH c1180380giHIh = this.w.ih();
        Boolean bool2 = null;
        if (c1180380giHIh != null) {
            try {
                viewLIZ = c1180380giHIh.LIZ(R.layout.__res_0x7f0d29ad);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.v.men6", "oc", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
            }
        } else {
            viewLIZ = null;
        }
        boolean zBooleanValue2 = false;
        if (viewLIZ == null) {
            viewLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d29ad, this, false);
        }
        addView(viewLIZ);
        this.V = new C1189690gxI(LJJJJZI(R.id.j60));
        LJJJJZI(R.id.status_bar).getLayoutParams().height = StatusBarUtils.getStatusBarHeight(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJJJJZI(R.id._04z_res_0x7f0ab057), new ACListenerS79S0100000_42(this, 73));
        Object obj = getDitoViewModel().A.get("hide_nav_bar");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        this.M = TextUtils.equals(str, ProfileManager.VERSION);
        Object obj2 = getDitoViewModel().z.get("view_screen_include_full_in_popup");
        if ((obj2 instanceof Boolean) && (bool = (Boolean) obj2) != null) {
            zBooleanValue2 = bool.booleanValue();
        }
        this.f13646O = zBooleanValue2;
        Object obj3 = getDitoViewModel().z.get("view_screen_is_full");
        if (obj3 instanceof Boolean) {
            bool2 = (Boolean) obj3;
        }
        if (bool2 != null) {
            zBooleanValue = bool2.booleanValue();
        } else {
            zBooleanValue = true;
        }
        this.N = zBooleanValue;
        this.w.X2().e.observe(this, new C1317504yw(new ALambdaS926S0100000_42(this, 539)));
        getDataCenter().LJJJJZ(1, "dialog_state_event").observe(this, new C1317504yw(new ALambdaS926S0100000_42(this, 540)));
        getDataCenter().LJJJJZ(1, "dialog_top_event").observe(this, new C1317504yw(new ALambdaS926S0100000_42(this, 541)));
        getDataCenter().LJJJJZ(1, "share_im_dialog_close_event").observe(this, new C1317504yw(new ALambdaS926S0100000_42(this, 542)));
        if (this.f13646O) {
            LJJJJZI(R.id.status_bar).getLayoutParams().height = (int) C931360aEd.LIZIZ(6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02e7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01a7  */
    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJI() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1141
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trade.goods.view.MenuGoodsHeaderView.LJJJJI():void");
    }

    public final void LJJLI() {
        float fLIZIZ;
        String strLIZIZ;
        String strLJ;
        String strLIZJ;
        MenuGoodsHeaderView menuGoodsHeaderView;
        C16SM c16smLIZJ;
        C20817516Rm c20817516RmLJIILL;
        C20817716Ro c20817716RoLIZLLL;
        C16SM c16smLIZJ2;
        C20817516Rm c20817516RmLJIILL2;
        C20817716Ro c20817716RoLIZLLL2;
        C16SM c16smLIZJ3;
        C20817516Rm c20817516RmLJIILL3;
        C20817716Ro c20817716RoLIZLLL3;
        String strLJIILIIL;
        C16SM c16smLIZJ4;
        String strLIZIZ2;
        String strLJ2;
        String strLIZJ2;
        C16SM c16smLIZJ5;
        C20817516Rm c20817516RmLJIILL4;
        C20817716Ro c20817716RoLIZ;
        C16SM c16smLIZJ6;
        C20817516Rm c20817516RmLJIILL5;
        C20817716Ro c20817716RoLIZ2;
        C16SM c16smLIZJ7;
        C20817516Rm c20817516RmLJIILL6;
        C20817716Ro c20817716RoLIZ3;
        C16SM c16smLIZJ8;
        C20817516Rm c20817516RmLJIILL7;
        Integer numLIZJ;
        int i;
        float fLIZIZ2;
        float fLIZIZ3;
        String strLIZIZ3;
        String strLJ3;
        String strLIZJ3;
        C16SM c16smLIZJ9;
        C20817516Rm c20817516RmLJIILL8;
        C20817716Ro c20817716RoLIZLLL4;
        C16SM c16smLIZJ10;
        C20817516Rm c20817516RmLJIILL9;
        C20817716Ro c20817716RoLIZLLL5;
        C16SM c16smLIZJ11;
        C20817516Rm c20817516RmLJIILL10;
        C20817716Ro c20817716RoLIZLLL6;
        C16SM c16smLIZJ12;
        C20817516Rm c20817516RmLJIILL11;
        C20817716Ro c20817716RoLIZLLL7;
        String strLIZ;
        String strLJIILIIL2;
        String strLIZIZ4;
        String strLJ4;
        String strLIZJ4;
        int colorWithAlpha;
        C16SM c16smLIZJ13;
        C20817516Rm c20817516RmLJIILL12;
        C20817716Ro c20817716RoLIZ4;
        C16SM c16smLIZJ14;
        C20817516Rm c20817516RmLJIILL13;
        C20817716Ro c20817716RoLIZ5;
        C16SM c16smLIZJ15;
        C20817516Rm c20817516RmLJIILL14;
        C20817716Ro c20817716RoLIZ6;
        C16SM c16smLIZJ16;
        C16SM c16smLIZJ17;
        C20817516Rm c20817516RmLJIILL15;
        Integer numLIZJ2;
        C16SM c16smLIZJ18;
        C20817516Rm c20817516RmLJIILL16;
        Integer numLIZIZ;
        Boolean value = this.w.X2().e.getValue();
        Boolean bool = Boolean.TRUE;
        boolean zAreEqual = Intrinsics.areEqual(value, bool);
        float fMin = 1.0f;
        if (zAreEqual) {
            if (!this.N) {
                fMin = (C931360aEd.LIZIZ(60) - (Math.min((int) C931360aEd.LIZIZ(60), Math.max(this.B, 0)) * 1.0f)) / C931360aEd.LIZIZ(60);
            }
            setAlpha(fMin);
            if (getAlpha() <= 0.0f) {
                i = 4;
            } else {
                i = 0;
            }
            setVisibility(i);
            C16QA model = getModel();
            if (model != null && (c16smLIZJ18 = model.LIZJ()) != null && (c20817516RmLJIILL16 = c16smLIZJ18.LJIILL()) != null && (numLIZIZ = c20817516RmLJIILL16.LIZIZ()) != null) {
                fLIZIZ2 = C931360aEd.LIZIZ(numLIZIZ.intValue());
            } else {
                fLIZIZ2 = C931360aEd.LIZIZ(60);
            }
            C16QA model2 = getModel();
            if (model2 != null && (c16smLIZJ17 = model2.LIZJ()) != null && (c20817516RmLJIILL15 = c16smLIZJ17.LJIILL()) != null && (numLIZJ2 = c20817516RmLJIILL15.LIZJ()) != null) {
                fLIZIZ3 = C931360aEd.LIZIZ(numLIZJ2.intValue());
            } else {
                fLIZIZ3 = C931360aEd.LIZIZ(30);
            }
            if (this.C >= fLIZIZ3) {
                C16QA model3 = getModel();
                if (model3 != null && (c16smLIZJ16 = model3.LIZJ()) != null) {
                    strLJIILIIL2 = c16smLIZJ16.LJIILIIL();
                } else {
                    strLJIILIIL2 = null;
                }
                if (Intrinsics.areEqual(strLJIILIIL2, ProfileManager.VERSION)) {
                    LJJJZ();
                }
                setTitleVisible(true);
                this.H0 = false;
                LJJLIIIIJ();
                ImageView imageView = (ImageView) LJJJJZI(R.id._04z_res_0x7f0ab057);
                C16QA model4 = getModel();
                if (model4 != null && (c16smLIZJ15 = model4.LIZJ()) != null && (c20817516RmLJIILL14 = c16smLIZJ15.LJIILL()) != null && (c20817716RoLIZ6 = c20817516RmLJIILL14.LIZ()) != null) {
                    strLIZIZ4 = c20817716RoLIZ6.LIZIZ();
                } else {
                    strLIZIZ4 = null;
                }
                LJJLIIIJILLIZJL(imageView, strLIZIZ4, R.drawable.__res_0x7f083021, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"), Boolean.FALSE);
                LJJJLL(true, true);
                ImageView imageView2 = (ImageView) LJJJJZI(R.id._042_res_0x7f0ab05a);
                C16QA model5 = getModel();
                if (model5 != null && (c16smLIZJ14 = model5.LIZJ()) != null && (c20817516RmLJIILL13 = c16smLIZJ14.LJIILL()) != null && (c20817716RoLIZ5 = c20817516RmLJIILL13.LIZ()) != null) {
                    strLJ4 = c20817716RoLIZ5.LJ();
                } else {
                    strLJ4 = null;
                }
                LJJLIIIJILLIZJL(imageView2, strLJ4, R.drawable.__res_0x7f082b0a, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"), Boolean.FALSE);
                ImageView imageView3 = (ImageView) LJJJJZI(R.id._04w_res_0x7f0ab054);
                C16QA model6 = getModel();
                if (model6 != null && (c16smLIZJ13 = model6.LIZJ()) != null && (c20817516RmLJIILL12 = c16smLIZJ13.LJIILL()) != null && (c20817716RoLIZ4 = c20817516RmLJIILL12.LIZ()) != null) {
                    strLIZJ4 = c20817716RoLIZ4.LIZJ();
                } else {
                    strLIZJ4 = null;
                }
                LJJLIIIJILLIZJL(imageView3, strLIZJ4, R.drawable.__res_0x7f084cfe, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"), bool);
                View viewLJJJJZI = LJJJJZI(R.id.j64);
                if (fLIZIZ2 <= fLIZIZ3) {
                    colorWithAlpha = this.Q;
                } else {
                    colorWithAlpha = ColorUtil.getColorWithAlpha((this.C - (fLIZIZ3 / fLIZIZ2)) - fLIZIZ3, this.Q);
                }
                viewLJJJJZI.setBackgroundColor(colorWithAlpha);
                return;
            }
            setTitleVisible(false);
            this.H0 = true;
            C16QA model7 = getModel();
            if (model7 != null && (c16smLIZJ12 = model7.LIZJ()) != null && (c20817516RmLJIILL11 = c16smLIZJ12.LJIILL()) != null && (c20817716RoLIZLLL7 = c20817516RmLJIILL11.LIZLLL()) != null && (strLIZ = c20817716RoLIZLLL7.LIZ()) != null) {
                LJJJJZI(R.id.j64).setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZ));
            } else {
                setBackground(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f084cd5));
                LJJJJZI(R.id.j64).setBackgroundColor(ColorUtil.getColorWithAlpha(Math.min((int) fLIZIZ2, this.C) / fLIZIZ2, this.Q));
            }
            LJJJLL(false, true);
            ImageView imageView4 = (ImageView) LJJJJZI(R.id._04z_res_0x7f0ab057);
            C16QA model8 = getModel();
            if (model8 != null && (c16smLIZJ11 = model8.LIZJ()) != null && (c20817516RmLJIILL10 = c16smLIZJ11.LJIILL()) != null && (c20817716RoLIZLLL6 = c20817516RmLJIILL10.LIZLLL()) != null) {
                strLIZIZ3 = c20817716RoLIZLLL6.LIZIZ();
            } else {
                strLIZIZ3 = null;
            }
            LJJLIIIJILLIZJL(imageView4, strLIZIZ3, R.drawable.__res_0x7f083021, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"), Boolean.FALSE);
            ImageView imageView5 = (ImageView) LJJJJZI(R.id._042_res_0x7f0ab05a);
            C16QA model9 = getModel();
            if (model9 != null && (c16smLIZJ10 = model9.LIZJ()) != null && (c20817516RmLJIILL9 = c16smLIZJ10.LJIILL()) != null && (c20817716RoLIZLLL5 = c20817516RmLJIILL9.LIZLLL()) != null) {
                strLJ3 = c20817716RoLIZLLL5.LJ();
            } else {
                strLJ3 = null;
            }
            LJJLIIIJILLIZJL(imageView5, strLJ3, R.drawable.__res_0x7f082b0a, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"), Boolean.FALSE);
            ImageView imageView6 = (ImageView) LJJJJZI(R.id._04w_res_0x7f0ab054);
            C16QA model10 = getModel();
            if (model10 != null && (c16smLIZJ9 = model10.LIZJ()) != null && (c20817516RmLJIILL8 = c16smLIZJ9.LJIILL()) != null && (c20817716RoLIZLLL4 = c20817516RmLJIILL8.LIZLLL()) != null) {
                strLIZJ3 = c20817716RoLIZLLL4.LIZJ();
            } else {
                strLIZJ3 = null;
            }
            LJJLIIIJILLIZJL(imageView6, strLIZJ3, R.drawable.__res_0x7f084cfe, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"), bool);
            return;
        }
        C16QA model11 = getModel();
        if (model11 != null && (c16smLIZJ8 = model11.LIZJ()) != null && (c20817516RmLJIILL7 = c16smLIZJ8.LJIILL()) != null && (numLIZJ = c20817516RmLJIILL7.LIZJ()) != null) {
            fLIZIZ = C931360aEd.LIZIZ(numLIZJ.intValue());
        } else {
            fLIZIZ = C931360aEd.LIZIZ(30);
        }
        if (this.C >= fLIZIZ) {
            LJJLIIIIJ();
            ImageView imageView7 = (ImageView) LJJJJZI(R.id._04z_res_0x7f0ab057);
            C16QA model12 = getModel();
            if (model12 != null && (c16smLIZJ7 = model12.LIZJ()) != null && (c20817516RmLJIILL6 = c16smLIZJ7.LJIILL()) != null && (c20817716RoLIZ3 = c20817516RmLJIILL6.LIZ()) != null) {
                strLIZIZ2 = c20817716RoLIZ3.LIZIZ();
            } else {
                strLIZIZ2 = null;
            }
            LJJLIIIJILLIZJL(imageView7, strLIZIZ2, R.drawable.__res_0x7f083021, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"), Boolean.FALSE);
            LJJJLL(true, false);
            ImageView imageView8 = (ImageView) LJJJJZI(R.id._042_res_0x7f0ab05a);
            C16QA model13 = getModel();
            if (model13 != null && (c16smLIZJ6 = model13.LIZJ()) != null && (c20817516RmLJIILL5 = c16smLIZJ6.LJIILL()) != null && (c20817716RoLIZ2 = c20817516RmLJIILL5.LIZ()) != null) {
                strLJ2 = c20817716RoLIZ2.LJ();
            } else {
                strLJ2 = null;
            }
            LJJLIIIJILLIZJL(imageView8, strLJ2, R.drawable.__res_0x7f082b0a, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"), Boolean.FALSE);
            ImageView imageView9 = (ImageView) LJJJJZI(R.id._04w_res_0x7f0ab054);
            C16QA model14 = getModel();
            if (model14 != null && (c16smLIZJ5 = model14.LIZJ()) != null && (c20817516RmLJIILL4 = c16smLIZJ5.LJIILL()) != null && (c20817716RoLIZ = c20817516RmLJIILL4.LIZ()) != null) {
                strLIZJ2 = c20817716RoLIZ.LIZJ();
            } else {
                strLIZJ2 = null;
            }
            menuGoodsHeaderView = this;
            menuGoodsHeaderView.LJJLIIIJILLIZJL(imageView9, strLIZJ2, R.drawable.__res_0x7f084cfe, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"), bool);
        } else {
            LJJLIIIJLJLI();
            ImageView imageView10 = (ImageView) LJJJJZI(R.id._04z_res_0x7f0ab057);
            C16QA model15 = getModel();
            if (model15 != null && (c16smLIZJ3 = model15.LIZJ()) != null && (c20817516RmLJIILL3 = c16smLIZJ3.LJIILL()) != null && (c20817716RoLIZLLL3 = c20817516RmLJIILL3.LIZLLL()) != null) {
                strLIZIZ = c20817716RoLIZLLL3.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            LJJLIIIJILLIZJL(imageView10, strLIZIZ, R.drawable.__res_0x7f083021, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"), Boolean.FALSE);
            LJJJLL(false, false);
            ImageView imageView11 = (ImageView) LJJJJZI(R.id._042_res_0x7f0ab05a);
            C16QA model16 = getModel();
            if (model16 != null && (c16smLIZJ2 = model16.LIZJ()) != null && (c20817516RmLJIILL2 = c16smLIZJ2.LJIILL()) != null && (c20817716RoLIZLLL2 = c20817516RmLJIILL2.LIZLLL()) != null) {
                strLJ = c20817716RoLIZLLL2.LJ();
            } else {
                strLJ = null;
            }
            LJJLIIIJILLIZJL(imageView11, strLJ, R.drawable.__res_0x7f082b0a, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"), Boolean.FALSE);
            ImageView imageView12 = (ImageView) LJJJJZI(R.id._04w_res_0x7f0ab054);
            C16QA model17 = getModel();
            if (model17 != null && (c16smLIZJ = model17.LIZJ()) != null && (c20817516RmLJIILL = c16smLIZJ.LJIILL()) != null && (c20817716RoLIZLLL = c20817516RmLJIILL.LIZLLL()) != null) {
                strLIZJ = c20817716RoLIZLLL.LIZJ();
            } else {
                strLIZJ = null;
            }
            menuGoodsHeaderView = this;
            menuGoodsHeaderView.LJJLIIIJILLIZJL(imageView12, strLIZJ, R.drawable.__res_0x7f084cfe, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"), bool);
        }
        menuGoodsHeaderView.LJJJJZI(R.id.j64).setBackgroundColor(menuGoodsHeaderView.Q);
        C16QA model18 = menuGoodsHeaderView.getModel();
        if (model18 != null && (c16smLIZJ4 = model18.LIZJ()) != null) {
            strLJIILIIL = c16smLIZJ4.LJIILIIL();
        } else {
            strLJIILIIL = null;
        }
        if (Intrinsics.areEqual(strLJIILIIL, ProfileManager.VERSION)) {
            TabLayout tabLayout = menuGoodsHeaderView.U;
            if (tabLayout != null) {
                if (!Intrinsics.areEqual(menuGoodsHeaderView.z, ProfileManager.VERSION)) {
                    fMin = Math.min(1.0f, Math.max(0.0f, menuGoodsHeaderView.C - C931360aEd.LIZIZ(60)) / C931360aEd.LIZIZ(60));
                }
                tabLayout.setAlpha(fMin);
            }
            TabLayout tabLayout2 = menuGoodsHeaderView.U;
            if (tabLayout2 != null && tabLayout2.getAlpha() > 0.0f) {
                menuGoodsHeaderView.LJJJZ();
            }
        }
    }

    public final void LJJJLZIJ(int i) {
        if (i != 6 && i != 7) {
            setEnabled(true);
            setClickable(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS42S0100000_4(this, 581));
        } else {
            setEnabled(false);
            setClickable(false);
        }
    }

    public final View LJJJJZI(int i) {
        if (this.v == null) {
            this.v = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.v.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.v.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.v.men6", "com_ss_android_ugc_aweme_trade_goods_view_MenuGoodsHeaderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setTitleVisible(boolean r6) {
        /*
            r5 = this;
            com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel r0 = r5.getModel()
            r4 = 0
            if (r0 == 0) goto L5c
            java.lang.Object r0 = r0.LIZJ()
            X.16SM r0 = (X.C16SM) r0
            if (r0 == 0) goto L5c
            java.lang.String r0 = r0.LJIILIIL()
        L13:
            java.lang.String r3 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto L54
            com.google.android.material.tabs.TabLayout r2 = r5.U
        L1d:
            if (r2 == 0) goto L51
            if (r6 == 0) goto L52
            X.16RH r0 = r5.w
            X.16Lv r0 = r0.X2()
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.e
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L4d
            com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel r0 = r5.getModel()
            if (r0 == 0) goto L47
            java.lang.Object r0 = r0.LIZJ()
            X.16SM r0 = (X.C16SM) r0
            if (r0 == 0) goto L47
            java.lang.String r4 = r0.LJIILIIL()
        L47:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r3)
            if (r0 == 0) goto L52
        L4d:
            r0 = 0
        L4e:
            r2.setVisibility(r0)
        L51:
            return
        L52:
            r0 = 4
            goto L4e
        L54:
            r0 = 2131379453(0x7f0a44fd, float:1.8379167E38)
            android.view.View r2 = r5.LJJJJZI(r0)
            goto L1d
        L5c:
            r0 = r4
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trade.goods.view.MenuGoodsHeaderView.setTitleVisible(boolean):void");
    }

    public final void LJJL(boolean z) {
        String str;
        if (z) {
            if (this.F) {
                return;
            } else {
                this.F = true;
            }
        } else if (this.G) {
            return;
        } else {
            this.G = true;
        }
        C1189690gxI c1189690gxI = this.V;
        if (c1189690gxI != null) {
            c1189690gxI.LIZJ(null);
        }
        C16OA c16oa = this.x;
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("enter_from", "product_page");
        if (z) {
            str = "product_page_search_icon";
        } else {
            str = "product_page_search_bar";
        }
        pairArr[1] = TuplesKt.to("enter_from_second", str);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        String str2 = this.K;
        if (str2 != null && C041T.LIZ(str2)) {
            mapMutableMapOf.put("spu_id", str2);
        }
        c16oa.LIZIZ("show_search", mapMutableMapOf);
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
        if (Intrinsics.areEqual(string, this.w.getTraceSessionId()) && Intrinsics.areEqual(event.name(), "goods_detail_card_network_finish")) {
            Map<String, Object> mapParams2 = event.params();
            if (mapParams2 != null) {
                obj = mapParams2.get("result");
            } else {
                obj = null;
            }
            if (Intrinsics.areEqual(obj, "no_data") || Intrinsics.areEqual(obj, "error")) {
                Set<String> set = this.D;
                Map<String, Object> mapParams3 = event.params();
                if (mapParams3 != null) {
                    obj2 = mapParams3.get("tag");
                }
                if (!(obj2 instanceof String) || obj2 == null) {
                    obj2 = "";
                }
                set.add(obj2);
                LJJLIIIJLLLLLLLZ();
            }
        }
    }

    public final void setCollectButtonSelected(boolean z) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        ((ImageView) LJJJJZI(R.id._04w_res_0x7f0ab054)).setSelected(z);
        ((ImageView) LJJJJZI(R.id._04w_res_0x7f0ab054)).setVisibility(0);
        if (LJJJJZI(R.id._04w_res_0x7f0ab054).isSelected()) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55");
        } else if (this.H0) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF");
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
        }
        Drawable drawable = ((ImageView) LJJJJZI(R.id._04w_res_0x7f0ab054)).getDrawable();
        if (drawable != null) {
            DrawableCompat.setTint(drawable, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.15u9] */
    public MenuGoodsHeaderView(Context context, InterfaceC1918100zu9 bizContext) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bizContext, "bizContext");
        this.v = new LinkedHashMap();
        GoodsDetailBizContainerFragment goodsDetailBizContainerFragmentR0 = bizContext.r0();
        this.w = goodsDetailBizContainerFragmentR0;
        this.x = new C16OA(bizContext);
        this.y = bizContext.getInfo().f13640X;
        this.z = "0";
        this.B = 1000;
        this.D = new LinkedHashSet();
        goodsDetailBizContainerFragmentR0.getClass();
        this.I = C16GN.LIZJ(goodsDetailBizContainerFragmentR0.getContext(), this.H, false);
        this.M = true;
        this.N = true;
        this.Q = -1;
        this.T = true;
        this.L0 = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 609));
        this.P0 = new JsEventSubscriber() { // from class: X.15u9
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
                if (Intrinsics.areEqual(string, this.a.K)) {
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
        this.V0 = new AObjectS179S0100000_42(this, 151);
    }

    public final void LJJJLL(boolean z, boolean z2) {
        String strLJIILIIL;
        C16SM c16smLIZJ;
        String str = this.z;
        if (Intrinsics.areEqual(str, "2")) {
            C1189690gxI c1189690gxI = this.V;
            if (c1189690gxI != null) {
                c1189690gxI.LIZIZ();
            }
            LJJLIIJ(z, z2);
            return;
        }
        if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
            if (z) {
                ((ImageView) LJJJJZI(R.id._040_res_0x7f0ab058)).setVisibility(8);
                C16QA model = getModel();
                if (model != null && (c16smLIZJ = model.LIZJ()) != null) {
                    strLJIILIIL = c16smLIZJ.LJIILIIL();
                } else {
                    strLJIILIIL = null;
                }
                if (!Intrinsics.areEqual(strLJIILIIL, ProfileManager.VERSION)) {
                    return;
                }
                C1189690gxI c1189690gxI2 = this.V;
                if (c1189690gxI2 != null) {
                    c1189690gxI2.LIZ.setVisibility(0);
                }
                LJJL(false);
                return;
            }
            C1189690gxI c1189690gxI3 = this.V;
            if (c1189690gxI3 != null) {
                c1189690gxI3.LIZIZ();
            }
            LJJLIIJ(false, z2);
            return;
        }
        C1189690gxI c1189690gxI4 = this.V;
        if (c1189690gxI4 != null) {
            c1189690gxI4.LIZIZ();
        }
        ((ImageView) LJJJJZI(R.id._040_res_0x7f0ab058)).setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0062 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x002d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJLIIL(int r10, java.util.List r11) {
        /*
            r9 = this;
            r5 = 2131406938(0x7f0ab05a, float:1.8434913E38)
            android.view.View r0 = r9.LJJJJZI(r5)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r4 = 8
            r0.setVisibility(r4)
            r3 = 2131406936(0x7f0ab058, float:1.843491E38)
            android.view.View r0 = r9.LJJJJZI(r3)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r0.setVisibility(r4)
            r2 = 2131406932(0x7f0ab054, float:1.8434901E38)
            android.view.View r0 = r9.LJJJJZI(r2)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r0.setVisibility(r4)
            if (r11 != 0) goto L29
            return
        L29:
            java.util.Iterator r8 = r11.iterator()
        L2d:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto Laf
            java.lang.Object r7 = r8.next()
            X.15qe r7 = (X.C20688115qe) r7
            if (r7 == 0) goto L2d
            java.lang.String r6 = r7.LJIILL()
            if (r6 == 0) goto L2d
            int r1 = r6.hashCode()
            r0 = -906336856(0xffffffffc9fa65a8, float:-2051253.0)
            if (r1 == r0) goto L96
            r0 = 109400031(0x6854fdf, float:5.01464E-35)
            if (r1 == r0) goto L89
            r0 = 949444906(0x3897612a, float:7.218339E-5)
            if (r1 != r0) goto L2d
            java.lang.String r0 = "collect"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L2d
            android.view.View r6 = r9.LJJJJZI(r2)
        L60:
            if (r6 == 0) goto L2d
            X.16RH r0 = r9.w
            X.16Lv r0 = r0.X2()
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.e
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r1 = 0
            if (r0 == 0) goto L7b
            r6.setVisibility(r1)
            goto L2d
        L7b:
            r0 = 6
            if (r10 == r0) goto L85
            r0 = 7
            if (r10 == r0) goto L85
            r6.setVisibility(r4)
            goto L2d
        L85:
            r6.setVisibility(r1)
            goto L2d
        L89:
            java.lang.String r0 = "share"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L2d
            android.view.View r6 = r9.LJJJJZI(r5)
            goto L60
        L96:
            java.lang.String r0 = "search"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L2d
            java.lang.String r1 = r7.LJIIJ()
            java.lang.String r0 = "0"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L2d
            android.view.View r6 = r9.LJJJJZI(r3)
            goto L60
        Laf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trade.goods.view.MenuGoodsHeaderView.LJJJLIIL(int, java.util.List):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIJ(boolean r10, boolean r11) {
        /*
            r9 = this;
            r3 = r9
            float r1 = r3.getAlpha()
            r0 = 0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto Le
            r0 = 1
            r3.LJJL(r0)
        Le:
            r2 = 2131406936(0x7f0ab058, float:1.843491E38)
            android.view.View r1 = r3.LJJJJZI(r2)
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            r0 = 0
            r1.setVisibility(r0)
            android.view.View r4 = r3.LJJJJZI(r2)
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            if (r10 == 0) goto L60
            com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel r0 = r3.getModel()
            if (r0 == 0) goto L7f
            java.lang.Object r0 = r0.LIZJ()
            X.16SM r0 = (X.C16SM) r0
            if (r0 == 0) goto L7f
            X.16Rm r0 = r0.LJIILL()
            if (r0 == 0) goto L7f
            X.16Ro r0 = r0.LIZ()
            if (r0 == 0) goto L7f
            java.lang.String r5 = r0.LIZLLL()
        L41:
            java.lang.String r0 = "#161823"
            if (r11 == 0) goto L5b
            if (r10 == 0) goto L54
            int r7 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
        L4b:
            r6 = 2131242379(0x7f082d8b, float:1.8101148E38)
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            r3.LJJLIIIJILLIZJL(r4, r5, r6, r7, r8)
            return
        L54:
            java.lang.String r0 = "#FFFFFF"
            int r7 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
            goto L4b
        L5b:
            int r7 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
            goto L4b
        L60:
            com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel r0 = r3.getModel()
            if (r0 == 0) goto L7f
            java.lang.Object r0 = r0.LIZJ()
            X.16SM r0 = (X.C16SM) r0
            if (r0 == 0) goto L7f
            X.16Rm r0 = r0.LJIILL()
            if (r0 == 0) goto L7f
            X.16Ro r0 = r0.LIZLLL()
            if (r0 == 0) goto L7f
            java.lang.String r5 = r0.LIZLLL()
            goto L41
        L7f:
            r5 = 0
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trade.goods.view.MenuGoodsHeaderView.LJJLIIJ(boolean, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIL(androidx.recyclerview.widget.RecyclerView r10, java.util.Map<java.lang.String, java.lang.Integer> r11) {
        /*
            r9 = this;
            boolean r0 = r9.S
            if (r0 == 0) goto L5
            return
        L5:
            androidx.recyclerview.widget.RecyclerView$LayoutManager r8 = r10.getLayoutManager()
            if (r8 != 0) goto Lc
            return
        Lc:
            boolean r0 = r8 instanceof androidx.recyclerview.widget.LinearLayoutManager
            r6 = 0
            r1 = -1
            if (r0 == 0) goto L6f
            r0 = r8
            androidx.recyclerview.widget.LinearLayoutManager r0 = (androidx.recyclerview.widget.LinearLayoutManager) r0
            int r7 = r0.findFirstVisibleItemPosition()
        L19:
            if (r7 == r1) goto Ldf
            X.16RH r0 = r9.w
            X.16Lv r0 = r0.X2()
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.e
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L87
            r5 = 1
            r3 = r6
            r4 = 1
        L32:
            int r0 = r7 + r4
            android.view.View r2 = r8.findViewByPosition(r0)
            if (r2 == 0) goto L67
            int r1 = r2.getTop()
            int r0 = r9.I
            if (r1 > r0) goto Lb0
            int r0 = r2.getHeight()
            if (r0 <= r5) goto Lb0
            java.util.List r0 = com.bytedance.commerce.base.view.ViewKt.getChildren(r2)
            java.util.Iterator r2 = r0.iterator()
        L50:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L6d
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
            if (r0 == 0) goto L50
        L5e:
            android.view.View r1 = (android.view.View) r1
            boolean r0 = r1 instanceof com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
            if (r0 == 0) goto L67
            r3 = r1
            com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView r3 = (com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView) r3
        L67:
            int r4 = r4 + 1
            r0 = 6
            if (r4 >= r0) goto Lb0
            goto L32
        L6d:
            r1 = r6
            goto L5e
        L6f:
            boolean r0 = r8 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager
            if (r0 == 0) goto Ldf
            r0 = r8
            androidx.recyclerview.widget.StaggeredGridLayoutManager r0 = (androidx.recyclerview.widget.StaggeredGridLayoutManager) r0
            int[] r0 = r0.findFirstVisibleItemPositions(r6)
            if (r0 == 0) goto Ldf
            java.lang.Integer r0 = kotlin.collections.ArraysKt.firstOrNull(r0)
            if (r0 == 0) goto Ldf
            int r7 = r0.intValue()
            goto L19
        L87:
            android.view.View r0 = r8.findViewByPosition(r7)
            if (r0 == 0) goto Ldd
            java.util.List r0 = com.bytedance.commerce.base.view.ViewKt.getChildren(r0)
            if (r0 == 0) goto Ldd
            java.util.Iterator r1 = r0.iterator()
        L97:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Ldb
            java.lang.Object r3 = r1.next()
            boolean r0 = r3 instanceof com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
            if (r0 == 0) goto L97
        La5:
            android.view.View r3 = (android.view.View) r3
        La7:
            boolean r0 = r3 instanceof com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
            if (r0 == 0) goto Laf
            com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView r3 = (com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView) r3
            if (r3 != 0) goto Lb2
        Laf:
            return
        Lb0:
            if (r3 == 0) goto L87
        Lb2:
            com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel r0 = r3.getModel()
            if (r0 == 0) goto Lbe
            X.0zhb r0 = r0.LIZIZ
            if (r0 == 0) goto Lbe
            java.lang.String r6 = r0.LIZIZ
        Lbe:
            java.lang.Object r0 = r11.get(r6)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto Lda
            int r1 = r0.intValue()
            r0 = 0
            r9.T = r0
            com.google.android.material.tabs.TabLayout r0 = r9.U
            if (r0 == 0) goto Lda
            com.google.android.material.tabs.TabLayout$Tab r0 = r0.getTabAt(r1)
            if (r0 == 0) goto Lda
            r0.select()
        Lda:
            return
        Ldb:
            r3 = r6
            goto La5
        Ldd:
            r3 = r6
            goto La7
        Ldf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trade.goods.view.MenuGoodsHeaderView.LJJLIL(androidx.recyclerview.widget.RecyclerView, java.util.Map):void");
    }

    public final void LJJLIIIJ(ImageView imageView, String str, int i) {
        if (str != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
            lightenImageRequestBuilderLoad.intoImageView(imageView);
            lightenImageRequestBuilderLoad.LJIJI = i;
            lightenImageRequestBuilderLoad.display();
            return;
        }
        imageView.setImageDrawable(ContextCompat.getDrawable(getContext(), i));
    }

    public final void LJJLIIIJILLIZJL(ImageView imageView, String str, int i, int i2, Boolean bool) {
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

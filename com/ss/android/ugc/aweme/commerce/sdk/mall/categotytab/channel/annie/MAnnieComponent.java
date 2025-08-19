package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.annie;

import X.C01SQ;
import X.C039G;
import X.C047S;
import X.C0N6K;
import X.C0N6Q;
import X.C0N89;
import X.C0N8N;
import X.C0N94;
import X.C0N99;
import X.C0N9V;
import X.C0NE6;
import X.C0NGJ;
import X.C0NIQ;
import X.C0O4K;
import X.C508730JqW;
import X.C583870MoQ;
import X.C594480NDf;
import X.C595690NHw;
import X.C595700NHx;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.api.mall.model.MallCategoryTab;
import com.bytedance.android.shopping.api.mall.model.SkinConfig;
import com.bytedance.android.shopping.api.mall.model.SkinConfigPage;
import com.bytedance.android.shopping.api.mall.model.SkinConfigStyle;
import com.bytedance.android.shopping.api.mall.multitab.RefreshType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseViewComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallPageState;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.utils.CategorySettingCenter;
import com.ss.android.ugc.aweme.commerce.sdk.widget.ECScrollWebContainer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class MAnnieComponent extends MallBaseViewComponent<ViewModel, C0N99> {
    public static final /* synthetic */ Collection r;
    public ViewGroup d;
    public Boolean e;
    public String f;
    public FrameLayout g;
    public SmartRefreshLayout h;
    public ECScrollWebContainer i;
    public C595690NHw j;
    public C595700NHx k;
    public Map<String, Object> l = new LinkedHashMap();

    /* renamed from: m, reason: collision with root package name */
    public final Map<String, Object> f9093m = new LinkedHashMap();
    public final List<C0N9V> n = new ArrayList();
    public Map<String, Object> o = new LinkedHashMap();
    public boolean p;
    public boolean q;

    static {
        ArrayList arrayList = new ArrayList(6);
        r = arrayList;
        arrayList.add(new C0O4K(201, 0, MallPageState.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(202, 0, MallPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(203, 0, MallPageState.VISIBILITY_CHANGED, false, "onPageVisibilityChanged"));
        arrayList.add(new C0O4K(204, 0, MallPageState.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(205, 0, MallPageState.ON_PAUSE, false, "onPause"));
        arrayList.add(new C0O4K(206, 0, MallPageState.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final Collection<C0O4K<MallPageState>> getComponentMessages() {
        return r;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final String key() {
        return "MAnnieComponent";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJI() {
        SmartRefreshLayout smartRefreshLayout;
        SmartRefreshLayout smartRefreshLayout2 = this.h;
        if (smartRefreshLayout2 != null && smartRefreshLayout2.getVisibility() == 0 && (smartRefreshLayout = this.h) != null) {
            smartRefreshLayout.finishRefresh();
        }
        if (((C0N99) LIZLLL()).LJFF.getValue() == RefreshType.BOTTOM_TAP) {
            C0NE6.d4.getClass();
            C0NE6 c0ne6LIZ = C0NGJ.LIZ();
            if (c0ne6LIZ != null) {
                c0ne6LIZ.Kp();
            }
        }
        ((C0N99) LIZLLL()).LJFF.setValue(null);
    }

    public final void LJIIIIZZ() {
        C595690NHw c595690NHw = this.j;
        if (c595690NHw != null) {
            c595690NHw.release();
        }
        this.j = null;
        C595700NHx c595700NHx = this.k;
        if (c595700NHx != null) {
            c595700NHx.release();
        }
        this.k = null;
        this.p = false;
        this.q = false;
        this.l.clear();
        ((LinkedHashMap) this.f9093m).clear();
        this.o.clear();
        this.f = null;
        Iterator<C0N9V> it = this.n.iterator();
        while (it.hasNext()) {
            it.next().onRelease();
        }
        ((ArrayList) this.n).clear();
    }

    /* JADX WARN: Code restructure failed: missing block: B:211:0x03fd, code lost:
    
        if (r2 == null) goto L212;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x0415, code lost:
    
        if (r2 == null) goto L212;
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x041a, code lost:
    
        r7 = kotlin.collections.MapsKt__MapsJVMKt.mapOf(kotlin.TuplesKt.to("ec_multi_mall_props", com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new org.json.JSONObject(r46.o))));
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x042e, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x042f, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, "c.s.a.u.aw.com2.sd.ma.cat1.cha1.ann.man5", "lowecom2", "java/lang/Exception", r7);
        com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r6);
        r7 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0418  */
    /* JADX WARN: Type inference failed for: r1v111, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v112 */
    /* JADX WARN: Type inference failed for: r1v117, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r46v0, types: [com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.annie.MAnnieComponent, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII() {
        /*
            Method dump skipped, instructions count: 1515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.annie.MAnnieComponent.LJII():void");
    }

    public final void LJFF(boolean z) {
        if (z) {
            FrameLayout frameLayout = this.g;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            SmartRefreshLayout smartRefreshLayout = this.h;
            if (smartRefreshLayout != null) {
                smartRefreshLayout.setVisibility(0);
                return;
            }
            return;
        }
        FrameLayout frameLayout2 = this.g;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        SmartRefreshLayout smartRefreshLayout2 = this.h;
        if (smartRefreshLayout2 == null) {
            return;
        }
        smartRefreshLayout2.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseViewComponent, X.InterfaceC202376140l
    public final View LJJJIL(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.g = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.i1n);
        this.h = (SmartRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.ywc);
        this.i = (ECScrollWebContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.i1o);
        this.d = parent;
        return parent;
    }

    public final void LJIIJJI(Uri uri) {
        String queryParameter;
        String strLIZ;
        Unit unit = null;
        if (uri != null && (queryParameter = uri.getQueryParameter("web_bg_color")) != null && queryParameter.length() != 0 && (strLIZ = C01SQ.LIZ(queryParameter)) != null && strLIZ.length() != 0) {
            try {
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZ);
                ViewGroup viewGroup = this.d;
                if (viewGroup != null) {
                    viewGroup.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                }
                SmartRefreshLayout smartRefreshLayout = this.h;
                if (smartRefreshLayout != null) {
                    smartRefreshLayout.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                }
                FrameLayout frameLayout = this.g;
                if (frameLayout != null) {
                    frameLayout.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                }
                ECScrollWebContainer eCScrollWebContainer = this.i;
                if (eCScrollWebContainer != null) {
                    eCScrollWebContainer.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                    unit = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.cat1.cha1.ann.man5", "sewebgcol", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIL(boolean z) {
        Unit unit;
        MutableLiveData<C583870MoQ> mutableLiveData;
        C583870MoQ value;
        C595690NHw c595690NHw;
        if (this.j != null) {
            try {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C0N6Q c0n6q = ((C0N99) LIZLLL()).LIZIZ;
                if (c0n6q != null && (mutableLiveData = c0n6q.LJFF) != null && (value = mutableLiveData.getValue()) != null) {
                    if (LJIIJ(linkedHashMap, z, value.LIZ, true) && (c595690NHw = this.j) != null) {
                        c595690NHw.sendJsEvent("ec.event.mallCategoryThemeChanged", new JSONObject(linkedHashMap));
                    }
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.cha1.ann.man5", "thechalis", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
                Result.m1866constructorimpl(ResultKt.createFailure(e));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIIZ(boolean z) {
        String tabId;
        if (!this.q || Intrinsics.areEqual(Boolean.valueOf(z), this.e)) {
            return;
        }
        this.e = Boolean.valueOf(z);
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("visible", Boolean.valueOf(z));
        jSONObject.putOpt("timestamp", Long.valueOf(System.currentTimeMillis()));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.putOpt("is_visible", Boolean.valueOf(z));
        MallCategoryTab value = ((C0N99) LIZLLL()).LIZJ.getValue();
        if (value == null || (tabId = value.getTabId()) == null) {
            tabId = "";
        }
        jSONObject2.putOpt("tab_id", tabId);
        C595700NHx c595700NHx = this.k;
        if (c595700NHx != null) {
            c595700NHx.sendJsEvent("mall_tab_visibility_change", jSONObject2);
        }
        C595700NHx c595700NHx2 = this.k;
        if (c595700NHx2 != null) {
            c595700NHx2.sendJsEvent("H5_visibilityChange", jSONObject);
        }
        C595700NHx c595700NHx3 = this.k;
        if (c595700NHx3 != null) {
            c595700NHx3.sendJsEvent("pageVisibilityChange", jSONObject);
        }
        C595690NHw c595690NHw = this.j;
        if (c595690NHw != null) {
            c595690NHw.sendJsEvent("mall_tab_visibility_change", jSONObject2);
        }
        C595690NHw c595690NHw2 = this.j;
        if (c595690NHw2 != null) {
            c595690NHw2.sendJsEvent("H5_visibilityChange", jSONObject);
        }
        C595690NHw c595690NHw3 = this.j;
        if (c595690NHw3 != null) {
            c595690NHw3.sendJsEvent("pageVisibilityChange", jSONObject);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent
    public final void LJ(int i, Bundle bundle, C039G c039g) {
        C0N6K c0n6k;
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        FrameLayout.LayoutParams layoutParams3;
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<C583870MoQ> mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3;
        if (i == 201) {
            ((C0N99) LIZLLL()).LJFF.observe(LIZJ(), new C508730JqW(new ALambdaS898S0100000_14(this, 516)));
            ((C0N99) LIZLLL()).LJ.observe(LIZJ(), new C508730JqW(new ALambdaS898S0100000_14(this, 517)));
            MCTFMiddleware mCTFMiddleware = ((C0N99) LIZLLL()).LIZ;
            if (mCTFMiddleware != null && (mutableLiveData3 = mCTFMiddleware.LJIILIIL) != null) {
                mutableLiveData3.observe(LIZJ(), new C508730JqW(new ALambdaS898S0100000_14(this, 518)));
            }
            C0N6Q c0n6q = ((C0N99) LIZLLL()).LIZIZ;
            if (c0n6q != null && (mutableLiveData2 = c0n6q.LJFF) != null) {
                mutableLiveData2.observe(LIZJ(), new C508730JqW(new ALambdaS898S0100000_14(this, 519)));
            }
            C0N6Q c0n6q2 = ((C0N99) LIZLLL()).LIZIZ;
            if (c0n6q2 != null && (mutableLiveData = c0n6q2.LIZIZ) != null) {
                mutableLiveData.observe(LIZJ(), new C508730JqW(new ALambdaS898S0100000_14(this, 520)));
            }
            C0NIQ c0niq = C0NIQ.LIZ;
            MAnnieComponent$onCreate$6 mAnnieComponent$onCreate$6 = new MAnnieComponent$onCreate$6(this);
            c0niq.getClass();
            C0NIQ.LIZ(mAnnieComponent$onCreate$6);
            ((C0N99) LIZLLL()).LIZJ();
            ((C0N99) LIZLLL()).LIZJ.observe(LIZJ(), new C508730JqW(new ALambdaS898S0100000_14(this, 521)));
            return;
        }
        ViewGroup.LayoutParams layoutParams4 = null;
        if (i == 202) {
            int iLIZIZ = C594480NDf.LIZIZ(LIZJ().getActivity());
            FrameLayout frameLayout = this.g;
            if (frameLayout != null) {
                layoutParams = frameLayout.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams3 = (FrameLayout.LayoutParams) layoutParams) != null) {
                layoutParams3.bottomMargin = C047S.LIZ(Integer.valueOf(iLIZIZ));
            }
            SmartRefreshLayout smartRefreshLayout = this.h;
            if (smartRefreshLayout != null) {
                layoutParams4 = smartRefreshLayout.getLayoutParams();
            }
            if ((layoutParams4 instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams4) != null) {
                layoutParams2.bottomMargin = C047S.LIZ(Integer.valueOf(iLIZIZ));
            }
            LJII();
            return;
        }
        if (i == 203) {
            if (CategorySettingCenter.LIZ() && (c039g instanceof C0N6K) && (c0n6k = (C0N6K) c039g) != null) {
                C0N94 c0n94 = c0n6k.LIZIZ;
                if ((c0n94 instanceof C0N8N) || (c0n94 instanceof C0N89)) {
                    LJIIIZ(c0n6k.LIZ);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 204) {
            if (((C0N99) LIZLLL()).LIZ()) {
                LJIIIZ(true);
            }
        } else if (i == 205) {
            if (((C0N99) LIZLLL()).LIZ()) {
                LJIIIZ(false);
            }
        } else if (i == 206) {
            LJIIIIZZ();
            C0NIQ c0niq2 = C0NIQ.LIZ;
            MAnnieComponent$onDestroy$1 mAnnieComponent$onDestroy$1 = new MAnnieComponent$onDestroy$1(this);
            c0niq2.getClass();
            C0NIQ.LJ(mAnnieComponent$onDestroy$1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJIIJ(Map<String, Object> map, boolean z, SkinConfig skinConfig, boolean z2) {
        String bgUrl;
        SkinConfigPage pageStyle;
        SkinConfigPage pageStyle2;
        if (z2 && Intrinsics.areEqual(Boolean.valueOf(z), ((C0N99) LIZLLL()).LJIIIIZZ) && Intrinsics.areEqual(skinConfig, ((C0N99) LIZLLL()).LJII)) {
            return false;
        }
        ((C0N99) LIZLLL()).LJIIIIZZ = Boolean.valueOf(z);
        ((C0N99) LIZLLL()).LJII = skinConfig;
        SkinConfigStyle dark = skinConfig.getDark();
        String bgUrl2 = null;
        if (dark != null && (pageStyle2 = dark.getPageStyle()) != null) {
            bgUrl = pageStyle2.getBgUrl();
        } else {
            bgUrl = null;
        }
        SkinConfigStyle light = skinConfig.getLight();
        if (light != null && (pageStyle = light.getPageStyle()) != null) {
            bgUrl2 = pageStyle.getBgUrl();
        }
        Pair[] pairArr = new Pair[2];
        if (bgUrl2 == null) {
            bgUrl2 = " ";
        }
        String str = "light";
        pairArr[0] = TuplesKt.to("light", bgUrl2);
        if (bgUrl == null) {
            bgUrl = "";
        }
        pairArr[1] = TuplesKt.to("dark", bgUrl);
        map.put("bg_url", MapsKt__MapsKt.mapOf(pairArr));
        if (z) {
            str = "dark";
        }
        map.put("theme", str);
        return true;
    }
}

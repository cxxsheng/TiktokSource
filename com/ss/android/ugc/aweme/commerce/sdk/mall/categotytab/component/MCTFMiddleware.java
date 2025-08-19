package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component;

import X.AbstractC21647719h2;
import X.AbstractC582470MmA;
import X.C017Y;
import X.C086X;
import X.C0N6A;
import X.C0N6B;
import X.C0N6J;
import X.C0N7R;
import X.C0N89;
import X.C0N8B;
import X.C0N8D;
import X.C0N8K;
import X.C0N94;
import X.C0NEH;
import X.C0NFX;
import X.C555301zI;
import X.C565630M0g;
import X.C582920Mmt;
import X.C589380MxJ;
import X.C593020N7p;
import X.C593080N7v;
import X.C593480N9j;
import X.C593550N9q;
import X.C594480NDf;
import X.InterfaceC584140Mor;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.service.ECAppStateManager;
import com.bytedance.android.shopping.api.mall.IECNativeHomeService;
import com.bytedance.android.shopping.api.mall.categorytab.CategoryTabId;
import com.bytedance.android.shopping.api.mall.categorytab.ability.EnterPageType;
import com.bytedance.android.shopping.mall.homepage.pagecard.monitor.MallDeliveryMonitor;
import com.bytedance.android.shopping.mall.impl.IECNativeMallHomePageServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.MallCategoryTabFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.event.EventActionImpl;
import com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MixedMallPreloadUtil;
import com.ss.android.ugc.aweme.commerce.sdk.mall.util.MallDeliveryUtil;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class MCTFMiddleware extends C582920Mmt {
    public final MallCategoryTabFragment LIZ;
    public final C0N7R LIZIZ;
    public boolean LIZJ;
    public long LIZLLL;
    public long LJ;
    public final MutableLiveData<String> LJFF;
    public boolean LJI;
    public final C593080N7v LJII;
    public final ECAppStateManager LJIIIIZZ;
    public final C593020N7p LJIIIZ;
    public final MCTFMiddleware$pageStateHelper$1 LJIIJ;
    public String LJIIJJI;
    public final MutableLiveData<Boolean> LJIIL;
    public final MutableLiveData<Boolean> LJIILIIL;
    public final EventActionImpl LJIILJJIL;
    public final C0N6A LJIILL;
    public final MutableLiveData<Boolean> LJIILLIIL;
    public long LJIIZILJ;
    public final MutableLiveData<Map<String, String>> LJIJ;
    public final MutableLiveData<C086X> LJIJI;
    public final List<InterfaceC584140Mor> LJIJJ;
    public final List<C0N6J> LJIJJLI;
    public String LJIL;
    public boolean LJJ;
    public String LJJI;
    public final Lazy LJJIFFI;

    public final Bundle LIZ() {
        Activity activity;
        Intent intent;
        if (C0NEH.LIZJ && !this.LIZJ) {
            return new Bundle();
        }
        Context context = this.LIZ.getContext();
        if (!(context instanceof Activity) || (activity = (Activity) context) == null || (intent = activity.getIntent()) == null) {
            return null;
        }
        return intent.getExtras();
    }

    public final void LJII() {
        EventActionImpl eventActionImpl = this.LJIILJJIL;
        Map<String, Object> paramsMap = this.LIZ.l;
        eventActionImpl.getClass();
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        Map map = (Map) eventActionImpl.LIZ.getValue();
        Object obj = paramsMap.get("enter_from");
        if (!(obj instanceof String) || obj == null) {
            obj = "";
        }
        map.put("enter_from", obj);
        map.put("previous_page", obj);
        map.put("page_name", "xtab_homepage");
    }

    public final void LIZLLL() {
        String strLIZ = C0NFX.LIZ();
        MallCategoryTabFragment mallCategoryTabFragment = this.LIZ;
        mallCategoryTabFragment.getClass();
        Intrinsics.checkNotNullParameter(strLIZ, "<set-?>");
        mallCategoryTabFragment.q = strLIZ;
        MallCategoryTabFragment mallCategoryTabFragment2 = this.LIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from", strLIZ);
        linkedHashMap.put("page_name", "xtab_homepage");
        linkedHashMap.put("skin_sp_name", "js_kv_methods_20191113");
        linkedHashMap.put("skin_sp_key", "ecom_skin_config_v1");
        Float fLIZ = C555301zI.LIZ();
        if (fLIZ != null) {
            linkedHashMap.put("ec_device_score", String.valueOf(fLIZ.floatValue()));
        }
        mallCategoryTabFragment2.getClass();
        mallCategoryTabFragment2.l = linkedHashMap;
        MallCategoryTabFragment mallCategoryTabFragment3 = this.LIZ;
        mallCategoryTabFragment3.EV();
        C593480N9j.LIZ(mallCategoryTabFragment3.l);
        C593550N9q.LIZ(mallCategoryTabFragment3.l);
        mallCategoryTabFragment3.FV("xtab_homepage");
        MixedMallPreloadUtil mixedMallPreloadUtil = MixedMallPreloadUtil.LIZ;
        Map<String, Object> map = mallCategoryTabFragment3.l;
        mixedMallPreloadUtil.getClass();
        MixedMallPreloadUtil.LJIIIIZZ(map);
    }

    public final boolean LJ() {
        FragmentActivity activity = this.LIZ.getActivity();
        if (activity == null) {
            return false;
        }
        AbstractC21647719h2.w.getClass();
        String str = C565630M0g.LIZ(activity).j;
        boolean zAreEqual = Intrinsics.areEqual(str, "MALL");
        if (!zAreEqual) {
            Lazy lazy = ECMallLogUtil.LIZ;
            C589380MxJ c589380MxJ = C589380MxJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isInMall = false, state = ");
            sb.append(this.LIZ.getLifecycle().getCurrentState());
            sb.append(", isVisible = ");
            sb.append(this.LIZ.isVisible());
            sb.append(", currentBottomTabName = ");
            sb.append(str);
            ECMallLogUtil.LIZLLL(c589380MxJ, StringBuilderCache.release(sb));
        }
        return zAreEqual;
    }

    public final void LJIIIIZZ(Uri uri) {
        String query;
        MallCategoryTabFragment mallCategoryTabFragment = this.LIZ;
        if (uri == null || (query = uri.getQuery()) == null) {
            query = "";
        }
        mallCategoryTabFragment.getClass();
        mallCategoryTabFragment.f9090m = query;
        if (this.LIZ.f9090m.length() > 0 && uri != null) {
            String string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            this.LJIIJJI = string;
        }
    }

    public final void LIZIZ(boolean z) {
        long jLongValue;
        View view;
        if (z && this.LIZ.u > 0) {
            long jCurrentTimeMillis = (System.currentTimeMillis() - this.LIZ.u) / 1000;
            Long lLIZ = C017Y.LIZ().LIZ();
            if (lLIZ != null) {
                jLongValue = lLIZ.longValue();
            } else {
                jLongValue = Long.MAX_VALUE;
            }
            if (jCurrentTimeMillis > jLongValue && (view = this.LIZ.getView()) != null) {
                TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0N6C
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C0N6B c0n6bLJ = C585360Mqp.LJ();
                        if (c0n6bLJ != null) {
                            c0n6bLJ.Jj(EnterPageType.MALL_AUTO_REFRESH, CategoryTabId.HOME.getId());
                        }
                    }
                }, 300L);
            }
        }
    }

    public final void LJI(String str) {
        MallDeliveryMonitor mallDeliveryMonitorLJ;
        if (str != null && str.length() != 0) {
            try {
                String queryParameter = Uri.parse(str).getQueryParameter("delivery_session_id");
                if (queryParameter != null) {
                    this.LJJI = queryParameter;
                    IECNativeHomeService iECNativeHomeServiceLJIILJJIL = IECNativeMallHomePageServiceImpl.LJIILJJIL();
                    if (iECNativeHomeServiceLJIILJJIL != null && (mallDeliveryMonitorLJ = iECNativeHomeServiceLJIILJJIL.LJ()) != null) {
                        mallDeliveryMonitorLJ.LJFF(queryParameter, "mall_enter_time");
                        mallDeliveryMonitorLJ.LJFF(queryParameter, "force_refresh_start_time");
                    }
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.com3.MCTFMiddleware", "onEnterBySchema", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
                Result.m1866constructorimpl(ResultKt.createFailure(e));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFMiddleware$pageStateHelper$1] */
    public MCTFMiddleware(MallCategoryTabFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
        this.LIZIZ = new C0N7R(fragment);
        this.LIZLLL = -1L;
        this.LJFF = new MutableLiveData<>(C594480NDf.LIZ());
        this.LJI = true;
        this.LJII = new C593080N7v();
        this.LJIIIIZZ = new ECAppStateManager();
        this.LJIIIZ = new C593020N7p();
        this.LJIIJ = new AbstractC582470MmA() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFMiddleware$pageStateHelper$1
            public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(537));

            @Override // X.AbstractC582470MmA
            public final boolean LIZ() {
                Boolean value = this.LIZJ.LJIILIIL.getValue();
                Boolean bool = Boolean.TRUE;
                if (!Intrinsics.areEqual(value, bool)) {
                    return false;
                }
                if (((Boolean) this.LIZIZ.getValue()).booleanValue()) {
                    MCTFMiddleware mCTFMiddleware = this.LIZJ;
                    mCTFMiddleware.getClass();
                    Activity topActivity = ActivityStack.getTopActivity();
                    if (Intrinsics.areEqual(mCTFMiddleware.LJIILLIIL.getValue(), bool) || !(topActivity instanceof IMainActivity) || !mCTFMiddleware.LJ()) {
                        return false;
                    }
                }
                return true;
            }
        };
        this.LJIIJJI = "";
        this.LJIIL = fragment.K;
        this.LJIILIIL = new MutableLiveData<>(Boolean.TRUE);
        EventActionImpl eventActionImpl = new EventActionImpl();
        this.LJIILJJIL = eventActionImpl;
        this.LJIILL = new C0N6A(eventActionImpl, this);
        this.LJIILLIIL = new MutableLiveData<>();
        this.LJIJ = new MutableLiveData<>();
        this.LJIJI = new MutableLiveData<>();
        this.LJIJJ = new ArrayList();
        this.LJIJJLI = new ArrayList();
        this.LJIL = "";
        this.LJJIFFI = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 873));
    }

    public final void LJFF(String source, boolean z) {
        C0N94 c0n94;
        String str;
        C0N8K c0n8k;
        Intrinsics.checkNotNullParameter(source, "source");
        this.LJIL = source;
        this.LJJ = z;
        Iterator it = ((ArrayList) this.LJIJJ).iterator();
        while (it.hasNext()) {
            ((InterfaceC584140Mor) it.next()).LIZ(this.LJIL, this.LJJ);
        }
        if (Intrinsics.areEqual(source, "bottom_tab")) {
            c0n94 = new C0N89() { // from class: X.0N8A
            };
        } else if (Intrinsics.areEqual(source, "secondary_page")) {
            c0n94 = C0N8D.LIZIZ;
        } else {
            c0n94 = C0N8B.LIZIZ;
        }
        C0N6B c0n6bLIZJ = this.LIZIZ.LIZJ();
        ActivityResultCaller activityResultCallerL = null;
        if (c0n6bLIZJ != null) {
            activityResultCallerL = c0n6bLIZJ.L();
        }
        if ((activityResultCallerL instanceof C0N8K) && (c0n8k = (C0N8K) activityResultCallerL) != null) {
            c0n8k.Rs(z, c0n94);
        }
        if (!z && (str = this.LJJI) != null) {
            MallDeliveryUtil.LIZ(str);
        }
    }

    public final void LIZJ(String routerParams, String str) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(routerParams, "routerParams");
        if (routerParams.length() == 0) {
            return;
        }
        LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("schema://mall/xtab?");
        sb.append(routerParams);
        Uri uri = Uri.parse(StringBuilderCache.release(sb));
        if (uri.isHierarchical()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            for (String str2 : queryParameterNames) {
                String queryParameter = uri.getQueryParameter(str2);
                if (queryParameter != null && queryParameter.length() != 0 && !Intrinsics.areEqual(str2, "enter_from")) {
                    linkedHashMap.put(str2, queryParameter);
                }
            }
            this.LJIJ.setValue(linkedHashMap);
        }
        Map<String, Object> map = this.LIZ.l;
        if (str != null && str.length() != 0) {
            this.LIZ.r = str;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LIZ.q);
            sb2.append('.');
            sb2.append(str);
            strLIZ = StringBuilderCache.release(sb2);
        } else {
            strLIZ = C0NFX.LIZ();
        }
        map.put("enter_from", strLIZ);
    }
}

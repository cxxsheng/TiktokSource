package com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.backview;

import O.O;
import X.AnonymousClass0144;
import X.C028B;
import X.C07F3;
import X.C0NE0;
import X.C0NE1;
import X.C0NE9;
import X.C0NF1;
import X.C0NF2;
import X.C0NFI;
import X.C0NFJ;
import X.C0NFK;
import X.C0NFX;
import X.C0NH2;
import X.C0NH5;
import X.C1027220cjF;
import X.C1027390cjW;
import X.C583840MoN;
import X.C587220Mtp;
import X.C595010NFg;
import X.C595020NFh;
import X.C595030NFi;
import X.C595040NFj;
import X.C595050NFk;
import X.C595060NFl;
import X.C595070NFm;
import X.C595080NFn;
import X.C8397039s;
import X.InterfaceC1030760cox;
import X.InterfaceC594940NEz;
import X.InterfaceC595130NFs;
import X.InterfaceC595240NGd;
import Y.AObjectS305S0100000_14;
import Y.AObjectS739S0100000_14;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.livesdkapi.jsb.ExternalJsBridgeMethodInjector;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.api.event.ProductDetailHalfPageCloseEvent;
import com.bytedance.android.shopping.api.mall.IECNativeHomeService;
import com.bytedance.android.shopping.mall.homepage.pagecard.monitor.MallDeliveryMonitor;
import com.bytedance.android.shopping.mall.impl.IECNativeMallHomePageServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ecomcs.service.EcomcsIMServiceImpl;
import com.ss.android.ecomcs.service.api.IEcomcsIMServiceApi;
import com.ss.android.ecomcs.service.api.IFractionEventListener;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commerce.event.ECMallBackViewClickEvent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.backview.MallBackViewComponent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.marketing.api.DeliveryEventManager;
import com.ss.android.ugc.aweme.search.common.ICommonSearchService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class MallBackViewComponent implements C0NE9 {
    public final InterfaceC594940NEz LIZ;
    public final String LIZIZ;
    public final Fragment LIZJ;
    public C0NH2 LIZLLL;
    public C0NH2 LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public final C595050NFk LJIIIZ;
    public final C595010NFg LJIIJ;
    public final MallBackViewComponent$halfProductDetailListener$1 LJIIJJI;
    public final C595060NFl LJIIL;
    public final AObjectS739S0100000_14 LJIILIIL;
    public final C595040NFj LJIILJJIL;
    public final C595030NFi LJIILL;
    public final C595070NFm LJIILLIIL;
    public String LJIIZILJ;
    public final List<String> LJIJ;
    public final C595020NFh LJIJI;
    public final AObjectS305S0100000_14 LJIJJ;
    public final Map<String, JSONObject> LJIJJLI;
    public final Map<String, Float> LJIL;
    public final C0NFI LJJ;
    public final C0NFJ LJJI;
    public final C0NF2 LJJIFFI;

    @Override // X.C0NE9
    public final void LIZ() {
    }

    static {
        new Object() { // from class: X.0NCU
        };
    }

    public final HashMap<String, String> LJFF() {
        PageFinder pageFinderVia = PageFinder.via(this.LIZ.ft());
        if (pageFinderVia != null) {
            C0NFK.LIZ.getClass();
            return C0NFK.LIZIZ(pageFinderVia);
        }
        return new HashMap<>();
    }

    public final boolean LJ() {
        Intent intent;
        Bundle extras;
        FragmentActivity activity = this.LIZJ.getActivity();
        if (activity == null || (intent = activity.getIntent()) == null || (extras = intent.getExtras()) == null) {
            return false;
        }
        String string = extras.getString("schema");
        if (string == null) {
            string = "";
        }
        if (!C0NF1.LIZ(string)) {
            return false;
        }
        View view = this.LIZJ.getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0NFf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    StringBuilder sb;
                    String str;
                    if (Intrinsics.areEqual("top", this.a.LIZIZ)) {
                        sb = StringBuilderCache.get();
                        str = "homepage_top_tab.";
                    } else {
                        sb = StringBuilderCache.get();
                        str = "homepage_bottom_tab.";
                    }
                    sb.append(str);
                    sb.append(this.a.LJI());
                    String previousPage = StringBuilderCache.release(sb);
                    HashMap<String, String> btmParams = this.a.LJFF();
                    Intrinsics.checkNotNullParameter(previousPage, "previousPage");
                    Intrinsics.checkNotNullParameter(btmParams, "btmParams");
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
                    eventMapBuilderNewBuilder.appendParam("page_name", "xtab_homepage");
                    eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
                    eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) btmParams);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("show_ecom_return_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.multitabpage.ECMultiTabLogger", "com.ss.android.ugc.aweme.commerce.sdk.multitabpage.ECMultiTabLogger$Companion", "reportShowReturnButton", "(Ljava/lang/String;Ljava/util/HashMap;)V", "0");
                }
            });
            return true;
        }
        return true;
    }

    public final String LJI() {
        Intent intent;
        Bundle extras;
        FragmentActivity activity = this.LIZJ.getActivity();
        if (activity != null && (intent = activity.getIntent()) != null && (extras = intent.getExtras()) != null) {
            String string = extras.getString("schema");
            if (string == null) {
                string = "";
            }
            try {
                Uri uri = Uri.parse(string);
                Intrinsics.checkNotNull(uri);
                String strLJFF = C028B.LJFF(uri, "enter_from");
                if (strLJFF == null) {
                    return "";
                }
                return strLJFF;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.tra1.bac1.mal", "genf", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return "";
    }

    public final void LJIIJ() {
        LJIJJ();
        LJIJJLI();
        C1027220cjF.LIZIZ().removeFractionListener(this.LJIIJJI, this.LJIILJJIL, this.LJIIL, null, null, this.LJIILL, null);
        ICommonSearchService.LIZ.getClass();
        ICommonSearchService iCommonSearchService = (ICommonSearchService) ServiceManagerExt.getOrNull(ICommonSearchService.class);
        if (iCommonSearchService != null) {
            iCommonSearchService.removeFractionListener(this.LJIIJJI, this.LJIILJJIL, this.LJIIL, null, null, this.LJIILL);
        }
        LJIJI();
        EventCenter.unregisterJsEventSubscriber("ec.paySuccessActionMall", this.LJJIFFI);
    }

    public final void LJIJ() {
        StringBuilder sb;
        String str;
        C0NH2 c0nh2 = this.LIZLLL;
        if (c0nh2 != null && c0nh2.getVisibility() == 0) {
            if (Intrinsics.areEqual("top", this.LIZIZ)) {
                sb = StringBuilderCache.get();
                str = "homepage_top_tab.";
            } else {
                sb = StringBuilderCache.get();
                str = "homepage_bottom_tab.";
            }
            sb.append(str);
            sb.append(LJI());
            C0NFX.LIZLLL(StringBuilderCache.release(sb), "click", LJFF());
        }
        LJIJJ();
        LJIJJLI();
    }

    @Override // X.C0NE9
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
        if (AnonymousClass0144.LIZ()) {
            Iterator it = ((ArrayList) this.LJIJ).iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (str.length() > 0) {
                    ((HashMap) C07F3.LIZLLL().LJFF).remove(str);
                }
            }
        }
    }

    public final void LJIILIIL() {
        Intent intent;
        Bundle extras;
        if (ActivityStack.getTopActivity() instanceof IMainActivity) {
            Boolean boolValueOf = Boolean.valueOf(this.LIZ.eq());
            if (boolValueOf.booleanValue()) {
                boolValueOf.booleanValue();
                LJIJ();
                return;
            }
            return;
        }
        FragmentActivity activity = this.LIZJ.getActivity();
        if (activity != null && (intent = activity.getIntent()) != null && (extras = intent.getExtras()) != null) {
            String string = extras.getString("schema");
            if (string == null) {
                string = "";
            }
            try {
                Uri uri = Uri.parse(string);
                Intrinsics.checkNotNull(uri);
                String strLJFF = C028B.LJFF(uri, "recovery_retain");
                if (strLJFF == null) {
                    strLJFF = "0";
                }
                if (TextUtils.equals(strLJFF, ProfileManager.VERSION)) {
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.tra1.bac1.mal", "neeret7", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (!this.LIZ.lS()) {
            return;
        }
        LJIJ();
    }

    public final void LJIILLIIL() {
        int readHoldCount;
        ReentrantReadWriteLock reentrantReadWriteLock = DeliveryEventManager.LIZ;
        C595010NFg listener = this.LJIIJ;
        Intrinsics.checkNotNullParameter(listener, "listener");
        ReentrantReadWriteLock reentrantReadWriteLock2 = DeliveryEventManager.LIZ;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock2.readLock();
        int i = 0;
        if (reentrantReadWriteLock2.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock2.getReadHoldCount();
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock2.writeLock();
        writeLock.lock();
        try {
            ((Set) DeliveryEventManager.LIZIZ.getValue()).add(listener);
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    public final void LJIIZILJ() {
        Intent intent;
        Bundle extras;
        FragmentActivity activity = this.LIZJ.getActivity();
        if (activity != null && (intent = activity.getIntent()) != null && (extras = intent.getExtras()) != null) {
            String string = extras.getString("schema");
            if (string == null) {
                string = "";
            }
            try {
                Uri uri = Uri.parse(string);
                Intrinsics.checkNotNull(uri);
                String strLJFF = C028B.LJFF(uri, "close_page_show_live_window");
                if (strLJFF == null) {
                    strLJFF = "0";
                }
                if (TextUtils.equals(strLJFF, ProfileManager.VERSION)) {
                    LJIJJ();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.tra1.bac1.mal", "rembacvwhclohalpag", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final void LJIJI() {
        int readHoldCount;
        ReentrantReadWriteLock reentrantReadWriteLock = DeliveryEventManager.LIZ;
        C595010NFg listener = this.LJIIJ;
        Intrinsics.checkNotNullParameter(listener, "listener");
        ReentrantReadWriteLock reentrantReadWriteLock2 = DeliveryEventManager.LIZ;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock2.readLock();
        int i = 0;
        if (reentrantReadWriteLock2.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock2.getReadHoldCount();
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock2.writeLock();
        writeLock.lock();
        try {
            ((Set) DeliveryEventManager.LIZIZ.getValue()).remove(listener);
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    public final void LJIJJ() {
        ViewGroup viewGroup;
        C0NH2 c0nh2 = this.LIZLLL;
        if (c0nh2 == null) {
            return;
        }
        try {
            View view = this.LIZJ.getView();
            if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null && viewGroup.indexOfChild(c0nh2) != -1) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c0nh2);
                this.LIZLLL = null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.tra1.bac1.mal", "remmalbacvfmal", "java/lang/Exception", ProfileManager.VERSION);
            ALog.i("MallBackViewComponent", "removeMallBackViewFromMall");
        }
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        if (iEShoppingService != null) {
            iEShoppingService.removeBackViewAnimListener();
        }
    }

    public final void LJIJJLI() {
        WindowManager windowManager;
        C0NH2 c0nh2 = this.LJ;
        if (c0nh2 == null) {
            return;
        }
        c0nh2.setVisibility(8);
        try {
            C0NH2 c0nh22 = this.LJ;
            if (c0nh22 != null && c0nh22.getHasAddToWindow()) {
                FragmentActivity activity = this.LIZJ.getActivity();
                if (activity != null && (windowManager = activity.getWindowManager()) != null) {
                    try {
                        C0NH2 c0nh23 = this.LJ;
                        WindowViewHook.onWindowViewRemoved(new Object[]{c0nh23});
                        windowManager.removeView(c0nh23);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.tra1.bac1.mal", "remmalbacvfwi", "java/lang/Exception", ProfileManager.VERSION);
                        C0NH2 c0nh24 = this.LJ;
                        if (c0nh24 != null) {
                            c0nh24.setVisibility(8);
                        }
                        this.LJ = null;
                        return;
                    }
                }
                this.LJ = null;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.ma.tra1.bac1.mal", "remmalbacvfwi", "java/lang/Exception", ProfileManager.VERSION);
            ALog.i("MallBackViewComponent", "removeMallBackViewFromWindow");
        }
    }

    public final void LJIL() {
        Intent intent;
        Bundle extras;
        String string;
        IECNativeHomeService iECNativeHomeServiceLJIILJJIL;
        MallDeliveryMonitor mallDeliveryMonitorLJ;
        try {
            FragmentActivity activity = this.LIZJ.getActivity();
            if (activity != null && (intent = activity.getIntent()) != null && (extras = intent.getExtras()) != null && (string = extras.getString("schema")) != null && string.length() > 0 && 1 != 0) {
                Uri uri = Uri.parse(string);
                Intrinsics.checkNotNull(uri);
                String strLJFF = C028B.LJFF(uri, "delivery_session_id");
                if (strLJFF != null && (iECNativeHomeServiceLJIILJJIL = IECNativeMallHomePageServiceImpl.LJIILJJIL()) != null && (mallDeliveryMonitorLJ = iECNativeHomeServiceLJIILJJIL.LJ()) != null && mallDeliveryMonitorLJ.LIZLLL(strLJFF) != null) {
                    mallDeliveryMonitorLJ.LJFF(strLJFF, "view_appeared_time");
                    mallDeliveryMonitorLJ.LJIIIIZZ(new C595080NFn("view_appeared", strLJFF));
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.tra1.bac1.mal", "reportDeliveryActionIfNeed", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
            Result.m1866constructorimpl(ResultKt.createFailure(e));
        }
    }

    public final String LIZLLL() {
        Intent intent;
        Bundle extras;
        JSONObject jSONObjectLJ;
        Unit unit;
        boolean z;
        FragmentActivity activity = this.LIZJ.getActivity();
        if (activity != null && (intent = activity.getIntent()) != null && (extras = intent.getExtras()) != null) {
            String string = extras.getString("schema");
            if (string == null) {
                string = "";
            }
            try {
                Uri uri = Uri.parse(string);
                Intrinsics.checkNotNull(uri);
                String strLJFF = C028B.LJFF(uri, "delivery_value");
                if (strLJFF == null) {
                    strLJFF = "";
                }
                String strLJFF2 = C028B.LJFF(uri, "force_half_guide_value");
                if (strLJFF2 == null) {
                    strLJFF2 = "";
                }
                if (C1027390cjW.LIZ(strLJFF)) {
                    try {
                        return LJII(strLJFF);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.tra1.bac1.mal", "chshoregdilis", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                if (C1027390cjW.LIZ(strLJFF2)) {
                    try {
                        return LJII(strLJFF2);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com2.sd.ma.tra1.bac1.mal", "chshoregdilis", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                }
                String strLJFF3 = C028B.LJFF(uri, "open_detail_params_v2");
                if (strLJFF3 != null) {
                    jSONObjectLJ = C1027390cjW.LJ(strLJFF3);
                } else {
                    jSONObjectLJ = null;
                }
                if (jSONObjectLJ != null) {
                    try {
                        if (jSONObjectLJ.has("url")) {
                            String strOptString = jSONObjectLJ.optString("url");
                            Intrinsics.checkNotNull(strOptString);
                            if (strOptString.length() > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!z) {
                                strOptString = null;
                            }
                            Uri uri2 = Uri.parse(Uri.decode(strOptString));
                            Intrinsics.checkNotNull(uri2);
                            String strLJFF4 = C028B.LJFF(uri2, "url");
                            if (C1027390cjW.LIZ(strLJFF4)) {
                                String path = Uri.parse(strLJFF4).getPath();
                                if (path == null) {
                                    return "";
                                }
                                return path;
                            }
                        }
                        unit = Unit.INSTANCE;
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.com2.sd.ma.tra1.bac1.mal", "chshoregdilis", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th3));
                        return null;
                    }
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.tra1.bac1.mal", "chshoregdilis", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL() {
        /*
            r5 = this;
            X.0NEz r0 = r5.LIZ     // Catch: java.lang.Throwable -> L36
            java.util.Map r1 = r0.getPageInfo()     // Catch: java.lang.Throwable -> L36
            if (r1 != 0) goto Ld
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> L36
            r1.<init>()     // Catch: java.lang.Throwable -> L36
        Ld:
            java.lang.String r0 = "recommendInfo"
            java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Throwable -> L36
            boolean r0 = r1 instanceof java.util.Map     // Catch: java.lang.Throwable -> L36
            if (r0 == 0) goto L49
            java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Throwable -> L36
            if (r1 == 0) goto L49
            java.lang.String r0 = "home_popup_schema"
            java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Throwable -> L36
            boolean r0 = r1 instanceof java.lang.String     // Catch: java.lang.Throwable -> L36
            if (r0 == 0) goto L49
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L36
            if (r1 == 0) goto L49
            java.lang.String r0 = android.net.Uri.decode(r1)     // Catch: java.lang.Throwable -> L36
            android.net.Uri r0 = android.net.Uri.parse(r0)     // Catch: java.lang.Throwable -> L36
            java.lang.String r2 = r0.getPath()     // Catch: java.lang.Throwable -> L36
            goto L4b
        L36:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.com2.sd.ma.tra1.bac1.mal"
            java.lang.String r0 = "ghom1popsc"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L49:
            java.lang.String r2 = ""
        L4b:
            X.0N5m r0 = X.C592470N5m.LIZ
            r0.getClass()
            java.util.Map r1 = X.C592470N5m.LIZ()
            if (r1 != 0) goto L5b
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
        L5b:
            if (r2 == 0) goto L81
            int r0 = r2.length()
            if (r0 == 0) goto L81
            java.lang.String r0 = "ec_mall_seven_split_screen_fallback"
            java.lang.Object r1 = r1.get(r0)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L81
            java.util.List<java.lang.String> r0 = r5.LJIJ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r2)
            X.07F3 r1 = X.C07F3.LIZLLL()
            X.0NFh r0 = r5.LJIJI
            r1.LJII(r2, r0)
        L81:
            boolean r0 = r5.LJ()
            if (r0 == 0) goto L8a
            r5.LJJI()
        L8a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.backview.MallBackViewComponent.LJIILL():void");
    }

    @Override // X.C0NE9
    public final void onCreate() {
        int intValue;
        EventBusWrapper.register(this);
        C1027220cjF.LIZIZ().removeFractionListener(this.LJIIJJI, this.LJIILJJIL, this.LJIIL, null, null, this.LJIILL, null);
        C1027220cjF.LIZIZ().addFractionListener(this.LJIIJJI, this.LJIILJJIL, this.LJIIL, null, null, this.LJIILL, null);
        C1027220cjF.LIZIZ().addBrandMallFractionListener(this.LJIILIIL, null, this.LJIILL);
        ICommonSearchService.LIZ.getClass();
        ICommonSearchService iCommonSearchService = (ICommonSearchService) ServiceManagerExt.getOrNull(ICommonSearchService.class);
        if (iCommonSearchService != null) {
            iCommonSearchService.removeFractionListener(this.LJIIJJI, this.LJIILJJIL, this.LJIIL, null, null, this.LJIILL);
        }
        ICommonSearchService iCommonSearchService2 = (ICommonSearchService) ServiceManagerExt.getOrNull(ICommonSearchService.class);
        if (iCommonSearchService2 != null) {
            iCommonSearchService2.addFractionListener(this.LJIIJJI, this.LJIILJJIL, this.LJIIL, null, null, this.LJIILL);
        }
        C1027220cjF.LIZIZ().addBannerShowListener(this.LJJ);
        C1027220cjF.LIZIZ().addBannerHideListener(this.LJJI);
        IECNativeMallHomePageServiceImpl.LJIILJJIL().LIZIZ(this.LJJ);
        IECNativeMallHomePageServiceImpl.LJIILJJIL().LJII(this.LJJI);
        try {
            intValue = ABManager.getInstance().getIntValue(true, "mall_close_half", 31744, 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.ab.mal35", "ghalecon", "java/lang/Exception", ProfileManager.VERSION);
            intValue = 0;
        }
        this.LJIIIIZZ = intValue;
        ExternalJsBridgeMethodInjector.LIZ.getClass();
        ((CopyOnWriteArrayList) ExternalJsBridgeMethodInjector.LIZJ).add(AFLambdaS311S0000000_14.get$arr$(581));
        String strLIZLLL = LIZLLL();
        if (strLIZLLL != null && strLIZLLL.length() != 0) {
            ((ArrayList) this.LJIJ).add(strLIZLLL);
            C07F3.LIZLLL().LJII(strLIZLLL, this.LJIJI);
        }
        EventCenter.registerJsEventSubscriber("ec.paySuccessActionMall", this.LJJIFFI);
        LJIILLIIL();
    }

    public final void LJJI() {
        Bundle extras;
        String strLJFF;
        String strLJFF2;
        String strLJFF3;
        String str;
        ViewGroup viewGroup;
        C583840MoN c583840MoN;
        Float f;
        StringBuilder sb;
        String str2;
        C0NH2 c0nh2;
        C0NH2 c0nh22;
        Intent intent;
        this.LJFF = 0;
        LJIJJ();
        LJIJJLI();
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        if (iEShoppingService != null) {
            iEShoppingService.addBackViewAnimListener(this.LJIJJ);
        }
        this.LJI = 0;
        FragmentActivity activity = this.LIZJ.getActivity();
        Unit unit = null;
        if (activity != null && (intent = activity.getIntent()) != null) {
            extras = intent.getExtras();
        } else {
            extras = null;
        }
        String str3 = "";
        if (extras != null) {
            String string = extras.getString("schema");
            if (string == null) {
                string = "";
            }
            try {
                Uri uri = Uri.parse(string);
                Intrinsics.checkNotNull(uri);
                String strLJFF4 = C028B.LJFF(uri, "recovery_title");
                if (strLJFF4 == null) {
                    strLJFF4 = "返回上一页";
                }
                strLJFF2 = C028B.LJFF(uri, "recovery_target");
                if (strLJFF2 == null) {
                    strLJFF2 = "";
                }
                strLJFF3 = C028B.LJFF(uri, "recovery_target_params");
                if (strLJFF3 == null) {
                    strLJFF3 = "";
                }
                strLJFF = C028B.LJFF(uri, "force_full_stack");
                if (strLJFF == null) {
                    strLJFF = "0";
                }
                String strLJFF5 = C028B.LJFF(uri, "landing_tabid");
                if (strLJFF5 != null) {
                    str3 = strLJFF5;
                }
                str = str3;
                str3 = strLJFF4;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.tra1.bac1.mal", "gbacvcon", "java/lang/Exception", ProfileManager.VERSION);
                this.LIZLLL = null;
                this.LJ = null;
            }
        } else {
            strLJFF = ProfileManager.VERSION;
            strLJFF2 = "";
            strLJFF3 = "";
            str = "";
        }
        if (Intrinsics.areEqual("top", this.LIZIZ)) {
            sb = StringBuilderCache.get();
            str2 = "homepage_top_tab.";
        } else {
            sb = StringBuilderCache.get();
            str2 = "homepage_bottom_tab.";
        }
        sb.append(str2);
        sb.append(LJI());
        C0NH5 c0nh5 = new C0NH5(str3, strLJFF2, strLJFF3, StringBuilderCache.release(sb), strLJFF, str);
        Context context = this.LIZJ.getContext();
        if (context != null) {
            c0nh2 = new C0NH2(context);
            c0nh2.setBackViewHolder(this.LIZ);
        } else {
            c0nh2 = null;
        }
        this.LIZLLL = c0nh2;
        Context context2 = this.LIZJ.getContext();
        if (context2 != null) {
            c0nh22 = new C0NH2(context2);
            c0nh22.setBackViewHolder(this.LIZ);
        } else {
            c0nh22 = null;
        }
        this.LJ = c0nh22;
        C0NH2 c0nh23 = this.LIZLLL;
        if (c0nh23 != null) {
            c0nh23.LIZIZ(c0nh5);
        }
        C0NH2 c0nh24 = this.LJ;
        if (c0nh24 != null) {
            c0nh24.LIZIZ(c0nh5);
        }
        C0NH2 c0nh25 = this.LIZLLL;
        if (c0nh25 != null) {
            C595050NFk callBack = this.LJIIIZ;
            Intrinsics.checkNotNullParameter(callBack, "callBack");
            c0nh25.n = callBack;
        }
        C0NH2 c0nh26 = this.LJ;
        if (c0nh26 != null) {
            C595050NFk callBack2 = this.LJIIIZ;
            Intrinsics.checkNotNullParameter(callBack2, "callBack");
            c0nh26.n = callBack2;
        }
        C0NH2 c0nh27 = this.LIZLLL;
        if (c0nh27 != null) {
            try {
                View view = this.LIZJ.getView();
                if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                    if (viewGroup.indexOfChild(c0nh27) == -1) {
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                        layoutParams.gravity = 83;
                        layoutParams.bottomMargin = (int) UIUtils.dip2Px(this.LIZJ.getContext(), 123.0f);
                        C587220Mtp c587220MtpLLIIIL = this.LIZ.LLIIIL();
                        if (c587220MtpLLIIIL != null && (c583840MoN = c587220MtpLLIIIL.LIZ) != null && (f = c583840MoN.LIZIZ) != null) {
                            layoutParams.leftMargin = (int) UIUtils.dip2Px(this.LIZJ.getContext(), f.floatValue());
                        }
                        viewGroup.addView(c0nh27, layoutParams);
                        c0nh27.setVisibility(0);
                        unit = Unit.INSTANCE;
                    } else {
                        return;
                    }
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.tra1.bac1.mal", "amalbacvtmal", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public final void LJIIL(int i) {
        int iAbs = this.LJI + Math.abs(i);
        this.LJI = iAbs;
        if (iAbs >= 1000) {
            C0NH2 c0nh2 = this.LIZLLL;
            if (c0nh2 != null) {
                c0nh2.LIZJ();
            }
            C0NH2 c0nh22 = this.LJ;
            if (c0nh22 != null) {
                c0nh22.LIZJ();
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDeliveryUrlEvent(C8397039s event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        String str2 = event.LIZIZ;
        if (str != null && str.length() != 0 && Intrinsics.areEqual(str2, "xtab_homepage")) {
            ((ArrayList) this.LJIJ).add(str);
            C07F3.LIZLLL().LJII(str, this.LJIJI);
        }
    }

    public static String LJII(String str) {
        int length;
        String scheme = Uri.parse(Uri.decode(str)).getScheme();
        if (scheme != null) {
            length = scheme.length();
        } else {
            length = 0;
        }
        String strSubstring = str.substring(length);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        if (StringsKt__StringsJVMKt.startsWith$default(strSubstring, "%3A", false, 2, null)) {
            str = Uri.decode(str);
            Intrinsics.checkNotNullExpressionValue(str, "decode(...)");
        } else if (StringsKt__StringsJVMKt.startsWith$default(strSubstring, "%253A", false, 2, null)) {
            str = Uri.decode(Uri.decode(str));
            Intrinsics.checkNotNullExpressionValue(str, "decode(...)");
        } else if (!StringsKt__StringsJVMKt.startsWith$default(strSubstring, Constants.COLON_SEPARATOR, false, 2, null)) {
            str = "";
        }
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNull(uri);
        String strLJFF = C028B.LJFF(uri, "url");
        if (strLJFF != null && strLJFF.length() != 0) {
            return Uri.parse(strLJFF).getPath();
        }
        return uri.getPath();
    }

    public static void LJJ(String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_success", 0);
            jSONObject.put("enter_from", "feed_photo_product");
            jSONObject.put("error_msg", str);
            jSONObject.put("launch_type", 1);
            jSONObject.put("handle_type", "feed_photo_product");
            jSONObject.put("delivery_end_time", 0);
            jSONObject.put("is_delivery_outer", 1);
            jSONObject.put("app_launch_start_time", 0);
            jSONObject.put("mall_enter_time", 0);
            jSONObject.put("delivery_identify_time", 0);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("ec_mall_delivery", jSONObject, "com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.backview.MallBackViewComponent", "com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.backview.MallBackViewComponent", "reportErrEvent", "(ILjava/lang/String;Ljava/lang/String;)V", "0");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.tra1.bac1.mal", "reportErrEvent", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
            Result.m1866constructorimpl(ResultKt.createFailure(e));
        }
    }

    public final boolean LIZJ(String str) {
        FragmentActivity activity;
        Intent intent;
        Bundle extras;
        String string;
        if (str == null || str.length() == 0 || (activity = this.LIZJ.getActivity()) == null || (intent = activity.getIntent()) == null || (extras = intent.getExtras()) == null || (string = extras.getString("schema")) == null) {
            return false;
        }
        try {
            Uri uri = Uri.parse(string);
            Intrinsics.checkNotNull(uri);
            String strLJFF = C028B.LJFF(uri, "delivery_session_id");
            if (strLJFF == null) {
                strLJFF = "";
            }
            return TextUtils.equals(str, strLJFF);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.tra1.bac1.mal", "checkDeliverySessionId", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public final void LJIIIIZZ(boolean z) {
        C0NH2 c0nh2;
        StringBuilder sb;
        String str;
        if (!z) {
            C0NH2 c0nh22 = this.LIZLLL;
            if ((c0nh22 != null && c0nh22.getVisibility() == 0) || ((c0nh2 = this.LJ) != null && c0nh2.getVisibility() == 0)) {
                if (Intrinsics.areEqual("top", this.LIZIZ)) {
                    sb = StringBuilderCache.get();
                    str = "homepage_top_tab.";
                } else {
                    sb = StringBuilderCache.get();
                    str = "homepage_bottom_tab.";
                }
                sb.append(str);
                sb.append(LJI());
                C0NFX.LIZLLL(StringBuilderCache.release(sb), "exit", LJFF());
            }
            LJIJJ();
            LJIJJLI();
            this.LJFF = 1;
            Dialog dialogLIZJ = C07F3.LIZLLL().LIZJ(this.LJIIZILJ);
            if (dialogLIZJ != null) {
                dialogLIZJ.dismiss();
            }
            ThreadUtils.getMainThreadHandler().post(C0NE0.a);
        }
    }

    public final void LJIIIZ(C583840MoN screenModel) {
        ViewGroup viewGroup;
        FrameLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(screenModel, "screenModel");
        C0NH2 c0nh2 = this.LIZLLL;
        if (c0nh2 == null) {
            return;
        }
        try {
            View view = this.LIZJ.getView();
            Unit unit = null;
            if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                Float f = screenModel.LIZIZ;
                if (viewGroup.indexOfChild(c0nh2) != -1 && f != null) {
                    ViewGroup.LayoutParams layoutParams2 = c0nh2.getLayoutParams();
                    if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                        layoutParams.leftMargin = (int) UIUtils.dip2Px(this.LIZJ.getContext(), f.floatValue());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0nh2, layoutParams);
                        return;
                    }
                }
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.tra1.bac1.mal", "ocon22cha1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LJIILJJIL(boolean z) {
        C0NH2 c0nh2;
        StringBuilder sb;
        String str;
        if (z) {
            C1027220cjF.LIZIZ().tryCloseInnerPage("");
            return;
        }
        C0NH2 c0nh22 = this.LIZLLL;
        if ((c0nh22 != null && c0nh22.getVisibility() == 0) || ((c0nh2 = this.LJ) != null && c0nh2.getVisibility() == 0)) {
            if (Intrinsics.areEqual("top", this.LIZIZ)) {
                sb = StringBuilderCache.get();
                str = "homepage_top_tab.";
            } else {
                sb = StringBuilderCache.get();
                str = "homepage_bottom_tab.";
            }
            sb.append(str);
            sb.append(LJI());
            C0NFX.LIZLLL(StringBuilderCache.release(sb), "exit", LJFF());
        }
        LJIJJ();
        LJIJJLI();
        this.LJFF = 1;
        Dialog dialogLIZJ = C07F3.LIZLLL().LIZJ(this.LJIIZILJ);
        if (dialogLIZJ != null) {
            dialogLIZJ.dismiss();
        }
        ThreadUtils.getMainThreadHandler().post(C0NE1.a);
    }

    public final void LIZIZ(WindowManager windowManager) {
        Activity topActivity;
        FragmentActivity activity;
        Intent intent;
        C0NH2 c0nh2 = this.LJ;
        if (c0nh2 != null && !c0nh2.getHasAddToWindow()) {
            C0NH2 c0nh22 = this.LJ;
            Bundle extras = null;
            if (c0nh22 != null && c0nh22.getWindowToken() != null) {
                return;
            }
            FragmentActivity activity2 = this.LIZJ.getActivity();
            if (activity2 != null && (intent = activity2.getIntent()) != null) {
                extras = intent.getExtras();
            }
            if (extras != null) {
                String string = extras.getString("schema");
                if (string == null) {
                    string = "";
                }
                try {
                    Uri uri = Uri.parse(string);
                    Intrinsics.checkNotNull(uri);
                    if (Intrinsics.areEqual(C028B.LJFF(uri, "show_recovery_after_page_dismiss"), ProfileManager.VERSION)) {
                        return;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.tra1.bac1.mal", "amalbacvtwi", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e.getMessage());
                }
            }
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.width = -2;
            layoutParams.height = -2;
            layoutParams.gravity = 83;
            layoutParams.y = (int) UIUtils.dip2Px(this.LIZJ.getContext(), 123.0f);
            layoutParams.flags = 552;
            layoutParams.format = 1;
            try {
                C0NH2 c0nh23 = this.LJ;
                if (c0nh23 != null) {
                    c0nh23.setHasAddToWindow(true);
                }
                if (windowManager != null || (((topActivity = ActivityStack.getTopActivity()) != null && (windowManager = topActivity.getWindowManager()) != null) || ((activity = this.LIZJ.getActivity()) != null && (windowManager = activity.getWindowManager()) != null))) {
                    C0NH2 c0nh24 = this.LJ;
                    WindowViewHook.onWindowViewAdded(new Object[]{c0nh24, layoutParams});
                    windowManager.addView(c0nh24, layoutParams);
                }
                C0NH2 c0nh25 = this.LJ;
                if (c0nh25 != null) {
                    c0nh25.setVisibility(0);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.ma.tra1.bac1.mal", "amalbacvtwi", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e2, O.C("addMallBackViewToWindow message=", e2.getMessage()));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.0NFr] */
    public final void LJIIJJI(boolean z) {
        Intent intent;
        Bundle extras;
        String string;
        IEcomcsIMServiceApi iEcomcsIMServiceApiLIZLLL;
        LJIILLIIL();
        FragmentActivity activity = this.LIZJ.getActivity();
        if (activity != null && (intent = activity.getIntent()) != null && (extras = intent.getExtras()) != null && (string = extras.getString("schema")) != null) {
            try {
                Uri uri = Uri.parse(string);
                Intrinsics.checkNotNull(uri);
                String strLJFF = C028B.LJFF(uri, "enter_from");
                if (strLJFF == null) {
                    strLJFF = "";
                }
                if (Intrinsics.areEqual(strLJFF, "eccsimmsg")) {
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IEcomcsIMServiceApi.class, false);
                    if (serviceFromMap != null) {
                        iEcomcsIMServiceApiLIZLLL = (IEcomcsIMServiceApi) serviceFromMap;
                    } else {
                        iEcomcsIMServiceApiLIZLLL = EcomcsIMServiceImpl.LIZLLL();
                    }
                    iEcomcsIMServiceApiLIZLLL.LIZJ(this.LJIILLIIL);
                    iEcomcsIMServiceApiLIZLLL.LIZIZ(new InterfaceC595130NFs() { // from class: X.0NFr
                        @Override // X.InterfaceC595130NFs
                        public final void onFailure() {
                        }

                        @Override // X.InterfaceC595130NFs
                        public final void onSuccess() {
                        }
                    }, this.LJIILLIIL);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.tra1.bac1.mal", "registerIMFractionListenerIfNeed", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (!z) {
            return;
        }
        String strLIZLLL = LIZLLL();
        if (strLIZLLL != null && strLIZLLL.length() != 0) {
            ((ArrayList) this.LJIJ).add(strLIZLLL);
            C07F3.LIZLLL().LJII(strLIZLLL, this.LJIJI);
        }
        if (LJ()) {
            LJJI();
        }
        if (this.LJIIIIZZ == 1) {
            ThreadUtils.getMainThreadHandler().post(new Runnable() { // from class: X.0NE5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    EventBusWrapper.post(new ProductDetailHalfPageCloseEvent("top_mall"));
                }
            });
        }
        if (!AnonymousClass0144.LIZ()) {
            EventCenter.registerJsEventSubscriber("ec.paySuccessActionMall", this.LJJIFFI);
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0NFm] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0NFh] */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.0NF2] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0NFk] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0NFg] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.backview.MallBackViewComponent$halfProductDetailListener$1] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0NFj] */
    public MallBackViewComponent(InterfaceC594940NEz holder, String mallLocation) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(mallLocation, "mallLocation");
        this.LIZ = holder;
        this.LIZIZ = mallLocation;
        this.LIZJ = holder.H4();
        this.LJIIIZ = new Function1<Boolean, Unit>() { // from class: X.0NFk
            @Override // kotlin.jvm.functions.Function1
            public final Unit invoke(Boolean bool) {
                boolean zBooleanValue = bool.booleanValue();
                this.a.LJIJJ();
                this.a.LJIJJLI();
                if (zBooleanValue) {
                    EventBusWrapper.post(new ECMallBackViewClickEvent());
                    this.a.LJFF = 1;
                    Dialog dialogLIZJ = C07F3.LIZLLL().LIZJ(this.a.LJIIZILJ);
                    if (dialogLIZJ != null) {
                        dialogLIZJ.dismiss();
                    }
                }
                return Unit.INSTANCE;
            }
        };
        this.LJIIJ = new InterfaceC595240NGd() { // from class: X.0NFg
            @Override // X.InterfaceC595240NGd
            public final void LIZ(String sessionId) throws JSONException {
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                if (this.LIZ.LIZJ(sessionId)) {
                    this.LIZ.LJIIL.LIZ("topTabMall");
                    return;
                }
                ALog.i("MallBackViewComponent", "show delivery marketing sdk sessionId not match");
                this.LIZ.getClass();
                MallBackViewComponent.LJJ("show delivery marketing sdk sessionId not match");
            }

            @Override // X.InterfaceC595240NGd
            public final void LIZIZ(String sessionId) throws JSONException {
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                if (this.LIZ.LIZJ(sessionId)) {
                    this.LIZ.LJIILL.LIZ("topTabMall");
                    this.LIZ.LJIJI();
                } else {
                    ALog.i("MallBackViewComponent", "close delivery marketing sdk sessionId not match");
                    this.LIZ.getClass();
                    MallBackViewComponent.LJJ("close delivery marketing sdk sessionId not match");
                }
            }

            @Override // X.InterfaceC595240NGd
            public final void reportDeliveryTti(String sessionId, Map<String, ? extends Object> map) throws JSONException {
                Intent intent;
                Bundle extras;
                String string;
                MallDeliveryMonitor mallDeliveryMonitorLJ;
                IECNativeHomeService iECNativeHomeServiceLJIILJJIL;
                MallDeliveryMonitor mallDeliveryMonitorLJ2;
                IECNativeHomeService iECNativeHomeServiceLJIILJJIL2;
                MallDeliveryMonitor mallDeliveryMonitorLJ3;
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                if (this.LIZ.LIZJ(sessionId)) {
                    MallBackViewComponent mallBackViewComponent = this.LIZ;
                    mallBackViewComponent.getClass();
                    try {
                        FragmentActivity activity = mallBackViewComponent.LIZJ.getActivity();
                        if (activity != null && (intent = activity.getIntent()) != null && (extras = intent.getExtras()) != null && (string = extras.getString("schema")) != null && string.length() > 0 && 1 != 0) {
                            Uri uri = Uri.parse(string);
                            Intrinsics.checkNotNull(uri);
                            String strLJFF = C028B.LJFF(uri, "delivery_session_id");
                            if (strLJFF != null) {
                                if (Intrinsics.areEqual("tti", "tti") && (iECNativeHomeServiceLJIILJJIL2 = IECNativeMallHomePageServiceImpl.LJIILJJIL()) != null && (mallDeliveryMonitorLJ3 = iECNativeHomeServiceLJIILJJIL2.LJ()) != null) {
                                    mallDeliveryMonitorLJ3.LJFF(strLJFF, "interactive_time");
                                }
                                if (map != null && (iECNativeHomeServiceLJIILJJIL = IECNativeMallHomePageServiceImpl.LJIILJJIL()) != null && (mallDeliveryMonitorLJ2 = iECNativeHomeServiceLJIILJJIL.LJ()) != null && mallDeliveryMonitorLJ2.LIZLLL(strLJFF) != null) {
                                    mallDeliveryMonitorLJ2.LJIIIZ(strLJFF, map);
                                }
                                IECNativeHomeService iECNativeHomeServiceLJIILJJIL3 = IECNativeMallHomePageServiceImpl.LJIILJJIL();
                                if (iECNativeHomeServiceLJIILJJIL3 != null && (mallDeliveryMonitorLJ = iECNativeHomeServiceLJIILJJIL3.LJ()) != null && mallDeliveryMonitorLJ.LIZLLL(strLJFF) != null) {
                                    mallDeliveryMonitorLJ.LJIIIIZZ(new C595080NFn("tti", strLJFF));
                                }
                            }
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.tra1.bac1.mal", "reportDeliveryMonitor", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e);
                        Result.m1866constructorimpl(ResultKt.createFailure(e));
                        return;
                    }
                }
                ALog.i("MallBackViewComponent", "report tti delivery marketing sdk sessionId not match");
                this.LIZ.getClass();
                MallBackViewComponent.LJJ("report tti delivery marketing sdk sessionId not match");
            }
        };
        this.LJIIJJI = new Function2<String, Float, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.backview.MallBackViewComponent$halfProductDetailListener$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, Float f) {
                f.floatValue();
                this.this$0.LJIL();
                return Unit.INSTANCE;
            }
        };
        this.LJIIL = new C595060NFl(this);
        this.LJIILIIL = new AObjectS739S0100000_14(this, 2);
        this.LJIILJJIL = new Function2<String, Integer, Unit>() { // from class: X.0NFj
            @Override // kotlin.jvm.functions.Function2
            public final Unit invoke(String str, Integer num) {
                int iIntValue = num.intValue();
                if (TextUtils.equals(str, "topTabMall")) {
                    this.a.LJII += Math.abs(iIntValue);
                    MallBackViewComponent mallBackViewComponent = this.a;
                    if (mallBackViewComponent.LJII >= 1000) {
                        C0NH2 c0nh2 = mallBackViewComponent.LIZLLL;
                        if (c0nh2 != null) {
                            c0nh2.LIZJ();
                        }
                        C0NH2 c0nh22 = this.a.LJ;
                        if (c0nh22 != null) {
                            c0nh22.LIZJ();
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        };
        this.LJIILL = new C595030NFi(this);
        this.LJIILLIIL = new IFractionEventListener() { // from class: X.0NFm
            @Override // com.ss.android.ecomcs.service.api.IFractionEventListener
            public final void onEnter() {
                this.LIZ.LJIIL.LIZ("topTabMall");
            }

            @Override // com.ss.android.ecomcs.service.api.IFractionEventListener
            public final void onExit() {
                this.LIZ.LJIILL.LIZ("topTabMall");
            }
        };
        this.LJIIZILJ = "";
        this.LJIJ = new ArrayList();
        this.LJIJI = new InterfaceC1030760cox() { // from class: X.0NFh
            @Override // X.InterfaceC1030760cox
            public final void onDismiss(Map<String, Object> data) {
                Intrinsics.checkNotNullParameter(data, "data");
                MallBackViewComponent mallBackViewComponent = this.LIZ;
                mallBackViewComponent.LJII = 0;
                C0NH2 c0nh2 = mallBackViewComponent.LJ;
                if (c0nh2 != null) {
                    c0nh2.setVisibility(4);
                }
                this.LIZ.LJIJJLI();
                this.LIZ.LJIIZILJ();
                MallBackViewComponent mallBackViewComponent2 = this.LIZ;
                InterfaceC594940NEz interfaceC594940NEz = mallBackViewComponent2.LIZ;
                data.put("close_type", Integer.valueOf(mallBackViewComponent2.LJFF));
                interfaceC594940NEz.t9(data);
            }

            @Override // X.InterfaceC1030760cox
            public final void onScroll(int i) {
                this.LIZ.LJII += Math.abs(i);
                MallBackViewComponent mallBackViewComponent = this.LIZ;
                if (mallBackViewComponent.LJII >= 1000) {
                    C0NH2 c0nh2 = mallBackViewComponent.LIZLLL;
                    if (c0nh2 != null) {
                        c0nh2.LIZJ();
                    }
                    C0NH2 c0nh22 = this.LIZ.LJ;
                    if (c0nh22 != null) {
                        c0nh22.LIZJ();
                    }
                }
            }

            @Override // X.InterfaceC1030760cox
            public final void onShow(String dialogKey) {
                Intrinsics.checkNotNullParameter(dialogKey, "dialogKey");
                MallBackViewComponent mallBackViewComponent = this.LIZ;
                mallBackViewComponent.LJIIZILJ = dialogKey;
                mallBackViewComponent.LJII = 0;
                mallBackViewComponent.LIZIZ(null);
                C0NH2 c0nh2 = this.LIZ.LJ;
                if (c0nh2 != null) {
                    c0nh2.setVisibility(0);
                }
                this.LIZ.LIZ.Yd(dialogKey);
                this.LIZ.LJIL();
            }
        };
        this.LJIJJ = new AObjectS305S0100000_14(this, 1);
        this.LJIJJLI = new LinkedHashMap();
        this.LJIL = new LinkedHashMap();
        this.LJJ = new C0NFI(this);
        this.LJJI = new C0NFJ(this);
        this.LJJIFFI = new JsEventSubscriber() { // from class: X.0NF2
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intent intent;
                Bundle extras;
                XReadableMap params;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                FragmentActivity activity = this.a.LIZJ.getActivity();
                if (activity != null && (intent = activity.getIntent()) != null && (extras = intent.getExtras()) != null) {
                    String string = extras.getString("schema");
                    String str = "";
                    if (string == null) {
                        string = "";
                    }
                    try {
                        Uri uri = Uri.parse(string);
                        Intrinsics.checkNotNull(uri);
                        String strLJFF = C028B.LJFF(uri, "need_recovery");
                        if (strLJFF == null) {
                            strLJFF = "0";
                        }
                        String strLJFF2 = C028B.LJFF(uri, "recovery_target");
                        if (strLJFF2 != null) {
                            str = strLJFF2;
                        }
                        if (TextUtils.equals(strLJFF, ProfileManager.VERSION) && C1027390cjW.LIZ(str) && Intrinsics.areEqual(C028B.LJFF(uri, "show_recovery_after_page_dismiss"), ProfileManager.VERSION) && (params = jsEvent.getParams()) != null && params.getInt("type") == 5) {
                            this.a.LJJI();
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.tra1.bac1.uti.mal9", "chsbacvafpagdis", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e.getMessage());
                    }
                }
            }
        };
    }
}

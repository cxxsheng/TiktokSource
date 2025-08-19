package com.bytedance.ug.sdk.luckycat.impl.lynx;

import X.C0BUT;
import X.C0BUU;
import X.C0WOD;
import X.C0WWY;
import X.C0WWZ;
import X.C1155420g41;
import X.C1155430g42;
import X.C1155850g4i;
import X.C1156790g6E;
import X.C1156800g6F;
import X.C1156880g6N;
import X.C1157110g6k;
import X.C1157710g7i;
import X.C1158610g9A;
import X.C1160410gC4;
import X.C818870Vxa;
import X.HandlerC1150100fvR;
import X.InterfaceC1150110fvS;
import X.InterfaceC1152050fya;
import X.InterfaceC1155450g44;
import X.InterfaceC1156860g6L;
import X.InterfaceC1156980g6X;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS57S0100000_20;
import android.content.Context;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.bytedance.ug.sdk.luckycat.impl.browser.webview.PageInfo;
import com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyCatLynxFragment;
import com.bytedance.ug.sdk.luckycat.impl.lynx.Statistics;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger;
import com.bytedance.ug.sdk.luckycat.impl.model.ContainerType;
import com.bytedance.ug.sdk.luckycat.impl.model.PageLoadReason;
import com.bytedance.ug.sdk.luckycat.impl.model.SchemaUIConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class LuckyCatLynxFragment extends Fragment implements InterfaceC1152050fya, InterfaceC1150110fvS, SceneInterface {
    public static final /* synthetic */ int y = 0;
    public boolean c;
    public View d;
    public FrameLayout e;
    public C1156800g6F f;
    public InterfaceC1155450g44 g;
    public final String h;
    public final Map<String, Object> j;
    public boolean k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public Uri f8126m;
    public String n;
    public int o;
    public int p;
    public final HandlerC1150100fvR q;
    public final C1157710g7i r;
    public final Bundle s;

    /* renamed from: t, reason: collision with root package name */
    public JSONObject f8127t;
    public SchemaUIConfig u;
    public C1156880g6N<C1156790g6E> v;
    public final long w;
    public long x;

    public void _$_clearFindViewByIdCache() {
    }

    public boolean enableAutoRetry() {
        return false;
    }

    public String getSceneFullName() {
        return "com/bytedance/ug/sdk/luckycat/impl/lynx/LuckyCatLynxFragment";
    }

    public String getSceneSimpleName() {
        return "LuckyCatLynxFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public Map<String, Object> vV() {
        return null;
    }

    @Override // X.InterfaceC1152050fya
    public final String getContainerID() {
        return this.h;
    }

    @Override // X.InterfaceC1152050fya
    public final String getCurrentUrl() {
        return this.n;
    }

    @Override // X.InterfaceC1152050fya
    public final Bundle getExtra() {
        return this.s;
    }

    @Override // X.InterfaceC1152050fya
    public final InterfaceC1155450g44 getLuckyCatView() {
        return this.g;
    }

    @Override // X.InterfaceC1152050fya
    public final String getSchema() {
        return this.l;
    }

    @Override // X.InterfaceC1152050fya
    public final C1157710g7i getViewPageHook() {
        return this.r;
    }

    @Override // X.InterfaceC1152050fya
    public final boolean isPageVisible() {
        return this.c;
    }

    @Override // X.InterfaceC1152050fya
    public final boolean isTab() {
        return this.k;
    }

    @Override // X.InterfaceC1152050fya
    public final boolean isThisFragmentSelected() {
        return false;
    }

    @Override // X.InterfaceC1152050fya
    public final boolean isDebug() {
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        return luckyCatConfigManager.isDebug();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() throws JSONException {
        super.onDestroy();
        C1156800g6F c1156800g6F = this.f;
        if (c1156800g6F != null && c1156800g6F.isShowLoadingView()) {
            this.r.LJIILL(90101, "lynx page closed by user", false);
        }
        C0WWY.LIZJ(this);
        C1156880g6N<C1156790g6E> c1156880g6N = this.v;
        if (c1156880g6N != null) {
            c1156880g6N.LIZJ(Statistics.Action.PAGE_FINISHED);
        }
        QmiHandler.removeCallbacksAndMessages2(this.q, null);
        InterfaceC1155450g44 interfaceC1155450g44 = this.g;
        if (interfaceC1155450g44 != null) {
            interfaceC1155450g44.destroy();
        }
        this.e = null;
        this.g = null;
        this.f = null;
        this.d = null;
    }

    public final void sendBackKeyPressedEvent() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 1);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("from", "lynx");
        jSONObject.putOpt("data", jSONObject2);
        jSONObject.put("msg", "success");
        InterfaceC1155450g44 interfaceC1155450g44 = this.g;
        if (interfaceC1155450g44 != null) {
            interfaceC1155450g44.sendEvent("luckycatOnBackKeyPressed", jSONObject);
        }
    }

    public final void uV() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(String.valueOf(hashCode()));
            sb.append("");
            arguments.putString("task_tab_fragment_hashcode", StringBuilderCache.release(sb));
        }
    }

    public final boolean xV() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return true;
        }
        String string = arguments.getString("task_tab_fragment_hashcode");
        if (TextUtils.isEmpty(string)) {
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(String.valueOf(hashCode()));
        sb.append("");
        return Intrinsics.areEqual(string, StringBuilderCache.release(sb));
    }

    public LuckyCatLynxFragment() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
        this.h = string;
        this.j = new LinkedHashMap();
        this.o = -1;
        this.p = -1;
        HandlerC1150100fvR handlerC1150100fvR = new HandlerC1150100fvR(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(handlerC1150100fvR, "LuckyCatLynxFragment_<init>_mainHandler");
        this.q = handlerC1150100fvR;
        this.r = new C1157710g7i(this);
        this.s = new Bundle();
        this.w = -1L;
        this.x = -1L;
        this.w = System.currentTimeMillis();
    }

    public static long wV() throws NumberFormatException {
        long j;
        int i;
        LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
        Intrinsics.checkExpressionValueIsNotNull(luckyCatSettingsManger, "LuckyCatSettingsManger.getInstance()");
        luckyCatSettingsManger.getClass();
        Object objLJIIJ = luckyCatSettingsManger.LJIIJ("env_prepare_timeout");
        if (!(objLJIIJ instanceof Integer) && !(objLJIIJ instanceof Long)) {
            j = 0;
        } else {
            j = Long.parseLong(objLJIIJ.toString());
        }
        long j2 = j * 1000;
        if (j2 > 20000) {
            return j2;
        }
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        C1158610g9A appExtraConfig = luckyCatConfigManager.getAppExtraConfig();
        if (appExtraConfig != null) {
            i = appExtraConfig.LJIL;
        } else {
            i = 0;
        }
        long j3 = i * 1000;
        if (j3 < 20000) {
            return 20000L;
        }
        return j3;
    }

    public final void initErrorView() {
        Context context;
        ViewGroup view;
        FrameLayout frameLayout;
        if (this.f != null) {
            return;
        }
        SchemaUIConfig schemaUIConfig = this.u;
        if ((schemaUIConfig == null || schemaUIConfig.isShowLoading()) && (context = getContext()) != null) {
            ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(this, 85);
            InterfaceC1156980g6X pluginErrorView = LuckyCatConfigManager.getInstance().getPluginErrorView(context);
            if (pluginErrorView == null) {
                LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
                if (luckyCatConfigManager.isNeedShowLynxPluginErrorView()) {
                    pluginErrorView = new C1157110g6k(context);
                    this.f = new C1156800g6F(pluginErrorView, aLambdaS856S0100000_25);
                }
            } else {
                this.f = new C1156800g6F(pluginErrorView, aLambdaS856S0100000_25);
            }
            C1156800g6F c1156800g6F = this.f;
            if (c1156800g6F != null && (view = c1156800g6F.getView()) != null && (frameLayout = this.e) != null) {
                frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
            }
            View view2 = this.d;
            if (view2 != null) {
                view2.bringToFront();
            }
            C1156800g6F c1156800g6F2 = this.f;
            if (c1156800g6F2 != null) {
                c1156800g6F2.setOnCloseClickListener(new ACListenerS40S0100000_2(this, 1179));
            }
            C1156800g6F c1156800g6F3 = this.f;
            if (c1156800g6F3 != null) {
                c1156800g6F3.setOnRetryClickListener(new ACListenerS57S0100000_20(this, 56));
            }
        }
    }

    public final void onPageVisible() throws JSONException {
        String str;
        PageInfo pageInfo;
        this.c = true;
        InterfaceC1155450g44 interfaceC1155450g44 = this.g;
        if (interfaceC1155450g44 != null) {
            interfaceC1155450g44.onShow();
            sendPageVisibleEvent(true);
        }
        String str2 = this.h;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set current visible container id ");
        sb.append(str2);
        StringBuilderCache.release(sb);
        LuckyCatContainerIDManager.LIZJ = str2;
        C1157710g7i c1157710g7i = this.r;
        if (c1157710g7i != null && (pageInfo = c1157710g7i.c) != null) {
            pageInfo.LJII = true;
        }
        String strReplaceUrl = C1155850g4i.b.replaceUrl(this.n, true);
        if (strReplaceUrl != null && strReplaceUrl.length() != 0 && (str = this.n) != null && str.length() != 0) {
            Uri newUri = Uri.parse(strReplaceUrl);
            Uri uri = Uri.parse(this.n);
            Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
            String path = uri.getPath();
            Intrinsics.checkExpressionValueIsNotNull(newUri, "newUri");
            if (true ^ Intrinsics.areEqual(path, newUri.getPath())) {
                C1157710g7i c1157710g7i2 = this.r;
                String path2 = newUri.getPath();
                PageInfo pageInfo2 = c1157710g7i2.c;
                if (pageInfo2 != null) {
                    pageInfo2.LIZIZ = path2;
                }
                loadUrl(PageLoadReason.URL_REPLACE);
            }
        }
    }

    @Override // X.InterfaceC1152050fya
    public final void onPageReady(boolean z) {
        C1160410gC4.LIZJ("LuckyCatContainer", "onPageReady");
    }

    public final void BV(final Function0<Unit> function0) {
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            function0.invoke();
        } else {
            this.q.post(new Runnable() { // from class: X.07nc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    Intrinsics.checkExpressionValueIsNotNull(function0.invoke(), "invoke(...)");
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        C0BUU c0buuLIZ;
        InterfaceC1155450g44 interfaceC1155450g44;
        super.onConfigurationChanged(configuration);
        Context context = getContext();
        if (context != null && (c0buuLIZ = C0BUT.LIZ(context)) != null && (interfaceC1155450g44 = this.g) != null) {
            interfaceC1155450g44.updateScreenMetrics(c0buuLIZ.LIZ, c0buuLIZ.LIZIZ);
        }
    }

    @Override // X.InterfaceC1152050fya
    public final void close(CloseType closeType) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("close by ");
        sb.append(closeType.getValue());
        StringBuilderCache.release(sb);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            boolean zIsDestroyed = activity.isDestroyed();
            if (!activity.isFinishing() && !zIsDestroyed) {
                activity.finish();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!xV()) {
            C1157710g7i c1157710g7i = this.r;
            c1157710g7i.h = true;
            PageInfo pageInfo = c1157710g7i.c;
            if (pageInfo != null) {
                pageInfo.LJIIZILJ = true;
            }
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity!!");
        C0WWZ c0wwz = new C0WWZ(new WeakReference(activity), new WeakReference(this));
        if (C0WWY.LIZ(this) == null) {
            C0WWY.LIZ.push(c0wwz);
        }
    }

    public void sendPageVisibleEvent(boolean z) throws JSONException {
        String str;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 1);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("from", "lynx");
        jSONObject.putOpt("data", jSONObject2);
        jSONObject.put("msg", "success");
        InterfaceC1155450g44 interfaceC1155450g44 = this.g;
        if (interfaceC1155450g44 != null) {
            if (z) {
                str = "luckycatOnVisible";
            } else {
                str = "luckycatOnInvisible";
            }
            interfaceC1155450g44.sendEvent(str, jSONObject);
        }
    }

    @Override // X.InterfaceC1150110fvS
    public final void handleMsg(Message message) throws JSONException {
        JSONObject jSONObject;
        Statistics statistics;
        if (message != null && message.what == 1) {
            C1156800g6F c1156800g6F = this.f;
            if (c1156800g6F != null && c1156800g6F.isShowLoadingView()) {
                C1156800g6F c1156800g6F2 = this.f;
                if (c1156800g6F2 != null) {
                    c1156800g6F2.dismissLoadingView();
                }
                this.r.LJ(90072, "lynx_init_time_out");
                C1156880g6N<C1156790g6E> c1156880g6N = this.v;
                if (c1156880g6N != null) {
                    c1156880g6N.LIZJ(Statistics.Action.TIMEOUT);
                }
                InterfaceC1156980g6X interfaceC1156980g6X = this.f;
                if (interfaceC1156980g6X instanceof InterfaceC1156860g6L) {
                    InterfaceC1156860g6L interfaceC1156860g6L = (InterfaceC1156860g6L) interfaceC1156980g6X;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("timeout.");
                    C1156880g6N<C1156790g6E> c1156880g6N2 = this.v;
                    if (c1156880g6N2 != null && (statistics = c1156880g6N2.LIZ) != null) {
                        jSONObject = statistics.LIZ;
                    } else {
                        jSONObject = null;
                    }
                    sb.append(jSONObject);
                    StringBuilderCache.release(sb);
                    interfaceC1156860g6L.LIZIZ();
                } else if (interfaceC1156980g6X != null) {
                    interfaceC1156980g6X.showRetryView();
                }
            }
            QmiHandler.removeMessages2(this.q, 1);
        }
    }

    public final void zV(PageLoadReason pageLoadReason) throws JSONException {
        View realView;
        ViewTreeObserver viewTreeObserver;
        ViewGroup view;
        View realView2;
        C1160410gC4.LIZJ("LuckycatContainer", "onEnvReady");
        if (this.g == null && getContext() != null) {
            FragmentActivity activity = getActivity();
            if (activity != null && this.e != null) {
                this.g = C1155430g42.LIZIZ.getLynxView(activity, this, new C1155420g41(this), this.f, this.r, this.l, true);
            }
            InterfaceC1155450g44 interfaceC1155450g44 = this.g;
            if (interfaceC1155450g44 != null) {
                interfaceC1155450g44.initView();
            }
            InterfaceC1155450g44 interfaceC1155450g442 = this.g;
            if (interfaceC1155450g442 != null && (realView2 = interfaceC1155450g442.getRealView()) != null) {
                FrameLayout frameLayout = this.e;
                if (frameLayout != null) {
                    frameLayout.addView(realView2, new FrameLayout.LayoutParams(-1, -1));
                }
                realView2.setId(R.id.p_p_res_0x7f0a6bd4);
                SceneContextHookUtil.setViewInvokePoint(realView2, "com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyCatLynxFragment.initLynxView()");
            }
            C1156800g6F c1156800g6F = this.f;
            if (c1156800g6F != null && (view = c1156800g6F.getView()) != null) {
                view.bringToFront();
            }
            View view2 = this.d;
            if (view2 != null) {
                view2.bringToFront();
            }
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: X.0g6A
                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    float width;
                    View realView3;
                    ViewTreeObserver viewTreeObserver2;
                    View realView4;
                    View realView5;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    LuckyCatLynxFragment luckyCatLynxFragment = this.a;
                    Context context = luckyCatLynxFragment.getContext();
                    InterfaceC1155450g44 interfaceC1155450g443 = this.a.g;
                    float height = 0.0f;
                    if (interfaceC1155450g443 != null && (realView5 = interfaceC1155450g443.getRealView()) != null) {
                        width = realView5.getWidth();
                    } else {
                        width = 0.0f;
                    }
                    luckyCatLynxFragment.o = (int) C1156720g67.LJ(width, context);
                    LuckyCatLynxFragment luckyCatLynxFragment2 = this.a;
                    Context context2 = luckyCatLynxFragment2.getContext();
                    InterfaceC1155450g44 interfaceC1155450g444 = this.a.g;
                    if (interfaceC1155450g444 != null && (realView4 = interfaceC1155450g444.getRealView()) != null) {
                        height = realView4.getHeight();
                    }
                    luckyCatLynxFragment2.p = (int) C1156720g67.LJ(height, context2);
                    linkedHashMap.put("lynxview_width", Integer.valueOf(this.a.o));
                    linkedHashMap.put("lynxview_height", Integer.valueOf(this.a.p));
                    LuckyCatLynxFragment luckyCatLynxFragment3 = this.a;
                    luckyCatLynxFragment3.getClass();
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        CharSequence charSequence = (CharSequence) entry.getKey();
                        if (charSequence != null && !StringsKt__StringsKt.isBlank(charSequence)) {
                            luckyCatLynxFragment3.j.put(entry.getKey(), entry.getValue());
                        }
                    }
                    InterfaceC1155450g44 interfaceC1155450g445 = luckyCatLynxFragment3.g;
                    if (interfaceC1155450g445 != null) {
                        interfaceC1155450g445.setGlobalProps(luckyCatLynxFragment3.j);
                    }
                    InterfaceC1155450g44 interfaceC1155450g446 = this.a.g;
                    if (interfaceC1155450g446 != null && (realView3 = interfaceC1155450g446.getRealView()) != null && (viewTreeObserver2 = realView3.getViewTreeObserver()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver2, this);
                    }
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            };
            InterfaceC1155450g44 interfaceC1155450g443 = this.g;
            if (interfaceC1155450g443 != null && (realView = interfaceC1155450g443.getRealView()) != null && (viewTreeObserver = realView.getViewTreeObserver()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, onPreDrawListener);
            }
        }
        C1156800g6F c1156800g6F2 = this.f;
        if (c1156800g6F2 != null && c1156800g6F2.isShowLoadingView()) {
            this.r.LIZJ("lynx_init");
        }
        C1156800g6F c1156800g6F3 = this.f;
        if (c1156800g6F3 != null) {
            c1156800g6F3.dismissRetryView();
        }
        loadUrl(pageLoadReason);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01a5  */
    @Override // X.InterfaceC1152050fya
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void loadUrl(com.bytedance.ug.sdk.luckycat.impl.model.PageLoadReason r10) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 638
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyCatLynxFragment.loadUrl(com.bytedance.ug.sdk.luckycat.impl.model.PageLoadReason):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0290 A[LOOP:2: B:105:0x028a->B:107:0x0290, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02b4 A[LOOP:3: B:109:0x02ae->B:111:0x02b4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0311 A[LOOP:4: B:113:0x030b->B:115:0x0311, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x024d  */
    /* JADX WARN: Type inference failed for: r2v21, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v25, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v42, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, X.0g6E, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v32, types: [X.0g6T] */
    /* JADX WARN: Type inference failed for: r3v4, types: [X.0g6T] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void AV(com.bytedance.ug.sdk.luckycat.impl.model.PageLoadReason r25) {
        /*
            Method dump skipped, instructions count: 1314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyCatLynxFragment.AV(com.bytedance.ug.sdk.luckycat.impl.model.PageLoadReason):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        long jLongValue;
        PageLoadReason pageLoadReason;
        Object objCreateFailure;
        super.onViewCreated(view, bundle);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fqe);
        Bundle arguments = getArguments();
        boolean zBooleanValue = true;
        if (arguments != null) {
            String string = arguments.getString("luckycat_lynx_bundle_scheme");
            this.l = string;
            try {
                objCreateFailure = Uri.parse(string);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.ly.luc6", "ind", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Serializable serializable = null;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            this.f8126m = (Uri) objCreateFailure;
            this.n = C0WOD.LIZ(this.l);
            String string2 = arguments.getString("luckycat_init_data");
            if (string2 != null && (!TextUtils.isEmpty(string2))) {
                try {
                    this.f8127t = new JSONObject(string2);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.ly.luc6", "ind", "org/json/JSONException", ProfileManager.VERSION);
                    e.getMessage();
                }
            }
            Serializable serializable2 = arguments.getSerializable("luckycat_schema_ui_config");
            if (serializable2 instanceof SchemaUIConfig) {
                serializable = serializable2;
            }
            this.u = (SchemaUIConfig) serializable;
            this.x = arguments.getLong("activity_create_timestamp", -1L);
        }
        C1157710g7i c1157710g7i = this.r;
        if (c1157710g7i != null) {
            boolean z = this.k;
            ContainerType containerType = ContainerType.LYNX;
            c1157710g7i.e = z;
            c1157710g7i.g = containerType;
        }
        Bundle bundle2 = this.s;
        LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
        Intrinsics.checkExpressionValueIsNotNull(luckyCatSettingsManger, "LuckyCatSettingsManger.getInstance()");
        luckyCatSettingsManger.getClass();
        Object objLJIIJ = luckyCatSettingsManger.LJIIJ("common", "lynx_auto_retry_interval");
        if (objLJIIJ instanceof Long) {
            jLongValue = ((Long) objLJIIJ).longValue();
        } else {
            jLongValue = 20000;
        }
        bundle2.putLong("auto_retry_interval", jLongValue);
        Bundle bundle3 = this.s;
        Object objLJIIJ2 = luckyCatSettingsManger.LJIIJ("common", "enable_lynx_hybrid_monitor");
        if (objLJIIJ2 instanceof Boolean) {
            zBooleanValue = ((Boolean) objLJIIJ2).booleanValue();
        }
        bundle3.putBoolean("enable_hybrid_monitor", zBooleanValue);
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        C1158610g9A appExtraConfig = luckyCatConfigManager.getAppExtraConfig();
        if (appExtraConfig != null) {
            this.s.putBoolean("enable_load_timeout", appExtraConfig.LJJIFFI);
            this.s.putLong("load_timeout", appExtraConfig.LJJI * 1000);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.w;
            if (j != -1) {
                jSONObject.put("fragment_create_duration", jCurrentTimeMillis - j);
            }
            long j2 = this.x;
            if (j2 != -1) {
                long j3 = this.w;
                if (j3 > j2) {
                    jSONObject.put("activity_create_duration", j3 - j2);
                }
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ug.sd.lu.im.ly.luc6", "gcon4crdu", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (this.k) {
            pageLoadReason = PageLoadReason.TAB_CLICK;
        } else {
            pageLoadReason = PageLoadReason.NEW_PAGE;
        }
        AV(pageLoadReason);
        if (xV()) {
            this.r.LIZIZ(jSONObject);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        FrameLayout frameLayout = this.e;
        Object obj = null;
        if (frameLayout == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d2356, viewGroup, false);
            if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ViewGroup)) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = null;
            }
            ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            if (viewGroup2 instanceof FrameLayout) {
                obj = viewGroup2;
            }
            this.e = (FrameLayout) obj;
        } else {
            try {
                ViewParent parent = frameLayout.getParent();
                if (parent != null) {
                    if (parent instanceof ViewGroup) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, this.e);
                    }
                    obj = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(obj);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.ly.luc6", "ocv", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return this.e;
    }
}

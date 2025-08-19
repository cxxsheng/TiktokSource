package com.bytedance.android.shopping.mall;

import X.C1032090cr6;
import X.C2347821Gob;
import X.C2399521Ipn;
import X.C2399531Ipo;
import X.C389901Ws;
import X.C396401Zf;
import X.InterfaceC2347841God;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.DebugTools;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.host.api.core.api.IECBulletService;
import com.bytedance.android.ec.host.api.core.api.IECMonitorService;
import com.bytedance.android.ec.host.api.hybrid.IECAnnieComponent;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.mall.OnStateChangedListener;
import com.bytedance.android.shopping.mall.LynxMallFragment;
import com.bytedance.commerce.base.json.JsonUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.ALambdaS115S0110000_51;
import kotlin.jvm.internal.ALambdaS60S2100000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class LynxMallFragment extends Fragment implements SceneInterface {
    public FrameLayout d;
    public IECAnnieComponent k;
    public LynxView o;
    public final String c = DebugTools.INSTANCE.getTag("LynxMallFragment");
    public final String e = "";
    public final Map<String, Object> f = new LinkedHashMap();
    public final String g = "LynxMall";
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(60));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, BalanceExecutionNormalLow.ID));
    public final C2399531Ipo l = new C2399531Ipo(new C2399521Ipn() { // from class: X.1GoY
        @Override // X.C2399521Ipn, com.bytedance.android.ec.host.api.hybrid.IECAnnieLifecycle
        public final void onLoadSuccess(View view) throws JSONException {
            View viewFindViewByName;
            C1032090cr6.LIZ(this.LIZIZ.c, "on template load success");
            this.LIZIZ.getClass();
            if (view instanceof LynxView) {
                this.LIZIZ.o = (LynxView) view;
            }
            LynxMallFragment lynxMallFragment = this.LIZIZ;
            lynxMallFragment.getClass();
            try {
                LynxView lynxView = lynxMallFragment.o;
                Unit unit = null;
                if (lynxView != null) {
                    viewFindViewByName = lynxView.findViewByName("list");
                } else {
                    viewFindViewByName = null;
                }
                if ((viewFindViewByName instanceof RecyclerView) && ((RecyclerView) viewFindViewByName) != null) {
                    unit = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.lyn26", "set3fpmo", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            this.LIZIZ.uV("", true);
            IECAnnieComponent iECAnnieComponent = this.LIZIZ.k;
            if (iECAnnieComponent != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("visible", false);
                    iECAnnieComponent.sendJsEvent("H5_visibilityChange", jSONObject);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.jse1.jse2", "senvis1cha1", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
        }

        @Override // X.C2399521Ipn, com.bytedance.android.ec.host.api.hybrid.IECAnnieLifecycle
        public final boolean onFallback(int i, String errorMessage) {
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            String str = this.LIZIZ.c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onFallback errorCode=");
            sb.append(i);
            sb.append(" errorMessage=");
            sb.append(errorMessage);
            C1032090cr6.LIZ(str, StringBuilderCache.release(sb));
            LynxMallFragment lynxMallFragment = this.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onFallback errorCode=");
            sb2.append(i);
            sb2.append(" errorMessage=");
            sb2.append(errorMessage);
            lynxMallFragment.uV(StringBuilderCache.release(sb2), false);
            return false;
        }

        @Override // X.C2399521Ipn, com.bytedance.android.ec.host.api.hybrid.IECAnnieLifecycle
        public final void onLoadStart(View view, boolean z) {
            C1032090cr6.LIZ(this.LIZIZ.c, "on template load start");
            C2347831Goc c2347831Goc = (C2347831Goc) this.LIZIZ.j.getValue();
            c2347831Goc.getClass();
            ALambdaS115S0110000_51 aLambdaS115S0110000_51 = new ALambdaS115S0110000_51(c2347831Goc, z, 4);
            if (c2347831Goc.LIZJ == null) {
                c2347831Goc.LIZJ = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class);
            }
            IECMonitorService iECMonitorService = c2347831Goc.LIZJ;
            if (iECMonitorService != null) {
                aLambdaS115S0110000_51.invoke(iECMonitorService);
            }
        }

        @Override // X.C2399521Ipn, com.bytedance.android.ec.host.api.hybrid.IECAnnieLifecycle
        public final void onContainerError(View view, int i, String errorMessage) {
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            String str = this.LIZIZ.c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onContainerError: msg");
            sb.append(errorMessage);
            C1032090cr6.LIZ(str, StringBuilderCache.release(sb));
            LynxMallFragment lynxMallFragment = this.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("container error errorCode");
            sb2.append(i);
            sb2.append(" msg=");
            sb2.append(errorMessage);
            lynxMallFragment.uV(StringBuilderCache.release(sb2), false);
        }

        @Override // X.C2399521Ipn, com.bytedance.android.ec.host.api.hybrid.IECAnnieLifecycle
        public final void onLoadFail(View view, String str, String str2) {
            String str3;
            String str4;
            String str5 = this.LIZIZ.c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("on template load failed url=");
            String str6 = "null";
            if (str == null) {
                str = "null";
            }
            sb.append(str);
            sb.append(" reason=");
            if (str2 != null) {
                str6 = str2;
            }
            sb.append(str6);
            C1032090cr6.LIZ(str5, StringBuilderCache.release(sb));
            this.LIZIZ.getClass();
            C2347831Goc c2347831Goc = (C2347831Goc) this.LIZIZ.j.getValue();
            if (str2 == null) {
                str3 = "";
                str4 = "";
            } else {
                str3 = str2;
                str4 = str2;
            }
            c2347831Goc.getClass();
            ALambdaS60S2100000_51 aLambdaS60S2100000_51 = new ALambdaS60S2100000_51(c2347831Goc, str4, str3, 0);
            if (c2347831Goc.LIZJ == null) {
                c2347831Goc.LIZJ = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class);
            }
            IECMonitorService iECMonitorService = c2347831Goc.LIZJ;
            if (iECMonitorService != null) {
                aLambdaS60S2100000_51.invoke(iECMonitorService);
            }
            LynxMallFragment lynxMallFragment = this.LIZIZ;
            if (str2 == null) {
                str2 = "";
            }
            lynxMallFragment.uV(str2, false);
        }
    });

    /* renamed from: m, reason: collision with root package name */
    public final List<OnStateChangedListener> f7154m = new ArrayList();
    public final C2347821Gob n = new C2347821Gob(new InterfaceC2347841God() { // from class: X.1GoZ
        @Override // X.InterfaceC2347841God
        public final void LIZ(C389901Ws params) {
            Intrinsics.checkNotNullParameter(params, "params");
            Iterator it = ((ArrayList) this.LIZ.f7154m).iterator();
            while (it.hasNext()) {
                ((OnStateChangedListener) it.next()).onRefreshStateChanged(false);
            }
        }
    });

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/mall/LynxMallFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LynxMallFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.l.LIZIZ = null;
        this.n.LIZ = null;
        IECAnnieComponent iECAnnieComponent = this.k;
        if (iECAnnieComponent != null) {
            iECAnnieComponent.release();
        }
    }

    public final void uV(String str, boolean z) {
        if (z) {
            Iterator<OnStateChangedListener> it = this.f7154m.iterator();
            while (it.hasNext()) {
                it.next().onTemplateLoadSuccess();
            }
        } else {
            Iterator<OnStateChangedListener> it2 = this.f7154m.iterator();
            while (it2.hasNext()) {
                it2.next().onTemplateLoadFailed(str);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        IECAnnieComponent iECAnnieComponentCreateLiveAnnieComponent;
        View hybridView;
        SharedPreferences sharedPreferences;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryLoadLynxTemplate url=");
        sb.append(this.e);
        C1032090cr6.LIZ(str, StringBuilderCache.release(sb));
        if (this.e.length() > 0) {
            FrameLayout frameLayout = this.d;
            if (frameLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
                IECAnnieComponent iECAnnieComponent = this.k;
                if (iECAnnieComponent != null) {
                    iECAnnieComponent.release();
                }
                IECBulletService iECBulletService = (IECBulletService) ECSdk.INSTANCE.getService(IECBulletService.class);
                Unit unit = null;
                if (iECBulletService != null) {
                    Context context = frameLayout.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    iECAnnieComponentCreateLiveAnnieComponent = iECBulletService.createLiveAnnieComponent(context, this.e, this.l);
                } else {
                    iECAnnieComponentCreateLiveAnnieComponent = null;
                }
                this.k = iECAnnieComponentCreateLiveAnnieComponent;
                if (iECAnnieComponentCreateLiveAnnieComponent != null) {
                    hybridView = iECAnnieComponentCreateLiveAnnieComponent.getHybridView();
                } else {
                    hybridView = null;
                }
                String str2 = this.c;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("create hybrid card result service=");
                Object obj = "null";
                Object obj2 = iECBulletService;
                if (iECBulletService == null) {
                    obj2 = "null";
                }
                sb2.append(obj2);
                sb2.append(" annie component=");
                IECAnnieComponent iECAnnieComponent2 = this.k;
                if (iECAnnieComponent2 != null) {
                    obj = iECAnnieComponent2;
                }
                sb2.append(obj);
                sb2.append(" hybrid card=");
                sb2.append(hybridView);
                C1032090cr6.LIZ(str2, StringBuilderCache.release(sb2));
                if (hybridView != null) {
                    try {
                        frameLayout.addView(hybridView, new ViewGroup.LayoutParams(-1, -1));
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.lyn26", "trlolytem", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    Uri uri = Uri.parse(this.e);
                    String strReplace$default = StringsKt__StringsJVMKt.replace$default(this.e, "?" + uri.getQuery(), "", false, 4, (Object) null);
                    String str3 = this.c;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("load final url ");
                    sb3.append(strReplace$default);
                    C1032090cr6.LIZ(str3, StringBuilderCache.release(sb3));
                    IECAnnieComponent iECAnnieComponent3 = this.k;
                    if (iECAnnieComponent3 != null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("enter_from", this.g);
                        linkedHashMap.putAll(this.f);
                        Context context2 = getContext();
                        if (context2 != null && (sharedPreferences = KevaSpAopHook.getSharedPreferences(context2, "js_kv_methods_20191113", 0)) != null) {
                            ArrayList arrayList = new ArrayList();
                            try {
                                JSONArray jSONArrayOptJSONArray = JsonUtilKt.toJsonObject(ECSettingKeys.getSAAS_MALL_CONFIG()).optJSONArray("tt_storage_keys");
                                if (jSONArrayOptJSONArray != null) {
                                    Iterator it = ((ArrayList) C396401Zf.LIZ(jSONArrayOptJSONArray)).iterator();
                                    while (it.hasNext()) {
                                        Object next = it.next();
                                        Intrinsics.checkNotNull(next, "null cannot be cast to non-null type kotlin.String");
                                        arrayList.add((String) next);
                                    }
                                    unit = Unit.INSTANCE;
                                }
                                Result.m1866constructorimpl(unit);
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.a.sh.ma.lyn26", "geind", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th2));
                            }
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                String str4 = (String) it2.next();
                                String string = sharedPreferences.getString(str4, "");
                                if (string != null) {
                                    linkedHashMap2.put(str4, string);
                                }
                            }
                            if (!linkedHashMap2.isEmpty()) {
                                linkedHashMap.put("storageInitData", linkedHashMap2);
                            }
                        }
                        iECAnnieComponent3.load(strReplace$default, linkedHashMap);
                    }
                    IECAnnieComponent iECAnnieComponent4 = this.k;
                    if (iECAnnieComponent4 != null) {
                        final C2347821Gob stateChangedHandler = this.n;
                        Intrinsics.checkNotNullParameter(stateChangedHandler, "stateChangedHandler");
                        iECAnnieComponent4.registerMethod("mallEndRefresh", new BaseStatelessMethod<C389901Ws, Object>(stateChangedHandler) { // from class: X.1Goa
                            public final InterfaceC2347841God a;

                            {
                                Intrinsics.checkNotNullParameter(stateChangedHandler, "stateChangedHandler");
                                this.a = stateChangedHandler;
                            }

                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                            public final Object invoke(C389901Ws params, CallContext context3) {
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context3, "context");
                                this.a.LIZ(new C389901Ws(2));
                                return null;
                            }
                        });
                        return;
                    }
                    return;
                }
                uV("cannot find HybridCard", false);
                return;
            }
            return;
        }
        uV("lynx template url is null", false);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FrameLayout frameLayout = new FrameLayout(inflater.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        this.d = frameLayout;
        return frameLayout;
    }
}

package com.ss.android.ugc.aweme.sidebar.component.lynxcontainer;

import X.C0XFO;
import X.C0XSO;
import X.C0XSP;
import X.C0XSR;
import X.C0XSS;
import X.C1259590im2;
import X.C1BQX;
import X.C849860XFl;
import X.C853320XSt;
import X.InterfaceC829820Wa9;
import X.InterfaceC852610XQa;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.bullet.core.BulletContainerContext;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.common.Scenes;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.base.ui.BulletContainerViewOfCanClick;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.aweme.sidebar.SideBarMobHelper;
import com.ss.android.ugc.aweme.sidebar.banner.BaseSideBarBannerComponent;
import com.ss.android.ugc.aweme.sidebar.banner.ComponentShowOrHideScene;
import com.ss.android.ugc.aweme.sidebar.component.lynxcontainer.BaseSideBarLynxComponent;
import com.ss.android.ugc.aweme.sidebar.mob.SideBarMonitorHelper;
import com.ss.android.ugc.aweme.sidebar.setting.SideBarLynxDelayV1AB;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public abstract class BaseSideBarLynxComponent extends BaseSideBarBannerComponent {
    public long A;
    public Map<String, Object> B;
    public boolean C;
    public boolean D;
    public final Lazy E;
    public final Lazy F;
    public C0XFO G;
    public boolean H;
    public C0XSS I;

    /* renamed from: J, reason: collision with root package name */
    public Bundle f12675J;
    public final C0XSO K;
    public BulletContainerViewOfCanClick x;
    public DoubleColorBallAnimationView y;
    public int z;

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJLIJ() {
        LJJLIIIJILLIZJL(50);
    }

    public C0XSS LJJJLIIL() {
        return new C0XSS();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.banner.BaseSideBarBannerComponent, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJL() {
        super.LJJIJL();
        LJJLIIIJILLIZJL(150);
    }

    public final View LJJJLZIJ() {
        return (View) this.E.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.banner.BaseSideBarBannerComponent, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJIIJIL() {
        this.q = null;
        C0XFO c0xfo = this.G;
        if (c0xfo != null) {
            c0xfo.LIZ();
        }
        BulletContainerViewOfCanClick bulletContainerViewOfCanClick = this.x;
        if (bulletContainerViewOfCanClick != null) {
            bulletContainerViewOfCanClick.release();
        }
        this.x = null;
        this.f12675J = null;
        this.I = null;
    }

    public final int LJJJLL() {
        if (LJJJZ(this.a.LJ.get("height")) > 0) {
            return LJJJZ(this.a.LJ.get("height"));
        }
        return 110;
    }

    public final String LJJLI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseSideBarLynxComponent_");
        sb.append(this.a.LIZJ);
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZI() {
        Double d;
        Long lValueOf;
        Object obj = this.a.LJ.get("end_time");
        if ((obj instanceof Double) && (d = (Double) obj) != null && (lValueOf = Long.valueOf((long) d.doubleValue())) != null) {
            C0XFO c0xfo = new C0XFO(lValueOf.longValue(), new ALambdaS851S0100000_20(this, 753));
            this.G = c0xfo;
            c0xfo.LIZIZ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.sidebar.banner.BaseSideBarBannerComponent, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIL() {
        super.LJJIL();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String str = "";
        objectRef.element = "";
        if ("".length() == 0) {
            Object obj = this.a.LJ.get("schema_url");
            T t2 = str;
            if (obj != null) {
                String string = obj.toString();
                t2 = str;
                if (string != null) {
                    t2 = string;
                }
            }
            objectRef.element = t2;
        }
        if (((Boolean) SideBarLynxDelayV1AB.LIZIZ.getValue()).booleanValue()) {
            BulletContainerViewOfCanClick bulletContainerViewOfCanClick = this.x;
            if (bulletContainerViewOfCanClick != null) {
                LJJL(bulletContainerViewOfCanClick, (String) objectRef.element);
                return;
            }
            return;
        }
        C0XSS c0xss = this.I;
        if (c0xss == null || c0xss.LIZ) {
            BulletContainerViewOfCanClick bulletContainerViewOfCanClick2 = this.x;
            if (bulletContainerViewOfCanClick2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(bulletContainerViewOfCanClick2, LJJJLZIJ());
            }
            BulletContainerViewOfCanClick bulletContainerViewOfCanClick3 = this.x;
            if (bulletContainerViewOfCanClick3 != null) {
                bulletContainerViewOfCanClick3.addView(LJJJLZIJ());
            }
            DoubleColorBallAnimationView doubleColorBallAnimationView = this.y;
            if (doubleColorBallAnimationView != null) {
                doubleColorBallAnimationView.startAnimate();
            }
        }
        MapModeKtxKt.runOnUiThread(this, ((Number) SideBarLynxDelayV1AB.LIZ.getValue()).intValue(), new ALambdaS545S0200000_20(this, (BaseSideBarLynxComponent) objectRef, (Ref.ObjectRef<String>) 90));
    }

    @Override // com.ss.android.ugc.aweme.sidebar.banner.BaseSideBarBannerComponent, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final boolean LJIJJ() {
        JSONObject jSONObjectLJI;
        Double d;
        if (!super.LJIJJ()) {
            return false;
        }
        if (TextUtils.isEmpty(String.valueOf(this.a.LJ.get("schema_url")))) {
            SideBarMobHelper.LJIL(-1, this.a.LIZJ, "schema_invalid", "lynx_load");
            return false;
        }
        Object obj = this.a.LJ.get("end_time");
        Long lValueOf = null;
        if ((obj instanceof Double) && (d = (Double) obj) != null) {
            lValueOf = Long.valueOf((long) d.doubleValue());
        }
        if (lValueOf != null && lValueOf.longValue() > 0) {
            long serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
            if (serverTime <= 0) {
                TimeManager.INSTANCE.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
            }
            if (serverTime <= 0) {
                C1BQX c1bqx = C1BQX.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.a.LIZJ);
                sb.append(": lynx card: server time is ");
                sb.append(serverTime);
                sb.append(", use local time");
                c1bqx.LIZ("BaseSideBarLynxComponent", StringBuilderCache.release(sb));
                serverTime = System.currentTimeMillis() / 1000;
            }
            C1BQX c1bqx2 = C1BQX.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("server time = ");
            sb2.append(serverTime);
            String strRelease = StringBuilderCache.release(sb2);
            if (!HpHomeLogPerformanceOptExp.LIZ()) {
                c1bqx2.getClass();
                PLog.LJFF("BaseSideBarLynxComponent", strRelease);
            }
            if (serverTime >= lValueOf.longValue()) {
                C1BQX c1bqx3 = C1BQX.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(this.a.LIZJ);
                sb3.append(": lynx card is expired, not load");
                c1bqx3.LIZLLL("BaseSideBarLynxComponent", StringBuilderCache.release(sb3));
                SideBarMobHelper.LJIL(-1, this.a.LIZJ, "lynx_expired", "lynx_load");
                return false;
            }
        } else {
            C1BQX.LIZIZ.LIZLLL("BaseSideBarLynxComponent", "no end time");
        }
        InterfaceC852610XQa interfaceC852610XQaLIZLLL = C853320XSt.LIZIZ.LIZLLL("homepage");
        if (interfaceC852610XQaLIZLLL == null || (jSONObjectLJI = interfaceC852610XQaLIZLLL.LJI(20000, this.a.LIZJ)) == null) {
            return true;
        }
        C1BQX c1bqx4 = C1BQX.LIZIZ;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(this.a.LIZJ);
        sb4.append(": lynx card can't load by sync msg. sync version:");
        sb4.append(jSONObjectLJI.optLong("version"));
        c1bqx4.LIZLLL("BaseSideBarLynxComponent", StringBuilderCache.release(sb4));
        SideBarMobHelper.LJIL(-1, this.a.LIZJ, "stop_loss", "lynx_load");
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0XSO] */
    public BaseSideBarLynxComponent(C849860XFl context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.B = new LinkedHashMap();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.E = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 752));
        this.F = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS837S0100000_6(this, 330));
        this.H = true;
        this.K = new IBulletLifeCycle.Base() { // from class: X.0XSO
            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
            public final void onBulletViewCreate() {
                super.onBulletViewCreate();
                C1BQX.LIZIZ.LIZLLL(this.a.LJJLI(), "onBulletViewCreate");
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
            public final void onBulletViewRelease() {
                super.onBulletViewRelease();
                C1BQX.LIZIZ.LIZLLL(this.a.LJJLI(), "onBulletViewRelease");
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onRuntimeReady(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                super.onRuntimeReady(uri, iKitViewService);
                C1BQX.LIZIZ.LIZLLL(this.a.LJJLI(), "onRuntimeReady");
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onFallback(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                super.onFallback(uri, e);
                C1BQX c1bqx = C1BQX.LIZIZ;
                String strLJJLI = this.a.LJJLI();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onFallback e:");
                sb.append(e);
                c1bqx.LIZLLL(strLJJLI, StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                super.onLoadStart(uri, iBulletContainer);
                C1BQX.LIZIZ.LIZLLL(this.a.LJJLI(), "onLoadStart");
                this.a.A = System.currentTimeMillis();
                this.a.z = 3;
                if (((Boolean) SideBarLynxDelayV1AB.LIZIZ.getValue()).booleanValue()) {
                    BaseSideBarLynxComponent baseSideBarLynxComponent = this.a;
                    C0XSS c0xss = baseSideBarLynxComponent.I;
                    if (c0xss != null && !c0xss.LIZ) {
                        return;
                    }
                    BulletContainerViewOfCanClick bulletContainerViewOfCanClick = baseSideBarLynxComponent.x;
                    if (bulletContainerViewOfCanClick != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(bulletContainerViewOfCanClick, baseSideBarLynxComponent.LJJJLZIJ());
                    }
                    BaseSideBarLynxComponent baseSideBarLynxComponent2 = this.a;
                    BulletContainerViewOfCanClick bulletContainerViewOfCanClick2 = baseSideBarLynxComponent2.x;
                    if (bulletContainerViewOfCanClick2 != null) {
                        bulletContainerViewOfCanClick2.addView(baseSideBarLynxComponent2.LJJJLZIJ());
                    }
                    DoubleColorBallAnimationView doubleColorBallAnimationView = this.a.y;
                    if (doubleColorBallAnimationView == null) {
                        return;
                    }
                    doubleColorBallAnimationView.startAnimate();
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) throws JSONException {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                super.onLoadFail(uri, e);
                this.a.z = 2;
                long jCurrentTimeMillis = System.currentTimeMillis() - this.a.A;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("business_id:");
                sb.append(this.a.a.LIZJ);
                sb.append(", schemaUrl:");
                sb.append(uri);
                sb.append(", error:");
                sb.append(e);
                SideBarMonitorHelper.LJFF(1, jCurrentTimeMillis, StringBuilderCache.release(sb));
                BaseSideBarLynxComponent baseSideBarLynxComponent = this.a;
                C0XSS c0xss = baseSideBarLynxComponent.I;
                if (c0xss == null || c0xss.LIZ) {
                    DoubleColorBallAnimationView doubleColorBallAnimationView = baseSideBarLynxComponent.y;
                    if (doubleColorBallAnimationView != null) {
                        doubleColorBallAnimationView.stopAnimate();
                    }
                    BaseSideBarLynxComponent baseSideBarLynxComponent2 = this.a;
                    BulletContainerViewOfCanClick bulletContainerViewOfCanClick = baseSideBarLynxComponent2.x;
                    if (bulletContainerViewOfCanClick != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(bulletContainerViewOfCanClick, baseSideBarLynxComponent2.LJJJLZIJ());
                    }
                }
                BaseSideBarLynxComponent baseSideBarLynxComponent3 = this.a;
                C0XSS c0xss2 = baseSideBarLynxComponent3.I;
                if (c0xss2 == null || c0xss2.LIZIZ) {
                    BulletContainerViewOfCanClick bulletContainerViewOfCanClick2 = baseSideBarLynxComponent3.x;
                    if (bulletContainerViewOfCanClick2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(bulletContainerViewOfCanClick2, (View) baseSideBarLynxComponent3.F.getValue());
                    }
                    BaseSideBarLynxComponent baseSideBarLynxComponent4 = this.a;
                    BulletContainerViewOfCanClick bulletContainerViewOfCanClick3 = baseSideBarLynxComponent4.x;
                    if (bulletContainerViewOfCanClick3 != null) {
                        bulletContainerViewOfCanClick3.addView((View) baseSideBarLynxComponent4.F.getValue());
                    }
                }
                C1BQX c1bqx = C1BQX.LIZIZ;
                String strLJJLI = this.a.LJJLI();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onLoadFail e:");
                sb2.append(e);
                c1bqx.LIZLLL(strLJJLI, StringBuilderCache.release(sb2));
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) throws JSONException {
                Intrinsics.checkNotNullParameter(uri, "uri");
                super.onLoadUriSuccess(uri, iKitViewService);
                BaseSideBarLynxComponent baseSideBarLynxComponent = this.a;
                baseSideBarLynxComponent.z = 1;
                if (baseSideBarLynxComponent.D) {
                    if (baseSideBarLynxComponent.C) {
                        BulletContainerViewOfCanClick bulletContainerViewOfCanClick = baseSideBarLynxComponent.x;
                        if (bulletContainerViewOfCanClick != null) {
                            bulletContainerViewOfCanClick.onEvent(new C0XSP(baseSideBarLynxComponent));
                        }
                        BulletContainerViewOfCanClick bulletContainerViewOfCanClick2 = baseSideBarLynxComponent.x;
                        if (bulletContainerViewOfCanClick2 != null) {
                            bulletContainerViewOfCanClick2.onEvent(new C0XSR(baseSideBarLynxComponent));
                        }
                        baseSideBarLynxComponent.H = false;
                    }
                    this.a.D = false;
                }
                BaseSideBarLynxComponent baseSideBarLynxComponent2 = this.a;
                C0XSS c0xss = baseSideBarLynxComponent2.I;
                if (c0xss == null || c0xss.LIZ) {
                    DoubleColorBallAnimationView doubleColorBallAnimationView = baseSideBarLynxComponent2.y;
                    if (doubleColorBallAnimationView != null) {
                        doubleColorBallAnimationView.stopAnimate();
                    }
                    BaseSideBarLynxComponent baseSideBarLynxComponent3 = this.a;
                    BulletContainerViewOfCanClick bulletContainerViewOfCanClick3 = baseSideBarLynxComponent3.x;
                    if (bulletContainerViewOfCanClick3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(bulletContainerViewOfCanClick3, baseSideBarLynxComponent3.LJJJLZIJ());
                    }
                }
                long jCurrentTimeMillis = System.currentTimeMillis() - this.a.A;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("business_id:");
                sb.append(this.a.a.LIZJ);
                sb.append(", schemaUrl:");
                sb.append(uri);
                SideBarMonitorHelper.LJFF(0, jCurrentTimeMillis, StringBuilderCache.release(sb));
                C1BQX.LIZIZ.LIZLLL(this.a.LJJLI(), "onLoadUriSuccess");
            }
        };
    }

    public static int LJJJZ(Object obj) {
        if (obj != null) {
            if (obj instanceof Double) {
                return (int) ((Number) obj).doubleValue();
            }
            if (obj instanceof Float) {
                return (int) ((Number) obj).floatValue();
            }
            return ((Integer) obj).intValue();
        }
        return 0;
    }

    public final void LJJLIIIIJ(ComponentShowOrHideScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (scene == ComponentShowOrHideScene.BANNER) {
            LJJLIIIJILLIZJL(150);
            BulletContainerViewOfCanClick bulletContainerViewOfCanClick = this.x;
            if (bulletContainerViewOfCanClick != null) {
                bulletContainerViewOfCanClick.onEvent(new IEvent() { // from class: X.0XSV
                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final String getName() {
                        return "sideBarBannerItemUnSelected";
                    }

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final Object getParams() {
                        return null;
                    }
                });
            }
        }
        if (this.C && scene == ComponentShowOrHideScene.SIDEBAR) {
            BulletContainerViewOfCanClick bulletContainerViewOfCanClick2 = this.x;
            if (bulletContainerViewOfCanClick2 != null) {
                bulletContainerViewOfCanClick2.onClose();
            }
            BulletContainerViewOfCanClick bulletContainerViewOfCanClick3 = this.x;
            if (bulletContainerViewOfCanClick3 != null) {
                bulletContainerViewOfCanClick3.onEvent(new IEvent() { // from class: X.0XST
                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final String getName() {
                        return "viewDisappeared";
                    }

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final Object getParams() {
                        return null;
                    }
                });
            }
            this.C = false;
        }
    }

    public final void LJJLIIIJILLIZJL(int i) {
        String string;
        Double d;
        String str;
        Object obj = this.a.LJ.get("gaiya_token");
        if (obj != null && (string = obj.toString()) != null) {
            Object obj2 = this.a.LJ.get("start_time");
            if ((obj2 instanceof Double) && (d = (Double) obj2) != null) {
                long jDoubleValue = (long) d.doubleValue();
                JsonObject jsonObject = new JsonObject();
                jsonObject.add("activityTime", new JsonPrimitive((Number) Long.valueOf(jDoubleValue * 1000)));
                C1BQX c1bqx = C1BQX.LIZIZ;
                String strLJJLI = LJJLI();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reportToken ");
                if (i == 50) {
                    str = "create";
                } else {
                    str = "destroy";
                }
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                if (!HpHomeLogPerformanceOptExp.LIZ()) {
                    c1bqx.getClass();
                    PLog.LJFF(strLJJLI, strRelease);
                }
                C1259590im2.LIZLLL(string, "SPEC_SIDE_BAR_CARD", i, jsonObject);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final View LJJIJIIJI(Bundle bundle, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (this.a.LIZ.getContext() == null) {
            return null;
        }
        this.f12675J = bundle;
        this.I = LJJJLIIL();
        Context contextRequireContext = this.a.LIZ.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        BulletContainerViewOfCanClick bulletContainerViewOfCanClick = new BulletContainerViewOfCanClick(contextRequireContext, null, 6);
        Bundle bundle2 = this.f12675J;
        int i = 0;
        if (bundle2 != null) {
            i = bundle2.getInt("container_width", 0);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bulletContainerViewOfCanClick, new ViewGroup.LayoutParams(DuxUnitExtensionKt.dp2px(i), DuxUnitExtensionKt.dp2px(LJJJLL())));
        bulletContainerViewOfCanClick.setMCurrentScene(Scenes.Card);
        bulletContainerViewOfCanClick.setImportantForAccessibility(2);
        this.x = bulletContainerViewOfCanClick;
        return bulletContainerViewOfCanClick;
    }

    public final void LJJL(BulletContainerViewOfCanClick bulletContainerViewOfCanClick, String str) {
        String enterFrom;
        String enterMethod;
        String str2;
        Object objCreateFailure;
        String strLJJIIJZLJL;
        C1BQX.LIZIZ.LIZLLL(LJJLI(), "load url start");
        Uri uri = Uri.parse(str);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("bar_id", this.a.LIZJ);
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII = LJJIII();
        String str3 = "";
        if (interfaceC829820Wa9LJJIII == null || (enterFrom = interfaceC829820Wa9LJJIII.getEnterFrom()) == null) {
            enterFrom = "";
        }
        linkedHashMap.put("enter_from", enterFrom);
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII2 = LJJIII();
        if (interfaceC829820Wa9LJJIII2 == null || (enterMethod = interfaceC829820Wa9LJJIII2.getEnterMethod()) == null) {
            enterMethod = "";
        }
        linkedHashMap.put("enter_method", enterMethod);
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII3 = LJJIII();
        if (interfaceC829820Wa9LJJIII3 != null && (strLJJIIJZLJL = interfaceC829820Wa9LJJIII3.LJJIIJZLJL()) != null) {
            str3 = strLJJIIJZLJL;
        }
        linkedHashMap.put("entrance_status", str3);
        linkedHashMap.putAll(this.a.LJ);
        Bundle bundle = this.f12675J;
        int i = 0;
        if (bundle != null) {
            i = bundle.getInt("container_width", 0);
        }
        linkedHashMap.put("width", Integer.valueOf(i));
        linkedHashMap.put("height", Integer.valueOf(LJJJLL()));
        Bundle bundle2 = this.f12675J;
        int i2 = 12;
        if (bundle2 != null) {
            i2 = bundle2.getInt("container_corner", 12);
        }
        linkedHashMap.put("corner_radius", Integer.valueOf(i2));
        if (this.a.LIZIZ) {
            str2 = "dark";
        } else {
            str2 = "light";
        }
        linkedHashMap.put("theme_style", str2);
        this.B = linkedHashMap;
        BulletContextManager companion = BulletContextManager.Companion.getInstance();
        Intrinsics.checkNotNull(uri);
        BulletContext orCreateContext = companion.getOrCreateContext("default_bid", uri, null, false, null);
        BulletContainerContext containerContext = orCreateContext.getContainerContext();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("sidebar_common_lynx_data", this.B);
        containerContext.setGlobalProps(linkedHashMap2);
        try {
            bulletContainerViewOfCanClick.loadUri(uri, null, orCreateContext, null, this.K);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.si.com3.lyn59.bas197", "losc", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1BQX.LIZIZ.LIZIZ("BaseSideBarLynxComponent", "HomeSideBarLynxLoad", thM1869exceptionOrNullimpl);
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl, "HomeSideBarLynxLoad");
        }
    }

    public final void LJJLIIIJ(ComponentShowOrHideScene scene, boolean z) {
        String enterFrom;
        String enterMethod;
        String strLJJIIJZLJL;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (scene == ComponentShowOrHideScene.BANNER) {
            LJJLIIIJILLIZJL(50);
            BulletContainerViewOfCanClick bulletContainerViewOfCanClick = this.x;
            if (bulletContainerViewOfCanClick != null) {
                bulletContainerViewOfCanClick.onEvent(new IEvent() { // from class: X.0XSU
                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final String getName() {
                        return "sideBarBannerItemSelected";
                    }

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final Object getParams() {
                        return null;
                    }
                });
            }
        }
        if (!z) {
            return;
        }
        BulletContainerViewOfCanClick bulletContainerViewOfCanClick2 = this.x;
        if (bulletContainerViewOfCanClick2 != null) {
            bulletContainerViewOfCanClick2.onOpen();
        }
        Map<String, Object> map = this.B;
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII = LJJIII();
        String str = "";
        if (interfaceC829820Wa9LJJIII == null || (enterFrom = interfaceC829820Wa9LJJIII.getEnterFrom()) == null) {
            enterFrom = "";
        }
        map.put("enter_from", enterFrom);
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII2 = LJJIII();
        if (interfaceC829820Wa9LJJIII2 == null || (enterMethod = interfaceC829820Wa9LJJIII2.getEnterMethod()) == null) {
            enterMethod = "";
        }
        map.put("enter_method", enterMethod);
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII3 = LJJIII();
        if (interfaceC829820Wa9LJJIII3 != null && (strLJJIIJZLJL = interfaceC829820Wa9LJJIII3.LJJIIJZLJL()) != null) {
            str = strLJJIIJZLJL;
        }
        map.put("entrance_status", str);
        map.put("card_position", Integer.valueOf(LJJJJLL()));
        if (this.z == 1) {
            BulletContainerViewOfCanClick bulletContainerViewOfCanClick3 = this.x;
            if (bulletContainerViewOfCanClick3 != null) {
                bulletContainerViewOfCanClick3.onEvent(new C0XSP(this));
            }
            BulletContainerViewOfCanClick bulletContainerViewOfCanClick4 = this.x;
            if (bulletContainerViewOfCanClick4 != null) {
                bulletContainerViewOfCanClick4.onEvent(new C0XSR(this));
            }
            this.H = false;
        } else {
            this.D = true;
        }
        this.C = true;
    }
}

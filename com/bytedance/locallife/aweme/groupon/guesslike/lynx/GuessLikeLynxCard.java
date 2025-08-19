package com.bytedance.locallife.aweme.groupon.guesslike.lynx;

import X.C021T;
import X.C1001160c3D;
import X.C1001210c3I;
import X.C1001220c3J;
import X.C1001310c3S;
import X.C1IKB;
import X.C422801dv;
import X.C423701e4;
import X.C974340bLx;
import X.C977190bQY;
import X.C977220bQb;
import X.C991430bnW;
import X.C996540bvl;
import X.InterfaceC1001280c3P;
import X.InterfaceC973870bLC;
import X.InterfaceC985750beM;
import X.InterfaceC996560bvn;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.delegate.IPreloadDelegate;
import com.bytedance.locallife.aweme.groupon.guesslike.event.LynxHandlerThread;
import com.bytedance.locallife.aweme.groupon.guesslike.lynx.GuessLikeLynxCard;
import com.bytedance.locallife.aweme.groupon.guesslike.view.component.LynxComponentView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxLoadMode;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.xml.transform.Transformer;
import kotlin.KotlinNothingValueException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS64S0010000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class GuessLikeLynxCard implements IAnnieXLifeCycle, InterfaceC973870bLC {
    public static final SparseArray<C1001160c3D> u = new SparseArray<>();
    public final String a;
    public final boolean b;
    public String c;
    public final List<LynxViewClient> d;
    public volatile AnnieXLynxView e;
    public AnnieXLynxModel f;
    public boolean g;
    public boolean h;
    public boolean i;
    public LynxHandlerThread j;
    public InterfaceC1001280c3P k;
    public Function2<? super String, ? super JSONObject, Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public final C996540bvl f7959m;
    public LynxComponentView n;
    public volatile boolean o;
    public volatile C1001220c3J p;
    public volatile C977220bQb q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public final C1001210c3I f7960t;

    @Override // X.InterfaceC973870bLC
    public final void LJIILLIIL() {
        LIZIZ();
    }

    @Override // X.InterfaceC973870bLC, X.InterfaceC995530bu8
    public final boolean isPreloadSuccess() {
        return this.i;
    }

    public final View LIZJ() {
        AnnieXLynxView annieXLynxView;
        synchronized (this) {
            annieXLynxView = this.e;
        }
        return annieXLynxView;
    }

    public final void LIZIZ() {
        AnnieXLynxView annieXLynxView = this.e;
        if (annieXLynxView != null) {
            synchronized (annieXLynxView) {
                annieXLynxView.destroy();
            }
        }
        this.p = null;
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onDataUpdated(AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onDataUpdated(this, annieXLynxView);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onFirstScreen(AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onFirstScreen(this, annieXLynxView);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onPageUpdate(AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onPageUpdate(this, annieXLynxView);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onRuntimeReady(AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onRuntimeReady(this, annieXLynxView);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
        IAnnieXLifeCycle.DefaultImpls.onScrollStart(this, scrollInfo);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
        IAnnieXLifeCycle.DefaultImpls.onScrollStop(this, scrollInfo);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTemplateBundleReady(TemplateBundle templateBundle) {
        IAnnieXLifeCycle.DefaultImpls.onTemplateBundleReady(this, templateBundle);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTimingSetup(Map<String, Object> map) {
        IAnnieXLifeCycle.DefaultImpls.onTimingSetup(this, map);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final String shouldRedirectImageUrl(String str) {
        return IAnnieXLifeCycle.DefaultImpls.shouldRedirectImageUrl(this, str);
    }

    public final void LIZ(String str) {
        if (this.p == null) {
            return;
        }
        C1001220c3J c1001220c3J = this.p;
        this.p = null;
        if (c1001220c3J != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("执行挂起的LoadOrUpdate任务，scene=");
            sb.append(str);
            sb.append("，dataHash = ");
            sb.append(c1001220c3J.LIZJ.hashCode());
            StringBuilderCache.release(sb);
            LJ(c1001220c3J.LIZ, c1001220c3J.LIZIZ, c1001220c3J.LIZJ, c1001220c3J.LJ);
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0c3I] */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.0Yso] */
    public GuessLikeLynxCard(String scene) {
        Integer num;
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.a = scene;
        C422801dv c422801dv = C422801dv.LIZ;
        Integer num2 = null;
        try {
            C422801dv.LIZ.getClass();
            Map<C423701e4, Object> map = C422801dv.LIZJ;
            if (map.containsKey(new C423701e4(scene, "life_mall_card_height_opt"))) {
                Object obj = ((LinkedHashMap) map).get(new C423701e4(scene, "life_mall_card_height_opt"));
                num2 = (Integer) (obj instanceof Integer ? obj : null);
            } else {
                JsonElement jsonElementLIZ = C422801dv.LIZ(scene, "life_mall_card_height_opt");
                if (jsonElementLIZ != null) {
                    Object objFromJson = C021T.LIZIZ().fromJson(jsonElementLIZ, new TypeToken<Integer>() { // from class: X.0c3Q
                    }.getType());
                    num = (Integer) (objFromJson instanceof Integer ? objFromJson : null);
                } else {
                    num = null;
                }
                map.put(new C423701e4(scene, "life_mall_card_height_opt"), num);
                num2 = num;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.ly.GuessLikeLynxCard", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
            } else {
                throw new KotlinNothingValueException();
            }
        }
        boolean z = true;
        if (num2 != null && num2.intValue() != 1) {
            z = false;
        }
        this.b = z;
        this.c = "";
        this.d = new ArrayList();
        this.f7959m = new C996540bvl(new InterfaceC996560bvn() { // from class: X.0bvx
            @Override // X.InterfaceC996560bvn
            public final void sendEvent(final String eventName, final JSONObject msg) {
                Object objCreateFailure2;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(msg, "msg");
                GuessLikeLynxCard guessLikeLynxCard = this.LIZ;
                LynxHandlerThread lynxHandlerThread = guessLikeLynxCard.j;
                if (lynxHandlerThread != null) {
                    Handler handlerLIZ = lynxHandlerThread.LIZ();
                    if (handlerLIZ != null) {
                        final GuessLikeLynxCard guessLikeLynxCard2 = this.LIZ;
                        handlerLIZ.post(new Runnable() { // from class: X.0bvy
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Unit unit;
                                GuessLikeLynxCard guessLikeLynxCard3 = guessLikeLynxCard2;
                                String str = eventName;
                                JSONObject jSONObject = msg;
                                try {
                                    AnnieXLynxView annieXLynxView = guessLikeLynxCard3.e;
                                    if (annieXLynxView == null) {
                                        unit = null;
                                    } else {
                                        annieXLynxView.sendEvent(str, jSONObject, true);
                                        unit = Unit.INSTANCE;
                                    }
                                    Result.m1866constructorimpl(unit);
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.b.lo.aw.groupon.gue.ly.GuessLikeLynxCard$eventManager$1$sendEvent$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                                }
                            }
                        });
                    }
                } else {
                    try {
                        AnnieXLynxView annieXLynxView = guessLikeLynxCard.e;
                        if (annieXLynxView == null) {
                            objCreateFailure2 = null;
                        } else {
                            annieXLynxView.sendEvent(eventName, msg, true);
                            objCreateFailure2 = Unit.INSTANCE;
                        }
                        Result.m1866constructorimpl(objCreateFailure2);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.lo.aw.groupon.gue.ly.GuessLikeLynxCard$eventManager$1", "sene", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure2 = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure2);
                    }
                    Result.m1865boximpl(objCreateFailure2);
                }
                Function2<? super String, ? super JSONObject, Unit> function2 = this.LIZ.l;
                if (function2 != null) {
                    function2.invoke(eventName, msg);
                }
            }
        });
        this.r = -1;
        this.s = -1;
        final ?? r1 = new IAnnieXLifeCycle() { // from class: X.0Yso
            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onDataUpdated(AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onDataUpdated(this, annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onFirstScreen(AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onFirstScreen(this, annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onPageUpdate(AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onPageUpdate(this, annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onRuntimeReady(AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onRuntimeReady(this, annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
                IAnnieXLifeCycle.DefaultImpls.onScrollStart(this, scrollInfo);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
                IAnnieXLifeCycle.DefaultImpls.onScrollStop(this, scrollInfo);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onTemplateBundleReady(TemplateBundle templateBundle) {
                IAnnieXLifeCycle.DefaultImpls.onTemplateBundleReady(this, templateBundle);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onTimingSetup(Map<String, Object> map2) {
                IAnnieXLifeCycle.DefaultImpls.onTimingSetup(this, map2);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final String shouldRedirectImageUrl(String str) {
                return IAnnieXLifeCycle.DefaultImpls.shouldRedirectImageUrl(this, str);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
                IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView, jSONObject);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadFail(Uri uri, Throwable th2) {
                IAnnieXLifeCycle.DefaultImpls.onLoadFail(this, uri, th2);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
                IAnnieXLifeCycle.DefaultImpls.onLoadFailed(this, annieXLynxView, str);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadStart(Uri uri, AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onLoadStart(this, uri, annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onLoadUriSuccess(this, uri, annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onPageStart(AnnieXLynxView annieXLynxView, String str) {
                IAnnieXLifeCycle.DefaultImpls.onPageStart(this, annieXLynxView, str);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onReceivedError(AnnieXLynxView annieXLynxView, String str) {
                IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, str);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onTemplateReady(String str, boolean z2) {
                IAnnieXLifeCycle.DefaultImpls.onTemplateReady(this, str, z2);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onUpdatePerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
                IAnnieXLifeCycle.DefaultImpls.onUpdatePerfReady(this, annieXLynxView, jSONObject);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onReceivedError(AnnieXLynxView annieXLynxView, LynxError lynxError) {
                IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, lynxError);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onModuleMethodInvoked(String str, String str2, int i) {
                IAnnieXLifeCycle.DefaultImpls.onModuleMethodInvoked(this, str, str2, i);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onTimingUpdate(Map<String, Object> map2, Map<String, Long> map3, String str) {
                IAnnieXLifeCycle.DefaultImpls.onTimingUpdate(this, map2, map3, str);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
                IAnnieXLifeCycle.DefaultImpls.loadImage(this, context, str, str2, f, f2, transformer, completionHandler);
            }
        };
        this.f7960t = new C1IKB(r1) { // from class: X.0c3I
            @Override // X.C1IKB, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onFirstScreen(AnnieXLynxView annieXLynxView) {
                InterfaceC1001280c3P interfaceC1001280c3P;
                super.onFirstScreen(annieXLynxView);
                GuessLikeLynxCard guessLikeLynxCard = this.e;
                if (guessLikeLynxCard.b && (interfaceC1001280c3P = guessLikeLynxCard.k) != null) {
                    interfaceC1001280c3P.onFirstScreen();
                }
            }

            @Override // X.C1IKB, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onPageUpdate(AnnieXLynxView annieXLynxView) {
                int width;
                super.onPageUpdate(annieXLynxView);
                GuessLikeLynxCard guessLikeLynxCard = this.e;
                if (guessLikeLynxCard.b) {
                    AnnieXLynxView annieXLynxView2 = guessLikeLynxCard.e;
                    int height = 0;
                    if (annieXLynxView2 != null) {
                        width = annieXLynxView2.getWidth();
                    } else {
                        width = 0;
                    }
                    AnnieXLynxView annieXLynxView3 = this.e.e;
                    if (annieXLynxView3 != null) {
                        height = annieXLynxView3.getHeight();
                    }
                    GuessLikeLynxCard guessLikeLynxCard2 = this.e;
                    if (guessLikeLynxCard2.r != width || guessLikeLynxCard2.s != height) {
                        guessLikeLynxCard2.r = width;
                        guessLikeLynxCard2.s = height;
                        AnnieXLynxView annieXLynxView4 = guessLikeLynxCard2.e;
                        Intrinsics.checkNotNull(annieXLynxView4);
                        final GuessLikeLynxCard guessLikeLynxCard3 = this.e;
                        TimonTransmit.android_view_View_post(annieXLynxView4, new Runnable() { // from class: X.0c3N
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                InterfaceC1001280c3P interfaceC1001280c3P = guessLikeLynxCard3.k;
                                if (interfaceC1001280c3P != null) {
                                    interfaceC1001280c3P.LJJL();
                                }
                            }
                        });
                    }
                }
            }

            @Override // X.C1IKB, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onPageStart(AnnieXLynxView annieXLynxView, String str) {
                super.onPageStart(annieXLynxView, str);
                if (C1001310c3S.LIZJ(this)) {
                    this.e.i = true;
                }
            }

            @Override // X.C1IKB, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
                super.onLoadFailed(annieXLynxView, str);
                GuessLikeLynxCard guessLikeLynxCard = this.e;
                if (guessLikeLynxCard.b) {
                    guessLikeLynxCard.o = false;
                    this.e.LIZ("6");
                }
            }

            @Override // X.C1IKB, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                super.onLoadFail(uri, e);
                GuessLikeLynxCard guessLikeLynxCard = this.e;
                if (guessLikeLynxCard.b) {
                    guessLikeLynxCard.o = false;
                    this.e.LIZ("5");
                    LynxComponentView lynxComponentView = this.e.n;
                    if (lynxComponentView != null) {
                        lynxComponentView.LJJIZ(uri, false, e);
                    }
                }
            }

            @Override // X.C1IKB, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
                super.onLoadUriSuccess(uri, annieXLynxView);
                GuessLikeLynxCard guessLikeLynxCard = this.e;
                if (guessLikeLynxCard.b) {
                    guessLikeLynxCard.g = true;
                    guessLikeLynxCard.o = false;
                    this.e.LIZ("4");
                    LynxComponentView lynxComponentView = this.e.n;
                    if (lynxComponentView != null) {
                        lynxComponentView.LJJIZ(uri, true, null);
                    }
                }
            }
        };
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
        IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView, jSONObject);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadStart(Uri uri, AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onLoadStart(this, uri, annieXLynxView);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onPageStart(AnnieXLynxView annieXLynxView, String str) {
        IAnnieXLifeCycle.DefaultImpls.onPageStart(this, annieXLynxView, str);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onReceivedError(AnnieXLynxView annieXLynxView, String str) {
        IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, str);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTemplateReady(String str, boolean z) {
        IAnnieXLifeCycle.DefaultImpls.onTemplateReady(this, str, z);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onUpdatePerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
        IAnnieXLifeCycle.DefaultImpls.onUpdatePerfReady(this, annieXLynxView, jSONObject);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onReceivedError(AnnieXLynxView annieXLynxView, LynxError lynxError) {
        IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, lynxError);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
        IAnnieXLifeCycle.DefaultImpls.onLoadFailed(this, annieXLynxView, str);
        if (!this.b) {
            this.o = false;
            LIZ("6");
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onLoadUriSuccess(this, uri, annieXLynxView);
        if (!this.b) {
            this.g = true;
            this.o = false;
            LIZ("4");
            LynxComponentView lynxComponentView = this.n;
            if (lynxComponentView != null) {
                lynxComponentView.LJJIZ(uri, true, null);
            }
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadFail(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        IAnnieXLifeCycle.DefaultImpls.onLoadFail(this, uri, e);
        if (!this.b) {
            this.o = false;
            LIZ("5");
            LynxComponentView lynxComponentView = this.n;
            if (lynxComponentView != null) {
                lynxComponentView.LJJIZ(uri, false, e);
            }
        }
    }

    public static void LJI(final GuessLikeLynxCard guessLikeLynxCard, AnnieXLynxModel annieXLynxModel) {
        guessLikeLynxCard.getClass();
        Intrinsics.checkNotNullParameter(annieXLynxModel, "annieXLynxModel");
        if ((guessLikeLynxCard.i || guessLikeLynxCard.g) && guessLikeLynxCard.e != null) {
            AnnieXLynxView annieXLynxView = guessLikeLynxCard.e;
            Intrinsics.checkNotNull(annieXLynxView);
            TemplateData templateData = annieXLynxModel.getTemplateData();
            if (templateData != null) {
                templateData.put("__lynx_timing_actual_fmp", "__lynx_timing_actual_fmp_feed");
            } else {
                templateData = null;
            }
            annieXLynxView.updateData(templateData);
            if (!guessLikeLynxCard.b) {
                AnnieXLynxView annieXLynxView2 = guessLikeLynxCard.e;
                Intrinsics.checkNotNull(annieXLynxView2);
                annieXLynxView2.runOnTasmThread(new Runnable() { // from class: X.0c3L
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AnnieXLynxView annieXLynxView3 = this.a.e;
                        Intrinsics.checkNotNull(annieXLynxView3);
                        final GuessLikeLynxCard guessLikeLynxCard2 = this.a;
                        TimonTransmit.android_view_View_post(annieXLynxView3, new Runnable() { // from class: X.0c3O
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                InterfaceC1001280c3P interfaceC1001280c3P = guessLikeLynxCard2.k;
                                if (interfaceC1001280c3P != null) {
                                    interfaceC1001280c3P.LJJL();
                                }
                            }
                        });
                    }
                });
            }
            LynxComponentView lynxComponentView = guessLikeLynxCard.n;
            if (lynxComponentView != null) {
                lynxComponentView.LJJIZ(annieXLynxModel.getOriginalUri(), true, null);
                return;
            }
            return;
        }
        throw new RuntimeException();
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onModuleMethodInvoked(String str, String str2, int i) {
        IAnnieXLifeCycle.DefaultImpls.onModuleMethodInvoked(this, str, str2, i);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
        IAnnieXLifeCycle.DefaultImpls.onTimingUpdate(this, map, map2, str);
    }

    public final void LJ(Context context, Uri uri, TemplateData initData, LynxViewClient lynxViewClient) {
        C1001210c3I c1001210c3I;
        C977190bQY c977190bQY;
        InterfaceC985750beM interfaceC985750beM;
        NearbyPageType pageType;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(initData, "initData");
        C977220bQb c977220bQb = this.q;
        if (c977220bQb != null && (c977190bQY = c977220bQb.LJI) != null) {
            String string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C991430bnW c991430bnW = c977190bQY.LIZJ;
            if (c991430bnW != null && (interfaceC985750beM = c991430bnW.h) != null && (pageType = interfaceC985750beM.getPageType()) != null) {
                C974340bLx.LJI(pageType, string);
            }
        }
        synchronized (this) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadOrUpdate:");
            sb.append(initData.hashCode());
            StringBuilderCache.release(sb);
            this.r = -1;
            this.s = -1;
            this.p = null;
            if (!this.i && this.o) {
                this.p = new C1001220c3J(context, uri, initData, lynxViewClient);
            } else if ((this.i || this.g) && this.e != null && this.f != null) {
                if (this.i && (c1001210c3I = this.f7960t) != null) {
                    C1001310c3S.LIZ(c1001210c3I, IPreloadDelegate.State.NORMAL_LOAD);
                }
                AnnieXLynxModel annieXLynxModel = this.f;
                Intrinsics.checkNotNull(annieXLynxModel);
                this.f = AnnieXLynxModel.copy$default(annieXLynxModel, null, null, null, null, null, null, null, initData, null, false, false, null, null, false, null, 32639, null);
                InterfaceC1001280c3P interfaceC1001280c3P = this.k;
                if (interfaceC1001280c3P != null) {
                    interfaceC1001280c3P.LJJJZ();
                }
                AnnieXLynxModel annieXLynxModel2 = this.f;
                Intrinsics.checkNotNull(annieXLynxModel2);
                LJI(this, annieXLynxModel2);
            } else {
                InterfaceC1001280c3P interfaceC1001280c3P2 = this.k;
                if (interfaceC1001280c3P2 != null) {
                    interfaceC1001280c3P2.onStartLoad();
                }
                ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
                contextProviderFactory.registerProvider(LynxLoadMode.class, AFLambdaS321S0000000_23.get$arr$(112));
                LIZLLL(context, uri, initData, contextProviderFactory, null, true);
            }
            if (lynxViewClient != null && !((ArrayList) this.d).contains(lynxViewClient)) {
                AnnieXLynxView annieXLynxView = this.e;
                if (annieXLynxView != null) {
                    annieXLynxView.addLynxViewClient(lynxViewClient);
                }
                ((ArrayList) this.d).add(lynxViewClient);
            }
        }
    }

    public final void LJFF(Context context, Uri uri, TemplateData templateData, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        C1001210c3I c1001210c3I = this.f7960t;
        if (c1001210c3I != null) {
            C1001310c3S.LIZ(c1001210c3I, IPreloadDelegate.State.PRE_LOAD);
        }
        contextProviderFactory.registerProvider(LynxLoadMode.class, new ALambdaS64S0010000_23(z, 2));
        LIZLLL(context, uri, templateData, contextProviderFactory, this.f7960t, z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(android.content.Context r25, android.net.Uri r26, com.lynx.tasm.TemplateData r27, final com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r28, final com.bytedance.android.anniex.ui.IAnnieXLifeCycle r29, boolean r30) {
        /*
            Method dump skipped, instructions count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.guesslike.lynx.GuessLikeLynxCard.LIZLLL(android.content.Context, android.net.Uri, com.lynx.tasm.TemplateData, com.bytedance.ies.bullet.core.model.context.ContextProviderFactory, com.bytedance.android.anniex.ui.IAnnieXLifeCycle, boolean):void");
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
        IAnnieXLifeCycle.DefaultImpls.loadImage(this, context, str, str2, f, f2, transformer, completionHandler);
    }
}

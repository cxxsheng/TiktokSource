package com.ss.android.ugc.aweme.discover.lynx.delegate;

import X.AbstractC895040Yx9;
import X.C0Y1F;
import X.C0YD0;
import X.C0YHP;
import X.C14HI;
import X.C1527330pjs;
import X.C1532150pre;
import X.C2291071EfG;
import X.C786990UnG;
import X.C860160Xhz;
import X.C874790YDi;
import X.C876030YIc;
import X.C883510YeY;
import X.C892520Yt5;
import X.C892770YtU;
import X.C892800YtX;
import X.C892810YtY;
import X.C892920Ytj;
import X.C894730Ywe;
import X.C894810Ywm;
import X.C894820Ywn;
import X.C894860Ywr;
import X.C894930Ywy;
import X.C899050Z8q;
import X.InterfaceC1170040gRb;
import X.InterfaceC373400Edj;
import X.InterfaceC889950Yow;
import X.InterfaceC892990Ytq;
import X.InterfaceC893040Ytv;
import X.InterfaceC895160YxL;
import android.content.Context;
import android.content.res.Configuration;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.OneShotPreDrawListener;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.android.chunkstreamprediction.InterruptibleDrawingViewHelper;
import com.bytedance.android.monitorV2.lynx.LynxViewMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.lynx.impl.DefaultLynxViewClient;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.bullet.ui.common.DebugTagTextView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.lynx.tasm.behavior.LynxContext;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.bullet.data.BulletContainerWithData;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.bullet.utils.JsonExtKt;
import com.ss.android.ugc.aweme.commercialize.delegate.SearchAdBulletDelegate;
import com.ss.android.ugc.aweme.discover.lynx.delegate.BulletWrapperView;
import com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.discover.ui.search.ItemListChangeViewRefHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMultiColumnOptV1;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.utils.SearchDensityTool;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.utils.DynamicOptAB;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.xml.transform.Transformer;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS958S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

@Deprecated(message = "will be remove, use AnnieX")
/* loaded from: classes15.dex */
public abstract class DefaultBulletContainer implements InterfaceC893040Ytv, IBulletLifeCycle, View.OnAttachStateChangeListener, InterfaceC373400Edj, InterfaceC892990Ytq, InterfaceC895160YxL, C0YHP, InterfaceC889950Yow, InterfaceC1170040gRb, ByteXGenericLifecycleObserver {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public String E;
    public final List<String> F;
    public ILynxClientDelegate G;
    public final BulletWrapperView a;
    public int b;
    public String c;
    public Integer d;
    public Uri e;
    public String f;
    public SearchCardUiInfo g;
    public final FragmentActivity h;
    public boolean i;
    public volatile boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9405m;
    public String n;
    public boolean o;
    public boolean p;
    public IKitViewService q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public Integer f9406t;
    public LogPbBean u;
    public DynamicPatch v;
    public AbstractC895040Yx9 w;
    public final List<IEvent> x;
    public final SearchAdBulletDelegate y;
    public final MultiColumnViewModel z;

    @Override // X.InterfaceC889950Yow
    public void LIZ(long j) {
    }

    @Override // X.InterfaceC895160YxL
    public void LIZLLL(DynamicPatch dynamicPatch) {
    }

    @Override // X.InterfaceC1170040gRb
    public final void LJ(IAnnieXLifeCycle iAnnieXLifeCycle) {
    }

    @Override // X.InterfaceC889950Yow
    public void LJI(long j) {
    }

    public boolean LJIIJ() {
        return false;
    }

    @Override // X.InterfaceC1170040gRb
    public final void LJIILIIL(IAnnieXLifeCycle iAnnieXLifeCycle) {
    }

    public void LJIJ() {
    }

    public boolean LJIJJLI() {
        return true;
    }

    public abstract JSONObject LJJI();

    public int LJJIIZI() {
        return -2;
    }

    public void LJJIL(Integer num) {
    }

    public void LJJIZ() {
    }

    public void LJJJ() {
    }

    public void LJJJI(int i) {
    }

    public void LJJJIL() {
    }

    public void LJJJJ(C892800YtX event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public void LJJJJI(Aweme aweme, String enterFrom) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
    }

    public void LJJJJIZL(JSONObject jSONObject, JSONObject jSONObject2) {
    }

    public void LJJJJJ() {
    }

    public void LJJJJJL() {
    }

    public void LJJJJL() {
    }

    public void LJJJJLI() {
    }

    public void LJJJJLL() {
    }

    public void LJJJJZ(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
    }

    public void LJJJJZI() {
    }

    public void LJJJLIIL() {
    }

    public void LJJJLL(boolean z) {
    }

    public void LJJJLZIJ() {
    }

    public void LJJJZ() {
    }

    public void LJJL() {
    }

    public void LJJLIIIIJ() {
    }

    public void LJJLIIIJ() {
    }

    public void LJJLIIIJILLIZJL() {
    }

    public void LJJLIIIJJI() {
    }

    public void LJJLIIIJJIZ() {
    }

    public void LJJLIIIJLLLLLLLZ() {
    }

    public void LJJLIL() {
    }

    public Map<String, Object> OD() {
        return null;
    }

    @Override // X.InterfaceC1170040gRb
    public final ContextProviderFactory getContextProviderFactory() {
        return null;
    }

    @Override // X.InterfaceC1170040gRb
    public LynxView getLynxView() {
        return null;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onBulletViewCreate() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onBulletViewRelease() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onClose() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onFallback(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // X.C0YHP, android.content.ComponentCallbacks
    public final /* synthetic */ void onLowMemory() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onOpen() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onRuntimeReady(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public ILynxClientDelegate getLynxClient() {
        return this.G;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        LJLIIL();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        if (this.c != null) {
            LJLIIIL();
        }
    }

    private final boolean LJJIJIL() {
        LynxView lynxView;
        IKitViewService iKitViewService = this.q;
        View viewRealView = null;
        if (iKitViewService != null) {
            viewRealView = iKitViewService.realView();
        }
        if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null && lynxView.getLynxContext() != null) {
            return true;
        }
        return false;
    }

    public final void LJIILJJIL() {
        Lazy lazy = SearchTools.LIZ;
        if (SearchTools.LJIJ()) {
            SearchTools.LJIIJJI().post(new Runnable() { // from class: X.0Ywj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CharSequence text;
                    String str;
                    String str2;
                    AppCompatTextView appCompatTextView;
                    BulletContainerView bulletContainerView = this.a.a.getBulletContainerView();
                    if (bulletContainerView != null) {
                        DefaultBulletContainer defaultBulletContainer = this.a;
                        int childCount = bulletContainerView.getChildCount();
                        AppCompatTextView appCompatTextView2 = null;
                        for (int i = 1; i < childCount; i++) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(bulletContainerView, i);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof DebugTagTextView) {
                                    appCompatTextView = (AppCompatTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                                } else {
                                    appCompatTextView = null;
                                }
                                appCompatTextView2 = appCompatTextView;
                                if (appCompatTextView2 != null) {
                                    break;
                                }
                            }
                        }
                        if (appCompatTextView2 == null || (text = appCompatTextView2.getText()) == null) {
                            text = "";
                        }
                        Intrinsics.checkNotNull(text, "null cannot be cast to non-null type kotlin.String");
                        String strReplace = new Regex("【.*】").replace(text, "");
                        if (!defaultBulletContainer.B) {
                            str = "";
                        } else {
                            str = "async";
                        }
                        if (defaultBulletContainer.A) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(strReplace);
                            sb.append("【fromCache ");
                            sb.append(str);
                            sb.append((char) 12305);
                            strReplace = StringBuilderCache.release(sb);
                        } else if (!Intrinsics.areEqual(defaultBulletContainer.E, "")) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(strReplace);
                            sb2.append((char) 12304);
                            sb2.append(defaultBulletContainer.E);
                            sb2.append(' ');
                            sb2.append(str);
                            sb2.append((char) 12305);
                            strReplace = StringBuilderCache.release(sb2);
                        }
                        if (defaultBulletContainer.k) {
                            if (defaultBulletContainer.f9405m) {
                                str2 = "hydrate";
                            } else {
                                str2 = "ssr";
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(strReplace);
                            sb3.append((char) 12304);
                            sb3.append(str2);
                            sb3.append((char) 12305);
                            strReplace = StringBuilderCache.release(sb3);
                        }
                        if (defaultBulletContainer.C) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(strReplace);
                            sb4.append("【fromAsync】");
                            strReplace = StringBuilderCache.release(sb4);
                        }
                        if (appCompatTextView2 != null) {
                            appCompatTextView2.setText(strReplace);
                        }
                    }
                }
            });
        }
    }

    public int LJJIJ() {
        if (this.a.getNeedMatchWidth()) {
            FragmentActivity fragmentActivity = this.h;
            if (fragmentActivity != null) {
                return C14HI.LIZIZ(fragmentActivity, null, null);
            }
            return -1;
        }
        return -2;
    }

    public final ThreadStrategyForRendering LJJIJIIJI() {
        View viewRealView;
        LynxView lynxView;
        IKitViewService iKitViewService = this.q;
        if (iKitViewService != null) {
            viewRealView = iKitViewService.realView();
        } else {
            viewRealView = null;
        }
        if (!(viewRealView instanceof LynxView) || (lynxView = (LynxView) viewRealView) == null) {
            return null;
        }
        return lynxView.getThreadStrategyForRendering();
    }

    public final boolean LJJIJIIJIL() {
        boolean zIsLoadSuccess;
        BulletContainerView bulletContainerView = this.a.getBulletContainerView();
        if (bulletContainerView != null) {
            zIsLoadSuccess = bulletContainerView.isLoadSuccess();
        } else {
            zIsLoadSuccess = false;
        }
        if (!LJJIJIL() || !zIsLoadSuccess) {
            return false;
        }
        return true;
    }

    public final void LJJLL() {
        final DynamicPatch dynamicPatch;
        if (!this.k || this.f9405m || (dynamicPatch = this.v) == null || !dynamicPatch.getIsSSR()) {
            return;
        }
        new Runnable() { // from class: X.0Ywh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str = "";
                try {
                    SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
                    SearchDynamicTools.LJIIJJI("DefaultBulletContainer.renderLynxSSRHydrate");
                    this.a.LJJJJZI();
                    BulletContainerView bulletContainerView = this.a.a.getBulletContainerView();
                    if (bulletContainerView != null) {
                        DynamicPatch dynamicPatch2 = dynamicPatch;
                        final DefaultBulletContainer defaultBulletContainer = this.a;
                        String str2 = dynamicPatch2.hydrateSource;
                        if (str2 != null && str2.length() != 0) {
                            defaultBulletContainer.f9405m = true;
                            defaultBulletContainer.LJJJJLI();
                            byte[] bArrLIZ = C894930Ywy.LIZ(dynamicPatch2.hydrateSource);
                            defaultBulletContainer.LJJJJL();
                            if (bArrLIZ != null) {
                                String schema = dynamicPatch2.hydrateUrl;
                                if (schema == null && (schema = dynamicPatch2.getSchema()) == null) {
                                    schema = "";
                                }
                                bulletContainerView.renderSSRHydrate(bArrLIZ, schema, (Map<String, ? extends Object>) defaultBulletContainer.LJJIIZ(dynamicPatch2.getRawData()));
                            }
                        } else {
                            String str3 = dynamicPatch2.hydrateUrl;
                            if (str3 != null && str3.length() != 0) {
                                C894500YwH.LIZ.getClass();
                                if (C894500YwH.LIZ(dynamicPatch2)) {
                                    defaultBulletContainer.LJJJ();
                                }
                                String strLIZIZ = C894500YwH.LIZIZ(dynamicPatch2);
                                defaultBulletContainer.f9405m = true;
                                bulletContainerView.renderSSRHydrate(strLIZIZ, (Map<String, ? extends Object>) defaultBulletContainer.LJJIIZ(dynamicPatch2.getRawData()), new IBulletLifeCycle.Base() { // from class: X.0Ywz
                                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                                    public final void onLoadFail(Uri uri, Throwable e) {
                                        Intrinsics.checkNotNullParameter(uri, "uri");
                                        Intrinsics.checkNotNullParameter(e, "e");
                                        defaultBulletContainer.LJJJJZ(uri, e);
                                    }
                                });
                            }
                        }
                        defaultBulletContainer.LJIILJJIL();
                    }
                    this.a.LJJJJLL();
                } catch (Throwable th) {
                    try {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ly.del.DefaultBulletContainer$renderLynxSSRHydrate$hydrateTask$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        DefaultBulletContainer defaultBulletContainer2 = this.a;
                        DynamicPatch dynamicPatch3 = dynamicPatch;
                        String str4 = dynamicPatch3.hydrateUrl;
                        if (str4 == null) {
                            String schema2 = dynamicPatch3.getSchema();
                            if (schema2 != null) {
                                str = schema2;
                            }
                        } else {
                            str = str4;
                        }
                        defaultBulletContainer2.LJJJJZ(BulletUriBuilder.oldToNew(str), th);
                        C881030YaY.LIZ.report("DefaultBulletContainer", null, th);
                        this.a.LJJJJLL();
                        SearchDynamicTools searchDynamicTools2 = SearchDynamicTools.LIZ;
                    } catch (Throwable th2) {
                        this.a.LJJJJLL();
                        SearchDynamicTools searchDynamicTools3 = SearchDynamicTools.LIZ;
                        SearchDynamicTools.LJIIL("DefaultBulletContainer.renderLynxSSRHydrate");
                        throw th2;
                    }
                }
                SearchDynamicTools.LJIIL("DefaultBulletContainer.renderLynxSSRHydrate");
            }
        }.run();
    }

    public void LJJZZIII() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "show");
        this.y.LJFF(jSONObject);
        LJJZZI("pageScroll", jSONObject);
    }

    public final void LJLIIIL() {
        if (this.o || !this.p || TextUtils.equals(this.n, "viewAppear")) {
            return;
        }
        LJJZZI("viewAppear", new JSONObject());
        this.n = "viewAppear";
    }

    public final void LJLIIL() {
        if (TextUtils.equals(this.n, "viewDisappear")) {
            return;
        }
        LJJZZI("viewDisappear", new JSONObject());
        this.n = "viewDisappear";
    }

    public final void LJLILLLLZI() {
        LynxView lynxView;
        if (this.j) {
            this.j = false;
            IKitViewService iKitViewService = this.q;
            View viewRealView = null;
            if (iKitViewService != null) {
                viewRealView = iKitViewService.realView();
            }
            if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null) {
                lynxView.startLynxRuntime();
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        EventBusWrapper.unregister(this);
        BulletContainerView bulletContainerView = this.a.getBulletContainerView();
        if (bulletContainerView != null) {
            bulletContainerView.release();
        }
        LJJLIL();
        this.y.onDestroy();
    }

    public final void onViewRecycled() {
        IKitViewService iKitViewService = this.q;
        if (iKitViewService != null) {
            iKitViewService.onHide();
        }
        this.s = true;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "recycled");
        LJJZZI("pageScroll", jSONObject);
    }

    public final int LJJIIJ() {
        NextLiveData<C883510YeY> nextLiveDataFl1;
        C883510YeY value;
        if (SearchMultiColumnOptV1.LIZ()) {
            if (!C0Y1F.LIZIZ(this.g)) {
                return 1;
            }
            return 2;
        }
        MultiColumnViewModel multiColumnViewModel = this.z;
        if (multiColumnViewModel != null && (nextLiveDataFl1 = multiColumnViewModel.fl1()) != null && (value = nextLiveDataFl1.getValue()) != null) {
            return value.LIZ;
        }
        return 2;
    }

    public boolean LJJIJL() {
        NextLiveData<C883510YeY> nextLiveDataFl1;
        C883510YeY value;
        SearchCardUiInfo searchCardUiInfo;
        if (SearchMultiColumnOptV1.LIZ()) {
            return C0Y1F.LIZIZ(this.g);
        }
        MultiColumnViewModel multiColumnViewModel = this.z;
        if (multiColumnViewModel != null && (nextLiveDataFl1 = multiColumnViewModel.fl1()) != null && (value = nextLiveDataFl1.getValue()) != null && value.LIZ == 2 && (searchCardUiInfo = this.g) != null) {
            Intrinsics.checkNotNull(searchCardUiInfo);
            if (searchCardUiInfo.isWaterfallLayout() != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJJLJ() {
        DynamicPatch.IBulletContainerWithData bulletContainerWithData;
        BulletContainerWithData bulletContainerWithData2;
        BulletContainerView bulletContainerView = this.a.getBulletContainerView();
        if (bulletContainerView != null) {
            DynamicPatch dynamicPatch = this.v;
            if (dynamicPatch != null) {
                bulletContainerWithData = dynamicPatch.getBulletContainerWithData();
            } else {
                bulletContainerWithData = null;
            }
            if ((bulletContainerWithData instanceof BulletContainerWithData) && (bulletContainerWithData2 = (BulletContainerWithData) bulletContainerWithData) != null) {
                bulletContainerWithData2.clearSubscriberWhenBind(bulletContainerView);
            }
            DynamicPatch dynamicPatch2 = this.v;
            if (dynamicPatch2 != null) {
                dynamicPatch2.setBulletContainerWithData(null);
            }
        }
        this.v = null;
    }

    private final void LJIJI() throws JSONException {
        Object params;
        if (this.c != null && this.q != null) {
            for (IEvent iEvent : this.x) {
                IKitViewService iKitViewService = this.q;
                if (iKitViewService != null) {
                    String name = iEvent.getName();
                    if (this.r) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("code", 1);
                        jSONObject.put("reactId", this.c);
                        jSONObject.put("data", iEvent.getParams());
                        params = jSONObject;
                    } else {
                        params = iEvent.getParams();
                    }
                    iKitViewService.sendEvent(name, params);
                }
            }
            ((ArrayList) this.x).clear();
        }
    }

    public final void LJIILL() {
        LynxView lynxView;
        String imprId;
        ItemMobParam itemMobParam;
        LogPbBean logPbBean;
        IKitViewService iKitViewService = this.q;
        View viewRealView = null;
        if (iKitViewService != null) {
            viewRealView = iKitViewService.realView();
        }
        if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null) {
            C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(this.b);
            LynxViewMonitor instance = LynxViewMonitor.Companion.getINSTANCE();
            LogPbBean logPbBean2 = this.u;
            if ((logPbBean2 == null || (imprId = logPbBean2.getImprId()) == null) && (c0yd0LIZIZ == null || (itemMobParam = c0yd0LIZIZ.LIZLLL) == null || (logPbBean = itemMobParam.LJIILL) == null || (imprId = logPbBean.getImprId()) == null)) {
                imprId = "";
            }
            instance.LIZ(lynxView, "log_id", imprId);
        }
    }

    public void LJLJI() {
        LynxView lynxView;
        if (!DynamicOptAB.LIZIZ && LJJIJIIJI() == ThreadStrategyForRendering.MULTI_THREADS && SearchTools.LJIIZILJ()) {
            SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
            SearchDynamicTools.LJIIJJI("DefaultBulletContainer.syncFlush");
            LJJJJJL();
            IKitViewService iKitViewService = this.q;
            View viewRealView = null;
            if (iKitViewService != null) {
                viewRealView = iKitViewService.realView();
            }
            if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null) {
                lynxView.syncFlush();
            }
            LJJJJJ();
            Lazy lazy = SearchTools.LIZ;
            if (SearchTools.LJIJ()) {
                TraceEvent.endSection(0L, "DefaultBulletContainer.syncFlush", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("sessionid", String.valueOf(this.b)), TuplesKt.to("schema", String.valueOf(this.e))));
            }
        }
    }

    public final C894810Ywm LJJ() {
        String queryParameter;
        String str;
        String str2;
        boolean z;
        Integer numValueOf;
        int i = this.b;
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(i);
        if (c0yd0LIZIZ == null) {
            return new C894810Ywm();
        }
        DynamicPatch dynamicPatch = c0yd0LIZIZ.LIZ;
        Integer numValueOf2 = null;
        if ((dynamicPatch instanceof SearchDynamicPatch) && dynamicPatch != null) {
            C894810Ywm c894810Ywm = new C894810Ywm();
            Uri uri = this.e;
            if (uri != null) {
                queryParameter = uri.getQueryParameter("channel");
            } else {
                queryParameter = null;
            }
            C1532150pre c1532150pre = C1532150pre.LJ;
            c1532150pre.getClass();
            Long latestChannelVersion = GeckoUtils.getLatestChannelVersion("offlineX", c1532150pre.LIZ(), queryParameter);
            ItemMobParam itemMobParam = c0yd0LIZIZ.LIZLLL;
            if (itemMobParam != null) {
                str = itemMobParam.LJIIL;
            } else {
                str = null;
            }
            c894810Ywm.LJIIJ(str);
            ItemMobParam itemMobParam2 = c0yd0LIZIZ.LIZLLL;
            if (itemMobParam2 != null) {
                str2 = itemMobParam2.LJFF;
            } else {
                str2 = null;
            }
            c894810Ywm.LJIIJJI(str2);
            c894810Ywm.LJIIIZ(dynamicPatch.getSchema());
            c894810Ywm.LJIIL(Integer.valueOf(i));
            c894810Ywm.LJII(this.d);
            c894810Ywm.LJFF(String.valueOf(latestChannelVersion));
            if (!this.C && !this.B) {
                z = false;
            } else {
                z = true;
            }
            c894810Ywm.LIZIZ(Boolean.valueOf(z));
            c894810Ywm.LJIIIIZZ(Boolean.valueOf(StringUtilsKt.isNonNullOrEmpty(this.E)));
            c894810Ywm.LIZJ(Boolean.valueOf(this.A));
            ItemMobParam itemMobParam3 = c0yd0LIZIZ.LIZLLL;
            if (itemMobParam3 != null) {
                numValueOf = Integer.valueOf(itemMobParam3.LJJIJLIJ);
            } else {
                numValueOf = null;
            }
            c894810Ywm.LJ(numValueOf);
            ItemMobParam itemMobParam4 = c0yd0LIZIZ.LIZLLL;
            if (itemMobParam4 != null) {
                numValueOf2 = Integer.valueOf(itemMobParam4.LJJIL);
            }
            c894810Ywm.LJI(numValueOf2);
            return c894810Ywm;
        }
        return new C894810Ywm();
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void setLynxClient(ILynxClientDelegate iLynxClientDelegate) {
        this.G = iLynxClientDelegate;
    }

    @Subscribe
    public final void onUpdateCollectStatusEvent(C892920Ytj event) {
        Intrinsics.checkNotNullParameter(event, "event");
        new JSONObject();
        throw null;
    }

    public int LJJIFFI(int i) {
        return C14HI.LIZIZ(this.a.getContext(), Integer.valueOf(SearchDensityTool.LIZ(i)), null);
    }

    public Pair<Integer, Integer> LJJIII(DynamicPatch dynamicPatch) {
        return new Pair<>(Integer.valueOf(LJJIJ()), Integer.valueOf(LJJIIZI()));
    }

    @Subscribe
    public final void onEvent(C786990UnG event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.s) {
            return;
        }
        LJJZZI(event.LIZ, event.LIZIZ);
    }

    public final LynxInitDataWrapper LJJIIJZLJL(LynxInitDataWrapper templateData) {
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        JSONObject jSONObjectLJJI = LJJI();
        Iterator<String> itKeys = jSONObjectLJJI.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            templateData.put(next, jSONObjectLJJI.get(next));
        }
        return templateData;
    }

    public final Map<String, Object> LJJIIZ(String str) {
        System.currentTimeMillis();
        Map<Object, Object> map = TemplateData.fromString(str).toMap();
        Intrinsics.checkNotNull(map, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
        Map<String, Object> mapAsMutableMap = TypeIntrinsics.asMutableMap(map);
        JSONObject jSONObjectLJJI = LJJI();
        Iterator<String> itKeys = jSONObjectLJJI.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            mapAsMutableMap.put(next, jSONObjectLJJI.get(next));
        }
        System.currentTimeMillis();
        return mapAsMutableMap;
    }

    public final void LJJLIIJ(ContextProviderFactory contextProviderFactory) throws JSONException {
        DynamicPatch dynamicPatch;
        String imprId;
        if (this.k && (dynamicPatch = this.v) != null && dynamicPatch.getIsSSR()) {
            LJJLIIIJ();
            byte[] bArrLIZ = C894930Ywy.LIZ(dynamicPatch.templateSource);
            LJJLIIIIJ();
            if (bArrLIZ != null) {
                JSONObject jSONObjectLJJI = LJJI();
                LogPbBean logPbBean = this.u;
                if (logPbBean != null) {
                    imprId = logPbBean.getImprId();
                } else {
                    imprId = null;
                }
                jSONObjectLJJI.put("impr_id", imprId);
                contextProviderFactory.registerHolder(C1527330pjs.class, new C1527330pjs(JsonExtKt.toMap(jSONObjectLJJI), bArrLIZ));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0Ywu] */
    public final void LJJZ(Integer num) {
        if (num != null) {
            if (num.intValue() == 1) {
                LJJLL();
                return;
            } else if (num.intValue() == 2) {
                final ?? r2 = new Runnable() { // from class: X.0Ywu
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
                        SearchDynamicTools.LJIIJ("PostHydrate");
                        final DefaultBulletContainer defaultBulletContainer = this.a;
                        TimonTransmit.android_view_View_post(defaultBulletContainer.a, new Runnable() { // from class: X.0Yx6
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                defaultBulletContainer.LJJLL();
                            }
                        });
                    }
                };
                InterruptibleDrawingViewHelper.LIZIZ(this.a, new Runnable() { // from class: X.0Ywt
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
                        SearchDynamicTools.LJIIJ("ViewCanDraw");
                        BulletWrapperView bulletWrapperView = this.a.a;
                        final Runnable runnable = r2;
                        OneShotPreDrawListener.add(bulletWrapperView, new Runnable() { // from class: X.0Yx7
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                runnable.run();
                            }
                        });
                    }
                });
                return;
            }
        }
        LJJLL();
    }

    public final void LJLIL(IKitViewService iKitViewService) {
        String sessionId;
        this.q = iKitViewService;
        String str = this.c;
        if (str != null) {
            SearchBulletDataCache.LIZ(str);
        }
        LJIILL();
        if (iKitViewService != null && (sessionId = iKitViewService.getSessionId()) != null) {
            DynamicPatch dynamicPatch = this.v;
            if (dynamicPatch != null && dynamicPatch.getIsSSR()) {
                Lazy lazy = SearchBulletDataCache.LIZ;
                DynamicPatch dynamicPatch2 = this.v;
                if (dynamicPatch2 != null) {
                    ((HashMap) SearchBulletDataCache.LIZ.getValue()).put(sessionId, dynamicPatch2);
                }
            }
            this.c = sessionId;
        }
    }

    @Subscribe
    public final void onEvent(C894860Ywr event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Lazy lazy = SearchTools.LIZ;
        if (SearchTools.LJIJ()) {
            Integer num = event.LIZJ;
            if (num != null) {
                if (num.intValue() != this.b) {
                    return;
                }
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(event.LIZ, event.LIZIZ);
            LJJZZI("search_performance", jSONObject);
        }
    }

    public void onViewDetachedFromWindow(View v) throws JSONException {
        Intrinsics.checkNotNullParameter(v, "v");
        if (!this.o) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "hide");
            SearchAdBulletDelegate searchAdBulletDelegate = this.y;
            searchAdBulletDelegate.getClass();
            if (Intrinsics.areEqual(C874790YDi.LIZ, searchAdBulletDelegate.LJ)) {
                C874790YDi.LIZ = "";
            }
            LJJZZI("pageScroll", jSONObject);
        }
        this.o = true;
    }

    public ContextProviderFactory LJIJJ(LynxInitDataWrapper templateData) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
        SearchDynamicTools.LJIIJJI("DefaultBulletContainer.createContextProviderFactory");
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        LJJIIJZLJL(templateData);
        contextProviderFactory.registerHolder(LynxInitDataWrapper.class, templateData);
        contextProviderFactory.registerHolder(InterfaceC893040Ytv.class, this);
        Integer num = this.d;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        contextProviderFactory.registerHolder(C892520Yt5.class, new C892520Yt5(iIntValue, this.b, this.f));
        contextProviderFactory.registerHolder(IBulletPerfClient.class, new IBulletPerfClient.Base() { // from class: X.0Ywx
            @Override // com.bytedance.ies.bullet.core.IBulletPerfClient.Base, com.bytedance.ies.bullet.core.IBulletPerfClient
            public final void onSetup(JSONObject engineMetrics, JSONObject bulletMetrics) {
                Intrinsics.checkNotNullParameter(engineMetrics, "engineMetrics");
                Intrinsics.checkNotNullParameter(bulletMetrics, "bulletMetrics");
                this.LIZ.LJJJJIZL(engineMetrics, bulletMetrics);
            }

            @Override // com.bytedance.ies.bullet.core.IBulletPerfClient.Base, com.bytedance.ies.bullet.core.IBulletPerfClient
            public final void onUpdate(JSONObject engineMetrics, JSONObject bulletMetrics, String str) {
                Intrinsics.checkNotNullParameter(engineMetrics, "engineMetrics");
                Intrinsics.checkNotNullParameter(bulletMetrics, "bulletMetrics");
                super.onUpdate(engineMetrics, bulletMetrics, str);
                this.LIZ.LJJLIIIJLLLLLLLZ();
            }
        });
        SearchDynamicTools.LJIIL("DefaultBulletContainer.createContextProviderFactory");
        return contextProviderFactory;
    }

    @Override // X.C0YHP, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        int iLJJIFFI;
        String schema;
        IKitViewService iKitViewService;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        int i = newConfig.screenWidthDp;
        if ((C899050Z8q.LIZ && !C860160Xhz.LIZ) || (iLJJIFFI = LJJIFFI(i)) <= 0) {
            return;
        }
        DynamicPatch dynamicPatch = this.v;
        if (dynamicPatch != null && (schema = dynamicPatch.getSchema()) != null && StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) "need_containerwidth_update", false, 2, (Object) null) && (iKitViewService = this.q) != null) {
            iKitViewService.updateData(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("containerWidth", Integer.valueOf(SearchDensityTool.LIZJ(iLJJIFFI)))));
        }
        LJLJJI(iLJJIFFI, DimensUtilKt.LIZIZ(Integer.valueOf(i)));
    }

    @Subscribe
    public final void onEvent(C892800YtX event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (TextUtils.equals(event.LIZ, this.c)) {
            ItemListChangeViewRefHolder.LIZ.LIZJ(this);
        }
        LJJJJ(event);
    }

    public DefaultBulletContainer(BulletWrapperView itemView) {
        MultiColumnViewModel multiColumnViewModel;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = itemView;
        this.b = -1;
        Lazy lazy = SearchTools.LIZ;
        this.h = SearchTools.LJIIIIZZ(itemView.getContext());
        this.o = true;
        this.p = true;
        this.f9406t = 2;
        this.x = new ArrayList();
        SearchAdBulletDelegate searchAdBulletDelegate = new SearchAdBulletDelegate();
        this.y = searchAdBulletDelegate;
        if (MixMultiColumnExperiment.LIZIZ && (itemView.getContext() instanceof FragmentActivity)) {
            Context context = itemView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            multiColumnViewModel = (MultiColumnViewModel) ViewModelProviders.of((FragmentActivity) context).get(MultiColumnViewModel.class);
        } else {
            multiColumnViewModel = null;
        }
        this.z = multiColumnViewModel;
        this.E = "";
        this.F = new ArrayList();
        SearchTool.LJIILJJIL(new Runnable() { // from class: X.0YOx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Lifecycle lifecycle;
                FragmentActivity fragmentActivity = this.a.h;
                if (fragmentActivity != null && (lifecycle = fragmentActivity.getLifecycle()) != null) {
                    lifecycle.addObserver(this.a);
                }
                C0YHO.d.LIZ(this.a);
            }
        });
        itemView.setLayoutCostInspect(this);
        itemView.addOnAttachStateChangeListener(this);
        EventBusWrapper.register(this);
        searchAdBulletDelegate.LIZ = new ALambdaS958S0100000_21(this, 14);
        this.G = new C894730Ywe(this);
    }

    @Subscribe
    public final void onEvent(C892810YtY event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(this.f, event.LIZ)) {
            LJJZZI("search_refresh_monitor", event.LIZIZ);
        }
    }

    public void onViewAttachedToWindow(View v) throws JSONException {
        String schema;
        String schema2;
        Intrinsics.checkNotNullParameter(v, "v");
        SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
        SearchDynamicTools.LJIIJJI("DefaultBulletContainer.onViewAttachedToWindow");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("log lifecycle onViewAttachedToWindow ");
        sb.append(this.d);
        sb.append(' ');
        DynamicPatch dynamicPatch = this.v;
        String imprId = null;
        if (dynamicPatch != null) {
            schema = dynamicPatch.getSchema();
        } else {
            schema = null;
        }
        sb.append(schema);
        StringBuilderCache.release(sb);
        if (this.o) {
            if (this.D) {
                ((ArrayList) this.F).add("show");
            } else {
                LJJZZIII();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("log show ");
                sb2.append(this.d);
                sb2.append(' ');
                sb2.append(this.b);
                sb2.append(' ');
                DynamicPatch dynamicPatch2 = this.v;
                if (dynamicPatch2 != null) {
                    schema2 = dynamicPatch2.getSchema();
                } else {
                    schema2 = null;
                }
                sb2.append(schema2);
                sb2.append(' ');
                LogPbBean logPbBean = this.u;
                if (logPbBean != null) {
                    imprId = logPbBean.getImprId();
                }
                sb2.append(imprId);
                StringBuilderCache.release(sb2);
            }
        }
        this.o = false;
        if (this.k && this.l) {
            this.l = false;
            LJJLIIIJJIZ();
        }
        SearchDynamicTools.LJIIL("DefaultBulletContainer.onViewAttachedToWindow");
    }

    @Override // X.InterfaceC1170040gRb
    public void sendEvent(String str, Object obj) {
    }

    @Override // X.InterfaceC893040Ytv
    public JSONObject LJJII(Class<?> cls, JSONObject jSONObject) {
        C892770YtU.LIZ(cls, jSONObject);
        return null;
    }

    public void LIZIZ(Aweme aweme, String enterFrom) throws JSONException {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        LJLI(aweme, null);
        ItemListChangeViewRefHolder.LIZ.LIZLLL(this);
        LJJJJI(aweme, enterFrom);
    }

    public final void LJJZZI(final String name, final JSONObject params) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        ((ArrayList) this.x).add(new IEvent(name, params) { // from class: X.0YxB
            public final String LIZ;
            public final JSONObject LIZIZ;

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final String getName() {
                return this.LIZ;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final Object getParams() {
                return this.LIZIZ;
            }

            {
                this.LIZ = name;
                this.LIZIZ = params;
            }
        });
        LJIJI();
    }

    public final void LJL(String tabType, boolean z) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("tabType", tabType);
        if (z) {
            str = "show";
        } else {
            str = "hide";
        }
        jSONObject.put("type", str);
        LJJZZI("tabChange", jSONObject);
    }

    public void LJLJJI(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
        if (layoutParams != null && this.a.getNeedMatchWidth()) {
            layoutParams.width = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, layoutParams);
        }
    }

    public final void LJLI(Aweme aweme, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        IKitViewService iKitViewService = this.q;
        if (iKitViewService != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("scroll_aweme_id", aweme.getAid());
            jSONObject.put("cid", aweme.getChallengeId());
            if (str != null && str.length() != 0) {
                jSONObject.put("close_from", str);
            }
            iKitViewService.sendEvent("updateVideoCloseState", jSONObject);
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
        View viewRealView;
        LynxView lynxView;
        LynxContext lynxContext;
        Intrinsics.checkNotNullParameter(uri, "uri");
        LJLIL(iKitViewService);
        IKitViewService iKitViewService2 = this.q;
        final IServiceToken context = null;
        if (iKitViewService2 != null) {
            viewRealView = iKitViewService2.realView();
        } else {
            viewRealView = null;
        }
        if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null && (lynxContext = lynxView.getLynxContext()) != null && lynxContext.getAsyncImageInterceptor() == null) {
            IKitViewService iKitViewService3 = this.q;
            if (iKitViewService3 != null) {
                context = iKitViewService3.getContext();
            }
            lynxContext.setAsyncImageInterceptor(new ImageInterceptor(context) { // from class: X.0pmH
                public final IServiceToken a;
                public final DefaultLynxViewClient b;

                @Override // com.lynx.tasm.behavior.ImageInterceptor
                public final String shouldRedirectImageUrl(String str) {
                    System.currentTimeMillis();
                    return this.b.shouldRedirectImageUrl(str);
                }

                {
                    this.a = context;
                    this.b = new DefaultLynxViewClient(new ArrayList(), context);
                }

                @Override // com.lynx.tasm.behavior.ImageInterceptor
                public final void loadImage(Context context2, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler handler) {
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(handler, "handler");
                    this.b.loadImage(context2, str, str2, f, f2, transformer, handler);
                }
            });
        }
        LJJJLIIL();
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) throws JSONException {
        View viewRealView;
        Intrinsics.checkNotNullParameter(uri, "uri");
        DynamicPatch dynamicPatch = this.v;
        if (dynamicPatch != null) {
            KitType kitType = null;
            if (iKitViewService != null) {
                viewRealView = iKitViewService.realView();
            } else {
                viewRealView = null;
            }
            if (viewRealView instanceof WebView) {
                this.r = true;
                JSONObject jSONObjectLJJI = LJJI();
                jSONObjectLJJI.put("data", dynamicPatch.getRawData());
                LJJZZI("postLynxCardData", jSONObjectLJJI);
            } else {
                if (iKitViewService != null) {
                    kitType = iKitViewService.getKitType();
                }
                if (kitType == KitType.LYNX) {
                    this.r = false;
                }
            }
        }
        LJIJI();
        this.y.loadSuccess();
        LJIILJJIL();
        SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
        SearchDynamicTools.LJIIZILJ(this.e);
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadFail(Uri uri, Throwable e) {
        View viewRealView;
        LynxView lynxView;
        String cardTypeName;
        String queryParameter;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        Lazy lazy = SearchTool.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynx load error! position=");
        sb.append(this.d);
        sb.append('\n');
        sb.append(e.getMessage());
        SearchTool.LJIILL(StringBuilderCache.release(sb));
        IKitViewService iKitViewService = this.q;
        String queryParameter2 = null;
        if (iKitViewService != null) {
            viewRealView = iKitViewService.realView();
        } else {
            viewRealView = null;
        }
        if (viewRealView instanceof LynxView) {
            lynxView = (LynxView) viewRealView;
        } else {
            lynxView = null;
        }
        C894820Ywn c894820Ywn = new C894820Ywn();
        c894820Ywn.LIZIZ("card");
        DynamicPatch dynamicPatch = this.v;
        String str = "";
        if (dynamicPatch == null || (cardTypeName = dynamicPatch.getCardTypeName()) == null) {
            cardTypeName = "";
        }
        c894820Ywn.LJ(cardTypeName);
        c894820Ywn.LJFF("lynx card load fail");
        String message = e.getMessage();
        if (message != null) {
            str = message;
        }
        c894820Ywn.LIZLLL(str);
        c894820Ywn.LIZJ(-1);
        c894820Ywn.LJI(Integer.valueOf(this.k ? 1 : 0));
        StringBuilder sb2 = StringBuilderCache.get();
        Uri uri2 = this.e;
        if (uri2 != null) {
            queryParameter = uri2.getQueryParameter("channel");
        } else {
            queryParameter = null;
        }
        sb2.append(queryParameter);
        sb2.append('/');
        Uri uri3 = this.e;
        if (uri3 != null) {
            queryParameter2 = uri3.getQueryParameter("bundle");
        }
        sb2.append(queryParameter2);
        c894820Ywn.LJII(StringBuilderCache.release(sb2));
        C2291071EfG.LIZJ(lynxView, c894820Ywn, LJJ());
        this.a.LIZLLL();
        this.y.LIZ(e);
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
        double height;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
        String scheme = uri.getScheme();
        if (scheme != null) {
            if (Intrinsics.areEqual(scheme, "https") || Intrinsics.areEqual(scheme, "http")) {
                ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
                DynamicPatch dynamicPatch = this.v;
                double width = 0.0d;
                if (dynamicPatch != null) {
                    height = dynamicPatch.getHeight();
                } else {
                    height = 0.0d;
                }
                layoutParams.height = UnitUtils.dp2px(height);
                ViewGroup.LayoutParams layoutParams2 = this.a.getLayoutParams();
                DynamicPatch dynamicPatch2 = this.v;
                if (dynamicPatch2 != null) {
                    width = dynamicPatch2.getWidth();
                }
                layoutParams2.width = UnitUtils.dp2px(width);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0223 A[Catch: Exception -> 0x052a, TryCatch #3 {Exception -> 0x052a, blocks: (B:74:0x0161, B:75:0x016d, B:77:0x0171, B:78:0x0175, B:80:0x017d, B:87:0x01c1, B:88:0x01d3, B:90:0x01d9, B:92:0x01e3, B:94:0x01e9, B:96:0x01f5, B:98:0x0200, B:100:0x0208, B:102:0x020c, B:103:0x020f, B:109:0x0223, B:104:0x0212, B:106:0x021e, B:112:0x0234), top: B:273:0x0161 }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02ff A[Catch: Exception -> 0x0526, TryCatch #5 {Exception -> 0x0526, blocks: (B:119:0x02cd, B:122:0x02e5, B:221:0x0488, B:223:0x049f, B:224:0x04a5, B:226:0x04aa, B:227:0x04b7, B:229:0x04bd, B:230:0x04c0, B:235:0x04cf, B:237:0x04e1, B:238:0x04e9, B:240:0x04f5, B:241:0x04fb, B:243:0x0505, B:244:0x050b, B:125:0x02eb, B:127:0x02f1, B:129:0x02ff, B:130:0x0303, B:132:0x030e, B:136:0x031d, B:138:0x0324, B:139:0x032b, B:143:0x0335, B:145:0x033c, B:147:0x0342, B:149:0x0359, B:150:0x035d, B:152:0x0363, B:156:0x0376, B:158:0x037d, B:159:0x038c, B:160:0x0397, B:162:0x039d, B:164:0x03a8, B:166:0x03b4, B:167:0x03c2, B:177:0x03d8, B:179:0x03ea, B:180:0x03ed, B:182:0x03f1, B:183:0x03f5, B:185:0x03f9, B:190:0x0403, B:191:0x0407, B:193:0x040b, B:195:0x040f, B:196:0x0414, B:207:0x0469, B:209:0x046d, B:211:0x0472, B:234:0x04cc, B:214:0x0478, B:216:0x047e, B:217:0x0481, B:231:0x04c4, B:233:0x04c9, B:203:0x044c, B:205:0x045c, B:206:0x045f, B:197:0x0419, B:199:0x0429, B:200:0x042c, B:201:0x0437, B:202:0x0441), top: B:277:0x02cd }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x030e A[Catch: Exception -> 0x0526, TRY_LEAVE, TryCatch #5 {Exception -> 0x0526, blocks: (B:119:0x02cd, B:122:0x02e5, B:221:0x0488, B:223:0x049f, B:224:0x04a5, B:226:0x04aa, B:227:0x04b7, B:229:0x04bd, B:230:0x04c0, B:235:0x04cf, B:237:0x04e1, B:238:0x04e9, B:240:0x04f5, B:241:0x04fb, B:243:0x0505, B:244:0x050b, B:125:0x02eb, B:127:0x02f1, B:129:0x02ff, B:130:0x0303, B:132:0x030e, B:136:0x031d, B:138:0x0324, B:139:0x032b, B:143:0x0335, B:145:0x033c, B:147:0x0342, B:149:0x0359, B:150:0x035d, B:152:0x0363, B:156:0x0376, B:158:0x037d, B:159:0x038c, B:160:0x0397, B:162:0x039d, B:164:0x03a8, B:166:0x03b4, B:167:0x03c2, B:177:0x03d8, B:179:0x03ea, B:180:0x03ed, B:182:0x03f1, B:183:0x03f5, B:185:0x03f9, B:190:0x0403, B:191:0x0407, B:193:0x040b, B:195:0x040f, B:196:0x0414, B:207:0x0469, B:209:0x046d, B:211:0x0472, B:234:0x04cc, B:214:0x0478, B:216:0x047e, B:217:0x0481, B:231:0x04c4, B:233:0x04c9, B:203:0x044c, B:205:0x045c, B:206:0x045f, B:197:0x0419, B:199:0x0429, B:200:0x042c, B:201:0x0437, B:202:0x0441), top: B:277:0x02cd }] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x039d A[Catch: Exception -> 0x0526, TryCatch #5 {Exception -> 0x0526, blocks: (B:119:0x02cd, B:122:0x02e5, B:221:0x0488, B:223:0x049f, B:224:0x04a5, B:226:0x04aa, B:227:0x04b7, B:229:0x04bd, B:230:0x04c0, B:235:0x04cf, B:237:0x04e1, B:238:0x04e9, B:240:0x04f5, B:241:0x04fb, B:243:0x0505, B:244:0x050b, B:125:0x02eb, B:127:0x02f1, B:129:0x02ff, B:130:0x0303, B:132:0x030e, B:136:0x031d, B:138:0x0324, B:139:0x032b, B:143:0x0335, B:145:0x033c, B:147:0x0342, B:149:0x0359, B:150:0x035d, B:152:0x0363, B:156:0x0376, B:158:0x037d, B:159:0x038c, B:160:0x0397, B:162:0x039d, B:164:0x03a8, B:166:0x03b4, B:167:0x03c2, B:177:0x03d8, B:179:0x03ea, B:180:0x03ed, B:182:0x03f1, B:183:0x03f5, B:185:0x03f9, B:190:0x0403, B:191:0x0407, B:193:0x040b, B:195:0x040f, B:196:0x0414, B:207:0x0469, B:209:0x046d, B:211:0x0472, B:234:0x04cc, B:214:0x0478, B:216:0x047e, B:217:0x0481, B:231:0x04c4, B:233:0x04c9, B:203:0x044c, B:205:0x045c, B:206:0x045f, B:197:0x0419, B:199:0x0429, B:200:0x042c, B:201:0x0437, B:202:0x0441), top: B:277:0x02cd }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03b4 A[Catch: Exception -> 0x0526, TryCatch #5 {Exception -> 0x0526, blocks: (B:119:0x02cd, B:122:0x02e5, B:221:0x0488, B:223:0x049f, B:224:0x04a5, B:226:0x04aa, B:227:0x04b7, B:229:0x04bd, B:230:0x04c0, B:235:0x04cf, B:237:0x04e1, B:238:0x04e9, B:240:0x04f5, B:241:0x04fb, B:243:0x0505, B:244:0x050b, B:125:0x02eb, B:127:0x02f1, B:129:0x02ff, B:130:0x0303, B:132:0x030e, B:136:0x031d, B:138:0x0324, B:139:0x032b, B:143:0x0335, B:145:0x033c, B:147:0x0342, B:149:0x0359, B:150:0x035d, B:152:0x0363, B:156:0x0376, B:158:0x037d, B:159:0x038c, B:160:0x0397, B:162:0x039d, B:164:0x03a8, B:166:0x03b4, B:167:0x03c2, B:177:0x03d8, B:179:0x03ea, B:180:0x03ed, B:182:0x03f1, B:183:0x03f5, B:185:0x03f9, B:190:0x0403, B:191:0x0407, B:193:0x040b, B:195:0x040f, B:196:0x0414, B:207:0x0469, B:209:0x046d, B:211:0x0472, B:234:0x04cc, B:214:0x0478, B:216:0x047e, B:217:0x0481, B:231:0x04c4, B:233:0x04c9, B:203:0x044c, B:205:0x045c, B:206:0x045f, B:197:0x0419, B:199:0x0429, B:200:0x042c, B:201:0x0437, B:202:0x0441), top: B:277:0x02cd }] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0441 A[Catch: Exception -> 0x0526, TryCatch #5 {Exception -> 0x0526, blocks: (B:119:0x02cd, B:122:0x02e5, B:221:0x0488, B:223:0x049f, B:224:0x04a5, B:226:0x04aa, B:227:0x04b7, B:229:0x04bd, B:230:0x04c0, B:235:0x04cf, B:237:0x04e1, B:238:0x04e9, B:240:0x04f5, B:241:0x04fb, B:243:0x0505, B:244:0x050b, B:125:0x02eb, B:127:0x02f1, B:129:0x02ff, B:130:0x0303, B:132:0x030e, B:136:0x031d, B:138:0x0324, B:139:0x032b, B:143:0x0335, B:145:0x033c, B:147:0x0342, B:149:0x0359, B:150:0x035d, B:152:0x0363, B:156:0x0376, B:158:0x037d, B:159:0x038c, B:160:0x0397, B:162:0x039d, B:164:0x03a8, B:166:0x03b4, B:167:0x03c2, B:177:0x03d8, B:179:0x03ea, B:180:0x03ed, B:182:0x03f1, B:183:0x03f5, B:185:0x03f9, B:190:0x0403, B:191:0x0407, B:193:0x040b, B:195:0x040f, B:196:0x0414, B:207:0x0469, B:209:0x046d, B:211:0x0472, B:234:0x04cc, B:214:0x0478, B:216:0x047e, B:217:0x0481, B:231:0x04c4, B:233:0x04c9, B:203:0x044c, B:205:0x045c, B:206:0x045f, B:197:0x0419, B:199:0x0429, B:200:0x042c, B:201:0x0437, B:202:0x0441), top: B:277:0x02cd }] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x046d A[Catch: Exception -> 0x0526, TryCatch #5 {Exception -> 0x0526, blocks: (B:119:0x02cd, B:122:0x02e5, B:221:0x0488, B:223:0x049f, B:224:0x04a5, B:226:0x04aa, B:227:0x04b7, B:229:0x04bd, B:230:0x04c0, B:235:0x04cf, B:237:0x04e1, B:238:0x04e9, B:240:0x04f5, B:241:0x04fb, B:243:0x0505, B:244:0x050b, B:125:0x02eb, B:127:0x02f1, B:129:0x02ff, B:130:0x0303, B:132:0x030e, B:136:0x031d, B:138:0x0324, B:139:0x032b, B:143:0x0335, B:145:0x033c, B:147:0x0342, B:149:0x0359, B:150:0x035d, B:152:0x0363, B:156:0x0376, B:158:0x037d, B:159:0x038c, B:160:0x0397, B:162:0x039d, B:164:0x03a8, B:166:0x03b4, B:167:0x03c2, B:177:0x03d8, B:179:0x03ea, B:180:0x03ed, B:182:0x03f1, B:183:0x03f5, B:185:0x03f9, B:190:0x0403, B:191:0x0407, B:193:0x040b, B:195:0x040f, B:196:0x0414, B:207:0x0469, B:209:0x046d, B:211:0x0472, B:234:0x04cc, B:214:0x0478, B:216:0x047e, B:217:0x0481, B:231:0x04c4, B:233:0x04c9, B:203:0x044c, B:205:0x045c, B:206:0x045f, B:197:0x0419, B:199:0x0429, B:200:0x042c, B:201:0x0437, B:202:0x0441), top: B:277:0x02cd }] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0472 A[Catch: Exception -> 0x0526, TryCatch #5 {Exception -> 0x0526, blocks: (B:119:0x02cd, B:122:0x02e5, B:221:0x0488, B:223:0x049f, B:224:0x04a5, B:226:0x04aa, B:227:0x04b7, B:229:0x04bd, B:230:0x04c0, B:235:0x04cf, B:237:0x04e1, B:238:0x04e9, B:240:0x04f5, B:241:0x04fb, B:243:0x0505, B:244:0x050b, B:125:0x02eb, B:127:0x02f1, B:129:0x02ff, B:130:0x0303, B:132:0x030e, B:136:0x031d, B:138:0x0324, B:139:0x032b, B:143:0x0335, B:145:0x033c, B:147:0x0342, B:149:0x0359, B:150:0x035d, B:152:0x0363, B:156:0x0376, B:158:0x037d, B:159:0x038c, B:160:0x0397, B:162:0x039d, B:164:0x03a8, B:166:0x03b4, B:167:0x03c2, B:177:0x03d8, B:179:0x03ea, B:180:0x03ed, B:182:0x03f1, B:183:0x03f5, B:185:0x03f9, B:190:0x0403, B:191:0x0407, B:193:0x040b, B:195:0x040f, B:196:0x0414, B:207:0x0469, B:209:0x046d, B:211:0x0472, B:234:0x04cc, B:214:0x0478, B:216:0x047e, B:217:0x0481, B:231:0x04c4, B:233:0x04c9, B:203:0x044c, B:205:0x045c, B:206:0x045f, B:197:0x0419, B:199:0x0429, B:200:0x042c, B:201:0x0437, B:202:0x0441), top: B:277:0x02cd }] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0478 A[Catch: Exception -> 0x0526, TryCatch #5 {Exception -> 0x0526, blocks: (B:119:0x02cd, B:122:0x02e5, B:221:0x0488, B:223:0x049f, B:224:0x04a5, B:226:0x04aa, B:227:0x04b7, B:229:0x04bd, B:230:0x04c0, B:235:0x04cf, B:237:0x04e1, B:238:0x04e9, B:240:0x04f5, B:241:0x04fb, B:243:0x0505, B:244:0x050b, B:125:0x02eb, B:127:0x02f1, B:129:0x02ff, B:130:0x0303, B:132:0x030e, B:136:0x031d, B:138:0x0324, B:139:0x032b, B:143:0x0335, B:145:0x033c, B:147:0x0342, B:149:0x0359, B:150:0x035d, B:152:0x0363, B:156:0x0376, B:158:0x037d, B:159:0x038c, B:160:0x0397, B:162:0x039d, B:164:0x03a8, B:166:0x03b4, B:167:0x03c2, B:177:0x03d8, B:179:0x03ea, B:180:0x03ed, B:182:0x03f1, B:183:0x03f5, B:185:0x03f9, B:190:0x0403, B:191:0x0407, B:193:0x040b, B:195:0x040f, B:196:0x0414, B:207:0x0469, B:209:0x046d, B:211:0x0472, B:234:0x04cc, B:214:0x0478, B:216:0x047e, B:217:0x0481, B:231:0x04c4, B:233:0x04c9, B:203:0x044c, B:205:0x045c, B:206:0x045f, B:197:0x0419, B:199:0x0429, B:200:0x042c, B:201:0x0437, B:202:0x0441), top: B:277:0x02cd }] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x047e A[Catch: Exception -> 0x0526, TryCatch #5 {Exception -> 0x0526, blocks: (B:119:0x02cd, B:122:0x02e5, B:221:0x0488, B:223:0x049f, B:224:0x04a5, B:226:0x04aa, B:227:0x04b7, B:229:0x04bd, B:230:0x04c0, B:235:0x04cf, B:237:0x04e1, B:238:0x04e9, B:240:0x04f5, B:241:0x04fb, B:243:0x0505, B:244:0x050b, B:125:0x02eb, B:127:0x02f1, B:129:0x02ff, B:130:0x0303, B:132:0x030e, B:136:0x031d, B:138:0x0324, B:139:0x032b, B:143:0x0335, B:145:0x033c, B:147:0x0342, B:149:0x0359, B:150:0x035d, B:152:0x0363, B:156:0x0376, B:158:0x037d, B:159:0x038c, B:160:0x0397, B:162:0x039d, B:164:0x03a8, B:166:0x03b4, B:167:0x03c2, B:177:0x03d8, B:179:0x03ea, B:180:0x03ed, B:182:0x03f1, B:183:0x03f5, B:185:0x03f9, B:190:0x0403, B:191:0x0407, B:193:0x040b, B:195:0x040f, B:196:0x0414, B:207:0x0469, B:209:0x046d, B:211:0x0472, B:234:0x04cc, B:214:0x0478, B:216:0x047e, B:217:0x0481, B:231:0x04c4, B:233:0x04c9, B:203:0x044c, B:205:0x045c, B:206:0x045f, B:197:0x0419, B:199:0x0429, B:200:0x042c, B:201:0x0437, B:202:0x0441), top: B:277:0x02cd }] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x04c9 A[Catch: Exception -> 0x0526, TryCatch #5 {Exception -> 0x0526, blocks: (B:119:0x02cd, B:122:0x02e5, B:221:0x0488, B:223:0x049f, B:224:0x04a5, B:226:0x04aa, B:227:0x04b7, B:229:0x04bd, B:230:0x04c0, B:235:0x04cf, B:237:0x04e1, B:238:0x04e9, B:240:0x04f5, B:241:0x04fb, B:243:0x0505, B:244:0x050b, B:125:0x02eb, B:127:0x02f1, B:129:0x02ff, B:130:0x0303, B:132:0x030e, B:136:0x031d, B:138:0x0324, B:139:0x032b, B:143:0x0335, B:145:0x033c, B:147:0x0342, B:149:0x0359, B:150:0x035d, B:152:0x0363, B:156:0x0376, B:158:0x037d, B:159:0x038c, B:160:0x0397, B:162:0x039d, B:164:0x03a8, B:166:0x03b4, B:167:0x03c2, B:177:0x03d8, B:179:0x03ea, B:180:0x03ed, B:182:0x03f1, B:183:0x03f5, B:185:0x03f9, B:190:0x0403, B:191:0x0407, B:193:0x040b, B:195:0x040f, B:196:0x0414, B:207:0x0469, B:209:0x046d, B:211:0x0472, B:234:0x04cc, B:214:0x0478, B:216:0x047e, B:217:0x0481, B:231:0x04c4, B:233:0x04c9, B:203:0x044c, B:205:0x045c, B:206:0x045f, B:197:0x0419, B:199:0x0429, B:200:0x042c, B:201:0x0437, B:202:0x0441), top: B:277:0x02cd }] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x04e1 A[Catch: Exception -> 0x0526, TryCatch #5 {Exception -> 0x0526, blocks: (B:119:0x02cd, B:122:0x02e5, B:221:0x0488, B:223:0x049f, B:224:0x04a5, B:226:0x04aa, B:227:0x04b7, B:229:0x04bd, B:230:0x04c0, B:235:0x04cf, B:237:0x04e1, B:238:0x04e9, B:240:0x04f5, B:241:0x04fb, B:243:0x0505, B:244:0x050b, B:125:0x02eb, B:127:0x02f1, B:129:0x02ff, B:130:0x0303, B:132:0x030e, B:136:0x031d, B:138:0x0324, B:139:0x032b, B:143:0x0335, B:145:0x033c, B:147:0x0342, B:149:0x0359, B:150:0x035d, B:152:0x0363, B:156:0x0376, B:158:0x037d, B:159:0x038c, B:160:0x0397, B:162:0x039d, B:164:0x03a8, B:166:0x03b4, B:167:0x03c2, B:177:0x03d8, B:179:0x03ea, B:180:0x03ed, B:182:0x03f1, B:183:0x03f5, B:185:0x03f9, B:190:0x0403, B:191:0x0407, B:193:0x040b, B:195:0x040f, B:196:0x0414, B:207:0x0469, B:209:0x046d, B:211:0x0472, B:234:0x04cc, B:214:0x0478, B:216:0x047e, B:217:0x0481, B:231:0x04c4, B:233:0x04c9, B:203:0x044c, B:205:0x045c, B:206:0x045f, B:197:0x0419, B:199:0x0429, B:200:0x042c, B:201:0x0437, B:202:0x0441), top: B:277:0x02cd }] */
    /* JADX WARN: Removed duplicated region for block: B:240:0x04f5 A[Catch: Exception -> 0x0526, TryCatch #5 {Exception -> 0x0526, blocks: (B:119:0x02cd, B:122:0x02e5, B:221:0x0488, B:223:0x049f, B:224:0x04a5, B:226:0x04aa, B:227:0x04b7, B:229:0x04bd, B:230:0x04c0, B:235:0x04cf, B:237:0x04e1, B:238:0x04e9, B:240:0x04f5, B:241:0x04fb, B:243:0x0505, B:244:0x050b, B:125:0x02eb, B:127:0x02f1, B:129:0x02ff, B:130:0x0303, B:132:0x030e, B:136:0x031d, B:138:0x0324, B:139:0x032b, B:143:0x0335, B:145:0x033c, B:147:0x0342, B:149:0x0359, B:150:0x035d, B:152:0x0363, B:156:0x0376, B:158:0x037d, B:159:0x038c, B:160:0x0397, B:162:0x039d, B:164:0x03a8, B:166:0x03b4, B:167:0x03c2, B:177:0x03d8, B:179:0x03ea, B:180:0x03ed, B:182:0x03f1, B:183:0x03f5, B:185:0x03f9, B:190:0x0403, B:191:0x0407, B:193:0x040b, B:195:0x040f, B:196:0x0414, B:207:0x0469, B:209:0x046d, B:211:0x0472, B:234:0x04cc, B:214:0x0478, B:216:0x047e, B:217:0x0481, B:231:0x04c4, B:233:0x04c9, B:203:0x044c, B:205:0x045c, B:206:0x045f, B:197:0x0419, B:199:0x0429, B:200:0x042c, B:201:0x0437, B:202:0x0441), top: B:277:0x02cd }] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0505 A[Catch: Exception -> 0x0526, TryCatch #5 {Exception -> 0x0526, blocks: (B:119:0x02cd, B:122:0x02e5, B:221:0x0488, B:223:0x049f, B:224:0x04a5, B:226:0x04aa, B:227:0x04b7, B:229:0x04bd, B:230:0x04c0, B:235:0x04cf, B:237:0x04e1, B:238:0x04e9, B:240:0x04f5, B:241:0x04fb, B:243:0x0505, B:244:0x050b, B:125:0x02eb, B:127:0x02f1, B:129:0x02ff, B:130:0x0303, B:132:0x030e, B:136:0x031d, B:138:0x0324, B:139:0x032b, B:143:0x0335, B:145:0x033c, B:147:0x0342, B:149:0x0359, B:150:0x035d, B:152:0x0363, B:156:0x0376, B:158:0x037d, B:159:0x038c, B:160:0x0397, B:162:0x039d, B:164:0x03a8, B:166:0x03b4, B:167:0x03c2, B:177:0x03d8, B:179:0x03ea, B:180:0x03ed, B:182:0x03f1, B:183:0x03f5, B:185:0x03f9, B:190:0x0403, B:191:0x0407, B:193:0x040b, B:195:0x040f, B:196:0x0414, B:207:0x0469, B:209:0x046d, B:211:0x0472, B:234:0x04cc, B:214:0x0478, B:216:0x047e, B:217:0x0481, B:231:0x04c4, B:233:0x04c9, B:203:0x044c, B:205:0x045c, B:206:0x045f, B:197:0x0419, B:199:0x0429, B:200:0x042c, B:201:0x0437, B:202:0x0441), top: B:277:0x02cd }] */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0520  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0522  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0553  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:282:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0200 A[Catch: Exception -> 0x052a, TryCatch #3 {Exception -> 0x052a, blocks: (B:74:0x0161, B:75:0x016d, B:77:0x0171, B:78:0x0175, B:80:0x017d, B:87:0x01c1, B:88:0x01d3, B:90:0x01d9, B:92:0x01e3, B:94:0x01e9, B:96:0x01f5, B:98:0x0200, B:100:0x0208, B:102:0x020c, B:103:0x020f, B:109:0x0223, B:104:0x0212, B:106:0x021e, B:112:0x0234), top: B:273:0x0161 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJLIJ(com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch r31, boolean r32, int r33, X.C890080Yp9 r34) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1452
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer.LJJIJLIJ(com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch, boolean, int, X.0Yp9):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0216  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean LJIILLIIL(com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch r10, java.lang.Integer r11, com.ss.android.ugc.aweme.feed.model.LogPbBean r12, boolean r13, int r14, X.C890080Yp9 r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 568
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer.LJIILLIIL(com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch, java.lang.Integer, com.ss.android.ugc.aweme.feed.model.LogPbBean, boolean, int, X.0Yp9):boolean");
    }
}

package com.ss.android.ugc.aweme.playlet.uimodule.presenter;

import X.C03AB;
import X.C03E8;
import X.C857520Xdj;
import Y.ATListenerS639S0100000_33;
import android.animation.AnimatorSet;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesViewModel;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.xml.transform.Transformer;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS209S1100000_33;
import kotlin.jvm.internal.ALambdaS276S0300000_1;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class PlayletInnerStickyBottomPresenter extends DetailFeedQPresenter<FeedParam> implements IAnnieXLifeCycle, JsEventSubscriber {
    public boolean a;
    public SeriesViewModel b;
    public View c;
    public FrameLayout d;
    public FrameLayout e;
    public AnnieXLynxView f;
    public Uri g;
    public AnnieXLynxModel h;
    public Aweme i;
    public final ConcurrentHashSet<String> j;
    public final ConcurrentHashMap<String, Object> k;
    public final HashSet<String> l;

    /* renamed from: m, reason: collision with root package name */
    public AnimatorSet f11654m;
    public AnimatorSet n;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        MutableLiveData<Object> mutableLiveData;
        ALog.i("PlayletInnerStickyBottomPresenter", "onUnBind");
        W("onUnBind");
        SeriesViewModel seriesViewModel = this.b;
        if (seriesViewModel != null && (mutableLiveData = seriesViewModel.y2) != null) {
            mutableLiveData.setValue(null);
        }
        EventCenter.unregisterJsEventSubscriber("marketingContainerAction", this);
    }

    public final int[] T() {
        if (!((Boolean) PlayletStickyBottomAnimationSetting.LIZJ.getValue()).booleanValue()) {
            return null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.tnt);
        FrameLayout frameLayout = this.e;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null || frameLayout == null) {
            return null;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iArr);
        int width = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth();
        int height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
        int i = iArr[0] + (width / 2);
        int i2 = iArr[1] + (height / 2);
        int iLIZ = DuxUnitExtensionKt.LIZ(Integer.valueOf(i));
        int iLIZ2 = DuxUnitExtensionKt.LIZ(Integer.valueOf(i2));
        int[] iArr2 = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(frameLayout, iArr2);
        int iLIZ3 = iLIZ - DuxUnitExtensionKt.LIZ(Integer.valueOf(iArr2[0]));
        int iLIZ4 = iLIZ2 - DuxUnitExtensionKt.LIZ(Integer.valueOf(iArr2[1]));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCouponIconPosition, transX: ");
        sb.append(iLIZ3);
        sb.append("dp, transY: ");
        sb.append(iLIZ4);
        sb.append("dp");
        ALog.i("PlayletInnerStickyBottomPresenter", StringBuilderCache.release(sb));
        return new int[]{iLIZ3, iLIZ4};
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletInnerStickyBottomPresenter(IDetailFeedContext<FeedParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.a = true;
        Uri uri = Uri.parse("");
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        this.g = uri;
        this.j = new ConcurrentHashSet<>();
        this.k = new ConcurrentHashMap<>();
        this.l = new HashSet<>();
        this.f11654m = new AnimatorSet();
        this.n = new AnimatorSet();
    }

    public final void X(boolean z) {
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.tnt);
        if (!((Boolean) PlayletStickyBottomAnimationSetting.LIZJ.getValue()).booleanValue()) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
        } else {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                return;
            }
            if (z) {
                i = 0;
            } else {
                i = 4;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        }
    }

    public final void W(String str) {
        String strLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reset, aweme: ");
        Aweme aweme = this.i;
        if (aweme == null || (strLIZ = C03AB.LIZ(aweme)) == null) {
            strLIZ = "null";
        }
        sb.append(strLIZ);
        sb.append(", sourceTag: ");
        sb.append(str);
        ALog.i("PlayletInnerStickyBottomPresenter", StringBuilderCache.release(sb));
        this.i = null;
        FrameLayout frameLayout = this.e;
        if (frameLayout != null) {
            frameLayout.setVisibility(4);
        }
        FrameLayout frameLayout2 = this.e;
        if (frameLayout2 != null) {
            frameLayout2.setAlpha(1.0f);
        }
        FrameLayout frameLayout3 = this.e;
        if (frameLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout3);
        }
        this.e = null;
        AnnieXLynxView annieXLynxView = this.f;
        if (annieXLynxView != null) {
            annieXLynxView.destroy();
        }
        this.f = null;
        this.h = null;
        Uri uri = Uri.parse("");
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        this.g = uri;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        String seriesId;
        MutableLiveData<Object> mutableLiveData;
        String seriesId2;
        NextLiveData<Integer> nextLiveData;
        MutableLiveData<Pair<Boolean, String>> mutableLiveData2;
        super.onBind(qModel);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBind, isFirstBind: ");
        sb.append(this.a);
        ALog.i("PlayletInnerStickyBottomPresenter", StringBuilderCache.release(sb));
        if (this.a) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._056_res_0x7f0ab086);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.tm9);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.d = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View view = this.c;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("transparentPlayletBottomContainer");
                view = null;
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS639S0100000_33(this, 14));
            C857520Xdj c857520Xdj = C857520Xdj.LIZ;
            FragmentActivity activity = QPresenterKt.getActivity(this);
            boolean zEquals = TextUtils.equals(getFeedParam().getPreviousPage(), "playlet_detail");
            c857520Xdj.getClass();
            SeriesViewModel seriesViewModel = (SeriesViewModel) C857520Xdj.LJ(activity, null, zEquals).get(SeriesViewModel.class);
            this.b = seriesViewModel;
            if (seriesViewModel != null && (mutableLiveData2 = seriesViewModel.x2) != null) {
                mutableLiveData2.observe(QPresenterKt.getActivity(this), new C03E8(new ALambdaS917S0100000_33(this, 596)));
            }
            SeriesViewModel seriesViewModel2 = this.b;
            if (seriesViewModel2 != null && (nextLiveData = seriesViewModel2.u2) != null) {
                nextLiveData.observe(QPresenterKt.getActivity(this), new C03E8(new ALambdaS885S0100000_1(this, 246)), true);
            }
            EventCenter.registerJsEventSubscriber("marketingContainerAction", this);
        }
        Aweme currentItem = getFeedContext().feedDataContext().getCurrentItem();
        HashSet<String> hashSet = this.l;
        String str = "";
        if (currentItem == null || (seriesId = currentItem.getSeriesId()) == null) {
            seriesId = "";
        }
        if (hashSet.contains(seriesId)) {
            X(true);
        } else {
            X(false);
        }
        SeriesViewModel seriesViewModel3 = this.b;
        if (seriesViewModel3 != null && (mutableLiveData = seriesViewModel3.y2) != null) {
            ConcurrentHashMap<String, Object> concurrentHashMap = this.k;
            if (currentItem != null && (seriesId2 = currentItem.getSeriesId()) != null) {
                str = seriesId2;
            }
            mutableLiveData.setValue(concurrentHashMap.get(str));
        }
        this.a = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0186 A[PHI: r14
      0x0186: PHI (r14v1 java.lang.String) = (r14v0 java.lang.String), (r14v3 java.lang.String) binds: [B:88:0x0183, B:73:0x0124] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void U(java.lang.String r34) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.uimodule.presenter.PlayletInnerStickyBottomPresenter.U(java.lang.String):void");
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        Object objCreateFailure;
        String string;
        Map<String, Object> map;
        XReadableMap map2;
        String string2;
        String strDecode;
        String string3;
        XReadableMap map3;
        Map<String, Object> map4;
        MutableLiveData<Object> mutableLiveData;
        XReadableMap map5;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onReceiveJsEvent, jsEvent: ");
            sb.append(jsEvent.getEventName());
            sb.append(", params: ");
            XReadableMap params = jsEvent.getParams();
            string = null;
            map4 = null;
            map4 = null;
            string = null;
            if (params != null) {
                map = params.toMap();
            } else {
                map = null;
            }
            sb.append(map);
            ALog.i("PlayletInnerStickyBottomPresenter", StringBuilderCache.release(sb));
            XReadableMap params2 = jsEvent.getParams();
            if (params2 == null || (map2 = params2.getMap("data")) == null || (string2 = map2.getString("client_extra")) == null || !StringExtKt.isNotNullOrEmpty(string2)) {
                string2 = null;
            }
            strDecode = Uri.decode(string2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.uim.pre.pla19", "orec1jse", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (strDecode == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject(strDecode);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onReceiveJsEvent, client_extra: ");
        sb2.append(strDecode);
        ALog.i("PlayletInnerStickyBottomPresenter", StringBuilderCache.release(sb2));
        if (Intrinsics.areEqual(String.valueOf(QPresenterKt.getActivity(this).hashCode()), jSONObject.optString("container_id")) && Intrinsics.areEqual(jsEvent.getEventName(), "marketingContainerAction")) {
            XReadableMap params3 = jsEvent.getParams();
            if (params3 != null) {
                string3 = params3.getString("action");
            } else {
                string3 = null;
            }
            if (Intrinsics.areEqual(string3, ActionType.EXPOSURE.getValue())) {
                this.j.add(jSONObject.optString("client_session_id"));
                XReadableMap params4 = jsEvent.getParams();
                if (params4 != null && (map5 = params4.getMap("data")) != null) {
                    map4 = map5.toMap();
                }
                this.k.put(jSONObject.optString("series_id"), map4);
                SeriesViewModel seriesViewModel = this.b;
                if (seriesViewModel != null && (mutableLiveData = seriesViewModel.y2) != null) {
                    mutableLiveData.postValue(map4);
                }
            } else if (Intrinsics.areEqual(string3, ActionType.CLOSE.getValue())) {
                MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS276S0300000_1(jsEvent, this, jSONObject, 9));
            } else if (Intrinsics.areEqual(string3, ActionType.OPEN_BILL_PAGE.getValue())) {
                XReadableMap params5 = jsEvent.getParams();
                if (params5 != null && (map3 = params5.getMap("data")) != null) {
                    string = map3.getString("ticket_entrance");
                }
                U(string);
            }
        }
        objCreateFailure = Unit.INSTANCE;
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onReceiveJsEvent, error: ");
            sb3.append(thM1869exceptionOrNullimpl.getMessage());
            ALog.e("PlayletInnerStickyBottomPresenter", StringBuilderCache.release(sb3));
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
        IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView, jSONObject);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onPageStart(AnnieXLynxView annieXLynxView, String str) {
        IAnnieXLifeCycle.DefaultImpls.onPageStart(this, annieXLynxView, str);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onReceivedError(AnnieXLynxView annieXLynxView, LynxError lynxError) {
        IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, lynxError);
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
    public final void onReceivedError(AnnieXLynxView annieXLynxView, String str) {
        IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, str);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadStart(Uri uri, AnnieXLynxView annieXLynxView) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        IAnnieXLifeCycle.DefaultImpls.onLoadStart(this, uri, annieXLynxView);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadStart, uri: ");
        sb.append(uri);
        ALog.i("PlayletInnerStickyBottomPresenter", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onLoadUriSuccess(this, uri, annieXLynxView);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadUriSuccess, uri: ");
        sb.append(uri);
        ALog.i("PlayletInnerStickyBottomPresenter", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadFail(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        IAnnieXLifeCycle.DefaultImpls.onLoadFail(this, uri, e);
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS558S0200000_33(this, e, 91));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadFail, error: ");
        sb.append(e.getMessage());
        ALog.e("PlayletInnerStickyBottomPresenter", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
        IAnnieXLifeCycle.DefaultImpls.onLoadFailed(this, annieXLynxView, str);
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS209S1100000_33(this, str, 30));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadFailed, errorMsg: ");
        sb.append(str);
        ALog.e("PlayletInnerStickyBottomPresenter", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:76:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0282  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void V(com.ss.android.ugc.aweme.playlet.uimodule.presenter.StickyBottomViewState r38, java.util.Map<java.lang.String, ? extends java.lang.Object> r39) {
        /*
            Method dump skipped, instructions count: 1142
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.uimodule.presenter.PlayletInnerStickyBottomPresenter.V(com.ss.android.ugc.aweme.playlet.uimodule.presenter.StickyBottomViewState, java.util.Map):void");
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onModuleMethodInvoked(String str, String str2, int i) {
        IAnnieXLifeCycle.DefaultImpls.onModuleMethodInvoked(this, str, str2, i);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
        IAnnieXLifeCycle.DefaultImpls.onTimingUpdate(this, map, map2, str);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
        IAnnieXLifeCycle.DefaultImpls.loadImage(this, context, str, str2, f, f2, transformer, completionHandler);
    }
}

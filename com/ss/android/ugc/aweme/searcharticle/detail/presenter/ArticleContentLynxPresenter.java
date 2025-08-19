package com.ss.android.ugc.aweme.searcharticle.detail.presenter;

import X.AbstractC2377509De;
import X.C1068460dnl;
import X.C1226520huh;
import X.C1226630hus;
import X.C1694660u5l;
import X.C2177108Yc;
import X.C511190JuU;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.view.Display;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ability.GlobalPropsHelper;
import com.bytedance.android.anniex.api.AnnieXApiKt;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.ui.common.utils.ScreenInfo;
import com.bytedance.ies.bullet.ui.common.utils.ViewUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.searcharticle.detail.vm.ArticleDetailLynxVM;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.xml.transform.Transformer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class ArticleContentLynxPresenter extends AbstractC2377509De {
    public AnnieXLynxView b;
    public ViewGroup c;
    public final List<IEvent> d = new CopyOnWriteArrayList();
    public final C1694660u5l e = new IAnnieXLifeCycle() { // from class: X.0u5l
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

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onDataUpdated(AnnieXLynxView annieXLynxView) {
            IAnnieXLifeCycle.DefaultImpls.onDataUpdated(this, annieXLynxView);
            ((C1226630hus) this.a.g.getValue()).a.setValue(C1226720hv1.LIZ);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
            IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView, jSONObject);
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
        public final void onLoadFail(Uri uri, Throwable e) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(e, "e");
            IAnnieXLifeCycle.DefaultImpls.onLoadFail(this, uri, e);
            ((C1068460dnl) this.a.f.getValue()).d.setValue(Boolean.FALSE);
            ((C1226630hus) this.a.g.getValue()).a.setValue(C1226690huy.LIZ);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
            IAnnieXLifeCycle.DefaultImpls.onLoadUriSuccess(this, uri, annieXLynxView);
            ((C1068460dnl) this.a.f.getValue()).d.setValue(Boolean.TRUE);
            ((C1226630hus) this.a.g.getValue()).a.setValue(C1226720hv1.LIZ);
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
    };
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1157));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1155));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1156));

    @Override // X.AbstractC2377409Dd, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        ((CopyOnWriteArrayList) this.d).clear();
    }

    @Override // X.AbstractC2377409Dd
    public final void V() {
        ((C1226630hus) this.g.getValue()).a.observe(getFragment(), new C511190JuU(new ALambdaS910S0100000_26(this, 678)));
        if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice() || IPadCommonServiceDelegate.INSTANCE.isPad()) {
            ((C1068460dnl) this.f.getValue()).h.observe(getFragment(), new C511190JuU(new ALambdaS910S0100000_26(this, 679)));
        }
    }

    @Override // X.AbstractC2377409Dd
    public final void U() {
        this.c = (ViewGroup) getQuery().find(R.id.a4r).viewNullable();
        AnnieX.INSTANCE.ensureLynxInitialized(getQContext().context());
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArticleDetailLynxVM articleDetailLynxVM = (ArticleDetailLynxVM) this.h.getValue();
        C2177108Yc c2177108Yc = this.a;
        if (c2177108Yc == null) {
            articleDetailLynxVM.getClass();
            return;
        }
        AnnieXLynxModel annieXLynxModelRemove = articleDetailLynxVM.a.remove(Integer.valueOf(c2177108Yc.hashCode()));
        if (annieXLynxModelRemove == null && (annieXLynxModelRemove = articleDetailLynxVM.Zk1(c2177108Yc)) == null) {
            return;
        }
        AnnieXLynxView annieXLynxView = this.b;
        if (annieXLynxView != null) {
            annieXLynxView.destroy();
        }
        this.b = AnnieXApiKt.createLynxView(AnnieX.INSTANCE, getQContext().context(), annieXLynxModelRemove);
        ViewGroup viewGroup = this.c;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        ViewGroup viewGroup2 = this.c;
        if (viewGroup2 != null) {
            AnnieXLynxView annieXLynxView2 = this.b;
            Intrinsics.checkNotNull(annieXLynxView2);
            viewGroup2.addView(annieXLynxView2);
        }
        AnnieXLynxView annieXLynxView3 = this.b;
        Intrinsics.checkNotNull(annieXLynxView3);
        annieXLynxView3.markOpenTime(annieXLynxModelRemove, Long.valueOf(jCurrentTimeMillis));
        AnnieXLynxView annieXLynxView4 = this.b;
        Intrinsics.checkNotNull(annieXLynxView4);
        annieXLynxView4.LJIJ(annieXLynxModelRemove, null, this.e, true);
        if (!IFoldCommonServiceDelegate.INSTANCE.isFoldDevice() && !IPadCommonServiceDelegate.INSTANCE.isPad()) {
            return;
        }
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        BreakPointConfig breakPointConfig = new BreakPointConfig(getQContext().context());
        OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.0hui
            @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
            public final void onChange(BreakPointUpdate breakPointUpdate) {
                Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
                this.a.X();
            }
        };
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LIZ(breakPointConfig, onBreakPointChangeListener);
    }

    public final void X() {
        Display display;
        GlobalPropsHelper globalPropsHelper = GlobalPropsHelper.INSTANCE;
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        globalPropsHelper.getClass();
        GlobalPropsHelper.LJIL(fragmentActivityActivity);
        AnnieXLynxView annieXLynxView = this.b;
        if (annieXLynxView != null) {
            annieXLynxView.updateGlobalProps(((ArticleDetailLynxVM) this.h.getValue()).Yk1(getQContext().activity()));
        }
        if (!IPadCommonServiceDelegate.INSTANCE.isPad() && !IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            Activity activityLIZ = C1226520huh.LIZ(getQContext().context());
            if (activityLIZ != null && (display = activityLIZ.getDisplay()) != null) {
                display.getMode().getPhysicalHeight();
                display.getMode().getPhysicalWidth();
            }
        } else {
            ScreenInfo screenInfo = ViewUtil.INSTANCE.getScreenInfo(getQContext().context());
            if (screenInfo != null) {
                screenInfo.getHeight();
            }
        }
        try {
            Y("windowResize", null);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.searcharticle.de.pre.ArticleContentLynxPresenter", "sendWindowReSizeEvent", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void Y(String str, JSONObject jSONObject) {
        ((CopyOnWriteArrayList) this.d).add(new IEvent() { // from class: X.0huj
            public final String LIZ = "windowResize";
            public final Object LIZIZ = null;

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final String getName() {
                return this.LIZ;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final Object getParams() {
                return this.LIZIZ;
            }
        });
        if (this.b != null) {
            Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
            while (it.hasNext()) {
                IEvent iEvent = (IEvent) it.next();
                AnnieXLynxView annieXLynxView = this.b;
                if (annieXLynxView != null) {
                    annieXLynxView.sendEvent(iEvent.getName(), iEvent.getParams(), true);
                }
            }
            ((CopyOnWriteArrayList) this.d).clear();
        }
    }
}

package com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.anniex;

import X.AbstractC1001360c3X;
import X.C0O9G;
import X.C0XNL;
import X.C1001310c3S;
import X.C1001330c3U;
import X.C1IKB;
import X.C969670bEQ;
import X.C995660buL;
import X.InterfaceC1016470cRu;
import X.InterfaceC969680bER;
import X.InterfaceC995530bu8;
import X.InterfaceC995600buF;
import X.InterfaceC996720bw3;
import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import bytekn.foundation.logger.Log;
import com.bytedance.android.anniex.api.AnnieXApiKt;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.delegate.IPreloadDelegate;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.anniex.RoundedAnnieXContainerView;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfDialogMobHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import javax.xml.transform.Transformer;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class RoundedAnnieXContainerView extends FrameLayout implements InterfaceC995530bu8<AnnieXLynxView>, InterfaceC969680bER {
    public C1001330c3U a;
    public C0O9G b;
    public boolean c;
    public AnnieXLynxView d;
    public String e;
    public Uri f;
    public InterfaceC1016470cRu g;

    @Override // X.InterfaceC995530bu8
    public View getRealContainerView() {
        return this;
    }

    @Override // X.InterfaceC995530bu8
    public void setLayoutListener(InterfaceC996720bw3 interfaceC996720bw3) {
    }

    @Override // X.InterfaceC995530bu8
    public void setNearbyPageType(NearbyPageType nearbyPageType) {
    }

    public final void setPreload(boolean z) {
    }

    public void setRadius(int i) {
    }

    @Override // X.InterfaceC969680bER
    public final void setRadius(int i, int i2, int i3, int i4) {
    }

    public final InterfaceC1016470cRu getDiamondContext() {
        return this.g;
    }

    public final C0O9G getListener() {
        return this.b;
    }

    @Override // X.InterfaceC995530bu8
    public Uri getLoadUri() {
        return this.f;
    }

    @Override // X.InterfaceC995530bu8
    public LynxView getLynxView() {
        return this.d;
    }

    @Override // X.InterfaceC995530bu8
    public final boolean isPreloadSuccess() {
        return this.c;
    }

    @Override // X.InterfaceC995530bu8
    public final void LIZJ() {
        this.e = "life_service";
    }

    @Override // X.InterfaceC995530bu8
    public final void LJIIJJI() {
        AnnieXLynxView annieXLynxView = this.d;
        if (annieXLynxView != null) {
            synchronized (annieXLynxView) {
                annieXLynxView.destroy();
            }
        }
    }

    public final void setDiamondContext(InterfaceC1016470cRu interfaceC1016470cRu) {
        this.g = interfaceC1016470cRu;
    }

    public final void setListener(C0O9G c0o9g) {
        this.b = c0o9g;
    }

    public final void setPreloadSuccess(boolean z) {
        this.c = z;
    }

    public void setRadius(List<Float> list) {
        C969670bEQ.LIZ(this, list);
    }

    @Override // X.InterfaceC995530bu8
    public final void LJIILL(IPreloadDelegate.State preLoad) {
        Intrinsics.checkNotNullParameter(preLoad, "preLoad");
        C1001330c3U c1001330c3U = this.a;
        if (c1001330c3U != null) {
            C1001310c3S.LIZ(c1001330c3U, preLoad);
        }
    }

    @Override // X.InterfaceC995530bu8
    public final void LJIIZILJ(IEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        AnnieXLynxView annieXLynxView = this.d;
        if (annieXLynxView != null) {
            annieXLynxView.sendEvent(event.getName(), event.getParams(), true);
        }
    }

    @Override // X.InterfaceC995530bu8
    public final void LJIILJJIL(TemplateData templateData) {
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateData: ");
        sb.append(templateData.toMap());
        log.d("sxhLog", StringBuilderCache.release(sb));
        AnnieXLynxView annieXLynxView = this.d;
        if (annieXLynxView != null) {
            annieXLynxView.updateData(templateData);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.hal.ann1.RoundedAnnieXContainerView", "com_bytedance_locallife_aweme_groupon_bizmodule_halfdialog_anniex_RoundedAnnieXContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        C0O9G c0o9g = this.b;
        if (c0o9g != null) {
            c0o9g.onInterceptTouchEvent(this, ev);
        }
        Boolean boolValueOf = Boolean.valueOf(super.onInterceptTouchEvent(ev));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.hal.ann1.RoundedAnnieXContainerView", "com_bytedance_locallife_aweme_groupon_bizmodule_halfdialog_anniex_RoundedAnnieXContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundedAnnieXContainerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0c3U] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0c3H] */
    @Override // X.InterfaceC995530bu8
    public final void LIZLLL(ContextProviderFactory contextProviderFactory, final InterfaceC995600buF<AnnieXLynxView> clientDelegate, final boolean z) {
        Intrinsics.checkNotNullParameter(clientDelegate, "clientDelegate");
        final ?? r1 = new IAnnieXLifeCycle() { // from class: X.0c3H
            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onDataUpdated(AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onDataUpdated(this, annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onPageUpdate(AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onPageUpdate(this, annieXLynxView);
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
            public final String shouldRedirectImageUrl(String str) {
                return IAnnieXLifeCycle.DefaultImpls.shouldRedirectImageUrl(this, str);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onFirstScreen(AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onFirstScreen(this, annieXLynxView);
                clientDelegate.LJII(annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onRuntimeReady(AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onRuntimeReady(this, annieXLynxView);
                clientDelegate.LIZLLL(annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onTimingSetup(Map<String, Object> map) {
                IAnnieXLifeCycle.DefaultImpls.onTimingSetup(this, map);
                clientDelegate.onTimingSetup(map);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
                IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView, jSONObject);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadFail(Uri uri, Throwable th) {
                IAnnieXLifeCycle.DefaultImpls.onLoadFail(this, uri, th);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onReceivedError(AnnieXLynxView annieXLynxView, String str) {
                IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, str);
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
                clientDelegate.LIZJ(annieXLynxView, str);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadStart(Uri uri, AnnieXLynxView annieXLynxView) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                IAnnieXLifeCycle.DefaultImpls.onLoadStart(this, uri, annieXLynxView);
                clientDelegate.LIZ(uri);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onLoadUriSuccess(this, uri, annieXLynxView);
                clientDelegate.LIZIZ(annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onPageStart(AnnieXLynxView annieXLynxView, String str) {
                IAnnieXLifeCycle.DefaultImpls.onPageStart(this, annieXLynxView, str);
                clientDelegate.LJI(annieXLynxView, str);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onTemplateReady(String resFrom, boolean z2) {
                Intrinsics.checkNotNullParameter(resFrom, "resFrom");
                IAnnieXLifeCycle.DefaultImpls.onTemplateReady(this, resFrom, z2);
                clientDelegate.LJ(resFrom);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onModuleMethodInvoked(String str, String str2, int i) {
                IAnnieXLifeCycle.DefaultImpls.onModuleMethodInvoked(this, str, str2, i);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
                IAnnieXLifeCycle.DefaultImpls.onTimingUpdate(this, map, map2, str);
                clientDelegate.LJFF(map);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
                IAnnieXLifeCycle.DefaultImpls.loadImage(this, context, str, str2, f, f2, transformer, completionHandler);
            }
        };
        this.a = new C1IKB(r1) { // from class: X.0c3U
            @Override // X.C1IKB, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onPageStart(AnnieXLynxView annieXLynxView, String str) {
                super.onPageStart(annieXLynxView, str);
                if (z) {
                    this.c = true;
                }
            }
        };
    }

    @Override // X.InterfaceC995530bu8
    public final void LJFF(String originUri, Uri uri, final ContextProviderFactory contextProviderFactory, C995660buL c995660buL, TemplateData templateData) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(originUri, "originUri");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadUri: ");
        sb.append(uri);
        log.d("NearbyC2DiamondAnnieX", StringBuilderCache.release(sb));
        this.f = uri;
        Context mainActivity = ActivityStack.getMainActivity();
        if (mainActivity == null) {
            mainActivity = getContext();
        }
        if (this.d == null) {
            AnnieX annieX = AnnieX.INSTANCE;
            Intrinsics.checkNotNull(mainActivity);
            annieX.ensureLynxInitialized(mainActivity);
        }
        String str = this.e;
        String str2 = "default_bid";
        if (str != null) {
            str2 = str;
        }
        final AnnieXLynxModel annieXLynxModelBuild = new AnnieXLynxModelBuilder(str2, MapsKt__MapsKt.emptyMap(), LynxViewBuilderParams.Companion.parseUri(uri), false).build(uri, true, templateData, null, "annieXCard");
        if (this.d == null) {
            AnnieX annieX2 = AnnieX.INSTANCE;
            Intrinsics.checkNotNull(mainActivity);
            AnnieXLynxView annieXLynxViewCreateLynxView = AnnieXApiKt.createLynxView(annieX2, mainActivity, annieXLynxModelBuild);
            this.d = annieXLynxViewCreateLynxView;
            addView(annieXLynxViewCreateLynxView);
        }
        if (contextProviderFactory == null) {
            contextProviderFactory = new ContextProviderFactory();
        }
        contextProviderFactory.registerHolder(AbstractC1001360c3X.class, new AbstractC1001360c3X() { // from class: X.0c3W
            @Override // X.AbstractC1001360c3X
            public final void LIZ() {
                InterfaceC1016470cRu diamondContext = this.LIZIZ.getDiamondContext();
                if (diamondContext != null) {
                    diamondContext.closeAction("close_method");
                }
                InterfaceC1016470cRu diamondContext2 = this.LIZIZ.getDiamondContext();
                if (diamondContext2 != null) {
                    diamondContext2.requireClose(false);
                }
                C972830bJW<NearbyHalfDialogMobHelper> c972830bJW = NearbyHalfDialogMobHelper.LIZJ;
                NearbyHalfDialogMobHelper nearbyHalfDialogMobHelperLIZ = C987810bhg.LIZ(NearbyPageType.TAB_NEARBY);
                if (nearbyHalfDialogMobHelperLIZ != null) {
                    NearbyHalfDialogMobHelper.LJIIIIZZ(nearbyHalfDialogMobHelperLIZ, 1, 0, "", "close", null, null, 48);
                }
            }

            @Override // X.AbstractC1001360c3X
            public final boolean LIZIZ(long j) {
                if (j == this.LIZ) {
                    return true;
                }
                return false;
            }
        });
        new Runnable() { // from class: X.0c3T
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RoundedAnnieXContainerView roundedAnnieXContainerView = this.a;
                AnnieXLynxView annieXLynxView = roundedAnnieXContainerView.d;
                if (annieXLynxView != null) {
                    AnnieXLynxModel annieXLynxModel = annieXLynxModelBuild;
                    ContextProviderFactory contextProviderFactory2 = contextProviderFactory;
                    synchronized (annieXLynxView) {
                        annieXLynxView.load(annieXLynxModel, contextProviderFactory2, roundedAnnieXContainerView.a);
                    }
                }
            }
        }.run();
    }
}

package com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes;

import X.AbstractC2274071Dsw;
import X.C0R66;
import X.C0S9H;
import X.C0TJX;
import X.C1386500m4j;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C758940Tj7;
import X.C759350Tjm;
import X.C759820TkX;
import X.C761500TnF;
import X.InterfaceC760040Tkt;
import X.InterfaceC761520TnH;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.ixigua.utility.ImmersedStatusBarUtils;
import com.ixigua.utility.SystemUiUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.publish.PublishPageAnimation;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationDataTemporarySaver;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.ui.common.PublishActivityKt;
import com.ss.android.ugc.aweme.shortvideo.ui.common.floatmanager.FloatManager;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.LoginManager;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishRootSceneFactory;
import com.ss.android.ugc.aweme.singlecreation.SCreationPageTag;
import com.ss.android.ugc.aweme.wavepublish.infini.experiments.TmpPublishBugfixCameraClientApiNullCheckSwitch;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import dmt.av.video.router.CreativeRouterBlockManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.AFLambdaS408S0000000_49;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS97S0201000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public final class SCPublishRootScene extends AbstractC2274071Dsw {
    public static final /* synthetic */ int s = 0;
    public final SCreationPageTag h;
    public PublishPageParams i;
    public ObjectContainer j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12617m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;

    @Override // X.AbstractC2274071Dsw
    public final SCreationPageTag LLJJJ() {
        return this.h;
    }

    @Override // X.AbstractC2274071Dsw
    public final PublishPageAnimation.AnimPair LLJJJIL() {
        Lazy lazy = SCreationConfig.LIZ;
        if (!((Boolean) SCreationConfig.LJIIJJI.getValue()).booleanValue() || SCreationConfig.LJIIJ()) {
            return null;
        }
        return C0S9H.LIZLLL().b;
    }

    @Override // X.AbstractC2274071Dsw
    public final PublishPageAnimation.AnimPair LLJJL() {
        Lazy lazy = SCreationConfig.LIZ;
        if (!((Boolean) SCreationConfig.LJIIJJI.getValue()).booleanValue() || SCreationConfig.LJIIJ()) {
            return null;
        }
        return C0S9H.LIZLLL().a;
    }

    @Override // X.AbstractC2274071Dsw
    public final boolean onBackPressed() {
        if (((C759820TkX) this.n.getValue()).LIZJ()) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC2274071Dsw, com.bytedance.scene.Scene
    public final void onResume() {
        PerfStepMonitor.LIZ.path("creative_tools_pref_path_publish_first_frame", AFLambdaS371S0000000_16.get$arr$(311));
        super.onResume();
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroy() {
        super.onDestroy();
        C759350Tjm c759350Tjm = (C759350Tjm) ((C758940Tj7) this.o.getValue()).LIZIZ.getValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(c759350Tjm.LIZ.getViewTreeObserver(), c759350Tjm.LJFF);
        c759350Tjm.LJ.clear();
    }

    public SCPublishRootScene() {
        LLL(AFLambdaS408S0000000_49.get$arr$(49));
        this.h = SCreationPageTag.PUBLISH;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 231));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 247));
        this.f12617m = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 243));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 246));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 244));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 245));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 248));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 232));
    }

    @Override // X.AbstractC2274071Dsw
    public final boolean LLJZIJLIL(Bundle bundle) {
        if (bundle != null) {
            int i = bundle.getInt("extra_request_code");
            C759820TkX c759820TkX = (C759820TkX) this.n.getValue();
            Intent intentPutExtras = new Intent().putExtras(bundle);
            InterfaceC760040Tkt interfaceC760040Tkt = c759820TkX.LIZLLL.get(i);
            if (interfaceC760040Tkt != null) {
                interfaceC760040Tkt.LIZ(intentPutExtras);
                return true;
            }
            return true;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC2274071Dsw, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) throws Resources.NotFoundException {
        PublishPageParams publishPageParamsLIZIZ;
        PerfStepMonitor.LIZ.path("creative_tools_pref_path_publish_first_frame", AFLambdaS371S0000000_16.get$arr$(310));
        super.onActivityCreated(bundle);
        if (((Boolean) TmpPublishBugfixCameraClientApiNullCheckSwitch.LIZ.getValue()).booleanValue() && C2268221DjV.LIZ() == null) {
            finish();
            return;
        }
        Bundle arguments = getArguments();
        if (arguments != null && (publishPageParamsLIZIZ = C0TJX.LIZIZ(arguments)) != null) {
            this.i = publishPageParamsLIZIZ;
            FloatManager floatManager = (FloatManager) this.f12617m.getValue();
            if (floatManager == null) {
                finish();
                return;
            }
            C2268221DjV.LIZ().LJJIL().LIZJ();
            PublishPageParams publishPageParams = this.i;
            Window window = null;
            if (publishPageParams == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageParams");
                publishPageParams = null;
            }
            if (!CreativeRouterBlockManager.LIZ("PublishActivity", publishPageParams.a.getMobData().getEditReportModel().getShootWay())) {
                finish();
                return;
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            PublishPageParams publishPageParams2 = this.i;
            if (publishPageParams2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageParams");
                publishPageParams2 = null;
            }
            C2274291DtI.LIZIZ(this, false, new ALambdaS490S0200000_17(PublishActivityKt.LIZ(publishPageParams2), this, 84), 3);
            AlsDSLKt.LIZIZ(this, new ALambdaS490S0200000_17(objectRef, (Ref.ObjectRef<ObjectContainer>) this, (SCPublishRootScene) 85));
            T t2 = objectRef.element;
            if (t2 != 0) {
                this.j = (ObjectContainer) t2;
                try {
                    Lazy lazy = CreationDataTemporarySaver.LIZ;
                    PublishPageParams publishPageParams3 = this.i;
                    if (publishPageParams3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pageParams");
                        publishPageParams3 = null;
                    }
                    String creationId = publishPageParams3.a.getCreationId();
                    Intrinsics.checkNotNullParameter(creationId, "<set-?>");
                    CreationDataTemporarySaver.LIZIZ = creationId;
                    CreationDataTemporarySaver.LIZ();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.rootscenes.SCPublishRootScene", "in", "java/lang/Exception", ProfileManager.VERSION);
                }
                C758940Tj7 c758940Tj7 = (C758940Tj7) this.o.getValue();
                C759350Tjm c759350Tjm = (C759350Tjm) c758940Tj7.LIZIZ.getValue();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(c759350Tjm.LIZ.getViewTreeObserver(), c759350Tjm.LJFF);
                C759350Tjm c759350Tjm2 = (C759350Tjm) c758940Tj7.LIZIZ.getValue();
                c759350Tjm2.getClass();
                c759350Tjm2.LJ.add(c758940Tj7);
                ObjectContainer objectContainer = this.j;
                if (objectContainer == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diContainer");
                    objectContainer = null;
                }
                PublishPageParams publishPageParams4 = this.i;
                if (publishPageParams4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pageParams");
                    publishPageParams4 = null;
                }
                BasePublishRootScene rootScene = PublishRootSceneFactory.LIZ(objectContainer, publishPageParams4, (C761500TnF) this.l.getValue(), floatManager, (C759820TkX) this.n.getValue(), (C758940Tj7) this.o.getValue(), (LoginManager) this.p.getValue()).LIZIZ;
                if (!isAdded(rootScene)) {
                    add(R.id.i58, rootScene, "SCPublishRootScene");
                }
                LoginManager loginManager = (LoginManager) this.p.getValue();
                loginManager.getClass();
                Intrinsics.checkNotNullParameter(rootScene, "rootScene");
                C0R66.LJIIIZ(rootScene, loginManager.a).getLifecycle().addObserver(loginManager);
                Object value = this.q.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                IMExtKt.LJJ((View) value);
                Activity activityRequireActivity = requireActivity();
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireActivity(), R.color.__res_0x7f061bd2);
                if (activityRequireActivity != null) {
                    ImmersedStatusBarUtils.setStatusBarColorAdjustTextColor(activityRequireActivity.getWindow(), iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                }
                if (StudioCreateCameraSpecificationsRecord.LIZ()) {
                    Lazy lazy2 = SCreationConfig.LIZ;
                    if (((Boolean) SCreationConfig.LJIL.getValue()).booleanValue()) {
                        Activity activity = getActivity();
                        if (activity != null) {
                            window = activity.getWindow();
                        }
                        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061bd2);
                        if (Build.VERSION.SDK_INT >= 27) {
                            SystemUiUtils.appendSystemUiFlags(window, 16);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            "Required value was null.".toString();
            throw new IllegalArgumentException("Required value was null.");
        }
        finish();
    }

    @Override // X.AbstractC2274071Dsw, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        if (C1386500m4j.LIZ(R.layout.__res_0x7f0d0109, "SCPublishRootScene")) {
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            View viewLIZIZ = C1386500m4j.LIZIZ(R.layout.__res_0x7f0d0109, activityRequireActivity, "SCPublishRootScene", new ALambdaS97S0201000_1(R.layout.__res_0x7f0d0109, inflater, container, 7));
            Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type android.view.ViewGroup");
            return (ViewGroup) viewLIZIZ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0109, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.AbstractC2274071Dsw
    public final void onActivityResult(int i, int i2, Intent intent) {
        Integer numValueOf;
        C759820TkX c759820TkX = (C759820TkX) this.n.getValue();
        c759820TkX.getClass();
        PublishPageParams publishPageParams = null;
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.LJ(c759820TkX.LIZ, intent, null);
        }
        InterfaceC761520TnH interfaceC761520TnH = c759820TkX.LIZJ.get(i);
        if (interfaceC761520TnH != null) {
            interfaceC761520TnH.LIZ(i2, intent);
        }
        if (i2 == -1) {
            if (intent != null) {
                numValueOf = Integer.valueOf(intent.getIntExtra("chapter_recommend_source", 0));
                if (numValueOf != null && numValueOf.intValue() == 0) {
                    return;
                }
            } else {
                numValueOf = null;
            }
            PublishPageParams publishPageParams2 = this.i;
            if (publishPageParams2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageParams");
            } else {
                publishPageParams = publishPageParams2;
            }
            publishPageParams.a.getPublishModel().setChapterRecommendSource(numValueOf);
        }
    }
}

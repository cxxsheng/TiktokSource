package com.ss.android.ugc.aweme.feed.visual_speech.ui;

import X.AbstractC1227920hwx;
import X.C1227900hwv;
import X.C19VF;
import X.C19VI;
import X.C1DEE;
import X.C21592119Vk;
import X.C509320JrT;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.visual_speech.constant.VisualSpeechPanelLifecycle;
import com.ss.android.ugc.aweme.feed.visual_speech.quick.module.VisualSpeechRootModule;
import com.ss.android.ugc.aweme.feed.visual_speech.ui.behavior.VisualBottomSheetBehavior;
import com.ss.android.ugc.aweme.feed.visual_speech.ui.widget.AnimatedConstraintLayout;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes40.dex */
public final class VisualSpeechContainerFragment extends Fragment implements C1DEE, SceneInterface {
    public static final /* synthetic */ int j = 0;
    public C19VI c;
    public AnimatedConstraintLayout e;
    public QUIManager f;
    public VisualSpeechRootModule g;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 352));
    public final Lazy h = FeedDescExternalKt.LIZLLL(new ALambdaS875S0100000_44(this, 353));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/visual_speech/ui/VisualSpeechContainerFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VisualSpeechContainerFragment";
    }

    @Override // X.C1DEE
    public final Object za() {
        return this;
    }

    @Override // X.C1DEE
    public final Activity getOwnerActivity() {
        return getActivity();
    }

    public final C19VF uV() {
        return (C19VF) this.h.getValue();
    }

    @Override // X.C1DEE
    public final boolean isShowing() {
        AnimatedConstraintLayout animatedConstraintLayout;
        if (!isVisible() || (animatedConstraintLayout = this.e) == null || animatedConstraintLayout.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() throws JSONException {
        QUIManager qUIManager;
        super.onDestroyView();
        if (this.g != null && (qUIManager = this.f) != null) {
            qUIManager.unbind(VisualSpeechRootModule.class);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        QUIManager qUIManager;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        VisualBottomSheetBehavior visualBottomSheetBehaviorLJFF = VisualBottomSheetBehavior.LJFF(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e6l));
        visualBottomSheetBehaviorLJFF.k = true;
        visualBottomSheetBehaviorLJFF.l = true;
        visualBottomSheetBehaviorLJFF.b = ((Number) this.d.getValue()).intValue();
        AbstractC1227920hwx abstractC1227920hwx = new AbstractC1227920hwx() { // from class: X.19VM
            @Override // X.AbstractC1227920hwx
            public final void LIZ(View bottomSheet, float f) {
                MutableLiveData<Float> mutableLiveData;
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                C19VF c19vfUV = this.LIZ.uV();
                if (c19vfUV != null && (mutableLiveData = c19vfUV.g) != null) {
                    mutableLiveData.setValue(Float.valueOf(f));
                }
            }

            @Override // X.AbstractC1227920hwx
            public final void LIZIZ(View bottomSheet, int i) {
                MutableLiveData<Integer> mutableLiveData;
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (i == 5) {
                    this.LIZ.vV("dropdown_panel", false);
                }
                C19VF c19vfUV = this.LIZ.uV();
                if (c19vfUV != null && (mutableLiveData = c19vfUV.l) != null) {
                    mutableLiveData.setValue(Integer.valueOf(i));
                }
            }
        };
        if (!visualBottomSheetBehaviorLJFF.v.contains(abstractC1227920hwx)) {
            visualBottomSheetBehaviorLJFF.v.add(abstractC1227920hwx);
        }
        ViewPager viewPager = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4ya_res_0x7f0ac87d);
        viewPager.addOnPageChangeListener(new C1227900hwv(viewPager, visualBottomSheetBehaviorLJFF));
        C19VF c19vfUV = uV();
        if (c19vfUV != null) {
            c19vfUV.a.observe(getViewLifecycleOwner(), new C509320JrT(new ALambdaS896S0100000_12(this, 347)));
            c19vfUV.j.observe(getViewLifecycleOwner(), new C509320JrT(new ALambdaS928S0100000_44(this, 137)));
            c19vfUV.d.setValue(new C21592119Vk());
            c19vfUV.k.setValue(VisualSpeechPanelLifecycle.SHOWING);
        }
        if (this.g != null && (qUIManager = this.f) != null) {
            qUIManager.bind(VisualSpeechRootModule.class, this.c);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void vV(final java.lang.String r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.visual_speech.ui.VisualSpeechContainerFragment.vV(java.lang.String, boolean):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d09e9, viewGroup, false);
        this.e = (AnimatedConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.e6l);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        VisualSpeechRootModule visualSpeechRootModule = new VisualSpeechRootModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        QUIManager qUIManager = new QUIManager();
        Context context = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        qUIManager.init(visualSpeechRootModule, context);
        this.f = qUIManager;
        this.g = visualSpeechRootModule;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

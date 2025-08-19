package com.ss.android.ugc.aweme.im.picker.rips.container;

import X.C1840650xtE;
import X.C1841180xu5;
import X.C1841250xuC;
import android.app.Dialog;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.model.pad.IMPadComponent;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes31.dex */
public final class HalfPickerFragment extends PickerFragment {
    public View h;
    public FrameLayout j;
    public BottomSheetDialog k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Integer> f10643m = new MutableLiveData<>();
    public final MutableLiveData<Integer> n = new MutableLiveData<>();

    @Override // com.ss.android.ugc.aweme.im.picker.rips.container.PickerFragment, X.AbstractC1866010yY8
    public final String CV() {
        return "HalfPickerFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.container.PickerFragment
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1742;
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.container.PickerFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/picker/rips/container/HalfPickerFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.container.PickerFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "HalfPickerFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.container.PanelApi
    public final Dialog dialog() {
        return this.k;
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.container.PickerFragment, X.AbstractC1866010yY8, com.aweme.im.platform.host.model.pad.IMPadComponent
    public final IMPadComponent.Type type() {
        return IMPadComponent.Type.IPadCustomDialogAdapter;
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.container.PanelApi
    public final int initHeight() {
        return JV();
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.container.PanelApi
    public final void onBackPressed() {
        BottomSheetDialog bottomSheetDialog = this.k;
        if (bottomSheetDialog != null) {
            bottomSheetDialog.dismiss();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.container.PickerFragment
    public final void IV() {
        RipsDslKt.attach(this, null, new ALambdaS867S0100000_36(this, 402));
    }

    @Override // X.AbstractC1866010yY8, com.aweme.im.platform.host.model.pad.IMPadComponent
    public final boolean isNeedTopBar() {
        return PlatformAbility.LIZIZ.getPad().LJIIJJI();
    }

    public final boolean isPadOrFold() {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (!platformAbility.getPad().isPad() && !platformAbility.getPad().isFoldDevice()) {
            return false;
        }
        return true;
    }

    public final int JV() {
        Integer num;
        if (isPadOrFold()) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            AvailableWindowSize availableWindowSizeLJI = DuxWindowAdaptManager.LJI(null);
            return getPadAdaptMaxHeight(availableWindowSizeLJI.getWidth(), availableWindowSizeLJI.getHeight());
        }
        C1841180xu5 c1841180xu5 = this.e;
        if (c1841180xu5 != null) {
            C1841250xuC c1841250xuC = c1841180xu5.LIZJ;
            if (c1841250xuC != null && c1841250xuC.LIZLLL == null) {
                return C1840650xtE.LJI;
            }
            C1841250xuC c1841250xuC2 = c1841180xu5.LIZJ;
            if (c1841250xuC2 != null && (num = c1841250xuC2.LIZLLL) != null) {
                return num.intValue();
            }
        }
        return C1840650xtE.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.container.PanelApi
    public final void changeDialogHeight(int i, String from) {
        Object parent;
        ViewGroup.LayoutParams layoutParams;
        CoordinatorLayout.Behavior behavior;
        Object parent2;
        BottomSheetBehavior bottomSheetBehavior;
        CoordinatorLayout.LayoutParams layoutParams2;
        View view;
        Intrinsics.checkNotNullParameter(from, "from");
        IMModuleTag iMModuleTag = IMModuleTag.PICKER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeDialogHeight height = ");
        sb.append(i);
        sb.append(" from = ");
        sb.append(from);
        View view2 = null;
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        this.l = i;
        View view3 = getView();
        if (view3 != null) {
            parent = view3.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof CoordinatorLayout.LayoutParams) && (layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams) != null) {
            behavior = layoutParams2.getBehavior();
        } else {
            behavior = null;
        }
        if ((behavior instanceof BottomSheetBehavior) && (bottomSheetBehavior = (BottomSheetBehavior) behavior) != null) {
            bottomSheetBehavior.setPeekHeight(i);
        }
        this.f10643m.setValue(Integer.valueOf(this.l));
        View view4 = this.h;
        if (view4 != null) {
            parent2 = view4.getParent();
        } else {
            parent2 = null;
        }
        if (parent2 instanceof View) {
            view2 = (View) parent2;
        }
        BottomSheetBehavior.from(view2).setPeekHeight(this.l);
    }

    @Override // X.AbstractC1866010yY8, com.aweme.im.platform.host.model.pad.IMPadComponent
    public final int getPadAdaptMaxHeight(float f, float f2) {
        int i;
        C1841250xuC c1841250xuC;
        if (isPadOrFold()) {
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            C1841180xu5 c1841180xu5 = this.e;
            if (c1841180xu5 != null && (c1841250xuC = c1841180xu5.LIZJ) != null) {
                i = c1841250xuC.LJFF;
            } else {
                i = C1840650xtE.LIZIZ;
            }
            int iMin = Math.min(i, iRoundToInt);
            this.n.setValue(Integer.valueOf(iMin));
            return iMin;
        }
        return JV();
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0112  */
    @Override // com.ss.android.ugc.aweme.im.picker.rips.container.PickerFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r10, android.os.Bundle r11) {
        /*
            Method dump skipped, instructions count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.picker.rips.container.HalfPickerFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.container.PickerFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        this.h = viewOnCreateView;
        return viewOnCreateView;
    }
}

package com.ss.android.ugc.aweme.mix.refactor.dialog;

import X.C1296900jkD;
import X.C1299380joD;
import X.C510140Jsn;
import X.InterfaceC1699710uDu;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.mix.model.MixVideoParam;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PadSplitCompilationDialogFragment extends CompilationDialogFragment {
    public static final C1299380joD Companion = new C1299380joD();
    public FragmentActivity compilationActivity;
    public boolean isDismissed;
    public final int statusBarHeight = StatusBarUtil.getStatusBarHeight();

    @Override // com.ss.android.ugc.aweme.mix.refactor.dialog.CompilationDialogFragment, com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/mix/refactor/dialog/PadSplitCompilationDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.mix.refactor.dialog.CompilationDialogFragment, com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PadSplitCompilationDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.mix.refactor.dialog.CompilationDialogFragment, X.InterfaceC1699280uDD
    public boolean isShowing() {
        FragmentActivity fragmentActivity = this.compilationActivity;
        if (fragmentActivity == null) {
            return super.isShowing();
        }
        return IPadMultiScreenDelegate.INSTANCE.LJIILL(fragmentActivity, "compilation_inner_split_container");
    }

    private final void manualOnCreateDialog() {
        String mixId;
        MixVideoParam mixParam = getMixParam();
        if (mixParam != null) {
            mixId = mixParam.getMixId();
        } else {
            mixId = null;
        }
        C1296900jkD.LIZJ(mixId, "mix_video_play").LIZIZ();
        initPanel();
        DialogShowingManager dialogShowingManager = getDialogShowingManager();
        if (dialogShowingManager != null) {
            dialogShowingManager.setMixDialogShowing(true);
        }
    }

    public final void setCompilationActivity(FragmentActivity fragmentActivity) {
        this.compilationActivity = fragmentActivity;
    }

    @Override // com.ss.android.ugc.aweme.mix.refactor.dialog.CompilationDialogFragment, X.InterfaceC1699280uDD
    public void hide(String str) {
        FragmentActivity fragmentActivity = this.compilationActivity;
        if (fragmentActivity == null) {
            super.hide(str);
            return;
        }
        if (this.isDismissed) {
            return;
        }
        this.isDismissed = true;
        IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
        if (Intrinsics.areEqual("compilation_inner_split_container", iPadMultiScreenDelegate.LJJIIZI(fragmentActivity))) {
            iPadMultiScreenDelegate.LIZJ(fragmentActivity, true, null, null);
        }
        setDismissReason(str);
        DialogShowingManager dialogShowingManager = getDialogShowingManager();
        if (dialogShowingManager != null) {
            dialogShowingManager.setMixDialogShowing(false);
        }
        onDialogDismiss();
    }

    @JvmStatic
    public static final PadSplitCompilationDialogFragment create(InterfaceC1699710uDu provider, MixVideoParam mixVideoParam) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(provider, "provider");
        PadSplitCompilationDialogFragment padSplitCompilationDialogFragment = new PadSplitCompilationDialogFragment();
        padSplitCompilationDialogFragment.setMixFlowProvider(provider);
        padSplitCompilationDialogFragment.setMixParam(mixVideoParam);
        return padSplitCompilationDialogFragment;
    }

    @Override // com.ss.android.ugc.aweme.mix.refactor.dialog.CompilationDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        manualOnCreateDialog();
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    @Override // com.ss.android.ugc.aweme.mix.refactor.dialog.CompilationDialogFragment, X.InterfaceC1699280uDD
    public void show(FragmentManager fm, long j, String str) {
        Intrinsics.checkNotNullParameter(fm, "fm");
        FragmentActivity fragmentActivity = this.compilationActivity;
        if (fragmentActivity == null) {
            super.show(fm, j, str);
            return;
        }
        IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
        iPadMultiScreenDelegate.LJJIJ(fragmentActivity, "compilation_inner_split_container", 1, new ALambdaS864S0100000_33(this, 574));
        MutableLiveData<Integer> mutableLiveDataLJIIZILJ = iPadMultiScreenDelegate.LJIIZILJ(fragmentActivity);
        if (mutableLiveDataLJIIZILJ != null) {
            mutableLiveDataLJIIZILJ.observe(this, new C510140Jsn(new ALambdaS912S0100000_28(this, 235)));
        }
        setScrollToEpisode(Long.valueOf(j));
        this.isDismissed = false;
    }
}

package com.ss.android.ugc.aweme.qrcode.fragment;

import X.C1HLM;
import X.C1HLY;
import X.C2358181HCr;
import X.C2360371HLc;
import com.ss.android.ugc.aweme.qrcode.presenter.IScanFragmentView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public abstract class AbstractScanFragment extends C2358181HCr implements C1HLM {
    public static final C2360371HLc Companion = new Object() { // from class: X.1HLc
    };
    public C1HLY addFragmentCallback;
    public IScanFragmentView parentScanView;

    @Override // X.C2358181HCr, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/qrcode/fragment/AbstractScanFragment";
    }

    @Override // X.C2358181HCr, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AbstractScanFragment";
    }

    public int isNeedShow() {
        return 1;
    }

    public void isNetworkAvailable(boolean z) {
    }

    public void onBackClick() {
    }

    public void onCameraPermissionGranted() {
    }

    public void onFragmentSelected(int i, String str) {
    }

    public void performAlbumClick() {
    }

    public final C1HLY getAddFragmentCallback() {
        return this.addFragmentCallback;
    }

    public final IScanFragmentView getParentScanView() {
        return this.parentScanView;
    }

    public final void setAddFragmentCallback(C1HLY c1hly) {
        this.addFragmentCallback = c1hly;
    }

    public final void setParentScanView(IScanFragmentView iScanFragmentView) {
        this.parentScanView = iScanFragmentView;
    }

    public void asyncInit(C1HLY addCallback) {
        Intrinsics.checkNotNullParameter(addCallback, "addCallback");
        this.addFragmentCallback = addCallback;
    }
}

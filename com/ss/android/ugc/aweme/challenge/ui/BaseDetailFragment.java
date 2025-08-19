package com.ss.android.ugc.aweme.challenge.ui;

import X.AbstractC1330750kco;
import X.InterfaceC1330820kcv;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.shortvideo.view.AwemeProgressDialog;
import java.util.List;

/* loaded from: classes22.dex */
public abstract class BaseDetailFragment extends AbstractC1330750kco implements WeakHandler.IHandler {
    public List<Integer> mFragmentTypes;
    public AwemeProgressDialog mLoadingDialog;
    public WeakHandler mWeakHandler;

    public String getLabel() {
        return "";
    }

    @Override // X.AbstractC1330750kco, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/challenge/ui/BaseDetailFragment";
    }

    @Override // X.AbstractC1330750kco, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseDetailFragment";
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
    }

    public void onPreVideoRecord(Intent intent) {
    }

    public void hideStartRecord() {
        InterfaceC1330820kcv interfaceC1330820kcv = this.mAnimator;
        if (interfaceC1330820kcv != null) {
            interfaceC1330820kcv.LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        dismissProgressDialog();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        QmiHandler.removeCallbacksAndMessages2(this.mWeakHandler, null);
    }

    public BaseDetailFragment() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "BaseDetailFragment_<init>_mWeakHandler");
        this.mWeakHandler = weakHandler;
    }

    private void dismissProgressDialog() {
        AwemeProgressDialog awemeProgressDialog = this.mLoadingDialog;
        if (awemeProgressDialog != null && awemeProgressDialog.isShowing()) {
            this.mLoadingDialog.dismiss();
        }
        this.mLoadingDialog = null;
    }

    @Override // X.AbstractC1330750kco, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
    }
}

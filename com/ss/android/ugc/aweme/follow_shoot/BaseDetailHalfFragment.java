package com.ss.android.ugc.aweme.follow_shoot;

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
public abstract class BaseDetailHalfFragment extends AbstractDetailHalfFragment implements WeakHandler.IHandler {
    public List<Integer> mFragmentTypes;
    public AwemeProgressDialog mLoadingDialog;
    public WeakHandler mWeakHandler;

    public String getLabel() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.AbstractDetailHalfFragment, com.ss.android.ugc.aweme.follow_shoot.BaseToolsDetailFragment, com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/follow_shoot/BaseDetailHalfFragment";
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.AbstractDetailHalfFragment, com.ss.android.ugc.aweme.follow_shoot.BaseToolsDetailFragment, com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseDetailHalfFragment";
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

    @Override // com.ss.android.ugc.aweme.follow_shoot.BaseToolsDetailFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        dismissProgressDialog();
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.BaseToolsDetailFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        QmiHandler.removeCallbacksAndMessages2(this.mWeakHandler, null);
    }

    public BaseDetailHalfFragment() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "BaseDetailHalfFragment_<init>_mWeakHandler");
        this.mWeakHandler = weakHandler;
    }

    private void dismissProgressDialog() {
        AwemeProgressDialog awemeProgressDialog = this.mLoadingDialog;
        if (awemeProgressDialog != null && awemeProgressDialog.isShowing()) {
            this.mLoadingDialog.dismiss();
        }
        this.mLoadingDialog = null;
    }

    @Override // com.ss.android.ugc.aweme.follow_shoot.AbstractDetailHalfFragment, com.ss.android.ugc.aweme.follow_shoot.BaseToolsDetailFragment, com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
    }
}

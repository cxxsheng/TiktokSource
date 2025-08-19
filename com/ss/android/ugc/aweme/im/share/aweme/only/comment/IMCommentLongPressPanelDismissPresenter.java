package com.ss.android.ugc.aweme.im.share.aweme.only.comment;

import X.C1053810dQ8;
import X.C1059960da3;
import X.C1069070dok;
import X.InterfaceC1064900di1;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.comment.arch.LifecycleDispatchDialogFragment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.ALambdaS497S0200000_24;

/* loaded from: classes18.dex */
public final class IMCommentLongPressPanelDismissPresenter implements InterfaceC1064900di1 {
    @Override // X.InterfaceC1064900di1
    public final void onUnBind() {
    }

    @Override // X.InterfaceC1064900di1
    public final void LIZ(QModel qModel) {
        C1069070dok c1069070dok;
        LifecycleDispatchDialogFragment lifecycleDispatchDialogFragment;
        if ((qModel instanceof C1069070dok) && (c1069070dok = (C1069070dok) qModel) != null) {
            Fragment fragment = c1069070dok.f;
            if ((fragment instanceof LifecycleDispatchDialogFragment) && (lifecycleDispatchDialogFragment = (LifecycleDispatchDialogFragment) fragment) != null) {
                C1059960da3.LJ(lifecycleDispatchDialogFragment, C1053810dQ8.class, new ALambdaS497S0200000_24(this, qModel, 117));
            }
        }
    }
}

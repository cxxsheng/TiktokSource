package com.ss.android.ugc.aweme.profile.ui;

import X.InterfaceC1328060kYT;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;

/* loaded from: classes22.dex */
public class ProfileDetailEditFragment extends DialogFragment implements SceneInterface {
    public InterfaceC1328060kYT mProfileReturnListener;

    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/ui/ProfileDetailEditFragment";
    }

    public String getSceneSimpleName() {
        return "ProfileDetailEditFragment";
    }

    public void notifyReturn() {
    }

    public void setOnProfileReturnListener(InterfaceC1328060kYT interfaceC1328060kYT) {
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        try {
            super.show(fragmentManager, str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.pro231", "s", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}

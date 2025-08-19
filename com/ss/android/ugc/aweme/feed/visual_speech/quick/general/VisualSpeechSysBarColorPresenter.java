package com.ss.android.ugc.aweme.feed.visual_speech.quick.general;

import X.C03J1;
import X.C19VF;
import X.C19VI;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.visual_speech.constant.VisualSpeechPanelLifecycle;
import com.ss.android.ugc.aweme.feed.visual_speech.quick.VisualSpeechPresenterParent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class VisualSpeechSysBarColorPresenter extends VisualSpeechPresenterParent {
    @Override // com.ss.android.ugc.aweme.feed.visual_speech.quick.VisualSpeechPresenterParent
    public final void LJJIJIL(C19VI panelParams) {
        MutableLiveData<VisualSpeechPanelLifecycle> mutableLiveData;
        MutableLiveData<VisualSpeechPanelLifecycle> mutableLiveData2;
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        Fragment fragment = this.h;
        if (fragment == null) {
            return;
        }
        C19VF c19vf = this.i;
        if (c19vf != null && (mutableLiveData2 = c19vf.k) != null) {
            mutableLiveData2.getValue();
        }
        C19VF c19vf2 = this.i;
        if (c19vf2 != null && (mutableLiveData = c19vf2.k) != null) {
            mutableLiveData.observe(fragment.getViewLifecycleOwner(), new C03J1(new VisualSpeechSysBarColorPresenter$onSyncBind$1(this)));
        }
    }
}

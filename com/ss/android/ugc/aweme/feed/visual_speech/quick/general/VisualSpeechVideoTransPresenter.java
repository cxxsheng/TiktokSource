package com.ss.android.ugc.aweme.feed.visual_speech.quick.general;

import X.C1351460lAD;
import X.C19VF;
import X.C19VI;
import X.C21588719Uc;
import X.C509300JrR;
import X.InterfaceC1058130dX6;
import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.PanelType;
import com.ss.android.ugc.aweme.feed.settings.GeneralVideoScalingSettings;
import com.ss.android.ugc.aweme.feed.visual_speech.constant.VisualSpeechPanelLifecycle;
import com.ss.android.ugc.aweme.feed.visual_speech.quick.VisualSpeechPresenterParent;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS517S0200000_44;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class VisualSpeechVideoTransPresenter extends VisualSpeechPresenterParent {
    public final Lazy k = FeedDescExternalKt.LIZLLL(new ALambdaS875S0100000_44(this, 348));
    public final Lazy l = FeedDescExternalKt.LIZLLL(new ALambdaS875S0100000_44(this, 351));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10128m = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 452));
    public final Lazy n = FeedDescExternalKt.LIZLLL(new ALambdaS875S0100000_44(this, 349));
    public final Lazy o = FeedDescExternalKt.LIZLLL(new ALambdaS875S0100000_44(this, 350));

    @Override // com.ss.android.ugc.aweme.feed.visual_speech.quick.VisualSpeechPresenterParent
    public final void LJJIJL(C19VI panelParams) {
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        LJJIL(false);
    }

    public final void LJJIL(boolean z) {
        int i;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        if (currentActivity instanceof IMainActivity) {
            i = 1;
        } else {
            i = 2;
        }
        EventBusWrapper.post(new C1351460lAD(z, i, 5, currentActivity.hashCode()));
    }

    @Override // com.ss.android.ugc.aweme.feed.visual_speech.quick.VisualSpeechPresenterParent
    public final void LJJIJIL(C19VI panelParams) {
        MutableLiveData<VisualSpeechPanelLifecycle> mutableLiveData;
        MutableLiveData<Pair<Float, Float>> mutableLiveData2;
        MutableLiveData<Integer> mutableLiveData3;
        MutableLiveData<Float> mutableLiveData4;
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        Fragment fragment = this.h;
        if (fragment != null) {
            C19VF c19vf = this.i;
            if (c19vf != null && (mutableLiveData4 = c19vf.g) != null) {
                mutableLiveData4.observe(fragment.getViewLifecycleOwner(), new C509300JrR(new ALambdaS517S0200000_44(this, panelParams, 29)));
            }
            C19VF c19vf2 = this.i;
            if (c19vf2 != null && (mutableLiveData3 = c19vf2.h) != null) {
                mutableLiveData3.observe(fragment.getViewLifecycleOwner(), new C509300JrR(new ALambdaS517S0200000_44(this, panelParams, 30)));
            }
            C19VF c19vf3 = this.i;
            if (c19vf3 != null && (mutableLiveData2 = c19vf3.i) != null) {
                mutableLiveData2.observe(fragment.getViewLifecycleOwner(), new C509300JrR(new ALambdaS517S0200000_44(this, panelParams, 31)));
            }
            C19VF c19vf4 = this.i;
            if (c19vf4 != null && (mutableLiveData = c19vf4.k) != null) {
                mutableLiveData.observe(fragment.getViewLifecycleOwner(), new C509300JrR(new ALambdaS517S0200000_44(this, panelParams, 32)));
            }
        }
        LJJIL(true);
    }

    public final void LJJIJLIJ(int i, C19VI c19vi) {
        int i2 = c19vi.c;
        float f = i;
        if (GeneralVideoScalingSettings.LIZ()) {
            C21588719Uc c21588719Uc = new C21588719Uc(f, i2, PanelType.VISUAL_SPEECH);
            c21588719Uc.LJ = false;
            InterfaceC1058130dX6 interfaceC1058130dX6 = (InterfaceC1058130dX6) this.n.getValue();
            if (interfaceC1058130dX6 != null) {
                interfaceC1058130dX6.LIZ(c21588719Uc);
                return;
            }
            return;
        }
        OnShowHeightChangeListener onShowHeightChangeListener = (OnShowHeightChangeListener) this.l.getValue();
        if (onShowHeightChangeListener == null) {
            return;
        }
        onShowHeightChangeListener.onShowHeightChange(f, i2);
    }
}

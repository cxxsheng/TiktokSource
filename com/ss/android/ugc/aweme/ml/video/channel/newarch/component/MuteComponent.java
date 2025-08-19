package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C03E6;
import X.C1685470tqw;
import X.C1686790tt4;
import X.C1B8J;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLInterceptorMuteVideoSetting;
import com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MuteComponent extends C1B8J {
    public boolean b;

    @Override // X.C1B8J
    public final void LJJIIJ(boolean z) {
        if (z && this.b) {
            LJIILIIL().M70(new C1685470tqw(false), IDispatcher.EventType.NONE);
            this.b = false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, kotlin.Unit] */
    @Override // X.C1B8J
    public final void LJIJJLI(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        QArchLiveData<Boolean> qArchLiveData = C1686790tt4.LIZJ;
        LifecycleOwner viewLifecycleOwner = LJIILIIL().getFragment().getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        qArchLiveData.observe(viewLifecycleOwner, new C03E6(new ALambdaS917S0100000_33(this, 473)));
        MuteModeService.LIZIZ.addMuteStatusChangeListener(new IMuteModeChangeListener() { // from class: X.0tt3
            @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener
            public final void onMuteModeHearVoiceStatusChanged(boolean z) {
                IMuteModeChangeListener.DefaultImpls.onMuteModeHearVoiceStatusChanged(this, z);
            }

            @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener
            public final void onMuteModeStatusChanged(int i) {
                if (i == 0) {
                    this.a.b = true;
                    MuteModeService.LIZIZ.removeMuteStatusChangeListener(this);
                }
            }
        });
        if (((Boolean) MLInterceptorMuteVideoSetting.LIZ.getValue()).booleanValue()) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        }
    }
}

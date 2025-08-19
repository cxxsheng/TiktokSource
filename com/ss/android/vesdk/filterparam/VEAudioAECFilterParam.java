package com.ss.android.vesdk.filterparam;

import com.ss.android.ttve.nativePort.TEBundle;

/* loaded from: classes19.dex */
public class VEAudioAECFilterParam extends VEBaseAudioFilterParam {
    public final String a;

    public VEAudioAECFilterParam() {
        this.filterName = "audio acoustic echo cancellation filter";
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseAudioFilterParam, com.ss.android.vesdk.filterparam.VEBaseFilterParam
    public final TEBundle getBundle() {
        TEBundle bundle = super.getBundle();
        bundle.setString("Model", this.a);
        return bundle;
    }

    public VEAudioAECFilterParam(String str) {
        this();
        this.a = str;
    }
}

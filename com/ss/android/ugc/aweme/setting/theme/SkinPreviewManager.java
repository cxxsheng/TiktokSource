package com.ss.android.ugc.aweme.setting.theme;

import X.C511590Jv8;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import kotlin.jvm.internal.ALambdaS896S0100000_12;

/* loaded from: classes5.dex */
public final class SkinPreviewManager extends ViewModel {
    public static final /* synthetic */ int c = 0;
    public final MutableLiveData<Integer> a;
    public View b;

    public SkinPreviewManager() {
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        this.a = mutableLiveData;
        mutableLiveData.setValue(0);
        mutableLiveData.observeForever(new C511590Jv8(new ALambdaS896S0100000_12(this, 799)));
    }
}

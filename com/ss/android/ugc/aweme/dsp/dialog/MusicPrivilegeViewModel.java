package com.ss.android.ugc.aweme.dsp.dialog;

import X.C0W5M;
import X.C1363370lTQ;
import X.C21415518kg;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;

/* loaded from: classes40.dex */
public final class MusicPrivilegeViewModel extends C1363370lTQ implements C0W5M {
    public final MutableLiveData<Integer> c;
    public final LiveData<Integer> d;

    @Override // X.C0W5M
    public final void onFailed(Exception exc) {
    }

    public MusicPrivilegeViewModel() {
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        this.c = mutableLiveData;
        this.d = Transformations.map(mutableLiveData, AFLambdaS356S0000000_4.get$arr$(247));
    }

    public final void Yk1() {
        C21415518kg.LIZ.getClass();
        this.c.postValue(Integer.valueOf(C21415518kg.LIZ().LIZ()));
    }

    @Override // X.C0W5M
    public final void onSuccess(PushSettings pushSettings) {
        Yk1();
    }
}

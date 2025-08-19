package com.bytedance.android.xr.ringtone.ui.viewmodel;

import X.AbstractC374660Efl;
import X.C1DQ2;
import X.C372530EcK;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.music.MusicServiceV2Impl;
import com.ss.android.ugc.aweme.music.model.Music;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes54.dex */
public final class XrRingToneDetailViewModel extends AbstractC374660Efl {
    public static final /* synthetic */ int f = 0;
    public final C1DQ2 c = MusicServiceV2Impl.LIZJ().LJIIIIZZ(null);
    public final MutableLiveData<Music> d;
    public final MutableLiveData e;

    public XrRingToneDetailViewModel() {
        MutableLiveData<Music> mutableLiveData = new MutableLiveData<>();
        this.d = mutableLiveData;
        this.e = mutableLiveData;
    }

    public final void Yk1(String str) {
        if (str == null) {
            this.d.setValue(new Music());
        } else {
            BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain().plus(new C372530EcK(CoroutineExceptionHandler.Key, this)), null, new XrRingToneDetailViewModel$queryDetail$3(this, str, null), 2, null);
        }
    }
}

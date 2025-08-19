package com.ss.android.ugc.aweme.dsp.playpage.queuedialog;

import X.C1363370lTQ;
import X.C2188001AdP;
import X.C2189431Afi;
import X.C2194581Ao1;
import Y.AConsumerS133S0100000_46;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class PlayQueueDialogViewModel extends C1363370lTQ {
    public DspPlaylist c;
    public MutableLiveData<List<C2194581Ao1>> d = new MutableLiveData<>();
    public MutableLiveData<C2194581Ao1> e = new MutableLiveData<>();
    public MutableLiveData<List<C2194581Ao1>> f = new MutableLiveData<>();
    public MutableLiveData<String> g = new MutableLiveData<>();
    public MutableLiveData<Boolean> h = new MutableLiveData<>();
    public MutableLiveData<Object> i = new MutableLiveData<>();
    public MutableLiveData<Unit> j = new MutableLiveData<>();

    public final void Zk1(C2188001AdP loadParam) {
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(loadParam, "loadParam");
        DspPlaylist dspPlaylist = this.c;
        if (dspPlaylist != null && (disposableSubscribe = dspPlaylist.LJI().LIZJ(loadParam).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 367), 62), new AConsumerS133S0100000_46((Function1) new ALambdaS911S0100000_27(this, 38), 62))) != null) {
            C2189431Afi.LIZ(disposableSubscribe, this);
        }
    }

    public final void Yk1(C2194581Ao1 dataSource, C2194581Ao1 c2194581Ao1) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        DspPlaylist dspPlaylist = this.c;
        if (dspPlaylist != null) {
            dspPlaylist.LJII().remove(dataSource);
            dspPlaylist.LIZJ.remove(dataSource);
            if (c2194581Ao1 != null) {
                dspPlaylist.LIZ(dspPlaylist.LJIILIIL(c2194581Ao1));
            }
            this.e.postValue(dataSource);
        }
    }
}

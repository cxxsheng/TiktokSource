package com.ss.android.ugc.aweme.teen.albumfeed.viewmodel;

import X.C1312150k8o;
import Y.AConsumerS115S0100000_28;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.TeenAlbumStatus;
import com.ss.android.ugc.aweme.teen.albumfeed.api.TeenAlbumApi;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS912S0100000_28;

/* loaded from: classes22.dex */
public final class TeenAlbumActivityVM extends ViewModel {
    public static final /* synthetic */ int q = 0;
    public String c;
    public boolean d;
    public int e;
    public long f;
    public String g;
    public boolean h;
    public C1312150k8o i;
    public int k;
    public String a = "";
    public final MutableLiveData<TeenAlbumInfo> b = new MutableLiveData<>();
    public final MutableLiveData<Integer> j = new MutableLiveData<>();
    public final MutableLiveData<Boolean> l = new MutableLiveData<>();

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Boolean> f12903m = new MutableLiveData<>();
    public final MutableLiveData<Boolean> n = new MutableLiveData<>();
    public final MutableLiveData<Boolean> o = new MutableLiveData<>();
    public final MutableLiveData<Boolean> p = new MutableLiveData<>();

    public final void Zk1() {
        Lazy lazy = TeenAlbumApi.LIZ;
        String str = this.g;
        if (str == null) {
            str = "";
        }
        ((TeenAlbumApi.ITeenAlbumApi) TeenAlbumApi.LIZIZ.getValue()).fetchAlbumInfo(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 404), 102), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 405), 102));
    }

    public final TeenAlbumStatus Yk1(TeenAlbumStatus teenAlbumStatus) {
        TeenAlbumStatus teenAlbumStatusCopy;
        int i = this.e;
        if (i > 0) {
            if (teenAlbumStatus != null) {
                TeenAlbumStatus teenAlbumStatusCopy2 = teenAlbumStatus.copy(Integer.valueOf(i), Integer.valueOf(this.e), teenAlbumStatus.totalEpisode, Long.valueOf(this.f), teenAlbumStatus.playTimes);
                if (teenAlbumStatusCopy2 != null) {
                    return teenAlbumStatusCopy2;
                }
            }
            return new TeenAlbumStatus(Integer.valueOf(this.e), Integer.valueOf(this.e), 0, Long.valueOf(this.f), 0L);
        }
        if (teenAlbumStatus != null && (teenAlbumStatusCopy = teenAlbumStatus.copy(teenAlbumStatus.getRecordEpisode(), teenAlbumStatus.recordEpisode, teenAlbumStatus.totalEpisode, teenAlbumStatus.recordProgress, teenAlbumStatus.playTimes)) != null) {
            return teenAlbumStatusCopy;
        }
        return new TeenAlbumStatus(0, 0, 0, 0L, 0L);
    }
}

package com.ss.android.ugc.aweme.teen.albumfeed.presenter;

import X.C1306550jzm;
import Y.AActionS589S0100000_28;
import Y.AConsumerS115S0100000_28;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.TeenAlbumStatus;
import com.ss.android.ugc.aweme.teen.albumfeed.api.TeenAlbumApi;
import com.ss.android.ugc.aweme.teen.albumfeed.presenter.EpisodeChoosePanelViewModel;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class EpisodeChoosePanelViewModel extends ViewModel {
    public static final /* synthetic */ int n = 0;
    public final TeenAlbumInfo a;
    public List<Aweme> b;
    public final MutableLiveData<Integer> c;
    public final MutableLiveData<Integer> d;
    public final MutableLiveData<Integer> e;
    public final MutableLiveData<Integer> f;
    public Disposable g;
    public int h;
    public int i;
    public boolean j;
    public final int k;
    public final List<Aweme> l;

    /* renamed from: m, reason: collision with root package name */
    public int f12892m;

    public final boolean al1() {
        if (this.h > 0) {
            return true;
        }
        return false;
    }

    public EpisodeChoosePanelViewModel(TeenAlbumInfo albumInfo) {
        int iIntValue;
        Integer totalEpisode;
        Intrinsics.checkNotNullParameter(albumInfo, "albumInfo");
        this.a = albumInfo;
        this.b = new ArrayList();
        this.c = new MutableLiveData<>();
        this.d = new MutableLiveData<>();
        this.e = new MutableLiveData<>();
        this.f = new MutableLiveData<>();
        this.j = true;
        TeenAlbumStatus status = albumInfo.getStatus();
        if (status != null && (totalEpisode = status.getTotalEpisode()) != null) {
            iIntValue = totalEpisode.intValue();
        } else {
            iIntValue = 0;
        }
        this.k = iIntValue;
        ArrayList arrayList = new ArrayList(iIntValue);
        for (int i = 0; i < iIntValue; i++) {
            arrayList.add(null);
        }
        this.l = arrayList;
    }

    public final void bl1(final C1306550jzm c1306550jzm) {
        if (c1306550jzm.LIZ().length() == 0) {
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(UiExtKt.LJI())) {
            ThreadUtils.LIZJ(1000L, new Runnable() { // from class: X.0jzp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.cl1(c1306550jzm.LIZJ, -2, 0);
                }
            });
            return;
        }
        int i = c1306550jzm.LIZJ;
        if (i == 0) {
            i = 2;
        }
        Lazy lazy = TeenAlbumApi.LIZ;
        this.g = TeenAlbumApi.LIZIZ(c1306550jzm.LIZIZ, i, c1306550jzm.LIZLLL, c1306550jzm.LIZ(), false).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doFinally(new AActionS589S0100000_28(this, 2)).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS501S0200000_28(this, c1306550jzm, 75), 97), new AConsumerS115S0100000_28((Function1) new ALambdaS501S0200000_28(this, c1306550jzm, 76), 97));
    }

    public final void Yk1(Integer num, Integer num2, List list) {
        int iIntValue;
        int iIntValue2 = 0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        int iMax = Math.max(0, iIntValue);
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        }
        int iMin = Math.min(iIntValue2, this.k - 1);
        if (list.size() == (iMin - iMax) + 1 && iMax <= iMin) {
            int i = iMax;
            while (true) {
                ((ArrayList) this.l).set(i, list.get(i - iMax));
                if (i != iMin) {
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void cl1(int i, int i2, Integer num) {
        if (num != null && (num.intValue() == 4 || num.intValue() == 3022005)) {
            i2 = -1;
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.e.setValue(Integer.valueOf(i2));
                    return;
                }
                return;
            }
            this.f.setValue(Integer.valueOf(i2));
            return;
        }
        this.d.setValue(Integer.valueOf(i2));
    }

    public final boolean Zk1(int i, int i2, final int i3) {
        ArrayList arrayList = new ArrayList();
        if (i3 == 2) {
            arrayList.addAll(this.b);
        }
        boolean z = false;
        int iMax = Math.max(0, i);
        int iMin = Math.min(i2, this.k - 1);
        if (iMax <= iMin) {
            int i4 = iMax;
            while (true) {
                Object obj = ((ArrayList) this.l).get(i4);
                if (obj == null) {
                    return false;
                }
                arrayList.add(obj);
                if (i4 == iMin) {
                    break;
                }
                i4++;
            }
        }
        if (i3 == 1) {
            arrayList.addAll(this.b);
        } else {
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 == 2) {
                        this.i = iMin + 1;
                        if (iMin < this.k - 1) {
                            z = true;
                        }
                        this.j = z;
                    }
                }
            } else {
                this.h = iMax;
                this.i = iMin + 1;
                if (iMin < this.k - 1) {
                    z = true;
                }
                this.j = z;
            }
            this.b = arrayList;
            ThreadUtils.LIZJ(100L, new Runnable() { // from class: X.0jzo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.cl1(i3, 0, 0);
                    if (i3 == 0) {
                        EpisodeChoosePanelViewModel episodeChoosePanelViewModel = this.a;
                        episodeChoosePanelViewModel.c.setValue(Integer.valueOf(episodeChoosePanelViewModel.al1() ? 1 : 0));
                    }
                }
            });
            return true;
        }
        this.h = iMax;
        this.b = arrayList;
        ThreadUtils.LIZJ(100L, new Runnable() { // from class: X.0jzo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.cl1(i3, 0, 0);
                if (i3 == 0) {
                    EpisodeChoosePanelViewModel episodeChoosePanelViewModel = this.a;
                    episodeChoosePanelViewModel.c.setValue(Integer.valueOf(episodeChoosePanelViewModel.al1() ? 1 : 0));
                }
            }
        });
        return true;
    }
}

package com.ss.android.ugc.aweme.music.viewmodel;

import X.AbstractC1337150kn8;
import X.C1289380jY5;
import X.C1337140kn7;
import X.C1337590knq;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

/* loaded from: classes22.dex */
public final class MusicDetailPlayerVM extends ViewModel implements ByteXGenericLifecycleObserver {
    public final MutableLiveData<AbstractC1337150kn8> a;
    public final MutableLiveData<Long> b;
    public final MutableLiveData<Long> c;
    public MusicDetailFragmentData d;
    public Music e;
    public boolean f;
    public boolean g;
    public boolean h;
    public final Lazy i;

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        this.g = true;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    public final IMusicListPlayerController Yk1() {
        return (IMusicListPlayerController) this.i.getValue();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Yk1().detach();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        C1337590knq.LIZ();
        stopPlay();
        this.g = false;
    }

    public final void stopPlay() {
        C1289380jY5.LJFF(3, "music", "preview", null);
        Yk1().pause();
        this.a.setValue(C1337140kn7.LIZ);
    }

    public MusicDetailPlayerVM() {
        MutableLiveData<AbstractC1337150kn8> mutableLiveData = new MutableLiveData<>();
        this.a = mutableLiveData;
        MutableLiveData<Long> mutableLiveData2 = new MutableLiveData<>();
        this.b = mutableLiveData2;
        MutableLiveData<Long> mutableLiveData3 = new MutableLiveData<>();
        this.c = mutableLiveData3;
        this.h = true;
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(444));
        mutableLiveData.setValue(new AbstractC1337150kn8() { // from class: X.0kn9
        });
        mutableLiveData2.setValue(0L);
        mutableLiveData3.setValue(0L);
    }

    public final void Zk1(boolean z) {
        Music music = this.e;
        if (music == null) {
            return;
        }
        long j = music.trendMusicStartTime;
        if (z) {
            this.b.setValue(Long.valueOf(j));
        }
        Yk1().LIZIZ(music.trendMusicStartTime, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void al1(androidx.fragment.app.FragmentActivity r11, com.ss.android.ugc.aweme.music.model.Music r12, boolean r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.viewmodel.MusicDetailPlayerVM.al1(androidx.fragment.app.FragmentActivity, com.ss.android.ugc.aweme.music.model.Music, boolean, boolean):void");
    }
}

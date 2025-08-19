package com.ss.android.ugc.aweme.trends.viewModel;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

/* loaded from: classes22.dex */
public final class TrendsDetailMusicPlayerViewModel extends ViewModel implements ByteXGenericLifecycleObserver {
    public final MutableLiveData<TrendsDetailPlayState> a;
    public TrendsDetailActivityPageData b;
    public Music c;
    public boolean d;
    public boolean e;
    public final Lazy f;

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        this.d = true;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        stopPlay();
        this.d = false;
    }

    public final IMusicListPlayerController Yk1() {
        return (IMusicListPlayerController) this.f.getValue();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        IMusicListPlayerController iMusicListPlayerControllerYk1 = Yk1();
        if (iMusicListPlayerControllerYk1 != null) {
            iMusicListPlayerControllerYk1.detach();
        }
    }

    public final void stopPlay() {
        IMusicListPlayerController iMusicListPlayerControllerYk1 = Yk1();
        if (iMusicListPlayerControllerYk1 != null) {
            iMusicListPlayerControllerYk1.pause();
        }
        this.a.setValue(TrendsDetailPlayState.STOP);
    }

    public TrendsDetailMusicPlayerViewModel() {
        MutableLiveData<TrendsDetailPlayState> mutableLiveData = new MutableLiveData<>();
        this.a = mutableLiveData;
        this.e = true;
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(704));
        mutableLiveData.setValue(TrendsDetailPlayState.INITIAL);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Zk1(androidx.fragment.app.FragmentActivity r11, com.ss.android.ugc.aweme.music.model.Music r12, boolean r13, boolean r14) {
        /*
            r10 = this;
            boolean r0 = r10.d
            if (r0 == 0) goto Lb7
            if (r12 == 0) goto Lb7
            com.ss.android.ugc.aweme.music.service.IMusicAbilityService r2 = com.ss.android.ugc.aweme.music.service.MusicAbilityServiceImpl.LJ()
            com.ss.android.ugc.aweme.shortvideo.model.MusicModel r1 = r12.convertToMusicModel()
            r4 = 1
            r0 = r14 ^ 1
            boolean r0 = r2.LIZ(r1, r11, r0)
            if (r0 != 0) goto L2d
            r10.c = r12
            r10.stopPlay()
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailPlayState> r1 = r10.a
            com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailPlayState r0 = com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailPlayState.STOP
            r1.setValue(r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils.LIZ
            com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData r1 = r10.b
            java.lang.String r0 = "play"
            com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils.LJIJ(r12, r1, r0)
            return
        L2d:
            com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController r5 = r10.Yk1()
            if (r5 == 0) goto Lb7
            com.ss.android.ugc.aweme.player.queue.PlayMode r0 = com.ss.android.ugc.aweme.player.queue.PlayMode.SEQUENCE
            r3 = 0
            r5.LJIL(r0, r3)
            boolean r0 = r10.e
            if (r0 != 0) goto L49
            com.ss.android.ugc.aweme.music.model.Music r0 = r10.c
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r12)
            if (r0 == 0) goto L49
            r5.resume()
            return
        L49:
            r10.c = r12
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailPlayState> r1 = r10.a
            com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailPlayState r0 = com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailPlayState.PREPARED
            r1.setValue(r0)
            com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController r2 = r10.Yk1()
            if (r2 == 0) goto La4
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r12)
            r2.LJFF(r0)
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            r2.LJFF(r0)
            r9 = 2
            kotlin.Pair[] r6 = new kotlin.Pair[r9]
            com.ss.android.ugc.aweme.music.model.Music r0 = r10.c
            r1 = 0
            if (r0 == 0) goto Lb5
            int r0 = r0.pgcMusicType
            java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
        L74:
            java.lang.String r7 = ""
            if (r8 == 0) goto Lb3
            int r0 = r8.intValue()
            if (r0 != r4) goto Laa
            java.lang.String r8 = "full_song"
        L80:
            java.lang.String r0 = "audio_type"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r8)
            r6[r3] = r0
            com.ss.android.ugc.aweme.music.model.MatchedSongStruct r0 = r12.getMatchedSongStructValid()
            if (r0 == 0) goto L95
            java.lang.String r0 = r0.getSongId()
            if (r0 == 0) goto L95
            r7 = r0
        L95:
            java.lang.String r0 = "meta_song_id"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r7)
            r6[r4] = r0
            java.util.HashMap r0 = kotlin.collections.MapsKt.hashMapOf(r6)
            r2.LJJIIZ(r12, r0, r1)
        La4:
            r5.play()
            r10.e = r3
            return
        Laa:
            int r0 = r8.intValue()
            if (r0 != r9) goto Lb3
            java.lang.String r8 = "clip"
            goto L80
        Lb3:
            r8 = r7
            goto L80
        Lb5:
            r8 = r1
            goto L74
        Lb7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailMusicPlayerViewModel.Zk1(androidx.fragment.app.FragmentActivity, com.ss.android.ugc.aweme.music.model.Music, boolean, boolean):void");
    }
}

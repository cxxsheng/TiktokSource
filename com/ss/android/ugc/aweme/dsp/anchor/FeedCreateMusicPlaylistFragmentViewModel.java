package com.ss.android.ugc.aweme.dsp.anchor;

import X.AbstractC2194381Anh;
import X.C1020003s3;
import X.C1363370lTQ;
import X.C2187861AdB;
import X.C2188011AdQ;
import X.C2188081AdX;
import X.C2189431Afi;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.InterfaceC2190111Ago;
import X.InterfaceC2190901Ai5;
import Y.AActionS604S0100000_46;
import Y.AConsumerS133S0100000_46;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.apibean.PlaylistPicURLStruct;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.DspScene;
import com.ss.android.ugc.aweme.dsp.common.repo.DspRepository;
import com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateResponse;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.MusicPlaylistChangeDispatcher;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.MusicPlaylistSongChangeDispatcher;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.PlaylistChangeActionEnum;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS319S0300000_46;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class FeedCreateMusicPlaylistFragmentViewModel extends C1363370lTQ implements InterfaceC2190111Ago, InterfaceC2190901Ai5 {
    public static final /* synthetic */ int n = 0;
    public AbstractC2194381Anh c;
    public C2187861AdB j;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f9571m;
    public final MutableLiveData<C2187861AdB> d = new MutableLiveData<>();
    public final MutableLiveData<C2187861AdB> e = new MutableLiveData<>();
    public final MutableLiveData<Integer> f = new MutableLiveData<>();
    public final MutableLiveData<Boolean> g = new MutableLiveData<>();
    public final MutableLiveData<Boolean> h = new MutableLiveData<>();
    public final MutableLiveData<List<C2187861AdB>> i = new MutableLiveData<>();
    public String k = "";
    public final User l = AccountProxyService.userService().getCurUser();

    @Override // X.InterfaceC2190111Ago
    public final void ka0(String playlistId, SongListInfo songListInfo, PlaylistChangeActionEnum changeActionEnum) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(songListInfo, "songListInfo");
        Intrinsics.checkNotNullParameter(changeActionEnum, "changeActionEnum");
    }

    @Override // X.C1363370lTQ, androidx.lifecycle.ViewModel
    public final void onCleared() {
        EventBusWrapper.unregister(this);
        C2188081AdX.LIZIZ(this);
        List<? extends C2194581Ao1> list = MusicPlaylistSongChangeDispatcher.LIZ;
        Intrinsics.checkNotNullParameter(this, "listener");
        MusicPlaylistSongChangeDispatcher.LJI().LIZ.remove(this);
        super.onCleared();
    }

    public FeedCreateMusicPlaylistFragmentViewModel() {
        EventBusWrapper.register(this);
        C2188081AdX.LIZ(this);
        List<? extends C2194581Ao1> list = MusicPlaylistSongChangeDispatcher.LIZ;
        MusicPlaylistSongChangeDispatcher.LJI().LIZ(this);
    }

    public final void el1() {
        String cacheKey = this.k;
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        if (C2188011AdQ.LIZIZ != null || C1020003s3.LIZIZ(cacheKey) || C1020003s3.LIZIZ(C2188011AdQ.LIZ) || !Intrinsics.areEqual(C2188011AdQ.LIZ, cacheKey)) {
            C2188011AdQ.LIZ = "";
            C2188011AdQ.LIZIZ = null;
            C2188011AdQ.LIZJ.postValue(C2188011AdQ.LIZLLL());
            C2188011AdQ.LIZLLL.postValue(new ArrayList());
        }
        this.f.postValue(0);
        Disposable disposableSubscribe = DspRepository.LJI(15, 0L, false, DspScene.COLLECT_AND_RECOMMEND_MUSIC.getServerValue(), this.l.getSecUid(), null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, CameraPositionSearchWaitTime.DEFAULT), 34), new AConsumerS133S0100000_46((Function1) new ALambdaS924S0100000_40(this, 48), 34));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C2189431Afi.LIZ(disposableSubscribe, this);
    }

    @Override // X.InterfaceC2190111Ago
    public final void C81(String playlistId) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
    }

    @Override // X.InterfaceC2190901Ai5
    public final void Wi0(String playlistId) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
    }

    public final void cl1(C2187861AdB wrapper) {
        AbstractC2194381Anh abstractC2194381Anh;
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        C2194521Anv c2194521Anv = wrapper.LIZIZ;
        if (c2194521Anv != null && (abstractC2194381Anh = this.c) != null && Intrinsics.areEqual(abstractC2194381Anh.getCurrent(), c2194521Anv) && abstractC2194381Anh.LJIJJLI()) {
            abstractC2194381Anh.pause(null);
        }
    }

    @Override // X.InterfaceC2190901Ai5
    public final void H90(List<C2187861AdB> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(dataList, 10));
        for (C2187861AdB c2187861AdB : dataList) {
            C2187861AdB c2187861AdB2 = new C2187861AdB();
            c2187861AdB2.LIZIZ = c2187861AdB.LIZIZ;
            c2187861AdB2.LIZLLL = c2187861AdB.LIZLLL;
            c2187861AdB2.LJ = c2187861AdB.LJ;
            c2187861AdB2.LJIIIZ = c2187861AdB.LJIIIZ;
            arrayList.add(c2187861AdB2);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C2187861AdB c2187861AdB3 = (C2187861AdB) it.next();
            al1(c2187861AdB3);
            bl1(c2187861AdB3);
        }
    }

    public final void bl1(C2187861AdB data) {
        String mid;
        String mid2;
        MDMediaStruct mDMediaStruct;
        MDMusic music;
        MDMediaStruct mDMediaStruct2;
        MDMusic music2;
        Intrinsics.checkNotNullParameter(data, "data");
        MutableLiveData<List<C2187861AdB>> mutableLiveData = this.i;
        List<C2187861AdB> value = mutableLiveData.getValue();
        List<C2187861AdB> mutableList = null;
        if (value != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : value) {
                C2194521Anv c2194521Anv = ((C2187861AdB) obj).LIZIZ;
                if (c2194521Anv != null && (mDMediaStruct2 = c2194521Anv.LIZ) != null && (music2 = mDMediaStruct2.getMusic()) != null) {
                    mid = music2.getMid();
                } else {
                    mid = null;
                }
                C2194521Anv c2194521Anv2 = data.LIZIZ;
                if (c2194521Anv2 != null && (mDMediaStruct = c2194521Anv2.LIZ) != null && (music = mDMediaStruct.getMusic()) != null) {
                    mid2 = music.getMid();
                } else {
                    mid2 = null;
                }
                if (!Intrinsics.areEqual(mid, mid2)) {
                    arrayList.add(obj);
                }
            }
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        }
        mutableLiveData.postValue(mutableList);
        if (!Intrinsics.areEqual(C2188011AdQ.LIZ, this.k)) {
            String str = this.k;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            C2188011AdQ.LIZ = str;
        }
    }

    public final void dl1(Function0<Unit> function0) {
        String playListId;
        MusicPlaylistCreateResponse musicPlaylistCreateResponse = C2188011AdQ.LIZIZ;
        if (musicPlaylistCreateResponse == null || musicPlaylistCreateResponse.getPlayListId() == null) {
            C2188011AdQ.LIZIZ = null;
            if (function0 != null) {
                function0.invoke();
            }
        }
        MusicPlaylistCreateResponse musicPlaylistCreateResponse2 = C2188011AdQ.LIZIZ;
        if (musicPlaylistCreateResponse2 == null || (playListId = musicPlaylistCreateResponse2.getPlayListId()) == null || this.f9571m != null) {
            return;
        }
        Disposable disposableSubscribe = DspRepository.LJ(playListId, false).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doFinally(new AActionS604S0100000_46(this, 0)).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(function0, (Function0<Unit>) 199), 34), new AConsumerS133S0100000_46((Function1) AFLambdaS383S0000000_25.get$arr$(297), 34));
        this.f9571m = disposableSubscribe;
        if (disposableSubscribe != null) {
            C2189431Afi.LIZ(disposableSubscribe, this);
        }
    }

    public final void Zk1(boolean z) {
        String mid;
        String mid2;
        MDMediaStruct mDMediaStruct;
        MDMusic music;
        C2194521Anv c2194521Anv;
        MDMediaStruct mDMediaStruct2;
        MDMusic music2;
        Object next;
        String mid3;
        String mid4;
        MDMediaStruct mDMediaStruct3;
        MDMusic music3;
        C2194521Anv c2194521Anv2;
        MDMediaStruct mDMediaStruct4;
        MDMusic music4;
        List<C2187861AdB> value = C2188011AdQ.LIZLLL.getValue();
        Object obj = null;
        if (value != null) {
            Iterator<T> it = value.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    C2187861AdB c2187861AdB = (C2187861AdB) next;
                    C2187861AdB c2187861AdB2 = this.j;
                    if (c2187861AdB2 != null && (c2194521Anv2 = c2187861AdB2.LIZIZ) != null && (mDMediaStruct4 = c2194521Anv2.LIZ) != null && (music4 = mDMediaStruct4.getMusic()) != null) {
                        mid3 = music4.getMid();
                    } else {
                        mid3 = null;
                    }
                    C2194521Anv c2194521Anv3 = c2187861AdB.LIZIZ;
                    if (c2194521Anv3 != null && (mDMediaStruct3 = c2194521Anv3.LIZ) != null && (music3 = mDMediaStruct3.getMusic()) != null) {
                        mid4 = music3.getMid();
                    } else {
                        mid4 = null;
                    }
                    if (Intrinsics.areEqual(mid3, mid4)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C2187861AdB c2187861AdB3 = (C2187861AdB) next;
            if (c2187861AdB3 != null && c2187861AdB3.LIZJ != z) {
                c2187861AdB3.LIZJ = z;
                this.d.setValue(c2187861AdB3);
            }
        }
        List<C2187861AdB> value2 = this.i.getValue();
        if (value2 != null) {
            Iterator<T> it2 = value2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                C2187861AdB c2187861AdB4 = (C2187861AdB) next2;
                C2187861AdB c2187861AdB5 = this.j;
                if (c2187861AdB5 != null && (c2194521Anv = c2187861AdB5.LIZIZ) != null && (mDMediaStruct2 = c2194521Anv.LIZ) != null && (music2 = mDMediaStruct2.getMusic()) != null) {
                    mid = music2.getMid();
                } else {
                    mid = null;
                }
                C2194521Anv c2194521Anv4 = c2187861AdB4.LIZIZ;
                if (c2194521Anv4 != null && (mDMediaStruct = c2194521Anv4.LIZ) != null && (music = mDMediaStruct.getMusic()) != null) {
                    mid2 = music.getMid();
                } else {
                    mid2 = null;
                }
                if (Intrinsics.areEqual(mid, mid2)) {
                    obj = next2;
                    break;
                }
            }
            C2187861AdB c2187861AdB6 = (C2187861AdB) obj;
            if (c2187861AdB6 != null && c2187861AdB6.LIZJ != z) {
                c2187861AdB6.LIZJ = z;
                this.e.setValue(c2187861AdB6);
            }
        }
    }

    @Override // X.InterfaceC2190901Ai5
    public final void qn(List<String> sortedData) {
        List<C2187861AdB> value;
        String mid;
        String mid2;
        String coverUrl;
        MDMediaStruct mDMediaStruct;
        MDMusic music;
        MDMediaStruct mDMediaStruct2;
        MDMusic music2;
        String mid3;
        MDMediaStruct mDMediaStruct3;
        MDMusic music3;
        Intrinsics.checkNotNullParameter(sortedData, "sortedData");
        if (!sortedData.isEmpty() && (value = C2188011AdQ.LIZLLL.getValue()) != null && !value.isEmpty()) {
            C2187861AdB c2187861AdB = (C2187861AdB) CollectionsKt___CollectionsKt.first((List) value);
            ArrayList arrayList = new ArrayList();
            for (Object obj : sortedData) {
                Iterator<T> it = value.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        C2194521Anv c2194521Anv = ((C2187861AdB) next).LIZIZ;
                        if (c2194521Anv != null && (mDMediaStruct3 = c2194521Anv.LIZ) != null && (music3 = mDMediaStruct3.getMusic()) != null) {
                            mid3 = music3.getMid();
                        } else {
                            mid3 = null;
                        }
                        if (Intrinsics.areEqual(mid3, obj)) {
                            if (next != null) {
                                arrayList.add(next);
                            }
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                C2187861AdB c2187861AdB2 = (C2187861AdB) CollectionsKt___CollectionsKt.first((List) arrayList);
                C2194521Anv c2194521Anv2 = c2187861AdB.LIZIZ;
                if (c2194521Anv2 != null && (mDMediaStruct2 = c2194521Anv2.LIZ) != null && (music2 = mDMediaStruct2.getMusic()) != null) {
                    mid = music2.getMid();
                } else {
                    mid = null;
                }
                C2194521Anv c2194521Anv3 = c2187861AdB2.LIZIZ;
                if (c2194521Anv3 != null && (mDMediaStruct = c2194521Anv3.LIZ) != null && (music = mDMediaStruct.getMusic()) != null) {
                    mid2 = music.getMid();
                } else {
                    mid2 = null;
                }
                if (!Intrinsics.areEqual(mid, mid2) && C2188011AdQ.LIZ()) {
                    Lazy lazy = MusicPlaylistChangeDispatcher.LIZ;
                    SongListInfo value2 = C2188011AdQ.LIZJ.getValue();
                    if (value2 == null) {
                        value2 = C2188011AdQ.LIZLLL();
                    }
                    String[] strArr = new String[1];
                    C2194521Anv c2194521Anv4 = c2187861AdB2.LIZIZ;
                    if (c2194521Anv4 != null) {
                        coverUrl = c2194521Anv4.getCoverUrl();
                    } else {
                        coverUrl = null;
                    }
                    strArr[0] = coverUrl;
                    value2.setPicUrl(new PlaylistPicURLStruct(CollectionsKt__CollectionsKt.mutableListOf(strArr), null));
                    MusicPlaylistChangeDispatcher.LIZ("kTempMusicPlaylistID", value2, PlaylistChangeActionEnum.COVER_CHANGE);
                }
                C2188011AdQ.LIZLLL.postValue(arrayList);
            }
        }
    }

    @Override // X.InterfaceC2190901Ai5
    public final void Io(List<? extends C2194521Anv> dataList) {
        Object next;
        boolean z;
        List<C2187861AdB> mutableList;
        boolean z2;
        String coverUrl;
        String mid;
        MDMediaStruct mDMediaStruct;
        MDMusic music;
        String mid2;
        C2187861AdB c2187861AdB;
        C2194521Anv c2194521Anv;
        MDMediaStruct mDMediaStruct2;
        MDMusic music2;
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Iterator<T> it = dataList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C2194581Ao1 c2194581Ao1 = (C2194581Ao1) next;
                List<C2187861AdB> value = C2188011AdQ.LIZLLL.getValue();
                if (value != null && (c2187861AdB = (C2187861AdB) CollectionsKt___CollectionsKt.first((List) value)) != null && (c2194521Anv = c2187861AdB.LIZIZ) != null && (mDMediaStruct2 = c2194521Anv.LIZ) != null && (music2 = mDMediaStruct2.getMusic()) != null) {
                    mid2 = music2.getMid();
                } else {
                    mid2 = null;
                }
                if (Intrinsics.areEqual(mid2, c2194581Ao1.getId())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next != null) {
            z = true;
        } else {
            z = false;
        }
        List<C2187861AdB> value2 = C2188011AdQ.LIZLLL.getValue();
        if (value2 != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : value2) {
                C2187861AdB c2187861AdB2 = (C2187861AdB) obj;
                Iterator<T> it2 = dataList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    C2194581Ao1 c2194581Ao12 = (C2194581Ao1) next2;
                    C2194521Anv c2194521Anv2 = c2187861AdB2.LIZIZ;
                    if (c2194521Anv2 != null && (mDMediaStruct = c2194521Anv2.LIZ) != null && (music = mDMediaStruct.getMusic()) != null) {
                        mid = music.getMid();
                    } else {
                        mid = null;
                    }
                    if (Intrinsics.areEqual(mid, c2194581Ao12.getId())) {
                        if (next2 == null) {
                        }
                    }
                }
                arrayList.add(obj);
            }
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        } else {
            mutableList = null;
        }
        SongListInfo value3 = C2188011AdQ.LIZJ.getValue();
        C2188011AdQ.LIZLLL.postValue(mutableList);
        if (z && C2188011AdQ.LIZ()) {
            if (mutableList != null && !mutableList.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                Lazy lazy = MusicPlaylistChangeDispatcher.LIZ;
                if (value3 == null) {
                    value3 = C2188011AdQ.LIZLLL();
                }
                value3.setPicUrl(new PlaylistPicURLStruct(CollectionsKt__CollectionsKt.arrayListOf(""), null));
                MusicPlaylistChangeDispatcher.LIZ("kTempMusicPlaylistID", value3, PlaylistChangeActionEnum.COVER_CHANGE);
                return;
            }
            Lazy lazy2 = MusicPlaylistChangeDispatcher.LIZ;
            if (value3 == null) {
                value3 = C2188011AdQ.LIZLLL();
            }
            String[] strArr = new String[1];
            C2194521Anv c2194521Anv3 = ((C2187861AdB) CollectionsKt___CollectionsKt.first((List) mutableList)).LIZIZ;
            if (c2194521Anv3 != null) {
                coverUrl = c2194521Anv3.getCoverUrl();
            } else {
                coverUrl = null;
            }
            strArr[0] = coverUrl;
            value3.setPicUrl(new PlaylistPicURLStruct(CollectionsKt__CollectionsKt.mutableListOf(strArr), null));
            MusicPlaylistChangeDispatcher.LIZ("kTempMusicPlaylistID", value3, PlaylistChangeActionEnum.COVER_CHANGE);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x0101, code lost:
    
        r1 = X.C2188011AdQ.LIZLLL;
        r0 = new java.util.ArrayList();
        r10.LIZ = true;
        r10.LIZJ = false;
        r0.add(r10);
        r0.addAll(r2);
        r1.postValue(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void al1(X.C2187861AdB r10) {
        /*
            Method dump skipped, instructions count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.anchor.FeedCreateMusicPlaylistFragmentViewModel.al1(X.1AdB):void");
    }

    @Override // X.InterfaceC2190901Ai5
    public final void R71(String playlistId, List<? extends C2194581Ao1> dataList) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
    }

    @Override // X.InterfaceC2190111Ago
    public final void iV0(String playlistId, SongListInfo playlistHeadBean) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(playlistHeadBean, "playlistHeadBean");
    }

    @Override // X.InterfaceC2190901Ai5
    public final void yK0(String playlistId, List<? extends C2194581Ao1> dataList) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
    }

    public final void Yk1(Function1<? super MusicPlaylistCreateResponse, Unit> doOnSuccess, Function1<? super String, Unit> doOnFail) {
        Intrinsics.checkNotNullParameter(doOnSuccess, "doOnSuccess");
        Intrinsics.checkNotNullParameter(doOnFail, "doOnFail");
        this.g.postValue(Boolean.TRUE);
        dl1(new ALambdaS319S0300000_46(this, (FeedCreateMusicPlaylistFragmentViewModel) doOnSuccess, (Function1<? super MusicPlaylistCreateResponse, Unit>) doOnFail, (Function1<? super String, Unit>) 3));
    }

    @Override // X.InterfaceC2190111Ago
    public final void Hv0(SongListInfo songListInfo, PlaylistChangeActionEnum changeActionEnum) {
        Intrinsics.checkNotNullParameter(songListInfo, "songListInfo");
        Intrinsics.checkNotNullParameter(changeActionEnum, "changeActionEnum");
        C2188011AdQ.LIZJ.postValue(songListInfo);
        if (!Intrinsics.areEqual(C2188011AdQ.LIZ, this.k)) {
            String str = this.k;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            C2188011AdQ.LIZ = str;
        }
    }
}

package com.ss.android.ugc.aweme.choosemusic.fragment;

import X.C2239641CeV;
import Y.AConsumerS135S0100000_48;
import android.util.LongSparseArray;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.music.MusicServiceV2Impl;
import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicLyricRequest;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;

/* loaded from: classes44.dex */
public final class LyricChooseMusicDataModel extends ViewModel {
    public static final /* synthetic */ int l = 0;
    public ChooseMusicLyricRequest a;
    public MusicBuzModel b;
    public CurMusicFrom c;
    public MusicBuzModel d;
    public MusicBuzModel e;
    public final LinkedList<Object> f;
    public final C2239641CeV g;
    public Disposable h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CurMusicFrom {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CurMusicFrom[] $VALUES;
        public static final CurMusicFrom Recommend;
        public static final CurMusicFrom Search;
        public static final CurMusicFrom Unknown;

        public static EnumEntries<CurMusicFrom> getEntries() {
            return $ENTRIES;
        }

        public static CurMusicFrom[] values() {
            return (CurMusicFrom[]) $VALUES.clone();
        }

        static {
            CurMusicFrom curMusicFrom = new CurMusicFrom("Unknown", 0);
            Unknown = curMusicFrom;
            CurMusicFrom curMusicFrom2 = new CurMusicFrom("Recommend", 1);
            Recommend = curMusicFrom2;
            CurMusicFrom curMusicFrom3 = new CurMusicFrom("Search", 2);
            Search = curMusicFrom3;
            CurMusicFrom[] curMusicFromArr = {curMusicFrom, curMusicFrom2, curMusicFrom3};
            $VALUES = curMusicFromArr;
            $ENTRIES = EnumEntriesKt.enumEntries(curMusicFromArr);
        }

        public static CurMusicFrom valueOf(String str) {
            return (CurMusicFrom) Enum.valueOf(CurMusicFrom.class, str);
        }

        public CurMusicFrom(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LoadingState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LoadingState[] $VALUES;
        public static final LoadingState Error;
        public static final LoadingState Loading;
        public static final LoadingState None;

        public static EnumEntries<LoadingState> getEntries() {
            return $ENTRIES;
        }

        public static LoadingState[] values() {
            return (LoadingState[]) $VALUES.clone();
        }

        static {
            LoadingState loadingState = new LoadingState("Loading", 0);
            Loading = loadingState;
            LoadingState loadingState2 = new LoadingState("None", 1);
            None = loadingState2;
            LoadingState loadingState3 = new LoadingState("Error", 2);
            Error = loadingState3;
            LoadingState[] loadingStateArr = {loadingState, loadingState2, loadingState3};
            $VALUES = loadingStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(loadingStateArr);
        }

        public static LoadingState valueOf(String str) {
            return (LoadingState) Enum.valueOf(LoadingState.class, str);
        }

        public LoadingState(String str, int i) {
        }
    }

    public final MutableLiveData<LinkedList<Object>> Zk1() {
        return (MutableLiveData) this.j.getValue();
    }

    public LyricChooseMusicDataModel() {
        new LongSparseArray();
        this.c = CurMusicFrom.Unknown;
        this.f = new LinkedList<>();
        this.g = new C2239641CeV();
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(289));
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(210));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(63));
    }

    public final void Yk1() {
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        this.g.getClass();
        ((LiveData) this.i.getValue()).setValue(LoadingState.Loading);
        this.g.getClass();
        this.h = MusicServiceV2Impl.LIZJ().LJJIII().LJIIIZ().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 57), 13), new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 58), 13));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void al1(com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r13, int r14, boolean r15, java.lang.String r16, java.lang.String r17) {
        /*
            r12 = this;
            com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r0 = r12.e
            r10 = 0
            r1 = r13
            if (r0 == 0) goto L3c
            if (r1 != 0) goto L3c
            com.ss.android.ugc.aweme.music.dependencies.IMusicInternalService r0 = X.C1234190i74.LIZ
            X.1DNW r3 = r0.LJFF()
            java.lang.String r4 = "lyric_change_music_page"
            com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r0 = r12.e
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.ugc.aweme.music.model.Music r0 = r0.getMusic()
            java.lang.String r5 = r0.getMid()
            com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicLyricRequest r0 = r12.a
            java.lang.String r2 = "request"
            if (r0 != 0) goto L27
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r0 = r10
        L27:
            java.lang.String r6 = r0.getShootWay()
            com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicLyricRequest r0 = r12.a
            if (r0 != 0) goto L33
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r0 = r10
        L33:
            java.lang.String r7 = r0.getCreationId()
            r8 = r10
            r9 = r10
            r3.LJJIJL(r4, r5, r6, r7, r8, r9)
        L3c:
            r12.e = r1
            com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicDResult r3 = new com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicDResult
            r3.<init>()
            r3.setSelectMusic(r1)
            r0 = r14
            r3.setStartTime(r0)
            r0 = r15
            r3.setLoopSwitchOn(r0)
            r0 = r16
            r3.setMusicOrigin(r0)
            r5 = r17
            if (r5 == 0) goto L9d
            com.ss.ugc.aweme.creative.SearchParams r4 = new com.ss.ugc.aweme.creative.SearchParams
            if (r1 == 0) goto L99
            java.lang.String r6 = r1.getDocId()
            java.lang.String r7 = r1.getListItemId()
            java.lang.String r8 = r1.getTokenType()
            if (r8 != 0) goto L77
            java.lang.String r2 = r1.getAddType()
        L6d:
            java.lang.String r0 = "video"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L96
            java.lang.String r8 = "music_with_video"
        L77:
            if (r1 == 0) goto L94
            java.lang.String r9 = r1.getSearchKeyWords()
            java.lang.String r10 = r1.getSearchEnterFrom()
        L81:
            r11 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            r3.setSearchParams(r4)
        L88:
            kotlin.Lazy r0 = r12.k
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.LiveData r0 = (androidx.lifecycle.LiveData) r0
            r0.setValue(r3)
            return
        L94:
            r9 = r10
            goto L81
        L96:
            java.lang.String r8 = "music"
            goto L77
        L99:
            r6 = r10
            r7 = r10
            r2 = r10
            goto L6d
        L9d:
            r3.setSearchParams(r10)
            goto L88
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.choosemusic.fragment.LyricChooseMusicDataModel.al1(com.ss.android.ugc.aweme.music.new_model.MusicBuzModel, int, boolean, java.lang.String, java.lang.String):void");
    }
}

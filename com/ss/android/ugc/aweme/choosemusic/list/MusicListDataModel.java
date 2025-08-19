package com.ss.android.ugc.aweme.choosemusic.list;

import X.C2251861CyD;
import Y.AConsumerS135S0100000_48;
import Y.AFunctionS479S0100000_48;
import android.util.LongSparseArray;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.dsp.DspApiHelper;
import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicRequest;
import com.ss.android.ugc.aweme.music.network.MusicApiService;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import io.reactivex.Observable;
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
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MusicListDataModel extends ViewModel {
    public MusicListRequest b;
    public boolean c;
    public MusicBuzModel d;
    public MusicBuzModel e;
    public Disposable h;
    public Disposable i;
    public final LongSparseArray<MusicBuzModel> a = new LongSparseArray<>();
    public final LinkedList<Object> f = new LinkedList<>();
    public final C2251861CyD g = new C2251861CyD(this);
    public final Lazy j = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(291));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(216));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(70));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LoadMoreState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LoadMoreState[] $VALUES;
        public static final LoadMoreState Empty;
        public static final LoadMoreState Loading;
        public static final LoadMoreState None;

        public static EnumEntries<LoadMoreState> getEntries() {
            return $ENTRIES;
        }

        public static LoadMoreState[] values() {
            return (LoadMoreState[]) $VALUES.clone();
        }

        static {
            LoadMoreState loadMoreState = new LoadMoreState("Loading", 0);
            Loading = loadMoreState;
            LoadMoreState loadMoreState2 = new LoadMoreState("None", 1);
            None = loadMoreState2;
            LoadMoreState loadMoreState3 = new LoadMoreState("Empty", 2);
            Empty = loadMoreState3;
            LoadMoreState[] loadMoreStateArr = {loadMoreState, loadMoreState2, loadMoreState3};
            $VALUES = loadMoreStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(loadMoreStateArr);
        }

        public static LoadMoreState valueOf(String str) {
            return (LoadMoreState) Enum.valueOf(LoadMoreState.class, str);
        }

        public LoadMoreState(String str, int i) {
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
        return (MutableLiveData) this.k.getValue();
    }

    public final MutableLiveData<LoadMoreState> al1() {
        return (MutableLiveData) this.l.getValue();
    }

    public final MusicListRequest cl1() {
        MusicListRequest musicListRequest = this.b;
        if (musicListRequest != null) {
            return musicListRequest;
        }
        Intrinsics.throwUninitializedPropertyAccessException("request");
        return null;
    }

    public final void Yk1() {
        Observable observableLJI;
        String contentType;
        String enterFrom;
        Integer numValueOf;
        String playlistId;
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.i;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.g.LIZ = true;
        ((LiveData) this.j.getValue()).setValue(LoadingState.Loading);
        al1().setValue(LoadMoreState.None);
        String creationId = null;
        if (Intrinsics.areEqual(cl1().getMusicClassId(), "playlist_mc_id")) {
            ChooseMusicRequest chooseMusicRequest = cl1().getChooseMusicRequest();
            if (chooseMusicRequest == null || (playlistId = chooseMusicRequest.getPlaylistId()) == null) {
                playlistId = "";
            }
            observableLJI = bl1(0L, playlistId);
        } else if (this.c) {
            Lazy lazy = MusicApiService.LIZ;
            ChooseMusicRequest chooseMusicRequest2 = cl1().getChooseMusicRequest();
            if (chooseMusicRequest2 != null) {
                contentType = chooseMusicRequest2.getContentType();
            } else {
                contentType = null;
            }
            ChooseMusicRequest chooseMusicRequest3 = cl1().getChooseMusicRequest();
            if (chooseMusicRequest3 != null) {
                enterFrom = chooseMusicRequest3.getEnterFrom();
            } else {
                enterFrom = null;
            }
            if (Intrinsics.areEqual(enterFrom, "video_shoot_page")) {
                numValueOf = Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT);
            } else if (Intrinsics.areEqual(enterFrom, "video_edit_page")) {
                numValueOf = 102;
            } else {
                numValueOf = null;
            }
            ChooseMusicRequest chooseMusicRequest4 = cl1().getChooseMusicRequest();
            if (chooseMusicRequest4 != null) {
                creationId = chooseMusicRequest4.getCreationId();
            }
            observableLJI = MusicApiService.LIZIZ(0, contentType, numValueOf, creationId, 256);
        } else {
            Lazy lazy2 = MusicApiService.LIZ;
            observableLJI = MusicApiService.LJI(0, 20, cl1().getMusicClassId());
        }
        this.h = observableLJI.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 65), 16), new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 66), 16));
    }

    public static Observable bl1(long j, String str) {
        Observable map = DspApiHelper.createIDspApiHelperbyMonsterPlugin(false).LIZ(str, j).map(new AFunctionS479S0100000_48((Function1) AFLambdaS405S0000000_46.get$arr$(104), 5));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}

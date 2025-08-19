package com.ss.android.ugc.aweme.choosemusic.discoverynew;

import X.C1DOG;
import X.C2259151DNu;
import X.C2259771DQe;
import X.C391070FEw;
import android.util.LongSparseArray;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes44.dex */
public final class NewMusicDiscoveryRepo {
    public String LIZIZ;
    public Job LJFF;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(72));
    public final MutableStateFlow<C391070FEw> LIZJ = StateFlowKt.MutableStateFlow(new C391070FEw(0));
    public final MutableStateFlow<LoadStatus> LIZLLL = StateFlowKt.MutableStateFlow(LoadStatus.SUCCESS);
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 125));
    public final LongSparseArray<MusicBuzModel> LJI = new LongSparseArray<>();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class LoadStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LoadStatus[] $VALUES;
        public static final LoadStatus FAILED;
        public static final LoadStatus LOADING;
        public static final LoadStatus SUCCESS;

        public static EnumEntries<LoadStatus> getEntries() {
            return $ENTRIES;
        }

        public static LoadStatus[] values() {
            return (LoadStatus[]) $VALUES.clone();
        }

        static {
            LoadStatus loadStatus = new LoadStatus("LOADING", 0);
            LOADING = loadStatus;
            LoadStatus loadStatus2 = new LoadStatus("SUCCESS", 1);
            SUCCESS = loadStatus2;
            LoadStatus loadStatus3 = new LoadStatus("FAILED", 2);
            FAILED = loadStatus3;
            LoadStatus[] loadStatusArr = {loadStatus, loadStatus2, loadStatus3};
            $VALUES = loadStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(loadStatusArr);
        }

        public static LoadStatus valueOf(String str) {
            return (LoadStatus) Enum.valueOf(LoadStatus.class, str);
        }

        public LoadStatus(String str, int i) {
        }
    }

    public final MusicBuzModel LIZ(Music music) {
        MusicBuzModel musicBuzModel = this.LJI.get(music.getId());
        if (musicBuzModel == null) {
            MusicBuzModel.Companion.getClass();
            MusicBuzModel musicBuzModelLIZ = C2259771DQe.LIZ(music);
            this.LJI.put(music.getId(), musicBuzModelLIZ);
            return musicBuzModelLIZ;
        }
        MusicBuzModel.Companion.getClass();
        C2259771DQe.LIZJ(musicBuzModel, music);
        return musicBuzModel;
    }

    public final C1DOG LIZIZ(C2259151DNu c2259151DNu) {
        C1DOG c1dog = new C1DOG();
        c1dog.LIZJ = c2259151DNu.LIZ();
        c1dog.LIZ = new LinkedList<>();
        List<Music> listLIZIZ = c2259151DNu.LIZIZ();
        if (listLIZIZ == null) {
            listLIZIZ = CollectionsKt__CollectionsKt.emptyList();
        }
        for (Music music : listLIZIZ) {
            LinkedList<MusicBuzModel> linkedList = c1dog.LIZ;
            if (linkedList != null) {
                Intrinsics.checkNotNull(music);
                linkedList.add(LIZ(music));
            }
        }
        return c1dog;
    }
}

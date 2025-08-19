package com.ss.android.ugc.aweme.tools.infini.music;

import X.AbstractC720850S9g;
import X.InterfaceC383470Ety;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import io.reactivex.Observable;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes10.dex */
public interface InfiniMusicPreloadApi extends InterfaceC383470Ety {
    void EU();

    void JT(String str);

    void KM0();

    Observable<AVMusic> Qp0(String str, String str2);

    AbstractC720850S9g Ve1();

    void eC0(AVMusic aVMusic);

    MutableLiveData kX();

    void lM0();

    void lu(AbstractC720850S9g abstractC720850S9g);

    void m0();

    MutableLiveData tF();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LoadState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LoadState[] $VALUES;
        public static final LoadState CANCEL;
        public static final LoadState FAIL;
        public static final LoadState IDLE;
        public static final LoadState INVALID;
        public static final LoadState INVALID_IN_ADV;
        public static final LoadState LOADED;
        public static final LoadState LOADING;
        public static final LoadState SKIP;
        public static final LoadState SUCCESS;

        public static EnumEntries<LoadState> getEntries() {
            return $ENTRIES;
        }

        public static LoadState[] values() {
            return (LoadState[]) $VALUES.clone();
        }

        static {
            LoadState loadState = new LoadState("IDLE", 0);
            IDLE = loadState;
            LoadState loadState2 = new LoadState("LOADING", 1);
            LOADING = loadState2;
            LoadState loadState3 = new LoadState("SUCCESS", 2);
            SUCCESS = loadState3;
            LoadState loadState4 = new LoadState("FAIL", 3);
            FAIL = loadState4;
            LoadState loadState5 = new LoadState("CANCEL", 4);
            CANCEL = loadState5;
            LoadState loadState6 = new LoadState("INVALID", 5);
            INVALID = loadState6;
            LoadState loadState7 = new LoadState("INVALID_IN_ADV", 6);
            INVALID_IN_ADV = loadState7;
            LoadState loadState8 = new LoadState("SKIP", 7);
            SKIP = loadState8;
            LoadState loadState9 = new LoadState("LOADED", 8);
            LOADED = loadState9;
            LoadState[] loadStateArr = {loadState, loadState2, loadState3, loadState4, loadState5, loadState6, loadState7, loadState8, loadState9};
            $VALUES = loadStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(loadStateArr);
        }

        public static LoadState valueOf(String str) {
            return (LoadState) Enum.valueOf(LoadState.class, str);
        }

        public LoadState(String str, int i) {
        }
    }
}

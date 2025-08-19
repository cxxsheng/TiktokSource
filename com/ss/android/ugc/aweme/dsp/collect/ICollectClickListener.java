package com.ss.android.ugc.aweme.dsp.collect;

import X.C2194521Anv;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes52.dex */
public interface ICollectClickListener {
    void Bn(String str, String str2, String str3, String str4);

    void Kd(SongListInfo songListInfo);

    PlaybackState Lu(C2194521Anv c2194521Anv);

    void UF(SongListInfo songListInfo);

    void Yj(C2194521Anv c2194521Anv);

    void gq(ToMoreEnterMethod toMoreEnterMethod);

    void gs(PlayMode playMode);

    void pG();

    void tM(boolean z);

    void ui(C2194521Anv c2194521Anv);

    boolean useMiniLuna();

    boolean w8();

    void xu(SongListInfo songListInfo);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ToMoreEnterMethod {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ToMoreEnterMethod[] $VALUES;
        public static final ToMoreEnterMethod CLICK;
        public static final ToMoreEnterMethod DRAG_ON_START;
        public final String enterMethod;

        public static EnumEntries<ToMoreEnterMethod> getEntries() {
            return $ENTRIES;
        }

        public final String getEnterMethod() {
            return this.enterMethod;
        }

        public static ToMoreEnterMethod[] values() {
            return (ToMoreEnterMethod[]) $VALUES.clone();
        }

        static {
            ToMoreEnterMethod toMoreEnterMethod = new ToMoreEnterMethod("CLICK", 0, "click");
            CLICK = toMoreEnterMethod;
            ToMoreEnterMethod toMoreEnterMethod2 = new ToMoreEnterMethod("DRAG_ON_START", 1, "drag_on_start");
            DRAG_ON_START = toMoreEnterMethod2;
            ToMoreEnterMethod[] toMoreEnterMethodArr = {toMoreEnterMethod, toMoreEnterMethod2};
            $VALUES = toMoreEnterMethodArr;
            $ENTRIES = EnumEntriesKt.enumEntries(toMoreEnterMethodArr);
        }

        public static ToMoreEnterMethod valueOf(String str) {
            return (ToMoreEnterMethod) Enum.valueOf(ToMoreEnterMethod.class, str);
        }

        public ToMoreEnterMethod(String str, int i, String str2) {
            this.enterMethod = str2;
        }
    }
}

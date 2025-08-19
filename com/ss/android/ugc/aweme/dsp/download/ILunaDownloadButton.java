package com.ss.android.ugc.aweme.dsp.download;

import X.C12PF;
import X.C12X8;
import X.C12Y1;
import X.C2196311Aqo;
import X.C2196411Aqy;
import X.InterfaceC19814112Xo;
import X.InterfaceC19862312gk;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.dsp.luna.LunaApkInfo;
import com.ss.android.ugc.aweme.dsp.luna.LunaDownloadButton;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes35.dex */
public interface ILunaDownloadButton extends InterfaceC19862312gk {
    LunaDownloadButton LIZ();

    void LIZIZ(ViewGroup viewGroup, Function1<? super String, Unit> function1);

    void LIZJ(Function1<? super Boolean, Unit> function1);

    DownloadState LJ(DownloadState downloadState, C12PF c12pf);

    void LJII(GuideSceneStyle guideSceneStyle, C12Y1 c12y1, C2196411Aqy c2196411Aqy, Boolean bool);

    DownloadState getButtonState();

    Function0<Unit> getOnDestroyAction();

    void setGuideZlinkParams(C12X8 c12x8);

    void setLifecycleOwner(LifecycleOwner lifecycleOwner);

    void setLogParams(C2196311Aqo c2196311Aqo);

    void setLunaGuideAction(Function0<Unit> function0);

    void setLunaGuideExecutor(InterfaceC19814112Xo interfaceC19814112Xo);

    void setResponseRealLunaApkInfo(LunaApkInfo lunaApkInfo);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DownloadState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DownloadState[] $VALUES;
        public static final DownloadState DISABLE_DEFAULT;
        public static final DownloadState DISABLE_FOROCE;
        public static final DownloadState DISABLE_READY;
        public static final DownloadState GONE;
        public static final DownloadState GUIDE_TO_LUNA;
        public static final DownloadState INSTALLING;
        public static final DownloadState IN_PROGRESS;
        public static final DownloadState PAUSE;
        public static final DownloadState PERFORM_INSTALL;
        public static final DownloadState READY;
        public static final DownloadState RESUME_AND_NEW_DIALOG;
        public static final DownloadState RETRY_DOWNLOAD;

        public static EnumEntries<DownloadState> getEntries() {
            return $ENTRIES;
        }

        public static DownloadState[] values() {
            return (DownloadState[]) $VALUES.clone();
        }

        static {
            DownloadState downloadState = new DownloadState("GONE", 0);
            GONE = downloadState;
            DownloadState downloadState2 = new DownloadState("DISABLE_READY", 1);
            DISABLE_READY = downloadState2;
            DownloadState downloadState3 = new DownloadState("DISABLE_DEFAULT", 2);
            DISABLE_DEFAULT = downloadState3;
            DownloadState downloadState4 = new DownloadState("DISABLE_FOROCE", 3);
            DISABLE_FOROCE = downloadState4;
            DownloadState downloadState5 = new DownloadState("READY", 4);
            READY = downloadState5;
            DownloadState downloadState6 = new DownloadState("RESUME_AND_NEW_DIALOG", 5);
            RESUME_AND_NEW_DIALOG = downloadState6;
            DownloadState downloadState7 = new DownloadState("PAUSE", 6);
            PAUSE = downloadState7;
            DownloadState downloadState8 = new DownloadState("RETRY_DOWNLOAD", 7);
            RETRY_DOWNLOAD = downloadState8;
            DownloadState downloadState9 = new DownloadState("IN_PROGRESS", 8);
            IN_PROGRESS = downloadState9;
            DownloadState downloadState10 = new DownloadState("INSTALLING", 9);
            INSTALLING = downloadState10;
            DownloadState downloadState11 = new DownloadState("PERFORM_INSTALL", 10);
            PERFORM_INSTALL = downloadState11;
            DownloadState downloadState12 = new DownloadState("GUIDE_TO_LUNA", 11);
            GUIDE_TO_LUNA = downloadState12;
            DownloadState[] downloadStateArr = {downloadState, downloadState2, downloadState3, downloadState4, downloadState5, downloadState6, downloadState7, downloadState8, downloadState9, downloadState10, downloadState11, downloadState12};
            $VALUES = downloadStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(downloadStateArr);
        }

        public static DownloadState valueOf(String str) {
            return (DownloadState) Enum.valueOf(DownloadState.class, str);
        }

        public DownloadState(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class GuideSceneStyle {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ GuideSceneStyle[] $VALUES;
        public static final GuideSceneStyle ANCHOR_PLAYLIST;
        public static final GuideSceneStyle ANCHOR_PLAYLIST_WITH_UPLOAD;
        public static final GuideSceneStyle ARTIST_DIALOG;
        public static final GuideSceneStyle DIALOG_V1;
        public static final GuideSceneStyle DIALOG_V2;
        public static final GuideSceneStyle MINI_BOTTOM_BAR;

        public static EnumEntries<GuideSceneStyle> getEntries() {
            return $ENTRIES;
        }

        public static GuideSceneStyle[] values() {
            return (GuideSceneStyle[]) $VALUES.clone();
        }

        static {
            GuideSceneStyle guideSceneStyle = new GuideSceneStyle("DIALOG_V1", 0);
            DIALOG_V1 = guideSceneStyle;
            GuideSceneStyle guideSceneStyle2 = new GuideSceneStyle("DIALOG_V2", 1);
            DIALOG_V2 = guideSceneStyle2;
            GuideSceneStyle guideSceneStyle3 = new GuideSceneStyle("ANCHOR_PLAYLIST", 2);
            ANCHOR_PLAYLIST = guideSceneStyle3;
            GuideSceneStyle guideSceneStyle4 = new GuideSceneStyle("ANCHOR_PLAYLIST_WITH_UPLOAD", 3);
            ANCHOR_PLAYLIST_WITH_UPLOAD = guideSceneStyle4;
            GuideSceneStyle guideSceneStyle5 = new GuideSceneStyle("ARTIST_DIALOG", 4);
            ARTIST_DIALOG = guideSceneStyle5;
            GuideSceneStyle guideSceneStyle6 = new GuideSceneStyle("MINI_BOTTOM_BAR", 5);
            MINI_BOTTOM_BAR = guideSceneStyle6;
            GuideSceneStyle[] guideSceneStyleArr = {guideSceneStyle, guideSceneStyle2, guideSceneStyle3, guideSceneStyle4, guideSceneStyle5, guideSceneStyle6};
            $VALUES = guideSceneStyleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(guideSceneStyleArr);
        }

        public static GuideSceneStyle valueOf(String str) {
            return (GuideSceneStyle) Enum.valueOf(GuideSceneStyle.class, str);
        }

        public GuideSceneStyle(String str, int i) {
        }
    }
}

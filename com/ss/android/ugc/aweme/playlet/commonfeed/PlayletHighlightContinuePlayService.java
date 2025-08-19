package com.ss.android.ugc.aweme.playlet.commonfeed;

import X.C1690690tzM;
import X.C1696960u9T;
import X.C1696970u9U;
import com.ss.android.ugc.aweme.continueplay.IContinuePlayService;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PlayletHighlightContinuePlayService implements IContinuePlayService {
    public static C1696970u9U LIZ;
    public static volatile PlayletHighlightContinuePlayService LIZIZ;

    public static PlayletHighlightContinuePlayService LIZJ() {
        if (LIZIZ == null) {
            synchronized (PlayletHighlightContinuePlayService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new PlayletHighlightContinuePlayService();
                }
            }
        }
        return LIZIZ;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PlayletHighlightRecordType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PlayletHighlightRecordType[] $VALUES;
        public static final PlayletHighlightRecordType TYPE_ENTER;
        public static final PlayletHighlightRecordType TYPE_EXIT;

        public static EnumEntries<PlayletHighlightRecordType> getEntries() {
            return $ENTRIES;
        }

        public static PlayletHighlightRecordType[] values() {
            return (PlayletHighlightRecordType[]) $VALUES.clone();
        }

        static {
            PlayletHighlightRecordType playletHighlightRecordType = new PlayletHighlightRecordType("TYPE_ENTER", 0);
            TYPE_ENTER = playletHighlightRecordType;
            PlayletHighlightRecordType playletHighlightRecordType2 = new PlayletHighlightRecordType("TYPE_EXIT", 1);
            TYPE_EXIT = playletHighlightRecordType2;
            PlayletHighlightRecordType[] playletHighlightRecordTypeArr = {playletHighlightRecordType, playletHighlightRecordType2};
            $VALUES = playletHighlightRecordTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(playletHighlightRecordTypeArr);
        }

        public static PlayletHighlightRecordType valueOf(String str) {
            return (PlayletHighlightRecordType) Enum.valueOf(PlayletHighlightRecordType.class, str);
        }

        public PlayletHighlightRecordType(String str, int i) {
        }
    }

    @Override // com.ss.android.ugc.aweme.continueplay.IContinuePlayService
    public final void LIZ(Aweme aweme, String str) {
        LIZ = null;
    }

    @Override // com.ss.android.ugc.aweme.continueplay.IContinuePlayService
    public final long LIZIZ(Aweme aweme, String str, String str2) {
        C1696970u9U c1696970u9U;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        SimVideoUrlModel simVideoUrlModelLJJIII;
        String sourceId;
        ISimPlayer.IVideoInfoProvider videoInfoProvider2;
        SimVideoUrlModel simVideoUrlModelLJJIII2;
        String sourceId2;
        if (aweme == null || (c1696970u9U = LIZ) == null || !aweme.isSeriesAweme() || !Intrinsics.areEqual(str2, "textureAvailable")) {
            return -1L;
        }
        int i = C1696960u9T.LIZ[c1696970u9U.LIZJ.ordinal()];
        String str3 = "";
        if (i != 1) {
            if (i == 2) {
                String str4 = c1696970u9U.LIZ;
                String str5 = c1696970u9U.LIZIZ;
                if (Intrinsics.areEqual(aweme.getAid(), str4)) {
                    IPlayerManager iPlayerManagerLIZJ = C1690690tzM.LIZJ();
                    iPlayerManagerLIZJ.getClass();
                    ISimPlayer iSimPlayerLJI = DPlayerFeedUtilsKt.LJI();
                    if (iSimPlayerLJI != null && (videoInfoProvider2 = iSimPlayerLJI.getVideoInfoProvider()) != null && (simVideoUrlModelLJJIII2 = videoInfoProvider2.LJJIII()) != null && (sourceId2 = simVideoUrlModelLJJIII2.getSourceId()) != null) {
                        str3 = sourceId2;
                    }
                    if (Intrinsics.areEqual(str3, str5)) {
                        LIZ = null;
                        return ((FeedPlayerWrapperV3) iPlayerManagerLIZJ).getCurrentPosition();
                    }
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            String str6 = c1696970u9U.LIZ;
            if (Intrinsics.areEqual(aweme.getAid(), c1696970u9U.LIZIZ)) {
                IPlayerManager iPlayerManagerLIZJ2 = C1690690tzM.LIZJ();
                iPlayerManagerLIZJ2.getClass();
                ISimPlayer iSimPlayerLJI2 = DPlayerFeedUtilsKt.LJI();
                if (iSimPlayerLJI2 != null && (videoInfoProvider = iSimPlayerLJI2.getVideoInfoProvider()) != null && (simVideoUrlModelLJJIII = videoInfoProvider.LJJIII()) != null && (sourceId = simVideoUrlModelLJJIII.getSourceId()) != null) {
                    str3 = sourceId;
                }
                if (Intrinsics.areEqual(str3, str6)) {
                    LIZ = null;
                    return ((FeedPlayerWrapperV3) iPlayerManagerLIZJ2).getCurrentPosition();
                }
            }
        }
        return -1L;
    }
}

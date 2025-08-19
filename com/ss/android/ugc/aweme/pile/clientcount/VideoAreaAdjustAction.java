package com.ss.android.ugc.aweme.pile.clientcount;

import X.C1FNB;
import X.C20280314Gw;
import X.InterfaceC1659530tB6;
import android.view.View;
import com.ss.android.ugc.aweme.feed.helper.FeedScreenAdaptVn;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class VideoAreaAdjustAction extends C1FNB {
    public float LIZIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class AdjustType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AdjustType[] $VALUES;
        public static final AdjustType DOWN;
        public static final AdjustType MID;
        public static final AdjustType NO_ACTION;
        public static final AdjustType UP;

        public static EnumEntries<AdjustType> getEntries() {
            return $ENTRIES;
        }

        public static AdjustType[] values() {
            return (AdjustType[]) $VALUES.clone();
        }

        static {
            AdjustType adjustType = new AdjustType("MID", 0);
            MID = adjustType;
            AdjustType adjustType2 = new AdjustType("UP", 1);
            UP = adjustType2;
            AdjustType adjustType3 = new AdjustType("DOWN", 2);
            DOWN = adjustType3;
            AdjustType adjustType4 = new AdjustType("NO_ACTION", 3);
            NO_ACTION = adjustType4;
            AdjustType[] adjustTypeArr = {adjustType, adjustType2, adjustType3, adjustType4};
            $VALUES = adjustTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(adjustTypeArr);
        }

        public static AdjustType valueOf(String str) {
            return (AdjustType) Enum.valueOf(AdjustType.class, str);
        }

        public AdjustType(String str, int i) {
        }
    }

    @Override // X.C1FNG
    public final void LIZ() {
        VideoItemParams videoItemParams;
        String eventType;
        C20280314Gw c20280314Gw;
        VideoItemParams videoItemParams2;
        Aweme aweme;
        C20280314Gw c20280314Gw2;
        Function0<? extends View> function0;
        View viewInvoke;
        C20280314Gw c20280314Gw3;
        FeedItemFragmentVM feedItemFragmentVM;
        VideoItemParams videoItemParams3;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        C20280314Gw c20280314Gw4 = this.LIZ;
        if (c20280314Gw4 != null && (videoItemParams = c20280314Gw4.LIZLLL) != null && (eventType = videoItemParams.getEventType()) != null && (c20280314Gw = this.LIZ) != null && (videoItemParams2 = c20280314Gw.LIZLLL) != null && (aweme = videoItemParams2.getAweme()) != null && (c20280314Gw2 = this.LIZ) != null && (function0 = c20280314Gw2.LIZJ) != null && (viewInvoke = function0.invoke()) != null && (c20280314Gw3 = this.LIZ) != null && (feedItemFragmentVM = c20280314Gw3.LIZIZ) != null && (videoItemParams3 = c20280314Gw3.LIZLLL) != null && (interfaceC1659530tB6 = videoItemParams3.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            FeedScreenAdaptVn feedScreenAdaptVn = FeedScreenAdaptVn.LJII;
            FeedScreenAdaptVn.LJII.LJIIIZ(eventType, aweme, this.LIZIZ, viewInvoke, feedPlayerContext, feedItemFragmentVM);
        }
    }

    public VideoAreaAdjustAction(AdjustType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZIZ = 0.5f;
    }
}

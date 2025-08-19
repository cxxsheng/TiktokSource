package com.ss.android.ugc.aweme.feed.quick.uimodule.extend;

import android.view.View;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes12.dex */
public interface IExtendFeedRootUIModuleExtension {
    List<QIPresenter> LIZ(FeedRootModuleConfig feedRootModuleConfig, VideoItemParams videoItemParams, View view, View view2, FeedType feedType);

    List<QUIModule> LIZIZ(FeedRootModuleConfig feedRootModuleConfig, View view, View view2, String str, FeedType feedType, int i, BaseFeedPageParams baseFeedPageParams);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class FeedType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FeedType[] $VALUES;
        public static final FeedType TYPE_ALL;
        public static final FeedType TYPE_ALL_EXCEPT_BASIC;
        public static final FeedType TYPE_BASIC;

        public static EnumEntries<FeedType> getEntries() {
            return $ENTRIES;
        }

        public static FeedType[] values() {
            return (FeedType[]) $VALUES.clone();
        }

        static {
            FeedType feedType = new FeedType("TYPE_ALL", 0);
            TYPE_ALL = feedType;
            FeedType feedType2 = new FeedType("TYPE_BASIC", 1);
            TYPE_BASIC = feedType2;
            FeedType feedType3 = new FeedType("TYPE_ALL_EXCEPT_BASIC", 2);
            TYPE_ALL_EXCEPT_BASIC = feedType3;
            FeedType[] feedTypeArr = {feedType, feedType2, feedType3};
            $VALUES = feedTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(feedTypeArr);
        }

        public static FeedType valueOf(String str) {
            return (FeedType) Enum.valueOf(FeedType.class, str);
        }

        public FeedType(String str, int i) {
        }
    }
}

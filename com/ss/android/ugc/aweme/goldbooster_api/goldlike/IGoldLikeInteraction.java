package com.ss.android.ugc.aweme.goldbooster_api.goldlike;

import X.C1139710feg;
import X.C1AWK;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import io.reactivex.Single;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes42.dex */
public interface IGoldLikeInteraction {
    GoldLikeGiftType getCoinsLikeGiftType(Aweme aweme);

    String getDisplayCount(Long l);

    QLiveData<String> getGoldLikeSuccessEvent();

    boolean getJumpToFamiliarFromTaskPage();

    QLiveData<String> getUnderTakeEvent();

    void goldCoinsLikeClickEvent(String str, Aweme aweme, String str2);

    void goldCoinsLikeShowEvent(String str, Aweme aweme, String str2);

    void sendGoldLike(Aweme aweme, String str, int i, Function1<? super Single<C1139710feg<C1AWK>>, Unit> function1, Function0<Unit> function0);

    void setJumpToFamiliarFromTaskPage(boolean z);

    boolean shouldHideCollectFeedButton(Aweme aweme);

    boolean shouldShowGoldLikeFeedButton(Aweme aweme);

    boolean shouldShowGoldLikeInPanel(Aweme aweme);

    void showCommentGoldLikePanel(Activity activity, Aweme aweme, VideoCommentPageParam videoCommentPageParam, String str);

    void showGoldLikeUnderTake(FragmentActivity fragmentActivity, Aweme aweme);

    void showNoItemToast(Activity activity);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes24.dex */
    public static final class GoldLikeGiftType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ GoldLikeGiftType[] $VALUES;
        public static final GoldLikeGiftType GOLD_LIKE_DEFAULT;
        public static final GoldLikeGiftType GOLD_LIKE_FLOWER;
        public static final GoldLikeGiftType GOLD_LIKE_LOOK;
        public final String title;
        public final int type;

        public static EnumEntries<GoldLikeGiftType> getEntries() {
            return $ENTRIES;
        }

        public final String getTitle() {
            return this.title;
        }

        public final int getType() {
            return this.type;
        }

        public static GoldLikeGiftType[] values() {
            return (GoldLikeGiftType[]) $VALUES.clone();
        }

        static {
            GoldLikeGiftType goldLikeGiftType = new GoldLikeGiftType("GOLD_LIKE_DEFAULT", 0, 0, "金币赞");
            GOLD_LIKE_DEFAULT = goldLikeGiftType;
            GoldLikeGiftType goldLikeGiftType2 = new GoldLikeGiftType("GOLD_LIKE_FLOWER", 1, 1, "送花");
            GOLD_LIKE_FLOWER = goldLikeGiftType2;
            GoldLikeGiftType goldLikeGiftType3 = new GoldLikeGiftType("GOLD_LIKE_LOOK", 2, 2, "好看");
            GOLD_LIKE_LOOK = goldLikeGiftType3;
            GoldLikeGiftType[] goldLikeGiftTypeArr = {goldLikeGiftType, goldLikeGiftType2, goldLikeGiftType3};
            $VALUES = goldLikeGiftTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(goldLikeGiftTypeArr);
        }

        public static GoldLikeGiftType valueOf(String str) {
            return (GoldLikeGiftType) Enum.valueOf(GoldLikeGiftType.class, str);
        }

        public GoldLikeGiftType(String str, int i, int i2, String str2) {
            this.type = i2;
            this.title = str2;
        }
    }
}

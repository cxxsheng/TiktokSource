package com.ss.android.ugc.aweme.downgradeimpl;

import X.C1139710feg;
import X.C1AWK;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import io.reactivex.Single;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class GoldLikeInteractionDowngradeImpl implements IGoldLikeInteraction {
    public static volatile GoldLikeInteractionDowngradeImpl LIZIZ;
    public boolean LIZ;

    public static GoldLikeInteractionDowngradeImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (GoldLikeInteractionDowngradeImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new GoldLikeInteractionDowngradeImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction
    public final String getDisplayCount(Long l) {
        return "0";
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction
    public final void goldCoinsLikeClickEvent(String str, Aweme aweme, String str2) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction
    public final void goldCoinsLikeShowEvent(String str, Aweme aweme, String str2) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction
    public final boolean shouldHideCollectFeedButton(Aweme aweme) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction
    public final boolean shouldShowGoldLikeFeedButton(Aweme aweme) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction
    public final boolean shouldShowGoldLikeInPanel(Aweme aweme) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction
    public final void showCommentGoldLikePanel(Activity activity, Aweme aweme, VideoCommentPageParam pageParam, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(pageParam, "pageParam");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction
    public final void showGoldLikeUnderTake(FragmentActivity activity, Aweme aweme) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction
    public final void showNoItemToast(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction
    public final boolean getJumpToFamiliarFromTaskPage() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction
    public final QLiveData<String> getGoldLikeSuccessEvent() {
        return new QLiveData<>();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction
    public final QLiveData<String> getUnderTakeEvent() {
        return new QLiveData<>();
    }

    public static IGoldLikeInteraction LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IGoldLikeInteraction.class, false);
        if (serviceFromMap != null) {
            return (IGoldLikeInteraction) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction
    public final IGoldLikeInteraction.GoldLikeGiftType getCoinsLikeGiftType(Aweme aweme) {
        return IGoldLikeInteraction.GoldLikeGiftType.GOLD_LIKE_DEFAULT;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction
    public final void setJumpToFamiliarFromTaskPage(boolean z) {
        this.LIZ = z;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction
    public final void sendGoldLike(Aweme aweme, String str, int i, Function1<? super Single<C1139710feg<C1AWK>>, Unit> function1, Function0<Unit> function0) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }
}

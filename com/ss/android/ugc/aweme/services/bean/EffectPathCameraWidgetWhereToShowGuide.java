package com.ss.android.ugc.aweme.services.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class EffectPathCameraWidgetWhereToShowGuide {

    @SerializedName("after_adding_effect_to_favorites")
    public final boolean afterAddingEffectToFavorites;

    @SerializedName("after_entering_effect_details_page_specified_seconds")
    public final Integer afterEnteringEffectDetailsPageSpecifiedSeconds;

    @SerializedName("after_following_effect_creator")
    public final boolean afterFollowingEffectCreator;

    @SerializedName("after_publishing_in_friends_page")
    public final boolean afterPublishingInFriendsPage;

    @SerializedName("after_saving_to_local_in_edit_page")
    public final boolean afterSavingToLocalInEditPage;

    @SerializedName("after_trying_effects_specified_count")
    public final Integer afterTryingEffectsSpecifiedCount;

    @SerializedName("after_trying_effects_specified_seconds")
    public final Integer afterTryingEffectsSpecifiedSeconds;

    public final EffectPathCameraWidgetWhereToShowGuide copy(boolean z, boolean z2, boolean z3, boolean z4, Integer num, Integer num2, Integer num3) {
        return new EffectPathCameraWidgetWhereToShowGuide(z, z2, z3, z4, num, num2, num3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EffectPathCameraWidgetWhereToShowGuide)) {
            return false;
        }
        EffectPathCameraWidgetWhereToShowGuide effectPathCameraWidgetWhereToShowGuide = (EffectPathCameraWidgetWhereToShowGuide) obj;
        return this.afterSavingToLocalInEditPage == effectPathCameraWidgetWhereToShowGuide.afterSavingToLocalInEditPage && this.afterPublishingInFriendsPage == effectPathCameraWidgetWhereToShowGuide.afterPublishingInFriendsPage && this.afterFollowingEffectCreator == effectPathCameraWidgetWhereToShowGuide.afterFollowingEffectCreator && this.afterAddingEffectToFavorites == effectPathCameraWidgetWhereToShowGuide.afterAddingEffectToFavorites && Intrinsics.areEqual(this.afterTryingEffectsSpecifiedSeconds, effectPathCameraWidgetWhereToShowGuide.afterTryingEffectsSpecifiedSeconds) && Intrinsics.areEqual(this.afterTryingEffectsSpecifiedCount, effectPathCameraWidgetWhereToShowGuide.afterTryingEffectsSpecifiedCount) && Intrinsics.areEqual(this.afterEnteringEffectDetailsPageSpecifiedSeconds, effectPathCameraWidgetWhereToShowGuide.afterEnteringEffectDetailsPageSpecifiedSeconds);
    }

    public int hashCode() {
        int i = (((((((this.afterSavingToLocalInEditPage ? 1231 : 1237) * 31) + (this.afterPublishingInFriendsPage ? 1231 : 1237)) * 31) + (this.afterFollowingEffectCreator ? 1231 : 1237)) * 31) + (this.afterAddingEffectToFavorites ? 1231 : 1237)) * 31;
        Integer num = this.afterTryingEffectsSpecifiedSeconds;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.afterTryingEffectsSpecifiedCount;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.afterEnteringEffectDetailsPageSpecifiedSeconds;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectPathCameraWidgetWhereToShowGuide(afterSavingToLocalInEditPage=");
        sb.append(this.afterSavingToLocalInEditPage);
        sb.append(", afterPublishingInFriendsPage=");
        sb.append(this.afterPublishingInFriendsPage);
        sb.append(", afterFollowingEffectCreator=");
        sb.append(this.afterFollowingEffectCreator);
        sb.append(", afterAddingEffectToFavorites=");
        sb.append(this.afterAddingEffectToFavorites);
        sb.append(", afterTryingEffectsSpecifiedSeconds=");
        sb.append(this.afterTryingEffectsSpecifiedSeconds);
        sb.append(", afterTryingEffectsSpecifiedCount=");
        sb.append(this.afterTryingEffectsSpecifiedCount);
        sb.append(", afterEnteringEffectDetailsPageSpecifiedSeconds=");
        sb.append(this.afterEnteringEffectDetailsPageSpecifiedSeconds);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getAfterAddingEffectToFavorites() {
        return this.afterAddingEffectToFavorites;
    }

    public final Integer getAfterEnteringEffectDetailsPageSpecifiedSeconds() {
        return this.afterEnteringEffectDetailsPageSpecifiedSeconds;
    }

    public final boolean getAfterFollowingEffectCreator() {
        return this.afterFollowingEffectCreator;
    }

    public final boolean getAfterPublishingInFriendsPage() {
        return this.afterPublishingInFriendsPage;
    }

    public final boolean getAfterSavingToLocalInEditPage() {
        return this.afterSavingToLocalInEditPage;
    }

    public final Integer getAfterTryingEffectsSpecifiedCount() {
        return this.afterTryingEffectsSpecifiedCount;
    }

    public final Integer getAfterTryingEffectsSpecifiedSeconds() {
        return this.afterTryingEffectsSpecifiedSeconds;
    }

    public EffectPathCameraWidgetWhereToShowGuide() {
        this(false, false, false, false, null, null, null);
    }

    public EffectPathCameraWidgetWhereToShowGuide(boolean z, boolean z2, boolean z3, boolean z4, Integer num, Integer num2, Integer num3) {
        this.afterSavingToLocalInEditPage = z;
        this.afterPublishingInFriendsPage = z2;
        this.afterFollowingEffectCreator = z3;
        this.afterAddingEffectToFavorites = z4;
        this.afterTryingEffectsSpecifiedSeconds = num;
        this.afterTryingEffectsSpecifiedCount = num2;
        this.afterEnteringEffectDetailsPageSpecifiedSeconds = num3;
    }
}

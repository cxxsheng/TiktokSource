package com.ss.android.ugc.aweme.profile.ui;

import X.AbstractC19287710Rc;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes44.dex */
public abstract class AwemeListFragment extends AbstractC19287710Rc {
    public static final /* synthetic */ int l = 0;

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/ui/AwemeListFragment";
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AwemeListFragment";
    }

    public abstract void showLoadEmpty();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes38.dex */
    public static final class AwemeListCategory {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AwemeListCategory[] $VALUES;
        public static final AwemeListCategory Collection;
        public static final AwemeListCategory FavoriteMy;
        public static final AwemeListCategory FavoriteOther;
        public static final AwemeListCategory MomentMine;
        public static final AwemeListCategory MomentOther;
        public static final AwemeListCategory PrivateAweme;
        public static final AwemeListCategory PublishMine;
        public static final AwemeListCategory PublishOther;
        public final boolean isMyProfile;
        public final int type;

        public static EnumEntries<AwemeListCategory> getEntries() {
            return $ENTRIES;
        }

        public static AwemeListCategory[] values() {
            return (AwemeListCategory[]) $VALUES.clone();
        }

        static {
            AwemeListCategory awemeListCategory = new AwemeListCategory("PublishOther", 0, 0, false);
            PublishOther = awemeListCategory;
            AwemeListCategory awemeListCategory2 = new AwemeListCategory("PublishMine", 1, 0, true);
            PublishMine = awemeListCategory2;
            AwemeListCategory awemeListCategory3 = new AwemeListCategory("FavoriteOther", 2, 2, false);
            FavoriteOther = awemeListCategory3;
            AwemeListCategory awemeListCategory4 = new AwemeListCategory("FavoriteMy", 3, 2, true);
            FavoriteMy = awemeListCategory4;
            AwemeListCategory awemeListCategory5 = new AwemeListCategory("PrivateAweme", 4, 10, true);
            PrivateAweme = awemeListCategory5;
            AwemeListCategory awemeListCategory6 = new AwemeListCategory("Collection", 5, 16, true);
            Collection = awemeListCategory6;
            AwemeListCategory awemeListCategory7 = new AwemeListCategory("MomentOther", 6, 24, false);
            MomentOther = awemeListCategory7;
            AwemeListCategory awemeListCategory8 = new AwemeListCategory("MomentMine", 7, 24, true);
            MomentMine = awemeListCategory8;
            AwemeListCategory[] awemeListCategoryArr = {awemeListCategory, awemeListCategory2, awemeListCategory3, awemeListCategory4, awemeListCategory5, awemeListCategory6, awemeListCategory7, awemeListCategory8};
            $VALUES = awemeListCategoryArr;
            $ENTRIES = EnumEntriesKt.enumEntries(awemeListCategoryArr);
        }

        public static AwemeListCategory valueOf(String str) {
            return (AwemeListCategory) Enum.valueOf(AwemeListCategory.class, str);
        }

        public AwemeListCategory(String str, int i, int i2, boolean z) {
            this.type = i2;
            this.isMyProfile = z;
        }
    }
}

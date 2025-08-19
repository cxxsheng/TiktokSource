package com.ss.android.ugc.aweme.favorites.folder.step;

import X.C10GH;
import X.C19252910Ds;
import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.favorites.folder.ui.ChooseVideos2FavoritesPanel;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS492S0000000_38;

/* loaded from: classes33.dex */
public final class StepChooseVideos2Favorites extends C10GH {
    public static final StepChooseVideos2Favorites LJFF = new StepChooseVideos2Favorites();

    @Override // X.C10GH
    public final void LJ() {
        FragmentActivity fragmentActivity;
        String name;
        Activity activityLIZ = C10GH.LIZ();
        Long id = null;
        if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null) {
            new ChooseVideos2FavoritesPanel(AFLambdaS492S0000000_38.get$arr$(2)).show(fragmentActivity.getSupportFragmentManager(), "");
            FavoritesFolderInfo favoritesFolderInfo = C19252910Ds.LIZ().LJIIIIZZ;
            Bundle bundle = C19252910Ds.LIZ().LJIIZILJ;
            Pair[] pairArr = new Pair[4];
            if (favoritesFolderInfo != null) {
                name = favoritesFolderInfo.getName();
            } else {
                name = null;
            }
            pairArr[0] = TuplesKt.to("folder_name", String.valueOf(name));
            if (favoritesFolderInfo != null) {
                id = favoritesFolderInfo.getId();
            }
            pairArr[1] = TuplesKt.to("folder_id", String.valueOf(id));
            pairArr[2] = TuplesKt.to("enter_from", bundle.getString("mob_panel_enter_from", ""));
            pairArr[3] = TuplesKt.to("click_position", bundle.getString("mob_panel_evoke_by", ""));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("favorite_folder_add_panel_show", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.favorites.utils.FavoritesFolderTracker", "com.ss.android.ugc.aweme.favorites.utils.FavoritesFolderTracker", "onAddVideoToFavFolderPanelShow", "()V", ProfileManager.VERSION);
        }
    }
}

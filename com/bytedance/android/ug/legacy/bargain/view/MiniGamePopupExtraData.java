package com.bytedance.android.ug.legacy.bargain.view;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes19.dex */
public final class MiniGamePopupExtraData {

    @SerializedName("mini_game_extra")
    public final List<GameItemData> gameDataList = CollectionsKt__CollectionsKt.emptyList();

    public final List<GameItemData> getGameDataList() {
        List<GameItemData> list = this.gameDataList;
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }
}

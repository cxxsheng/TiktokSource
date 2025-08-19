package com.ss.android.ugc.aweme.search.music.choose.mob;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicTag;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchChooseMusicResultClickEvent extends SearchResultClickMobEvent {
    public static final /* synthetic */ int LJJIII = 0;

    public SearchChooseMusicResultClickEvent(ItemMobParam itemMobParam) {
        super(itemMobParam);
    }

    public final void LL(String buttonType, Music music) {
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        LJLLI("0");
        LJZ("music");
        LJLI(music.getMid());
        List<MusicTag> musicTags = music.getMusicTags();
        if (musicTags != null) {
            LJLLL(GsonUtil.toJson(musicTags));
        }
        LJZI(buttonType);
    }

    public final void LLD(String buttonType, JSONObject logExtra) {
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        Iterator<String> itKeys = logExtra.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Intrinsics.checkNotNull(next);
            LJJI(next, logExtra.optString(next));
        }
        if (Intrinsics.areEqual(logExtra.optString("is_aladdin"), ProfileManager.VERSION)) {
            LJJI("aladdin_button_type", buttonType);
        } else {
            LJJI("button_type", buttonType);
        }
    }
}

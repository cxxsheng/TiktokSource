package com.ss.android.ugc.aweme.discover.mob.helpers;

import X.C0YA7;
import X.C862750XmA;
import com.ss.android.ugc.aweme.discover.model.MusicList;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class MusicAladdinMobHelper extends C0YA7 {
    public MusicList c;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(108));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(109));

    public final void Zk1(MusicList musicList, ItemMobParam itemMobParam) {
        Intrinsics.checkNotNullParameter(musicList, "musicList");
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        String name = musicList.getName();
        List<Music> music = musicList.getMusic();
        if (music != null) {
            int i = 0;
            for (Object obj : music) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Music music2 = (Music) obj;
                SearchResultShowMobEvent searchResultShowMobEventLIZJ = C862750XmA.LIZJ(itemMobParam);
                searchResultShowMobEventLIZJ.LJZ("music_top_list");
                searchResultShowMobEventLIZJ.LJLLJ((String) ((Map) this.e.getValue()).get(name));
                searchResultShowMobEventLIZJ.LJLJLJ(music2.getMusicName());
                searchResultShowMobEventLIZJ.LJLLILLLL(music2.getMid());
                searchResultShowMobEventLIZJ.LJJLIIJ(this.b);
                searchResultShowMobEventLIZJ.LJLJL(Integer.valueOf(i));
                searchResultShowMobEventLIZJ.post();
                i = i2;
            }
        }
    }

    public final void al1(ItemMobParam itemMobParam, String buttonType) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(itemMobParam);
        searchResultClickMobEventLIZIZ.LJZ("music_top_list");
        searchResultClickMobEventLIZIZ.LJJLIIJ(this.b);
        String str = (String) ((Map) this.d.getValue()).get(buttonType);
        if (str == null) {
            str = buttonType;
        }
        searchResultClickMobEventLIZIZ.LJJI("aladdin_button_type", str);
        String str2 = (String) ((Map) this.d.getValue()).get(buttonType);
        if (str2 != null) {
            buttonType = str2;
        }
        searchResultClickMobEventLIZIZ.LJJI("button_type", buttonType);
        searchResultClickMobEventLIZIZ.LJLI(this.a);
        searchResultClickMobEventLIZIZ.post();
    }

    public final void Yk1(Music music, ItemMobParam itemMobParam, String buttonType) {
        String str;
        String name;
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        MusicList musicList = this.c;
        if (musicList != null && (name = musicList.getName()) != null) {
            str = (String) ((Map) this.e.getValue()).get(name);
        } else {
            str = null;
        }
        SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(itemMobParam);
        searchResultClickMobEventLIZIZ.LJLLJ(str);
        searchResultClickMobEventLIZIZ.LJJI("aladdin_button_type", buttonType);
        searchResultClickMobEventLIZIZ.LJLJLJ(music.getMusicName());
        searchResultClickMobEventLIZIZ.LJLLILLLL(music.getMid());
        searchResultClickMobEventLIZIZ.LJJLIIJ(this.b);
        searchResultClickMobEventLIZIZ.LJLI(this.a);
        searchResultClickMobEventLIZIZ.post();
    }
}

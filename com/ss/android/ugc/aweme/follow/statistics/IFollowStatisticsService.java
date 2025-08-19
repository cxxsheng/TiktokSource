package com.ss.android.ugc.aweme.follow.statistics;

import X.C20862116dc;
import android.content.Context;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashMap;

/* loaded from: classes15.dex */
public interface IFollowStatisticsService {
    void LIZ(Aweme aweme, Comment comment, String str, int i, HashMap map);

    void LIZIZ(Aweme aweme, String str);

    void LIZJ(long j, Aweme aweme, String str, String str2, String str3);

    void LIZLLL(Aweme aweme, Comment comment, String str, int i);

    void LJ(Aweme aweme, String str, String str2);

    void LJFF(Aweme aweme, User user, String str, String str2);

    void LJI(Aweme aweme);

    void LJII(Aweme aweme, String str);

    void LJIIIIZZ(Context context, Aweme aweme, TextExtraStruct textExtraStruct, String str);

    void LJIIIZ(Aweme aweme, String str);

    void LJIIJ(Aweme aweme, String str, int i, HashMap<String, String> map);

    void LJIIJJI(Aweme aweme);

    void LJIIL(Aweme aweme, String str, String str2);

    void LJIILIIL(Aweme aweme, long j, String str, int i, String str2, String str3);

    void LJIILJJIL(Aweme aweme, String str, String str2, String str3, String str4);

    void LJIILL(Aweme aweme, String str);

    void LJIILLIIL(Aweme aweme, String str);

    void LJIIZILJ(String str, Aweme aweme);

    void LJIJ(Aweme aweme, String str);

    void LJIJI(C20862116dc c20862116dc);

    void LJIJJ(Aweme aweme, String str);

    void LJIJJLI(Aweme aweme, String str, String str2, String str3);

    void LJIL(Aweme aweme, long j, String str);

    void LJJ(Aweme aweme, String str, String str2, int i, String str3, long j, HashMap map);
}

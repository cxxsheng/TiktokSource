package com.ss.android.ugc.aweme.ad.comment.depend;

import X.C1066150dk2;
import X.InterfaceC879140YUb;
import android.app.Activity;
import android.view.View;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.util.List;

/* loaded from: classes18.dex */
public interface IAdCommentDepend extends InterfaceC879140YUb {
    String LIZ(Comment comment);

    void LIZJ(Aweme aweme);

    int LIZLLL(int i, List<TextExtraStruct> list, Comment comment, String str);

    boolean LJ(Aweme aweme);

    C1066150dk2 LJII(long j);

    View LJIIIIZZ(Activity activity, Aweme aweme);
}

package com.ss.android.ugc.aweme.dsp.social;

import com.ss.android.ugc.aweme.apibean.CommentBarAnchor;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;

/* loaded from: classes42.dex */
public interface IMusicSocialService {
    CommentBarAnchor LIZ(Track track);

    CommentBarAnchor LIZIZ(Aweme aweme);

    boolean LIZJ(CommentRoot commentRoot, MusicAndSearchTopBarPriority musicAndSearchTopBarPriority);

    void LIZLLL(CommentRoot commentRoot, String str);

    CommentBarAnchor LJ(CommentRoot commentRoot);

    String LJFF(Integer num);

    boolean LJI(Aweme aweme, MusicAndSearchTopBarPriority musicAndSearchTopBarPriority);

    String LJII(CommentBarAnchor commentBarAnchor);
}

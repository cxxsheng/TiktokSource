package com.ss.android.ugc.aweme.comment.ui.longpress.model;

import X.C1061630dck;
import X.C1064620dhZ;
import X.C407150Fr4;
import com.ss.android.ugc.aweme.feed.search_picture.ab.VisualSearchLongPressForPicComment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

/* loaded from: classes18.dex */
public final class CommentLongPressItemUIModeList {
    public static final C1064620dhZ LIZ;
    public static final Lazy LIZIZ;

    static {
        C1061630dck[] c1061630dckArr;
        C407150Fr4[] c407150Fr4Arr = new C407150Fr4[3];
        c407150Fr4Arr[0] = new C407150Fr4(new C1061630dck[]{new C1061630dck("forward_comment_as_story", null), new C1061630dck("copy", null), new C1061630dck("save_image", null)});
        c407150Fr4Arr[1] = new C407150Fr4(new C1061630dck[]{new C1061630dck("report", null), new C1061630dck("delete", null), new C1061630dck("comment_permission", null)});
        if (((Boolean) VisualSearchLongPressForPicComment.LIZ.getValue()).booleanValue()) {
            c1061630dckArr = new C1061630dck[]{new C1061630dck("im", null), new C1061630dck("video_reply", null), new C1061630dck("visual_search", null), new C1061630dck("search", null)};
        } else {
            c1061630dckArr = new C1061630dck[]{new C1061630dck("im", null), new C1061630dck("video_reply", null), new C1061630dck("search", null)};
        }
        c407150Fr4Arr[2] = new C407150Fr4(c1061630dckArr);
        LIZ = new C1064620dhZ(c407150Fr4Arr);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(209));
    }
}

package com.ss.android.ugc.aweme.comment.param;

import X.C1060340daf;
import com.ss.android.ugc.aweme.comment.param.CommentPageParam;
import java.io.Serializable;

/* loaded from: classes18.dex */
public class CommentPageParam<T extends CommentPageParam<? extends T>> implements Serializable {
    public static final C1060340daf Companion = new Object() { // from class: X.0daf
    };
    public static final long serialVersionUID = 9148864135191458444L;
    public String authorUid;
    public String cid;
    public String groupId;

    public final String getAuthorUid() {
        return this.authorUid;
    }

    public final String getCid() {
        return this.cid;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final void setAuthorUid(String str) {
        this.authorUid = str;
    }

    public final void setCid(String str) {
        this.cid = str;
    }

    public final void setGroupId(String str) {
        this.groupId = str;
    }

    public CommentPageParam(String str) {
        this.groupId = str;
    }
}

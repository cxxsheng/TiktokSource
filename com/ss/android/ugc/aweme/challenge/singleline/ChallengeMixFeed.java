package com.ss.android.ugc.aweme.challenge.singleline;

import com.bytedance.common.utility.collection.CollectionUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.newfollow.model.Article;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.xiaomi.camera.sdk.bean.Mode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class ChallengeMixFeed extends BaseFlowFeed {

    @SerializedName("type")
    public int a;

    @SerializedName("aweme")
    public Aweme b;

    @SerializedName("article_list")
    public List<Article> c;

    @SerializedName("comment_list")
    public List<Comment> d;

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public final Aweme getAweme() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public final List<Comment> getCommentList() {
        Aweme aweme;
        if (this.d == null || (aweme = this.b) == null || !aweme.getAwemeControl().canShowComment()) {
            this.d = new ArrayList();
        }
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public final int getFeedType() {
        int i = this.a;
        if (i != 1) {
            if (i != 5) {
                if (i != 10) {
                    return i;
                }
                return Mode.BOKEH;
            }
            return 65285;
        }
        return 65280;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public final void setAweme(Aweme aweme) {
        this.b = aweme;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public final void setCommentList(List<Comment> list) {
        this.d = list;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public final void setFeedType(int i) {
        this.a = i;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed, X.InterfaceC1331780keT
    public final void setRequestId(String str) {
        super.setRequestId(str);
        Aweme aweme = this.b;
        if (aweme != null) {
            aweme.setRequestId(str);
        }
        if (!CollectionUtils.isEmpty(this.c)) {
            Iterator<Article> it = this.c.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
    }
}

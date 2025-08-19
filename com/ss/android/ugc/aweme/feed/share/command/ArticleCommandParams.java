package com.ss.android.ugc.aweme.feed.share.command;

import com.ss.android.ugc.aweme.ShareCommandParams;
import com.ss.android.ugc.aweme.backflow.command.CommandMessage;
import com.ss.android.ugc.aweme.backflow.command.CommandMessageV2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.ugc.aweme.ArticleInfoStruct;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ArticleCommandParams extends ShareCommandParams {
    public static final ArticleCommandParams INSTANCE = new ArticleCommandParams();

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final HashMap<String, String> LJIIIZ(SharePackage sharePackage) {
        String str;
        ArticleInfoStruct articleInfoStruct;
        AwemeSharePackage awemeSharePackage;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Aweme aweme = null;
        if ((sharePackage instanceof AwemeSharePackage) && (awemeSharePackage = (AwemeSharePackage) sharePackage) != null) {
            aweme = awemeSharePackage.a;
        }
        HashMap<String, String> map = new HashMap<>();
        if (aweme == null || (articleInfoStruct = aweme.articleInfo) == null || (str = articleInfoStruct.articleId) == null) {
            str = "";
        }
        map.put("article_id", str);
        return map;
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final CommandMessage LJIIJ(SharePackage sharePackage) {
        String aid;
        AwemeSharePackage awemeSharePackage;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Aweme aweme = null;
        if ((sharePackage instanceof AwemeSharePackage) && (awemeSharePackage = (AwemeSharePackage) sharePackage) != null) {
            aweme = awemeSharePackage.a;
        }
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        return new CommandMessageV2(aid, new HashMap(), "douyin_article_share");
    }
}

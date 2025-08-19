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
public final class LongArticleCommandParams extends ShareCommandParams {
    public static final LongArticleCommandParams INSTANCE = new LongArticleCommandParams();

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
        return new CommandMessageV2(aid, new HashMap(), "long_article");
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final HashMap<String, String> LJIIIZ(SharePackage sharePackage) {
        Aweme aweme;
        int i;
        ArticleInfoStruct articleInfoStruct;
        String str;
        AwemeSharePackage awemeSharePackage;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String aid = null;
        if ((sharePackage instanceof AwemeSharePackage) && (awemeSharePackage = (AwemeSharePackage) sharePackage) != null) {
            aweme = awemeSharePackage.a;
        } else {
            aweme = null;
        }
        HashMap<String, String> map = new HashMap<>();
        if (aweme != null) {
            aid = aweme.getAid();
        }
        String str2 = "";
        if (aid == null) {
            aid = "";
        }
        map.put("item_id", aid);
        String string = sharePackage.getExtras().getString("enter_from");
        if (string == null) {
            string = "";
        }
        map.put("enter_from", string);
        int awemeType = 0;
        if (aweme != null) {
            i = aweme.mediaType;
        } else {
            i = 0;
        }
        map.put("media_type", String.valueOf(i));
        if (aweme != null) {
            awemeType = aweme.getAwemeType();
        }
        map.put("aweme_type", String.valueOf(awemeType));
        if (aweme != null && (articleInfoStruct = aweme.articleInfo) != null && (str = articleInfoStruct.articleTitle) != null) {
            str2 = str;
        }
        map.put("article_title", str2);
        return map;
    }
}

package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.subscribe;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import java.util.List;

/* loaded from: classes6.dex */
public final class SubscribeContent extends BaseContent {

    @SerializedName("article_list")
    public List<Article> articleList;

    @SerializedName("card_id")
    public long cardId;

    @SerializedName("receive_time")
    public Long receiveTime;

    public final List<Article> getArticleList() {
        return this.articleList;
    }

    public final long getCardId() {
        return this.cardId;
    }

    public final Long getReceiveTime() {
        return this.receiveTime;
    }

    public SubscribeContent() {
        this(null, 0L, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        boolean z;
        List<Article> list;
        Article article;
        String title;
        List<Article> list2 = this.articleList;
        if (list2 != null && !list2.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z || (list = this.articleList) == null || (article = list.get(0)) == null || (title = article.getTitle()) == null) {
            return "";
        }
        return title;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0021 A[PHI: r0 r4
      0x0021: PHI (r0v13 com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.subscribe.Article) = 
      (r0v6 com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.subscribe.Article)
      (r0v15 com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.subscribe.Article)
     binds: [B:11:0x001f, B:9:0x001c] A[DONT_GENERATE, DONT_INLINE]
      0x0021: PHI (r4v6 java.lang.String) = (r4v2 java.lang.String), (r4v7 java.lang.String) binds: [B:11:0x001f, B:9:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0027 A[PHI: r0 r4
      0x0027: PHI (r0v12 com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.subscribe.Article) = 
      (r0v6 com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.subscribe.Article)
      (r0v13 com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.subscribe.Article)
     binds: [B:11:0x001f, B:13:0x0025] A[DONT_GENERATE, DONT_INLINE]
      0x0027: PHI (r4v5 java.lang.String) = (r4v2 java.lang.String), (r4v6 java.lang.String) binds: [B:11:0x001f, B:13:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002a A[PHI: r0 r1 r4
      0x002a: PHI (r0v7 com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.subscribe.Article) = 
      (r0v12 com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.subscribe.Article)
      (r0v13 com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.subscribe.Article)
     binds: [B:15:0x0028, B:13:0x0025] A[DONT_GENERATE, DONT_INLINE]
      0x002a: PHI (r1v1 java.lang.String) = (r1v3 java.lang.String), (r1v4 java.lang.String) binds: [B:15:0x0028, B:13:0x0025] A[DONT_GENERATE, DONT_INLINE]
      0x002a: PHI (r4v3 java.lang.String) = (r4v5 java.lang.String), (r4v6 java.lang.String) binds: [B:15:0x0028, B:13:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.ss.android.ugc.aweme.sharer.ui.SharePackage generateSharePackage() {
        /*
            r6 = this;
            java.util.List<com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.subscribe.Article> r0 = r6.articleList
            boolean r0 = X.C1748690vUu.LIZIZ(r0)
            java.lang.String r5 = ""
            if (r0 == 0) goto L65
            java.util.List<com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.subscribe.Article> r0 = r6.articleList
            r3 = 0
            r2 = 0
            if (r0 == 0) goto L63
            java.lang.Object r0 = r0.get(r3)
            com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.subscribe.Article r0 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.subscribe.Article) r0
            if (r0 == 0) goto L1e
            java.lang.String r4 = r0.getTitle()
            if (r4 != 0) goto L21
        L1e:
            r4 = r5
            if (r0 == 0) goto L27
        L21:
            java.lang.String r1 = r0.getJumpUrl()
            if (r1 != 0) goto L2a
        L27:
            r1 = r5
            if (r0 == 0) goto L34
        L2a:
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getArticleImg()
            if (r0 == 0) goto L34
            java.util.List r2 = r0.getUrlList()
        L34:
            boolean r0 = X.C1748690vUu.LIZIZ(r2)
            if (r0 == 0) goto L45
            if (r2 == 0) goto L45
            java.lang.Object r0 = r2.get(r3)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L45
            r5 = r0
        L45:
            r3 = r5
            r5 = r1
        L47:
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r2 = new com.ss.android.ugc.aweme.sharer.ui.SharePackage
            com.ss.android.ugc.aweme.sharer.ui.SharePackage$Builder r1 = new com.ss.android.ugc.aweme.sharer.ui.SharePackage$Builder
            r1.<init>()
            java.lang.String r0 = "web"
            r1.itemType(r0)
            r1.getClass()
            r1.LJ = r5
            r1.LIZJ = r4
            java.lang.String r0 = "thumb_url"
            r1.LIZJ(r0, r3)
            r2.<init>(r1)
            return r2
        L63:
            r0 = r2
            goto L1e
        L65:
            r3 = r5
            r4 = r5
            goto L47
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.subscribe.SubscribeContent.generateSharePackage():com.ss.android.ugc.aweme.sharer.ui.SharePackage");
    }

    public final void setArticleList(List<Article> list) {
        this.articleList = list;
    }

    public final void setCardId(long j) {
        this.cardId = j;
    }

    public final void setReceiveTime(Long l) {
        this.receiveTime = l;
    }

    public SubscribeContent(Long l, long j, List<Article> list) {
        this.receiveTime = l;
        this.cardId = j;
        this.articleList = list;
    }
}

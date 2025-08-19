package com.ss.android.ugc.aweme.im.service.model;

import X.C19445710vk;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class LightInteractiveReplyParams implements Serializable {
    public static final C19445710vk Companion = new Object() { // from class: X.10vk
    };
    public Aweme aweme;
    public Comment comment;
    public int fromType;
    public String noticeId;
    public int shareType;
    public int withoutPanel;
    public String uid = "";
    public String enterFrom = "";
    public String enterMethod = "";
    public Map<String, String> extraMob = new LinkedHashMap();

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final Comment getComment() {
        return this.comment;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final Map<String, String> getExtraMob() {
        return this.extraMob;
    }

    public final int getFromType() {
        return this.fromType;
    }

    public final String getNoticeId() {
        return this.noticeId;
    }

    public final int getShareType() {
        return this.shareType;
    }

    public final String getUid() {
        return this.uid;
    }

    public final int getWithoutPanel() {
        return this.withoutPanel;
    }

    public final void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public final void setComment(Comment comment) {
        this.comment = comment;
    }

    public final void setFromType(int i) {
        this.fromType = i;
    }

    public final void setNoticeId(String str) {
        this.noticeId = str;
    }

    public final void setShareType(int i) {
        this.shareType = i;
    }

    public final void setWithoutPanel(int i) {
        this.withoutPanel = i;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFrom = str;
    }

    public final void setEnterMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterMethod = str;
    }

    public final void setExtraMob(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.extraMob = map;
    }

    public final void setUid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uid = str;
    }
}

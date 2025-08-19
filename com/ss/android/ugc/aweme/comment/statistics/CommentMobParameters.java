package com.ss.android.ugc.aweme.comment.statistics;

import X.C1053310dPK;
import X.InterfaceC1051350dMA;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentMobParameters implements Serializable {
    public transient InterfaceC1051350dMA a;
    public String accountType;
    public String authorId;
    public Aweme aweme;
    public int awemeType;
    public String clickType;
    public String closeMethod;
    public String commentCategory;
    public String commentId;
    public String emojiToKeyboardMethod;
    public String enterFrom;
    public Map<String, String> extraMobParams;
    public String groupId;
    public Integer hasImageChallengeHint;
    public boolean ignoreMobCmtPicButtonClick;
    public String isQuickCommentMethod;
    public String picChallengeEnterMethod;
    public String relationTag;
    public String relationTagReply;
    public String typeContent;

    public final String getAccountType() {
        return this.accountType;
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final int getAwemeType() {
        return this.awemeType;
    }

    public final String getClickType() {
        return this.clickType;
    }

    public final String getCloseMethod() {
        return this.closeMethod;
    }

    public final String getCommentCategory() {
        return this.commentCategory;
    }

    public final String getCommentId() {
        return this.commentId;
    }

    public final InterfaceC1051350dMA getCommentTrackNode() {
        return this.a;
    }

    public final String getEmojiToKeyboardMethod() {
        return this.emojiToKeyboardMethod;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final Map<String, String> getExtraMobParams() {
        return this.extraMobParams;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final Integer getHasImageChallengeHint() {
        return this.hasImageChallengeHint;
    }

    public final boolean getIgnoreMobCmtPicButtonClick() {
        return this.ignoreMobCmtPicButtonClick;
    }

    public final String getPicChallengeEnterMethod() {
        return this.picChallengeEnterMethod;
    }

    public final String getRelationTag() {
        return this.relationTag;
    }

    public final String getRelationTagReply() {
        return this.relationTagReply;
    }

    public final String getTypeContent() {
        return this.typeContent;
    }

    public final String isQuickCommentMethod() {
        return this.isQuickCommentMethod;
    }

    public final void setAccountType(String str) {
        this.accountType = str;
    }

    public final void setAuthorId(String str) {
        this.authorId = str;
    }

    public final void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public final void setAwemeType(int i) {
        this.awemeType = i;
    }

    public final void setCloseMethod(String str) {
        this.closeMethod = str;
    }

    public final void setCommentCategory(String str) {
        this.commentCategory = str;
    }

    public final void setCommentId(String str) {
        this.commentId = str;
    }

    public final void setCommentTrackNode(InterfaceC1051350dMA interfaceC1051350dMA) {
        this.a = interfaceC1051350dMA;
    }

    public final void setEmojiToKeyboardMethod(String str) {
        this.emojiToKeyboardMethod = str;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setExtraMobParams(Map<String, String> map) {
        this.extraMobParams = map;
    }

    public final void setGroupId(String str) {
        this.groupId = str;
    }

    public final void setHasImageChallengeHint(Integer num) {
        this.hasImageChallengeHint = num;
    }

    public final void setIgnoreMobCmtPicButtonClick(boolean z) {
        this.ignoreMobCmtPicButtonClick = z;
    }

    public final void setPicChallengeEnterMethod(String str) {
        this.picChallengeEnterMethod = str;
    }

    public final void setQuickCommentMethod(String str) {
        this.isQuickCommentMethod = str;
    }

    public final void setRelationTag(String str) {
        this.relationTag = str;
    }

    public final void setRelationTagReply(String str) {
        this.relationTagReply = str;
    }

    public final void setTypeContent(String str) {
        this.typeContent = str;
    }

    public final void setClickType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.clickType = str;
    }

    public CommentMobParameters(C1053310dPK builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.clickType = "";
        this.enterFrom = "";
        this.groupId = "";
        this.authorId = "";
        this.commentCategory = "";
        this.relationTag = "";
        this.relationTagReply = "";
        this.accountType = "";
        this.commentId = "";
        this.awemeType = -2;
        this.clickType = builder.LIZ;
        this.enterFrom = builder.LIZIZ;
        this.groupId = builder.LIZJ;
        this.authorId = builder.LIZLLL;
        this.commentCategory = builder.LJ;
        this.relationTag = builder.LJFF;
        this.relationTagReply = builder.LJI;
        this.accountType = builder.LJII;
        this.closeMethod = builder.LJIIIIZZ;
        this.typeContent = builder.LJIIIZ;
        this.emojiToKeyboardMethod = null;
        this.commentId = builder.LJIIJ;
        this.awemeType = builder.LJIIJJI;
        this.isQuickCommentMethod = null;
        this.extraMobParams = builder.LJIIL;
        this.a = builder.LJIILIIL;
        this.aweme = builder.LJIILJJIL;
    }
}

package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import com.bd.im.model.group.tag.UserTagModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class TagsState2 extends C05I4 {
    public final List<UserTagModel> commonMemberTagModel;
    public final String conversationId;
    public final IMMember member;
    public final String roleTagText;
    public final boolean totalShow;

    public final TagsState2 copy(boolean z, String str, List<UserTagModel> list, String str2, IMMember iMMember) {
        return new TagsState2(z, str, list, str2, iMMember);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TagsState2)) {
            return false;
        }
        TagsState2 tagsState2 = (TagsState2) obj;
        return this.totalShow == tagsState2.totalShow && Intrinsics.areEqual(this.roleTagText, tagsState2.roleTagText) && Intrinsics.areEqual(this.commonMemberTagModel, tagsState2.commonMemberTagModel) && Intrinsics.areEqual(this.conversationId, tagsState2.conversationId) && Intrinsics.areEqual(this.member, tagsState2.member);
    }

    public int hashCode() {
        int i = (this.totalShow ? 1231 : 1237) * 31;
        String str = this.roleTagText;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        List<UserTagModel> list = this.commonMemberTagModel;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.conversationId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        IMMember iMMember = this.member;
        return iHashCode3 + (iMMember != null ? iMMember.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TagsState2(totalShow=");
        sb.append(this.totalShow);
        sb.append(", roleTagText=");
        sb.append(this.roleTagText);
        sb.append(", commonMemberTagModel=");
        sb.append(this.commonMemberTagModel);
        sb.append(", conversationId=");
        sb.append(this.conversationId);
        sb.append(", member=");
        sb.append(this.member);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<UserTagModel> getCommonMemberTagModel() {
        return this.commonMemberTagModel;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final IMMember getMember() {
        return this.member;
    }

    public final String getRoleTagText() {
        return this.roleTagText;
    }

    public final boolean getTotalShow() {
        return this.totalShow;
    }

    public TagsState2() {
        this(false, null, null, null, null);
    }

    public TagsState2(boolean z, String str, List<UserTagModel> list, String str2, IMMember iMMember) {
        this.totalShow = z;
        this.roleTagText = str;
        this.commonMemberTagModel = list;
        this.conversationId = str2;
        this.member = iMMember;
    }
}

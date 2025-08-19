package com.ss.android.ugc.aweme.profile.settings;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class SpecialAccountStatusTextStruct {

    @SerializedName("block_content")
    public final String blockContent;

    @SerializedName("block_title")
    public final String blockTitle;

    @SerializedName("blocked_content")
    public final String blockedContent;

    @SerializedName("blocked_title")
    public final String blockedTitle;

    @SerializedName("private_content")
    public final String privateContent;

    @SerializedName("private_title")
    public final String privateTitle;

    public final SpecialAccountStatusTextStruct copy(String str, String str2, String str3, String str4, String str5, String str6) {
        return new SpecialAccountStatusTextStruct(str, str2, str3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpecialAccountStatusTextStruct)) {
            return false;
        }
        SpecialAccountStatusTextStruct specialAccountStatusTextStruct = (SpecialAccountStatusTextStruct) obj;
        return Intrinsics.areEqual(this.blockTitle, specialAccountStatusTextStruct.blockTitle) && Intrinsics.areEqual(this.blockContent, specialAccountStatusTextStruct.blockContent) && Intrinsics.areEqual(this.blockedTitle, specialAccountStatusTextStruct.blockedTitle) && Intrinsics.areEqual(this.blockedContent, specialAccountStatusTextStruct.blockedContent) && Intrinsics.areEqual(this.privateTitle, specialAccountStatusTextStruct.privateTitle) && Intrinsics.areEqual(this.privateContent, specialAccountStatusTextStruct.privateContent);
    }

    public int hashCode() {
        String str = this.blockTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.blockContent;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.blockedTitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.blockedContent;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.privateTitle;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.privateContent;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpecialAccountStatusTextStruct(blockTitle=");
        sb.append(this.blockTitle);
        sb.append(", blockContent=");
        sb.append(this.blockContent);
        sb.append(", blockedTitle=");
        sb.append(this.blockedTitle);
        sb.append(", blockedContent=");
        sb.append(this.blockedContent);
        sb.append(", privateTitle=");
        sb.append(this.privateTitle);
        sb.append(", privateContent=");
        sb.append(this.privateContent);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBlockContent() {
        return this.blockContent;
    }

    public final String getBlockTitle() {
        return this.blockTitle;
    }

    public final String getBlockedContent() {
        return this.blockedContent;
    }

    public final String getBlockedTitle() {
        return this.blockedTitle;
    }

    public final String getPrivateContent() {
        return this.privateContent;
    }

    public final String getPrivateTitle() {
        return this.privateTitle;
    }

    public SpecialAccountStatusTextStruct() {
        this("对方已被你拉黑", "你已拉黑对方，无法查看其作品", "暂无内容", "由于对方的隐私设置，你无法看到 Ta 的作品", "私密账号", "关注账号即可查看内容和喜欢");
    }

    public SpecialAccountStatusTextStruct(String str, String str2, String str3, String str4, String str5, String str6) {
        this.blockTitle = str;
        this.blockContent = str2;
        this.blockedTitle = str3;
        this.blockedContent = str4;
        this.privateTitle = str5;
        this.privateContent = str6;
    }
}

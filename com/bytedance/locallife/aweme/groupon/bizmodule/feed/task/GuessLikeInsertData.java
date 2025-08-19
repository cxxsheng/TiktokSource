package com.bytedance.locallife.aweme.groupon.bizmodule.feed.task;

import X.C975380bNd;
import com.bytedance.locallife.aweme.groupon.guesslike.data.ditoprotocol.GuessLikeNode;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GuessLikeInsertData {

    @SerializedName("node_data")
    public GuessLikeNode feedCardData;

    @SerializedName("index")
    public Integer index;

    @SerializedName("node_tag")
    public String nodeTag;

    @SerializedName("super_node_tag")
    public String superNodeTag;

    @SerializedName("tab_id")
    public Integer tabId;

    public final GuessLikeInsertData copy(String str, String str2, Integer num, GuessLikeNode guessLikeNode, Integer num2) {
        return new GuessLikeInsertData(str, str2, num, guessLikeNode, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GuessLikeInsertData)) {
            return false;
        }
        GuessLikeInsertData guessLikeInsertData = (GuessLikeInsertData) obj;
        return Intrinsics.areEqual(this.nodeTag, guessLikeInsertData.nodeTag) && Intrinsics.areEqual(this.superNodeTag, guessLikeInsertData.superNodeTag) && Intrinsics.areEqual(this.index, guessLikeInsertData.index) && Intrinsics.areEqual(this.feedCardData, guessLikeInsertData.feedCardData) && Intrinsics.areEqual(this.tabId, guessLikeInsertData.tabId);
    }

    public int hashCode() {
        String str = this.nodeTag;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.superNodeTag;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.index;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        GuessLikeNode guessLikeNode = this.feedCardData;
        int iHashCode4 = (iHashCode3 + (guessLikeNode == null ? 0 : guessLikeNode.hashCode())) * 31;
        Integer num2 = this.tabId;
        return iHashCode4 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuessLikeInsertData(nodeTag=");
        sb.append(this.nodeTag);
        sb.append(", superNodeTag=");
        sb.append(this.superNodeTag);
        sb.append(", index=");
        sb.append(this.index);
        sb.append(", feedCardData=");
        sb.append(this.feedCardData);
        sb.append(", tabId=");
        sb.append(this.tabId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final GuessLikeNode getFeedCardData() {
        return this.feedCardData;
    }

    public final Integer getIndex() {
        return this.index;
    }

    public final String getNodeTag() {
        return this.nodeTag;
    }

    public final String getSuperNodeTag() {
        return this.superNodeTag;
    }

    public final Integer getTabId() {
        return this.tabId;
    }

    public GuessLikeInsertData() {
        this(null, null, null, null, null);
    }

    public final GuessLikeNode obtainFinalGuessLikeNode() {
        GuessLikeNode guessLikeNode = this.feedCardData;
        if (guessLikeNode != null) {
            guessLikeNode.LJIIIIZZ = this.nodeTag;
            ((C975380bNd) guessLikeNode.LJIIIZ.getValue()).LIZ = this.superNodeTag;
        }
        return this.feedCardData;
    }

    public final void setFeedCardData(GuessLikeNode guessLikeNode) {
        this.feedCardData = guessLikeNode;
    }

    public final void setIndex(Integer num) {
        this.index = num;
    }

    public final void setNodeTag(String str) {
        this.nodeTag = str;
    }

    public final void setSuperNodeTag(String str) {
        this.superNodeTag = str;
    }

    public final void setTabId(Integer num) {
        this.tabId = num;
    }

    public GuessLikeInsertData(String str, String str2, Integer num, GuessLikeNode guessLikeNode, Integer num2) {
        this.nodeTag = str;
        this.superNodeTag = str2;
        this.index = num;
        this.feedCardData = guessLikeNode;
        this.tabId = num2;
    }
}

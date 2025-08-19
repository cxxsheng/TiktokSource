package com.ss.android.ugc.aweme.teen.base.model;

import X.C404590Fmw;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.teen.TeenMinorKnowledge;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class TeenWikiCard extends C404590Fmw {

    @SerializedName("knowledge_info")
    public final TeenMinorKnowledge knowledgeInfo;

    @SerializedName("related_knowledge_list")
    public final List<TeenMinorKnowledge> relatedKnowledgeList;

    public final TeenWikiCard copy(TeenMinorKnowledge teenMinorKnowledge, List<TeenMinorKnowledge> list) {
        return new TeenWikiCard(teenMinorKnowledge, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TeenWikiCard)) {
            return false;
        }
        TeenWikiCard teenWikiCard = (TeenWikiCard) obj;
        return Intrinsics.areEqual(this.knowledgeInfo, teenWikiCard.knowledgeInfo) && Intrinsics.areEqual(this.relatedKnowledgeList, teenWikiCard.relatedKnowledgeList);
    }

    public int hashCode() {
        TeenMinorKnowledge teenMinorKnowledge = this.knowledgeInfo;
        int iHashCode = (teenMinorKnowledge == null ? 0 : teenMinorKnowledge.hashCode()) * 31;
        List<TeenMinorKnowledge> list = this.relatedKnowledgeList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenWikiCard(knowledgeInfo=");
        sb.append(this.knowledgeInfo);
        sb.append(", relatedKnowledgeList=");
        sb.append(this.relatedKnowledgeList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final TeenMinorKnowledge getKnowledgeInfo() {
        return this.knowledgeInfo;
    }

    public final List<TeenMinorKnowledge> getRelatedKnowledgeList() {
        return this.relatedKnowledgeList;
    }

    public TeenWikiCard() {
        this(null, null);
    }

    public TeenWikiCard(TeenMinorKnowledge teenMinorKnowledge, List<TeenMinorKnowledge> list) {
        this.knowledgeInfo = teenMinorKnowledge;
        this.relatedKnowledgeList = list;
    }
}

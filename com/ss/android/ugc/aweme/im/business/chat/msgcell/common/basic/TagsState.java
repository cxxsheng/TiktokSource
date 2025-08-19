package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import X.C1724410urk;
import X.C1724420url;
import X.C1724430urm;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class TagsState extends C05I4 {
    public final String activeStatusText;
    public final Pair<Boolean, String> canClickActiveWithCid;
    public final C1724410urk clubState;
    public final C1724430urm fansValueTag;
    public final C1724420url identifyGroup;
    public final String roleTagText;
    public final boolean totalShow;

    public final TagsState copy(boolean z, String str, C1724420url c1724420url, String str2, C1724430urm c1724430urm, C1724410urk c1724410urk, Pair<Boolean, String> pair) {
        return new TagsState(z, str, c1724420url, str2, c1724430urm, c1724410urk, pair);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TagsState)) {
            return false;
        }
        TagsState tagsState = (TagsState) obj;
        return this.totalShow == tagsState.totalShow && Intrinsics.areEqual(this.roleTagText, tagsState.roleTagText) && Intrinsics.areEqual(this.identifyGroup, tagsState.identifyGroup) && Intrinsics.areEqual(this.activeStatusText, tagsState.activeStatusText) && Intrinsics.areEqual(this.fansValueTag, tagsState.fansValueTag) && Intrinsics.areEqual(this.clubState, tagsState.clubState) && Intrinsics.areEqual(this.canClickActiveWithCid, tagsState.canClickActiveWithCid);
    }

    public int hashCode() {
        int i = (this.totalShow ? 1231 : 1237) * 31;
        String str = this.roleTagText;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C1724420url c1724420url = this.identifyGroup;
        int iHashCode2 = (iHashCode + (c1724420url == null ? 0 : c1724420url.hashCode())) * 31;
        String str2 = this.activeStatusText;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        C1724430urm c1724430urm = this.fansValueTag;
        int iHashCode4 = (iHashCode3 + (c1724430urm == null ? 0 : c1724430urm.hashCode())) * 31;
        C1724410urk c1724410urk = this.clubState;
        int iHashCode5 = (iHashCode4 + (c1724410urk == null ? 0 : c1724410urk.hashCode())) * 31;
        Pair<Boolean, String> pair = this.canClickActiveWithCid;
        return iHashCode5 + (pair != null ? pair.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TagsState(totalShow=");
        sb.append(this.totalShow);
        sb.append(", roleTagText=");
        sb.append(this.roleTagText);
        sb.append(", identifyGroup=");
        sb.append(this.identifyGroup);
        sb.append(", activeStatusText=");
        sb.append(this.activeStatusText);
        sb.append(", fansValueTag=");
        sb.append(this.fansValueTag);
        sb.append(", clubState=");
        sb.append(this.clubState);
        sb.append(", canClickActiveWithCid=");
        sb.append(this.canClickActiveWithCid);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getActiveStatusText() {
        return this.activeStatusText;
    }

    public final Pair<Boolean, String> getCanClickActiveWithCid() {
        return this.canClickActiveWithCid;
    }

    public final C1724410urk getClubState() {
        return this.clubState;
    }

    public final C1724430urm getFansValueTag() {
        return this.fansValueTag;
    }

    public final C1724420url getIdentifyGroup() {
        return this.identifyGroup;
    }

    public final String getRoleTagText() {
        return this.roleTagText;
    }

    public final boolean getTotalShow() {
        return this.totalShow;
    }

    public TagsState() {
        this(false, null, null, null, null, null, null);
    }

    public TagsState(boolean z, String str, C1724420url c1724420url, String str2, C1724430urm c1724430urm, C1724410urk c1724410urk, Pair<Boolean, String> pair) {
        this.totalShow = z;
        this.roleTagText = str;
        this.identifyGroup = c1724420url;
        this.activeStatusText = str2;
        this.fansValueTag = c1724430urm;
        this.clubState = c1724410urk;
        this.canClickActiveWithCid = pair;
    }
}

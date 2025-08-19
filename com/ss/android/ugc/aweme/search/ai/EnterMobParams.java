package com.ss.android.ugc.aweme.search.ai;

import X.C1204270hKo;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class EnterMobParams implements Serializable {
    public static final C1204270hKo Companion = new Object() { // from class: X.0hKo
    };
    public final String enterFrom;
    public final String enterFromAiCard;
    public final String enterFromSecond;
    public final String enterMethod;
    public String enterType;
    public final String groupId;
    public final String preSearchId;

    public final EnterMobParams copy(String enterFrom, String str, String str2, String str3, String preSearchId, String groupId, String enterFromAiCard) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(preSearchId, "preSearchId");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(enterFromAiCard, "enterFromAiCard");
        return new EnterMobParams(enterFrom, str, str2, str3, preSearchId, groupId, enterFromAiCard);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterMobParams)) {
            return false;
        }
        EnterMobParams enterMobParams = (EnterMobParams) obj;
        return Intrinsics.areEqual(this.enterFrom, enterMobParams.enterFrom) && Intrinsics.areEqual(this.enterFromSecond, enterMobParams.enterFromSecond) && Intrinsics.areEqual(this.enterMethod, enterMobParams.enterMethod) && Intrinsics.areEqual(this.enterType, enterMobParams.enterType) && Intrinsics.areEqual(this.preSearchId, enterMobParams.preSearchId) && Intrinsics.areEqual(this.groupId, enterMobParams.groupId) && Intrinsics.areEqual(this.enterFromAiCard, enterMobParams.enterFromAiCard);
    }

    public int hashCode() {
        int iHashCode = this.enterFrom.hashCode() * 31;
        String str = this.enterFromSecond;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.enterMethod;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.enterType;
        return ((((((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.preSearchId.hashCode()) * 31) + this.groupId.hashCode()) * 31) + this.enterFromAiCard.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterMobParams(enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", enterFromSecond=");
        sb.append(this.enterFromSecond);
        sb.append(", enterMethod=");
        sb.append(this.enterMethod);
        sb.append(", enterType=");
        sb.append(this.enterType);
        sb.append(", preSearchId=");
        sb.append(this.preSearchId);
        sb.append(", groupId=");
        sb.append(this.groupId);
        sb.append(", enterFromAiCard=");
        sb.append(this.enterFromAiCard);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterFromAiCard() {
        return this.enterFromAiCard;
    }

    public final String getEnterFromSecond() {
        return this.enterFromSecond;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getEnterType() {
        return this.enterType;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getPreSearchId() {
        return this.preSearchId;
    }

    public final void setEnterType(String str) {
        this.enterType = str;
    }

    public EnterMobParams(String enterFrom, String str, String str2, String str3, String preSearchId, String groupId, String enterFromAiCard) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(preSearchId, "preSearchId");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(enterFromAiCard, "enterFromAiCard");
        this.enterFrom = enterFrom;
        this.enterFromSecond = str;
        this.enterMethod = str2;
        this.enterType = str3;
        this.preSearchId = preSearchId;
        this.groupId = groupId;
        this.enterFromAiCard = enterFromAiCard;
    }
}

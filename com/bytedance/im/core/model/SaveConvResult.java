package com.bytedance.im.core.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class SaveConvResult {
    public final String LIZ;
    public final Conversation LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public List<? extends Member> LJ;
    public final boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SaveConvResult)) {
            return false;
        }
        SaveConvResult saveConvResult = (SaveConvResult) obj;
        return Intrinsics.areEqual(this.LIZ, saveConvResult.LIZ) && Intrinsics.areEqual(this.LIZIZ, saveConvResult.LIZIZ) && this.LIZJ == saveConvResult.LIZJ && this.LIZLLL == saveConvResult.LIZLLL && Intrinsics.areEqual(this.LJ, saveConvResult.LJ) && this.LJFF == saveConvResult.LJFF;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Conversation conversation = this.LIZIZ;
        int iHashCode2 = (((((iHashCode + (conversation == null ? 0 : conversation.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        List<? extends Member> list = this.LJ;
        return ((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SaveConvResult(conversationId=");
        sb.append(this.LIZ);
        sb.append(", conversation=");
        sb.append(this.LIZIZ);
        sb.append(", isNew=");
        sb.append(this.LIZJ);
        sb.append(", isUpdateStranger=");
        sb.append(this.LIZLLL);
        sb.append(", memberList=");
        sb.append(this.LJ);
        sb.append(", hasError=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public SaveConvResult(String str, Conversation conversation, boolean z, boolean z2, List<? extends Member> list, boolean z3) {
        this.LIZ = str;
        this.LIZIZ = conversation;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = list;
        this.LJFF = z3;
    }
}

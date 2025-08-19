package com.ss.android.ecom.pigeon.user.dto;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class SelectUserEntryParams {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final String LJFF;
    public final String LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, Integer.valueOf(this.LJ), this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SelectUserEntryParams) {
            return CheckNpe.checkEqual(((SelectUserEntryParams) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SelectUserEntryParams:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public SelectUserEntryParams(String pigeonBizType, String conversationId, String content, String msgExtParamsJsonString, int i, String category, String messageId) {
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(msgExtParamsJsonString, "msgExtParamsJsonString");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        this.LIZ = pigeonBizType;
        this.LIZIZ = conversationId;
        this.LIZJ = content;
        this.LIZLLL = msgExtParamsJsonString;
        this.LJ = i;
        this.LJFF = category;
        this.LJI = messageId;
    }
}

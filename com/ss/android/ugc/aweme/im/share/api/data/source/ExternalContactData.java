package com.ss.android.ugc.aweme.im.share.api.data.source;

import X.C0FF8;
import X.C1723450uqC;
import X.C1748690vUu;
import X.C1749990vX0;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class ExternalContactData implements Serializable {
    public final Long convShortId;
    public final Map<String, Object> extra;
    public final String secUid;
    public final Long uid;

    public final ExternalContactData copy(Map<String, ? extends Object> map, Long l, String str, Long l2) {
        return new ExternalContactData(map, l, str, l2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExternalContactData)) {
            return false;
        }
        ExternalContactData externalContactData = (ExternalContactData) obj;
        return Intrinsics.areEqual(this.extra, externalContactData.extra) && Intrinsics.areEqual(this.uid, externalContactData.uid) && Intrinsics.areEqual(this.secUid, externalContactData.secUid) && Intrinsics.areEqual(this.convShortId, externalContactData.convShortId);
    }

    public int hashCode() {
        Map<String, Object> map = this.extra;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Long l = this.uid;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.secUid;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Long l2 = this.convShortId;
        return iHashCode3 + (l2 != null ? l2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExternalContactData(extra=");
        sb.append(this.extra);
        sb.append(", uid=");
        sb.append(this.uid);
        sb.append(", secUid=");
        sb.append(this.secUid);
        sb.append(", convShortId=");
        sb.append(this.convShortId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getConvShortId() {
        return this.convShortId;
    }

    public final Map<String, Object> getExtra() {
        return this.extra;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final Long getUid() {
        return this.uid;
    }

    public final IMContact toIMContact() {
        Conversation conversationLJIILJJIL;
        if (!C1748690vUu.LIZ(this.secUid) && C1749990vX0.LIZJ(this.uid) <= 0) {
            if (C1749990vX0.LIZJ(this.convShortId) <= 0 || (conversationLJIILJJIL = C1723450uqC.LIZ().LJIILJJIL(C1749990vX0.LIZJ(this.convShortId))) == null) {
                return null;
            }
            return ConversationExtKt.LLLF(conversationLJIILJJIL);
        }
        C0FF8 c0ff8 = new C0FF8();
        String strLJ = C1749990vX0.LJ(this.uid);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = strLJ;
        userRequestParam.LIZIZ = this.secUid;
        UserRequestParam userRequestParam2 = c0ff8.LIZ;
        userRequestParam2.LJ = "ExternalContactData-toIMContact";
        return IMUserRepository.LJIILJJIL(userRequestParam2, null);
    }

    public ExternalContactData(Map<String, ? extends Object> map, Long l, String str, Long l2) {
        this.extra = map;
        this.uid = l;
        this.secUid = str;
        this.convShortId = l2;
    }
}

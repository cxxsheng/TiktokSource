package com.ss.android.ecom.pigeon.base.api.conversation;

import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class IMConversationCreateModel {
    public List<PigeonCreateParticipant> LIZ = CollectionsKt__CollectionsKt.emptyList();
    public int LIZIZ = -1;
    public String LIZJ = "";
    public String LIZLLL = "";
    public String LJ = "";
    public final Map<String, String> LJFF = MapsKt__MapsKt.emptyMap();

    public final void setInboxType(int i) {
        this.LIZIZ = i;
    }

    public static final class PigeonCreateParticipant {
        public String LIZ = "";
        public String LIZIZ = "";

        public final void setBizRole(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.LIZIZ = str;
        }

        public final void setUserId(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.LIZ = str;
        }
    }

    public final void setConGroupId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJ = str;
    }

    public final void setParticipantIdAndBizRole(List<PigeonCreateParticipant> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.LIZ = list;
    }

    public final void setPigeonBizType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZJ = str;
    }

    public final void setPigeonShopId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZLLL = str;
    }
}

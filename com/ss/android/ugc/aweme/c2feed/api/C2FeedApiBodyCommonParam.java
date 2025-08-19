package com.ss.android.ugc.aweme.c2feed.api;

import X.C787702vg;
import X.C921203c7;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.c2feed.flow.C2FeedApiBodyExt;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class C2FeedApiBodyCommonParam implements C2FeedApiBodyExt {
    public static C2FeedApiBodyCommonParam LJJIIJ() {
        return new C2FeedApiBodyCommonParam();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.c2feed.flow.C2FeedApiBodyExt
    public final boolean LJIILLIIL(C921203c7 bodyParams) {
        Intrinsics.checkNotNullParameter(bodyParams, "bodyParams");
        if ((!Intrinsics.areEqual(bodyParams.LIZ, "homepage_square") && !Intrinsics.areEqual(bodyParams.LIZ, "homepage_search_home")) || bodyParams.LIZIZ.u != 1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.c2feed.flow.C2FeedApiBodyExt
    public final void LJIILIIL(JsonObject json, C921203c7 bodyParams) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(bodyParams, "bodyParams");
        C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
        String eventType = bodyParams.LIZ;
        c2VariableStore.getClass();
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        int i = C2VariableStore.LJIIIZ(eventType).LJIILLIIL;
        int iLJIIZILJ = C2VariableStore.LJIIZILJ(bodyParams.LIZ);
        String eventType2 = bodyParams.LIZ;
        Intrinsics.checkNotNullParameter(eventType2, "eventType");
        int i2 = C2VariableStore.LJIIIZ(eventType2).LJIJ;
        String eventType3 = bodyParams.LIZ;
        Intrinsics.checkNotNullParameter(eventType3, "eventType");
        String str = C2VariableStore.LJIIIZ(eventType3).LJIJI;
        String eventType4 = bodyParams.LIZ;
        Intrinsics.checkNotNullParameter(eventType4, "eventType");
        String str2 = C2VariableStore.LJIIIZ(eventType4).LJIJJ;
        C2VariableStore.LJIL(eventType4, "");
        json.addProperty("req_offset", String.valueOf(i));
        json.addProperty("list_req_cnt", String.valueOf(iLJIIZILJ));
        json.addProperty("session_req_cnt", String.valueOf(i2));
        String eventType5 = bodyParams.LIZ;
        Intrinsics.checkNotNullParameter(eventType5, "eventType");
        int i3 = C2VariableStore.LJIIIZ(eventType5).LJJ;
        String eventType6 = bodyParams.LIZ;
        Intrinsics.checkNotNullParameter(eventType6, "eventType");
        int i4 = C2VariableStore.LJIIIZ(eventType6).LJJI;
        json.addProperty("req_offset_for_action", String.valueOf(i3));
        json.addProperty("list_req_cnt_for_action", String.valueOf(i4));
        if (StringExtKt.isNotNullOrEmpty(str) && str != null) {
            json.addProperty("enter_from_page", str);
        }
        if (StringExtKt.isNotNullOrEmpty(str2) && iLJIIZILJ == 0 && i2 == 0 && str2 != null) {
            json.addProperty("feed_aweme_gid", str2);
        }
    }
}

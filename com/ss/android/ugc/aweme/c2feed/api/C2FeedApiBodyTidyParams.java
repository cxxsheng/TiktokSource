package com.ss.android.ugc.aweme.c2feed.api;

import X.C01A6;
import X.C1BH6;
import X.C787702vg;
import X.C921203c7;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.c2feed.flow.C2FeedApiBodyExt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class C2FeedApiBodyTidyParams implements C2FeedApiBodyExt {
    public static C2FeedApiBodyTidyParams LJJIIJ() {
        return new C2FeedApiBodyTidyParams();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.c2feed.flow.C2FeedApiBodyExt
    public final boolean LJIILLIIL(C921203c7 bodyParams) {
        Intrinsics.checkNotNullParameter(bodyParams, "bodyParams");
        if (!Intrinsics.areEqual(bodyParams.LIZ, "homepage_square")) {
            if (Intrinsics.areEqual(bodyParams.LIZ, "homepage_search_home") && C01A6.LIZ()) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.c2feed.flow.C2FeedApiBodyExt
    public final void LJIILIIL(JsonObject json, C921203c7 bodyParams) {
        Unit unit;
        String str;
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(bodyParams, "bodyParams");
        C1BH6 c1bh6 = bodyParams.LIZIZ;
        try {
            Boolean bool = c1bh6.N;
            if (bool != null) {
                if (bool.booleanValue()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                json.addProperty("is_tidy", str);
            }
            String str2 = c1bh6.f4599O;
            if (str2 != null) {
                json.addProperty("pre_log_id", str2);
            }
            String str3 = c1bh6.P;
            if (str3 != null) {
                json.addProperty("pre_item_ids", str3);
            }
            String str4 = c1bh6.Q;
            if (str4 != null) {
                json.addProperty("pre_item_from", str4);
            }
            String str5 = c1bh6.R;
            if (str5 != null) {
                json.addProperty("only_item_id", str5);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.c2.api.c2f4", "apar2", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}

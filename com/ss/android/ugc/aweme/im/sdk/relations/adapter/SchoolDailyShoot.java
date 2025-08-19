package com.ss.android.ugc.aweme.im.sdk.relations.adapter;

import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.SchoolInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SchoolDailyShoot extends BaseInfo {
    public final SchoolInfo b;

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo
    public final boolean LIZIZ(Object obj) {
        return obj instanceof SchoolDailyShoot;
    }

    public SchoolDailyShoot(SchoolInfo schoolInfo) {
        Intrinsics.checkNotNullParameter(schoolInfo, "schoolInfo");
        this.b = schoolInfo;
    }
}

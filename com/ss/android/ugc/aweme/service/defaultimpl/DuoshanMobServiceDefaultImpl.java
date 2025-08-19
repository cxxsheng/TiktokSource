package com.ss.android.ugc.aweme.service.defaultimpl;

import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.service.IDuoshanMobService;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DuoshanMobServiceDefaultImpl implements IDuoshanMobService {
    public static volatile DuoshanMobServiceDefaultImpl LIZ;

    public static DuoshanMobServiceDefaultImpl LJI() {
        if (LIZ == null) {
            synchronized (DuoshanMobServiceDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new DuoshanMobServiceDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IDuoshanMobService
    public final void LIZIZ(Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    @Override // com.ss.android.ugc.aweme.service.IDuoshanMobService
    public final void LIZJ(Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    @Override // com.ss.android.ugc.aweme.service.IDuoshanMobService
    public final void LIZLLL() {
    }

    @Override // com.ss.android.ugc.aweme.service.IDuoshanMobService
    public final String LJ() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.service.IDuoshanMobService
    public final void LJFF(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
    }

    @Override // com.ss.android.ugc.aweme.service.IDuoshanMobService
    public final Integer getFollowFromType(String str) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.service.IDuoshanMobService
    public final Map<String, String> LIZ(Bundle bundle) {
        return MapsKt__MapsKt.emptyMap();
    }
}

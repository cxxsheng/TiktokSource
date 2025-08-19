package com.ss.android.ugc.aweme.discover.model;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class CommerceVideoLoadMoreAweme extends Aweme implements CommerceVideoLoadMoreProvider, AwemePositionHandler {
    public static final Companion Companion = new Companion();
    public transient CommerceVideoLoadMoreMobData a = new CommerceVideoLoadMoreMobData(null, null, null, null);

    public static final class Companion {
    }

    @Override // com.ss.android.ugc.aweme.discover.model.AwemePositionHandler
    public boolean enableCustomAwemeIndex() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.AwemePositionHandler
    public int getCustomAwemeIndex() {
        return 0;
    }

    public String getMobEnterMethod() {
        return this.a.LIZ();
    }

    public String getMobSearchId() {
        return this.a.LIZIZ();
    }

    public String getMobSearchInnerVid() {
        return this.a.LIZJ();
    }

    public String getMobSearchOuterTokenType() {
        return this.a.LIZLLL();
    }

    public final void injectMob(CommerceVideoLoadMoreMobData mobData) {
        Intrinsics.checkNotNullParameter(mobData, "mobData");
        this.a = mobData;
    }
}

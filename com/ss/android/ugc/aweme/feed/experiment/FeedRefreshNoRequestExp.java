package com.ss.android.ugc.aweme.feed.experiment;

import X.C20234813zj;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("feed_refresh_no_request")
/* loaded from: classes36.dex */
public final class FeedRefreshNoRequestExp {

    @Group(isDefault = true, value = "不开启")
    public static final C20234813zj LIZ = new C20234813zj(0, new Integer[]{0}, new Integer[]{2400}, 300, 0, 2400);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(397));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(398));

    public static final C20234813zj LIZ() {
        return (C20234813zj) LIZIZ.getValue();
    }
}

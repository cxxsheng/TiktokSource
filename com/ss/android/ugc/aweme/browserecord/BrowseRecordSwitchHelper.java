package com.ss.android.ugc.aweme.browserecord;

import X.C01Q7;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class BrowseRecordSwitchHelper {
    public static final Lazy LIZ;

    static {
        C01Q7.LIZ.getThresholds();
        LIZ = LazyKt__LazyJVMKt.lazy((BrowseRecordSwitchHelper$keva$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.browserecord.BrowseRecordSwitchHelper$keva$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Keva invoke() {
                return Keva.getRepo("aweme_browse_record_key");
            }
        });
    }
}

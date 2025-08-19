package com.ss.android.ugc.aweme.im.sdk.hello;

import X.C1737680vD9;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes29.dex */
public final class SceneSayHelloInfo {
    public static final C1737680vD9 LIZLLL = new C1737680vD9();
    public static final Lazy<Set<String>> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(651));
    public final boolean LIZ;
    public final int LIZIZ;
    public final long LIZJ;

    public final boolean LIZ() {
        if (System.currentTimeMillis() - this.LIZJ > 0) {
            return true;
        }
        return false;
    }

    public SceneSayHelloInfo(String recHelloValue) {
        Intrinsics.checkNotNullParameter(recHelloValue, "recHelloValue");
        this.LIZ = true;
        this.LIZIZ = -1;
        try {
            if (StringsKt__StringsKt.contains$default((CharSequence) recHelloValue, (CharSequence) Constants.COLON_SEPARATOR, false, 2, (Object) null)) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) recHelloValue, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
                if (listSplit$default.size() < 2) {
                    this.LIZ = false;
                    return;
                }
                this.LIZIZ = Integer.parseInt((String) listSplit$default.get(0));
                this.LIZJ = Long.parseLong((String) listSplit$default.get(1)) * 1000;
                this.LIZ = true;
                return;
            }
            this.LIZ = false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.hel1.sce11", "<i", "java/lang/Exception", ProfileManager.VERSION);
            this.LIZ = false;
        }
    }
}

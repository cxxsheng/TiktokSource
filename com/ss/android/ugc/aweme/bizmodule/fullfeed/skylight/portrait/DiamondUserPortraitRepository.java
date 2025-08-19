package com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.portrait;

import X.C1361870lR0;
import X.C1361880lR1;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class DiamondUserPortraitRepository {
    public final String LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 126));

    public final Keva LIZIZ() {
        return (Keva) this.LIZIZ.getValue();
    }

    public final C1361870lR0 LIZ() {
        String string = LIZIZ().getString("key_diamond_portrait_params", "");
        if (!TextUtils.isEmpty(string)) {
            try {
                Object objFromJson = GsonUtil.fromJson(string, (Class<Object>) C1361870lR0.class);
                Intrinsics.checkNotNull(objFromJson);
                return (C1361870lR0) objFromJson;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.sky.por.dia7", "gdia1porp", "java/lang/Exception", ProfileManager.VERSION);
                return new C1361870lR0(new C1361880lR1());
            }
        }
        return new C1361870lR0(new C1361880lR1());
    }

    public DiamondUserPortraitRepository(String str) {
        this.LIZ = str;
    }
}

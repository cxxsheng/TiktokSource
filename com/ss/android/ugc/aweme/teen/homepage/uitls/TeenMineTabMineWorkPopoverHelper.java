package com.ss.android.ugc.aweme.teen.homepage.uitls;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

/* loaded from: classes22.dex */
public final class TeenMineTabMineWorkPopoverHelper {
    public static final /* synthetic */ int LIZIZ = 0;
    public final Lazy LIZ = UiExtKt.LJJI(AFLambdaS326S0000000_28.get$arr$(604));

    public static long LIZ() {
        TimeManager timeManager = TimeManager.INSTANCE;
        timeManager.LIZ(AppContextManager.INSTANCE.getApplicationContext());
        Long lValueOf = Long.valueOf(timeManager.getCurrentTime());
        if (lValueOf.longValue() > 0) {
            return lValueOf.longValue();
        }
        return System.currentTimeMillis();
    }
}

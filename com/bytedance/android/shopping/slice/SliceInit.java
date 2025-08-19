package com.bytedance.android.shopping.slice;

import X.C337140D3l;
import android.content.Context;
import com.bytedance.android.ec.core.slice.ectag.ECTagTemplatePreload;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;

/* loaded from: classes53.dex */
public final class SliceInit {
    public static final SliceInit INSTANCE = new SliceInit();

    @JvmStatic
    public static final void init(Context context) {
        if (context != null) {
            C337140D3l.LJII("preload slice");
            try {
                PdpSliceRegister.LIZ.getClass();
                PdpSliceRegister.LIZ(context);
                ECTagTemplatePreload.LIZ(context);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sl.sli33", "in", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}

package com.bytedance.android.takeout.store.view;

import com.bytedance.android.blender.base.core.util.Logger;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;

/* loaded from: classes7.dex */
public final class TakeoutTemplateMgr {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);

    public static void LIZ() {
        try {
            if (!LIZ.compareAndSet(false, true)) {
                return;
            }
            SliceRender sliceRender = SliceRender.INSTANCE;
            sliceRender.registerCustomElement("ECTakeoutShopPlayer", AFLambdaS368S0000000_14.get$arr$(187));
            sliceRender.registerCustomElement("ECTakeoutShopSkeleton", AFLambdaS368S0000000_14.get$arr$(188));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.tak.sto.v.tak6", "injcuswid", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZIZ("register custom widget error", th);
        }
    }
}

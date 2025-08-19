package com.ss.android.ugc.aweme.lancet.image;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.PipelineDraweeController;
import com.facebook.drawee.controller.AbstractDraweeControllerBuilder;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.image.experiment.ABIgnoreCacheOnlyFirst;
import java.lang.reflect.Field;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes32.dex */
public class IgnoreCacheOnlyFirstLancet {
    public static Field mTryCacheOnlyFirst;

    static {
        initField();
    }

    public static void initField() {
        try {
            Field declaredField = AbstractDraweeControllerBuilder.class.getDeclaredField("mTryCacheOnlyFirst");
            mTryCacheOnlyFirst = declaredField;
            declaredField.setAccessible(true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.ima.ig", "infie", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("IgnoreCacheOnlyFirstLancet", "static initializer: ", th);
        }
    }

    public PipelineDraweeController obtainController() {
        if (ABIgnoreCacheOnlyFirst.LIZ().LIZ() == 2) {
            try {
                mTryCacheOnlyFirst.setBoolean(This.get(), false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.ima.ig", "obtcon25", "java/lang/Throwable", ProfileManager.VERSION);
                ALog.e("IgnoreCacheOnlyFirstLancet", "obtainController error", th);
            }
        }
        return (PipelineDraweeController) Origin.call();
    }

    public void setControllerInner(ImageRequest[] imageRequestArr, ImageRequest imageRequest, boolean z) {
        ABIgnoreCacheOnlyFirst.LIZ().getClass();
        Origin.callVoid();
    }
}

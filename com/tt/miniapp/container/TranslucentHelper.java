package com.tt.miniapp.container;

import android.app.Activity;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.tt.miniapp.event.Event;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS78S0210000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class TranslucentHelper {
    public static final TranslucentHelper INSTANCE = new TranslucentHelper();
    public static final Lazy useTransparentConvert$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(527));
    public static final Lazy delayTime$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(525));
    public static final Lazy needToSetElevation$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(526));

    public final long duration(long j, long j2) {
        return j < j2 ? j2 - j : j - j2;
    }

    public final long getDelayTime() {
        return ((Number) delayTime$delegate.getValue()).longValue();
    }

    public final boolean getNeedToSetElevation() {
        return ((Boolean) needToSetElevation$delegate.getValue()).booleanValue();
    }

    public final boolean getUseTransparentConvert() {
        return ((Boolean) useTransparentConvert$delegate.getValue()).booleanValue();
    }

    public final void onConvertFromTranslucent(Activity activity, TranslucentListener listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(listener, "listener");
        BdpPool.execute(new ALambdaS536S0200000_11(activity, listener, 113));
    }

    public final Method getActivityMethodByReflect(String str, Class<?>... clsArr) throws NoSuchMethodException, SecurityException {
        Method declaredMethod;
        if (clsArr.length == 0) {
            declaredMethod = Activity.class.getDeclaredMethod(str, new Class[0]);
        } else {
            declaredMethod = Activity.class.getDeclaredMethod(str, clsArr[0], clsArr[1]);
        }
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    public final void convertActivityToTranslucent(Activity activity, boolean z, TranslucentListener listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(listener, "listener");
        BdpPool.execute(new ALambdaS78S0210000_11(activity, listener, z, 3));
    }

    public final void reportConvertResult(BdpAppContext bdpAppContext, boolean z, boolean z2, long j) {
        SchemaInfo schemeInfo;
        String str;
        IAppInfo appInfo;
        MetaInfo metaInfo = null;
        if (bdpAppContext != null && (appInfo = bdpAppContext.getAppInfo()) != null) {
            schemeInfo = appInfo.getSchemeInfo();
            metaInfo = appInfo.getMetaInfo();
        } else {
            schemeInfo = null;
        }
        Event.Builder builder = Event.builder("mp_convert_translucent_result", bdpAppContext, schemeInfo, metaInfo);
        String str2 = "fail";
        if (!z) {
            str = "fail";
        } else {
            str = "true";
        }
        builder.kv("is_host_stack", str);
        if (z2) {
            str2 = "success";
        }
        builder.kv("convert_result", str2);
        builder.kv("duration", Long.valueOf(j));
        builder.flush();
    }

    public interface TranslucentListener {
        void onConvertFromTranslucent(boolean z);

        void onConvertToTranslucent(boolean z, long j);

        public static final class DefaultImpls {
            public static /* synthetic */ void onConvertToTranslucent$default(TranslucentListener translucentListener, boolean z, long j, int i, Object obj) {
                if (obj == null) {
                    if ((i & 2) != 0) {
                        j = 0;
                    }
                    translucentListener.onConvertToTranslucent(z, j);
                    return;
                }
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onConvertToTranslucent");
            }
        }
    }
}

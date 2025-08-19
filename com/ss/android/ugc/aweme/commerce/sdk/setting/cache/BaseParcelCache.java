package com.ss.android.ugc.aweme.commerce.sdk.setting.cache;

import X.C1026120chT;
import X.C1921120zz1;
import android.os.Parcelable;
import com.bytedance.android.ec.sdk.helper.ECALogService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.service.models.MallTabIconConfig;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.parcel.runtime.AutoParcelManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

/* loaded from: classes18.dex */
public abstract class BaseParcelCache<T> {
    public static final /* synthetic */ int LIZLLL = 0;
    public T LIZIZ;
    public boolean LIZ = true;
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(262));

    public final MallTabIconConfig LIZIZ() {
        C1921120zz1.LIZ.getClass();
        final MallTabIconConfig mallTabIconConfig = C1921120zz1.LIZIZ;
        ECALogService eCALogService = ECALogService.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadAndFlush parcelable: ");
        sb.append(mallTabIconConfig instanceof Parcelable);
        eCALogService.logINFO("ParcelCache", StringBuilderCache.release(sb));
        if (mallTabIconConfig != null) {
            ThreadPoolHelper.getDefaultExecutor().submit(new Runnable() { // from class: X.0cir
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        byte[] bArrParcel = AutoParcelManager.getInstance().parcel(mallTabIconConfig);
                        Keva keva = (Keva) this.LIZJ.getValue();
                        ((C1026120chT) this).getClass();
                        keva.storeBytes(C1026120chT.LJI, bArrParcel);
                        ((Keva) this.LIZJ.getValue()).storeLong("shopping_parcel_local_cache_version", AppContextManager.INSTANCE.getUpdateVersionCode());
                        ECALogService eCALogService2 = ECALogService.INSTANCE;
                        this.getClass();
                        eCALogService2.logINFO("ParcelCache", "loadAndFlush flush");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.set.ca.BaseParcelCache$loadAndFlush$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        ECALogService eCALogService3 = ECALogService.INSTANCE;
                        this.getClass();
                        eCALogService3.logERROR("ParcelCache", e.getMessage());
                    }
                }
            });
        }
        return mallTabIconConfig;
    }

    public final synchronized T LIZ() {
        long j;
        long updateVersionCode;
        T t2 = this.LIZIZ;
        if (C1026120chT.LJFF && t2 != null) {
            return t2;
        }
        T t3 = null;
        try {
            j = ((Keva) this.LIZJ.getValue()).getLong("shopping_parcel_local_cache_version", -1L);
            updateVersionCode = AppContextManager.INSTANCE.getUpdateVersionCode();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.set.ca.bas162", "gonlca", "java/lang/Exception", ProfileManager.VERSION);
            ECALogService.INSTANCE.logERROR("ParcelCache", e.getMessage());
        }
        if (updateVersionCode != j) {
            if (j != -1) {
                ECALogService eCALogService = ECALogService.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getOnlyCache clear ");
                sb.append(updateVersionCode);
                sb.append(' ');
                sb.append(j);
                eCALogService.logINFO("ParcelCache", StringBuilderCache.release(sb));
                ((Keva) this.LIZJ.getValue()).clear();
            }
            return null;
        }
        T t4 = (T) AutoParcelManager.getInstance().unparcel(((Keva) this.LIZJ.getValue()).getBytes(C1026120chT.LJI, new byte[0]), C1026120chT.LJII);
        this.LIZIZ = t4;
        t3 = t4;
        return t3;
    }
}

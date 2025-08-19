package com.ss.android.ugc.aweme.enterprise.rifle;

import X.AbstractC1554610qRs;
import X.AbstractC1554660qRx;
import X.C1554620qRt;
import X.C1554630qRu;
import X.C1554650qRw;
import X.C1554670qRy;
import X.C1554770qS8;
import X.C1554780qS9;
import X.InterfaceC1554760qS7;
import android.app.Activity;
import android.content.Context;
import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.enterprise.rifle.container.EnterpriseActivityRifleContainer;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS126S1000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class EnterpriseRifleFactory {
    public static final LruCache<String, InterfaceC1554760qS7> LIZ = new LruCache<>(2);

    public static void LIZIZ(String str) {
        if (str != null && str.length() != 0) {
            LruCache<String, InterfaceC1554760qS7> lruCache = LIZ;
            InterfaceC1554760qS7 interfaceC1554760qS7 = lruCache.get(str);
            if (interfaceC1554760qS7 != null && interfaceC1554760qS7.LIZ()) {
                return;
            }
            InterfaceC1554760qS7 interfaceC1554760qS72 = lruCache.get(str);
            if (interfaceC1554760qS72 != null) {
                interfaceC1554760qS72.release();
            }
            lruCache.remove(str);
        }
    }

    public static InterfaceC1554760qS7 LIZ(Context context, String str, C1554630qRu c1554630qRu, EnterpriseRifleStage stage) {
        Class cls;
        Intrinsics.checkNotNullParameter(stage, "stage");
        if (context == null || !(context instanceof Activity) || str == null || str.length() == 0 || c1554630qRu == null) {
            return null;
        }
        LruCache<String, InterfaceC1554760qS7> lruCache = LIZ;
        InterfaceC1554760qS7 interfaceC1554760qS7 = lruCache.get(str);
        if (interfaceC1554760qS7 == null) {
            AbstractC1554660qRx abstractC1554660qRx = c1554630qRu.LIZIZ;
            if (abstractC1554660qRx instanceof C1554650qRw) {
                cls = EnterpriseActivityRifleContainer.class;
            } else if (abstractC1554660qRx instanceof C1554770qS8) {
                cls = C1554620qRt.class;
            } else if (abstractC1554660qRx instanceof C1554780qS9) {
                cls = C1554670qRy.class;
            } else {
                throw new NoWhenBranchMatchedException();
            }
            try {
                InterfaceC1554760qS7 interfaceC1554760qS72 = (InterfaceC1554760qS7) cls.newInstance();
                AbstractC1554610qRs abstractC1554610qRs = (AbstractC1554610qRs) interfaceC1554760qS72;
                if (abstractC1554610qRs != null) {
                    abstractC1554610qRs.LIZJ(context, str, c1554630qRu, stage);
                }
                if (interfaceC1554760qS72 instanceof EnterpriseActivityRifleContainer) {
                    ((EnterpriseActivityRifleContainer) interfaceC1554760qS72).p = new ALambdaS126S1000000_31(str, 9);
                }
                lruCache.put(str, interfaceC1554760qS72);
                return interfaceC1554760qS72;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.rif.ent40", "corgrifins1", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return interfaceC1554760qS7;
    }
}

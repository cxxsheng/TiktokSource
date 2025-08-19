package com.bytedance.android.xr.utils;

import X.C1830510xcs;
import X.InterfaceC1815200xEB;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xrsdk.api.host.storage.IXQKevaApiFactory;
import com.bytedance.android.xrtc.host.env.XrAppInfoImpl;
import com.bytedance.android.xrtc.host.storage.XQKevaApiFactoryImpl;
import com.ss.android.ugc.MonsterSingleTon;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class XrBaseKevaUtils {
    public final ConcurrentHashMap<String, InterfaceC1815200xEB> LIZ = new ConcurrentHashMap<>();
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((XrBaseKevaUtils$kevaFactory$2) new Function0<IXQKevaApiFactory>() { // from class: com.bytedance.android.xr.utils.XrBaseKevaUtils$kevaFactory$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ IXQKevaApiFactory invoke() {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IXQKevaApiFactory.class, false);
            if (serviceFromMap != null) {
                return (IXQKevaApiFactory) serviceFromMap;
            }
            return XQKevaApiFactoryImpl.LIZIZ();
        }
    });

    static {
        new Object() { // from class: X.0xAw
        };
    }

    public final InterfaceC1815200xEB LIZIZ() {
        return LIZJ("feed_share");
    }

    public final InterfaceC1815200xEB LIZ() {
        return LIZJ(XrAppInfoImpl.LJ().getDeviceID());
    }

    public final InterfaceC1815200xEB LJ() {
        return LIZJ(String.valueOf(XrUserManager.LIZJ()));
    }

    public final InterfaceC1815200xEB LIZJ(String repoName) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        if (this.LIZ.contains(repoName)) {
            InterfaceC1815200xEB interfaceC1815200xEB = this.LIZ.get(repoName);
            Intrinsics.checkNotNull(interfaceC1815200xEB);
            return interfaceC1815200xEB;
        }
        C1830510xcs c1830510xcsLIZ = ((IXQKevaApiFactory) this.LIZIZ.getValue()).LIZ(repoName);
        this.LIZ.put(repoName, c1830510xcsLIZ);
        return c1830510xcsLIZ;
    }

    public final InterfaceC1815200xEB LIZLLL(String repoName) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        InterfaceC1815200xEB interfaceC1815200xEB = this.LIZ.get(repoName);
        if (interfaceC1815200xEB != null) {
            return interfaceC1815200xEB;
        }
        if (this.LIZIZ.getValue() != null) {
            C1830510xcs c1830510xcsLIZ = ((IXQKevaApiFactory) this.LIZIZ.getValue()).LIZ(repoName);
            this.LIZ.put(repoName, c1830510xcsLIZ);
            return c1830510xcsLIZ;
        }
        return null;
    }
}

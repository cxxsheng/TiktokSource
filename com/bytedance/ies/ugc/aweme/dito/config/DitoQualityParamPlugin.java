package com.bytedance.ies.ugc.aweme.dito.config;

import X.C1906430zbK;
import X.C1912720zlT;
import Y.AObjectS174S0100000_37;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Npth;
import com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoQualityParamPlugin extends AbsDitoLifeCyclePlugin {
    public Map<String, String> d;
    public boolean e;
    public boolean f;
    public final C1912720zlT g = new AttachUserData() { // from class: X.0zlT
        @Override // com.bytedance.crash.AttachUserData
        public final Map<? extends String, ? extends String> getUserData(CrashType crashType) {
            return DitoExtUtilsKt.LJIJ((ConcurrentHashMap) this.LIZ.LJ().C.getValue());
        }
    };

    public final void LJIILL() {
        Map<String, String> map;
        if (!this.f && (map = this.d) != null && map.size() > 0) {
            this.f = true;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                Npth.addTag(entry.getKey(), entry.getValue());
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIIIZZ(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        Npth.removeAttachLongUserData(this.g, CrashType.ALL);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJJI(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        LJIILL();
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJII(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        Npth.addAttachUserData(this.g, CrashType.ALL);
        LIZ().LJJIJIIJI().observeForever(new AObjectS174S0100000_37(this, 7));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906430zbK lifeData) {
        Map<String, String> map;
        Set setKeySet;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        if (this.f && (map = this.d) != null && (setKeySet = ((LinkedHashMap) map).keySet()) != null && setKeySet.size() > 0) {
            this.f = false;
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                Npth.removeTag((String) it.next());
            }
        }
    }
}

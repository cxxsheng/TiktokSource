package com.bytedance.locallife.dito.common.plugin;

import X.C1906380zbF;
import X.C1912730zlU;
import Y.AObjectS174S0100000_37;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Npth;
import com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin;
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
    public final C1912730zlU g = new AttachUserData() { // from class: X.0zlU
        @Override // com.bytedance.crash.AttachUserData
        public final Map<? extends String, ? extends String> getUserData(CrashType crashType) {
            return C1912220zkf.LJIIZILJ((ConcurrentHashMap) this.LIZ.LJI().D.getValue());
        }
    };

    public final void LJIJI() {
        Map<String, String> map;
        if (!this.f && (map = this.d) != null && map.size() > 0) {
            this.f = true;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                Npth.addTag(entry.getKey(), entry.getValue());
            }
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        Npth.removeAttachLongUserData(this.g, CrashType.ALL);
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        LJIJI();
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        Npth.addAttachUserData(this.g, CrashType.ALL);
        LJ().LJJIJIIJI().observeForever(new AObjectS174S0100000_37(this, 19));
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILJJIL(C1906380zbF lifeData) {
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

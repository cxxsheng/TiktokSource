package com.ss.android.ugc.aweme.tools.infini.redpacket;

import X.C1385480m35;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import java.util.Map;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class InfiniRedPacketApiImpl implements InfiniRedPacketApi {
    public static volatile InfiniRedPacketApiImpl b;
    public InfiniRedPacketUIComponent a;

    public static InfiniRedPacketApiImpl LJ() {
        if (b == null) {
            synchronized (InfiniRedPacketApiImpl.class) {
                if (b == null) {
                    b = new InfiniRedPacketApiImpl();
                }
            }
        }
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.redpacket.InfiniRedPacketApi
    public final void Wd() {
        this.a = null;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.redpacket.InfiniRedPacketApi
    public final void Rg() {
        InfiniRedPacketUIComponent infiniRedPacketUIComponent = this.a;
        if (infiniRedPacketUIComponent != null) {
            infiniRedPacketUIComponent.Rg();
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.redpacket.InfiniRedPacketApi
    public final boolean pi() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.redpacket.InfiniRedPacketApi
    public final void ua() {
        InfiniRedPacketUIComponent infiniRedPacketUIComponent = this.a;
        if (infiniRedPacketUIComponent != null) {
            infiniRedPacketUIComponent.ua();
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.redpacket.InfiniRedPacketApi
    public final void ze() {
        InfiniRedPacketUIComponent infiniRedPacketUIComponent = this.a;
        if (infiniRedPacketUIComponent != null) {
            infiniRedPacketUIComponent.ze();
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.redpacket.InfiniRedPacketApi
    public final boolean ba() {
        InfiniRedPacketUIComponent infiniRedPacketUIComponent = this.a;
        if (infiniRedPacketUIComponent != null) {
            return infiniRedPacketUIComponent.ba();
        }
        return false;
    }

    public static InfiniRedPacketApi LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(InfiniRedPacketApi.class, false);
        if (serviceFromMap != null) {
            return (InfiniRedPacketApi) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.redpacket.InfiniRedPacketApi
    public final MutableLiveData M8() {
        MutableLiveData<String> mutableLiveData;
        InfiniRedPacketUIComponent infiniRedPacketUIComponent = this.a;
        if (infiniRedPacketUIComponent != null && (mutableLiveData = infiniRedPacketUIComponent.n) != null) {
            return mutableLiveData;
        }
        return new MutableLiveData("");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.redpacket.InfiniRedPacketApi
    public final Map<String, String> Pg() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.redpacket.InfiniRedPacketApi
    public final void Gs(InfiniRedPacketUIComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        this.a = component;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.redpacket.InfiniRedPacketApi
    public final void h8(C1385480m35 bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        InfiniRedPacketUIComponent infiniRedPacketUIComponent = this.a;
        if (infiniRedPacketUIComponent != null) {
            infiniRedPacketUIComponent.h8(bean);
        }
    }
}

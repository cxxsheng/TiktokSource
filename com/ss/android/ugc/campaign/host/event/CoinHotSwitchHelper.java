package com.ss.android.ugc.campaign.host.event;

import X.C1039703vE;
import X.C1107600eot;
import X.InterfaceC1107450eoe;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes19.dex */
public final class CoinHotSwitchHelper {
    public C1107600eot LIZ;
    public long LIZIZ;

    public final void LIZ(C1107600eot c1107600eot) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.LIZIZ;
        long j2 = jCurrentTimeMillis - j;
        Object obj = null;
        if (j2 >= 5000 && j != 0) {
            C1039703vE.LIZ.getClass();
            Object obj2 = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class));
            if (obj2 == null) {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("inject not found: ");
                sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class).getQualifiedName());
                campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
            }
            if (obj2 instanceof InterfaceC1107450eoe) {
                obj = obj2;
            }
            InterfaceC1107450eoe interfaceC1107450eoe = (InterfaceC1107450eoe) obj;
            if (interfaceC1107450eoe != null) {
                interfaceC1107450eoe.LIZIZ(5000L, new ALambdaS550S0200000_25(this, c1107600eot, 77));
                return;
            }
            return;
        }
        C1039703vE.LIZ.getClass();
        Object obj3 = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class));
        if (obj3 == null) {
            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("inject not found: ");
            sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class).getQualifiedName());
            campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb2));
        }
        if (obj3 instanceof InterfaceC1107450eoe) {
            obj = obj3;
        }
        InterfaceC1107450eoe interfaceC1107450eoe2 = (InterfaceC1107450eoe) obj;
        if (interfaceC1107450eoe2 == null) {
            return;
        }
        interfaceC1107450eoe2.LIZIZ(0L, new ALambdaS550S0200000_25(this, c1107600eot, 78));
    }
}

package com.ss.android.ugc.aweme.miniapp_distribute;

import X.AbstractC1574700qyH;
import X.C19868312hi;
import android.content.Context;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.StackUtil;
import com.bytedance.bdp.serviceapi.hostimpl.dynamic_container.BdpDynamicContainerService;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.miniapp_distribute.service.IMiniAppDistributeService;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes26.dex */
public final class a extends AbstractC1574700qyH {
    public static final String LJ = Reflection.getOrCreateKotlinClass(a.class).getSimpleName();
    public final C19868312hi LIZLLL;

    /* renamed from: com.ss.android.ugc.aweme.miniapp_distribute.a$a, reason: collision with other inner class name */
    public static final class C0312a {
    }

    public final String LIZLLL() {
        String str = this.LIZ;
        if (str != null && str.length() != 0) {
            SchemaInfo.Builder builder = new SchemaInfo.Builder(this.LIZ);
            for (Map.Entry<String, String> entry : this.LIZLLL.LIZIZ().entrySet()) {
                builder.bdpLogField(entry.getKey(), entry.getValue());
                builder.customField(entry.getKey(), entry.getValue());
            }
            Map<String, String> map = this.LIZJ;
            if (map != null) {
                for (String str2 : map.keySet()) {
                    String str3 = map.get(str2);
                    String str4 = "";
                    if (str3 == null) {
                        str3 = "";
                    }
                    builder.customField(str2, str3);
                    String str5 = map.get(str2);
                    if (str5 != null) {
                        str4 = str5;
                    }
                    builder.bdpLogField(str2, str4);
                }
            }
            builder.customField("distribute_call_stack", StackUtil.getStackInfoFromThrowable(new Throwable(), 2, 3));
            SchemaInfo schemaInfoBuild = builder.build();
            if (schemaInfoBuild != null) {
                return schemaInfoBuild.toSchema();
            }
            return null;
        }
        return this.LIZ;
    }

    public a(C19868312hi c19868312hi) {
        this.LIZLLL = c19868312hi;
    }

    public final void LJ(Map<String, String> map) {
        LIZJ("mp_click", map);
        LJI(this.LIZ, "mp_click");
    }

    public final void LJFF(Map<String, String> map) {
        LIZJ("mp_show", map);
        LJI(this.LIZ, "mp_show");
    }

    public static void LJI(String str, String str2) {
        SchemaInfo schemaInfoBuild = new SchemaInfo.Builder(str).build();
        BdpDynamicContainerService bdpDynamicContainerService = (BdpDynamicContainerService) BdpManager.getInst().getService(BdpDynamicContainerService.class);
        if (bdpDynamicContainerService != null) {
            bdpDynamicContainerService.startOptimize(AppContextManager.INSTANCE.getApplicationContext(), schemaInfoBuild, str2);
        }
    }

    public final void LIZJ(String str, Map<String, String> map) {
        HashMap map2 = new HashMap();
        if (map != null) {
            map2.putAll(map);
        }
        map2.putAll(this.LIZLLL.LIZIZ());
        BdpLogger.d(LJ, "doTrace: ".concat(str));
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, map2, "com.ss.android.ugc.aweme.miniapp_distribute.MiniAppDistributeFlow", "com.ss.android.ugc.aweme.miniapp_distribute.MiniAppDistributeFlow", "doTrace", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
    }

    @Override // X.AbstractC1574700qyH
    public final boolean LIZ(Context context, BdpAppStatusListener bdpAppStatusListener) {
        if (context == null) {
            return false;
        }
        IMiniAppDistributeService iMiniAppDistributeServiceLJ = MiniAppDistributeService.LJ();
        if (iMiniAppDistributeServiceLJ.LIZJ() && !iMiniAppDistributeServiceLJ.LIZLLL(this.LIZLLL.LIZJ)) {
            String strLIZLLL = LIZLLL();
            String str = LJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("open: ");
            sb.append(strLIZLLL);
            BdpLogger.d(str, StringBuilderCache.release(sb));
            return MiniAppServiceProxy.inst().getService().openMiniApp(context, strLIZLLL, this.LIZIZ, bdpAppStatusListener);
        }
        return MiniAppServiceProxy.inst().getService().openMiniApp(context, this.LIZ, this.LIZIZ, bdpAppStatusListener);
    }
}

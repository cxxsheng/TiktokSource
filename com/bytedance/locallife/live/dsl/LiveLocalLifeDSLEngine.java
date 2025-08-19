package com.bytedance.locallife.live.dsl;

import X.AnonymousClass0290;
import X.C1FAI;
import X.C2320821Fm9;
import X.C2320831FmA;
import X.C2340411Gce;
import X.C5830028z;
import X.InterfaceC1912620zlJ;
import android.content.Context;
import com.alibaba.gaiax.api.IGXRegisterCenter;
import com.alibaba.gaiax.api.IGXTemplateEngine;
import com.alibaba.gaiax.template.GXTemplate;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class LiveLocalLifeDSLEngine {
    public static volatile boolean LIZ;
    public static IGXTemplateEngine LIZIZ;
    public static IGXRegisterCenter LIZJ;
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(187));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(269));

    public static void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!AnonymousClass0290.LIZ() && !C5830028z.LIZ()) {
            return;
        }
        ((LiveLifeEngineHelper) LIZLLL.getValue()).LIZ(new ALambdaS881S0100000_50(context, 111));
    }

    public static boolean LIZIZ(String oriTemplateId, String str) {
        String strLIZJ;
        boolean z;
        Intrinsics.checkNotNullParameter(oriTemplateId, "oriTemplateId");
        if (!AnonymousClass0290.LIZ() && !C5830028z.LIZ()) {
            return false;
        }
        LIZLLL.getValue().getClass();
        if (!LiveLifeEngineHelper.LIZIZ(-10)) {
            return false;
        }
        List<String> list = C1FAI.LIZ;
        Lazy<GXFastPreviewSource> lazy = GXFastPreviewSource.LJ;
        GXFastPreviewSource gXFastPreviewSourceLIZ = C2320821Fm9.LIZ();
        String templateId = C1FAI.LIZ(oriTemplateId);
        gXFastPreviewSourceLIZ.getClass();
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        if (((LinkedHashMap) gXFastPreviewSourceLIZ.LIZIZ).get(templateId) == null) {
            Lazy<GeckoBinarySource> lazy2 = GeckoBinarySource.LIZLLL;
            GeckoBinarySource geckoBinarySourceLIZ = C2320831FmA.LIZ();
            String templateId2 = C1FAI.LIZ(oriTemplateId);
            geckoBinarySourceLIZ.getClass();
            Intrinsics.checkNotNullParameter(templateId2, "templateId");
            if (str != null && str.length() != 0) {
                strLIZJ = str;
            } else {
                strLIZJ = C1FAI.LIZJ();
            }
            ConcurrentHashMap<String, GXTemplate> concurrentHashMap = geckoBinarySourceLIZ.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(templateId2);
            sb.append(strLIZJ);
            if (concurrentHashMap.get(StringBuilderCache.release(sb)) != null) {
                z = true;
            } else {
                z = false;
            }
            InterfaceC1912620zlJ interfaceC1912620zlJLJ = LiveLifeSaaSUtil.LJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("template cache state id:");
            sb2.append(templateId2);
            sb2.append(" version:");
            sb2.append(strLIZJ);
            sb2.append(" loaded: ");
            sb2.append(z);
            interfaceC1912620zlJLJ.i("GeckoBinarySource", StringBuilderCache.release(sb2));
            if (!z) {
                C2340411Gce.LIZ("live_life_dsl_error", MapsKt__MapsKt.mapOf(TuplesKt.to("error_code", "-90"), TuplesKt.to(MiPushCommandMessage.KEY_REASON, "template_failed"), TuplesKt.to("is_in_cache", String.valueOf(z)), TuplesKt.to("template_id", templateId2), TuplesKt.to("version", strLIZJ), TuplesKt.to("ori_version", String.valueOf(str))), true);
                return false;
            }
            return true;
        }
        return true;
    }
}

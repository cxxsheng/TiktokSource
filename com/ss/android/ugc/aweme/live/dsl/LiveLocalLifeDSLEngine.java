package com.ss.android.ugc.aweme.live.dsl;

import X.C01JR;
import X.C01JS;
import X.C2320771Fm4;
import X.C2340401Gcd;
import android.content.Context;
import com.alibaba.gaiax.template.GXTemplate;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.local_life_template_api.IGXEngineRegisterCenter;
import com.ss.android.ugc.aweme.local_life_template_api.IGXEngineTemplateEngine;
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
    public static IGXEngineTemplateEngine LIZIZ;
    public static IGXEngineRegisterCenter LIZJ;
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(328));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(373));

    public static void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!C01JR.LIZ() && !C01JS.LIZ()) {
            return;
        }
        ((LiveLifeEngineHelper) LIZLLL.getValue()).LIZ(new ALambdaS881S0100000_50(context, 223));
    }

    public static boolean LIZIZ(String oriTemplateId, String str) {
        String strLIZJ;
        boolean z;
        Intrinsics.checkNotNullParameter(oriTemplateId, "oriTemplateId");
        if (!C01JR.LIZ() && !C01JS.LIZ()) {
            return false;
        }
        LIZLLL.getValue().getClass();
        if (!LiveLifeEngineHelper.LIZIZ(-10)) {
            return false;
        }
        List<String> list = LiveLocalLiveDSLSourceProvider.LIZ;
        GXFastPreviewSource value = GXFastPreviewSource.LJ.getValue();
        String templateId = LiveLocalLiveDSLSourceProvider.LIZ(oriTemplateId);
        value.getClass();
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        if (((LinkedHashMap) value.LIZIZ).get(templateId) == null) {
            Lazy<GeckoBinarySource> lazy = GeckoBinarySource.LIZLLL;
            GeckoBinarySource geckoBinarySourceLIZ = C2320771Fm4.LIZ();
            String templateId2 = LiveLocalLiveDSLSourceProvider.LIZ(oriTemplateId);
            geckoBinarySourceLIZ.getClass();
            Intrinsics.checkNotNullParameter(templateId2, "templateId");
            if (str != null && str.length() != 0) {
                strLIZJ = str;
            } else {
                strLIZJ = LiveLocalLiveDSLSourceProvider.LIZJ();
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
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("template cache state id:");
            sb2.append(templateId2);
            sb2.append(" version:");
            sb2.append(strLIZJ);
            sb2.append(" loaded: ");
            sb2.append(z);
            ALog.i("GeckoBinarySource", StringBuilderCache.release(sb2));
            if (!z) {
                C2340401Gcd.LIZ("live_life_dsl_error", MapsKt__MapsKt.mapOf(TuplesKt.to("error_code", "-90"), TuplesKt.to(MiPushCommandMessage.KEY_REASON, "template_failed"), TuplesKt.to("is_in_cache", String.valueOf(z)), TuplesKt.to("template_id", templateId2), TuplesKt.to("version", strLIZJ), TuplesKt.to("ori_version", String.valueOf(str))), true);
                return false;
            }
            return true;
        }
        return true;
    }
}

package com.ss.android.ugc.aweme.pixelplastic.aigc;

import X.C0GFD;
import X.C0GYJ;
import X.C425060Ger;
import X.C545170LJo;
import X.C620802Nn;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.pixelplastic.aigc.extension.AigcTemplateCommonExtensionKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcVideoTemplateBusinessKt {
    public static final Map<String, Object> LIZLLL(C0GYJ c0gyj) {
        C0GFD c0gfdLIZJ = c0gyj.LIZJ();
        if (c0gfdLIZJ.LIZIZ() == null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            c0gfdLIZJ.LJII(linkedHashMap);
            return linkedHashMap;
        }
        Map<String, Object> mapLIZIZ = c0gfdLIZJ.LIZIZ();
        Intrinsics.checkNotNull(mapLIZIZ);
        return mapLIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    public static void LIZJ(Function0 function0, C0GYJ c0gyj, long j, boolean z, int i) {
        ?? r7 = z;
        if ((i & 16) != 0) {
            r7 = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aigcGoPrepareOptimize callbackSuccess hitCache:");
        sb.append((boolean) r7);
        C545170LJo.LIZ(StringBuilderCache.release(sb));
        function0.invoke();
        C0GFD c0gfdLIZJ = c0gyj.LIZJ();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("async", Boolean.valueOf(c0gyj.LIZ()));
        linkedHashMap.put("aigc_is_cache", Integer.valueOf((int) r7));
        AigcTemplateCommonExtensionKt.LIZ(c0gfdLIZJ, 1, j, linkedHashMap);
        AigcTemplateCacheManager.LIZIZ = true;
    }

    public static final void LIZ(final C0GYJ c0gyj, long j, final Function1<? super C425060Ger, Unit> function1, String str, final String str2, final int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("id:");
        sb.append(c0gyj.LIZJ().LJFF());
        sb.append(" msg:");
        sb.append(str);
        final String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("aigcGoPrepareOptimize callbackError msg:");
        sb2.append(strRelease);
        C545170LJo.LIZ(StringBuilderCache.release(sb2));
        C620802Nn.LIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.pixelplastic.aigc.AigcVideoTemplateBusinessKt$aigcGoPrepareOptimize$callbackError$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                function1.invoke(new C425060Ger(strRelease, AigcTemplateCommonExtensionKt.LIZIZ(str2, c0gyj), i));
                return Unit.INSTANCE;
            }
        });
        C0GFD c0gfdLIZJ = c0gyj.LIZJ();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("async", Boolean.valueOf(c0gyj.LIZ()));
        linkedHashMap.put("aigc_is_cache", 0);
        linkedHashMap.put("error_msg", strRelease);
        AigcTemplateCommonExtensionKt.LIZ(c0gfdLIZJ, 0, j, linkedHashMap);
        AigcTemplateCacheManager.LIZIZ = true;
    }
}

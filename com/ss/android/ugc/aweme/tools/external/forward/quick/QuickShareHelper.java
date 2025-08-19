package com.ss.android.ugc.aweme.tools.external.forward.quick;

import X.C1776250wDM;
import X.C1865690yXc;
import android.text.TextUtils;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes22.dex */
public final class QuickShareHelper {
    public static final QuickShareHelper LIZ = new QuickShareHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(655));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(653));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(654));

    static {
        AhaUtil.Companion.getClass();
        C1865690yXc.LIZ(2.0f);
        C1865690yXc.LIZ(12.0f);
    }

    public final synchronized void LIZIZ(String str) {
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("【onPublishFailed】 preCreationId is ");
        sb.append(str);
        ToolsLogUtil.i(c1776250wDM, "QuickShareHelper", StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TypeIntrinsics.asMutableCollection((List) LIZIZ.getValue()).remove(str);
    }

    public final synchronized void LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Lazy lazy = LIZJ;
        if (CollectionsKt___CollectionsKt.contains((List) lazy.getValue(), str)) {
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().cancelAndRemovePublish(str, true);
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("【onBeforePublish】 cancelAndRemovePublish creationId: ");
            sb.append(str);
            ToolsLogUtil.i(c1776250wDM, "QuickShareHelper", StringBuilderCache.release(sb));
            TypeIntrinsics.asMutableCollection((List) lazy.getValue()).remove(str);
        } else {
            List list = (List) LIZIZ.getValue();
            Intrinsics.checkNotNull(str);
            list.add(str);
            C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("【onBeforePublish】 add to publishing list, creationId: ");
            sb2.append(str);
            ToolsLogUtil.i(c1776250wDM2, "QuickShareHelper", StringBuilderCache.release(sb2));
        }
    }

    public final synchronized void LIZJ(String str, String str2) {
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("【onPublishFinish】 preCreationId is ");
        sb.append(str);
        sb.append(", awemeId is ");
        sb.append(str2);
        ToolsLogUtil.i(c1776250wDM, "QuickShareHelper", StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TypeIntrinsics.asMutableCollection((List) LIZIZ.getValue()).remove(str);
        if (!TextUtils.isEmpty(str2)) {
            Map map = (Map) LIZLLL.getValue();
            Intrinsics.checkNotNull(str);
            Intrinsics.checkNotNull(str2);
            map.put(str, str2);
        }
    }
}

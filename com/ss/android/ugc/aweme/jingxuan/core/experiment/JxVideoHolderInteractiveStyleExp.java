package com.ss.android.ugc.aweme.jingxuan.core.experiment;

import X.C0IQR;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS343S0000000_45;

@ABKey("jx_video_holder_interactive_style_new")
/* loaded from: classes41.dex */
public final class JxVideoHolderInteractiveStyleExp {

    @Group(isDefault = true, value = "精选默认场景")
    public static final C0IQR LIZ = new C0IQR(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS343S0000000_45.get$arr$(9));
    public static C0IQR LIZJ;

    public static List LIZ() {
        List<String> listLIZIZ;
        C0IQR c0iqr;
        Lazy lazy = LIZIZ;
        if (!((C0IQR) lazy.getValue()).LIZIZ().isEmpty()) {
            return ((C0IQR) lazy.getValue()).LIZIZ();
        }
        if (LIZJ == null) {
            if (PadCommonServiceImpl.LIZJ().isPad()) {
                c0iqr = new C0IQR(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"like", UGCMonitor.EVENT_COMMENT, "collect"}), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"bottom_share", "bottom_clean_mode"}));
            } else {
                c0iqr = new C0IQR(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"like", UGCMonitor.EVENT_COMMENT, "recommend", "collect", "watch_later"}), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"bottom_share", "bottom_clean_mode"}));
            }
            LIZJ = c0iqr;
        }
        C0IQR c0iqr2 = LIZJ;
        if (c0iqr2 == null || (listLIZIZ = c0iqr2.LIZIZ()) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listLIZIZ;
    }
}

package com.ss.android.ugc.aweme.experiment;

import X.C01QT;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsKt;

@ABKey("multi_pool_exp_mode_v")
/* loaded from: classes.dex */
public final class MultiPoolOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MultiPoolOpt$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.experiment.MultiPoolOpt$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "multi_pool_exp_mode_v", 31744, "");
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((MultiPoolOpt$switchMap$2) new Function0<Map<String, C01QT>>() { // from class: com.ss.android.ugc.aweme.experiment.MultiPoolOpt$switchMap$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, C01QT> invoke() {
            List listSplit$default;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Lazy lazy = MultiPoolOpt.LIZ;
            String str = (String) MultiPoolOpt.LIZ.getValue();
            if (str != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"#"}, false, 0, 6, (Object) null)) != null) {
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) it.next(), new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
                    try {
                        if (listSplit$default2.size() == 3) {
                            linkedHashMap.put((String) listSplit$default2.get(0), new C01QT(Long.parseLong((String) listSplit$default2.get(1)), Integer.parseInt((String) listSplit$default2.get(2))));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.MultiPoolOpt$switchMap$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
            return linkedHashMap;
        }
    });

    public static Map LIZ() {
        return (Map) LIZIZ.getValue();
    }
}

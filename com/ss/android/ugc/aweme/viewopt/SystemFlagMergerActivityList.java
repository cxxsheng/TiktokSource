package com.ss.android.ugc.aweme.viewopt;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

@ABKey("system_flag_merger_activity_list")
/* loaded from: classes.dex */
public final class SystemFlagMergerActivityList {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SystemFlagMergerActivityList$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.viewopt.SystemFlagMergerActivityList$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            try {
                return ABManager.getInstance().getStringValue(true, "system_flag_merger_activity_list", 31744, "MainActivity");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vie21.SystemFlagMergerActivityList$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                return "";
            }
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((SystemFlagMergerActivityList$valueList$2) new Function0<List<? extends String>>() { // from class: com.ss.android.ugc.aweme.viewopt.SystemFlagMergerActivityList$valueList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends String> invoke() {
            Lazy lazy = SystemFlagMergerActivityList.LIZ;
            String str = (String) SystemFlagMergerActivityList.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(str, "access$getValue(...)");
            return StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"#"}, false, 0, 6, (Object) null);
        }
    });
}

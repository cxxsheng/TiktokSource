package com.ss.android.ugc.aweme.fps;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsKt;

@ABKey("drop_frame_downgrade_scene")
/* loaded from: classes.dex */
public final class DropFrameDowngradeSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((DropFrameDowngradeSettings$scene$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.fps.DropFrameDowngradeSettings$scene$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = ABManager.getInstance().getStringValue(true, "drop_frame_downgrade_scene", 31744, "");
            if (stringValue == null) {
                return "";
            }
            return stringValue;
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((DropFrameDowngradeSettings$sceneSet$2) new Function0<Set<? extends String>>() { // from class: com.ss.android.ugc.aweme.fps.DropFrameDowngradeSettings$sceneSet$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Set<? extends String> invoke() {
            List listSplit$default;
            Set<? extends String> set;
            Keva repo = Keva.getRepo("ab_repo_cold_boot");
            Lazy lazy = DropFrameDowngradeSettings.LIZ;
            String string = repo.getString("drop_frame_downgrade_scene", "");
            if (string == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{"&"}, false, 0, 6, (Object) null)) == null || (set = CollectionsKt___CollectionsKt.toSet(listSplit$default)) == null) {
                return SetsKt__SetsKt.emptySet();
            }
            return set;
        }
    });

    public static String LIZ() {
        return (String) LIZ.getValue();
    }
}

package com.ss.android.ugc.aweme.pad_impl.fold.settings;

import X.C385001Uv;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Locale;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("android_pocket_fold_model_white_list")
/* loaded from: classes.dex */
public final class AndroidPocketFoldModelListSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AndroidPocketFoldModelListSettings$isPocketFold$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.pad_impl.fold.settings.AndroidPocketFoldModelListSettings$isPocketFold$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean zLIZ = false;
            try {
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                Lazy lazy = AndroidPocketFoldModelListSettings.LIZ;
                zLIZ = c385001UvLJ.LIZ("android_pocket_fold_model_white_list", "com/ss/android/ugc/aweme/pad_impl/fold/settings/AndroidPocketFoldModelListSettings", "ExpGroup2", false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.fol1.set1.AndroidPocketFoldModelListSettings$isPocketFold$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Boolean.valueOf(zLIZ);
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((AndroidPocketFoldModelListSettings$defaultValue$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.pad_impl.fold.settings.AndroidPocketFoldModelListSettings$defaultValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            String upperCase;
            Set of = SetsKt__SetsKt.setOf((Object[]) new String[]{"BAL-AL00", "PGT110", "SM-F7000", "SM-F700N", "SM-F7070", "SM-F7110", "SM-F7210", "SM-F7310", "SM-W7023", "V2256A", "SM-W7024", "SM-F707N", "SM-F711U", "SM-F721N", "SM-F721U", "XT2251-1", "XT2323-3", "XT2321-2", "2405CPX3DC"});
            String str = Build.MODEL;
            if (str != null) {
                Locale ROOT = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                upperCase = str.toUpperCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            } else {
                upperCase = null;
            }
            return Boolean.valueOf(CollectionsKt___CollectionsKt.contains(of, upperCase));
        }
    });
}

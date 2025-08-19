package com.ss.android.ugc.aweme.experiment;

import X.C709802j7;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.dataplatform.ExperimentManager;
import com.bytedance.dataplatform.client.ClientDataSource;
import com.bytedance.dataplatform.client.ClientGroup;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

@ABKey("class_def_cache_host_opt_ab")
/* loaded from: classes.dex */
public final class ClassDefCacheHostOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ClassDefCacheHostOptAB$config$2) new Function0<Pair<? extends Boolean, ? extends String>>() { // from class: com.ss.android.ugc.aweme.experiment.ClassDefCacheHostOptAB$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Pair<? extends Boolean, ? extends String> invoke() {
            String string = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("class_def_cache_host_opt_repo", 0).getString("config", "");
            if (!TextUtils.isEmpty(string)) {
                Intrinsics.checkNotNull(string);
                boolean zStartsWith$default = StringsKt__StringsJVMKt.startsWith$default(string, "@", false, 2, null);
                if (zStartsWith$default) {
                    string = string.substring(1);
                    Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
                }
                return new Pair<>(Boolean.valueOf(zStartsWith$default), string);
            }
            return new Pair<>(Boolean.FALSE, "");
        }
    });

    @JvmStatic
    public static final void LIZ() {
        String strLIZIZ = LIZIZ();
        if (TextUtils.isEmpty(strLIZIZ)) {
            return;
        }
        ExperimentManager.getExperimentValue("class_def_cache_host_opt_vid", Integer.TYPE, 0, false, true, new ClientDataSource("com.ss.android.ugc.aweme.experiment.ClassDefCacheHostOptAB", 0.0d, "launch", new String[]{"class_def_cache_host_opt_vid"}, new ClientGroup(strLIZIZ, 1.0d, 0)));
    }

    @JvmStatic
    public static final String LIZIZ() {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("class_def_cache_host_opt_repo", 0);
        String string = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getString("vid", "");
        Lazy lazy = LIZ;
        if (Intrinsics.areEqual(string, ((Pair) lazy.getValue()).getSecond())) {
            Intrinsics.checkNotNull(string);
            return string;
        }
        if (TextUtils.isEmpty((CharSequence) ((Pair) lazy.getValue()).getSecond())) {
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.clear();
        }
        return "";
    }

    @JvmStatic
    public static final void LIZJ() {
        int i;
        if (C709802j7.LIZIZ() && 29 <= (i = Build.VERSION.SDK_INT) && i < 35) {
            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("class_def_cache_host_opt_repo", 0);
            String stringValue = ABManager.getInstance().getStringValue(true, "class_def_cache_host_opt_ab", 31744, "");
            if (TextUtils.isEmpty(stringValue)) {
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.clear();
            } else {
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeString("config", stringValue);
            }
        }
    }
}

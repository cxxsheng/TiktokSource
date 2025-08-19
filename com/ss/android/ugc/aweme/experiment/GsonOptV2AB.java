package com.ss.android.ugc.aweme.experiment;

import X.C1258510ikI;
import X.C1258530ikK;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class GsonOptV2AB {
    public static final /* synthetic */ int LIZ = 0;

    @ABKey("gson_adapter_preload_opt")
    public static final class GsonAdapterPreloadOpt {

        @Group(isDefault = true, value = "默认不优化")
        public static final C1258510ikI LIZ = new C1258510ikI();
        public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(681));
    }

    public static boolean LIZ() {
        if (C1258530ikK.LIZ == 1) {
            return true;
        }
        return false;
    }

    public static void LIZIZ() {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("GSON_OPT_V2_AB", 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt("GSON_NEW_CONSTRUCTOR_OPT", ABManager.getInstance().getIntValue(true, "gson_new_constructor_opt", 31744, 0));
        C1258510ikI c1258510ikI = GsonAdapterPreloadOpt.LIZ;
        ABManager aBManager = ABManager.getInstance();
        C1258510ikI c1258510ikI2 = GsonAdapterPreloadOpt.LIZ;
        C1258510ikI c1258510ikI3 = (C1258510ikI) aBManager.getValueSafely(true, "gson_adapter_preload_opt", 31744, C1258510ikI.class, c1258510ikI2);
        if (c1258510ikI3 != null) {
            c1258510ikI2 = c1258510ikI3;
        }
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeBoolean("GSON_ADAPTER_PRELOAD_OPT_ENABLE", c1258510ikI2.LIZIZ());
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeStringArray("GSON_ADAPTER_PRELOAD_OPT_CLASS_NAMES", c1258510ikI2.LIZ());
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt("GSON_UNSAFE_ALLOCATOR_OPT", ABManager.getInstance().getIntValue(true, "gson_unsafe_Allocator_opt", 31744, 0));
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt("GSON_JSON_WRITER_WRITE_NUMBER_OPT", ABManager.getInstance().getIntValue(true, "gson_json_writer_write_number_opt", 31744, 0));
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt("GSON_TO_JSON_USE_STRING_BUILDER_OPT", ABManager.getInstance().getIntValue(true, "gson_to_json_use_string_builder_opt", 31744, 0));
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt("GSON_JSON_READER_SKIP_VALUE_OPT", ABManager.getInstance().getIntValue(true, "gson_json_reader_skip_value_opt", 31744, 0));
    }
}

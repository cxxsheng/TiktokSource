package com.ss.android.ugc.aweme.pad_api.experiment;

import X.C388001Vz;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("pad_filter_tab_list")
/* loaded from: classes.dex */
public final class PadFilterTabListExperiment {
    public static final PadFilterTabListExperiment LIZ = new PadFilterTabListExperiment();

    @Group(isDefault = true, value = "线上对照")
    public static final List<C388001Vz> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new C388001Vz[]{new C388001Vz("all", "全部"), new C388001Vz("game", "游戏"), new C388001Vz("family", "亲子")});
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((PadFilterTabListExperiment$value$2) new Function0<List<? extends C388001Vz>>() { // from class: com.ss.android.ugc.aweme.pad_api.experiment.PadFilterTabListExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends C388001Vz> invoke() {
            ABManager aBManager = ABManager.getInstance();
            Object obj = PadFilterTabListExperiment.LIZIZ;
            Object valueSafely = aBManager.getValueSafely(true, "pad_filter_tab_list", 31744, List.class, obj);
            if (valueSafely != null) {
                obj = valueSafely;
            }
            try {
                Object objFromJson = new Gson().fromJson(FormatExtensionKtKt.toJSONString(obj), new TypeToken<List<? extends C388001Vz>>() { // from class: X.01Vy
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                return (List) objFromJson;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad8.ex.PadFilterTabListExperiment$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                return PadFilterTabListExperiment.LIZIZ;
            }
        }
    });
}

package com.bytedance.android.ug.legacy.material.userservey;

import X.C1920030zxG;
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

@ABKey("survey_banner_list")
/* loaded from: classes.dex */
public final class LocalSurveyBannerListExp {

    @Group(isDefault = true, value = "线上对照")
    public static final List<C1920030zxG> LIZ = CollectionsKt__CollectionsKt.emptyList();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((LocalSurveyBannerListExp$value$2) new Function0<List<? extends C1920030zxG>>() { // from class: com.bytedance.android.ug.legacy.material.userservey.LocalSurveyBannerListExp$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends C1920030zxG> invoke() {
            ABManager aBManager = ABManager.getInstance();
            Object obj = LocalSurveyBannerListExp.LIZ;
            Object valueSafely = aBManager.getValueSafely(true, "survey_banner_list", 31744, List.class, obj);
            if (valueSafely == null) {
                List<C1920030zxG> list = LocalSurveyBannerListExp.LIZ;
            } else {
                obj = valueSafely;
            }
            try {
                Object objFromJson = new Gson().fromJson(FormatExtensionKtKt.toJSONString(obj), new TypeToken<List<? extends C1920030zxG>>() { // from class: X.01fL
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                return (List) objFromJson;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.mat.use61.LocalSurveyBannerListExp$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                List<C1920030zxG> list2 = LocalSurveyBannerListExp.LIZ;
                return LocalSurveyBannerListExp.LIZ;
            }
        }
    });
}

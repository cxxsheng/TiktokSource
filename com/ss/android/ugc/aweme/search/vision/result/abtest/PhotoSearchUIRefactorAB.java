package com.ss.android.ugc.aweme.search.vision.result.abtest;

import X.C1198640hBj;
import X.C1198980hCH;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.search.vision.result.settings.PhotoSearchUIRefactorModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

@ABKey("photo_search_ui_refactor")
/* loaded from: classes20.dex */
public final class PhotoSearchUIRefactorAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(855));

    public static boolean LIZ() {
        Boolean boolValueOf;
        PhotoSearchUIRefactorModel photoSearchUIRefactorModel = C1198980hCH.LIZ;
        SettingsManager settingsManager = SettingsManager.getInstance();
        PhotoSearchUIRefactorModel photoSearchUIRefactorModel2 = C1198980hCH.LIZ;
        PhotoSearchUIRefactorModel photoSearchUIRefactorModel3 = (PhotoSearchUIRefactorModel) settingsManager.getValueSafely("photo_search_ui_refactor_config", PhotoSearchUIRefactorModel.class, photoSearchUIRefactorModel2);
        if (photoSearchUIRefactorModel3 != null) {
            photoSearchUIRefactorModel2 = photoSearchUIRefactorModel3;
        }
        List<String> headerRefactorUnSupported = photoSearchUIRefactorModel2.getHeaderRefactorUnSupported();
        if (headerRefactorUnSupported != null) {
            boolValueOf = Boolean.valueOf(CollectionsKt___CollectionsKt.contains(headerRefactorUnSupported, C1198640hBj.LIZ));
        } else {
            boolValueOf = null;
        }
        if (((Number) LIZ.getValue()).intValue() == 1 && Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            return true;
        }
        return false;
    }
}

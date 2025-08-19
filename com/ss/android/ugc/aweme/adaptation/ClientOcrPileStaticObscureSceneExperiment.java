package com.ss.android.ugc.aweme.adaptation;

import android.text.TextUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

@ABKey("feed_client_ocr_pile_static_obscure_scene")
/* loaded from: classes.dex */
public final class ClientOcrPileStaticObscureSceneExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ClientOcrPileStaticObscureSceneExperiment$sceneList$2) new Function0<List<? extends String>>() { // from class: com.ss.android.ugc.aweme.adaptation.ClientOcrPileStaticObscureSceneExperiment$sceneList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends String> invoke() {
            List<? extends String> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            String stringValue = ABManager.getInstance().getStringValue(true, "feed_client_ocr_pile_static_obscure_scene", 31744, "homepage_hot");
            if (!TextUtils.isEmpty(stringValue)) {
                Intrinsics.checkNotNull(stringValue);
                return StringsKt__StringsKt.split$default((CharSequence) stringValue, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            }
            return listEmptyList;
        }
    });
}

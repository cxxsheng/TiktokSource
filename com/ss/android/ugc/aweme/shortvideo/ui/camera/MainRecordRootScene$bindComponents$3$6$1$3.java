package com.ss.android.ugc.aweme.shortvideo.ui.camera;

import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraEffect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes5.dex */
public /* synthetic */ class MainRecordRootScene$bindComponents$3$6$1$3 extends FunctionReferenceImpl implements Function1<String, Map<String, ? extends String>> {
    public MainRecordRootScene$bindComponents$3$6$1$3(Object obj) {
        super(1, obj, MainRecordRootScene.class, "provideStickerOuterCategoryParams", "provideStickerOuterCategoryParams(Ljava/lang/String;)Ljava/util/Map;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Map<String, String> invoke(String p0) {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraEffect effect;
        Map<String, Pair<String, String>> perCategoryParams;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Creation creation = ((MainRecordRootScene) this.receiver).getShortVideoContext().U6;
        if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (effect = feature.getEffect()) != null && (perCategoryParams = effect.getPerCategoryParams()) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Pair<String, String>> entry : perCategoryParams.entrySet()) {
                if (Intrinsics.areEqual(p0, entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            ArrayList arrayList = new ArrayList(linkedHashMap.size());
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(((Map.Entry) it.next()).getValue());
            }
            Map map = MapsKt__MapsKt.toMap(arrayList);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry2 : map.entrySet()) {
                CharSequence charSequence = (CharSequence) entry2.getValue();
                if (charSequence != null && !StringsKt__StringsKt.isBlank(charSequence)) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                }
            }
            return linkedHashMap2;
        }
        return null;
    }
}

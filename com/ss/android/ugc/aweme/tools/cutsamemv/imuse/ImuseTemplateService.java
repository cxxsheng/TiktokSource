package com.ss.android.ugc.aweme.tools.cutsamemv.imuse;

import X.C399690Ff2;
import X.C432310GqY;
import com.bytedance.ies.nle.editor_jni.NLETemplateJNI;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.template.IImuseTemplateService;
import com.ss.android.ugc.aweme.tools.cutsamemv.imuse.ImuseTemplateRequestImpl;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.CategoryResp;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.CollectResp;
import com.ss.ugc.aweme.ImageUrlStruct;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ImuseTemplateService implements IImuseTemplateService {
    public static volatile ImuseTemplateService LIZ;

    public static ImuseTemplateService LIZ() {
        if (LIZ == null) {
            synchronized (ImuseTemplateService.class) {
                if (LIZ == null) {
                    LIZ = new ImuseTemplateService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.template.IImuseTemplateService
    public final List<Long> getNLEFeatureBits() {
        Lazy lazy = ImuseTemplateRequestImpl.LIZ;
        ArrayList arrayListNLETemplateModel_getSupportFeatureBits__SWIG_1 = NLETemplateJNI.NLETemplateModel_getSupportFeatureBits__SWIG_1();
        Intrinsics.checkNotNullExpressionValue(arrayListNLETemplateModel_getSupportFeatureBits__SWIG_1, "getSupportFeatureBits(...)");
        return CollectionsKt___CollectionsKt.toList(arrayListNLETemplateModel_getSupportFeatureBits__SWIG_1);
    }

    @Override // com.ss.android.ugc.aweme.services.template.IImuseTemplateService
    public final Pair<Integer, String> getCurrentApplyTemplateInfo(Aweme aweme) {
        List<ImageUrlStruct> list;
        Pair<Integer, String> pairLIZ;
        if (aweme == null || (list = aweme.images) == null || list.isEmpty()) {
            return null;
        }
        if (list.size() == 1) {
            return C399690Ff2.LIZ((ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(list, 0));
        }
        int i = aweme.photosCurPos;
        if (i >= 0 && i < list.size()) {
            if (list.size() <= 1) {
                return null;
            }
            int i2 = i;
            while (true) {
                if (-1 < i2) {
                    pairLIZ = C399690Ff2.LIZ((ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(list, i2));
                    if (pairLIZ != null) {
                        break;
                    }
                    i2--;
                } else {
                    int size = list.size();
                    while (i < size) {
                        pairLIZ = C399690Ff2.LIZ((ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(list, i));
                        if (pairLIZ == null) {
                            i++;
                        }
                    }
                    return null;
                }
            }
            return pairLIZ;
        }
        if (list.size() <= 1) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Pair<Integer, String> pairLIZ2 = C399690Ff2.LIZ((ImageUrlStruct) it.next());
            if (pairLIZ2 != null) {
                return pairLIZ2;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.template.IImuseTemplateService
    public final Observable<CategoryResp> getTemplateById(List<String> templateIds, int i) {
        Intrinsics.checkNotNullParameter(templateIds, "templateIds");
        return ImuseTemplateRequestImpl.LIZ(templateIds, i);
    }

    @Override // com.ss.android.ugc.aweme.services.template.IImuseTemplateService
    public final Observable<CollectResp> collectTemplate(String templateId, boolean z) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Lazy lazy = ImuseTemplateRequestImpl.LIZ;
        JsonObject jsonObject = new JsonObject();
        for (Map.Entry entry : ((Map) ImuseTemplateRequestImpl.LIZJ.getValue()).entrySet()) {
            Object value = entry.getValue();
            if (value instanceof Number) {
                String str = (String) entry.getKey();
                Object value2 = entry.getValue();
                Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.Number");
                jsonObject.addProperty(str, (Number) value2);
            } else if (value instanceof String) {
                String str2 = (String) entry.getKey();
                Object value3 = entry.getValue();
                Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type kotlin.String");
                jsonObject.addProperty(str2, (String) value3);
            } else if (value instanceof Boolean) {
                String str3 = (String) entry.getKey();
                Object value4 = entry.getValue();
                Intrinsics.checkNotNull(value4, "null cannot be cast to non-null type kotlin.Boolean");
                jsonObject.addProperty(str3, (Boolean) value4);
            }
        }
        jsonObject.addProperty("template_id", templateId);
        jsonObject.addProperty("action", Integer.valueOf(z ? 1 : 0));
        Observable<CollectResp> observableCollectTemplate = ((ImuseTemplateRequestImpl.ImuseTemplateApi) ImuseTemplateRequestImpl.LIZ.getValue()).collectTemplate(jsonObject);
        Intrinsics.checkNotNullParameter(observableCollectTemplate, "<this>");
        Observable<CollectResp> observableDoOnEach = observableCollectTemplate.doOnEach(new C432310GqY());
        Intrinsics.checkNotNullExpressionValue(observableDoOnEach, "doOnEach(...)");
        return observableDoOnEach;
    }
}

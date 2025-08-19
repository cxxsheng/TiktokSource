package com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.provider;

import X.C036U;
import X.C19948612uf;
import X.C595102Dq;
import X.C809502zC;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.PredictInfoData;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.PredictInfoProviderKeyMap;
import com.ss.android.ugc.aweme.feed.service.ISequenceItemProviderService;
import java.util.Collection;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class PredictInfoProvider implements ISequenceItemProviderService {
    public static PredictInfoProvider LIZIZ() {
        return new PredictInfoProvider();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ISequenceItemProviderService
    public final Collection<C809502zC> LIZ() {
        PredictInfoProviderKeyMap.LIZ.getClass();
        PredictInfoData[] predictInfoDataArr = (PredictInfoData[]) PredictInfoProviderKeyMap.LIZJ.getValue();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        final C19948612uf c19948612ufLJIIL = C595102Dq.LIZ().LJIIL("feed_aweme");
        for (final PredictInfoData predictInfoData : predictInfoDataArr) {
            linkedHashSet.add(new C809502zC(predictInfoData.getName(), new C036U() { // from class: X.03RC
                @Override // X.C036U
                public final Object LIZ(Object obj, Object obj2) {
                    return obj2 != null ? obj2 : obj;
                }

                @Override // X.C036U
                public final Object LIZIZ(Aweme aweme, String tab) throws JSONException {
                    boolean zBooleanValue;
                    Intrinsics.checkNotNullParameter(tab, "tab");
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt("awemeId", aweme.getAid());
                    jSONObject.putOpt("type", predictInfoData.LIZIZ());
                    jSONObject.putOpt("awemeObj", aweme);
                    int iLIZJ = predictInfoData.LIZJ();
                    if (iLIZJ != 1) {
                        if (iLIZJ != 2) {
                            if (iLIZJ != 3) {
                                if (iLIZJ != 4) {
                                    C19948612uf c19948612uf = c19948612ufLJIIL;
                                    if (c19948612uf != null) {
                                        return c19948612uf.LJFF(predictInfoData.getKey(), jSONObject);
                                    }
                                    return null;
                                }
                                C19948612uf c19948612uf2 = c19948612ufLJIIL;
                                if (c19948612uf2 != null) {
                                    return c19948612uf2.LJ(predictInfoData.getKey(), jSONObject);
                                }
                                return null;
                            }
                            C19948612uf c19948612uf3 = c19948612ufLJIIL;
                            if (c19948612uf3 != null) {
                                String featureName = predictInfoData.getKey();
                                Intrinsics.checkNotNullParameter(featureName, "featureName");
                                Boolean boolLIZ = C620002Nf.LIZ(c19948612uf3.LJFF(featureName, jSONObject));
                                if (boolLIZ != null) {
                                    zBooleanValue = boolLIZ.booleanValue();
                                } else {
                                    zBooleanValue = false;
                                }
                                return Boolean.valueOf(zBooleanValue);
                            }
                            return null;
                        }
                        C19948612uf c19948612uf4 = c19948612ufLJIIL;
                        if (c19948612uf4 != null) {
                            String featureName2 = predictInfoData.getKey();
                            Intrinsics.checkNotNullParameter(featureName2, "featureName");
                            String strLJIIIZ = c19948612uf4.LJIIIZ(featureName2, jSONObject);
                            if (strLJIIIZ != null) {
                                return strLJIIIZ;
                            }
                            return "";
                        }
                        return null;
                    }
                    C19948612uf c19948612uf5 = c19948612ufLJIIL;
                    if (c19948612uf5 != null) {
                        return c19948612uf5.LJII(predictInfoData.getKey(), -1, jSONObject);
                    }
                    return null;
                }
            }));
        }
        return linkedHashSet;
    }
}

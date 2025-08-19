package com.ss.android.ugc.aweme.services.template;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.CategoryResp;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.CollectResp;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Pair;

/* loaded from: classes2.dex */
public interface IImuseTemplateService {
    Observable<CollectResp> collectTemplate(String str, boolean z);

    Pair<Integer, String> getCurrentApplyTemplateInfo(Aweme aweme);

    List<Long> getNLEFeatureBits();

    Observable<CategoryResp> getTemplateById(List<String> list, int i);

    public static final class DefaultImpls {
        public static /* synthetic */ Observable getTemplateById$default(IImuseTemplateService iImuseTemplateService, List list, int i, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 2) != 0) {
                    i = 1;
                }
                return iImuseTemplateService.getTemplateById(list, i);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTemplateById");
        }
    }
}

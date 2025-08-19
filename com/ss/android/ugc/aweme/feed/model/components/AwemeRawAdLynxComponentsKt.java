package com.ss.android.ugc.aweme.feed.model.components;

import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes15.dex */
public final class AwemeRawAdLynxComponentsKt {
    public static final AdLynxContainerModel LIZ(AwemeRawAd awemeRawAd) {
        List<AdLynxContainerModel> adLynxContainerModel;
        if (awemeRawAd == null || (adLynxContainerModel = awemeRawAd.getAdLynxContainerModel()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : adLynxContainerModel) {
            if (((AdLynxContainerModel) obj).getLynxType() == 19) {
                arrayList.add(obj);
            }
        }
        if (!(!arrayList.isEmpty())) {
            return null;
        }
        return (AdLynxContainerModel) arrayList.get(0);
    }
}

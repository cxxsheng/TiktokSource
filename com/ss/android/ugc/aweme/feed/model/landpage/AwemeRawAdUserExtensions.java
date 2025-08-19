package com.ss.android.ugc.aweme.feed.model.landpage;

import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes26.dex */
public final class AwemeRawAdUserExtensions {
    public static final AdLynxContainerModel LIZ(AwemeRawAd awemeRawAd) {
        List<AdLynxContainerModel> adLynxContainerModel;
        Object obj = null;
        if (awemeRawAd == null || (adLynxContainerModel = awemeRawAd.getAdLynxContainerModel()) == null) {
            return null;
        }
        Iterator<T> it = adLynxContainerModel.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            AdLynxContainerModel adLynxContainerModel2 = (AdLynxContainerModel) next;
            if (adLynxContainerModel2.getLynxType() == 13 && adLynxContainerModel2.getSceneType() == 4) {
                obj = next;
                break;
            }
        }
        return (AdLynxContainerModel) obj;
    }

    public static final AdLynxContainerModel LIZIZ(AwemeRawAd awemeRawAd) {
        List<AdLynxContainerModel> adLynxContainerModel;
        if (awemeRawAd != null && (adLynxContainerModel = awemeRawAd.getAdLynxContainerModel()) != null) {
            for (AdLynxContainerModel adLynxContainerModel2 : adLynxContainerModel) {
                if (adLynxContainerModel2.getLynxType() == 11 || adLynxContainerModel2.getLynxType() == 12) {
                    return adLynxContainerModel2;
                }
            }
            return null;
        }
        return null;
    }
}

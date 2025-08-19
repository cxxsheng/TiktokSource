package com.ss.android.ugc.aweme.lancet;

import X.C818160VwR;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.experiment.GoneViewODFirstFeedExperiment;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes14.dex */
public class OdViewStubUtil {
    public static <T extends View> T findOdViewById(ViewGroup viewGroup, int i) {
        T t2;
        Set<Integer> set;
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if ((childAt instanceof C818160VwR) && (set = ((C818160VwR) childAt).c) != null) {
                if (((HashSet) set).contains(Integer.valueOf(i))) {
                    GoneViewODFirstFeedExperiment.LIZ(childAt.getId(), 1);
                    return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((C818160VwR) childAt).LIZIZ(true), i);
                }
            }
            if ((childAt instanceof ViewGroup) && (t2 = (T) findOdViewById((ViewGroup) childAt, i)) != null) {
                return t2;
            }
        }
        return null;
    }

    public static <T extends View> T handleOdViewById(View view, View view2, int i) {
        if (view instanceof C818160VwR) {
            view = (T) ((C818160VwR) view).LIZIZ(true);
            GoneViewODFirstFeedExperiment.LIZ(i, 0);
        }
        return (view == null && i != -1 && (view2 instanceof ViewGroup)) ? (T) findOdViewById((ViewGroup) view2, i) : (T) view;
    }
}

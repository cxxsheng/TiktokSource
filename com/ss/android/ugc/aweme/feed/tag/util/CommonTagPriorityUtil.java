package com.ss.android.ugc.aweme.feed.tag.util;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.videofrompreference.tag.helper.PreferenceTagHelper;
import com.ss.android.ugc.aweme.im.IMProxy;
import kotlin.jvm.internal.ALambdaS144S1100000_19;

/* loaded from: classes22.dex */
public final class CommonTagPriorityUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Aweme aweme, String str) {
        if (TextUtils.equals(str, "homepage_hot") && PreferenceTagHelper.LIZ(aweme, str)) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(Aweme aweme, String str) {
        return IMProxy.get().getExperimentService().LJIIIIZZ(aweme, str, new ALambdaS144S1100000_19(str, aweme, 21), false, false);
    }
}

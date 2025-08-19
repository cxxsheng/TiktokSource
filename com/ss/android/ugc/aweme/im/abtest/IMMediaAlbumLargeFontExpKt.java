package com.ss.android.ugc.aweme.im.abtest;

import X.AbstractC1846960y3P;
import X.C1847040y3X;
import android.app.Activity;
import android.view.LayoutInflater;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.im.group.api.exp.ImSafeGroupBigFontSetting;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class IMMediaAlbumLargeFontExpKt {
    public static final LayoutInflater LIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        return LIZIZ(activity, AFLambdaS334S0000000_36.get$arr$(285), new AbstractC1846960y3P() { // from class: X.0y3J
            @Override // X.AbstractC1846960y3P
            public final boolean LIZIZ() {
                return true;
            }

            @Override // X.AbstractC1846960y3P
            public final C1846730y32 LIZ(C1846740y33 fontMode) {
                Intrinsics.checkNotNullParameter(fontMode, "fontMode");
                if (ImSafeGroupBigFontSetting.LIZ()) {
                    return C1846920y3L.LIZ.LIZ(fontMode);
                }
                return new C1846730y32(fontMode);
            }
        });
    }

    public static final LayoutInflater LIZJ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        return LIZIZ(activity, AFLambdaS334S0000000_36.get$arr$(286), C1847040y3X.LIZ);
    }

    public static final LayoutInflater LIZLLL(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "<this>");
        return LIZIZ(fragmentActivity, AFLambdaS334S0000000_36.get$arr$(287), new AbstractC1846960y3P() { // from class: X.0y3W
            @Override // X.AbstractC1846960y3P
            public final boolean LIZIZ() {
                return true;
            }

            @Override // X.AbstractC1846960y3P
            public final C1846730y32 LIZ(C1846740y33 fontMode) {
                Intrinsics.checkNotNullParameter(fontMode, "fontMode");
                return new C1846730y32(fontMode);
            }
        });
    }

    public static final LayoutInflater LIZIZ(Activity activity, Function0<Boolean> enable, AbstractC1846960y3P zoomScene) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(enable, "enable");
        Intrinsics.checkNotNullParameter(zoomScene, "zoomScene");
        if (!enable.invoke().booleanValue()) {
            return null;
        }
        return activity.getLayoutInflater().cloneInContext(ZoomUtils.LJIILL(activity, zoomScene, true));
    }
}

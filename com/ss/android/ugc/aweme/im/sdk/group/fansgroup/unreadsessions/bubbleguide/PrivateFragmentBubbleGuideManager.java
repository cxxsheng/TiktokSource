package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.unreadsessions.bubbleguide;

import X.AbstractC1835890xlY;
import Y.AComparatorS815S0100000_36;
import android.view.View;
import java.util.TreeSet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS449S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class PrivateFragmentBubbleGuideManager {
    public final View LIZ;
    public final Function0<Boolean> LIZIZ;
    public final TreeSet<AbstractC1835890xlY> LIZJ;
    public boolean LIZLLL;

    public PrivateFragmentBubbleGuideManager(View itemView, Function0<Boolean> checkViewValid) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(checkViewValid, "checkViewValid");
        this.LIZ = itemView;
        this.LIZIZ = checkViewValid;
        this.LIZJ = new TreeSet<>(new AComparatorS815S0100000_36((Function2) AFLambdaS449S0000000_36.get$arr$(35), 1));
    }
}

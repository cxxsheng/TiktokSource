package com.ss.android.ugc.aweme.message.bubbleguide;

import X.InterfaceC1864910yWM;
import Y.AComparatorS815S0100000_36;
import android.view.View;
import java.util.TreeSet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS449S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class MessageFragmentBubbleGuideManager {
    public final View LIZ;
    public final Function0<Boolean> LIZIZ;
    public final TreeSet<InterfaceC1864910yWM> LIZJ;

    public MessageFragmentBubbleGuideManager(View itemView, Function0<Boolean> checkViewValid) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(checkViewValid, "checkViewValid");
        this.LIZ = itemView;
        this.LIZIZ = checkViewValid;
        this.LIZJ = new TreeSet<>(new AComparatorS815S0100000_36((Function2) AFLambdaS449S0000000_36.get$arr$(46), 5));
    }
}

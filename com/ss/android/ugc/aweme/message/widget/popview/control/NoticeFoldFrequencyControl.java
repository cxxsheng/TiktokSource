package com.ss.android.ugc.aweme.message.widget.popview.control;

import android.content.Context;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.AbsFrequencyControl;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;

/* loaded from: classes31.dex */
public final class NoticeFoldFrequencyControl extends AbsFrequencyControl {
    public static final NoticeFoldFrequencyControl LIZIZ = new NoticeFoldFrequencyControl();

    @Override // com.ss.android.ugc.aweme.im.service.AbsFrequencyControl
    public final boolean LIZLLL() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.AbsFrequencyControl
    public final int LJFF() {
        return 5;
    }

    @Override // com.ss.android.ugc.aweme.im.service.AbsFrequencyControl
    public final boolean LIZJ() {
        return LJ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.AbsFrequencyControl, X.InterfaceC1865410yXA
    public final boolean LIZIZ() {
        if (this.LIZ.getValue() == null) {
            return false;
        }
        return LJ();
    }

    public static final class Companion {
        public static void LIZ(Context context) {
            if (context != null && NoticeFoldFrequencyControl.LIZIZ.LIZIZ()) {
                PlatformAbility.LIZIZ.getAwemeNotice().LJJIIZ(context, AFLambdaS394S0000000_36.get$arr$(144));
            }
        }
    }
}

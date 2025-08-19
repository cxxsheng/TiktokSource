package com.ss.android.ugc.aweme.ml.video.channel.event;

import X.C1327810kY4;
import X.C1AUA;
import X.C2200971AyK;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS355S0300000_46;

/* loaded from: classes42.dex */
public final class DislikePanelShowComponent$onViewCreated$1$dislikeContext$1 implements C1AUA {
    public final /* synthetic */ C2200971AyK LIZ;
    public final /* synthetic */ DislikePanelShowComponent LIZIZ;
    public final /* synthetic */ Context LIZJ;

    @Override // X.C1AUA
    public final Fragment getFragment() {
        return this.LIZ.LJFF;
    }

    @Override // X.C1AUA
    public final boolean isDarkMode() {
        return TiktokSkinHelper.isNightMode();
    }

    @Override // X.C1AUA
    public final C1327810kY4 LIZ() {
        return new C1327810kY4(8, 8, 0, 8, 8, 8.0f);
    }

    @Override // X.C1AUA
    public final Function2<Aweme, String, Unit> LIZIZ() {
        return new ALambdaS355S0300000_46(this, this.LIZIZ, this.LIZJ, 2);
    }

    public DislikePanelShowComponent$onViewCreated$1$dislikeContext$1(C2200971AyK c2200971AyK, DislikePanelShowComponent dislikePanelShowComponent, Context context) {
        this.LIZ = c2200971AyK;
        this.LIZIZ = dislikePanelShowComponent;
        this.LIZJ = context;
    }
}

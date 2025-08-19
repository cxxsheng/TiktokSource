package com.ss.android.ugc.aweme.commercialize.feed.lynxcard;

import X.AbstractC1573270qvy;
import X.AbstractC1573420qwD;
import X.C146D;
import X.C1566260qkf;
import X.C1569790qqM;
import X.C1572910qvO;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C191Y;
import X.C21629519e6;
import X.C951690alQ;
import Y.AObjectS168S0100000_31;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.model.AdHintData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public abstract class BaseLynxCardComponent extends AbstractC1573270qvy {
    public C1572910qvO A;
    public C191Y B;
    public AbstractC1573420qwD<C1566260qkf> C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final AObjectS168S0100000_31 f9174J;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public void LJJJJL() {
        super.LJJJJL();
    }

    public final Aweme LJJLIIIJLJLI() {
        return this.a.getAweme();
    }

    public final float LJJLIIIJLLLLLLLZ() {
        return ((Number) this.I.getValue()).floatValue();
    }

    public final View LJJLIIJ() {
        return (View) this.D.getValue();
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public void LJJIJLIJ() {
        C1673830tYA<Boolean> c1673830tYA;
        super.LJJIJLIJ();
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            C1572910qvO c1572910qvO = null;
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ != null) {
                c1572910qvO = (C1572910qvO) viewModelProviderLIZ.get(C1572910qvO.class);
            }
            this.A = c1572910qvO;
            this.B = C1569790qqM.LIZ(fragment);
            C1673740tY1 c1673740tY1 = this.b;
            if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.p) != null) {
                c1673830tYA.observe(fragment, this.f9174J, false);
            }
        }
    }

    public final View LJJLIIIJL() {
        AdHintData adHintData;
        View viewLJJLIIJ;
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme awemeLJJLIIIJLJLI = LJJLIIIJLJLI();
        if (awemeLJJLIIIJLJLI != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJLJLI)) != null) {
            adHintData = awemeRawAdLIZIZ.getAdHintData();
        } else {
            adHintData = null;
        }
        if ((!C21629519e6.LJJLL(LJJLIIIJLJLI()) && adHintData == null) || (viewLJJLIIJ = LJJLIIJ()) == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJLIIJ, R.id.ijz);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLynxCardComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(provider, 338));
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.E = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS862S0100000_31(this, 335));
        this.F = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS862S0100000_31(this, 336));
        this.G = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS862S0100000_31(this, 337));
        this.H = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS862S0100000_31(this, 339));
        this.I = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS853S0100000_22(provider, 636));
        this.f9174J = new AObjectS168S0100000_31(this, 67);
    }
}

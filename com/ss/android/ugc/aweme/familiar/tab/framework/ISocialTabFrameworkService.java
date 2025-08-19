package com.ss.android.ugc.aweme.familiar.tab.framework;

import X.C1103490eiG;
import X.C1D11;
import X.C2253121D0p;
import X.InterfaceC2252981D0b;
import X.InterfaceC2252991D0c;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.familiar.tab.framework.config.SocialTabConfigBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes44.dex */
public interface ISocialTabFrameworkService {
    InterfaceC2252981D0b LIZ(Class cls, Fragment fragment);

    C1D11 LIZIZ(Function1<? super SocialTabConfigBuilder, Unit> function1);

    Fragment LIZJ(C1D11 c1d11);

    InterfaceC2252991D0c LIZLLL(C2253121D0p c2253121D0p, C1103490eiG c1103490eiG);

    <T extends Fragment> T LJ(String str, C1D11 c1d11);
}

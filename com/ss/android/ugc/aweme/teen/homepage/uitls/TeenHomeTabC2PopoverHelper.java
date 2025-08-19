package com.ss.android.ugc.aweme.teen.homepage.uitls;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.HomePageTabActivityVM;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

/* loaded from: classes22.dex */
public final class TeenHomeTabC2PopoverHelper {
    public final HomePageTabActivityVM LIZ;
    public final Lazy LIZIZ = UiExtKt.LJJI(AFLambdaS326S0000000_28.get$arr$(602));
    public boolean LIZJ;

    public final Keva LIZ() {
        return (Keva) this.LIZIZ.getValue();
    }

    public TeenHomeTabC2PopoverHelper(HomePageTabActivityVM homePageTabActivityVM) {
        this.LIZ = homePageTabActivityVM;
    }
}

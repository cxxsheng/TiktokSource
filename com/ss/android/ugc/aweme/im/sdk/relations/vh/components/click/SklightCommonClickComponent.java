package com.ss.android.ugc.aweme.im.sdk.relations.vh.components.click;

import X.C0BII;
import X.C1852040yBb;
import X.C1852790yCo;
import X.C198100im;
import X.InterfaceC1852290yC0;
import X.InterfaceC1852320yC3;
import com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent;
import com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineFolderApi;
import com.ss.android.ugc.aweme.rips.DI;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SklightCommonClickComponent extends SkylightVHComponent<C1852040yBb> {
    public static final Lazy<C1852790yCo> LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(668));

    @Override // X.AbstractC1852350yC6
    public final boolean LJJLL(C0BII c0bii) {
        return true;
    }

    @Override // X.AbstractC1852350yC6
    public final /* bridge */ /* synthetic */ InterfaceC1852290yC0 LJJZ(C0BII c0bii) {
        return null;
    }

    public final TopOnlineFolderApi LJL() {
        InjectionAware injectionAware;
        TopOnlineFolderApi topOnlineFolderApi;
        InterfaceC1852320yC3 interfaceC1852320yC3 = this.LJI;
        if (interfaceC1852320yC3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("outerProvider");
            interfaceC1852320yC3 = null;
        }
        DI diLLLFF = interfaceC1852320yC3.LLLFF();
        if ((diLLLFF instanceof DI) && diLLLFF != null && (injectionAware = diLLLFF.getInjectionAware()) != null && (topOnlineFolderApi = (TopOnlineFolderApi) injectionAware.LJ(TopOnlineFolderApi.class, null)) != null) {
            return topOnlineFolderApi;
        }
        if (!C198100im.LIZ) {
            return null;
        }
        return LJIIJJI.getValue();
    }

    @Override // X.AbstractC1852350yC6
    public final void LJJLIIIJLJLI(C0BII c0bii) {
        TopOnlineFolderApi topOnlineFolderApiLJL = LJL();
        if (topOnlineFolderApiLJL != null) {
            topOnlineFolderApiLJL.notifySkylightClicked("skylight-click");
        }
    }

    @Override // X.AbstractC1852350yC6
    public final void LJJLIL(C0BII c0bii) {
        TopOnlineFolderApi topOnlineFolderApiLJL = LJL();
        if (topOnlineFolderApiLJL != null) {
            topOnlineFolderApiLJL.notifySkylightClicked("skylight-longclick");
        }
    }
}

package com.ss.android.ugc.aweme.commercialize.feed.zoom;

import X.C146D;
import X.C1565240qj1;
import X.C1673830tYA;
import X.C19BI;
import X.C19KN;
import X.InterfaceC944310aZW;
import Y.AObjectS181S0100000_44;
import android.content.Context;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ec.common.api.IListenerHandle;
import com.bytedance.android.ec.common.api.IPageStateService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AdVideoZoomComponent extends BaseAdFeedComponent {
    public C19BI A;
    public final C19KN B;
    public final AObjectS181S0100000_44 C;
    public final AObjectS181S0100000_44 D;
    public final AObjectS181S0100000_44 E;
    public final AObjectS181S0100000_44 F;
    public final AObjectS181S0100000_44 G;
    public final Lazy H;
    public final Lazy I;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.AD_VIDEO_ZOOM;
    }

    public final AdFeedPlayerVM LJJLIIIJJIZ() {
        return (AdFeedPlayerVM) this.H.getValue();
    }

    public final AdFeedPlayerVM LJJLIIIJL() {
        return (AdFeedPlayerVM) this.I.getValue();
    }

    public final boolean LJJLIIIJLJLI() {
        CommentService.LIZ.getClass();
        return CommentServiceImpl.LLLL().LLJZ(this.a.getContext());
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        super.LJJIJLIJ();
        Aweme aweme = this.a.getAweme();
        if (aweme == null) {
            return;
        }
        Context context = this.a.getContext();
        if (context instanceof FragmentActivity) {
            this.A = new C19BI(aweme, (FragmentActivity) context, this.B);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        ComponentActivity componentActivity;
        C1673830tYA<String> c1673830tYA;
        C1673830tYA<String> c1673830tYA2;
        C1565240qj1 c1565240qj1;
        super.LJJJJJL();
        C19BI c19bi = this.A;
        IListenerHandle pageStateListener = null;
        if (c19bi != null && c19bi.LIZJ && !c19bi.LIZLLL) {
            int i = c19bi.LJFF;
            if (i == 1) {
                if (c19bi.LJI == null) {
                    IPageStateService iPageStateService = (IPageStateService) ECSdk.INSTANCE.getService(IPageStateService.class);
                    if (iPageStateService != null) {
                        pageStateListener = iPageStateService.setPageStateListener(c19bi.LJIIIZ);
                    }
                    c19bi.LJI = pageStateListener;
                }
                IListenerHandle iListenerHandle = c19bi.LJI;
                if (iListenerHandle != null && (c1565240qj1 = c19bi.LJ) != null) {
                    c1565240qj1.a = iListenerHandle.getId();
                }
                if (c19bi.LJII) {
                    EventCenter.registerJsEventSubscriber("ecom.sku.show", c19bi.LJIIJ);
                    EventCenter.registerJsEventSubscriber("ecom.sku.dismiss", c19bi.LJIIJJI);
                }
            } else if (i == 2) {
                EventCenter.registerJsEventSubscriber("ecom.sku.show", c19bi.LJIIJ);
                EventCenter.registerJsEventSubscriber("ecom.sku.dismiss", c19bi.LJIIJJI);
            }
            c19bi.LIZLLL = true;
        }
        Context context = this.a.getContext();
        if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null) {
            AdFeedPlayerVM adFeedPlayerVMLJJLIIIJJIZ = LJJLIIIJJIZ();
            if (adFeedPlayerVMLJJLIIIJJIZ != null) {
                adFeedPlayerVMLJJLIIIJJIZ.y.observe(componentActivity, this.C);
                adFeedPlayerVMLJJLIIIJJIZ.z.observe(componentActivity, this.D);
                adFeedPlayerVMLJJLIIIJJIZ.A.observe(componentActivity, this.E);
            }
            AdFeedPlayerVM adFeedPlayerVMLJJLIIIJJIZ2 = LJJLIIIJJIZ();
            if (adFeedPlayerVMLJJLIIIJJIZ2 != null && (c1673830tYA2 = adFeedPlayerVMLJJLIIIJJIZ2.n) != null) {
                c1673830tYA2.observe(componentActivity, this.F, false);
            }
            AdFeedPlayerVM adFeedPlayerVMLJJLIIIJJIZ3 = LJJLIIIJJIZ();
            if (adFeedPlayerVMLJJLIIIJJIZ3 != null && (c1673830tYA = adFeedPlayerVMLJJLIIIJJIZ3.o) != null) {
                c1673830tYA.observe(componentActivity, this.G, false);
            }
        }
        Fragment fragment = this.a.getFragment();
        AdFeedPlayerVM adFeedPlayerVMLJJLIIIJL = LJJLIIIJL();
        if (fragment != null && adFeedPlayerVMLJJLIIIJL != null) {
            adFeedPlayerVMLJJLIIIJL.y.observe(fragment, this.C);
            adFeedPlayerVMLJJLIIIJL.z.observe(fragment, this.D);
            adFeedPlayerVMLJJLIIIJL.A.observe(fragment, this.E);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        C1673830tYA<String> c1673830tYA;
        C1673830tYA<String> c1673830tYA2;
        super.LJJJJLI();
        C19BI c19bi = this.A;
        if (c19bi != null && c19bi.LIZJ && c19bi.LIZLLL) {
            int i = c19bi.LJFF;
            if (i == 1) {
                IListenerHandle iListenerHandle = c19bi.LJI;
                if (iListenerHandle != null) {
                    iListenerHandle.remove();
                }
                c19bi.LJI = null;
                C1565240qj1 c1565240qj1 = c19bi.LJ;
                if (c1565240qj1 != null) {
                    c1565240qj1.a = null;
                }
                if (c19bi.LJII) {
                    EventCenter.unregisterJsEventSubscriber("ecom.sku.show", c19bi.LJIIJ);
                    EventCenter.unregisterJsEventSubscriber("ecom.sku.dismiss", c19bi.LJIIJJI);
                }
            } else if (i == 2) {
                EventCenter.unregisterJsEventSubscriber("ecom.sku.show", c19bi.LJIIJ);
                EventCenter.unregisterJsEventSubscriber("ecom.sku.dismiss", c19bi.LJIIJJI);
            }
            c19bi.LIZLLL = false;
        }
        AdFeedPlayerVM adFeedPlayerVMLJJLIIIJJIZ = LJJLIIIJJIZ();
        if (adFeedPlayerVMLJJLIIIJJIZ != null) {
            adFeedPlayerVMLJJLIIIJJIZ.y.removeObserver(this.C);
            adFeedPlayerVMLJJLIIIJJIZ.z.removeObserver(this.D);
            adFeedPlayerVMLJJLIIIJJIZ.A.removeObserver(this.E);
        }
        AdFeedPlayerVM adFeedPlayerVMLJJLIIIJJIZ2 = LJJLIIIJJIZ();
        if (adFeedPlayerVMLJJLIIIJJIZ2 != null && (c1673830tYA2 = adFeedPlayerVMLJJLIIIJJIZ2.n) != null) {
            c1673830tYA2.removeObserver(this.F);
        }
        AdFeedPlayerVM adFeedPlayerVMLJJLIIIJJIZ3 = LJJLIIIJJIZ();
        if (adFeedPlayerVMLJJLIIIJJIZ3 != null && (c1673830tYA = adFeedPlayerVMLJJLIIIJJIZ3.o) != null) {
            c1673830tYA.removeObserver(this.G);
        }
        AdFeedPlayerVM adFeedPlayerVMLJJLIIIJL = LJJLIIIJL();
        if (adFeedPlayerVMLJJLIIIJL != null) {
            adFeedPlayerVMLJJLIIIJL.y.removeObserver(this.C);
            adFeedPlayerVMLJJLIIIJL.z.removeObserver(this.D);
            adFeedPlayerVMLJJLIIIJL.A.removeObserver(this.E);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdVideoZoomComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.B = new C19KN(this, provider);
        this.C = new AObjectS181S0100000_44(this, 142);
        this.D = new AObjectS181S0100000_44(this, 140);
        this.E = new AObjectS181S0100000_44(this, 141);
        this.F = new AObjectS181S0100000_44(this, 138);
        this.G = new AObjectS181S0100000_44(this, 139);
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(provider, 444));
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(provider, 341));
    }
}

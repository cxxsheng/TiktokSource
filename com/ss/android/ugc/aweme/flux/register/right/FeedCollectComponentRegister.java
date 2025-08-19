package com.ss.android.ugc.aweme.flux.register.right;

import X.C19512111Fk;
import X.C788760Uq7;
import X.C789060Uqb;
import X.C791420UuP;
import X.C791740Uuv;
import X.C791750Uuw;
import X.C792650UwO;
import X.C792670UwQ;
import X.C816140VtB;
import X.C816730Vu8;
import X.InterfaceC791860Uv7;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.pick.DefaultRootModulePicker;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister;
import com.ss.android.ugc.aweme.flux.exp.FluxExp;
import com.ss.android.ugc.aweme.flux.register.FluxComponentId;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import java.util.ArrayList;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class FeedCollectComponentRegister implements IFluxComponentRegister {
    public static volatile FeedCollectComponentRegister LIZIZ;

    public static FeedCollectComponentRegister LJIIJ() {
        if (LIZIZ == null) {
            synchronized (FeedCollectComponentRegister.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FeedCollectComponentRegister();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final FluxComponentId LIZJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final int LJ() {
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final Integer LJI() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final FluxComponentId id() {
        return FluxComponentId.COLLECT;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final ViewGroup LIZIZ(ViewGroup dependencyRoot) {
        Intrinsics.checkNotNullParameter(dependencyRoot, "dependencyRoot");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final ViewGroup LJII(C791750Uuw c791750Uuw) {
        return C789060Uqb.LIZ(this, c791750Uuw);
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final boolean LIZ(VideoItemParams model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (C816730Vu8.LIZ(model) == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final ViewGroup LIZLLL(ViewGroup root) {
        Intrinsics.checkNotNullParameter(root, "root");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.d6d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final boolean LJIIIZ(C791750Uuw c791750Uuw) {
        FeedRootModuleConfig feedRootModuleConfig;
        if (!FluxExp.LIZJ() || c791750Uuw == null || (feedRootModuleConfig = c791750Uuw.LJII) == null || !C816140VtB.LIZ(FluxComponentId.COLLECT, feedRootModuleConfig)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final InterfaceC791860Uv7 LJFF(C791740Uuv bizParams) {
        C792650UwO c792650UwOLIZ;
        C788760Uq7 c788760Uq7;
        Intrinsics.checkNotNullParameter(bizParams, "bizParams");
        C791750Uuw c791750Uuw = bizParams.a;
        C792670UwQ c792670UwQ = null;
        if (c791750Uuw != null && (c788760Uq7 = c791750Uuw.LJIILIIL) != null) {
            c792650UwOLIZ = DefaultRootModulePicker.LIZLLL().LIZIZ(c788760Uq7).LIZ().LIZ();
        } else {
            c792650UwOLIZ = null;
        }
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
        if (c792650UwOLIZ != null) {
            c792670UwQ = new C792670UwQ();
        }
        QIPresenter mainPresenter = c19512111Fk.getFeedCollectPresenter(c792670UwQ);
        Intrinsics.checkNotNullParameter(mainPresenter, "mainPresenter");
        ArrayList arrayList = new ArrayList();
        arrayList.add(mainPresenter);
        qGroupPresenter2.addAll(arrayList);
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister
    public final Object LJIIIIZZ(C791750Uuw c791750Uuw, Context context, ViewGroup viewGroup, Continuation<? super View> continuation) {
        return C791420UuP.LIZ(context, c791750Uuw.LIZIZ);
    }
}

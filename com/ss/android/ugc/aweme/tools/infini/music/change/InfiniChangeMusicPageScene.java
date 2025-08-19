package com.ss.android.ugc.aweme.tools.infini.music.change;

import X.AbstractC2274651Dts;
import X.C2274291DtI;
import X.C2276561Dwx;
import X.InterfaceC680210QfQ;
import X.InterfaceC756950Tfu;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfiniChangeMusicPageScene extends AbstractC2274651Dts implements InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final CreationData b;
    public final InfiniComposer c;
    public final Lazy d;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InterfaceC756950Tfu vd0() {
        return (InterfaceC756950Tfu) this.d.getValue();
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        vd0().LIZ(false);
        CreationData creationData = this.b;
        Intrinsics.checkNotNull(creationData, "null cannot be cast to non-null type android.os.Parcelable");
        outState.putParcelable("creation_data", creationData);
        outState.putString("creation_id_save", this.b.getEditContextModel().getCreationId());
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        System.currentTimeMillis();
        if (this.c != null) {
            vd0().LJIILLIIL(this.c, C2276561Dwx.LIZIZ(this.b));
            CreationReviewerExtKt.c0(this.c, this.b);
        } else {
            vd0().restore();
        }
        C2274291DtI.LIZIZ(this, false, new ALambdaS901S0100000_17(this, 535), 3);
        AlsDSLKt.LIZIZ(this, new ALambdaS901S0100000_17(this, 536));
        CreativeMonitorExperiment.LJII("enter_music_replace_page", new ALambdaS901S0100000_17(this, 534));
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e17, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public InfiniChangeMusicPageScene(ObjectContainer diContainer, CreationData creationData, InfiniComposer infiniComposer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.a = diContainer;
        this.b = creationData;
        this.c = infiniComposer;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 626));
    }
}

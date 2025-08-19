package com.ss.android.ugc.aweme.tools.infini.cover;

import X.AbstractC2274651Dts;
import X.C1G59;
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
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackCoverModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.ugc.aweme.creative.CoverClipParams;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class CoverEditGroupScene extends AbstractC2274651Dts implements InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final CreationData b;
    public final InfiniComposer c;
    public final InfiniPackCoverModel d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        this.b.setCoverEditPage(false);
    }

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        super.onPause();
        this.b.setCoverEditPage(false);
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        this.b.setCoverEditPage(true);
    }

    public final InterfaceC756950Tfu vd0() {
        return (InterfaceC756950Tfu) this.e.getValue();
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        InfiniPackData infiniPackData;
        super.onActivityCreated(bundle);
        this.b.setCoverEditPage(true);
        if (this.c != null) {
            vd0().LJIILLIIL(this.c, C2276561Dwx.LIZIZ(this.b));
            CreationReviewerExtKt.c0(this.c, this.b);
        } else {
            vd0().restore();
        }
        InfiniPackCoverModel infiniPackCoverModel = this.d;
        if (infiniPackCoverModel != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.b.getEditorData().getPackData())) != null) {
            infiniPackData.setCoverModel(infiniPackCoverModel);
            CoverClipParams pickFrameInfo = infiniPackCoverModel.getPickFrameInfo();
            if (pickFrameInfo != null) {
                infiniPackData.getSyntheticData().setCanvasWidthOnSurface(pickFrameInfo.getDraftCoverWidth());
                infiniPackData.getSyntheticData().setCanvasWidthOnSurface(pickFrameInfo.getDraftCoverHeight());
            }
        }
        if (vd0().LJJIJLIJ().isEmpty()) {
            C1G59.LJI(ToolsLogBusiness.InfiniFramework.LIZIZ, "CoverEditGroupScene packs empty!");
            requireActivity().finish();
        } else {
            C2274291DtI.LIZIZ(this, false, new ALambdaS901S0100000_17(this, 436), 3);
            AlsDSLKt.LIZIZ(this, new ALambdaS901S0100000_17(this, 437));
        }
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

    public CoverEditGroupScene(ObjectContainer diContainer, CreationData creationData, InfiniComposer infiniComposer, InfiniPackCoverModel infiniPackCoverModel) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.a = diContainer;
        this.b = creationData;
        this.c = infiniComposer;
        this.d = infiniPackCoverModel;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 527));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(289));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 528));
    }
}

package com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes;

import X.AbstractC2274651Dts;
import X.C0SRB;
import X.C1386500m4j;
import X.C1774640wAl;
import X.C1882900yzN;
import X.C2274291DtI;
import X.C761470TnC;
import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.dsl.AlsDSLKt;
import com.ss.android.ugc.aweme.property.ToolDisableSupportRestore;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS292S0300000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public abstract class BasePublishRootScene extends AbstractC2274651Dts {
    public final C761470TnC a;

    public abstract void LLJJIJIIJIL(AlsComponentBuilder alsComponentBuilder, C0SRB c0srb);

    public abstract int LLJJIJIL();

    static {
        C1882900yzN.LIZJ();
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        C1882900yzN.LIZIZ(ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE);
    }

    @Override // X.AbstractC2274651Dts
    public final void onPostResume() {
        super.onPostResume();
        PerfStepMonitor.LIZ.path("creative_tools_pref_path_publish_first_frame", AFLambdaS371S0000000_16.get$arr$(308));
    }

    public BasePublishRootScene(C761470TnC rootSceneParams) {
        Intrinsics.checkNotNullParameter(rootSceneParams, "rootSceneParams");
        this.a = rootSceneParams;
        if (ToolDisableSupportRestore.LIZ()) {
            disableSupportRestore();
            disableSceneRestore();
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        C2274291DtI.LIZIZ(this, false, new ALambdaS902S0100000_18(this, 332), 3);
        AlsDSLKt.LIZIZ(this, new ALambdaS902S0100000_18(this, 333));
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1774640wAl.LIZ(view, AFLambdaS314S0000000_16.get$arr$(623));
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        C1882900yzN.LIZ(ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE);
        String simpleName = getClass().getSimpleName();
        if (C1386500m4j.LIZ(LLJJIJIL(), simpleName)) {
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            View viewLIZIZ = C1386500m4j.LIZIZ(LLJJIJIL(), activityRequireActivity, simpleName, new ALambdaS292S0300000_18(this, inflater, container, 5));
            Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type android.view.ViewGroup");
            return (ViewGroup) viewLIZIZ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, LLJJIJIL(), container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

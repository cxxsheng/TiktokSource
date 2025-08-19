package kotlin.jvm.internal;

import X.C1771850w6G;
import X.C1772870w7u;
import android.widget.TextView;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage;
import com.ss.android.ugc.closefriends.camera.shoot.CloseFriendsCameraController;
import com.ss.android.ugc.closefriends.camera.shoot.MomentShootViewModel;
import com.ss.android.ugc.closefriends.camera.ui.imcamera.ImShootView;
import com.ss.android.ugc.closefriends.camera.viewmodel.MomentCameraStageViewModel;
import com.tt.miniapp.card.MiniAppCardClient;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes30.dex */
public class ALambdaS85S0100100_35 extends Lambda implements Function0 {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS85S0100100_35 aLambdaS85S0100100_35) {
        BdpAppEvent.Builder builder = BdpAppEvent.builder("mp_interaction_plugin_first_paint", ((MiniAppCardClient) aLambdaS85S0100100_35.l0).appContext.getAppInfo().getSchemeInfo(), ((MiniAppCardClient) aLambdaS85S0100100_35.l0).appContext.getAppInfo().getMetaInfo());
        builder.kv("duration", Long.valueOf(aLambdaS85S0100100_35.j1));
        builder.build().flush();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS85S0100100_35 aLambdaS85S0100100_35) {
        MomentPageStage momentPageStage;
        MomentShootViewModel momentShootViewModel;
        ImShootView imShootView = (ImShootView) aLambdaS85S0100100_35.l0;
        MomentCameraStageViewModel momentCameraStageViewModel = imShootView.f13787m;
        MomentPageStage momentPageStage2 = null;
        if (momentCameraStageViewModel != null) {
            momentPageStage = momentCameraStageViewModel.b;
        } else {
            momentPageStage = null;
        }
        boolean z = true;
        if (momentPageStage == MomentPageStage.RECORDING) {
            TextView tvProgress = imShootView.getTvProgress();
            Intrinsics.checkNotNullExpressionValue(tvProgress, "access$getTvProgress(...)");
            C1772870w7u.LJIIL(tvProgress);
            TextView tvZoom = ((ImShootView) aLambdaS85S0100100_35.l0).getTvZoom();
            Intrinsics.checkNotNullExpressionValue(tvZoom, "access$getTvZoom(...)");
            C1772870w7u.LIZJ(tvZoom);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onProcessMicros, time : ");
            sb.append(aLambdaS85S0100100_35.j1);
            sb.append(" ms");
            C1771850w6G.LJII(StringBuilderCache.release(sb));
            ((ImShootView) aLambdaS85S0100100_35.l0).getTvProgress().setText(((ImShootView) aLambdaS85S0100100_35.l0).getResources().getString(R.string.__res_0x7f112dad, Float.valueOf(aLambdaS85S0100100_35.j1 / 1000.0f)));
        } else {
            if (momentCameraStageViewModel != null) {
                momentPageStage2 = momentCameraStageViewModel.b;
            }
            if (momentPageStage2 == MomentPageStage.SHOOT) {
                TextView tvProgress2 = imShootView.getTvProgress();
                Intrinsics.checkNotNullExpressionValue(tvProgress2, "access$getTvProgress(...)");
                C1772870w7u.LIZJ(tvProgress2);
                TextView tvZoom2 = ((ImShootView) aLambdaS85S0100100_35.l0).getTvZoom();
                Intrinsics.checkNotNullExpressionValue(tvZoom2, "access$getTvZoom(...)");
                CloseFriendsCameraController cameraController = ((ImShootView) aLambdaS85S0100100_35.l0).getCameraController();
                if (cameraController == null || !cameraController.LIZLLL() || (momentShootViewModel = ((ImShootView) aLambdaS85S0100100_35.l0).k) == null || !(!((ArrayList) momentShootViewModel.b).isEmpty())) {
                    z = false;
                }
                C1772870w7u.LJIILIIL(tvZoom2, z);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S0100100_35(MiniAppCardClient miniAppCardClient, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniAppCardClient;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS85S0100100_35(ImShootView imShootView, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = imShootView;
        this.j1 = j;
    }
}

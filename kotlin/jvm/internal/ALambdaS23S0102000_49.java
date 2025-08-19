package kotlin.jvm.internal;

import X.C1EK8;
import X.C1EKA;
import android.view.View;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.UnifyVideoTrackAdapter;
import com.tt.miniapp.card.MiniAppCardClient;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes46.dex */
public class ALambdaS23S0102000_49 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public int i2;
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS23S0102000_49 aLambdaS23S0102000_49) {
        View view = ((MiniAppCardClient) aLambdaS23S0102000_49.l0).mockView;
        if (view != null) {
            MiniAppCardClient miniAppCardClient = (MiniAppCardClient) aLambdaS23S0102000_49.l0;
            miniAppCardClient.getCanvasRenderer().notifyLayoutUpdate(view, 0, 0, aLambdaS23S0102000_49.i2, aLambdaS23S0102000_49.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS23S0102000_49 aLambdaS23S0102000_49) {
        UnifyVideoTrackAdapter unifyVideoTrackAdapter;
        C1EK8 c1ek8;
        ((UnifyVideoTrackAdapter) aLambdaS23S0102000_49.l0).notifyItemChanged(aLambdaS23S0102000_49.i2, "border");
        int i = aLambdaS23S0102000_49.i1;
        int i2 = aLambdaS23S0102000_49.i2;
        if (i != i2 && (c1ek8 = (unifyVideoTrackAdapter = (UnifyVideoTrackAdapter) aLambdaS23S0102000_49.l0).f13591J) != null) {
            c1ek8.LIZJ(i, i2, (C1EKA) ((ArrayList) unifyVideoTrackAdapter.a).get(i2));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S0102000_49(UnifyVideoTrackAdapter unifyVideoTrackAdapter, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l0 = unifyVideoTrackAdapter;
        this.i2 = i;
        this.i1 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S0102000_49(MiniAppCardClient miniAppCardClient, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l0 = miniAppCardClient;
        this.i2 = i;
        this.i1 = i2;
    }
}

package kotlin.jvm.internal;

import X.C0YTW;
import X.InterfaceC2285871ESo;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import com.bytedance.android.format.live.rips.api.IFormatLiveAudioUiApi;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.audio.FormatLiveAudioLogic;
import com.bytedance.ies.ugc.aweme.dito.interact.CustomBottomBehavior;
import com.bytedance.ies.ugc.aweme.dito.interact.ImmerseBottomBehavior;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.listen.v2.widget.LADescriptionView;
import com.tt.miniapp.card.MiniAppCardClient;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes46.dex */
public class ALambdaS191S0101000_49 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS191S0101000_49 aLambdaS191S0101000_49) {
        ((CustomBottomBehavior) aLambdaS191S0101000_49.l0).LJIJJ(aLambdaS191S0101000_49.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS191S0101000_49 aLambdaS191S0101000_49) {
        ((CustomBottomBehavior) aLambdaS191S0101000_49.l0).LJIJJ(aLambdaS191S0101000_49.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS191S0101000_49 aLambdaS191S0101000_49) {
        ((ImmerseBottomBehavior) aLambdaS191S0101000_49.l0).LJIIZILJ(aLambdaS191S0101000_49.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS191S0101000_49 aLambdaS191S0101000_49) {
        ((ImmerseBottomBehavior) aLambdaS191S0101000_49.l0).LJIIZILJ(aLambdaS191S0101000_49.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS191S0101000_49 aLambdaS191S0101000_49) {
        ((com.bytedance.locallife.dito.interact.CustomBottomBehavior) aLambdaS191S0101000_49.l0).LJIJJLI(aLambdaS191S0101000_49.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS191S0101000_49 aLambdaS191S0101000_49) {
        ((com.bytedance.locallife.dito.interact.CustomBottomBehavior) aLambdaS191S0101000_49.l0).LJIJJLI(aLambdaS191S0101000_49.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS191S0101000_49 aLambdaS191S0101000_49) {
        ((com.bytedance.locallife.dito.interact.ImmerseBottomBehavior) aLambdaS191S0101000_49.l0).LJIIZILJ(aLambdaS191S0101000_49.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS191S0101000_49 aLambdaS191S0101000_49) {
        ((com.bytedance.locallife.dito.interact.ImmerseBottomBehavior) aLambdaS191S0101000_49.l0).LJIIZILJ(aLambdaS191S0101000_49.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS191S0101000_49 aLambdaS191S0101000_49) {
        IFormatLiveAudioUiApi formatLiveAudioUIApi = ((FormatLiveAudioLogic) aLambdaS191S0101000_49.l0).getFormatLiveAudioUIApi();
        if (formatLiveAudioUIApi != null) {
            formatLiveAudioUIApi.onSpeechEngineStop(aLambdaS191S0101000_49.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS191S0101000_49 aLambdaS191S0101000_49) {
        View view = ((MiniAppCardClient) aLambdaS191S0101000_49.l0).mockView;
        if (view != null) {
            MiniAppCardClient miniAppCardClient = (MiniAppCardClient) aLambdaS191S0101000_49.l0;
            int i = aLambdaS191S0101000_49.i1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setCastScreenPreferredFPS ");
            sb.append(i);
            miniAppCardClient.logInfo(StringBuilderCache.release(sb));
            miniAppCardClient.mCastFps = i;
            miniAppCardClient.getCanvasRenderer().setCastScreenPreferredFPS(view, i);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS191S0101000_49 aLambdaS191S0101000_49) {
        View view = ((MiniAppCardClient) aLambdaS191S0101000_49.l0).mockView;
        if (view != null) {
            MiniAppCardClient miniAppCardClient = (MiniAppCardClient) aLambdaS191S0101000_49.l0;
            int i = aLambdaS191S0101000_49.i1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateCastConfig ");
            sb.append(i);
            miniAppCardClient.logInfo(StringBuilderCache.release(sb));
            miniAppCardClient.mCastFps = i;
            miniAppCardClient.getCanvasRenderer().setCastScreenPreferredFPS(view, i);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS191S0101000_49 aLambdaS191S0101000_49) {
        ScrollView scrollView = ((LADescriptionView) aLambdaS191S0101000_49.l0).l;
        if (scrollView != null) {
            C0YTW.LIZLLL(scrollView);
        }
        TextView textView = ((LADescriptionView) aLambdaS191S0101000_49.l0).i;
        if (textView != null) {
            C0YTW.LIZLLL(textView);
        }
        TextView textView2 = ((LADescriptionView) aLambdaS191S0101000_49.l0).i;
        if (textView2 != null) {
            textView2.setAlpha(1.0f);
        }
        TextView textView3 = ((LADescriptionView) aLambdaS191S0101000_49.l0).j;
        if (textView3 != null) {
            C0YTW.LIZLLL(textView3);
        }
        TextView textView4 = ((LADescriptionView) aLambdaS191S0101000_49.l0).j;
        if (textView4 != null) {
            textView4.setAlpha(1.0f);
        }
        TextView textView5 = ((LADescriptionView) aLambdaS191S0101000_49.l0).h;
        if (textView5 != null) {
            C0YTW.LIZIZ(textView5);
        }
        TextView textView6 = ((LADescriptionView) aLambdaS191S0101000_49.l0).h;
        if (textView6 != null) {
            textView6.setAlpha(1.0f);
        }
        LADescriptionView lADescriptionView = (LADescriptionView) aLambdaS191S0101000_49.l0;
        int i = aLambdaS191S0101000_49.i1;
        Intrinsics.checkNotNullParameter(lADescriptionView, "<this>");
        ViewGroup.LayoutParams layoutParams = lADescriptionView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = i;
        }
        lADescriptionView.requestLayout();
        Iterator it = ((ArrayList) ((LADescriptionView) aLambdaS191S0101000_49.l0).c).iterator();
        while (it.hasNext()) {
            ((InterfaceC2285871ESo) it.next()).LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS191S0101000_49 aLambdaS191S0101000_49) {
        TextView textView = ((LADescriptionView) aLambdaS191S0101000_49.l0).h;
        if (textView != null) {
            C0YTW.LIZLLL(textView);
        }
        TextView textView2 = ((LADescriptionView) aLambdaS191S0101000_49.l0).h;
        if (textView2 != null) {
            textView2.setAlpha(1.0f);
        }
        TextView textView3 = ((LADescriptionView) aLambdaS191S0101000_49.l0).k;
        if (textView3 != null) {
            C0YTW.LIZLLL(textView3);
        }
        TextView textView4 = ((LADescriptionView) aLambdaS191S0101000_49.l0).k;
        if (textView4 != null) {
            textView4.setAlpha(1.0f);
        }
        TextView textView5 = ((LADescriptionView) aLambdaS191S0101000_49.l0).i;
        if (textView5 != null) {
            C0YTW.LIZIZ(textView5);
        }
        TextView textView6 = ((LADescriptionView) aLambdaS191S0101000_49.l0).i;
        if (textView6 != null) {
            textView6.setAlpha(1.0f);
        }
        ScrollView scrollView = ((LADescriptionView) aLambdaS191S0101000_49.l0).l;
        if (scrollView != null) {
            C0YTW.LIZIZ(scrollView);
        }
        LADescriptionView lADescriptionView = (LADescriptionView) aLambdaS191S0101000_49.l0;
        int i = aLambdaS191S0101000_49.i1;
        Intrinsics.checkNotNullParameter(lADescriptionView, "<this>");
        ViewGroup.LayoutParams layoutParams = lADescriptionView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = i;
        }
        lADescriptionView.requestLayout();
        Iterator it = ((ArrayList) ((LADescriptionView) aLambdaS191S0101000_49.l0).c).iterator();
        while (it.hasNext()) {
            ((InterfaceC2285871ESo) it.next()).LIZ();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS191S0101000_49(com.bytedance.locallife.dito.interact.CustomBottomBehavior customBottomBehavior, com.bytedance.locallife.dito.interact.CustomBottomBehavior<V> customBottomBehavior2, int i) {
        super(0);
        this.$t = i;
        this.l0 = customBottomBehavior;
        this.i1 = customBottomBehavior2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS191S0101000_49(CustomBottomBehavior customBottomBehavior, CustomBottomBehavior<V> customBottomBehavior2, int i) {
        super(0);
        this.$t = i;
        this.l0 = customBottomBehavior;
        this.i1 = customBottomBehavior2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS191S0101000_49(ImmerseBottomBehavior immerseBottomBehavior, ImmerseBottomBehavior<V> immerseBottomBehavior2, int i) {
        super(0);
        this.$t = i;
        this.l0 = immerseBottomBehavior;
        this.i1 = immerseBottomBehavior2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS191S0101000_49(MiniAppCardClient miniAppCardClient, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = miniAppCardClient;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS191S0101000_49(com.bytedance.locallife.dito.interact.ImmerseBottomBehavior immerseBottomBehavior, com.bytedance.locallife.dito.interact.ImmerseBottomBehavior<V> immerseBottomBehavior2, int i) {
        super(0);
        this.$t = i;
        this.l0 = immerseBottomBehavior;
        this.i1 = immerseBottomBehavior2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS191S0101000_49(FormatLiveAudioLogic formatLiveAudioLogic, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = formatLiveAudioLogic;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS191S0101000_49(LADescriptionView lADescriptionView, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = lADescriptionView;
        this.i1 = i;
    }
}

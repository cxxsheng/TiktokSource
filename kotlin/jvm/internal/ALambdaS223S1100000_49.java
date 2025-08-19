package kotlin.jvm.internal;

import X.C1181120gjT;
import X.C1E26;
import X.C2295281Em3;
import X.InterfaceC2290441EeF;
import android.widget.TextView;
import com.bytedance.android.format.live.feedcard.FormatLiveAiProductTopicFeedCard;
import com.bytedance.android.format.live.feedcard.FormatLiveSingleFeedCard;
import com.bytedance.android.format.live.rips.forground.subtitle.FormatLiveSubtitleLogic;
import com.bytedance.android.format.live.rips.forground.subtitle.FormatLiveSubtitleUI;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.video.FormatLiveVideoContentPlayerLogic;
import com.bytedance.android.format.ui.FormatHeadLineTextView;
import com.bytedance.android.format.ui.OutlineTextView;
import com.bytedance.android.format.utils.openingchat.OpeningChatPopupPresenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.xsearch.searchlist.SearchListManager;
import com.ss.android.ugc.aweme.xsearch.searchlist.XSearchList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes46.dex */
public class ALambdaS223S1100000_49 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS223S1100000_49 aLambdaS223S1100000_49) {
        OutlineTextView outlineTextView = ((FormatLiveSingleFeedCard) aLambdaS223S1100000_49.l1).D;
        if (outlineTextView != null) {
            outlineTextView.setText(aLambdaS223S1100000_49.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS223S1100000_49 aLambdaS223S1100000_49) {
        OutlineTextView outlineTextView = ((FormatLiveSubtitleUI) aLambdaS223S1100000_49.l1).tvSubtitle;
        if (outlineTextView != null) {
            outlineTextView.setText(aLambdaS223S1100000_49.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS223S1100000_49 aLambdaS223S1100000_49) {
        FormatHeadLineTextView formatHeadLineTextView = ((FormatLiveAiProductTopicFeedCard) aLambdaS223S1100000_49.l1).f5354J;
        if (formatHeadLineTextView != null) {
            formatHeadLineTextView.setText(aLambdaS223S1100000_49.s0, TextView.BufferType.NORMAL);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS223S1100000_49 aLambdaS223S1100000_49) {
        ((FormatLiveSubtitleLogic) aLambdaS223S1100000_49.l1).setState(new ALambdaS98S1000000_49(aLambdaS223S1100000_49.s0, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS223S1100000_49 aLambdaS223S1100000_49) {
        ((FormatLiveSubtitleLogic) aLambdaS223S1100000_49.l1).setState(new ALambdaS98S1000000_49(aLambdaS223S1100000_49.s0, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS223S1100000_49 aLambdaS223S1100000_49) {
        ((FormatLiveVideoContentPlayerLogic) aLambdaS223S1100000_49.l1).setState(new ALambdaS88S1000000_37(aLambdaS223S1100000_49.s0, 6));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS223S1100000_49 aLambdaS223S1100000_49) {
        ((C2295281Em3) aLambdaS223S1100000_49.l1).getClass();
        if (!Intrinsics.areEqual((Object) null, aLambdaS223S1100000_49.s0)) {
            return Unit.INSTANCE;
        }
        ((C2295281Em3) aLambdaS223S1100000_49.l1).getClass();
        throw null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS223S1100000_49 aLambdaS223S1100000_49) {
        C1E26 c1e26LIZIZ;
        C1E26 c1e26LIZIZ2;
        if (aLambdaS223S1100000_49.s0.length() > 0 && (((c1e26LIZIZ = ((OpeningChatPopupPresenter) aLambdaS223S1100000_49.l1).LIZ.LIZIZ()) == null || c1e26LIZIZ.getVisibility() != 0) && (c1e26LIZIZ2 = ((OpeningChatPopupPresenter) aLambdaS223S1100000_49.l1).LIZ.LIZIZ()) != null)) {
            c1e26LIZIZ2.setVisibility(0);
        }
        ((OpeningChatPopupPresenter) aLambdaS223S1100000_49.l1).LIZ.LJI(aLambdaS223S1100000_49.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS223S1100000_49 aLambdaS223S1100000_49) {
        SearchListManager searchListManager = ((XSearchList) aLambdaS223S1100000_49.l1).getSearchListManager();
        String str = aLambdaS223S1100000_49.s0;
        searchListManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setScrollMonitorTag(");
        sb.append(str);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListManager", StringBuilderCache.release(sb));
        InterfaceC2290441EeF interfaceC2290441EeF = searchListManager.LIZIZ().LJIIZILJ;
        if (interfaceC2290441EeF != null) {
            interfaceC2290441EeF.onChange(str);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS223S1100000_49(String str, OpeningChatPopupPresenter openingChatPopupPresenter, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = openingChatPopupPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS223S1100000_49(String str, XSearchList xSearchList, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = xSearchList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS223S1100000_49(FormatLiveSingleFeedCard formatLiveSingleFeedCard, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = formatLiveSingleFeedCard;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS223S1100000_49(C2295281Em3 c2295281Em3, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = c2295281Em3;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS223S1100000_49(FormatLiveVideoContentPlayerLogic formatLiveVideoContentPlayerLogic, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = formatLiveVideoContentPlayerLogic;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS223S1100000_49(FormatLiveSubtitleLogic formatLiveSubtitleLogic, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = formatLiveSubtitleLogic;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS223S1100000_49(FormatLiveSubtitleUI formatLiveSubtitleUI, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = formatLiveSubtitleUI;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS223S1100000_49(FormatLiveAiProductTopicFeedCard formatLiveAiProductTopicFeedCard, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = formatLiveAiProductTopicFeedCard;
        this.s0 = str;
    }
}

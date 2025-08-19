package kotlin.jvm.internal;

import X.C1056400dUJ;
import X.C21642219g9;
import X.C21642419gB;
import X.InterfaceC1047640dGB;
import X.InterfaceC1055840dTP;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.feed.core.event.DetailPageState;
import com.ss.android.ugc.aweme.feed.core.event.EntryName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.tools.external.anchor.EffectFeedAnchorImpl;
import com.ss.android.ugc.aweme.tools.external.anchor.MovieTagFeedAnchorImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes18.dex */
public class ALambdaS152S1200000_24 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS152S1200000_24 aLambdaS152S1200000_24) {
        InterfaceC1047640dGB interfaceC1047640dGB = (InterfaceC1047640dGB) C1056400dUJ.LIZ(InterfaceC1047640dGB.class, (LifecycleOwner) aLambdaS152S1200000_24.l1);
        if (interfaceC1047640dGB != null) {
            interfaceC1047640dGB.DL0(aLambdaS152S1200000_24.s0, (InterfaceC1055840dTP) aLambdaS152S1200000_24.l2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS152S1200000_24 aLambdaS152S1200000_24) {
        EffectFeedAnchorImpl effectFeedAnchorImpl = (EffectFeedAnchorImpl) aLambdaS152S1200000_24.l2;
        String aid = ((VideoItemParams) aLambdaS152S1200000_24.l1).getAweme().getAid();
        String str = aLambdaS152S1200000_24.s0;
        effectFeedAnchorImpl.getClass();
        EntryName entryName = EntryName.Anchor;
        String strValueOf = String.valueOf(1002);
        DetailPageState detailPageState = DetailPageState.CLOSE_EVENT;
        if (aid == null) {
            aid = "";
        }
        C21642219g9.LIZIZ.LIZ(new C21642419gB(entryName, str, strValueOf, detailPageState, aid));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS152S1200000_24 aLambdaS152S1200000_24) {
        String aid;
        MovieTagFeedAnchorImpl movieTagFeedAnchorImpl = (MovieTagFeedAnchorImpl) aLambdaS152S1200000_24.l2;
        Aweme aweme = ((VideoItemParams) aLambdaS152S1200000_24.l1).getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        String str = aLambdaS152S1200000_24.s0;
        movieTagFeedAnchorImpl.getClass();
        EntryName entryName = EntryName.Anchor;
        String strValueOf = String.valueOf(1003);
        DetailPageState detailPageState = DetailPageState.CLOSE_EVENT;
        if (aid == null) {
            aid = "";
        }
        C21642219g9.LIZIZ.LIZ(new C21642419gB(entryName, str, strValueOf, detailPageState, aid));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS152S1200000_24(MovieTagFeedAnchorImpl movieTagFeedAnchorImpl, VideoItemParams videoItemParams, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = movieTagFeedAnchorImpl;
        this.l1 = videoItemParams;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS152S1200000_24(EffectFeedAnchorImpl effectFeedAnchorImpl, VideoItemParams videoItemParams, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = effectFeedAnchorImpl;
        this.l1 = videoItemParams;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS152S1200000_24(Object obj, String str, InterfaceC1055840dTP interfaceC1055840dTP, int i) {
        super(0);
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
        this.l2 = interfaceC1055840dTP;
    }
}

package kotlin.jvm.internal;

import X.C1289590jYQ;
import X.C1697090u9g;
import X.C1699630uDm;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.MusicPlaySharedPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes28.dex */
public class ALambdaS160S1200000_33 extends Lambda implements Function0 {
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
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS160S1200000_33 aLambdaS160S1200000_33) {
        MusicPlaySharedPresenter musicPlaySharedPresenter = (MusicPlaySharedPresenter) aLambdaS160S1200000_33.l2;
        return musicPlaySharedPresenter.x.LJLZ((Video) aLambdaS160S1200000_33.l1, musicPlaySharedPresenter, 0, aLambdaS160S1200000_33.s0, "", true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS160S1200000_33 aLambdaS160S1200000_33) {
        C1699630uDm c1699630uDm = (C1699630uDm) aLambdaS160S1200000_33.l2;
        if (c1699630uDm == null) {
            String str = aLambdaS160S1200000_33.s0;
            MixStruct mixStruct = (MixStruct) aLambdaS160S1200000_33.l1;
            if (mixStruct == null || mixStruct.author == null) {
                mixStruct = null;
            }
            return new C1699630uDm(mixStruct, str);
        }
        return c1699630uDm;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS160S1200000_33 aLambdaS160S1200000_33) {
        String eventType;
        Pair[] pairArr = new Pair[4];
        boolean z = false;
        pairArr[0] = TuplesKt.to("page_name", aLambdaS160S1200000_33.s0);
        FeedParam feedParam = (FeedParam) aLambdaS160S1200000_33.l2;
        if (feedParam == null || (eventType = feedParam.getEventType()) == null) {
            eventType = "";
        }
        String strLJIIJ = C1697090u9g.LJIIJ(eventType, "play_video_method");
        if (strLJIIJ == null) {
            strLJIIJ = "slide";
        }
        pairArr[1] = TuplesKt.to("play_video_method", strLJIIJ);
        pairArr[2] = TuplesKt.to("current_video", C1289590jYQ.LJFF((Aweme) aLambdaS160S1200000_33.l1));
        Aweme aweme = (Aweme) aLambdaS160S1200000_33.l1;
        if (aweme != null && aweme.chargeInfo != null) {
            z = true;
        }
        pairArr[3] = TuplesKt.to("is_charge", String.valueOf(z));
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS160S1200000_33 aLambdaS160S1200000_33) {
        String eventType;
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("page_name", aLambdaS160S1200000_33.s0);
        FeedParam feedParam = (FeedParam) aLambdaS160S1200000_33.l2;
        if (feedParam == null || (eventType = feedParam.getEventType()) == null) {
            eventType = "";
        }
        String strLJIIJ = C1697090u9g.LJIIJ(eventType, "play_video_method");
        if (strLJIIJ == null) {
            strLJIIJ = "slide";
        }
        pairArr[1] = TuplesKt.to("play_video_method", strLJIIJ);
        pairArr[2] = TuplesKt.to("current_video", C1289590jYQ.LJFF((Aweme) aLambdaS160S1200000_33.l1));
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS160S1200000_33(MusicPlaySharedPresenter musicPlaySharedPresenter, Video video, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = musicPlaySharedPresenter;
        this.l1 = video;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS160S1200000_33(C1699630uDm c1699630uDm, String str, MixStruct mixStruct, int i) {
        super(0);
        this.$t = i;
        this.l2 = c1699630uDm;
        this.s0 = str;
        this.l1 = mixStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS160S1200000_33(String str, FeedParam feedParam, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = feedParam;
        this.l1 = aweme;
    }
}

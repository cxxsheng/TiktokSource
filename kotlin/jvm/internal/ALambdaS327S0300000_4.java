package kotlin.jvm.internal;

import X.C086D;
import X.C09HI;
import X.C1BMS;
import android.content.DialogInterface;
import bolts.Task;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.avatar_entrance.FeedAvatarEntranceIdentify;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.lvideo.theater.recommend.pad.PadRecommendVideoVH;
import com.ss.android.ugc.aweme.lvideo.theater.recommend.submodule.InfoPanelModuleKt;
import com.ss.ugc.aweme.AlbumInfoStruct;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes45.dex */
public class ALambdaS327S0300000_4 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS327S0300000_4 aLambdaS327S0300000_4, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((Function0) aLambdaS327S0300000_4.l0).invoke();
        FeedAvatarEntranceIdentify feedAvatarEntranceIdentifyLJFF = ((VideoItemParams) aLambdaS327S0300000_4.l1).LJFF();
        if (feedAvatarEntranceIdentifyLJFF != null) {
            VideoItemParams videoItemParams = (VideoItemParams) aLambdaS327S0300000_4.l1;
            Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
            Task.callInBackground(new C086D(feedAvatarEntranceIdentifyLJFF, videoItemParams, true));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss((C1BMS) aLambdaS327S0300000_4.l2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS327S0300000_4 aLambdaS327S0300000_4, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        PadRecommendVideoVH padRecommendVideoVH = (PadRecommendVideoVH) aLambdaS327S0300000_4.l2;
        AlbumInfoStruct albumInfoStruct = (AlbumInfoStruct) aLambdaS327S0300000_4.l0;
        Aweme aweme = padRecommendVideoVH.k;
        Intrinsics.checkNotNull(aweme);
        boolean z = false;
        InfoPanelModuleKt.LIZLLL(padRecommendVideoVH, false, albumInfoStruct, aweme, false);
        if (zBooleanValue2) {
            if (((PadRecommendVideoVH) aLambdaS327S0300000_4.l2).e.isAdded()) {
                C09HI c09hiJ2 = ((PadRecommendVideoVH) aLambdaS327S0300000_4.l2).j2();
                String aid = ((Aweme) aLambdaS327S0300000_4.l1).getAid();
                if (aid == null) {
                    aid = String.valueOf(((Aweme) aLambdaS327S0300000_4.l1).hashCode());
                }
                if (c09hiJ2.dl1(aid, "finish")) {
                    z = true;
                }
            }
            ((PadRecommendVideoVH) aLambdaS327S0300000_4.l2).m2(z, zBooleanValue);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS327S0300000_4(PadRecommendVideoVH padRecommendVideoVH, AlbumInfoStruct albumInfoStruct, Aweme aweme, int i) {
        super(2);
        this.$t = i;
        this.l2 = padRecommendVideoVH;
        this.l0 = albumInfoStruct;
        this.l1 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS327S0300000_4(Function0 function0, Function0<Unit> function02, VideoItemParams videoItemParams, C1BMS c1bms) {
        super(2);
        this.$t = c1bms;
        this.l0 = function0;
        this.l1 = function02;
        this.l2 = videoItemParams;
    }
}

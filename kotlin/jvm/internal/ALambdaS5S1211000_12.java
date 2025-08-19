package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.services.clonex.NaviPublishMediaInfo;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.publish.AnchorDsl;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class ALambdaS5S1211000_12 extends Lambda implements Function1 {
    public final int $t;
    public int i4;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S1211000_12 aLambdaS5S1211000_12, Object obj) {
        boolean zBooleanValue;
        VideoComposer videoComposer = (VideoComposer) obj;
        Intrinsics.checkNotNullParameter(videoComposer, "$this$videoComposer");
        Boolean landingFriendPageFlag = ((NaviPublishMediaInfo) aLambdaS5S1211000_12.l2).getLandingFriendPageFlag();
        if (landingFriendPageFlag != null) {
            zBooleanValue = landingFriendPageFlag.booleanValue();
        } else {
            zBooleanValue = true;
        }
        videoComposer.setLandingBack(zBooleanValue);
        videoComposer.music(new ALambdaS896S0100000_12((NaviPublishMediaInfo) aLambdaS5S1211000_12.l2, 484));
        videoComposer.setStory(aLambdaS5S1211000_12.z3);
        videoComposer.m963import(new ALambdaS116S0101000_12(aLambdaS5S1211000_12.i4, (NaviPublishMediaInfo) aLambdaS5S1211000_12.l2, 10));
        videoComposer.bizData(new ALambdaS896S0100000_12((NaviPublishMediaInfo) aLambdaS5S1211000_12.l2, 487));
        videoComposer.uiConfig(new ALambdaS937S0100000_53((NaviPublishMediaInfo) aLambdaS5S1211000_12.l2, 76));
        videoComposer.publishConfig(new ALambdaS94S1200000_12(aLambdaS5S1211000_12.s0, (NaviPublishMediaInfo) aLambdaS5S1211000_12.l2, (AnchorDsl) aLambdaS5S1211000_12.l1, 16));
        videoComposer.mob(new ALambdaS896S0100000_12((NaviPublishMediaInfo) aLambdaS5S1211000_12.l2, 489));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S1211000_12 aLambdaS5S1211000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS116S0101000_12(aLambdaS5S1211000_12.i4, (NaviPublishMediaInfo) aLambdaS5S1211000_12.l2, 11)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS82S0110000_12(aLambdaS5S1211000_12.z3, (NaviPublishMediaInfo) aLambdaS5S1211000_12.l2, 14)));
        creation.setPublish(CreationDslKt.publish(new ALambdaS94S1200000_12((NaviPublishMediaInfo) aLambdaS5S1211000_12.l2, aLambdaS5S1211000_12.s0, (AnchorDsl) aLambdaS5S1211000_12.l1, 17)));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S1211000_12(NaviPublishMediaInfo naviPublishMediaInfo, boolean z, int i, String str, AnchorDsl anchorDsl, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = naviPublishMediaInfo;
        this.z3 = z;
        this.i4 = i;
        this.s0 = str;
        this.l1 = anchorDsl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S1211000_12(int i, NaviPublishMediaInfo naviPublishMediaInfo, boolean z, String str, AnchorDsl anchorDsl, int i2) {
        super(1);
        this.$t = i2;
        this.i4 = i;
        this.l2 = naviPublishMediaInfo;
        this.z3 = z;
        this.s0 = str;
        this.l1 = anchorDsl;
    }
}

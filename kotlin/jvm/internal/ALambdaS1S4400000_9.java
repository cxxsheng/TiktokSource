package kotlin.jvm.internal;

import X.C1339020kq9;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.movie.half.HalfMovieDetailFragment;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.ugc.aweme.FollowShootClipInfo;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticEnterFrom;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes2.dex */
public class ALambdaS1S4400000_9 extends Lambda implements Function1 {
    public final int $t;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public String s0;
    public String s1;
    public String s2;
    public String s3;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S4400000_9 aLambdaS1S4400000_9, Object obj) {
        Aweme aweme;
        FollowShootClipInfo followShootClipInfo;
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().enableTemplateFollowupInheritMusic() && (aweme = (Aweme) aLambdaS1S4400000_9.l4) != null && (followShootClipInfo = aweme.followShootClipInfo) != null) {
            Long lValueOf = Long.valueOf(followShootClipInfo.originClipId);
            if (lValueOf.longValue() != 0) {
                creation.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS16S0000100_9(lValueOf.longValue(), 7)));
            }
        }
        creation.setBizData(CreationDslKt.bizData(new ALambdaS0S4100000_9((Ref.ObjectRef) aLambdaS1S4400000_9.l7, (Ref.ObjectRef<String>) aLambdaS1S4400000_9.s1, aLambdaS1S4400000_9.s0, aLambdaS1S4400000_9.s3, aLambdaS1S4400000_9.s2, (String) 3)));
        creation.setDataConfig(CreationDslKt.dataConfig(new ALambdaS232S0300000_9((C1339020kq9) aLambdaS1S4400000_9.l6, (C1339020kq9) aLambdaS1S4400000_9.l4, (Aweme) aLambdaS1S4400000_9.l5, (HashMap<String, String>) 66)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S4400000_9 aLambdaS1S4400000_9, Object obj) {
        String groupId;
        Aweme awemeById;
        FollowShootClipInfo followShootClipInfo;
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().enableTemplateFollowupInheritMusic() && (groupId = ((HalfMovieDetailFragment) aLambdaS1S4400000_9.l7).getGroupId()) != null && !StringsKt__StringsKt.isBlank(groupId) && (awemeById = AwemeService.LJIJI().getAwemeById(groupId)) != null && (followShootClipInfo = awemeById.followShootClipInfo) != null) {
            Long lValueOf = Long.valueOf(followShootClipInfo.originClipId);
            if (lValueOf.longValue() != 0) {
                creation.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS16S0000100_9(lValueOf.longValue(), 3)));
            }
        }
        creation.setBizData(CreationDslKt.bizData(new ALambdaS8S3100000_9(aLambdaS1S4400000_9.s3, aLambdaS1S4400000_9.s0, (HalfMovieDetailFragment) aLambdaS1S4400000_9.l7, aLambdaS1S4400000_9.s2, 0)));
        creation.setDataConfig(CreationDslKt.dataConfig(new ALambdaS16S1400000_9(aLambdaS1S4400000_9.s1, (String) aLambdaS1S4400000_9.l7, (HalfMovieDetailFragment) aLambdaS1S4400000_9.l4, (Map<String, Object>) aLambdaS1S4400000_9.l6, (PixelPlasticEnterFrom) aLambdaS1S4400000_9.l5, (HashMap<String, Object>) 1)));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S4400000_9(Aweme aweme, Aweme aweme2, Ref.ObjectRef<String> objectRef, String str, String str2, String str3, String str4, C1339020kq9 c1339020kq9, HashMap<String, String> map) {
        super(1);
        this.$t = map;
        this.l4 = aweme;
        this.l7 = aweme2;
        this.s1 = objectRef;
        this.s0 = str;
        this.s3 = str2;
        this.s2 = str3;
        this.l6 = str4;
        this.l5 = c1339020kq9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S4400000_9(HalfMovieDetailFragment halfMovieDetailFragment, HalfMovieDetailFragment halfMovieDetailFragment2, String str, String str2, String str3, String str4, Map<String, Object> map, PixelPlasticEnterFrom pixelPlasticEnterFrom, HashMap<String, Object> map2) {
        super(1);
        this.$t = map2;
        this.l7 = halfMovieDetailFragment;
        this.s3 = halfMovieDetailFragment2;
        this.s0 = str;
        this.s2 = str2;
        this.s1 = str3;
        this.l4 = str4;
        this.l6 = map;
        this.l5 = pixelPlasticEnterFrom;
    }
}

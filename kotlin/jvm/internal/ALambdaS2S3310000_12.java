package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.services.composer.publish.PublishComposerDsl;
import com.ss.android.ugc.aweme.services.social.composer.slabs.PublishConfig;
import com.ss.android.ugc.aweme.services.social.composer.slabs.User;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.social.images.ImageJumpHelper;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class ALambdaS2S3310000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;
    public String s1;
    public String s2;
    public boolean z6;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S3310000_12 aLambdaS2S3310000_12, Object obj) {
        PublishConfig publishConfig = (PublishConfig) obj;
        Intrinsics.checkNotNullParameter(publishConfig, "$this$publishConfig");
        if (aLambdaS2S3310000_12.z6) {
            publishConfig.landingStrategy(new ALambdaS63S1000000_12(aLambdaS2S3310000_12.s1, 139));
        }
        publishConfig.text(new ALambdaS94S1200000_12((User) aLambdaS2S3310000_12.l4, (User) aLambdaS2S3310000_12.l3, (List<? extends AVChallenge>) aLambdaS2S3310000_12.s2, (String) 40));
        String str = aLambdaS2S3310000_12.s0;
        if (str != null) {
            ((ImageJumpHelper) aLambdaS2S3310000_12.l5).getClass();
            publishConfig.anchor(new ALambdaS896S0100000_12(ImageJumpHelper.LIZ(str), 869));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S3310000_12 aLambdaS2S3310000_12, Object obj) {
        PublishComposerDsl publish = (PublishComposerDsl) obj;
        Intrinsics.checkNotNullParameter(publish, "$this$publish");
        if (aLambdaS2S3310000_12.z6) {
            publish.landingStrategy(new ALambdaS63S1000000_12(aLambdaS2S3310000_12.s1, 141));
        }
        publish.text(new ALambdaS94S1200000_12((User) aLambdaS2S3310000_12.l4, (User) aLambdaS2S3310000_12.l3, (List<? extends AVChallenge>) aLambdaS2S3310000_12.s2, (String) 41));
        String str = aLambdaS2S3310000_12.s0;
        if (str != null) {
            ((ImageJumpHelper) aLambdaS2S3310000_12.l5).getClass();
            publish.anchor(new ALambdaS896S0100000_12(ImageJumpHelper.LIZ(str), 872));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S3310000_12(boolean z, boolean z2, String str, String str2, User user, List<? extends AVChallenge> list, String str3, ImageJumpHelper imageJumpHelper) {
        super(1);
        this.$t = imageJumpHelper;
        this.z6 = z;
        this.s0 = z2;
        this.s1 = str;
        this.l4 = str2;
        this.l3 = user;
        this.s2 = list;
        this.l5 = str3;
    }
}

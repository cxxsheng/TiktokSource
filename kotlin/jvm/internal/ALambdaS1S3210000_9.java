package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.sticker.prop.fragment.StickerPropDetailFragment;
import com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS1S3210000_9 extends Lambda implements Function1 {
    public final int $t;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;
    public String s2;
    public boolean z5;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S3210000_9 aLambdaS1S3210000_9, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setAlbum(CreationDslKt.album(new ALambdaS20S0010000_9(aLambdaS1S3210000_9.z5, 9)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS0S3110000_12((StickerPropDetailFragment) aLambdaS1S3210000_9.l4, aLambdaS1S3210000_9.z5, aLambdaS1S3210000_9.s2, aLambdaS1S3210000_9.s0, aLambdaS1S3210000_9.s1, 2)));
        creation.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS485S0200000_12((StickerPropDetailFragment) aLambdaS1S3210000_9.l4, (Music) aLambdaS1S3210000_9.l3, 317)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S3210000_9 aLambdaS1S3210000_9, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setAlbum(CreationDslKt.album(new ALambdaS20S0010000_9(aLambdaS1S3210000_9.z5, 10)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS0S3110000_12((HalfStickerPropDetailFragment) aLambdaS1S3210000_9.l4, aLambdaS1S3210000_9.z5, aLambdaS1S3210000_9.s2, aLambdaS1S3210000_9.s0, aLambdaS1S3210000_9.s1, 3)));
        creation.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS485S0200000_12((HalfStickerPropDetailFragment) aLambdaS1S3210000_9.l4, (Music) aLambdaS1S3210000_9.l3, 320)));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S3210000_9(boolean z, StickerPropDetailFragment stickerPropDetailFragment, String str, String str2, String str3, Music music, int i) {
        super(1);
        this.$t = i;
        this.z5 = z;
        this.l4 = stickerPropDetailFragment;
        this.s2 = str;
        this.s0 = str2;
        this.s1 = str3;
        this.l3 = music;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S3210000_9(boolean z, HalfStickerPropDetailFragment halfStickerPropDetailFragment, String str, String str2, String str3, Music music, int i) {
        super(1);
        this.$t = i;
        this.z5 = z;
        this.l4 = halfStickerPropDetailFragment;
        this.s2 = str;
        this.s0 = str2;
        this.s1 = str3;
        this.l3 = music;
    }
}

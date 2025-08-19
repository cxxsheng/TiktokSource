package kotlin.jvm.internal;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.services.composer.edit.TextStickerConfigDsl;
import com.ss.android.ugc.aweme.services.social.composer.slabs.CustomSticker;
import com.ss.ugc.aweme.creation.base.Segment;
import com.ss.ugc.aweme.sticker.StickerAlign;
import com.ss.ugc.aweme.sticker.TextStyle;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class ALambdaS13S1001000_12 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS13S1001000_12 aLambdaS13S1001000_12, Object obj) {
        Segment segment = (Segment) obj;
        Intrinsics.checkNotNullParameter(segment, "$this$segment");
        segment.setPath(aLambdaS13S1001000_12.s0);
        segment.setTimeFrom(0);
        segment.setTimeTo(Integer.valueOf(aLambdaS13S1001000_12.i1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS13S1001000_12 aLambdaS13S1001000_12, Object obj) {
        CustomSticker customSticker = (CustomSticker) obj;
        Intrinsics.checkNotNullParameter(customSticker, "$this$customSticker");
        customSticker.setPath(aLambdaS13S1001000_12.s0);
        Float fValueOf = Float.valueOf(1.0f);
        customSticker.setNormalizedSize(new Pair<>(fValueOf, fValueOf));
        customSticker.setDeletable(false);
        customSticker.setInteractive(false);
        customSticker.setEndTime(aLambdaS13S1001000_12.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS13S1001000_12 aLambdaS13S1001000_12, Object obj) {
        TextStickerConfigDsl textSticker = (TextStickerConfigDsl) obj;
        Intrinsics.checkNotNullParameter(textSticker, "$this$textSticker");
        String str = aLambdaS13S1001000_12.s0;
        Intrinsics.checkNotNull(str);
        textSticker.setText(str);
        textSticker.setAlign(StickerAlign.ALIGN_CENTER);
        textSticker.setFontSize(UnitUtils.px2sp(UnitUtils.dp2px(24.0d)));
        textSticker.basicConfig(new ALambdaS116S0101000_12(aLambdaS13S1001000_12.i1, textSticker, 23));
        textSticker.setColor(GeckoXAdapter.INVALID_BUCKET_ID);
        textSticker.setTextStyle(TextStyle.Stroke);
        textSticker.setInteract(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S1001000_12(String str, int i, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.i1 = i;
    }
}

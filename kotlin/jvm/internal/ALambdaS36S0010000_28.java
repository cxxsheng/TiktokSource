package kotlin.jvm.internal;

import android.view.ViewGroup;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.live.soloktv.viewmodel.SoloKtvDetailState;
import com.ss.android.ugc.aweme.movie.presenter.MovieDetailState;
import com.ss.android.ugc.aweme.sticker.prop.presenter.StickerPropDetailState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes22.dex */
public class ALambdaS36S0010000_28 extends Lambda implements Function1 {
    public final int $t;
    public boolean z0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S0010000_28(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS36S0010000_28 aLambdaS36S0010000_28, Object obj) {
        SoloKtvDetailState setState = (SoloKtvDetailState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new JediBooleanEvent(aLambdaS36S0010000_28.z0), setState.shareClickedEvent, setState.favoriteClickedEvent, setState.favoriteStateChangedEvent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS36S0010000_28 aLambdaS36S0010000_28, Object obj) {
        MovieDetailState setState = (MovieDetailState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.favoriteStateChangedEvent, setState.favoriteSuccessEvent, setState.creatorEntranceClickedEvent, new JediBooleanEvent(aLambdaS36S0010000_28.z0), setState.shareClickedEvent, setState.currentProfilePortraitData, setState.multiPortraitDataList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS36S0010000_28 aLambdaS36S0010000_28, Object obj) {
        int i;
        ViewGroup.MarginLayoutParams configMarginLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(configMarginLayoutParams, "$this$configMarginLayoutParams");
        if (aLambdaS36S0010000_28.z0) {
            i = 124;
        } else {
            i = 16;
        }
        configMarginLayoutParams.leftMargin = UnitUtils.dp2px(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS36S0010000_28 aLambdaS36S0010000_28, Object obj) {
        int i;
        ViewGroup.MarginLayoutParams configMarginLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(configMarginLayoutParams, "$this$configMarginLayoutParams");
        if (aLambdaS36S0010000_28.z0) {
            i = 124;
        } else {
            i = 16;
        }
        configMarginLayoutParams.leftMargin = UnitUtils.dp2px(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS36S0010000_28 aLambdaS36S0010000_28, Object obj) {
        int i;
        ViewGroup.MarginLayoutParams configMarginLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(configMarginLayoutParams, "$this$configMarginLayoutParams");
        if (aLambdaS36S0010000_28.z0) {
            i = 124;
        } else {
            i = 16;
        }
        configMarginLayoutParams.leftMargin = UnitUtils.dp2px(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS36S0010000_28 aLambdaS36S0010000_28, Object obj) {
        StickerPropDetailState setState = (StickerPropDetailState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new JediBooleanEvent(aLambdaS36S0010000_28.z0), setState.shareClickedEvent, setState.stickerMakerEntranceClickedEvent, setState.favoriteClickedEvent, setState.favoriteStateChangedEvent, setState.currentSelectedSticker, setState.currentProfilePortraitData, setState.multiPortraitDataList, setState.customButtonClickedEvent);
    }
}

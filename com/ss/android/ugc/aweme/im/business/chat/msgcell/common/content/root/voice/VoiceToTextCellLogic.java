package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.voice;

import X.C0MW7;
import X.C0MXR;
import X.C0MXW;
import X.C0MYS;
import X.C1704980uMP;
import X.C1751100vYn;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import androidx.core.content.ContextCompat;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS23S0010000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class VoiceToTextCellLogic extends AbsCellLogic<VoiceToTextState, VoiceToTextCellUI> {
    public final Lazy audioHelper$delegate;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    private final C1751100vYn getAudioHelper() {
        return (C1751100vYn) this.audioHelper$delegate.getValue();
    }

    public final int getBgRes() {
        if (getCellInteract().isWallpaperFinalSet()) {
            return R.drawable.im_bg_msg_card_wallpaper_mask_20;
        }
        return 0;
    }

    public final Drawable getIvDrawable() {
        Drawable drawableMutate;
        GradientDrawable gradientDrawable;
        boolean zLIZ = C0MW7.LIZ(getCurrentMessage(), isSelfMessage(), getSessionInfo());
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(getCurrentMessage().isSelf());
        if (zLIZ) {
            return c0mysLIZ.LJJIJIIJIL;
        }
        if (ABIMExperienceOptPart1.LJIILJJIL()) {
            Drawable drawable = ContextCompat.getDrawable(getContext(), c0mysLIZ.LJJIJIIJI);
            if (drawable != null) {
                drawableMutate = drawable.mutate();
            } else {
                drawableMutate = null;
            }
            if (!(drawableMutate instanceof GradientDrawable) || (gradientDrawable = (GradientDrawable) drawableMutate) == null) {
                return null;
            }
            gradientDrawable.setColor(ABIMExperienceOptPart1.LJIIIZ());
            return gradientDrawable;
        }
        return ContextCompat.getDrawable(getContext(), c0mysLIZ.LJJIJIIJI);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VoiceToTextCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.audioHelper$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 412));
    }

    public final void hideToTextButton(boolean z) {
        setState(new ALambdaS23S0010000_13(z, 20));
        C1751100vYn audioHelper = getAudioHelper();
        if (audioHelper != null) {
            audioHelper.LJII(getSplitData().LIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        setState(new ALambdaS897S0100000_13(this, 368));
    }
}

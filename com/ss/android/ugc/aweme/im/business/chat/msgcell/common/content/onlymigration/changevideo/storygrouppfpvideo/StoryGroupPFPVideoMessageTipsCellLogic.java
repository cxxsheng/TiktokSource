package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changevideo.storygrouppfpvideo;

import X.C0FF8;
import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import X.C527780Kg9;
import X.C568800MCl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NameCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changepicture.storygrouppfp.PFPMessageTipsCellLogic;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import java.util.List;
import kotlin.jvm.internal.ALambdaS35S2100000_13;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS64S1000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class StoryGroupPFPVideoMessageTipsCellLogic extends PFPMessageTipsCellLogic {
    public final C1704980uMP<C0MXR<? extends BaseContent>> params;
    public final ExchangeVideoContent storyVideoContent;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParams() {
        return this.params;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StoryGroupPFPVideoMessageTipsCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> params) {
        ExchangeVideoContent exchangeVideoContent;
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.params = params;
        T t2 = getSplitData().LIZIZ;
        if (t2 instanceof ExchangeVideoContent) {
            exchangeVideoContent = (ExchangeVideoContent) t2;
        } else {
            exchangeVideoContent = null;
        }
        this.storyVideoContent = exchangeVideoContent;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        boolean z;
        Long lValueOf;
        String strLJIIJJI;
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
        C527780Kg9 c527780Kg9LJ = GroupPFPHelper.LJ(getCurrentMessage());
        boolean zLJIIIZ = GroupPFPHelper.LJIIIZ(this.storyVideoContent);
        if (c527780Kg9LJ != null && c527780Kg9LJ.LIZIZ() == C568800MCl.LIZLLL()) {
            z = true;
        } else {
            z = false;
        }
        if (zLJIIIZ) {
            String strLJIIJJI2 = CommonExtKt.LJIIJJI(R.string.__res_0x7f114636);
            NameCellLogic nameCellLogic = (NameCellLogic) getCellInteract().LJIJI(NameCellLogic.class);
            if (nameCellLogic != null) {
                nameCellLogic.hideNameCell();
            }
            setState(new ALambdaS64S1000000_13(strLJIIJJI2, 9));
            return;
        }
        if (z) {
            if (getCurrentMessage().isSelf()) {
                strLJIIJJI = CommonExtKt.LJIIJJI(R.string.__res_0x7f114758);
            } else {
                strLJIIJJI = CommonExtKt.LJIIJJI(R.string.__res_0x7f114bac);
            }
            String strLJIIL = CommonExtKt.LJIIL(R.string.__res_0x7f11462a, strLJIIJJI);
            String strLJIIJJI3 = CommonExtKt.LJIIJJI(R.string.__res_0x7f114636);
            NameCellLogic nameCellLogic2 = (NameCellLogic) getCellInteract().LJIJI(NameCellLogic.class);
            if (nameCellLogic2 != null) {
                nameCellLogic2.hideNameCell();
            }
            setState(new ALambdaS35S2100000_13(strLJIIL, strLJIIJJI3, this, 3));
            return;
        }
        C0FF8 c0ff8 = new C0FF8();
        if (c527780Kg9LJ != null) {
            lValueOf = Long.valueOf(c527780Kg9LJ.LIZIZ());
        } else {
            lValueOf = null;
        }
        c0ff8.LIZ.LIZ = String.valueOf(lValueOf);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "changestoryiamge-bindUser";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS486S0200000_13(this, c527780Kg9LJ, 58));
    }
}

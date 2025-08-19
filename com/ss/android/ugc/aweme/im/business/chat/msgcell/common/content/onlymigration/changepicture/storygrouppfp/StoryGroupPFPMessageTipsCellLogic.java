package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changepicture.storygrouppfp;

import X.C0FF8;
import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import X.C527780Kg9;
import X.C568800MCl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NameCellLogic;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangePictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import java.util.List;
import kotlin.jvm.internal.ALambdaS35S2100000_13;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS64S1000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class StoryGroupPFPMessageTipsCellLogic extends PFPMessageTipsCellLogic {
    public final C1704980uMP<C0MXR<? extends BaseContent>> params;
    public final ExchangePictureContent storyPictureContent;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParams() {
        return this.params;
    }

    public final boolean isLocationMsg(ExchangePictureContent exchangePictureContent) {
        if (exchangePictureContent == null || !exchangePictureContent.isExchangeLocation()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StoryGroupPFPMessageTipsCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> params) {
        ExchangePictureContent exchangePictureContent;
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.params = params;
        T t2 = getSplitData().LIZIZ;
        if (t2 instanceof ExchangePictureContent) {
            exchangePictureContent = (ExchangePictureContent) t2;
        } else {
            exchangePictureContent = null;
        }
        this.storyPictureContent = exchangePictureContent;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        boolean z;
        Long lValueOf;
        String strLJIIJJI;
        String strLJIIJJI2;
        String strLJIIJJI3;
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
        C527780Kg9 c527780Kg9LJ = GroupPFPHelper.LJ(getCurrentMessage());
        boolean zLJIIIZ = GroupPFPHelper.LJIIIZ(this.storyPictureContent);
        if (c527780Kg9LJ != null && c527780Kg9LJ.LIZIZ() == C568800MCl.LIZLLL()) {
            z = true;
        } else {
            z = false;
        }
        if (zLJIIIZ) {
            Object[] objArr = new Object[1];
            if (isLocationMsg(this.storyPictureContent)) {
                strLJIIJJI3 = CommonExtKt.LJIIJJI(R.string.__res_0x7f113c38);
            } else {
                strLJIIJJI3 = CommonExtKt.LJIIJJI(R.string.__res_0x7f113c46);
            }
            objArr[0] = strLJIIJJI3;
            String strLJIIL = CommonExtKt.LJIIL(R.string.__res_0x7f114639, objArr);
            NameCellLogic nameCellLogic = (NameCellLogic) getCellInteract().LJIJI(NameCellLogic.class);
            if (nameCellLogic != null) {
                nameCellLogic.hideNameCell();
            }
            setState(new ALambdaS64S1000000_13(strLJIIL, 8));
            return;
        }
        if (z) {
            if (getCurrentMessage().isSelf()) {
                strLJIIJJI = CommonExtKt.LJIIJJI(R.string.__res_0x7f114758);
            } else {
                strLJIIJJI = CommonExtKt.LJIIJJI(R.string.__res_0x7f114bac);
            }
            String strLJIIL2 = CommonExtKt.LJIIL(R.string.__res_0x7f11462a, strLJIIJJI);
            Object[] objArr2 = new Object[1];
            if (isLocationMsg(this.storyPictureContent)) {
                strLJIIJJI2 = CommonExtKt.LJIIJJI(R.string.__res_0x7f113c38);
            } else {
                strLJIIJJI2 = CommonExtKt.LJIIJJI(R.string.__res_0x7f113c46);
            }
            objArr2[0] = strLJIIJJI2;
            String strLJIIL3 = CommonExtKt.LJIIL(R.string.__res_0x7f11463c, objArr2);
            NameCellLogic nameCellLogic2 = (NameCellLogic) getCellInteract().LJIJI(NameCellLogic.class);
            if (nameCellLogic2 != null) {
                nameCellLogic2.hideNameCell();
            }
            setState(new ALambdaS35S2100000_13(strLJIIL2, strLJIIL3, this, 1));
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
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS486S0200000_13(this, c527780Kg9LJ, 57));
    }
}

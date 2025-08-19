package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.bigcard;

import X.C0MF2;
import X.C0MKV;
import X.C1704980uMP;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABGroupCreateSuccessSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMSocialGroupCreateGuildSetting;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GroupCreateTitleCellLogic extends AbsCellLogic<BigCardTitleState, BigCardTitleCellUI> {
    public final C1704980uMP<C0MKV> param;

    public final C1704980uMP<C0MKV> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MKV getSplitData() {
        return (C0MKV) this.param.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        C0MF2 c0mf2;
        if (ConversationExtKt.LLJILLL(getConversation())) {
            c0mf2 = (C0MF2) IMSocialGroupCreateGuildSetting.LIZIZ.getValue();
        } else {
            c0mf2 = (C0MF2) ABGroupCreateSuccessSetting.LIZIZ.getValue();
        }
        getConversation();
        setState(new ALambdaS897S0100000_13(c0mf2, 236));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupCreateTitleCellLogic(C1704980uMP<C0MKV> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
    }
}

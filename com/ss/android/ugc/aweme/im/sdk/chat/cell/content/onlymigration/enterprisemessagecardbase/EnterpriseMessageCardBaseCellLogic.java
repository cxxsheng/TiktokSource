package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase;

import X.C0MXR;
import X.C1704980uMP;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class EnterpriseMessageCardBaseCellLogic<S extends EnterpriseMessageCardBaseState, H extends EnterpriseMessageCardBaseCellUI<S>> extends AbsCellLogic<S, H> {
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;

    public C1704980uMP<C0MXR<? extends BaseContent>> getParam$im_douyin_only_impl_release() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return getParam$im_douyin_only_impl_release().LIZIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EnterpriseMessageCardBaseCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
    }
}

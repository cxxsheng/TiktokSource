package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase;

import X.C0MXR;
import X.C1704980uMP;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseCustomerServiceBaseCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseCustomerServiceBaseState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class EnterpriseCustomerServiceBaseCellLogic<S extends EnterpriseCustomerServiceBaseState, H extends EnterpriseCustomerServiceBaseCellUI<S>> extends EnterpriseMessageCardBaseCellLogic<S, H> {
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseCellLogic
    public C1704980uMP<C0MXR<? extends BaseContent>> getParam$im_douyin_only_impl_release() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseCellLogic, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return getParam$im_douyin_only_impl_release().LIZIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EnterpriseCustomerServiceBaseCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
    }
}

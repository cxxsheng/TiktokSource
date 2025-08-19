package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text;

import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MessageEditManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MsgEditServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ItemCoverState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import java.util.List;
import kotlin.jvm.internal.ALambdaS83S0110000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes6.dex */
public final class EditBackgroundCellLogic extends AbsCellLogic<ItemCoverState, EditBackgroundCellUI> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty msgEditServiceLogic$delegate;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    private final MsgEditServiceLogic getMsgEditServiceLogic() {
        return (MsgEditServiceLogic) this.msgEditServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EditBackgroundCellLogic.class, "msgEditServiceLogic", "getMsgEditServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/feature/editmsg/MsgEditServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EditBackgroundCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.msgEditServiceLogic$delegate = getInjectionAware().LJI(this, MsgEditServiceLogic.class, null);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        MessageEditManager messageEditManagerLJIILLIIL;
        Message messageLJ;
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        MsgEditServiceLogic msgEditServiceLogic = getMsgEditServiceLogic();
        boolean z = false;
        if (msgEditServiceLogic != null && (messageEditManagerLJIILLIIL = msgEditServiceLogic.LJIILLIIL()) != null && (messageLJ = messageEditManagerLJIILLIIL.LJ()) != null && messageLJ.getMsgId() == getCurrentMessage().getMsgId()) {
            z = true;
        }
        setState(new ALambdaS83S0110000_13(z, this, 4));
    }
}

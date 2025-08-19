package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.dressbubble;

import X.C0MXR;
import X.C1704980uMP;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.dressbubble.DressUpCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes6.dex */
public class DressBubbleCellLogic<Y extends DressUpCellUI> extends AbsCellLogic<DressUpState, Y> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty dressBubbleServiceLogic$delegate;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        setState(new ALambdaS897S0100000_13(this, 233));
    }

    public final DressBubbleServiceLogic getDressBubbleServiceLogic() {
        return (DressBubbleServiceLogic) this.dressBubbleServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(DressBubbleCellLogic.class, "dressBubbleServiceLogic", "getDressBubbleServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/msgcell/common/basic/dressbubble/DressBubbleServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public final boolean canShow() {
        DressBubbleServiceLogic dressBubbleServiceLogic;
        if (getCurrentMessage().isSelf() || getCurrentMessage().getMsgId() == 0 || (dressBubbleServiceLogic = getDressBubbleServiceLogic()) == null || !dressBubbleServiceLogic.LJIILLIIL(getCurrentMessage())) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DressBubbleCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.dressBubbleServiceLogic$delegate = getInjectionAware().LJI(this, DressBubbleServiceLogic.class, null);
    }
}

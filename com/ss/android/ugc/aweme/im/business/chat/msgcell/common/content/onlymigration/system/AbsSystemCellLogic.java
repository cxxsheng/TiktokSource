package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.system;

import X.C0MXR;
import X.C1704980uMP;
import X.InterfaceC1710670uVa;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.AIChatStatusServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes6.dex */
public abstract class AbsSystemCellLogic<H extends InterfaceC1710670uVa<SystemState>> extends AbsCellLogic<SystemState, H> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty aiChatStatusServiceLogic$delegate;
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
        setState(new ALambdaS897S0100000_13(this, 338));
    }

    public final AIChatStatusServiceLogic getAiChatStatusServiceLogic() {
        return (AIChatStatusServiceLogic) this.aiChatStatusServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AbsSystemCellLogic.class, "aiChatStatusServiceLogic", "getAiChatStatusServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/msgcell/common/content/root/ai/AIChatStatusServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AbsSystemCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.aiChatStatusServiceLogic$delegate = getInjectionAware().LJI(this, AIChatStatusServiceLogic.class, null);
    }
}

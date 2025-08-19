package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C0FXG;
import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import X.C581020Mjp;
import Y.AObjectS151S0100000_13;
import androidx.lifecycle.LiveData;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIQuickAtApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.p025default.DefaultCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import java.util.List;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes6.dex */
public final class PetAIQuickAtCellLogic extends AbsCellLogic<PetAIAtState, PetAICellUI> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final Observer<Long> msgBtnIndexObserver;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;
    public final ReadOnlyProperty petAIQuickAtApi$delegate;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    public final PetAIQuickAtApi getPetAIQuickAtApi() {
        return (PetAIQuickAtApi) this.petAIQuickAtApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PetAIQuickAtCellLogic.class, "petAIQuickAtApi", "getPetAIQuickAtApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/petai/PetAIQuickAtApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void onDestroy() {
        LiveData<Long> showBtnMsgIndexLivedata;
        super.onDestroy();
        PetAIQuickAtApi petAIQuickAtApi = getPetAIQuickAtApi();
        if (petAIQuickAtApi != null && (showBtnMsgIndexLivedata = petAIQuickAtApi.getShowBtnMsgIndexLivedata()) != null) {
            showBtnMsgIndexLivedata.removeObserver(this.msgBtnIndexObserver);
        }
    }

    private final boolean canShow() {
        if (getCellInteract().LJIJI(DefaultCellLogic.class) != null) {
            return false;
        }
        StateHelper stateHelper = StateHelper.LIZ;
        SessionInfo sessionInfo = getSessionInfo();
        stateHelper.getClass();
        if (StateHelper.LJIILL(sessionInfo)) {
            return false;
        }
        C581020Mjp c581020Mjp = PetAIQuickAtApi.Companion;
        Message currentMessage = getCurrentMessage();
        c581020Mjp.getClass();
        if (!C581020Mjp.LIZ(currentMessage)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PetAIQuickAtCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.petAIQuickAtApi$delegate = getInjectionAware().LJI(this, PetAIQuickAtApi.class, null);
        this.msgBtnIndexObserver = new AObjectS151S0100000_13(this, 58);
    }

    public final boolean shouldShow(Long l, Long l2) {
        if (l == null || l2 == null || !Intrinsics.areEqual(l, l2)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        Long value;
        LiveData<Long> showBtnMsgIndexLivedata;
        LiveData<Long> showBtnMsgIndexLivedata2;
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (canShow()) {
            Long lValueOf = Long.valueOf(getCurrentMessage().getIndex());
            PetAIQuickAtApi petAIQuickAtApi = getPetAIQuickAtApi();
            if (petAIQuickAtApi != null && (showBtnMsgIndexLivedata2 = petAIQuickAtApi.getShowBtnMsgIndexLivedata()) != null) {
                value = showBtnMsgIndexLivedata2.getValue();
            } else {
                value = null;
            }
            booleanRef.element = shouldShow(lValueOf, value);
            PetAIQuickAtApi petAIQuickAtApi2 = getPetAIQuickAtApi();
            if (petAIQuickAtApi2 != null && (showBtnMsgIndexLivedata = petAIQuickAtApi2.getShowBtnMsgIndexLivedata()) != null) {
                C0FXG.LIZLLL(showBtnMsgIndexLivedata, getLifecycleOwner(), this.msgBtnIndexObserver);
            }
        }
        setState(new ALambdaS486S0200000_13(this, booleanRef, 54));
    }
}

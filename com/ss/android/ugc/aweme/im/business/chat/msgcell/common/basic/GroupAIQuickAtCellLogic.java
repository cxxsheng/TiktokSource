package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C0FXG;
import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import Y.AObjectS151S0100000_13;
import androidx.lifecycle.LiveData;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.business.chat.feature.groupai.GroupAIQuickAtApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.p025default.DefaultCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes6.dex */
public final class GroupAIQuickAtCellLogic extends AbsCellLogic<GroupAIAtState, GroupAICellUI> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty groupAIQuickAtApi$delegate;
    public final Observer<Long> msgBtnIndexObserver;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    public final GroupAIQuickAtApi getGroupAIQuickAtApi() {
        return (GroupAIQuickAtApi) this.groupAIQuickAtApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GroupAIQuickAtCellLogic.class, "groupAIQuickAtApi", "getGroupAIQuickAtApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/groupai/GroupAIQuickAtApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    private final boolean canShow() {
        if (getCellInteract().LJIJI(DefaultCellLogic.class) != null) {
            return false;
        }
        StateHelper stateHelper = StateHelper.LIZ;
        SessionInfo sessionInfo = getSessionInfo();
        stateHelper.getClass();
        return !StateHelper.LJIILL(sessionInfo);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void onDestroy() {
        LiveData<Long> showBtnMsgIndexLivedata;
        super.onDestroy();
        GroupAIQuickAtApi groupAIQuickAtApi = getGroupAIQuickAtApi();
        if (groupAIQuickAtApi != null && (showBtnMsgIndexLivedata = groupAIQuickAtApi.getShowBtnMsgIndexLivedata()) != null) {
            showBtnMsgIndexLivedata.removeObserver(this.msgBtnIndexObserver);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GroupAIQuickAtCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.groupAIQuickAtApi$delegate = getInjectionAware().LJI(this, GroupAIQuickAtApi.class, null);
        this.msgBtnIndexObserver = new AObjectS151S0100000_13(this, 55);
    }

    public final boolean shouldShow(Long l, Long l2, String str) {
        Long lValueOf;
        if (l == null || l2 == null || !Intrinsics.areEqual(l, l2)) {
            return false;
        }
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_AI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shouldShow true,msgIndex=");
        Message currentMessage = getCurrentMessage();
        if (currentMessage != null) {
            lValueOf = Long.valueOf(currentMessage.getIndex());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(" # ");
        sb.append(str);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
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
            GroupAIQuickAtApi groupAIQuickAtApi = getGroupAIQuickAtApi();
            if (groupAIQuickAtApi != null && (showBtnMsgIndexLivedata2 = groupAIQuickAtApi.getShowBtnMsgIndexLivedata()) != null) {
                value = showBtnMsgIndexLivedata2.getValue();
            } else {
                value = null;
            }
            booleanRef.element = shouldShow(lValueOf, value, "syncUpdateEnqueued");
            GroupAIQuickAtApi groupAIQuickAtApi2 = getGroupAIQuickAtApi();
            if (groupAIQuickAtApi2 != null && (showBtnMsgIndexLivedata = groupAIQuickAtApi2.getShowBtnMsgIndexLivedata()) != null) {
                C0FXG.LIZLLL(showBtnMsgIndexLivedata, getLifecycleOwner(), this.msgBtnIndexObserver);
            }
        }
        setState(new ALambdaS486S0200000_13(this, booleanRef, 51));
    }
}

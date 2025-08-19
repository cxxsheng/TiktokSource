package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text;

import X.C0FXG;
import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import Y.AObjectS171S0100000_34;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupMessageReplyServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS41S0010000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class AiMsgReplyCellLogic extends AbsCellLogic<AiMsgReplyState, AiMsgReplyCellUI> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public boolean canShowReplyBtn;
    public final ReadOnlyProperty groupChatReplyService$delegate;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;
    public final Observer<List<Long>> replyShowObserver;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    public final boolean canShow() {
        getCurrentMessage();
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void onDestroy() {
        super.onDestroy();
        unbindBottomReply();
    }

    private final GroupMessageReplyServiceLogic getGroupChatReplyService() {
        return (GroupMessageReplyServiceLogic) this.groupChatReplyService$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final void unbindBottomReply() {
        MutableLiveData<List<Long>> mutableLiveData;
        GroupMessageReplyServiceLogic groupChatReplyService = getGroupChatReplyService();
        if (groupChatReplyService != null && (mutableLiveData = groupChatReplyService.f) != null) {
            mutableLiveData.removeObserver(this.replyShowObserver);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        setState(new ALambdaS918S0100000_34(this, 614));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AiMsgReplyCellLogic.class, "groupChatReplyService", "getGroupChatReplyService()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/group/GroupMessageReplyServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public final void requestShowReplyBtn() {
        if (this.canShowReplyBtn) {
            setState(AFLambdaS392S0000000_34.get$arr$(182));
        } else {
            setState(AFLambdaS392S0000000_34.get$arr$(183));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public void onWallpaperChange(boolean z) {
        super.onWallpaperChange(z);
        setState(new ALambdaS41S0010000_34(z, 21));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AiMsgReplyCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.groupChatReplyService$delegate = getInjectionAware().LJI(this, GroupMessageReplyServiceLogic.class, null);
        this.replyShowObserver = new AObjectS171S0100000_34(this, 74);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        MutableLiveData<List<Long>> mutableLiveData;
        List<Long> value;
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.syncUpdateEnqueued(i, visitor, payload);
        boolean z = false;
        if (canShow()) {
            GroupMessageReplyServiceLogic groupChatReplyService = getGroupChatReplyService();
            if (groupChatReplyService != null) {
                mutableLiveData = groupChatReplyService.f;
                if (mutableLiveData != null && (value = mutableLiveData.getValue()) != null && value.contains(Long.valueOf(getCurrentMessage().getMsgId()))) {
                    z = true;
                }
            } else {
                mutableLiveData = null;
            }
            this.canShowReplyBtn = z;
            requestShowReplyBtn();
            if (mutableLiveData != null) {
                C0FXG.LIZLLL(mutableLiveData, getLifecycleOwner(), this.replyShowObserver);
                return;
            }
            return;
        }
        this.canShowReplyBtn = false;
        requestShowReplyBtn();
    }
}

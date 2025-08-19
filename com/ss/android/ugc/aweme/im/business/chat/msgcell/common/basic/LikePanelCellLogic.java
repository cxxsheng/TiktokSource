package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.AbstractC1707130uPs;
import X.C0LLM;
import X.C0MXR;
import X.C0MXW;
import X.C0UVH;
import X.C1704980uMP;
import X.C1706820uPN;
import X.C1706980uPd;
import X.C1707000uPf;
import X.C1707060uPl;
import X.C1707110uPq;
import X.C1707200uPz;
import X.C1731290v2q;
import X.C20456814uR;
import X.InterfaceC1449805fB;
import X.InterfaceC1702280uI3;
import X.InterfaceC1702290uI4;
import X.InterfaceC1702430uII;
import X.InterfaceC1706970uPc;
import Y.AObjectS171S0100000_34;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupMemberServiceLogic;
import com.ss.android.ugc.aweme.im.business.readedpage.hades.interactors.LikeClickInteractor;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class LikePanelCellLogic extends AbsCellLogic<LikePanelState, LikePanelCellUI> implements InterfaceC1706970uPc, InterfaceC1702280uI3, InterfaceC1702430uII {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final C1706980uPd elementFactory;
    public AbstractC1707130uPs hadesRoom;
    public final InterfaceC1449805fB likeAndReadJumpInteractor;
    public final LikeClickInteractor likeClickInteractor;
    public final ReadOnlyProperty listLogicApi$delegate;
    public C0UVH mHadesData;
    public boolean mLastShow;
    public final Lazy messageHandle$delegate;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;

    public boolean likePanelShowExpand(View view) {
        return false;
    }

    public void setScrollOnceFlag() {
    }

    public final AbstractC1707130uPs getHadesRoom() {
        return this.hadesRoom;
    }

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    public final void handleSingleClick() {
        this.likeClickInteractor.LJFF();
    }

    private final InterfaceC1702290uI4 getMessageHandle() {
        return (InterfaceC1702290uI4) this.messageHandle$delegate.getValue();
    }

    @Override // X.InterfaceC1702430uII
    public void forceHide() {
        setState(AFLambdaS392S0000000_34.get$arr$(141));
    }

    public final ListLogicApi getListLogicApi() {
        return (ListLogicApi) this.listLogicApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(LikePanelCellLogic.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    private final void beforeShow() {
        Set<Long> set = C1707000uPf.LIZ;
        C1707000uPf.LIZJ(getCurrentMessage());
        C0LLM.LIZ(getCurrentMessage(), getContext());
    }

    public C1706820uPN getSpotReadState() {
        ReadStateCellLogic readStateCellLogic = (ReadStateCellLogic) getCellInteract().LJIJI(ReadStateCellLogic.class);
        if (readStateCellLogic != null) {
            return readStateCellLogic.getCurrentReadState();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void onCreate() {
        super.onCreate();
        AbstractC1707130uPs abstractC1707130uPs = this.hadesRoom;
        GroupMemberServiceLogic groupMemberServiceLogic = abstractC1707130uPs.LJIIIIZZ;
        if (groupMemberServiceLogic != null) {
            groupMemberServiceLogic.d.observe((LifecycleOwner) groupMemberServiceLogic.getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(abstractC1707130uPs, 110));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        if (!CommonExtKt.LJJJLL(getCurrentMessage()) && !C1731290v2q.LJIIL(getCurrentMessage())) {
            AbstractC1707130uPs abstractC1707130uPs = this.hadesRoom;
            Message msg = getCurrentMessage();
            boolean zIsSelfMessage = isSelfMessage();
            BaseContent baseContent = (BaseContent) getSplitData().LIZIZ;
            abstractC1707130uPs.getClass();
            Intrinsics.checkNotNullParameter(msg, "msg");
            C20456814uR.LIZIZ(msg);
            abstractC1707130uPs.LJFF = false;
            abstractC1707130uPs.LJI(msg, baseContent, zIsSelfMessage);
            setState(new ALambdaS918S0100000_34(this, 544));
            return;
        }
        setState(new ALambdaS918S0100000_34(this, 543));
    }

    public final void tryShowLikeOrReadDialog(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.likeAndReadJumpInteractor.LIZ(null, "", from);
    }

    private final boolean checkCanShowGuide(boolean z) {
        if (z) {
            Set<Long> set = C1707000uPf.LIZ;
            if (C1707000uPf.LIZ(getCurrentMessage())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public Boolean needShow(long j) {
        C1706820uPN currentReadState;
        Message message;
        if (j <= 0) {
            return Boolean.FALSE;
        }
        if (!getSessionInfo().isGroupChat()) {
            return Boolean.FALSE;
        }
        ReadStateCellLogic readStateCellLogic = (ReadStateCellLogic) getCellInteract().LJIJI(ReadStateCellLogic.class);
        if (readStateCellLogic != null) {
            currentReadState = readStateCellLogic.getCurrentReadState();
        } else {
            currentReadState = null;
        }
        boolean z = false;
        if (currentReadState != null && (message = currentReadState.LIZ) != null && j == message.getMsgId()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LikePanelCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.elementFactory = new C1706980uPd();
        this.messageHandle$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 428));
        Context context = getContext();
        Intrinsics.checkNotNullParameter(context, "context");
        C1707200uPz c1707200uPz = new C1707200uPz(context, this);
        this.hadesRoom = c1707200uPz;
        Context itemContext = getContext();
        Intrinsics.checkNotNullParameter(itemContext, "itemContext");
        this.likeClickInteractor = new C1707060uPl(c1707200uPz, null, itemContext);
        Context context2 = getContext();
        AbstractC1707130uPs hadesRoom = this.hadesRoom;
        Intrinsics.checkNotNullParameter(context2, "context");
        Intrinsics.checkNotNullParameter(hadesRoom, "hadesRoom");
        this.likeAndReadJumpInteractor = new C1707110uPq(context2, hadesRoom, this);
        this.listLogicApi$delegate = getInjectionAware().LJI(this, ListLogicApi.class, null);
    }

    public final void handleDoubleClick(Float f, Float f2) {
        this.likeClickInteractor.LJ();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        String strLJFF;
        ListLogicApi listLogicApi;
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.syncUpdateEnqueued(i, visitor, payload);
        InterfaceC1702290uI4 messageHandle = getMessageHandle();
        if (messageHandle != null) {
            strLJFF = messageHandle.LJFF();
        } else {
            strLJFF = null;
        }
        boolean zEquals = TextUtils.equals(strLJFF, getCurrentMessage().getUuid());
        boolean z = false;
        if (!this.mLastShow && getStateReference().LIZ != 0 && i == visitor.getCount() - 1 && (listLogicApi = getListLogicApi()) != null && listLogicApi.getInBottom()) {
            getMainHandler().post(new Runnable() { // from class: X.0uPa
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ListLogicApi listLogicApi2 = this.a.getListLogicApi();
                    if (listLogicApi2 != null) {
                        listLogicApi2.scrollToBottom("read_state", true, null, -1);
                    }
                }
            });
        }
        if (getStateReference().LIZ != 0) {
            z = true;
        }
        this.mLastShow = z;
        if (checkCanShowGuide(zEquals)) {
            setState(AFLambdaS392S0000000_34.get$arr$(142));
        }
    }

    @Override // X.InterfaceC1702430uII
    public void refreshUI(C0UVH data, boolean z, boolean z2, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(data, "data");
        Set<Long> set = C1707000uPf.LIZ;
        if (C1707000uPf.LIZIZ(getCurrentMessage(), baseContent, z2) && !data.LIZIZ()) {
            beforeShow();
            this.mHadesData = data;
        } else {
            this.mHadesData = null;
        }
        setState(new ALambdaS918S0100000_34(this, 545));
    }
}

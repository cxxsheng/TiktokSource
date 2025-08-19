package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import X.C1706920uPX;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.readstate.ReadStateViewModelV2;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.media.IMOnceViewMsgHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS8S2101000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class OneSeeReadStateCellLogic extends AbsCellLogic<OneSeeReadStateState, OneSeeReadStateCellUI> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public boolean lastShow;
    public final ReadOnlyProperty listLogicApi$delegate;
    public final Function1<View, Unit> listener;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;
    public final Lazy readStateViewModelV2$delegate;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    private final ReadStateViewModelV2 getReadStateViewModelV2() {
        return (ReadStateViewModelV2) this.readStateViewModelV2$delegate.getValue();
    }

    public final ListLogicApi getListLogicApi() {
        return (ListLogicApi) this.listLogicApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(OneSeeReadStateCellLogic.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public final C1706920uPX getReadStateDs() {
        String uuid;
        Message message = getReadStateViewModelV2().Yk1().LIZ;
        if (message != null) {
            uuid = message.getUuid();
        } else {
            uuid = null;
        }
        if (!Intrinsics.areEqual(uuid, getCurrentMessage().getUuid())) {
            return null;
        }
        return getReadStateViewModelV2().Yk1();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() throws Resources.NotFoundException {
        boolean z;
        String string;
        int i;
        Lazy lazy = IMOnceViewMsgHelper.LIZ;
        int iLIZLLL = IMOnceViewMsgHelper.LIZLLL(getCurrentMessage());
        IMModuleTag iMModuleTag = IMModuleTag.READ_STATE_REFACTOR;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("readCount:");
        sb.append(iLIZLLL);
        sb.append(", msgid = ");
        sb.append(getCurrentMessage().getMsgId());
        sb.append('}');
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (getCurrentMessage().getExt().get("s:once_view_done") != null) {
            z = true;
        } else {
            z = false;
        }
        if (iLIZLLL == 0) {
            setState(AFLambdaS354S0000000_2.get$arr$(132));
            return;
        }
        if (z) {
            Context context = getContext();
            if (getSessionInfo().isGroupChat()) {
                i = R.string.__res_0x7f114718;
            } else if (ConversationExtKt.LLJJJ(getSessionInfo())) {
                i = R.string.__res_0x7f11471d;
            } else {
                i = R.string.__res_0x7f11471a;
            }
            string = context.getString(i);
        } else if (iLIZLLL <= 0 || !getSessionInfo().isGroupChat()) {
            string = "";
        } else {
            try {
                string = getContext().getResources().getString(R.string.__res_0x7f11471b, Integer.valueOf(iLIZLLL));
            } catch (Resources.NotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.bas1.OneSeeReadStateCellLogic", "asusta1", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            }
        }
        Intrinsics.checkNotNull(string);
        setState(new ALambdaS8S2101000_34(this, string, "", iLIZLLL, 0));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public OneSeeReadStateCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.readStateViewModelV2$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 430));
        this.listener = new ALambdaS918S0100000_34(this, 546);
        this.listLogicApi$delegate = getInjectionAware().LJI(this, ListLogicApi.class, null);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.syncUpdateEnqueued(i, visitor, payload);
        if (!this.lastShow && ((OneSeeReadStateState) getStateReference().LIZ).getReadCount() != 0 && Intrinsics.areEqual(getReadStateViewModelV2().Yk1().LIZ, getCurrentMessage())) {
            getMainHandler().post(new Runnable() { // from class: X.0uJp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ListLogicApi listLogicApi = this.a.getListLogicApi();
                    if (listLogicApi != null) {
                        listLogicApi.scrollToBottom("once_read_state", true, null, -1);
                    }
                }
            });
        }
    }
}

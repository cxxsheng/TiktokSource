package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.C0WJV;
import X.InterfaceC1728110uxi;
import android.app.Activity;
import android.content.Context;
import com.bytedance.im.core.model.ImMsgIndexEvent;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes6.dex */
public final class MessageIndexServiceLogic extends RipsServiceLogic {
    public final InterfaceC1728110uxi c;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessageIndexServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = ripsContext;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMsgJumpEvent(ImMsgIndexEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        IMLog2.LJIIJ(iMModuleTag, "onMsgJumpEvent start ", null);
        Message message = event.LIZ;
        Activity activityLJFF = C0WJV.LJFF((Context) getInjectionAware().get(Context.class, null));
        if (activityLJFF != null) {
            ListLogicApi listLogicApi = (ListLogicApi) RipsDslKt.getRipsService(activityLJFF, ListLogicApi.class, RipsScene.ChatRoom);
            if (listLogicApi == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("jumpToSpecifiedMsg fail ");
                sb.append(true);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                return;
            }
            IMLog2.LJIIJ(iMModuleTag, "jumpToSpecifiedMsg start", null);
            listLogicApi.jumpToSpecifiedMsg(message.getOrderIndex(), 0, true, null);
        }
    }
}

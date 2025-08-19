package com.ss.android.ugc.aweme.im.business.chat.feature.stranger;

import X.C1717330ugK;
import X.C1723450uqC;
import X.C1754050vdY;
import X.C514630K0c;
import X.InterfaceC1719600ujz;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.AnchorType;
import com.ss.android.ugc.aweme.im.business.chat.root.components.panel.ChatPopStrategy;
import com.ss.android.ugc.aweme.im.business.chat.root.components.panel.PopTipComponent;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes29.dex */
public final class StrangerCanSendPicComponent extends BaseImComponent implements InterfaceC1719600ujz {
    public final SingleSessionInfo g;
    public Conversation h;
    public Long i;
    public final MutableLiveData<Boolean> j;

    @Override // X.InterfaceC1719600ujz
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC1719600ujz
    public final String LJII() {
        return "可以向陌生人发图片了";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent
    public final void LJIILL() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1719600ujz
    public final AnchorType LIZLLL() {
        return AnchorType.MoreView;
    }

    @Override // X.InterfaceC1719600ujz
    public final int getPriority() {
        return ChatPopStrategy.StrangerCanSendPicture.getPriority();
    }

    @Override // X.InterfaceC1719600ujz
    public final void LJIIJJI() {
        C1754050vdY.LJ().LIZ.storeBoolean("key_stranger_can_send_pic_pop", true);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK
    public final void onDestroy() {
        super.onDestroy();
        PopTipComponent popTipComponent = (PopTipComponent) LJIILJJIL(PopTipComponent.class);
        if (popTipComponent != null) {
            popTipComponent.LJIJJ(this);
        }
    }

    @Override // X.InterfaceC1719600ujz
    public final C1717330ugK canShow() {
        boolean strangerCanSendPic = this.g.getStrangerCanSendPic();
        boolean z = false;
        boolean z2 = !C1754050vdY.LJ().LIZ.getBoolean("key_stranger_can_send_pic_pop", false);
        if (strangerCanSendPic && z2) {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canSendPic:");
        sb.append(strangerCanSendPic);
        sb.append(", hasNoPopRecord:");
        sb.append(z2);
        return new C1717330ugK(z, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK
    public final void onCreate() {
        Long longOrNull;
        Map<String, String> localExt;
        String str;
        super.onCreate();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.g.getConversationId());
        this.h = conversationLJII;
        if (conversationLJII != null && (localExt = conversationLJII.getLocalExt()) != null && (str = localExt.get("show_report_icon")) != null) {
            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
        } else {
            longOrNull = null;
        }
        this.i = longOrNull;
        PopTipComponent popTipComponent = (PopTipComponent) LJIILJJIL(PopTipComponent.class);
        if (popTipComponent != null) {
            popTipComponent.LJIJI(this);
        }
        this.j.observe(this, new C514630K0c(new ALambdaS918S0100000_34(this, 431)));
    }

    public StrangerCanSendPicComponent(SingleSessionInfo singleSession) {
        Intrinsics.checkNotNullParameter(singleSession, "singleSession");
        this.g = singleSession;
        this.j = new MutableLiveData<>(Boolean.FALSE);
    }

    public final void LJIJ(long j) {
        Map<String, String> localExt;
        this.i = Long.valueOf(j);
        Conversation conversation = this.h;
        if (conversation != null && (localExt = conversation.getLocalExt()) != null) {
            localExt.put("show_report_icon", String.valueOf(j));
            ConversationExtKt.LLLI(this.h, localExt);
        }
    }
}

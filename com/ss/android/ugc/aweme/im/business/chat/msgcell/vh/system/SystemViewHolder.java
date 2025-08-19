package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.system;

import X.C0MU0;
import X.C1702080uHj;
import X.C1729600v07;
import X.C1754270vdu;
import X.C1854550yFe;
import X.C581730Mky;
import X.InterfaceC1709500uTh;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.abtest.IMExperienceOpt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatListStillServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper;
import com.ss.android.ugc.aweme.im.widget.MsgTimeLayout;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.views.InterceptTouchLinearLayout;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS18S2200000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes6.dex */
public final class SystemViewHolder extends BasicViewHolder<C0MU0> {
    public View M4;
    public RemoteImageView N4;
    public TextView O4;
    public TextView P4;
    public String Q4;
    public final Lazy R4;
    public Conversation S4;
    public final AdapterController<Message> T4;
    public final TextView U4;
    public final InterceptTouchLinearLayout V4;
    public final ChatListStillServiceLogic W4;
    public View X4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean G3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean I2() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean K2() {
        C1754270vdu.LJFF().LJJIIJ();
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        TextView textView = this.U4;
        if (textView != null) {
            textView.setMaxWidth(k3() - (((int) textView.getContext().getResources().getDimension(R.dimen.__res_0x7f070649)) * 2));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void B3() {
        SystemContent systemContent;
        SystemContent.Key[] template;
        SystemContent.Key key;
        Map<String, String> extra;
        super.B3();
        BaseContent baseContent = this.C1;
        if (baseContent != null && baseContent.getType() == 114) {
            BaseContent baseContent2 = this.C1;
            if ((baseContent2 instanceof SystemContent) && (systemContent = (SystemContent) baseContent2) != null && (template = systemContent.getTemplate()) != null && (key = template[0]) != null && (extra = key.getExtra()) != null) {
                C1854550yFe.LLFZ(extra.get("conversation_id"), extra.get("uid"), extra.get("company_name"));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:222:0x04c2 A[PHI: r1
      0x04c2: PHI (r1v26 java.util.Map<java.lang.String, java.lang.String>) = (r1v23 java.util.Map<java.lang.String, java.lang.String>), (r1v30 java.util.Map<java.lang.String, java.lang.String>) binds: [B:226:0x04dc, B:221:0x04c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x055b  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0566  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0579  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x058b A[PHI: r22
      0x058b: PHI (r22v3 java.lang.String) = (r22v1 java.lang.String), (r22v5 java.lang.String) binds: [B:280:0x05ae, B:268:0x0587] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:271:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0595  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x05a9  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x05b0  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x05b2  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x05b6  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAttachedToWindow() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1898
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.system.SystemViewHolder.onAttachedToWindow():void");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final int a3(Message message) {
        if (message != null) {
            return 0;
        }
        return b3(2);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void L3(ChatRoomState chatRoomState) {
        boolean z;
        Intrinsics.checkNotNullParameter(chatRoomState, "chatRoomState");
        super.L3(chatRoomState);
        InterceptTouchLinearLayout interceptTouchLinearLayout = this.V4;
        if (interceptTouchLinearLayout != null) {
            if (chatRoomState != ChatRoomState.NORMAL) {
                z = true;
            } else {
                z = false;
            }
            interceptTouchLinearLayout.setIntercept(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void l4(C1702080uHj c1702080uHj) {
        super.l4(c1702080uHj);
        if (IMExperienceOpt.LIZ(9)) {
            MsgTimeLayout msgTimeLayout = this.u;
            if (msgTimeLayout != null) {
                msgTimeLayout.setTimeTvMarginBottom(12);
                return;
            }
            return;
        }
        MsgTimeLayout msgTimeLayout2 = this.u;
        if (msgTimeLayout2 == null) {
            return;
        }
        msgTimeLayout2.setTimeTvMarginBottom(14);
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onMessageQueried(C581730Mky event) {
        Object next;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ.isSameConversation(this.n4)) {
            TextView textView = this.U4;
            Message messageZ2 = Z2();
            Iterator<T> it = event.LIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (!C1729600v07.LJJJJIZL((Message) next)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            MessageViewHelper.LJIIJJI(textView, "msg", messageZ2);
            MessageViewHelper.LJIIJJI(textView, "last_non_system_msg", (Message) next);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SystemViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.R4 = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(itemView, 430));
        this.T4 = (AdapterController) InjectionViewModelKt.LIZJ(this, "DelegateAdapter");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rm0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.U4 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.V4 = (InterceptTouchLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.root_view);
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.W4 = (ChatListStillServiceLogic) RipsDslKt.getRipsService(context, ChatListStillServiceLogic.class, RipsScene.ChatRoom);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(Message message, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        C1754270vdu.LJFF().LJJIIJ();
        return super.P3(message, baseContent);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final int c3(Message message, boolean z) {
        int iIntValue;
        Integer num;
        if (message != null) {
            return d3(6);
        }
        int iD3 = d3(7);
        ChatListStillServiceLogic chatListStillServiceLogic = this.W4;
        if (chatListStillServiceLogic != null && (num = chatListStillServiceLogic.d) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        return iD3 + iIntValue;
    }

    public static Uri p4(Uri uri, String str) {
        if (!uri.isHierarchical()) {
            return uri;
        }
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Intrinsics.checkNotNullExpressionValue(builderClearQuery, "clearQuery(...)");
        for (String str2 : uri.getQueryParameterNames()) {
            if (!Intrinsics.areEqual(str2, "conversation_id")) {
                Iterator<String> it = uri.getQueryParameters(str2).iterator();
                while (it.hasNext()) {
                    builderClearQuery.appendQueryParameter(str2, it.next());
                }
            }
        }
        builderClearQuery.appendQueryParameter("conversation_id", str);
        Uri uriBuild = builderClearQuery.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    public static void o4(SystemViewHolder systemViewHolder, String str, Boolean bool) {
        SystemContent systemContent;
        systemViewHolder.getClass();
        Message messageZ2 = systemViewHolder.Z2();
        BaseContent baseContent = systemViewHolder.C1;
        if (baseContent instanceof SystemContent) {
            systemContent = (SystemContent) baseContent;
        } else {
            systemContent = null;
        }
        SystemNoticeMobHelper.LJFF(messageZ2, systemContent, new ALambdaS18S2200000_13(str, systemViewHolder, bool, "chat", 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:206:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x07a3  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0552 A[EDGE_INSN: B:348:0x0552->B:232:0x0552 BREAK  A[LOOP:0: B:212:0x0501->B:236:0x055f], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x021f  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx r18, int r19, java.util.List r20) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1987
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.system.SystemViewHolder.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
    }
}

package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textwelcome;

import X.C05I4;
import X.C0MXR;
import X.C1722340uoP;
import X.C571140MLl;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textwelcome.TextWelcomeCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.FixWidthFrameLayout;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextViewKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class TextWelcomeCellUI extends AbsCellUI<TextWelcomeState> {
    public TextContent content;
    public Message currentMessage;
    public boolean isSelfMessage;
    public C571140MLl itemData;
    public TextContent textContent;
    public IMMsgTextView textView;
    public final Lazy recyclerView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 399));
    public final Lazy textDyDrawableBg$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 400));

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    public final IMMsgTextView getTextView() {
        return this.textView;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    private final IMUser getMMine() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.y;
        }
        return null;
    }

    private final C1722340uoP getTextDyDrawableBg() {
        return (C1722340uoP) this.textDyDrawableBg$delegate.getValue();
    }

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    public final RecyclerView getRecyclerView() {
        return (RecyclerView) this.recyclerView$delegate.getValue();
    }

    private final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(TextWelcomeCellLogic.class);
        }
        return null;
    }

    public final void setTextView(IMMsgTextView iMMsgTextView) {
        this.textView = iMMsgTextView;
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
        getMHolderContext().setLongClickListener(new View.OnLongClickListener() { // from class: X.0MCM
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C0MCM.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C0MCM c0mcm, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c0mcm.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.textwelcome.TextWelcomeCellUI$onSetClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_textwelcome_TextWelcomeCellUI$onSetClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                IMMsgTextView textView = c0mcm.a.getTextView();
                if (textView != null) {
                    Message currentMessage = c0mcm.a.getCurrentMessage();
                    TextWelcomeCellUI textWelcomeCellUI = c0mcm.a;
                    IMMsgTextViewKt.LJIIIZ(textView, currentMessage, textWelcomeCellUI.textContent, textWelcomeCellUI.getMHolderContext(), false);
                }
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.textView = (IMMsgTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.xe8);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1d00, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((TextWelcomeState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(TextWelcomeState state, int i, List<? extends Object> payloads) {
        C0MXR<?> c0mxr;
        C571140MLl c571140MLl;
        FixWidthFrameLayout fixWidthFrameLayout;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C571140MLl) {
            c571140MLl = (C571140MLl) c0mxr;
        } else {
            c571140MLl = null;
        }
        this.itemData = c571140MLl;
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        TextContent textContent = this.content;
        if (textContent != null) {
            this.textContent = textContent;
            IMMsgTextView iMMsgTextView = this.textView;
            if (iMMsgTextView != null) {
                IMMsgTextViewKt.LJII(iMMsgTextView, getCurrentMessage(), textContent, false, false, this.isSelfMessage, null, null, 104);
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.c_b_res_0x7f0a1945);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof FixWidthFrameLayout) && (fixWidthFrameLayout = (FixWidthFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            fixWidthFrameLayout.setForceDoubleMargin(true);
        }
    }
}

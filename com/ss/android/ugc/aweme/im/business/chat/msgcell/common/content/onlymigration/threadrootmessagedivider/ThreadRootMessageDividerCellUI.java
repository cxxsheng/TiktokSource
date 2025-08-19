package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.threadrootmessagedivider;

import X.C05I4;
import X.C0MTB;
import X.C1740710vI2;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.group.api.exp.ImThreadConfigsSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.thread.ThreadRootMessageDividerContent;
import com.ss.android.ugc.aweme.views.InterceptTouchLinearLayout;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ThreadRootMessageDividerCellUI extends AbsCellUI<ThreadRootMessageDividerState> {
    public ThreadRootMessageDividerContent content;
    public Message currentMessage;
    public boolean isSelfMessage;
    public C0MTB itemData;
    public final Lazy textView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 402));
    public final Lazy rootView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 401));

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.hng;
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

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    public final InterceptTouchLinearLayout getRootView() {
        return (InterceptTouchLinearLayout) this.rootView$delegate.getValue();
    }

    public final TextView getTextView() {
        Object value = this.textView$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final boolean isWallpaperFinalSet() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ == null || !cellInteractLIZ.isWallpaperFinalSet()) {
            return false;
        }
        return true;
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
    }

    private final void updateWallpaperMask(Message message) {
        CellInteract cellInteractLIZ;
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        if (mHolderContext != null && (cellInteractLIZ = mHolderContext.LIZ()) != null && cellInteractLIZ.LJII(isWallpaperFinalSet())) {
            TextView textView = getTextView();
            if (textView != null) {
                textView.setBackgroundResource(R.drawable.im_bg_notice_msg_wallpaper);
            }
            TextView textView2 = getTextView();
            if (textView2 != null) {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getTextView().getContext(), R.color.__res_0x7f060f4e));
            }
        } else {
            TextView textView3 = getTextView();
            if (textView3 != null) {
                textView3.setBackgroundResource(0);
            }
            TextView textView4 = getTextView();
            if (textView4 != null) {
                textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getTextView().getContext(), R.color.__res_0x7f060198));
            }
        }
        int iDip2Px = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 2.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 8.0f);
        TextView textView5 = getTextView();
        if (textView5 != null) {
            textView5.setPadding(iDip2Px2, iDip2Px, iDip2Px2, iDip2Px);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d19a7, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((ThreadRootMessageDividerState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(ThreadRootMessageDividerState state, int i, List<? extends Object> payloads) {
        Object obj;
        Context context;
        CharSequence text;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        C0MTB c0mtb = null;
        if (cellInteractLIZ != null) {
            obj = cellInteractLIZ.b;
        } else {
            obj = null;
        }
        if (obj instanceof C0MTB) {
            c0mtb = (C0MTB) obj;
        }
        this.itemData = c0mtb;
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        updateWallpaperMask(getCurrentMessage());
        TextView textView = getTextView();
        if (textView != null && (context = textView.getContext()) != null && (text = context.getText(R.string.__res_0x7f114bba)) != null) {
            TextView textView2 = getTextView();
            String str = String.format(text.toString(), Arrays.copyOf(new Object[]{ImThreadConfigsSetting.LIZLLL()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView2.setText(str);
        }
    }
}

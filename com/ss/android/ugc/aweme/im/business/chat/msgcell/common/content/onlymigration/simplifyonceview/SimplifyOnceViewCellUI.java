package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.simplifyonceview;

import X.AbstractC1714740uc9;
import X.AbstractC558080Lnv;
import X.C05I4;
import X.C0MFG;
import X.C0MFH;
import X.C0MXR;
import X.C0MYS;
import X.C1722340uoP;
import X.C1748120vTz;
import X.C1748140vU1;
import X.C1748160vU3;
import X.C572130MPg;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.util.LruCache;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMfixOncePicTextMsgFlashSetting;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.simplifyonceview.SimplifyOnceViewState;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes6.dex */
public abstract class SimplifyOnceViewCellUI<S extends SimplifyOnceViewState> extends AbsCellUI<S> {
    public BaseContent content;
    public Message currentMessage;
    public ImageView icon;
    public boolean isSelfMessage;
    public SplitDataEx<? extends BaseContent> itemData;
    public C1722340uoP textDyDrawableBg;
    public TextView tvTip;
    public Drawable vecDrawable;
    public final Lazy messageModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 383));
    public final Lazy adapterController$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 382));
    public final Lazy textOnceViewManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 385));
    public final Lazy recyclerView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 384));

    public abstract AbstractC558080Lnv contentType();

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    public final BaseContent getContent() {
        return this.content;
    }

    public final Drawable getVecDrawable() {
        return this.vecDrawable;
    }

    public final boolean isSelfMessage() {
        return this.isSelfMessage;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        super.onDetachedFromWindow();
    }

    private final View getContainerView() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.dq0);
    }

    private final IMUser getMMine() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.y;
        }
        return null;
    }

    private final RecyclerView getRecyclerView() {
        return (RecyclerView) this.recyclerView$delegate.getValue();
    }

    private final C572130MPg getTextOnceViewManager() {
        return (C572130MPg) this.textOnceViewManager$delegate.getValue();
    }

    public final AdapterController<Message> getAdapterController() {
        return (AdapterController) this.adapterController$delegate.getValue();
    }

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    public final AbstractC1714740uc9 getMessageModel() {
        return (AbstractC1714740uc9) this.messageModel$delegate.getValue();
    }

    private final SplitDataEx<? extends BaseContent> getItem() {
        C0MXR<?> c0mxr;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        Intrinsics.checkNotNull(c0mxr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx<out com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent>");
        return (SplitDataEx) c0mxr;
    }

    private final void updateContentBg() {
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.isSelfMessage);
        TextView textView = this.tvTip;
        if (textView != null) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), c0mysLIZ.LIZLLL));
        }
    }

    public final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(SimplifyOnceViewCellLogic.class);
        }
        return null;
    }

    private final boolean isMsgBubbleRender() {
        Message msg;
        NinePatchDrawable ninePatchDrawableLIZJ;
        boolean zIsSelf;
        Message msg2;
        if (!((Boolean) IMfixOncePicTextMsgFlashSetting.LIZ.getValue()).booleanValue()) {
            return false;
        }
        S mState = getMState();
        if (mState != null && Intrinsics.areEqual(mState.getShowMsgBubble(), Boolean.TRUE)) {
            return true;
        }
        LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
        S mState2 = getMState();
        Message msg3 = null;
        if (mState2 != null) {
            msg = mState2.getMsg();
        } else {
            msg = null;
        }
        String strLJII = ChatBubbleHelper.LJII(msg);
        if (strLJII != null) {
            LruCache<String, NinePatchDrawable> lruCache2 = C1748160vU3.LIZ;
            S mState3 = getMState();
            if (mState3 != null && (msg2 = mState3.getMsg()) != null) {
                zIsSelf = msg2.isSelf();
            } else {
                zIsSelf = false;
            }
            ninePatchDrawableLIZJ = C1748160vU3.LIZJ(strLJII, zIsSelf);
        } else {
            ninePatchDrawableLIZJ = null;
        }
        S mState4 = getMState();
        if (mState4 != null) {
            msg3 = mState4.getMsg();
        }
        if (IMExtensionsKt.isNonNullOrEmpty(ChatBubbleHelper.LJFF(msg3)) && ninePatchDrawableLIZJ != null) {
            return true;
        }
        return false;
    }

    private final void bindContentColor() {
        int i;
        LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
        Integer numLJI = ChatBubbleHelper.LJI(getCurrentMessage());
        if (numLJI != null) {
            S mState = getMState();
            int i2 = 0;
            if (mState != null && Intrinsics.areEqual(mState.getShowMsgBubble(), Boolean.TRUE)) {
                TextView textView = this.tvTip;
                if (textView != null) {
                    textView.setTextColor(numLJI.intValue());
                }
                TextView textView2 = this.tvTip;
                if (textView2 != null) {
                    IMViewExtKt.LJIIIIZZ(textView2, 0);
                }
                ImageView imageView = this.icon;
                if (imageView != null) {
                    IMViewExtKt.LIZJ(imageView, 0);
                }
                ImageView imageView2 = this.icon;
                if (imageView2 != null) {
                    imageView2.setImageDrawable(getIconDrawable(numLJI.intValue()));
                }
                Keva keva = C1748120vTz.LIZ;
                String strLJII = ChatBubbleHelper.LJII(getCurrentMessage());
                if (strLJII == null) {
                    strLJII = "";
                }
                Rect rectLIZ = C1748120vTz.LIZ(strLJII, getCurrentMessage().isSelf());
                View containerView = getContainerView();
                if (containerView != null) {
                    int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 43, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 22, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    if (rectLIZ != null) {
                        i = rectLIZ.top;
                    } else {
                        i = 0;
                    }
                    int i3 = iRoundToInt2 + i;
                    if (rectLIZ != null) {
                        i2 = rectLIZ.bottom;
                    }
                    IMViewExtKt.LIZIZ(containerView, Math.max(iRoundToInt, i3 + i2));
                }
            }
        }
    }

    private final void resetItemViewLayoutParams() {
        if (isMsgBubbleRender()) {
            TextView textView = this.tvTip;
            if (textView != null) {
                IMViewExtKt.LJIIIIZZ(textView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            ImageView imageView = this.icon;
            if (imageView != null) {
                IMViewExtKt.LIZJ(imageView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                return;
            }
            return;
        }
        TextView textView2 = this.tvTip;
        if (textView2 != null) {
            IMViewExtKt.LJIIIIZZ(textView2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        ImageView imageView2 = this.icon;
        if (imageView2 != null) {
            IMViewExtKt.LIZJ(imageView2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        IMViewExtKt.LIZIZ(getContainerView(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 43, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public final void setContent(BaseContent baseContent) {
        this.content = baseContent;
    }

    public final void setSelfMessage(boolean z) {
        this.isSelfMessage = z;
    }

    public final void setVecDrawable(Drawable drawable) {
        this.vecDrawable = drawable;
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
    }

    public final boolean isGroupChat(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
            return true;
        }
        return false;
    }

    private final Drawable getIconDrawable(int i) {
        if (this.vecDrawable == null) {
            this.vecDrawable = VectorDrawableCompat.create(getItemView().getContext().getResources(), R.drawable.im_ic_chat_once_see_svg, getItemView().getContext().getTheme());
        }
        Drawable drawable = this.vecDrawable;
        if (drawable != null) {
            drawable.setTint(i);
        }
        return this.vecDrawable;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.textDyDrawableBg = new C1722340uoP(getRecyclerView(), getItemView(), this.tvTip);
        this.icon = (ImageView) bindView(R.id.icon);
        this.tvTip = (TextView) bindView(R.id.yfk);
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS950S0100000_13 aLambdaS950S0100000_13 = new ALambdaS950S0100000_13(this, 53);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS950S0100000_13));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d19d6, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((SimplifyOnceViewCellUI<S>) c05i4, i, (List<? extends Object>) list);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBindState(S r10, int r11, java.util.List<? extends java.lang.Object> r12) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.simplifyonceview.SimplifyOnceViewCellUI.onBindState(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.simplifyonceview.SimplifyOnceViewState, int, java.util.List):void");
    }
}

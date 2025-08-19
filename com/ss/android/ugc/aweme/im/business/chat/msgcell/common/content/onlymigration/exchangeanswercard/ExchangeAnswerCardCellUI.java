package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.exchangeanswercard;

import X.C05I4;
import X.C0MFG;
import X.C0MFH;
import X.C0MU9;
import X.C1723450uqC;
import X.C1729600v07;
import X.C1740710vI2;
import X.C1849320y7D;
import X.C1865690yXc;
import X.C1866710yZG;
import X.C555440Ljf;
import X.C559630LqQ;
import X.C574720MZf;
import X.C574730MZg;
import X.InterfaceC559030LpS;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.root.strategy.StrategyConfigManager;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImExchangeAnswerSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeAnswerContent;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.AnswerTrans;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.AnswerTransList;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.BackgroundInfo;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.ImResUtilKt;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes6.dex */
public final class ExchangeAnswerCardCellUI extends AbsCellUI<ExchangeAnswerCardState> {
    public static final C574720MZf Companion = new Object() { // from class: X.0MZf
    };
    public final Lazy adapterController$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 339));
    public SmartImageView cardBg;
    public DmtTextView confirmBtn;
    public ExchangeAnswerContent content;
    public Message currentMessage;
    public Boolean inviteBtnShowed;
    public boolean isSelfMessage;
    public C0MU9 itemData;
    public DmtTextView questionTv;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    private final AdapterController<Message> getAdapterController() {
        return (AdapterController) this.adapterController$delegate.getValue();
    }

    private final IMUser getMMine() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.y;
        }
        return null;
    }

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    public final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(ExchangeAnswerCardCellLogic.class);
        }
        return null;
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

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onLockStatusUpdate(C574730MZg event) {
        C0MU9 c0mu9;
        Conversation conversationLJII;
        ExchangeAnswerContent exchangeAnswerContent;
        Intrinsics.checkNotNullParameter(event, "event");
        SessionInfo mSessionInfo = getMSessionInfo();
        if (mSessionInfo != null && mSessionInfo.isSameConversation(event.LIZ) && (c0mu9 = this.itemData) != null && (conversationLJII = C1723450uqC.LIZ().LJII(c0mu9.LIZ.getConversationId())) != null && conversationLJII.isGroupChat() && (exchangeAnswerContent = (ExchangeAnswerContent) c0mu9.LIZIZ) != null) {
            bindBtnText(exchangeAnswerContent, c0mu9.LIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        View contentView = getMHolderContext().getContentView();
        if (contentView == null) {
            contentView = getItemView();
        }
        this.questionTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.k5c);
        this.confirmBtn = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.k5b);
        this.cardBg = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.k5a);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void logOnlyOnceWhenAttachToWindow(Message message) {
        String singleChatFromUserId;
        Intrinsics.checkNotNullParameter(message, "message");
        super.logOnlyOnceWhenAttachToWindow(message);
        if (Intrinsics.areEqual(this.inviteBtnShowed, Boolean.TRUE)) {
            InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
            SessionInfo mSessionInfo = getMSessionInfo();
            if (mSessionInfo != null) {
                singleChatFromUserId = mSessionInfo.getSingleChatFromUserId();
            } else {
                singleChatFromUserId = null;
            }
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJJIFFI("to_user_id", singleChatFromUserId);
            c1849320y7D.LJJIFFI("chat_type", "private");
            c1849320y7D.LJJIFFI("event_type", "show");
            C1866710yZG.LJFF("chat_exchange_answer_quick_forward", c1849320y7D.builder());
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1955, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    private final void bindBtnText(ExchangeAnswerContent exchangeAnswerContent, Message message) {
        String strLIZ;
        int type = exchangeAnswerContent.getType();
        if ((type == 11800 || type == 11801) && C1729600v07.LJIJJ(message, exchangeAnswerContent)) {
            strLIZ = exchangeAnswerContent.getAnswer();
        } else {
            strLIZ = ImExchangeAnswerSetting.LIZ();
        }
        if (strLIZ == null) {
            strLIZ = "";
        }
        DmtTextView dmtTextView = this.confirmBtn;
        if (dmtTextView != null) {
            if (calculateTextViewLines(strLIZ, dmtTextView.getPaint(), UExKt.LIZIZ(112)) > 1) {
                int iLIZIZ = UExKt.LIZIZ(12);
                dmtTextView.setPadding(dmtTextView.getPaddingLeft(), iLIZIZ, dmtTextView.getPaddingRight(), iLIZIZ);
            } else {
                int iDip2Px = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 15.5f);
                dmtTextView.setPadding(dmtTextView.getPaddingLeft(), iDip2Px, dmtTextView.getPaddingRight(), iDip2Px);
            }
            dmtTextView.setText(strLIZ);
        }
    }

    private final String findBgUrlById(Message message, ExchangeAnswerContent exchangeAnswerContent) {
        AnswerTransList answerTransList;
        List<AnswerTrans> listLIZ;
        String strLIZ = message.getLocalExt().get("exchange_answer_card_bg_url");
        String str = strLIZ;
        if (str == null || str.length() == 0) {
            IBusinessData iBusinessDataLJIIJ = StrategyConfigManager.LJIIJ(StrategyConfigManager.a, "answer_trans", null, 14);
            if ((iBusinessDataLJIIJ instanceof AnswerTransList) && (answerTransList = (AnswerTransList) iBusinessDataLJIIJ) != null && (listLIZ = answerTransList.LIZ()) != null) {
                Iterator<T> it = listLIZ.iterator();
                while (it.hasNext()) {
                    List<BackgroundInfo> listLIZIZ = ((AnswerTrans) it.next()).LIZIZ();
                    if (listLIZIZ != null) {
                        for (BackgroundInfo backgroundInfo : listLIZIZ) {
                            if (Intrinsics.areEqual(backgroundInfo.getId(), exchangeAnswerContent.getBgId()) && backgroundInfo.LIZ() != null) {
                                strLIZ = backgroundInfo.LIZ();
                                Map<String, String> localExt = message.getLocalExt();
                                Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                                localExt.put("exchange_answer_card_bg_url", backgroundInfo.LIZ());
                            }
                        }
                    }
                }
            }
        }
        return strLIZ;
    }

    private final void showCardBg(ExchangeAnswerContent exchangeAnswerContent, Message message) {
        int color;
        AhaUtil.Companion.getClass();
        float fLIZ = C1865690yXc.LIZ(12.0f);
        if (exchangeAnswerContent.getBgId() != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(fLIZ);
            try {
                String bgColor = exchangeAnswerContent.getBgColor();
                if (bgColor != null) {
                    color = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bgColor)).intValue();
                } else {
                    color = ImResUtilKt.getColor(R.color.__res_0x7f060f44);
                }
                gradientDrawable.setColor(color);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.exchangeanswercard.ExchangeAnswerCardCellUI", "showCardBg", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.i("showCardBg e: " + e);
            }
            String strFindBgUrlById = findBgUrlById(message, exchangeAnswerContent);
            if (strFindBgUrlById == null) {
                SmartImageView smartImageView = this.cardBg;
                if (smartImageView != null) {
                    smartImageView.setImageDrawable(gradientDrawable);
                    return;
                }
                return;
            }
            SmartImageView smartImageView2 = this.cardBg;
            if (smartImageView2 != null) {
                smartImageView2.setBackgroundColor(0);
            }
            C555440Ljf c555440Ljf = new C555440Ljf(this.cardBg);
            c555440Ljf.LIZ("cause_ExchangeAnswerCardViewHolder");
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            builderNewBuilder.cornersRadius(fLIZ);
            CircleOptions circleOptionsBuild = builderNewBuilder.build();
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LJJ = circleOptionsBuild;
            frescoLoadParams.LJJIIJ = gradientDrawable;
            frescoLoadParams.LJJIIZ = gradientDrawable;
            frescoLoadParams.LIZLLL = strFindBgUrlById;
            ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
            return;
        }
        try {
            String bgColor2 = exchangeAnswerContent.getBgColor();
            if (bgColor2 != null) {
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bgColor2);
                SmartImageView smartImageView3 = this.cardBg;
                if (smartImageView3 != null) {
                    GradientDrawable gradientDrawable2 = new GradientDrawable();
                    gradientDrawable2.setCornerRadius(fLIZ);
                    gradientDrawable2.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                    smartImageView3.setImageDrawable(gradientDrawable2);
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.exchangeanswercard.ExchangeAnswerCardCellUI", "showCardBg", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.i("showCardBg2 e: " + e2);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((ExchangeAnswerCardState) c05i4, i, (List<? extends Object>) list);
    }

    private final int calculateTextViewLines(String str, TextPaint textPaint, int i) {
        try {
            return new StaticLayout(str, textPaint, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getLineCount();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.exchangeanswercard.ExchangeAnswerCardCellUI", "cal2tevlin2", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJFF("calculateTextViewLines error", false, false, false, 14);
            return 1;
        }
    }

    public void onBindState(ExchangeAnswerCardState state, int i, List<? extends Object> payloads) {
        Object obj;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        C0MU9 c0mu9 = null;
        if (cellInteractLIZ != null) {
            obj = cellInteractLIZ.b;
        } else {
            obj = null;
        }
        if (obj instanceof C0MU9) {
            c0mu9 = (C0MU9) obj;
        }
        this.itemData = c0mu9;
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS950S0100000_13 aLambdaS950S0100000_13 = new ALambdaS950S0100000_13(this, 28);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS950S0100000_13));
        ExchangeAnswerContent exchangeAnswerContent = this.content;
        if (exchangeAnswerContent != null) {
            DmtTextView dmtTextView = this.questionTv;
            if (dmtTextView != null) {
                dmtTextView.setText(exchangeAnswerContent.getQuestion());
            }
            bindBtnText(exchangeAnswerContent, getCurrentMessage());
            showCardBg(exchangeAnswerContent, getCurrentMessage());
        }
    }
}

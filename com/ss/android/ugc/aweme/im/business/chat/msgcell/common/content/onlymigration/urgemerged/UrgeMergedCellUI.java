package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.urgemerged;

import O.O;
import X.C05I4;
import X.C0MXR;
import X.C0MYS;
import X.C1705480uND;
import X.C1717520ugd;
import X.C1722340uoP;
import X.C573420MUf;
import Y.ACListenerS40S0100000_2;
import Y.AObserverS264S0100000_34;
import android.content.Context;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.GroupRole;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.urge.UrgeLeaveContent;
import com.ss.android.ugc.aweme.im.business.group.fansgroup.viewmodel.UrgeInfoViewModel;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.sdk.widget.RichTextSpanInterceptNoTextView;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class UrgeMergedCellUI extends AbsCellUI<UrgeMergedState> {
    public DmtTextView actionTv;
    public UrgeLeaveContent content;
    public RichTextSpanInterceptNoTextView contentTv;
    public Message currentMessage;
    public boolean isGroupOwner;
    public boolean isSelfMessage;
    public C573420MUf itemData;
    public DmtTextView titleTv;
    public UrgeInfoViewModel viewModel;
    public final String TAG = "UrgeMergedViewHolder";
    public final Lazy mRecyclerView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 453));
    public final Lazy dynamicGradientDrawable$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 452));
    public final Observer<Integer> observerStatus = new AObserverS264S0100000_34(this, 8);
    public final Observer<String> observerUrgeId = new AObserverS264S0100000_34(this, 9);
    public final Observer<Long> observerCreateTime = new AObserverS264S0100000_34(this, 6);
    public final Observer<Boolean> observerSelfUrged = new AObserverS264S0100000_34(this, 7);

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    public final RichTextSpanInterceptNoTextView getContentTv() {
        return this.contentTv;
    }

    public final DmtTextView getTitleTv() {
        return this.titleTv;
    }

    public final UrgeInfoViewModel getViewModel() {
        return this.viewModel;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    private final C1722340uoP getDynamicGradientDrawable() {
        return (C1722340uoP) this.dynamicGradientDrawable$delegate.getValue();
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

    public final RecyclerView getMRecyclerView() {
        return (RecyclerView) this.mRecyclerView$delegate.getValue();
    }

    private final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(UrgeMergedCellLogic.class);
        }
        return null;
    }

    public final void hideActionTv() {
        DmtTextView dmtTextView = this.actionTv;
        if (dmtTextView != null && dmtTextView.getVisibility() == 0) {
            DmtTextView dmtTextView2 = this.actionTv;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(4);
            }
            DmtTextView dmtTextView3 = this.titleTv;
            if (dmtTextView3 != null) {
                UrgeLeaveContent urgeLeaveContent = this.content;
                String indexText = null;
                if ((urgeLeaveContent instanceof UrgeLeaveContent) && urgeLeaveContent != null) {
                    indexText = urgeLeaveContent.getIndexText();
                }
                dmtTextView3.setText(indexText);
            }
        }
    }

    private final void showActionTv() {
        String indexText;
        new StringBuilder();
        UrgeLeaveContent urgeLeaveContent = this.content;
        String string = null;
        if ((urgeLeaveContent instanceof UrgeLeaveContent) && urgeLeaveContent != null) {
            indexText = urgeLeaveContent.getIndexText();
        } else {
            indexText = null;
        }
        DmtTextView dmtTextView = this.titleTv;
        if (dmtTextView != null) {
            dmtTextView.setText(O.C(indexText, " ·"));
        }
        DmtTextView dmtTextView2 = this.actionTv;
        if (dmtTextView2 != null) {
            dmtTextView2.setVisibility(0);
        }
        if (!this.isGroupOwner) {
            DmtTextView dmtTextView3 = this.actionTv;
            if (dmtTextView3 != null) {
                Context context = getItemView().getContext();
                if (context != null) {
                    string = context.getString(R.string.__res_0x7f114c7d);
                }
                dmtTextView3.setText(string);
            }
        } else {
            DmtTextView dmtTextView4 = this.actionTv;
            if (dmtTextView4 != null) {
                Context context2 = getItemView().getContext();
                if (context2 != null) {
                    string = context2.getString(R.string.__res_0x7f114c94);
                }
                dmtTextView4.setText(string);
            }
        }
        UrgeInfoViewModel urgeInfoViewModel = this.viewModel;
        if (urgeInfoViewModel != null) {
            urgeInfoViewModel.dl1(getCurrentMessage().getMsgId(), this.isGroupOwner);
        }
        DmtTextView dmtTextView5 = this.actionTv;
        if (dmtTextView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView5, new ACListenerS40S0100000_2(this, 2421));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        UrgeInfoViewModel urgeInfoViewModel;
        MutableLiveData<Boolean> mutableLiveDataZk1;
        MutableLiveData<Long> mutableLiveDataYk1;
        MutableLiveData<Integer> mutableLiveDataAl1;
        MutableLiveData<String> mutableLiveDataBl1;
        super.onAttachedToWindow();
        UrgeInfoViewModel urgeInfoViewModel2 = this.viewModel;
        if (urgeInfoViewModel2 != null && (mutableLiveDataBl1 = urgeInfoViewModel2.bl1()) != null) {
            Context context = getItemView().getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            mutableLiveDataBl1.observe((ComponentActivity) context, this.observerUrgeId);
        }
        UrgeInfoViewModel urgeInfoViewModel3 = this.viewModel;
        if (urgeInfoViewModel3 != null && (mutableLiveDataAl1 = urgeInfoViewModel3.al1()) != null) {
            Context context2 = getItemView().getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            mutableLiveDataAl1.observe((ComponentActivity) context2, this.observerStatus);
        }
        UrgeInfoViewModel urgeInfoViewModel4 = this.viewModel;
        if (urgeInfoViewModel4 != null && (mutableLiveDataYk1 = urgeInfoViewModel4.Yk1()) != null) {
            Context context3 = getItemView().getContext();
            Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            mutableLiveDataYk1.observe((ComponentActivity) context3, this.observerCreateTime);
        }
        if (!this.isGroupOwner && (urgeInfoViewModel = this.viewModel) != null && (mutableLiveDataZk1 = urgeInfoViewModel.Zk1()) != null) {
            Context context4 = getItemView().getContext();
            Intrinsics.checkNotNull(context4, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            mutableLiveDataZk1.observe((ComponentActivity) context4, this.observerSelfUrged);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        UrgeInfoViewModel urgeInfoViewModel;
        MutableLiveData<Boolean> mutableLiveDataZk1;
        MutableLiveData<Long> mutableLiveDataYk1;
        MutableLiveData<Integer> mutableLiveDataAl1;
        MutableLiveData<String> mutableLiveDataBl1;
        super.onDetachedFromWindow();
        UrgeInfoViewModel urgeInfoViewModel2 = this.viewModel;
        if (urgeInfoViewModel2 != null && (mutableLiveDataBl1 = urgeInfoViewModel2.bl1()) != null) {
            mutableLiveDataBl1.removeObserver(this.observerUrgeId);
        }
        UrgeInfoViewModel urgeInfoViewModel3 = this.viewModel;
        if (urgeInfoViewModel3 != null && (mutableLiveDataAl1 = urgeInfoViewModel3.al1()) != null) {
            mutableLiveDataAl1.removeObserver(this.observerStatus);
        }
        UrgeInfoViewModel urgeInfoViewModel4 = this.viewModel;
        if (urgeInfoViewModel4 != null && (mutableLiveDataYk1 = urgeInfoViewModel4.Yk1()) != null) {
            mutableLiveDataYk1.removeObserver(this.observerCreateTime);
        }
        if (!this.isGroupOwner && (urgeInfoViewModel = this.viewModel) != null && (mutableLiveDataZk1 = urgeInfoViewModel.Zk1()) != null) {
            mutableLiveDataZk1.removeObserver(this.observerSelfUrged);
        }
    }

    private final void setActionTvInner() {
        long jLongValue;
        MutableLiveData<Long> mutableLiveDataYk1;
        MutableLiveData<Long> mutableLiveDataYk12;
        MutableLiveData<Long> mutableLiveDataYk13;
        Long value;
        DmtTextView dmtTextView = this.actionTv;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(8);
        }
        UrgeInfoViewModel urgeInfoViewModel = this.viewModel;
        long createdAt = 0;
        if (urgeInfoViewModel != null && (mutableLiveDataYk13 = urgeInfoViewModel.Yk1()) != null && (value = mutableLiveDataYk13.getValue()) != null) {
            jLongValue = value.longValue();
        } else {
            jLongValue = 0;
        }
        Long lValueOf = null;
        if (jLongValue == 0) {
            showActionTv();
            UrgeInfoViewModel urgeInfoViewModel2 = this.viewModel;
            if (urgeInfoViewModel2 != null && (mutableLiveDataYk12 = urgeInfoViewModel2.Yk1()) != null) {
                Message currentMessage = getCurrentMessage();
                if (currentMessage != null) {
                    lValueOf = Long.valueOf(currentMessage.getCreatedAt());
                }
                mutableLiveDataYk12.setValue(lValueOf);
                return;
            }
            return;
        }
        Message currentMessage2 = getCurrentMessage();
        if (currentMessage2 != null && currentMessage2.getCreatedAt() == jLongValue) {
            showActionTv();
            return;
        }
        Message currentMessage3 = getCurrentMessage();
        if (currentMessage3 != null) {
            createdAt = currentMessage3.getCreatedAt();
        }
        if (createdAt > jLongValue) {
            showActionTv();
            UrgeInfoViewModel urgeInfoViewModel3 = this.viewModel;
            if (urgeInfoViewModel3 == null || (mutableLiveDataYk1 = urgeInfoViewModel3.Yk1()) == null) {
                return;
            }
            Message currentMessage4 = getCurrentMessage();
            if (currentMessage4 != null) {
                lValueOf = Long.valueOf(currentMessage4.getCreatedAt());
            }
            mutableLiveDataYk1.setValue(lValueOf);
            return;
        }
        hideActionTv();
    }

    public final void setActionTvStatus() {
        boolean zBooleanValue;
        Long lValueOf;
        Long lValueOf2;
        UrgeInfoViewModel urgeInfoViewModel;
        Message currentMessage;
        MutableLiveData<Boolean> mutableLiveDataZk1;
        Boolean value;
        UrgeInfoViewModel urgeInfoViewModel2 = this.viewModel;
        if (urgeInfoViewModel2 != null && (mutableLiveDataZk1 = urgeInfoViewModel2.Zk1()) != null && (value = mutableLiveDataZk1.getValue()) != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = true;
        }
        if (!this.isGroupOwner) {
            if (zBooleanValue) {
                return;
            }
            if ((getMSessionInfo() instanceof GroupSessionInfo) && (currentMessage = getCurrentMessage()) != null) {
                SessionInfo mSessionInfo = getMSessionInfo();
                Intrinsics.checkNotNull(mSessionInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo");
                if (((GroupSessionInfo) mSessionInfo).getGroupOwnerId() == currentMessage.getSender()) {
                    return;
                }
            }
        }
        UrgeInfoViewModel urgeInfoViewModel3 = this.viewModel;
        String urgeCycleId = null;
        if (urgeInfoViewModel3 != null) {
            lValueOf = Long.valueOf(urgeInfoViewModel3.a);
        } else {
            lValueOf = null;
        }
        Message currentMessage2 = getCurrentMessage();
        if (currentMessage2 != null) {
            lValueOf2 = Long.valueOf(currentMessage2.getMsgId());
        } else {
            lValueOf2 = null;
        }
        if (!Intrinsics.areEqual(lValueOf, lValueOf2) && (urgeInfoViewModel = this.viewModel) != null) {
            UrgeLeaveContent urgeLeaveContent = this.content;
            if ((urgeLeaveContent instanceof UrgeLeaveContent) && urgeLeaveContent != null) {
                urgeCycleId = urgeLeaveContent.getUrgeCycleId();
            }
            if (urgeInfoViewModel.cl1(urgeCycleId)) {
                setActionTvInner();
            }
        }
    }

    public final void setContentTv(RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView) {
        this.contentTv = richTextSpanInterceptNoTextView;
    }

    public final void setTitleTv(DmtTextView dmtTextView) {
        this.titleTv = dmtTextView;
    }

    public final void setViewModel(UrgeInfoViewModel urgeInfoViewModel) {
        this.viewModel = urgeInfoViewModel;
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView;
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        Context context = getItemView().getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.viewModel = C1705480uND.LIZ((FragmentActivity) context);
        View contentView = getMHolderContext().getContentView();
        DmtTextView dmtTextView = null;
        if (contentView != null) {
            richTextSpanInterceptNoTextView = (RichTextSpanInterceptNoTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.d_0_res_0x7f0a2066);
        } else {
            richTextSpanInterceptNoTextView = null;
        }
        this.contentTv = richTextSpanInterceptNoTextView;
        View contentView2 = getMHolderContext().getContentView();
        if (contentView2 != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView2, R.id.vz6);
        }
        this.titleTv = dmtTextView;
        this.actionTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.u0);
    }

    private final void updateContentBg(Message message) {
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.isSelfMessage);
        C573420MUf c573420MUf = this.itemData;
        if (c573420MUf != null && c573420MUf.LIZIZ()) {
            if (getDynamicGradientDrawable() != null) {
                View contentView = getMHolderContext().getContentView();
                if (contentView != null) {
                    contentView.setBackground(getDynamicGradientDrawable());
                }
            } else {
                View contentView2 = getMHolderContext().getContentView();
                if (contentView2 != null) {
                    contentView2.setBackgroundResource(c0mysLIZ.LIZ);
                }
            }
            RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView = this.contentTv;
            if (richTextSpanInterceptNoTextView != null) {
                richTextSpanInterceptNoTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), c0mysLIZ.LIZLLL));
            }
            DmtTextView dmtTextView = this.titleTv;
            if (dmtTextView != null) {
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), c0mysLIZ.LJ));
                return;
            }
            return;
        }
        if (CommonExtKt.LJIILL(message)) {
            View contentView3 = getMHolderContext().getContentView();
            if (contentView3 != null) {
                contentView3.setBackgroundResource(c0mysLIZ.LJJIIJ);
            }
            RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView2 = this.contentTv;
            if (richTextSpanInterceptNoTextView2 != null) {
                richTextSpanInterceptNoTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), c0mysLIZ.LJJIII));
            }
            DmtTextView dmtTextView2 = this.titleTv;
            if (dmtTextView2 == null) {
                return;
            }
            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), c0mysLIZ.LJJIIJZLJL));
            return;
        }
        View contentView4 = getMHolderContext().getContentView();
        if (contentView4 != null) {
            contentView4.setBackgroundResource(c0mysLIZ.LIZ);
        }
        RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView3 = this.contentTv;
        if (richTextSpanInterceptNoTextView3 != null) {
            richTextSpanInterceptNoTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), c0mysLIZ.LIZLLL));
        }
        DmtTextView dmtTextView3 = this.titleTv;
        if (dmtTextView3 == null) {
            return;
        }
        dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), c0mysLIZ.LJ));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1a5e, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((UrgeMergedState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(UrgeMergedState state, int i, List<? extends Object> payloads) {
        C0MXR<?> c0mxr;
        C573420MUf c573420MUf;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C573420MUf) {
            c573420MUf = (C573420MUf) c0mxr;
        } else {
            c573420MUf = null;
        }
        this.itemData = c573420MUf;
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        updateContentBg(getCurrentMessage());
        UrgeLeaveContent urgeLeaveContent = this.content;
        boolean z = true;
        if (urgeLeaveContent != null) {
            RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView = this.contentTv;
            if (richTextSpanInterceptNoTextView != null && Integer.valueOf(richTextSpanInterceptNoTextView.getCurrentTextColor()) != null) {
                C573420MUf c573420MUf2 = this.itemData;
                if (c573420MUf2 != null && c573420MUf2.LIZIZ()) {
                    RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView2 = this.contentTv;
                    if (richTextSpanInterceptNoTextView2 != null) {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = richTextSpanInterceptNoTextView2.getCurrentTextColor();
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = -1;
                    }
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f0601f2);
                }
                SpannableString spannableStringLIZIZ = C1717520ugd.LIZIZ(getItemView().getContext(), iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, urgeLeaveContent.getText(), urgeLeaveContent.getRichTextInfos());
                RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView3 = this.contentTv;
                if (richTextSpanInterceptNoTextView3 != null) {
                    richTextSpanInterceptNoTextView3.setText(spannableStringLIZIZ);
                }
            }
            String text = urgeLeaveContent.getText();
            if (text == null) {
                text = "";
            }
            if (text.length() < Constants.LIZLLL) {
                EmojiViewHelper.LJII(this.contentTv, "UrgeViewHolder.bindCommon", "chat_room_msg");
            }
            DmtTextView dmtTextView = this.titleTv;
            if (dmtTextView != null) {
                dmtTextView.setText(urgeLeaveContent.getIndexText());
            }
        }
        C573420MUf c573420MUf3 = this.itemData;
        if (c573420MUf3 != null && !c573420MUf3.LIZIZ()) {
            if (getMSessionInfo() instanceof GroupSessionInfo) {
                SessionInfo mSessionInfo = getMSessionInfo();
                Intrinsics.checkNotNull(mSessionInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo");
                if (((GroupSessionInfo) mSessionInfo).getGroupRole() != GroupRole.OWNER.getValue()) {
                    z = false;
                }
                this.isGroupOwner = z;
            }
            setActionTvStatus();
            return;
        }
        DmtTextView dmtTextView2 = this.actionTv;
        if (dmtTextView2 == null) {
            return;
        }
        dmtTextView2.setVisibility(4);
    }
}

package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.groupquestioninvite;

import X.C05I4;
import X.C0MWH;
import X.C0MWJ;
import X.C0MWK;
import X.C0MYS;
import X.C2234501CQz;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.abtest.ImGroupAQSetting;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GroupQuestionInviteCellUI extends AbsCellUI<GroupQuestionInviteState> {
    public static final C0MWJ Companion = new Object() { // from class: X.0MWJ
    };
    public DuxTextView des;
    public RemoteImageView icon;
    public DuxTextView title;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    private final void setOnClickListener(Message message) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMMyView(), new ACListenerS40S0100000_2(message, 2413));
    }

    private final void updateDesColor(Message message) {
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(message.isSelf());
        DuxTextView duxTextView = this.des;
        if (duxTextView != null) {
            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), c0mysLIZ.LJIIL));
        }
    }

    private final void updateContentBg(Message message) {
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(message.isSelf());
        getMMyView().setBackgroundResource(c0mysLIZ.LJIIJ);
        DuxTextView duxTextView = this.title;
        if (duxTextView != null) {
            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), c0mysLIZ.LJIIJJI));
        }
        updateDesColor(message);
    }

    private final void updateDes(Message message) {
        DuxTextView duxTextView = this.des;
        if (duxTextView != null) {
            duxTextView.setText(getItemView().getContext().getString(R.string.__res_0x7f11409b));
        }
        DuxTextView duxTextView2 = this.des;
        if (duxTextView2 != null) {
            duxTextView2.setVisibility(0);
        }
        updateDesColor(message);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.icon = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.icon_iv);
        this.title = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.vz6);
        this.des = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.fw7);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d1962, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((GroupQuestionInviteState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(GroupQuestionInviteState state, int i, List<? extends Object> payloads) {
        RemoteImageView remoteImageView;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Message message = state.getMessage();
        if (message == null) {
            return;
        }
        updateContentBg(message);
        C0MWK c0mwk = (C0MWK) ImGroupAQSetting.LIZIZ.getValue();
        if (c0mwk == null) {
            c0mwk = ImGroupAQSetting.LIZ;
        }
        String strLIZ = c0mwk.LIZ();
        if (!TextUtils.isEmpty(strLIZ) && (remoteImageView = this.icon) != null) {
            C0MWH.LIZ(remoteImageView, strLIZ, "GroupQuestionInviteCellHolder");
        }
        DuxTextView duxTextView = this.title;
        if (duxTextView != null) {
            duxTextView.setText(getItemView().getContext().getString(R.string.__res_0x7f11409c));
        }
        updateDes(message);
        setOnClickListener(message);
    }
}

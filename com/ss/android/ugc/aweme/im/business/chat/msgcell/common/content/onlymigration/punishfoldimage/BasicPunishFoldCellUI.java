package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.punishfoldimage;

import X.C05I4;
import X.C0MFH;
import X.C0MYS;
import X.C1732510v4o;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public abstract class BasicPunishFoldCellUI extends BasicMediaCellUI<BasicPunishFoldState> {
    public BaseContent content;
    public ViewGroup contentLayout;
    public DuxTextView descTv;
    public C1732510v4o invalidHolder;
    public final View.OnLongClickListener longClickListener = new View.OnLongClickListener() { // from class: X.0BDW
        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                return LIZ(this, view);
            }
            OperateMonitor.onLongClick(view, C0BDW.class.getName());
            return LIZ(this, view);
        }

        public static boolean LIZ(C0BDW c0bdw, View view) {
            String simpleName;
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",3,");
                    sb.append(c0bdw.toString());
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.punishfoldimage.BasicPunishFoldCellUI$longClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_punishfoldimage_BasicPunishFoldCellUI$longClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
            }
            CellInteract cellInteractLIZ = c0bdw.a.getMHolderContext().LIZ();
            if (cellInteractLIZ != null) {
                Intrinsics.checkNotNull(view);
                cellInteractLIZ.LJJJJJ(view);
            }
            if (Boolean.TRUE != null) {
                return true;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }
    };
    public SmartImageView pictureIv;

    public abstract void bindNormal(BasicPunishFoldState basicPunishFoldState, int i, List<? extends Object> list);

    public abstract void handleContentClick(View view, SessionInfo sessionInfo);

    public final BaseContent getContent() {
        return this.content;
    }

    public final DuxTextView getDescTv() {
        DuxTextView duxTextView = this.descTv;
        if (duxTextView != null) {
            return duxTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("descTv");
        return null;
    }

    public final C1732510v4o getInvalidHolder() {
        C1732510v4o c1732510v4o = this.invalidHolder;
        if (c1732510v4o != null) {
            return c1732510v4o;
        }
        Intrinsics.throwUninitializedPropertyAccessException("invalidHolder");
        return null;
    }

    public final SmartImageView getPictureIv() {
        SmartImageView smartImageView = this.pictureIv;
        if (smartImageView != null) {
            return smartImageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pictureIv");
        return null;
    }

    private final void setupClickListener() {
        getMHolderContext().LIZLLL(new C0MFH() { // from class: X.0MXQ
            @Override // X.C0MFH
            public final void LJI(View view, SessionInfo sessionInfo) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                this.a.handleContentClick(view, sessionInfo);
            }
        });
        C1732510v4o.LIZLLL(getInvalidHolder(), getItemView(), this.longClickListener);
    }

    public final void updateContentBg() {
        StateHelper stateHelper = StateHelper.LIZ;
        SessionInfo sessionInfo = getSessionInfo();
        Intrinsics.checkNotNull(sessionInfo);
        Message message = getMessage();
        Intrinsics.checkNotNull(message);
        Message message2 = getMessage();
        Intrinsics.checkNotNull(message2);
        boolean zIsSelf = message2.isSelf();
        stateHelper.getClass();
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(StateHelper.LJIILJJIL(message, zIsSelf, sessionInfo));
        getDescTv().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), c0mysLIZ.LIZLLL));
        ViewGroup viewGroup = this.contentLayout;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentLayout");
            viewGroup = null;
        }
        viewGroup.setBackgroundResource(c0mysLIZ.LIZ);
    }

    public final void setContent(BaseContent baseContent) {
        this.content = baseContent;
    }

    private final void bindCracked(BasicPunishFoldState basicPunishFoldState) {
        bindCracked(getPictureIv(), basicPunishFoldState);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
        setupClickListener();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.content_layout);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.contentLayout = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.laq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.pictureIv = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.lap);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.descTv = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        C1732510v4o c1732510v4o = new C1732510v4o();
        c1732510v4o.LJIIIZ = false;
        this.invalidHolder = c1732510v4o;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((BasicPunishFoldState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(BasicPunishFoldState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        setMessage(state.getMessage());
        setSessionInfo(state.getSessionInfo());
        this.content = state.getContent();
        Message message = getMessage();
        if (message == null) {
            return;
        }
        updateContentBg();
        getInvalidHolder().LIZ(getItemView(), message, this.content, payloads);
        if (CommonExtKt.LJJJLL(message)) {
            bindCracked(state);
        } else {
            bindNormal(state, i, payloads);
        }
    }
}

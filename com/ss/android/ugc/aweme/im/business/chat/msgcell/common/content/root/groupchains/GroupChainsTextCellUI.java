package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupchains;

import X.C05I4;
import X.C1435805cv;
import X.C1743720vMt;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupchains.GroupChainsTextCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupchains.GroupChainsTextState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.FixWidthFrameLayout;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextViewKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupChainsContent;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GroupChainsTextCellUI extends AbsCellUI<GroupChainsTextState> {
    public Message lastMsg;
    public final View.OnLongClickListener onLongClickListener = new View.OnLongClickListener() { // from class: X.0MCR
        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                return LIZ(this, view);
            }
            OperateMonitor.onLongClick(view, C0MCR.class.getName());
            return LIZ(this, view);
        }

        public static boolean LIZ(C0MCR c0mcr, View view) {
            GroupChainsTextCellUI groupChainsTextCellUI;
            IMMsgTextView iMMsgTextView;
            String simpleName;
            CharSequence text = null;
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",3,");
                    sb.append(c0mcr.toString());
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.gro68.GroupChainsTextCellUI$onLongClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_root_groupchains_GroupChainsTextCellUI$onLongClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
            }
            GroupChainsTextState mState = c0mcr.a.getMState();
            if (mState != null) {
                text = mState.getText();
            }
            if (!TextUtils.isEmpty(text) && (iMMsgTextView = (groupChainsTextCellUI = c0mcr.a).textView) != null) {
                IMMsgTextViewKt.LJIIIZ(iMMsgTextView, groupChainsTextCellUI.lastMsg, groupChainsTextCellUI.textContent, groupChainsTextCellUI.getMHolderContext(), false);
            }
            if (Boolean.TRUE != null) {
                return true;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }
    };
    public GroupChainsContent textContent;
    public ViewGroup textContentContainer;
    public IMMsgTextView textView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_d_res_0x7f0a1947;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710750uVi
    public boolean isContentCell() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    private final void setLongClickListener() {
        getMHolderContext().setLongClickListener(this.onLongClickListener);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        IMMsgTextView iMMsgTextView = this.textView;
        if (iMMsgTextView != null) {
            iMMsgTextView.LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
        setLongClickListener();
    }

    private final int getMaxWidth(boolean z) {
        int iLIZ = C1743720vMt.LIZ(0, getMHolderContext().getContext(), true);
        int iLJI = ZoomUtils.LJI(getMHolderContext().getContext(), 83);
        if (z) {
            return iLIZ - iLJI;
        }
        return iLIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewReuse(View newItemView) {
        Intrinsics.checkNotNullParameter(newItemView, "newItemView");
        super.onViewReuse(newItemView);
        setLongClickListener();
        IMMsgTextView iMMsgTextView = this.textView;
        if (iMMsgTextView != null) {
            iMMsgTextView.r = false;
            iMMsgTextView.LIZ();
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ViewGroup viewGroup = this.textContentContainer;
        IMMsgTextView iMMsgTextView = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textContentContainer");
            viewGroup = null;
        }
        IMMsgTextView iMMsgTextView2 = (IMMsgTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.content_layout);
        if (iMMsgTextView2 != null) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            iMMsgTextView = iMMsgTextView2;
        }
        this.textView = iMMsgTextView;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d195f, itemView, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.textContentContainer = viewGroup;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textContentContainer");
            return null;
        }
        return viewGroup;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((GroupChainsTextState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(GroupChainsTextState state, int i, List<? extends Object> payloads) {
        FixWidthFrameLayout fixWidthFrameLayout;
        View view;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        this.lastMsg = state.getMsg();
        this.textContent = state.getContent();
        IMMsgTextView iMMsgTextView = this.textView;
        if (iMMsgTextView != null) {
            iMMsgTextView.setMaxWidthPx(getMaxWidth(state.isJoinShow()));
            iMMsgTextView.setTextColor(state.getTextColor());
            iMMsgTextView.setText(state.getText());
        }
        ViewGroup viewGroup = this.textContentContainer;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textContentContainer");
            viewGroup = null;
        }
        Object parent = viewGroup.getParent();
        if ((parent instanceof View) && (view = (View) parent) != null) {
            C1435805cv.LIZIZ(view, String.valueOf(state.getText()));
        }
        View contentView = getMHolderContext().getContentView();
        if ((contentView instanceof FixWidthFrameLayout) && (fixWidthFrameLayout = (FixWidthFrameLayout) contentView) != null) {
            fixWidthFrameLayout.setForceDoubleMargin(true);
        }
    }
}

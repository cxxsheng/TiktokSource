package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text;

import X.C05I4;
import X.C581050Mjs;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AIMsgGenarateSourceCellUI extends AbsCellUI<AIMsgGenerateSourceState> {
    public C581050Mjs msgGenerateSourceView;
    public ViewStub viewStub;

    private final void unbindBottomReply() {
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.k4b;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        unbindBottomReply();
    }

    private final void hideMsgSource() {
        C581050Mjs c581050Mjs = this.msgGenerateSourceView;
        if (c581050Mjs != null) {
            c581050Mjs.setVisibility(8);
        }
    }

    private final void showMsgGenerateSource(AIMsgGenerateSourceState aIMsgGenerateSourceState) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        C581050Mjs c581050Mjs;
        View parentView;
        if (this.msgGenerateSourceView == null) {
            ViewStub viewStub = this.viewStub;
            if (viewStub == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewStub");
                viewStub = null;
            }
            this.msgGenerateSourceView = new C581050Mjs(viewStub, getMHolderContext().getContext());
        }
        if (aIMsgGenerateSourceState.getMsg() != null && (c581050Mjs = this.msgGenerateSourceView) != null) {
            Message msg = aIMsgGenerateSourceState.getMsg();
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (c581050Mjs.getParentView() != null && (parentView = c581050Mjs.getParentView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(parentView, new View.OnClickListener() { // from class: X.04jO
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1221104jO.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1221104jO viewOnClickListenerC1221104jO, View view) {
                        String simpleName;
                        viewOnClickListenerC1221104jO.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1221104jO.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.tex.AIMsgGenerateSourceView$bind$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_root_text_AIMsgGenerateSourceView$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        }
        C581050Mjs c581050Mjs2 = this.msgGenerateSourceView;
        if (c581050Mjs2 != null) {
            c581050Mjs2.setVisibility(0);
        }
        C581050Mjs c581050Mjs3 = this.msgGenerateSourceView;
        if (c581050Mjs3 != null) {
            CellInteract cellInteractLIZ = getMHolderContext().LIZ();
            if (cellInteractLIZ != null && cellInteractLIZ.LJJJJLI()) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c581050Mjs3.a, R.color.__res_0x7f060097);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c581050Mjs3.a, R.color.__res_0x7f060187);
            }
            DuxTextView duxTextView = c581050Mjs3.b;
            if (duxTextView != null) {
                duxTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        ViewStub viewStub = new ViewStub(context);
        this.viewStub = viewStub;
        viewStub.setLayoutResource(R.layout.__res_0x7f0d1a74);
        ViewStub viewStub2 = this.viewStub;
        if (viewStub2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewStub");
            return null;
        }
        return viewStub2;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((AIMsgGenerateSourceState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(AIMsgGenerateSourceState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (state.getCanShow()) {
            showMsgGenerateSource(state);
        } else {
            hideMsgSource();
        }
    }
}

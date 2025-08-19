package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text;

import X.C05I4;
import X.C098S;
import X.C0XNL;
import X.C1723450uqC;
import X.C1838840xqJ;
import X.C1854630yFm;
import X.C831790WdK;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.im.infra.utils.IMExtKt$tryCatch$1;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class TextBottomMoreCellUI extends StubCellUI<TextBottomMoreState> {
    public DmtTextView mTvMore;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.wu__res_0x7f0a9576;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public int getStubLayoutRes() {
        return R.layout.__res_0x7f0d19e5;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public void onStubViewCreated() {
        DmtTextView dmtTextView;
        View mMyView = getMMyView();
        if (mMyView instanceof DmtTextView) {
            dmtTextView = (DmtTextView) mMyView;
        } else {
            dmtTextView = null;
        }
        this.mTvMore = dmtTextView;
    }

    public final void mobClick(TextBottomMoreState textBottomMoreState) {
        Message msg = textBottomMoreState.getMsg();
        if (msg == null) {
            return;
        }
        C1854630yFm.LJ(Boolean.TRUE, String.valueOf(textBottomMoreState.getType()), msg);
        C1838840xqJ.LIZIZ.LJII().LJII(C1723450uqC.LIZ().LJII(msg.getConversationId()));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((TextBottomMoreState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(final TextBottomMoreState state, int i, List<? extends Object> payloads) {
        Boolean boolValueOf;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (state.getShow()) {
            inflate();
            Message msg = state.getMsg();
            if (msg != null) {
                boolValueOf = Boolean.valueOf(msg.isSelf());
            } else {
                boolValueOf = null;
            }
            if (C098S.LIZIZ(boolValueOf)) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getMMyView().getContext(), R.color.white);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getMMyView().getContext(), R.color.__res_0x7f0601f2);
            }
            DmtTextView dmtTextView = this.mTvMore;
            if (dmtTextView != null) {
                dmtTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
            Drawable drawableLIZ = C831790WdK.LIZ(getMMyView().getContext(), R.drawable.__res_0x7f082a00, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            DmtTextView dmtTextView2 = this.mTvMore;
            if (dmtTextView2 != null) {
                dmtTextView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawableLIZ, (Drawable) null);
            }
            DmtTextView dmtTextView3 = this.mTvMore;
            if (dmtTextView3 != null) {
                dmtTextView3.setVisibility(0);
            }
            DmtTextView dmtTextView4 = this.mTvMore;
            if (dmtTextView4 != null) {
                dmtTextView4.setText(state.getText());
            }
            DmtTextView dmtTextView5 = this.mTvMore;
            if (dmtTextView5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView5, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextBottomMoreCellUI.onBindState.1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, AnonymousClass1.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(AnonymousClass1 anonymousClass1, View view) {
                        String simpleName;
                        anonymousClass1.getClass();
                        IMExtKt.LJIJJLI(new ALambdaS845S0100000_14(TextBottomMoreCellUI.this, 918), (IMExtKt$tryCatch$1) new Function1<Exception, Unit>() { // from class: com.im.infra.utils.IMExtKt$tryCatch$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                                Exception e = exc;
                                Intrinsics.checkNotNullParameter(e, "e");
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                return Unit.INSTANCE;
                            }
                        });
                        DmtTextView dmtTextView6 = TextBottomMoreCellUI.this.mTvMore;
                        if (dmtTextView6 != null) {
                            final TextBottomMoreState textBottomMoreState = state;
                            TimonTransmit.android_view_View_postDelayed(dmtTextView6, new Runnable() { // from class: X.0MCV
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C1726060uuP.LIZJ(textBottomMoreState.getSchema(), "group_assistant_ai_res_detail", "smart_router");
                                }
                            }, 100L);
                        }
                        TextBottomMoreCellUI.this.mobClick(state);
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(anonymousClass1.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.tex.TextBottomMoreCellUI$onBindState$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_root_text_TextBottomMoreCellUI$onBindState$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                return;
            }
            return;
        }
        DmtTextView dmtTextView6 = this.mTvMore;
        if (dmtTextView6 == null) {
            return;
        }
        dmtTextView6.setVisibility(8);
    }
}

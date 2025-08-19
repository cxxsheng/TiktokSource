package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.readstate.oncesee;

import X.C0MYD;
import X.C1717290ugG;
import X.C2171008Vt;
import X.InterfaceC1706870uPS;
import X.InterfaceC2170908Vs;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.readstate.ReadStateViewModelV2;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.BasicReadSendStatusUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.media.IMOnceViewMsgHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.vivo.push.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS9S0211000_34;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class OnceSeeReadStateUI extends BasicReadSendStatusUI implements InterfaceC1706870uPS {
    public final Context i;
    public final SessionInfo j;
    public DmtTextView k;
    public DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10495m;
    public final Lazy n;
    public boolean o;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.BasicReadSendStatusUI
    public final void LIZJ(Message msg, C1717290ugG statusUIState) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(statusUIState, "statusUIState");
    }

    @Override // X.InterfaceC1706870uPS
    public final void onReadStateGone(String str) {
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.BasicReadSendStatusUI
    public final void LJFF(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.k = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._23d_res_0x7f0abcad);
        this.l = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._23c_res_0x7f0abcac);
        SessionInfo sessionInfo = this.j;
        if (sessionInfo != null && sessionInfo.isGroupChat()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(rootView, new ACListenerS42S0100000_4(this, 337));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.BasicReadSendStatusUI, X.C0MYI
    public final void LIZ(Message msg, InterfaceC2170908Vs controller) {
        boolean z;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(controller, "controller");
        int iLIZLLL = IMOnceViewMsgHelper.LIZLLL(msg);
        IMModuleTag iMModuleTag = IMModuleTag.READ_STATE_REFACTOR;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("readCount:");
        sb.append(iLIZLLL);
        sb.append(", msgid = ");
        sb.append(msg.getMsgId());
        sb.append('}');
        Message message = null;
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (msg.getExt().get("s:once_view_done") != null) {
            z = true;
        } else {
            z = false;
        }
        if (this.j == null) {
            return;
        }
        if (iLIZLLL == 0) {
            detach();
        } else {
            LIZIZ(new ALambdaS9S0211000_34(this, z, iLIZLLL, msg, 1));
        }
        if (!this.o && iLIZLLL != 0) {
            ReadStateViewModelV2 readStateViewModelV2 = (ReadStateViewModelV2) this.f10495m.getValue();
            if (readStateViewModelV2 != null) {
                message = readStateViewModelV2.Yk1().LIZ;
            }
            if (Intrinsics.areEqual(message, msg)) {
                View view = this.d;
                if (view != null) {
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0uJq
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ListLogicApi listLogicApi = (ListLogicApi) this.a.n.getValue();
                            if (listLogicApi != null) {
                                listLogicApi.scrollToBottom("once_read_state", true, null, -1);
                            }
                        }
                    });
                }
                this.o = true;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnceSeeReadStateUI(C0MYD sendStatusInitializer, C2171008Vt stateContext, FragmentActivity systemContext, SessionInfo sessionInfo) {
        super(sendStatusInitializer, stateContext);
        Intrinsics.checkNotNullParameter(sendStatusInitializer, "sendStatusInitializer");
        Intrinsics.checkNotNullParameter(stateContext, "stateContext");
        Intrinsics.checkNotNullParameter(systemContext, "systemContext");
        this.i = systemContext;
        this.j = sessionInfo;
        this.f10495m = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, BuildConfig.VERSION_CODE));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 503));
    }
}

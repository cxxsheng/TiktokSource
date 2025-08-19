package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import X.C1702080uHj;
import X.C1707880uR5;
import X.InterfaceC579650Mhc;
import X.ViewOnAttachStateChangeListenerC1703170uJU;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class LegacySendCellUI extends StubCellUI<LegacySendState> {
    public ViewOnAttachStateChangeListenerC1703170uJU statusView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.xtl;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public int getStubLayoutRes() {
        return R.layout.__res_0x7f0d1aff;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public void onStubViewCreated() {
        this.statusView = new ViewOnAttachStateChangeListenerC1703170uJU((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.y05), (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.y1k));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((LegacySendState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(LegacySendState state, int i, List<? extends Object> payloads) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Message message = state.getMessage();
        View mMyView = getMMyView();
        if (mMyView != null) {
            C1707880uR5.LIZIZ(mMyView);
        }
        if (message != null && message.isSelf() && !message.isRecalled() && !message.isDeleted()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onBindState: ");
            Message message2 = state.getMessage();
            if (message2 != null) {
                lValueOf = Long.valueOf(message2.getMsgId());
            } else {
                lValueOf = null;
            }
            sb.append(lValueOf);
            sb.append(' ');
            sb.append(state.getShow());
            StringBuilderCache.release(sb);
            if (state.getShow()) {
                inflate();
                ViewExtensionKt.LJIIIZ(getMMyView());
                ViewOnAttachStateChangeListenerC1703170uJU viewOnAttachStateChangeListenerC1703170uJU = this.statusView;
                if (viewOnAttachStateChangeListenerC1703170uJU != null) {
                    new C1702080uHj();
                    viewOnAttachStateChangeListenerC1703170uJU.b.setTag(50331648, 6);
                    viewOnAttachStateChangeListenerC1703170uJU.b.setTag(67108864, message);
                    viewOnAttachStateChangeListenerC1703170uJU.a = message;
                    viewOnAttachStateChangeListenerC1703170uJU.LIZJ();
                    viewOnAttachStateChangeListenerC1703170uJU.b.setClickable(true);
                    int msgStatus = viewOnAttachStateChangeListenerC1703170uJU.a.getMsgStatus();
                    if (msgStatus != 0 && msgStatus != 1) {
                        if (msgStatus != 2) {
                            if (msgStatus != 3) {
                                if (msgStatus != 5) {
                                    return;
                                }
                            } else {
                                viewOnAttachStateChangeListenerC1703170uJU.LIZ();
                                InterfaceC579650Mhc interfaceC579650Mhc = viewOnAttachStateChangeListenerC1703170uJU.d;
                                if (interfaceC579650Mhc == null) {
                                    return;
                                }
                                interfaceC579650Mhc.LIZ(viewOnAttachStateChangeListenerC1703170uJU.a);
                                return;
                            }
                        }
                        viewOnAttachStateChangeListenerC1703170uJU.LIZIZ();
                        InterfaceC579650Mhc interfaceC579650Mhc2 = viewOnAttachStateChangeListenerC1703170uJU.d;
                        if (interfaceC579650Mhc2 == null) {
                            return;
                        }
                        interfaceC579650Mhc2.LIZJ(viewOnAttachStateChangeListenerC1703170uJU.a);
                        return;
                    }
                    viewOnAttachStateChangeListenerC1703170uJU.b.setClickable(false);
                    viewOnAttachStateChangeListenerC1703170uJU.LIZLLL();
                    InterfaceC579650Mhc interfaceC579650Mhc3 = viewOnAttachStateChangeListenerC1703170uJU.d;
                    if (interfaceC579650Mhc3 == null) {
                        return;
                    }
                    interfaceC579650Mhc3.LIZIZ(viewOnAttachStateChangeListenerC1703170uJU.a);
                }
            }
        }
    }
}

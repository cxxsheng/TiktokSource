package com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step;

import X.AbstractC570130MHo;
import X.C0MHB;
import X.C0MHC;
import X.C1723450uqC;
import X.C570210MHw;
import X.InterfaceC570160MHr;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.ShootTogetherEntryData;
import com.ss.android.ugc.aweme.im.abtest.IMEditUseIncreaseModeExp;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.AIGroupItem;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.base.FlowModuleTag;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.utils.ToolsServiceHelper;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes6.dex */
public final class STResourceFlowStep extends AbstractC570130MHo {
    public final C570210MHw LIZIZ;

    @Override // X.AbstractC570130MHo
    public final FlowModuleTag LIZ() {
        return FlowModuleTag.RESOURCE;
    }

    public STResourceFlowStep(C570210MHw params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZIZ = params;
    }

    @Override // X.AbstractC570130MHo
    public final void LIZIZ(C0MHC flowContext, Object obj) {
        C0MHB c0mhb;
        boolean zIsGroupChat;
        String conversationId;
        Intrinsics.checkNotNullParameter(flowContext, "flowContext");
        if ((flowContext instanceof C0MHB) && (c0mhb = (C0MHB) flowContext) != null) {
            AIGroupItem aIGroupItem = c0mhb.LJFF;
            C0MHB c0mhb2 = (C0MHB) flowContext;
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(c0mhb2.LJ);
            if (aIGroupItem == null) {
                IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
                StringBuilder sb = StringBuilderCache.get();
                FlowModuleTag flowModuleTag = FlowModuleTag.RESOURCE;
                sb.append(flowModuleTag.getValue());
                sb.append("no template");
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                InterfaceC570160MHr interfaceC570160MHr = this.LIZ;
                if (interfaceC570160MHr != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(flowModuleTag.getValue());
                    sb2.append("no template");
                    interfaceC570160MHr.LIZIZ(this, StringBuilderCache.release(sb2));
                    return;
                }
                return;
            }
            FragmentActivity fragmentActivityLIZ = c0mhb.LIZ();
            if (fragmentActivityLIZ == null) {
                InterfaceC570160MHr interfaceC570160MHr2 = this.LIZ;
                if (interfaceC570160MHr2 != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(FlowModuleTag.RESOURCE.getValue());
                    sb3.append(", no activity");
                    interfaceC570160MHr2.LIZIZ(this, StringBuilderCache.release(sb3));
                    return;
                }
                return;
            }
            if (aIGroupItem.isLoraTemplate()) {
                if (c0mhb.LJII != null) {
                    IMModuleTag iMModuleTag2 = IMModuleTag.SHOOT_TOGETHER;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(FlowModuleTag.RESOURCE.getValue());
                    sb4.append(" ganResource exist, loraResource = ");
                    sb4.append(c0mhb.LJII);
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb4), null);
                    InterfaceC570160MHr interfaceC570160MHr3 = this.LIZ;
                    if (interfaceC570160MHr3 != null) {
                        interfaceC570160MHr3.LIZ(this, null);
                        return;
                    }
                    return;
                }
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(ImThreadManager.LJ()), null, null, new STResourceFlowStep$processFlow$1(c0mhb, fragmentActivityLIZ, this, null), 3, null);
                return;
            }
            if (c0mhb.LJI != null) {
                IMModuleTag iMModuleTag3 = IMModuleTag.SHOOT_TOGETHER;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(FlowModuleTag.RESOURCE.getValue());
                sb5.append(" ganResource exist, ganResource = ");
                sb5.append(c0mhb.LJI);
                IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb5), null);
                InterfaceC570160MHr interfaceC570160MHr4 = this.LIZ;
                if (interfaceC570160MHr4 != null) {
                    interfaceC570160MHr4.LIZ(this, null);
                    return;
                }
                return;
            }
            if (conversationLJII != null) {
                zIsGroupChat = conversationLJII.isGroupChat();
            } else {
                zIsGroupChat = false;
            }
            String strLJIL = "";
            if (conversationLJII == null || (conversationId = conversationLJII.getConversationId()) == null) {
                conversationId = "";
            }
            int i = this.LIZIZ.LIZ;
            if (conversationLJII != null && conversationLJII.isSingleChat()) {
                strLJIL = ConversationExtKt.LJIL(conversationLJII);
            }
            ShootTogetherEntryData shootTogetherEntryData = new ShootTogetherEntryData(zIsGroupChat, conversationId, i, strLJIL, c0mhb2.LIZIZ, c0mhb2.LIZJ, Boolean.TRUE, IMEditUseIncreaseModeExp.LIZ());
            Lazy lazy = ToolsServiceHelper.LIZ;
            ToolsServiceHelper.LJIILIIL(fragmentActivityLIZ, shootTogetherEntryData, new ALambdaS486S0200000_13(this, c0mhb, 98));
        }
    }
}

package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.share;

import X.C0FEA;
import X.C0FQE;
import X.C0MPA;
import X.C0MYF;
import X.C0MYG;
import X.C1723450uqC;
import X.C1732540v4r;
import X.C1736770vBg;
import X.C1754050vdY;
import X.C20437114rG;
import X.C577440Me3;
import X.InterfaceC1702790uIs;
import X.InterfaceC557060LmH;
import android.view.View;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMRedundantNoticeOffline;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SharePhotoViewHolder extends C577440Me3<C0MYG, C0MYF> {
    @Override // X.C577440Me3, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        Conversation conversationLJII;
        super.onAttachedToWindow();
        if (!IMRedundantNoticeOffline.LIZ() && Z2().isGraphicSync().booleanValue() && (conversationLJII = C1723450uqC.LIZ().LJII(Z2().getConversationId())) != null) {
            String strValueOf = String.valueOf(conversationLJII.getCoreInfo().getOwner());
            String strLIZ = C0FQE.LIZ();
            strLIZ.toString();
            if (Intrinsics.areEqual(strLIZ, strValueOf)) {
                Keva keva = C1754050vdY.LJ().LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("has_show_graphic_auto_sync_notice");
                sb.append(strValueOf);
                if (!keva.getBoolean(StringBuilderCache.release(sb), false)) {
                    SystemContent systemContent = new SystemContent();
                    systemContent.setType(100132);
                    systemContent.setTips(C0FEA.LIZ(R.string.__res_0x7f113f47));
                    InterfaceC557060LmH.LIZ.getClass();
                    C0MPA.LIZ();
                    Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
                    builderLIZ.conversation(conversationLJII);
                    builderLIZ.content(GsonUtil.LJIIJJI(systemContent));
                    builderLIZ.msgType(1);
                    Message messageBuild = builderLIZ.build();
                    messageBuild.setMsgStatus(5);
                    messageBuild.putLocalCache(-1, Boolean.TRUE);
                    C1736770vBg.LIZ(messageBuild, null, null, null);
                    String strValueOf2 = String.valueOf(conversationLJII.getCoreInfo().getOwner());
                    Keva keva2 = C1754050vdY.LJ().LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("has_show_graphic_auto_sync_notice");
                    sb2.append(strValueOf2);
                    keva2.storeBoolean(StringBuilderCache.release(sb2), true);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharePhotoViewHolder(View itemView, Function0<? extends C1732540v4r> delegateProvider) {
        super(itemView, delegateProvider, AFLambdaS367S0000000_13.get$arr$(112));
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(delegateProvider, "delegateProvider");
    }

    @Override // X.AbstractC577610MeK
    public final void i2(InterfaceC1702790uIs item, int i, List payloads) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.i2(item, i, payloads);
        this.N4.c4(i);
    }
}

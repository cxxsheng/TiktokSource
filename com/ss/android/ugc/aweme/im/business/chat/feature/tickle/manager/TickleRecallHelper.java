package com.ss.android.ugc.aweme.im.business.chat.feature.tickle.manager;

import X.C1740710vI2;
import X.C1745020vOz;
import X.C1745320vPT;
import X.C817760Vvn;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.dux.sheet.DuxActionSheet;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.tickle.config.exp.IMTickleExpGroup;
import com.ss.android.ugc.aweme.im.sdk.chat.model.tickle.TickleMessageInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.tickle.TickleMessageInfoKt;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.utils.ViewExtentionKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.ALambdaS610S0200000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class TickleRecallHelper {
    public DuxActionSheet LIZ;

    public static void LIZIZ(Message message) {
        if (!NetworkUtils.isNetworkAvailable(ApplicationUtil.INSTANCE.getApplication())) {
            C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f114a73, 0, 12);
        } else {
            C1745320vPT.LIZ().LJIIIZ(message, new IRequestListener<Message>() { // from class: X.0utK
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f114727, 0, 12);
                    IMModuleTag iMModuleTag = IMModuleTag.IM_TICKLE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("recall onFailure ");
                    sb.append(iMError);
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Message message2) {
                    TickleMessageInfo tickleMessageInfoTickleInfo;
                    String str;
                    Message message3 = message2;
                    String conversationId = null;
                    C1736770vBg.LIZJ(message3, true, null);
                    C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                    if (message3 != null) {
                        conversationId = message3.getConversationId();
                    }
                    Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
                    if (conversationLJII != null && message3 != null && (tickleMessageInfoTickleInfo = TickleMessageInfoKt.tickleInfo(message3)) != null) {
                        if (Intrinsics.areEqual(C0FQE.LIZ(), tickleMessageInfoTickleInfo.getSender())) {
                            str = "self";
                        } else {
                            Member member = conversationLJII.getMember();
                            if (member != null && member.getRole() == GroupRole.MANAGER.getValue()) {
                                str = "other_manager";
                            } else if (ConversationExtKt.LLILL(conversationLJII)) {
                                str = "other_owner";
                            } else {
                                str = "other";
                            }
                        }
                        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                        C561120Lsp.LIZ(interfaceC559030LpSLIZLLL, conversationLJII.getConversationId());
                        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                        c1849320y7D.LJJIFFI("user_type", str);
                        c1849320y7D.LJJIFFI("exp_group", IMTickleExpGroup.LIZ());
                        C561100Lsn.LIZ(c1849320y7D, "tanyitan_remove");
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(com.bytedance.im.core.model.Message r8) {
        /*
            java.lang.String r0 = "message"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            X.0utT r0 = com.ss.android.ugc.aweme.im.business.chat.feature.tickle.config.settings.IMPetAITickleSettings.LIZ()
            int r0 = r0.LIZ()
            r7 = 0
            r5 = 1
            if (r0 == r5) goto L57
            X.0utT r0 = com.ss.android.ugc.aweme.im.business.chat.feature.tickle.config.settings.IMPetAITickleSettings.LIZ()
            int r0 = r0.LIZLLL()
            if (r0 == r5) goto L57
            r0 = 0
        L1c:
            r2 = 0
            if (r0 == 0) goto L59
            java.util.Map r0 = r8.getExt()
            java.lang.String r4 = "a:tickle_type"
            java.lang.Object r1 = r0.get(r4)
            java.lang.String r0 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L39
            java.lang.String r0 = "2"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L59
        L39:
            X.0utM r3 = X.C1725410utM.LIZ
            java.lang.String r1 = r8.getConversationId()
            java.util.Map r0 = r8.getExt()
            java.lang.Object r0 = r0.get(r4)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L4d
            java.lang.String r0 = ""
        L4d:
            r3.getClass()
            boolean r0 = X.C1725410utM.LJIIIIZZ(r1, r0)
            if (r0 != 0) goto L66
            return r7
        L57:
            r0 = 1
            goto L1c
        L59:
            X.0utM r1 = X.C1725410utM.LIZ
            java.lang.String r0 = r8.getConversationId()
            boolean r0 = r1.LJI(r0, r2)
            if (r0 != 0) goto L66
            return r7
        L66:
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.chat.model.tickle.TickleMessageInfoKt.isTickleNotice(r8)
            if (r0 != 0) goto L6d
            return r7
        L6d:
            com.ss.android.ugc.aweme.im.sdk.chat.model.tickle.TickleMessageInfo r0 = com.ss.android.ugc.aweme.im.sdk.chat.model.tickle.TickleMessageInfoKt.tickleInfo(r8)
            if (r0 == 0) goto L77
            java.lang.String r2 = r0.getSender()
        L77:
            X.14qf r1 = X.C1723450uqC.LIZ()
            java.lang.String r0 = r8.getConversationId()
            com.bytedance.im.core.model.Conversation r6 = r1.LJII(r0)
            if (r6 != 0) goto L86
            return r7
        L86:
            java.lang.String r0 = X.C0FQE.LIZ()
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            X.0xqJ r0 = X.C1838840xqJ.LIZIZ
            X.0y6W r0 = r0.LIZJ()
            boolean r0 = r0.LJIIJ(r6)
            if (r0 == 0) goto L9b
            return r7
        L9b:
            com.bytedance.im.core.model.Member r0 = r6.getMember()
            if (r0 == 0) goto Lc6
            int r3 = r0.getRole()
        La5:
            java.lang.String r1 = r6.getConversationId()
            r1.toString()
            java.lang.String r0 = java.lang.String.valueOf(r2)
            int r2 = X.C397250Fb6.LIZIZ(r1, r0)
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLILZ(r6)
            if (r0 == 0) goto Lcd
            int r1 = X.C397250Fb6.LIZJ(r3)
            int r0 = X.C397250Fb6.LIZJ(r2)
            int r1 = r1 - r0
            if (r1 <= 0) goto Lcd
            return r5
        Lc6:
            com.bytedance.im.core.proto.GroupRole r0 = com.bytedance.im.core.proto.GroupRole.ORDINARY
            int r3 = r0.getValue()
            goto La5
        Lcd:
            if (r4 != 0) goto Ld0
            return r7
        Ld0:
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0yXy r0 = r0.getSpecAct()
            long r4 = r0.getServerTime()
            long r2 = r8.getCreatedAt()
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r2 = r2 / r0
            long r4 = r4 - r2
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.business.chat.feature.tickle.config.settings.IMTickleSupportRecallDuration.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            long r1 = (long) r0
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 > 0) goto Lf5
            r7 = 1
        Lf5:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.tickle.manager.TickleRecallHelper.LIZ(com.bytedance.im.core.model.Message):boolean");
    }

    public final void LIZJ(Context context, Message message, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        if (!(context instanceof FragmentActivity)) {
            return;
        }
        if (!LIZ(message)) {
            C1745020vOz.LJII(ApplicationUtil.INSTANCE.getApplication(), R.string.__res_0x7f114bc5, 0, 12);
            return;
        }
        if (!z) {
            LIZIZ(message);
            return;
        }
        if (ViewExtentionKt.LIZIZ(this.LIZ)) {
            return;
        }
        DuxActionSheet.Companion companion = DuxActionSheet.Companion;
        DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
        duxActionSheetBuilder.LIZ = C817760Vvn.LJFF(R.string.__res_0x7f114bc6);
        duxActionSheetBuilder.LIZIZ = null;
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f114723);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        duxActionSheetBuilder.addHighlightAction(strLJFF, new ALambdaS610S0200000_34(this, message, 13));
        DuxActionSheet duxActionSheetBuild = duxActionSheetBuilder.build();
        this.LIZ = duxActionSheetBuild;
        if (duxActionSheetBuild != null) {
            duxActionSheetBuild.show(((FragmentActivity) context).getSupportFragmentManager(), (String) null);
        }
    }
}

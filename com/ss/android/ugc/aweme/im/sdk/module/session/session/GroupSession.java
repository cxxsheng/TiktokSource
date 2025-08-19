package com.ss.android.ugc.aweme.im.sdk.module.session.session;

import X.AbstractC1754990vf4;
import X.AbstractC1834280xix;
import X.AbstractC1859050yMu;
import X.C0LKR;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1748690vUu;
import X.C1752820vbZ;
import X.C1754270vdu;
import X.C1754620veT;
import X.C1754720ved;
import X.C1754740vef;
import X.C1837890xom;
import X.C1837900xon;
import X.C1854550yFe;
import X.C1859610yNo;
import X.C1859620yNp;
import X.C1866560yZ1;
import X.C1866710yZG;
import X.C536350Kty;
import X.C559630LqQ;
import X.C568800MCl;
import X.CallableC1754180vdl;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.abtest.IMDeleteSessionTipsExpr;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.module.session.event.SessionPageEventUtils;
import com.ss.android.ugc.aweme.im.sdk.module.session.expire.SessionExpiredHelper;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.GroupSession;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.EnterChatReadStateParams;
import com.ss.android.ugc.aweme.im.service.session.IAction;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS142S1200000_13;
import kotlin.jvm.internal.ALambdaS161S1200000_34;
import kotlin.jvm.internal.ALambdaS36S1201000_34;
import kotlin.jvm.internal.ALambdaS39S1101000_36;
import kotlin.jvm.internal.ALambdaS3S1211000_34;
import kotlin.jvm.internal.ALambdaS8S2201000_34;
import kotlin.jvm.internal.ALambdaS9S0211000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class GroupSession extends IMBaseSession {
    public static final Companion B = new Companion();

    @SerializedName("pin_bottom")
    public boolean A;

    @SerializedName("last_send_fetch_count")
    public int w;

    @SerializedName("is_group_active_guide")
    public boolean x;

    @SerializedName("is_invalid")
    public boolean y;

    @SerializedName("is_group_owner")
    public boolean z;

    @Override // X.AbstractC1859050yMu
    public final int LJJ() {
        return 20;
    }

    public final void LJL() {
        this.w = 1;
    }

    public final int LJJLIL() {
        return this.w;
    }

    public final boolean LJJLJ() {
        return this.z;
    }

    public final boolean LJJLJLI() {
        return this.x;
    }

    public final boolean LJJLL() {
        return this.y;
    }

    @Override // X.AbstractC1859050yMu
    public final IAction LIZ() {
        return new IAction() { // from class: X.0vbb
            @Override // com.ss.android.ugc.aweme.im.service.session.IAction
            public final void LIZ(Context context, AbstractC1859050yMu abstractC1859050yMu, int i, int i2, Map<String, String> map) {
                GroupSession groupSession = this.LIZ;
                Intrinsics.checkNotNull(context);
                Intrinsics.checkNotNull(abstractC1859050yMu);
                groupSession.LJJLIIJ(i, i2, context, abstractC1859050yMu);
            }
        };
    }

    @Override // X.AbstractC1859050yMu
    public final long LJIJJ() {
        return super.LJIJJ();
    }

    @Override // X.AbstractC1859050yMu
    public final int LJJI() {
        return super.LJJI();
    }

    @Override // X.AbstractC1859050yMu
    public final int LJJII() {
        return super.LJJII();
    }

    public final void LJJZ(boolean z) {
        this.x = z;
    }

    public final void LJJZZI(boolean z) {
        this.y = z;
    }

    public static final class Companion {
        public static void LJII(AbstractC1754990vf4 abstractC1754990vf4) {
            String conversationId;
            C1837900xon c1837900xonLIZ = C1837890xom.LIZ();
            Conversation conversationLIZIZ = abstractC1754990vf4.LIZIZ();
            if (conversationLIZIZ == null || (conversationId = conversationLIZIZ.getConversationId()) == null) {
                conversationId = "";
            }
            c1837900xonLIZ.LIZIZ(conversationId, new IRequestListener<Conversation>() { // from class: X.0Eh8
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final /* bridge */ /* synthetic */ void onSuccess(Conversation conversation) {
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    IMLog2.LIZJ(IMModuleTag.GROUP_SETTING, String.valueOf(iMError));
                }
            });
        }

        public static void LIZJ(boolean z, AbstractC1754990vf4 abstractC1754990vf4) {
            String str;
            String strLIZJ = abstractC1754990vf4.LIZJ();
            if (z) {
                str = "mute";
            } else {
                str = "all_msg";
            }
            C1854550yFe.LLF("message", strLIZJ, str);
            abstractC1754990vf4.LJ(z, new IRequestListener<Conversation>() { // from class: X.0FGd
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final /* bridge */ /* synthetic */ void onSuccess(Conversation conversation) {
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    C398470Fd4.LIZJ(C1740710vI2.LIZJ(), iMError, true);
                }
            });
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static void LIZ(android.content.Context r11, java.lang.String r12, int r13, java.lang.String r14) {
            /*
                Method dump skipped, instructions count: 269
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.module.session.session.GroupSession.Companion.LIZ(android.content.Context, java.lang.String, int, java.lang.String):void");
        }

        public static void LIZLLL(Context context, String str, int i, String str2, Conversation conversation) {
            ALambdaS8S2201000_34 aLambdaS8S2201000_34 = new ALambdaS8S2201000_34(str, str2, i, context, conversation, 2);
            if (!IMDeleteSessionTipsExpr.LIZLLL().LJIIIIZZ()) {
                aLambdaS8S2201000_34.invoke();
                return;
            }
            C1754740vef c1754740vef = C1754740vef.LIZ;
            ALambdaS161S1200000_34 aLambdaS161S1200000_34 = new ALambdaS161S1200000_34(context, (Context) str, (String) aLambdaS8S2201000_34, (Function0<Unit>) 7);
            c1754740vef.getClass();
            C1754740vef.LIZJ(context, 0, null, "group", str2, aLambdaS161S1200000_34);
            C1754740vef.LJI(str, MapsKt__MapsKt.mapOf(TuplesKt.to("show_rank", "2"), TuplesKt.to("delete_status", LiveAudienceAvatarConfig.DEFAULT), TuplesKt.to("delete_from", "group_double_confirm")));
        }

        public final void LJI(AbstractC1754990vf4 abstractC1754990vf4, final boolean z, final Context context, String str, Integer num) {
            String str2;
            String strLJJJLZIJ;
            if (!z) {
                str2 = "on";
            } else {
                str2 = "off";
            }
            if (ImAbNewReportV2Experiment.LIZ()) {
                C1752820vbZ c1752820vbZ = new C1752820vbZ(abstractC1754990vf4.LIZJ());
                if (num != null && num.intValue() == 14) {
                    if (C1748690vUu.LIZ(c1752820vbZ.LIZIZ)) {
                        C559630LqQ.LJFF("chat mute illegal state already set", false, false, false, 14);
                    }
                    c1752820vbZ.LJ(C1754270vdu.LIZIZ().LJII(c1752820vbZ.LJI));
                    c1752820vbZ.LIZIZ = "folding_box";
                    c1752820vbZ.LIZJ = "long_press";
                } else {
                    c1752820vbZ.LJIIIIZZ();
                }
                c1752820vbZ.LIZJ("to_status", str2);
                c1752820vbZ.report();
            } else {
                String strLIZJ = abstractC1754990vf4.LIZJ();
                Conversation conversationLIZIZ = abstractC1754990vf4.LIZIZ();
                if (conversationLIZIZ != null) {
                    strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(conversationLIZIZ);
                } else {
                    strLJJJLZIJ = null;
                }
                LJFF(this, strLIZJ, str2, "chat_top_click", str, strLJJJLZIJ, null, 32);
            }
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final String strLIZJ2 = abstractC1754990vf4.LIZJ();
            abstractC1754990vf4.LJIIJJI(!z, new AbstractC1834280xix<Conversation>(strLIZJ2) { // from class: X.0xis
                @Override // X.AbstractC1834280xix
                public final C1834290xiy LIZ() {
                    String str3;
                    if (!z) {
                        str3 = "on";
                    } else {
                        str3 = "off";
                    }
                    return new C1834290xiy("v1/conversation/set_setting_info", jCurrentTimeMillis, "stick_top", "GroupSession", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("to_status", str3)));
                }

                @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Object obj) {
                    super.onSuccess(obj);
                }

                @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    int i;
                    super.onFailure(iMError);
                    if (z) {
                        i = R.string.__res_0x7f113bf8;
                    } else {
                        i = R.string.__res_0x7f114b3c;
                    }
                    C1745020vOz.LIZIZ(context, i, 0, 12);
                }
            });
        }

        public static void LJ(boolean z, Context context, boolean z2, ConversationModelImpl conversationModel, String cid, int i) {
            int i2;
            int i3;
            String str;
            int i4;
            int i5;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(conversationModel, "conversationModel");
            Intrinsics.checkNotNullParameter(cid, "cid");
            Conversation conversationLIZIZ = conversationModel.LIZIZ();
            Conversation conversationLIZIZ2 = conversationModel.LIZIZ();
            if (conversationLIZIZ2 == null || !conversationLIZIZ2.isDissolved()) {
                C1866560yZ1 c1866560yZ1 = C1866560yZ1.LIZ;
                if (z) {
                    i2 = R.drawable.__res_0x7f08285a;
                    i3 = R.string.__res_0x7f113bf7;
                } else {
                    i2 = R.drawable.__res_0x7f082858;
                    i3 = R.string.__res_0x7f114b3a;
                }
                String string = context.getString(i3);
                ALambdaS9S0211000_34 aLambdaS9S0211000_34 = new ALambdaS9S0211000_34(conversationModel, z, context, i, 2);
                c1866560yZ1.getClass();
                C1866560yZ1.LIZ(i2, string, false, aLambdaS9S0211000_34);
                if (i == 14) {
                    str = "folding_box";
                } else {
                    str = "message";
                }
                if (GroupConfigsManager.LJLJJI(conversationLIZIZ)) {
                    C1866560yZ1 c1866560yZ12 = C1866560yZ1.LIZ;
                    String string2 = context.getString(R.string.__res_0x7f11450a);
                    ALambdaS142S1200000_13 aLambdaS142S1200000_13 = new ALambdaS142S1200000_13(conversationLIZIZ, context, str, 2);
                    c1866560yZ12.getClass();
                    C1866560yZ1.LIZ(R.drawable.__res_0x7f082854, string2, false, aLambdaS142S1200000_13);
                } else {
                    C1866560yZ1 c1866560yZ13 = C1866560yZ1.LIZ;
                    if (z2) {
                        i4 = R.drawable.__res_0x7f082859;
                    } else {
                        i4 = R.drawable.__res_0x7f082853;
                    }
                    if (z2) {
                        i5 = R.string.__res_0x7f113bf5;
                    } else {
                        i5 = R.string.__res_0x7f114509;
                    }
                    String string3 = context.getString(i5);
                    ALambdaS3S1211000_34 aLambdaS3S1211000_34 = new ALambdaS3S1211000_34(conversationModel, z2, context, str, i, 1);
                    c1866560yZ13.getClass();
                    C1866560yZ1.LIZ(i4, string3, false, aLambdaS3S1211000_34);
                }
            }
            if (conversationLIZIZ == null || !conversationLIZIZ.isInStrangerBox()) {
                C1866560yZ1 c1866560yZ14 = C1866560yZ1.LIZ;
                String string4 = context.getString(R.string.__res_0x7f11465f);
                ALambdaS39S1101000_36 aLambdaS39S1101000_36 = new ALambdaS39S1101000_36(cid, context, i, 4);
                c1866560yZ14.getClass();
                C1866560yZ1.LIZ(R.drawable.__res_0x7f082856, string4, false, aLambdaS39S1101000_36);
            }
            C1866560yZ1 c1866560yZ15 = C1866560yZ1.LIZ;
            String string5 = context.getString(R.string.__res_0x7f113e57);
            ALambdaS36S1201000_34 aLambdaS36S1201000_34 = new ALambdaS36S1201000_34(cid, context, i, conversationLIZIZ, 1);
            c1866560yZ15.getClass();
            C1866560yZ1.LIZ(R.drawable.__res_0x7f082852, string5, true, aLambdaS36S1201000_34);
            C1866560yZ1.LJI(ActivityStack.getTopActivity());
        }

        public final void LIZIZ(final AbstractC1754990vf4 abstractC1754990vf4, final boolean z, Context context, String str, String str2, Integer num) {
            String str3;
            String strLJJJLZIJ;
            if (z) {
                String strLIZJ = abstractC1754990vf4.LIZJ();
                SessionExpiredHelper sessionExpiredHelper = SessionExpiredHelper.a;
                if (strLIZJ != null) {
                    ImTask.callInBackground("SessionExpiredHelper_releaseExpired", new CallableC1754180vdl(strLIZJ, true));
                }
                str3 = "off";
            } else {
                str3 = "on";
            }
            if (ImAbNewReportV2Experiment.LIZ()) {
                C1754720ved c1754720ved = new C1754720ved(abstractC1754990vf4.LIZJ());
                if (num != null && num.intValue() == 14) {
                    c1754720ved.LJIIIIZZ();
                } else {
                    c1754720ved.LJIIIZ();
                }
                c1754720ved.LIZJ("to_status", str3);
                c1754720ved.report();
            } else {
                String strLIZJ2 = abstractC1754990vf4.LIZJ();
                Conversation conversationLIZIZ = abstractC1754990vf4.LIZIZ();
                if (conversationLIZIZ != null) {
                    strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(conversationLIZIZ);
                } else {
                    strLJJJLZIJ = null;
                }
                LJFF(this, strLIZJ2, str3, "chat_mute_click", str, strLJJJLZIJ, str2, 64);
            }
            if (z) {
                Conversation conversationLIZIZ2 = abstractC1754990vf4.LIZIZ();
                if (conversationLIZIZ2 != null && conversationLIZIZ2.isFolded()) {
                    DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
                    duxAlertDialogBuilder.title(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113b26));
                    duxAlertDialogBuilder.message("接收消息，将不再折叠群聊");
                    DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, "确定", new DialogInterface.OnClickListener() { // from class: X.0vee
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            String strLJJJLZIJ2;
                            GroupSession.Companion.LIZJ(!z, abstractC1754990vf4);
                            GroupSession.Companion.LJII(abstractC1754990vf4);
                            if (!ImAbNewReportV2Experiment.LIZ()) {
                                C1754720ved c1754720ved2 = new C1754720ved(abstractC1754990vf4.LIZJ());
                                c1754720ved2.LJIIIIZZ();
                                c1754720ved2.LIZJ("to_status", "off");
                                c1754720ved2.report();
                                return;
                            }
                            new C1854550yFe();
                            String strLIZJ3 = abstractC1754990vf4.LIZJ();
                            Conversation conversationLIZIZ3 = abstractC1754990vf4.LIZIZ();
                            if (conversationLIZIZ3 != null) {
                                strLJJJLZIJ2 = ConversationExtKt.LJJJLZIJ(conversationLIZIZ3);
                            } else {
                                strLJJJLZIJ2 = null;
                            }
                            C1854550yFe.LLILLJJLI(strLIZJ3, "group", "off", "chat_mute_click", "chat_setting", "click", strLJJJLZIJ2, new HashMap());
                        }
                    }, (ButtonStyleController.TextColorType) null, 4, (Object) null);
                    DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, "取消", new DialogInterface.OnClickListener() { // from class: X.0vei
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            dialogInterface.dismiss();
                        }
                    }, (ButtonStyleController.TextColorType) null, 4, (Object) null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuilder.build());
                    return;
                }
                Conversation conversationLIZIZ3 = abstractC1754990vf4.LIZIZ();
                if (conversationLIZIZ3 != null && conversationLIZIZ3.isFolded()) {
                    LIZJ(!z, abstractC1754990vf4);
                    LJII(abstractC1754990vf4);
                    return;
                }
            }
            LIZJ(!z, abstractC1754990vf4);
        }

        public static void LJFF(Companion companion, String str, String str2, String str3, String str4, String str5, String str6, int i) {
            if ((i & 32) != 0) {
                str6 = null;
            }
            companion.getClass();
            HashMap map = new HashMap();
            if (str6 == null) {
                str6 = "message";
            }
            map.put("enter_from", str6);
            if (!TextUtils.isEmpty(str4)) {
                map.put("enter_method", str4);
            }
            map.put("conversation_id", str);
            map.put("chat_type", "group");
            map.put("to_status", str2);
            map.put("account_type", "");
            if (str5 != null) {
                AhaUtil.Companion.getClass();
                if (!C536350Kty.LIZJ(str5)) {
                    map.put("group_type", str5);
                }
            }
            C1866710yZG.LJFF(str3, map);
        }
    }

    public final void LJJZZIII(Conversation conversation) {
        if (conversation == null) {
            return;
        }
        ConversationCoreInfo coreInfo = conversation.getCoreInfo();
        boolean z = false;
        if (coreInfo != null && coreInfo.getOwner() == C568800MCl.LIZLLL()) {
            z = true;
        }
        this.z = z;
    }

    public void LJJLIIJ(int i, int i2, Context context, AbstractC1859050yMu session) {
        boolean zIsStickTop;
        boolean z;
        IMBaseSession iMBaseSession;
        Integer numValueOf;
        String strLJJLJ;
        ChatSession chatSession;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(session, "session");
        String strLJIIZILJ = session.LJIIZILJ();
        Intrinsics.checkNotNullExpressionValue(strLJIIZILJ, "getSessionID(...)");
        ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(strLJIIZILJ);
        Conversation conversationLIZIZ = conversationModelImplLIZ.LIZIZ();
        int iLJIJI = 0;
        if (conversationLIZIZ != null) {
            zIsStickTop = conversationLIZIZ.isStickTop();
        } else {
            zIsStickTop = false;
        }
        if (conversationLIZIZ != null && conversationLIZIZ.isMute()) {
            z = true;
        } else {
            z = false;
        }
        Companion companion = B;
        if (i != 0) {
            if (i != 1 && i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            String strLJIIZILJ2 = session.LJIIZILJ();
                            Intrinsics.checkNotNullExpressionValue(strLJIIZILJ2, "getSessionID(...)");
                            Companion.LIZ(context, strLJIIZILJ2, 0, "slide_left");
                            return;
                        }
                        return;
                    }
                    companion.LJI(conversationModelImplLIZ, zIsStickTop, context, "slide_left", null);
                    return;
                }
                companion.LIZIZ(conversationModelImplLIZ, z, context, "slide_left", null, null);
                return;
            }
            session.LJJJJLL(0);
            session.LJJIJL().LIZ(8, 8, 8, 0);
            EnterChatReadStateParams enterChatReadStateParamsLJJJLL = IMBaseSession.LJJJLL(session);
            List<Integer> list = LJJIJL().LJIIL;
            if (list != null && list.contains(33)) {
                ConcurrentHashMap<String, Boolean> concurrentHashMap = SessionPageEventUtils.LIZ;
                SessionPageEventUtils.LJIIIIZZ(this.v, false);
            }
            C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeGroup.getIntValue());
            c0lkr.LIZLLL = this.v;
            c0lkr.LJI = "message";
            c0lkr.LJII = "click_message";
            EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
            businessExtra.setEnterFromEnum(3);
            businessExtra.setEnterChatReadStateParams(enterChatReadStateParamsLJJJLL);
            businessExtra.setPreviousPage("");
            if ((session instanceof IMBaseSession) && (iMBaseSession = (IMBaseSession) session) != null && (numValueOf = Integer.valueOf(iMBaseSession.LJJ())) != null) {
                if (numValueOf.intValue() == 20) {
                    iLJIJI = UserActiveStatusManager.LJIJI(iMBaseSession.v, Boolean.valueOf(iMBaseSession.LJJLIIIJILLIZJL()), true);
                } else if (numValueOf.intValue() == 0) {
                    if ((iMBaseSession instanceof ChatSession) && (chatSession = (ChatSession) iMBaseSession) != null) {
                        strLJJLJ = chatSession.LJJLJ();
                    } else {
                        strLJJLJ = null;
                    }
                    iLJIJI = UserActiveStatusManager.LJIJI(strLJJLJ, Boolean.valueOf(iMBaseSession.LJJLIIIJILLIZJL()), false);
                }
            }
            businessExtra.setExtStatus(Integer.valueOf(iLJIJI));
            c0lkr.LJIIIIZZ = businessExtra;
            C1754270vdu.LIZIZ().LJJLIIIJJI(context, c0lkr.LIZ(), null);
            return;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.v);
        if (conversationLJII != null) {
            C1859610yNo.LIZJ(new C1859620yNp("chat_cell_quick_access_toolbar", "long_press", "group", conversationLJII.getConversationId(), "", "", "", false, true, 1536));
        }
        String strLJIIZILJ3 = session.LJIIZILJ();
        Intrinsics.checkNotNullExpressionValue(strLJIIZILJ3, "getSessionID(...)");
        Companion.LJ(zIsStickTop, context, z, conversationModelImplLIZ, strLJIIZILJ3, session.LJIJJLI());
    }
}

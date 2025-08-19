package com.ss.android.ugc.aweme.im.sdk.chat.utils;

import X.C0FF8;
import X.C0MGZ;
import X.C1711230uWU;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1754620veT;
import X.C1838840xqJ;
import X.C20456814uR;
import X.C2405581IzZ;
import X.C2405591Iza;
import X.C559630LqQ;
import X.C569600MFn;
import X.C569720MFz;
import X.C569730MGa;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.ImShootTogetherSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.MsgCardContentConfigModel;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShootTogetherHelper {
    public static final ShootTogetherHelper LIZ = new ShootTogetherHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(327));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(326));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(325));

    public static C0MGZ LJFF() {
        return (C0MGZ) LIZJ.getValue();
    }

    public static Pair LJI() {
        return (Pair) LIZIZ.getValue();
    }

    public static boolean LJIJJ() {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        Boolean boolLJII;
        Boolean boolLJIIIZ;
        C0MGZ c0mgzLJFF = LJFF();
        if (c0mgzLJFF != null && (boolLJIIIZ = c0mgzLJFF.LJIIIZ()) != null) {
            zBooleanValue = boolLJIIIZ.booleanValue();
        } else {
            zBooleanValue = false;
        }
        C0MGZ c0mgzLJFF2 = LJFF();
        if (c0mgzLJFF2 != null && (boolLJII = c0mgzLJFF2.LJII()) != null) {
            zBooleanValue2 = boolLJII.booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("supportShowMsgShare: disableByOwn=");
        sb.append(zBooleanValue);
        sb.append(", disableShare=");
        sb.append(zBooleanValue2);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (zBooleanValue || zBooleanValue2) {
            return false;
        }
        return true;
    }

    public static boolean LJIIIIZZ(boolean z) {
        if (!LJIILIIL(z) && !LJIIIZ(z)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void LJIILL(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        IMLog.e("pitaya_shoot_together", message);
    }

    @JvmStatic
    public static final void LJIILLIIL(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        IMLog.i("pitaya_shoot_together", message);
    }

    public static boolean LJIILIIL(boolean z) {
        Context contextLIZJ;
        boolean zIsPad = PlatformAbility.LIZIZ.getPad().isPad();
        if (zIsPad && z && (contextLIZJ = C1740710vI2.LIZJ()) != null) {
            DuxToast.showText(contextLIZJ, contextLIZJ.getString(R.string.__res_0x7f114ab5));
        }
        return zIsPad;
    }

    public static C569720MFz LIZJ(int i) {
        String strLIZIZ = null;
        if (i == 0) {
            C569730MGa c569730MGa = (C569730MGa) LIZLLL.getValue();
            if (c569730MGa != null) {
                strLIZIZ = c569730MGa.LIZ();
            }
            return new C569720MFz(strLIZIZ, R.drawable.im_icon_ai_shoot_together_msg_bg);
        }
        C569730MGa c569730MGa2 = (C569730MGa) LIZLLL.getValue();
        if (c569730MGa2 != null) {
            strLIZIZ = c569730MGa2.LIZIZ();
        }
        return new C569720MFz(strLIZIZ, R.drawable.im_icon_ai_shoot_together_msg_bg);
    }

    public static C569720MFz LIZLLL(int i) {
        String strLIZLLL = null;
        if (i == 0) {
            C569730MGa c569730MGa = (C569730MGa) LIZLLL.getValue();
            if (c569730MGa != null) {
                strLIZLLL = c569730MGa.LIZJ();
            }
            return new C569720MFz(strLIZLLL, R.drawable.im_icon_ai_shoot_together_msg_bg);
        }
        C569730MGa c569730MGa2 = (C569730MGa) LIZLLL.getValue();
        if (c569730MGa2 != null) {
            strLIZLLL = c569730MGa2.LIZLLL();
        }
        return new C569720MFz(strLIZLLL, R.drawable.im_icon_ai_shoot_together_msg_bg);
    }

    public static boolean LJIIIZ(boolean z) {
        Boolean boolLJIIIZ;
        Context contextLIZJ;
        String strLJIIJ;
        C0MGZ c0mgzLJFF = LJFF();
        if (c0mgzLJFF == null || (boolLJIIIZ = c0mgzLJFF.LJIIIZ()) == null || !boolLJIIIZ.booleanValue()) {
            return false;
        }
        if (z && (contextLIZJ = C1740710vI2.LIZJ()) != null) {
            C0MGZ c0mgzLJFF2 = LJFF();
            if (c0mgzLJFF2 != null) {
                strLJIIJ = c0mgzLJFF2.LJIIJ();
            } else {
                strLJIIJ = null;
            }
            DuxToast.showText(contextLIZJ, strLJIIJ);
            return true;
        }
        return true;
    }

    public static boolean LJIILJJIL(Message msg) {
        int iIntValue;
        boolean z;
        Integer numLJIIJJI;
        Intrinsics.checkNotNullParameter(msg, "msg");
        boolean zAreEqual = Intrinsics.areEqual(msg.getLocalExtValue("shoot_together_msg_expire"), ProfileManager.VERSION);
        long days = TimeUnit.MILLISECONDS.toDays(PlatformAbility.LIZIZ.getGold().getServerTime() - msg.getCreatedAt());
        C0MGZ c0mgzLJFF = LJFF();
        if (c0mgzLJFF != null && (numLJIIJJI = c0mgzLJFF.LJIIJJI()) != null) {
            iIntValue = numLJIIJJI.intValue();
        } else {
            iIntValue = 30;
        }
        if (days > iIntValue) {
            z = true;
        } else {
            z = false;
        }
        if (zAreEqual || z) {
            return true;
        }
        return false;
    }

    public static Integer LJIIZILJ(Integer num) {
        if (num != null) {
            num.intValue();
            if (num.intValue() == 6) {
                return 0;
            }
            if (num.intValue() == 2) {
                return 3;
            }
            if (num.intValue() == 3) {
                return 2;
            }
            if (num.intValue() == 7) {
                return 4;
            }
            if (num.intValue() == 1 || num.intValue() == 4) {
                return 1;
            }
            return null;
        }
        return null;
    }

    public static void LJIJI(final String str, final boolean z) {
        if (str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("请求规避贴脸红包，cShortId：");
            sb.append(str);
            sb.append("，isShow：");
            sb.append(z);
            LJIILLIIL(StringBuilderCache.release(sb));
            EventBusWrapper.post(new Object(str, z) { // from class: X.07p4
                public final String LIZ;
                public final boolean LIZIZ;

                public final Object[] LIZ() {
                    return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj instanceof C2020707p4) {
                        return CheckNpe.checkEqual(((C2020707p4) obj).LIZ(), LIZ());
                    }
                    return false;
                }

                public final int hashCode() {
                    return Objects.hash(LIZ());
                }

                public final String toString() {
                    return CheckNpe.toStringFormat("SomeDialogShowingEvent:%s,%s", LIZ());
                }

                {
                    Intrinsics.checkNotNullParameter(str, "cShortId");
                    this.LIZ = str;
                    this.LIZIZ = z;
                }
            });
        }
    }

    public static String LJII(Integer num, boolean z) {
        Integer num2;
        String str;
        Map<String, String> titleConfigMap;
        String string;
        if (!z && num != null && num.intValue() == 0) {
            num2 = 100;
        } else {
            num2 = num;
        }
        MsgCardContentConfigModel msgCardContentConfigModelLIZIZ = ImShootTogetherSetting.LIZIZ().LIZIZ();
        if (msgCardContentConfigModelLIZIZ != null && (titleConfigMap = msgCardContentConfigModelLIZIZ.getTitleConfigMap()) != null) {
            if (num2 == null || (string = num2.toString()) == null) {
                string = "";
            }
            str = titleConfigMap.get(string);
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            Intrinsics.checkNotNull(str);
            return str;
        }
        if (num != null && num.intValue() != 0) {
            if (num.intValue() == 1) {
                return "AI 合照生成中";
            }
            if (num.intValue() == 3) {
                return "AI 合照已生成";
            }
            if (num.intValue() == 2) {
                return "AI 合照生成失败";
            }
            if (num.intValue() != 4) {
                return "";
            }
            return "AI 合照已过期";
        }
        if (z) {
            return "邀请朋友拍 AI 合照";
        }
        return "邀请你拍 AI 合照";
    }

    public static boolean LJIIL(String convId, boolean z) {
        Intrinsics.checkNotNullParameter(convId, "convId");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(convId);
        if (conversationLJII == null) {
            return false;
        }
        Context contextLIZJ = C1740710vI2.LIZJ();
        if (conversationLJII.isGroupChat() && !conversationLJII.isMember()) {
            if (z) {
                DuxToast.showText(contextLIZJ, contextLIZJ.getString(R.string.__res_0x7f114c45));
            }
            return true;
        }
        if (conversationLJII.isGroupChat() && conversationLJII.isDissolved()) {
            if (z) {
                DuxToast.showText(contextLIZJ, contextLIZJ.getString(R.string.__res_0x7f114133));
            }
            return true;
        }
        Member member = conversationLJII.getMember();
        if (member == null) {
            return false;
        }
        if (C1711230uWU.LIZLLL(member)) {
            if (z) {
                DuxToast.showText(contextLIZJ, contextLIZJ.getString(R.string.__res_0x7f114ad2));
            }
            return true;
        }
        if (!C1838840xqJ.LIZIZ.LIZJ().LJIIL(convId)) {
            return false;
        }
        if (z) {
            DuxToast.showText(contextLIZJ, contextLIZJ.getString(R.string.__res_0x7f1144c9));
        }
        return true;
    }

    @JvmStatic
    public static final void LJIJ(Long l, String conversationId) {
        Conversation conversationLJII;
        String json;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (l != null && (conversationLJII = C1723450uqC.LIZ().LJII(conversationId)) != null) {
            List<Long> shootTogetherMsgIds = conversationLJII.getShootTogetherMsgIds();
            if (shootTogetherMsgIds == null) {
                shootTogetherMsgIds = new ArrayList<>();
            }
            if (shootTogetherMsgIds.contains(l)) {
                shootTogetherMsgIds.remove(l);
                conversationLJII.setShootTogetherMsgIds(shootTogetherMsgIds);
                try {
                    json = GsonUtil.getGson().toJson(shootTogetherMsgIds);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.ut.sho60", "remsho4togext1", "java/lang/Exception", ProfileManager.VERSION);
                    C559630LqQ.LJI(e, false, false, 14);
                    json = "";
                }
                Intrinsics.checkNotNull(json);
                ConversationExtKt.LLLII(conversationLJII, "im_my_mix_photo_messageIDs", json, true);
                IMLog.LIZ("msg id ext remove: " + l);
            }
        }
    }

    public final boolean LIZ(Message message, Integer num) {
        if (message == null || num == null || CommonExtKt.LJJJLL(message)) {
            return false;
        }
        if (num.intValue() == 3 && LJIIIZ(true)) {
            return false;
        }
        if ((num.intValue() == 0 || num.intValue() == 2) && (LJIILIIL(true) || LJIIIZ(true))) {
            return false;
        }
        if (num.intValue() == 2) {
            boolean zLIZIZ = C20456814uR.LIZIZ(message);
            String conversationId = message.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            getClass();
            if (!LJIIJ(conversationId, zLIZIZ, true, false)) {
                return false;
            }
        }
        if ((num.intValue() == 0 && LJIILJJIL(message)) || num.intValue() == 4) {
            return false;
        }
        return true;
    }

    public final boolean LIZIZ(Message message, Integer num) {
        if (message == null || num == null || CommonExtKt.LJJJLL(message)) {
            return false;
        }
        if (num.intValue() == 3 && LJIIIZ(true)) {
            return false;
        }
        if ((num.intValue() == 0 || num.intValue() == 2) && (LJIILIIL(true) || LJIIIZ(true))) {
            return false;
        }
        if (num.intValue() == 2) {
            boolean zLIZIZ = C20456814uR.LIZIZ(message);
            String conversationId = message.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            getClass();
            if (!LJIIJ(conversationId, zLIZIZ, true, false)) {
                return false;
            }
        }
        return true;
    }

    public static C569600MFn LJ(int i, String str, boolean z) {
        String str2 = "";
        if (z) {
            C2405581IzZ c2405581IzZ = (C2405581IzZ) LJI().getFirst();
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 4) {
                            str = "";
                        } else {
                            str = c2405581IzZ.LIZJ();
                        }
                    } else {
                        str = c2405581IzZ.LIZ();
                    }
                } else if (str == null || !StringExtKt.isNotNullOrEmpty(str)) {
                    str = c2405581IzZ.LIZIZ();
                }
            } else {
                str = c2405581IzZ.LIZLLL();
            }
            String strLJFF = c2405581IzZ.LJFF();
            if (strLJFF == null) {
                strLJFF = "";
            }
            if (str == null) {
                str = "";
            }
            String strLJ = c2405581IzZ.LJ();
            if (strLJ != null) {
                str2 = strLJ;
            }
            return new C569600MFn(strLJFF, str, str2);
        }
        C2405591Iza c2405591Iza = (C2405591Iza) LJI().getSecond();
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        str = "";
                    } else {
                        str = c2405591Iza.LIZJ();
                    }
                } else {
                    str = c2405591Iza.LIZ();
                }
            } else if (str == null || !StringExtKt.isNotNullOrEmpty(str)) {
                str = c2405591Iza.LIZIZ();
            }
        } else {
            str = c2405591Iza.LIZLLL();
        }
        String strLJFF2 = c2405591Iza.LJFF();
        if (strLJFF2 == null) {
            strLJFF2 = "";
        }
        if (str == null) {
            str = "";
        }
        String strLJ2 = c2405591Iza.LJ();
        if (strLJ2 != null) {
            str2 = strLJ2;
        }
        return new C569600MFn(strLJFF2, str, str2);
    }

    public static boolean LJIIJ(String convId, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(convId, "convId");
        if (z) {
            if (!LJIIL(convId, z2)) {
                return true;
            }
            return false;
        }
        long jLJ = C1754620veT.LJ(convId);
        if (jLJ > 0) {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = String.valueOf(jLJ);
            c0ff8.LIZ.LJ = "ShootTogetherHelper";
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(c0ff8.LIZ, null);
            if (iMUserLJIILJJIL != null && ((z3 && !iMUserLJIILJJIL.isBlock() && !iMUserLJIILJJIL.isBlocked()) || iMUserLJIILJJIL.getFollowStatus() == 2)) {
                return true;
            }
            if (z2) {
                DuxToast.showText(C1740710vI2.LIZJ(), R.string.__res_0x7f113beb);
                return false;
            }
            return false;
        }
        return false;
    }
}

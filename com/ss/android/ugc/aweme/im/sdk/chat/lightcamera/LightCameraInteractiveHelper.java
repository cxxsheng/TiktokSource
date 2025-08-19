package com.ss.android.ugc.aweme.im.sdk.chat.lightcamera;

import X.C0FEA;
import X.C0FF8;
import X.C0LKR;
import X.C1735120v91;
import X.C1738830vF0;
import X.C1754270vdu;
import X.C1754620veT;
import X.C20456814uR;
import X.InterfaceC1738850vF2;
import Y.ACallableS399S0100000_12;
import android.content.Context;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.api.exp.ImAddOrUpdateMsgOptExperiment;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.im.core.utils.MsgExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.chat.lightcamera.LightCameraInteractiveHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.resource.BaseInteractionMessageConf;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes29.dex */
public final class LightCameraInteractiveHelper {
    public static Message LIZ;
    public static final ArrayList<String> LIZIZ = CollectionsKt__CollectionsKt.arrayListOf("doing_what", "doing_what_reply", "doing_what_push_reply");
    public static final Map<Long, Boolean> LIZJ = new LinkedHashMap();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(612));

    public static boolean LJIIJ(Message message) {
        Integer numValueOf = Integer.valueOf(LIZJ(message));
        if (numValueOf != null && numValueOf.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LJIIJJI(Message message) {
        BaseContent baseContent;
        Object contentObj = null;
        if (message != null) {
            contentObj = message.getContentObj();
        }
        if ((contentObj instanceof BaseContent) && (baseContent = (BaseContent) contentObj) != null) {
            return baseContent.isTransMsg();
        }
        return false;
    }

    public static C1738830vF0 LIZIZ(Message message) {
        String str;
        if (message == null) {
            return null;
        }
        try {
            Map<String, String> ext = message.getExt();
            if (ext != null) {
                InterfaceC1738850vF2.LIZ.getClass();
                str = ext.get("a:light_camera");
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return (C1738830vF0) GsonUtil.LJ(C1738830vF0.class, str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.lig6.lig7", "gligcamconi", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static String LJ(Message message) {
        Integer numValueOf = Integer.valueOf(LIZJ(message));
        if (numValueOf != null && numValueOf.intValue() == 2) {
            return C0FEA.LIZ(R.string.__res_0x7f11439c);
        }
        if (LJIIJ(message)) {
            return C0FEA.LIZ(R.string.__res_0x7f11439e);
        }
        return null;
    }

    public static boolean LJI(Message message) {
        String str;
        if (message == null || LJIIJJI(message) || !C20456814uR.LIZJ(message)) {
            return false;
        }
        Map<String, String> ext = message.getExt();
        if (ext != null) {
            InterfaceC1738850vF2.LIZ.getClass();
            str = ext.get("a:light_camera");
        } else {
            str = null;
        }
        return !TextUtils.isEmpty(str);
    }

    public static boolean LJIIIIZZ(Message eachMsg) {
        C1738830vF0 c1738830vF0LIZIZ;
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (MsgExtKt.LIZIZ(eachMsg) || eachMsg.getMsgType() != 5 || !C20456814uR.LIZJ(eachMsg) || !LJI(eachMsg) || (c1738830vF0LIZIZ = LIZIZ(eachMsg)) == null || !c1738830vF0LIZIZ.LIZLLL()) {
            return false;
        }
        return true;
    }

    public static boolean LJIIIZ(Message message) {
        if (message != null) {
            long msgId = message.getMsgId();
            if (Intrinsics.areEqual(((LinkedHashMap) LIZJ).get(Long.valueOf(msgId)), Boolean.TRUE)) {
                return true;
            }
        }
        Integer numValueOf = Integer.valueOf(LIZJ(message));
        if (numValueOf != null && numValueOf.intValue() == 3) {
            return true;
        }
        return false;
    }

    public static int LIZJ(Message message) {
        Integer numLIZIZ;
        String localExtValue;
        Integer intOrNull;
        if (message != null && !LJIIJJI(message) && C20456814uR.LIZJ(message)) {
            Map<String, String> ext = message.getExt();
            String str = null;
            if (ext != null) {
                InterfaceC1738850vF2.LIZ.getClass();
                str = ext.get("a:light_camera");
            }
            if (TextUtils.isEmpty(str)) {
                return 0;
            }
            try {
                if (ImAddOrUpdateMsgOptExperiment.LIZ() && (localExtValue = message.getLocalExtValue("a:light_camera_interactive_role")) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(localExtValue)) != null) {
                    return intOrNull.intValue();
                }
                C1738830vF0 c1738830vF0 = (C1738830vF0) GsonUtil.LJ(C1738830vF0.class, str);
                if (c1738830vF0 == null || (numLIZIZ = c1738830vF0.LIZIZ()) == null) {
                    return 0;
                }
                return numLIZIZ.intValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.lig6.lig7", "gligcammsrol1", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.i("getLightCameraMsgRole " + e);
            }
        }
        return 0;
    }

    public static Map LIZLLL(String str) {
        String strLIZ;
        Long lValueOf = null;
        if (CollectionsKt___CollectionsKt.contains(LIZIZ, str)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C1738830vF0 c1738830vF0 = new C1738830vF0();
            C1738830vF0 c1738830vF0LIZIZ = LIZIZ(LIZ);
            if (c1738830vF0LIZIZ == null || (strLIZ = c1738830vF0LIZIZ.LIZ()) == null) {
                strLIZ = (String) LIZLLL.getValue();
            }
            c1738830vF0.LJFF(strLIZ);
            c1738830vF0.LJ(1);
            c1738830vF0.LJII(2);
            Message message = LIZ;
            if (message != null) {
                lValueOf = Long.valueOf(message.getMsgId());
            }
            c1738830vF0.LJI(lValueOf);
            InterfaceC1738850vF2.LIZ.getClass();
            linkedHashMap.put("a:light_camera", GsonUtil.LJIIJJI(c1738830vF0));
            return linkedHashMap;
        }
        LIZ = null;
        return null;
    }

    public static String LJFF(Message message) {
        boolean z;
        String strLIZ;
        String strLJII;
        if (LJIIJ(message)) {
            return "在干嘛?";
        }
        Integer numValueOf = Integer.valueOf(LIZJ(message));
        if (numValueOf != null && numValueOf.intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return null;
        }
        if (message != null) {
            C1738830vF0 c1738830vF0LIZIZ = LIZIZ(message);
            if (c1738830vF0LIZIZ != null) {
                strLIZ = c1738830vF0LIZIZ.LIZ();
            } else {
                strLIZ = null;
            }
            BaseInteractionMessageConf baseInteractionMessageConfLIZIZ = C1735120v91.LIZIZ(strLIZ, false, null, 6);
            if (baseInteractionMessageConfLIZIZ != null && (strLJII = baseInteractionMessageConfLIZIZ.LJII()) != null) {
                return strLJII;
            }
        }
        return C0FEA.LIZ(R.string.__res_0x7f114398);
    }

    @JvmStatic
    public static final boolean LJII(Message currentMessage) {
        String str;
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        if (LJIIJJI(currentMessage) || !C20456814uR.LIZJ(currentMessage)) {
            return false;
        }
        Map<String, String> ext = currentMessage.getExt();
        if (ext != null) {
            InterfaceC1738850vF2.LIZ.getClass();
            str = ext.get("a:light_camera");
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            C1738830vF0 c1738830vF0 = (C1738830vF0) GsonUtil.LJ(C1738830vF0.class, str);
            if (c1738830vF0 == null) {
                return false;
            }
            if (!c1738830vF0.LIZJ()) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.lig6.lig7", "isfligcamrep2", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static void LJIIL(String str) {
        Long lValueOf;
        if (ImAddOrUpdateMsgOptExperiment.LIZ()) {
            Message message = LIZ;
            if (message != null && CollectionsKt___CollectionsKt.contains(LIZIZ, str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setMessageReplyedV2 msgid ");
                sb.append(message.getMsgId());
                sb.append(" ,is Hit rips true");
                IMLog.i(StringBuilderCache.release(sb));
                LIZJ.put(Long.valueOf(message.getMsgId()), Boolean.TRUE);
                Task.call(new ACallableS399S0100000_12(message, 51), ImThreadManager.LJFF());
                return;
            }
            return;
        }
        if (LIZ == null || !CollectionsKt___CollectionsKt.contains(LIZIZ, str)) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setMessageReplyed msgid ");
        Message message2 = LIZ;
        if (message2 != null) {
            lValueOf = Long.valueOf(message2.getMsgId());
        } else {
            lValueOf = null;
        }
        sb2.append(lValueOf);
        sb2.append(" ,is Hit rips true");
        IMLog.i(StringBuilderCache.release(sb2));
        Message message3 = LIZ;
        if (message3 != null) {
            LIZJ.put(Long.valueOf(message3.getMsgId()), Boolean.TRUE);
        }
        Task.call(new Callable() { // from class: X.0vEz
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Map<String, String> ext;
                String str2;
                Map<String, String> ext2;
                Long lValueOf2 = null;
                try {
                    Message message4 = LightCameraInteractiveHelper.LIZ;
                    if (message4 == null || (ext = message4.getExt()) == null) {
                        str2 = null;
                    } else {
                        InterfaceC1738850vF2.LIZ.getClass();
                        str2 = ext.get("a:light_camera");
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        C1738830vF0 c1738830vF0 = (C1738830vF0) GsonUtil.LJ(C1738830vF0.class, str2);
                        if (c1738830vF0 == null) {
                            C559630LqQ.LJI(new NullPointerException("shootInteractiveExtensionInfo null"), false, false, 14);
                        } else {
                            c1738830vF0.LJII(3);
                            Message message5 = LightCameraInteractiveHelper.LIZ;
                            if (message5 != null && (ext2 = message5.getExt()) != null) {
                                InterfaceC1738850vF2.LIZ.getClass();
                                ext2.put("a:light_camera", GsonUtil.LJIIJJI(c1738830vF0));
                            }
                            Message message6 = LightCameraInteractiveHelper.LIZ;
                            UpdateMessageParam.LJIIIIZZ.getClass();
                            CommonExtKt.LJJLIIIJ(message6, new UpdateMessageParam.Builder().LIZ());
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.lig6.LightCameraInteractiveHelper$setMessageReplyed$2", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("setMessageReplyed msgid ");
                    Message message7 = LightCameraInteractiveHelper.LIZ;
                    if (message7 != null) {
                        lValueOf2 = Long.valueOf(message7.getMsgId());
                    }
                    sb3.append(lValueOf2);
                    sb3.append(' ');
                    sb3.append(e);
                    IMLog.i(StringBuilderCache.release(sb3));
                }
                return Unit.INSTANCE;
            }
        }, ImThreadManager.LJFF());
    }

    public static boolean LIZ(Message message, Context context) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        if (message == null || LJIIJJI(message) || !C20456814uR.LIZJ(message) || (numValueOf = Integer.valueOf(LIZJ(message))) == null || numValueOf.intValue() != 1) {
            return false;
        }
        long jLJ = C1754620veT.LJ(message.getConversationId());
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
        c0ff8.LIZ.LIZ = String.valueOf(jLJ);
        c0ff8.LIZ.LIZIZ = ConversationExtKt.LJIJI(message.getConversationId());
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "ConversationJumpHelper-enterConversation";
        IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(userRequestParam, null);
        if (iMUserLJIILJJIL == null) {
            return false;
        }
        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
        C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
        c0lkr.LIZIZ = iMUserLJIILJJIL.getUid();
        c0lkr.LJI = "mobEnterFrom";
        c0lkr.LJII = "mobEnterMethod";
        EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
        businessExtra.setEnterFromEnum(30);
        businessExtra.setNeedHalfScreen(true);
        businessExtra.setRelationTag(Integer.valueOf(iMUserLJIILJJIL.getFollowerStatus()));
        businessExtra.setTargetMsgId(Long.valueOf(message.getMsgId()));
        c0lkr.LJIIIIZZ = businessExtra;
        iChatRoomServiceLIZIZ.LJJLIIIJJI(context, c0lkr.LIZ(), null);
        return true;
    }
}

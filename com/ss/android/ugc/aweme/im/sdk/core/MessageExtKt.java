package com.ss.android.ugc.aweme.im.sdk.core;

import X.C0FF8;
import X.C11A6;
import X.C1723450uqC;
import X.C1726230uug;
import X.C1726240uuh;
import X.C1731290v2q;
import X.C1754270vdu;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.utils.MsgExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeExtension;
import com.ss.android.ugc.aweme.im.abtest.IMThreadRootMsgClickSetting;
import com.ss.android.ugc.aweme.im.abtest.ImThreadSetting;
import com.ss.android.ugc.aweme.im.abtest.ThreadEntranceMessageBlockSetting;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* loaded from: classes29.dex */
public final class MessageExtKt {
    public static final boolean LJIIJ(Message message) {
        if (message == null || message.getMsgType() != 27) {
            return false;
        }
        return true;
    }

    public static final boolean LJ(Message message) {
        if (message == null) {
            return false;
        }
        return Intrinsics.areEqual(message.getExt().get("a:disable_forward"), ProfileManager.VERSION);
    }

    public static final boolean LJI(Message message) {
        Object localCache;
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (MsgExtKt.LIZIZ(message) || ((localCache = message.getLocalCache(-30005)) != null && Intrinsics.areEqual(localCache, Boolean.TRUE))) {
            return true;
        }
        return false;
    }

    public static final boolean LJIIIIZZ(Message message) {
        if (message == null || !message.isRecalled() || !message.isThreadRoot()) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIIZ(Message message) {
        if (message != null) {
            if (message.getMsgType() == 27 || message.getMsgType() == 30) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final String LIZLLL(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        String str = null;
        if (message.getMsgType() == 5) {
            try {
                EmojiContent emojiContent = (EmojiContent) CommonExtKt.LJJJZ(message, EmojiContent.class, true);
                if (emojiContent == null) {
                    return null;
                }
                str = emojiContent.emojiType;
                return str;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.co.mes23", "gemty", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return str;
    }

    public static final boolean LJII(Message message) {
        String str;
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (message.getExt() != null) {
            str = message.getExt().get("a:msg_not_float");
        } else {
            str = null;
        }
        if (message.isSelf()) {
            if (Intrinsics.areEqual("sender", str)) {
                return true;
            }
        } else if (Intrinsics.areEqual("receiver", str)) {
            return true;
        }
        if (!Intrinsics.areEqual("both", str)) {
            return false;
        }
        return true;
    }

    public static final boolean LIZ(Message message) {
        if (message == null) {
            return true;
        }
        Object contentObj = message.getContentObj();
        if (contentObj == null) {
            contentObj = C1754270vdu.LIZIZ().LJLIL(message, true);
        }
        Integer numValueOf = null;
        if (!(contentObj instanceof BaseContent)) {
            contentObj = null;
        }
        BaseContent baseContent = (BaseContent) contentObj;
        C1726230uug[] c1726230uugArr = IMThreadRootMsgClickSetting.LIZ;
        int msgType = message.getMsgType();
        if (baseContent != null) {
            numValueOf = Integer.valueOf(baseContent.getType());
        }
        for (C1726230uug c1726230uug : (C1726230uug[]) IMThreadRootMsgClickSetting.LIZIZ.getValue()) {
            Integer numLIZIZ = c1726230uug.LIZIZ();
            if (numLIZIZ != null && numLIZIZ.intValue() == msgType) {
                if (numValueOf == null || c1726230uug.LIZ() == null || c1726230uug.LIZ().length == 0 || ArraysKt___ArraysKt.contains(c1726230uug.LIZ(), numValueOf.intValue())) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public static final boolean LIZIZ(Message message) {
        Integer numValueOf;
        if (message == null || !CommonExtKt.LJJJJIZL(message) || !ImThreadSetting.LIZ()) {
            return false;
        }
        if (C1754270vdu.LIZIZ().LJIIJ(message)) {
            IMModuleTag iMModuleTag = IMModuleTag.THREAD_INFO;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Message canLaunchThread, isPunishFoldMsg, msg = ");
            sb.append(message.getMsgId());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return false;
        }
        if (!C1731290v2q.LJIIL(message) && !CommonExtKt.LJJJLL(message)) {
            if (!C1754270vdu.LIZIZ().LJLL(message)) {
                IMModuleTag iMModuleTag2 = IMModuleTag.THREAD_INFO;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Message canLaunchThread, aweme status invalid, msg = ");
                sb2.append(message.getMsgId());
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                return false;
            }
            if (CommonExtKt.LJJIJL(message)) {
                IMModuleTag iMModuleTag3 = IMModuleTag.THREAD_INFO;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Message canLaunchThread, recall by system, msg = ");
                sb3.append(message.getMsgId());
                IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                return false;
            }
            Object contentObj = message.getContentObj();
            if (contentObj == null) {
                contentObj = C1754270vdu.LIZIZ().LJLIL(message, true);
            }
            if (!(contentObj instanceof BaseContent)) {
                contentObj = null;
            }
            BaseContent baseContent = (BaseContent) contentObj;
            C1726240uuh[] c1726240uuhArr = ThreadEntranceMessageBlockSetting.LIZ;
            int msgType = message.getMsgType();
            if (baseContent != null) {
                numValueOf = Integer.valueOf(baseContent.getType());
            } else {
                numValueOf = null;
            }
            if (!ThreadEntranceMessageBlockSetting.LIZ(msgType, numValueOf)) {
                return true;
            }
            IMModuleTag iMModuleTag4 = IMModuleTag.THREAD_INFO;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Message canLaunchThread, in black list, msg = ");
            sb4.append(message.getMsgId());
            IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb4), null);
            return false;
        }
        IMModuleTag iMModuleTag5 = IMModuleTag.THREAD_INFO;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("Message canLaunchThread, needHiding || needCracking, msg = ");
        sb5.append(message.getMsgId());
        IMLog2.LJIIJ(iMModuleTag5, StringBuilderCache.release(sb5), null);
        return false;
    }

    public static final boolean LIZJ(Message message) {
        Integer numValueOf;
        if (message != null && message.isThreadRoot() && !TextUtils.isEmpty(message.getThreadId()) && ImThreadSetting.LIZ()) {
            if (C1754270vdu.LIZIZ().LJIIJ(message)) {
                IMModuleTag iMModuleTag = IMModuleTag.THREAD_INFO;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Message canShowExternalThreadInfo, isPunishFoldMsg, msg = ");
                sb.append(message.getMsgId());
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                return false;
            }
            if (!C1731290v2q.LJIIL(message) && !CommonExtKt.LJJJLL(message)) {
                if (!C1754270vdu.LIZIZ().LJLL(message)) {
                    IMModuleTag iMModuleTag2 = IMModuleTag.THREAD_INFO;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Message canShowExternalThreadInfo, aweme status invalid, msg = ");
                    sb2.append(message.getMsgId());
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                    return false;
                }
                if (CommonExtKt.LJJIJL(message)) {
                    IMModuleTag iMModuleTag3 = IMModuleTag.THREAD_INFO;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Message canShowExternalThreadInfo, recall by system, msg = ");
                    sb3.append(message.getMsgId());
                    IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                    return false;
                }
                Object contentObj = message.getContentObj();
                if (contentObj == null) {
                    contentObj = C1754270vdu.LIZIZ().LJLIL(message, true);
                }
                if (!(contentObj instanceof BaseContent)) {
                    contentObj = null;
                }
                BaseContent baseContent = (BaseContent) contentObj;
                C1726240uuh[] c1726240uuhArr = ThreadEntranceMessageBlockSetting.LIZ;
                int msgType = message.getMsgType();
                if (baseContent != null) {
                    numValueOf = Integer.valueOf(baseContent.getType());
                } else {
                    numValueOf = null;
                }
                if (!ThreadEntranceMessageBlockSetting.LIZ(msgType, numValueOf)) {
                    return true;
                }
                IMModuleTag iMModuleTag4 = IMModuleTag.THREAD_INFO;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("Message canShowExternalThreadInfo, in black list, msg = ");
                sb4.append(message.getMsgId());
                IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb4), null);
                return false;
            }
            IMModuleTag iMModuleTag5 = IMModuleTag.THREAD_INFO;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("Message canShowExternalThreadInfo, needHiding || needCracking, msg = ");
            sb5.append(message.getMsgId());
            IMLog2.LJIIJ(iMModuleTag5, StringBuilderCache.release(sb5), null);
        }
        return false;
    }

    public static final Object LJFF(Message message, Continuation<? super Boolean> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId());
        if (conversationLJII == null) {
            Boolean boolBoxBoolean = Boxing.boxBoolean(false);
            Result.m1866constructorimpl(boolBoxBoolean);
            cancellableContinuationImpl.resumeWith(boolBoxBoolean);
        } else if (conversationLJII.isGroupChat()) {
            Boolean boolBoxBoolean2 = Boxing.boxBoolean(true);
            Result.m1866constructorimpl(boolBoxBoolean2);
            cancellableContinuationImpl.resumeWith(boolBoxBoolean2);
        } else {
            String str = message.getExt().get("a:relation_type");
            if (str != null) {
                Boolean boolBoxBoolean3 = Boxing.boxBoolean(Intrinsics.areEqual(str, "1:1"));
                Result.m1866constructorimpl(boolBoxBoolean3);
                cancellableContinuationImpl.resumeWith(boolBoxBoolean3);
            } else {
                String strLJII = C11A6.LJII(conversationLJII);
                if (strLJII != null) {
                    C0FF8 c0ff8 = new C0FF8();
                    c0ff8.LIZ.LIZ = strLJII;
                    c0ff8.LIZ.LJ = "MessageGetDoubleFollowRelation";
                    c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                    IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS892S0100000_8(cancellableContinuationImpl, (CancellableContinuation<? super Boolean>) 232));
                } else {
                    Boolean boolBoxBoolean4 = Boxing.boxBoolean(false);
                    Result.m1866constructorimpl(boolBoxBoolean4);
                    cancellableContinuationImpl.resumeWith(boolBoxBoolean4);
                }
            }
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static final void LJIIJJI(Aweme aweme, Message message, String str, boolean z) {
        if (LJIIJ(message)) {
            AwemeExtension.LJIILIIL(aweme);
            IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "setSupportImEdit", null);
        }
        if (LJIIIZ(message)) {
            AwemeExtension.LJIILJJIL(aweme);
            IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "setSupportMessageIndex", null);
        }
        if (aweme != null) {
            AwemeExtension.LJIIJJI(aweme, str);
        }
        if (z && message != null) {
            if ((message.getMsgType() == 27 || message.getMsgType() == 30) && aweme != null) {
                AwemeExtension.LJIIL(aweme);
            }
        }
    }
}

package com.ss.android.ugc.aweme.im.business.sharemergepage.util;

import X.C1729600v07;
import X.C1731290v2q;
import X.C1736770vBg;
import X.C1740710vI2;
import X.C1754270vdu;
import X.C539460Kyz;
import X.C576730Mcu;
import X.C580490Miy;
import X.C580520Mj1;
import Y.AConsumerS100S0100000_13;
import Y.AFunctionS446S0100000_13;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ShareMergeMsgDefaultTextConfigExperiment;
import com.ss.android.ugc.aweme.im.abtest.ShareMergeSupportWhiteMsgConfigExperiment;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AIPlogMsgContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.PrepareMergeMsgCardContentRequest;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeItem;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes6.dex */
public final class ShareMergeUtils {
    public static final ShareMergeUtils LIZ = new ShareMergeUtils();
    public static final ConcurrentHashMap<Long, Disposable> LIZIZ = new ConcurrentHashMap<>();

    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZIZ(com.bytedance.im.core.model.Message r6) {
        /*
            java.lang.String r0 = "originMsg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = X.C195700iO.LIZ
            r5 = 0
            if (r0 != 0) goto Lb
            return r5
        Lb:
            java.util.Map r1 = r6.getLocalExt()
            if (r1 == 0) goto L1c
            java.lang.String r0 = "a:pre_merge_msgid_convid_list"
            java.lang.Object r2 = r1.get(r0)
            java.lang.String r2 = (java.lang.String) r2
        L19:
            if (r2 == 0) goto L54
            goto L1e
        L1c:
            r2 = r5
            goto L19
        L1e:
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Exception -> L32
            X.087m r0 = new X.087m     // Catch: java.lang.Exception -> L32
            r0.<init>()     // Catch: java.lang.Exception -> L32
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Exception -> L32
            java.lang.Object r4 = r1.fromJson(r2, r0)     // Catch: java.lang.Exception -> L32
            java.util.ArrayList r4 = (java.util.ArrayList) r4     // Catch: java.lang.Exception -> L32
            goto L52
        L32:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.bu.sharemergepage.uti.ShareMergeUtils"
            java.lang.String r2 = "getOriginMsgAccessChain"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "ShareUnAuthorizedRefresher parse from json error "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZJ(r0)
            return r5
        L52:
            if (r4 != 0) goto L59
        L54:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
        L59:
            X.0FF3 r3 = new X.0FF3
            long r0 = r6.getMsgId()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            long r0 = r6.getConversationShortId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r3.<init>(r2, r0)
            r4.add(r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.sharemergepage.util.ShareMergeUtils.LIZIZ(com.bytedance.im.core.model.Message):java.util.List");
    }

    public static void LJ(Message message) {
        long jLongValue;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(message, "message");
        if (C580490Miy.LIZIZ && message.getMsgStatus() == 0) {
            String str = message.getLocalExt().get("a:is_share_merge_fake_add_time_s");
            if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            Long lValueOf = Long.valueOf(C539460Kyz.LIZ() / 1000);
            if (lValueOf.longValue() != 0 && lValueOf.longValue() - jLongValue > C580490Miy.LIZ && !PlatformAbility.LIZIZ.getShareMerge().LIZJ()) {
                message.setMsgStatus(3);
                message.getLocalExt().remove("a:is_share_merge_fake_add_time_s");
                UpdateMessageParam.LJIIIIZZ.getClass();
                UpdateMessageParam.Builder builder = new UpdateMessageParam.Builder();
                builder.LIZLLL = true;
                builder.LIZIZ = true;
                CommonExtKt.LJJLIIIJ(message, builder.LIZ());
            }
        }
    }

    public static void LIZLLL(Message message) {
        ShareMergeContent shareMergeContent;
        Intrinsics.checkNotNullParameter(message, "message");
        if (C580520Mj1.LIZIZ && message.getMsgType() == 136) {
            String content = message.getContent();
            Object contentObj = message.getContentObj();
            if ((contentObj instanceof ShareMergeContent) && (shareMergeContent = (ShareMergeContent) contentObj) != null) {
                if (shareMergeContent.isCopyReady()) {
                    C1736770vBg.LJIL(message);
                    return;
                }
                long jLIZ = C539460Kyz.LIZ() / 1000;
                Map<String, String> localExt = message.getLocalExt();
                Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                localExt.put("a:is_share_merge_fake_add_time_s", String.valueOf(jLIZ));
                Disposable disposable = LIZIZ.get(Long.valueOf(message.getMsgId()));
                if (disposable != null) {
                    disposable.dispose();
                }
                long originConvId = shareMergeContent.getOriginConvId();
                List<ShareMergeItem> msgids = shareMergeContent.getMsgids();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(msgids, 10));
                Iterator<T> it = msgids.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(((ShareMergeItem) it.next()).getMsgId()));
                }
                message.setMsgStatus(0);
                UpdateMessageParam.LJIIIIZZ.getClass();
                UpdateMessageParam.Builder builder = new UpdateMessageParam.Builder();
                builder.LIZLLL = true;
                builder.LIZIZ = true;
                CommonExtKt.LJJLIIIJ(message, builder.LIZ());
                LIZIZ.put(Long.valueOf(message.getMsgId()), CommonNetApiUtil.prepareMergeMsgCardContent(new PrepareMergeMsgCardContentRequest(originConvId, arrayList, content)).map(new AFunctionS446S0100000_13(AFLambdaS367S0000000_13.get$arr$(134), 23)).subscribeOn(Schedulers.io()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(message, 444), 63), new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(message, 445), 63)));
                return;
            }
            IMLog.LIZJ("share_merge_new can not find content");
            return;
        }
        C1736770vBg.LJIL(message);
    }

    public static String LIZJ(int i, int i2) {
        String strLIZ = ShareMergeMsgDefaultTextConfigExperiment.LIZ(i, i2);
        if (strLIZ == null) {
            return C576730Mcu.LIZIZ(i, i2, AFLambdaS332S0000000_34.get$arr$(444));
        }
        return strLIZ;
    }

    public static String LIZ(Message msg, boolean z) {
        boolean zLIZIZ;
        String text;
        String msgHint;
        String strGeneratePlogHint;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.isRecalled()) {
            String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114a41);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        int type = 0;
        if (CommonExtKt.LJJJLL(msg)) {
            zLIZIZ = false;
        } else {
            zLIZIZ = ShareMergeSupportWhiteMsgConfigExperiment.LIZIZ(msg);
        }
        Object obj = null;
        if (zLIZIZ || msg.getMsgType() == -2) {
            if (C1731290v2q.LJIIL(msg)) {
                String strLJIIJJI = C1729600v07.LJIIJJI(msg);
                if (IMExtensionsKt.isNonNullOrEmpty(strLJIIJJI)) {
                    if (strLJIIJJI == null) {
                        return "";
                    }
                    return strLJIIJJI;
                }
            }
            if (msg.getMsgType() == 155) {
                Object contentObj = msg.getContentObj();
                if (contentObj == null) {
                    contentObj = C1754270vdu.LIZIZ().LJLIL(msg, true);
                }
                if (!(contentObj instanceof AIPlogMsgContent)) {
                    contentObj = null;
                }
                AIPlogMsgContent aIPlogMsgContent = (AIPlogMsgContent) contentObj;
                if (aIPlogMsgContent != null && (strGeneratePlogHint = aIPlogMsgContent.generatePlogHint(true)) != null) {
                    return strGeneratePlogHint;
                }
            }
            if (msg.getMsgType() == 26) {
                Object contentObj2 = msg.getContentObj();
                if (contentObj2 == null) {
                    contentObj2 = C1754270vdu.LIZIZ().LJLIL(msg, true);
                }
                if (!(contentObj2 instanceof BaseContent)) {
                    contentObj2 = null;
                }
                BaseContent baseContent = (BaseContent) contentObj2;
                if (baseContent != null && baseContent.getType() == 2618) {
                    Object contentObj3 = msg.getContentObj();
                    if (contentObj3 == null) {
                        contentObj3 = C1754270vdu.LIZIZ().LJLIL(msg, true);
                    }
                    if (contentObj3 instanceof ShareWebContent) {
                        obj = contentObj3;
                    }
                    BaseContent baseContent2 = (BaseContent) obj;
                    if (baseContent2 == null || (msgHint = baseContent2.getMsgHint()) == null) {
                        return "";
                    }
                    return msgHint;
                }
            }
            Object contentObj4 = msg.getContentObj();
            if (contentObj4 == null) {
                contentObj4 = C1754270vdu.LIZIZ().LJLIL(msg, true);
            }
            if (!(contentObj4 instanceof TextContent)) {
                contentObj4 = null;
            }
            TextContent textContent = (TextContent) contentObj4;
            if (textContent != null && (text = textContent.getText()) != null) {
                return new Regex("\n").replace(new Regex("\r").replace(text, " "), " ");
            }
        }
        if (!z) {
            return "";
        }
        int msgType = msg.getMsgType();
        Object contentObj5 = msg.getContentObj();
        if (contentObj5 == null) {
            contentObj5 = C1754270vdu.LIZIZ().LJLIL(msg, true);
        }
        if (contentObj5 instanceof BaseContent) {
            obj = contentObj5;
        }
        BaseContent baseContent3 = (BaseContent) obj;
        if (baseContent3 != null) {
            type = baseContent3.getType();
        }
        return LIZJ(msgType, type);
    }
}

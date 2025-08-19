package kotlin.jvm.internal;

import X.C1723450uqC;
import X.C1731290v2q;
import X.C532290KnQ;
import X.InterfaceC534120KqN;
import androidx.core.util.Consumer;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.core.GlobalMsgObserver;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.model.ActionTaskModel;
import com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor;
import com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ActionTaskManager;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.im.notification.ImAwemeMsgPushInsertFeedHelper;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.ugc.aweme.IMShareRecordStruct;
import com.ss.ugc.aweme.IMShareStruct;
import com.ss.ugc.aweme.IMSmartEmojiStruct;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class ALambdaS7S3200000_41 extends Lambda implements Function1 {
    public final int $t;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;
    public String s2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS7S3200000_41 aLambdaS7S3200000_41, Object obj) {
        ((Boolean) obj).booleanValue();
        BaseActionTaskExecutor baseActionTaskExecutor = (BaseActionTaskExecutor) ((Ref.ObjectRef) aLambdaS7S3200000_41.l4).element;
        if (baseActionTaskExecutor != null) {
            baseActionTaskExecutor.onNewTaskIgnoredByIdConflict((ActionTaskModel) aLambdaS7S3200000_41.l3);
        }
        ActionTaskManager actionTaskManager = ActionTaskManager.INSTANCE;
        LuckyDogLogger.i(ActionTaskManager.b, "发生 globalTaskId冲突, 忽略新任务 继续老任务");
        String str = aLambdaS7S3200000_41.s0;
        ActionTaskModel actionTaskModel = (ActionTaskModel) aLambdaS7S3200000_41.l3;
        actionTaskManager.getClass();
        ActionTaskManager.LJJIIZI(str, "same_task_conflict", actionTaskModel);
        ((Ref.ObjectRef) aLambdaS7S3200000_41.l4).element = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS7S3200000_41 aLambdaS7S3200000_41, Object obj) {
        ((Boolean) obj).booleanValue();
        ((BaseActionTaskExecutor) aLambdaS7S3200000_41.l4).stop();
        ActionTaskManager actionTaskManager = ActionTaskManager.INSTANCE;
        actionTaskManager.LJIJI(aLambdaS7S3200000_41.s1);
        actionTaskManager.LJJIIJ(aLambdaS7S3200000_41.s1);
        LuckyDogLogger.i(ActionTaskManager.b, "发生 globalTaskId冲突, 停止老任务");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.1Cwc] */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS7S3200000_41 aLambdaS7S3200000_41, Object obj) {
        String conversationId;
        long conversationShortId;
        long msgId;
        String uuid;
        String strLJ;
        Integer intOrNull;
        String str;
        Integer numValueOf;
        Map<String, String> ext;
        Map<String, String> ext2;
        String str2;
        Long longOrNull;
        final IMUser iMUser = (IMUser) obj;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(aLambdaS7S3200000_41.s1);
        final IMShareStruct iMShareStruct = new IMShareStruct();
        Message message = (Message) aLambdaS7S3200000_41.l3;
        String str3 = aLambdaS7S3200000_41.s2;
        IMShareRecordStruct iMShareRecordStruct = new IMShareRecordStruct();
        if (conversationLJII != null) {
            conversationId = conversationLJII.getConversationId();
        } else {
            conversationId = null;
        }
        iMShareRecordStruct.convId = conversationId;
        long jLongValue = 0;
        if (conversationLJII != null) {
            conversationShortId = conversationLJII.getConversationShortId();
        } else {
            conversationShortId = 0;
        }
        iMShareRecordStruct.convShortId = conversationShortId;
        if (message != null) {
            msgId = message.getMsgId();
        } else {
            msgId = 0;
        }
        iMShareRecordStruct.messageId = msgId;
        if (message != null) {
            uuid = message.getUuid();
        } else {
            uuid = null;
        }
        iMShareRecordStruct.clientMessageId = uuid;
        if (str3 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str3)) != null) {
            jLongValue = longOrNull.longValue();
        }
        iMShareRecordStruct.fromUid = jLongValue;
        if (message != null) {
            strLJ = C1731290v2q.LJ(message);
        } else {
            strLJ = null;
        }
        iMShareRecordStruct.shareId = strLJ;
        iMShareStruct.shareRecords = CollectionsKt__CollectionsJVMKt.listOf(iMShareRecordStruct);
        int iIntValue = 0;
        iMShareStruct.showQuickReply = false;
        try {
            List<String> listLJIJJLI = IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getEmojiService().LJIJJLI(message);
            if (listLJIJJLI != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIJJLI, 10));
                for (String str4 : listLJIJJLI) {
                    IMSmartEmojiStruct iMSmartEmojiStruct = new IMSmartEmojiStruct();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('[');
                    sb.append(str4);
                    sb.append(']');
                    iMSmartEmojiStruct.name = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('[');
                    sb2.append(str4);
                    sb2.append("][");
                    sb2.append(str4);
                    sb2.append("][");
                    sb2.append(str4);
                    sb2.append(']');
                    iMSmartEmojiStruct.label = StringBuilderCache.release(sb2);
                    arrayList.add(iMSmartEmojiStruct);
                }
                iMShareStruct.smartEmojis = arrayList;
            }
            if (message == null || (ext2 = message.getExt()) == null || (str2 = ext2.get("a:use_default_emoji")) == null) {
                intOrNull = null;
            } else {
                intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str2);
            }
            JSONObject jSONObject = new JSONObject();
            if (intOrNull != null) {
                iIntValue = intOrNull.intValue();
            }
            jSONObject.put("use_default_emoji", iIntValue);
            if (message != null && (ext = message.getExt()) != null) {
                str = ext.get("a:log_id");
            } else {
                str = null;
            }
            jSONObject.put("log_id", str);
            iMShareStruct.smartEmojiExtra = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            IMModuleTag iMModuleTag = IMModuleTag.SHARE;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("smartEmojiExtra=");
            sb3.append(iMShareStruct.smartEmojiExtra);
            sb3.append(",smartEmojis.size=");
            List<IMSmartEmojiStruct> list = iMShareStruct.smartEmojis;
            if (list != null) {
                numValueOf = Integer.valueOf(list.size());
            } else {
                numValueOf = null;
            }
            sb3.append(numValueOf);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.no.ImAwemeMsgPushInsertFeedHelper$onReceiveNoticeNoConsume$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        ?? r3 = new Consumer() { // from class: X.1Cwc
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj2) {
                Aweme aweme = (Aweme) obj2;
                if (aweme != null) {
                    aweme.imShare = iMShareStruct;
                    if (aweme.getRelationLabel() != null) {
                        RelationDynamicLabel relationLabel = aweme.getRelationLabel();
                        if (relationLabel != null) {
                            IMUser iMUser2 = iMUser;
                            relationLabel.setType(93);
                            InterfaceC1844120xyp familiarFeed = PlatformAbility.LIZIZ.getFamiliarFeed();
                            IMUser.Companion.getClass();
                            relationLabel.setUserList(familiarFeed.LIZIZ(CollectionsKt__CollectionsKt.mutableListOf(IMUser.Companion.LIZLLL(iMUser2))));
                            return;
                        }
                        return;
                    }
                    if (aweme == null) {
                        return;
                    }
                    RelationDynamicLabel relationDynamicLabel = new RelationDynamicLabel();
                    IMUser iMUser3 = iMUser;
                    relationDynamicLabel.setCount(1);
                    relationDynamicLabel.setType(93);
                    InterfaceC1844120xyp familiarFeed2 = PlatformAbility.LIZIZ.getFamiliarFeed();
                    IMUser.Companion.getClass();
                    relationDynamicLabel.setUserList(familiarFeed2.LIZIZ(CollectionsKt__CollectionsKt.mutableListOf(IMUser.Companion.LIZLLL(iMUser3))));
                    aweme.setRelationLabel(relationDynamicLabel);
                }
            }
        };
        Map<String, Integer> map = ImAwemeMsgPushInsertFeedHelper.LIZ;
        Message message2 = (Message) aLambdaS7S3200000_41.l3;
        if (message2 != null) {
            long msgId2 = message2.getMsgId();
            if (!ImAwemeMsgPushInsertFeedHelper.LIZJ) {
                ImAwemeMsgPushInsertFeedHelper.LIZJ = true;
                C532290KnQ.LIZIZ();
                GlobalMsgObserver.a.addObserver((InterfaceC534120KqN) ImAwemeMsgPushInsertFeedHelper.LIZLLL.getValue());
            }
            ImAwemeMsgPushInsertFeedHelper.LIZIZ.put(Long.valueOf(msgId2), message2);
        }
        PlatformAbility.LIZIZ.getCommonFeed().LJJIJ(aLambdaS7S3200000_41.s0, r3, (String) ((Ref.ObjectRef) aLambdaS7S3200000_41.l4).element);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS7S3200000_41(String str, String str2, Message message, String str3, Ref.ObjectRef<String> objectRef, String str4) {
        super(1);
        this.$t = str4;
        this.s1 = str;
        this.l3 = str2;
        this.s0 = message;
        this.l4 = str3;
        this.s2 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S3200000_41(Ref.ObjectRef objectRef, String str, String str2, ActionTaskModel actionTaskModel, String str3, int i) {
        super(1);
        this.$t = i;
        this.l4 = objectRef;
        this.s2 = str;
        this.s1 = str2;
        this.l3 = actionTaskModel;
        this.s0 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S3200000_41(BaseActionTaskExecutor baseActionTaskExecutor, String str, String str2, ActionTaskModel actionTaskModel, String str3, int i) {
        super(1);
        this.$t = i;
        this.l4 = baseActionTaskExecutor;
        this.s2 = str;
        this.s1 = str2;
        this.l3 = actionTaskModel;
        this.s0 = str3;
    }
}

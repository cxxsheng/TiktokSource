package com.ss.android.ugc.aweme.hamlet.impl.message;

import X.InterfaceC1710080uUd;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationListObserver;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS363S0000000_10;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class PetIncubateDataSource {
    public static Integer LIZIZ;
    public static Integer LIZJ;
    public static String LIZ = "";
    public static final PetIncubateDataSource$conversationListObserver$1 LIZLLL = new InterfaceC1710080uUd() { // from class: com.ss.android.ugc.aweme.hamlet.impl.message.PetIncubateDataSource$conversationListObserver$1
        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ int getSortSeq() {
            return 0;
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onAddMembers(List list) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onCreateConversation(Conversation conversation) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onDeleteConversation(Conversation conversation, DeleteConversationInfo deleteConversationInfo) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onDissolveConversation(Conversation conversation) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onLeaveConversation(Conversation conversation) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onLoadMember2(String str, List list) {
            IConversationObserver.CC.$default$onLoadMember2(this, str, list);
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onPreloadMember(Map map) {
            IConversationObserver.CC.$default$onPreloadMember(this, map);
        }

        @Override // com.bytedance.im.core.model.IConversationListObserver
        public final /* synthetic */ void onQueryConversationPage(List list, boolean z, long j, String str, TraceLog traceLog) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onRemoveMembers(List list) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onTopMessageUpdate(Conversation conversation) {
            IConversationObserver.CC.$default$onTopMessageUpdate(this, conversation);
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ boolean onUpdateConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
            return IConversationObserver.CC.$default$onUpdateConversation(this, conversation, updateConversationInfo);
        }

        @Override // com.bytedance.im.core.model.IConversationListObserver
        public final /* synthetic */ void onUpdateConversation2(UpdateConversationInfo updateConversationInfo) {
            IConversationListObserver.CC.$default$onUpdateConversation2(this, updateConversationInfo);
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onUpdateConversationInternal(Conversation conversation, int i) {
            IConversationObserver.CC.$default$onUpdateConversationInternal(this, conversation, i);
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onUpdateMembers(List list) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onUpdateStrangerConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
            IConversationObserver.CC.$default$onUpdateStrangerConversation(this, conversation, updateConversationInfo);
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final void onUpdateConversation(Conversation conversation, int i) {
            Map<String, String> ext;
            ConversationCoreInfo coreInfo;
            Lazy lazy = LogUtil.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onUpdateConversation reason=");
            sb.append(i);
            sb.append(",con=");
            if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null) {
                ext = coreInfo.getExt();
            } else {
                ext = null;
            }
            sb.append(ext);
            LogUtil.LIZ("PetIncubateDataSource", StringBuilderCache.release(sb));
            if (conversation != null && Intrinsics.areEqual(String.valueOf(conversation.getConversationShortId()), PetIncubateDataSource.LIZ)) {
                if (i == 21 || i == 5) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("conversation=");
                    sb2.append(conversation);
                    LogUtil.LIZ("PetIncubateDataSource", StringBuilderCache.release(sb2));
                    PetIncubateDataSource.LIZ(conversation, AFLambdaS363S0000000_10.get$arr$(36));
                }
            }
        }
    };

    public static void LIZ(Conversation conversation, Function1 callback) {
        Map<String, String> ext;
        String str;
        JSONObject jSONObjectOptJSONObject;
        String str2 = "real_days";
        Intrinsics.checkNotNullParameter(callback, "callback");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("state", 0);
        linkedHashMap.put("day", -1);
        if (conversation != null) {
            try {
                ConversationCoreInfo coreInfo = conversation.getCoreInfo();
                if (coreInfo != null && (ext = coreInfo.getExt()) != null && (str = ext.get("a:pet_elf_parenting")) != null) {
                    JSONObject jSONObject = new JSONObject(str);
                    Lazy lazy = LogUtil.LIZ;
                    LogUtil.LIZ("PetIncubateDataSource", "getIncubateState petElfInfo " + jSONObject);
                    if (Intrinsics.areEqual(jSONObject.opt("incubate"), (Object) 0) && jSONObject.has("accept_msg_id_str")) {
                        linkedHashMap.put("state", 2);
                    }
                    if (Intrinsics.areEqual(jSONObject.opt("incubate"), (Object) 1) && jSONObject.has("accept_msg_id_str")) {
                        linkedHashMap.put("state", 1);
                        linkedHashMap.put("day", 3);
                        String str3 = ext.get("a:consecutive_chat_data");
                        if (str3 != null) {
                            JSONObject jSONObject2 = new JSONObject(str3);
                            LogUtil.LIZ("PetIncubateDataSource", "getIncubateState chatData " + jSONObject2);
                            long currentTime = TimeManager.INSTANCE.getCurrentTime() / ((long) 1000);
                            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("flame_infos");
                            if (jSONArrayOptJSONArray != null) {
                                int length = jSONArrayOptJSONArray.length();
                                for (int i = 0; i < length; i++) {
                                    JSONObject jSONObject3 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                                    if (jSONObject3.optInt("start") < currentTime && currentTime < jSONObject3.optInt("end")) {
                                        if (!jSONObject3.has("real_days")) {
                                            str2 = "days";
                                        }
                                        linkedHashMap.put("day", Integer.valueOf(3 - jSONObject3.optInt(str2)));
                                    }
                                }
                                jSONObjectOptJSONObject = jSONObject2.optJSONObject("consecutive_count_info");
                                if (jSONObjectOptJSONObject != null && currentTime < jSONObjectOptJSONObject.optInt("expire_time")) {
                                    linkedHashMap.put("day", Integer.valueOf(3 - jSONObjectOptJSONObject.optInt("consecutive_count")));
                                }
                            } else {
                                jSONObjectOptJSONObject = jSONObject2.optJSONObject("consecutive_count_info");
                                if (jSONObjectOptJSONObject != null) {
                                    linkedHashMap.put("day", Integer.valueOf(3 - jSONObjectOptJSONObject.optInt("consecutive_count")));
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.mes.PetIncubateDataSource", "getIncubateData", "java/lang/Throwable", ProfileManager.VERSION);
                LogUtil.LIZJ("PetIncubateDataSource", "getIncubateData, error", th);
            }
        }
        Lazy lazy2 = LogUtil.LIZ;
        LogUtil.LIZ("PetIncubateDataSource", "getIncubateState res" + linkedHashMap + ",curState=" + LIZIZ + ",curDay=" + LIZJ);
        if (!Intrinsics.areEqual(linkedHashMap.get("state"), LIZIZ) || !Intrinsics.areEqual(linkedHashMap.get("day"), LIZJ)) {
            Object obj = linkedHashMap.get("state");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            LIZIZ = (Integer) obj;
            Object obj2 = linkedHashMap.get("day");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
            LIZJ = (Integer) obj2;
            LogUtil.LIZ("PetIncubateDataSource", "update state res" + linkedHashMap + ",curState=" + LIZIZ + ",curDay=" + LIZJ);
            callback.invoke(linkedHashMap);
        }
    }
}

package com.bytedance.im.core.internal.link.handler.conversation;

import androidx.core.view.ViewCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.db.IMConversationDaoReadDelegate;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.ConversationExtUtilKt;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.BatchUpsertConversationSettingExtInfoRequestBody;
import com.bytedance.im.core.proto.ConversationOperationStatus;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.proto.UpsertConversationSettingExtInfoRequestBody;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes37.dex */
public final class BatchUpsertConversationSettingExtHandler extends IMBaseHandler<ArrayList<Conversation>> {
    public boolean d;
    public String e;

    public static final class Companion {
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    static {
        new Companion();
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.LOW, DbType.CONV);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        if (useHandlerExecutor(ViewCompat.MEASURED_STATE_TOO_SMALL)) {
            return ExecutorType.DEFAULT;
        }
        return null;
    }

    public BatchUpsertConversationSettingExtHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.BATCH_UPSERT_CONVERSATION_SETTING_EXT_INFO.getValue(), iMSdkContext);
        this.e = "";
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        Intrinsics.checkNotNull(requestItem);
        if (requestItem.e.body != null && requestItem.e.body.batch_upsert_conversation_setting_ext_info_body != null && requestItem.e.body.batch_upsert_conversation_setting_ext_info_body.status != null) {
            Integer num = requestItem.e.body.batch_upsert_conversation_setting_ext_info_body.status;
            int value = ConversationOperationStatus.OP_SUCCEED.getValue();
            if (num != null && num.intValue() == value && requestItem.e.body.batch_upsert_conversation_setting_ext_info_body.success_setting_infos != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public BatchUpsertConversationSettingExtHandler(IMSdkContext iMSdkContext, IRequestListener<ArrayList<Conversation>> iRequestListener) {
        super(IMCMD.BATCH_UPSERT_CONVERSATION_SETTING_EXT_INFO.getValue(), iMSdkContext, iRequestListener);
        this.e = "";
    }

    public final void F3(final String type, final List list) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (list != null && !list.isEmpty()) {
            this.e = type;
            execute("BatchUpsertConversationSettingExtHandler_batchUpsertSettingExt", new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.conversation.BatchUpsertConversationSettingExtHandler$batchUpsertSettingExt$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    String str;
                    if (Intrinsics.areEqual(type, "type_fold_box")) {
                        str = "a:s_is_folded";
                    } else {
                        str = "";
                    }
                    Iterator<Long> it = list.iterator();
                    ArrayList arrayList = null;
                    while (it.hasNext()) {
                        Conversation conversationQ0 = this.getConversationListModel().Q0(it.next().longValue());
                        if (conversationQ0 != null && conversationQ0.getSettingInfo() != null) {
                            HashMap map = new HashMap(conversationQ0.getSettingInfo().getExt());
                            map.put(str, ProfileManager.VERSION);
                            String str2 = (String) map.get("a:show_msg_box_notice");
                            String str3 = String.format("%010d", Arrays.copyOf(new Object[]{Long.valueOf(System.currentTimeMillis() / 1000)}, 1));
                            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                            if (str2 != null && str2.length() != 0) {
                                String str4 = (String) StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null).get(1);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(str3);
                                sb.append(':');
                                sb.append(str4);
                                map.put("a:show_msg_box_notice", StringBuilderCache.release(sb));
                            } else {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(str3);
                                sb2.append(":0");
                                map.put("a:show_msg_box_notice", StringBuilderCache.release(sb2));
                            }
                            conversationQ0.getSettingInfo().setExt(map);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(conversationQ0);
                        }
                    }
                    return arrayList;
                }
            }, new ITaskCallback() { // from class: com.bytedance.im.core.internal.link.handler.conversation.BatchUpsertConversationSettingExtHandler$batchUpsertSettingExt$2
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    this.a.H3(null, null, 0, (ArrayList) obj, null);
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r0v34, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v36, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v38, types: [T, java.lang.Object] */
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(final RequestItem item, final Runnable runnable) {
        boolean z;
        int iIntValue;
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.p3() && z3(item)) {
            z = true;
        } else {
            z = false;
        }
        Integer num = (Integer) item.k3(0);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        if (iIntValue == 1) {
            objectRef.element = item.k3(1);
            objectRef2.element = item.k3(2);
            objectRef3.element = item.k3(3);
        }
        ConversationSettingInfo conversationSettingInfo = null;
        if (z) {
            List<com.bytedance.im.core.proto.ConversationSettingInfo> list = item.e.body.batch_upsert_conversation_setting_ext_info_body.success_setting_infos;
            final List<Long> list2 = item.e.body.batch_upsert_conversation_setting_ext_info_body.fail_conversation_short_ids;
            Intrinsics.checkNotNull(list);
            ArrayList arrayList = new ArrayList();
            HashSet hashSet = new HashSet();
            for (com.bytedance.im.core.proto.ConversationSettingInfo conversationSettingInfo2 : list) {
                IMConversationDaoReadDelegate iMConversationDaoReadDelegate = getIMConversationDaoReadDelegate();
                String str = conversationSettingInfo2.conversation_id;
                Integer conversation_type = conversationSettingInfo2.conversation_type;
                Intrinsics.checkNotNullExpressionValue(conversation_type, "conversation_type");
                conversation_type.intValue();
                final Conversation conversationK3 = iMConversationDaoReadDelegate.k3(str);
                ConversationSettingInfo conversationSettingInfoI3 = getConvertUtils().i3(conversationSettingInfo, conversationSettingInfo2);
                if (conversationK3 != null) {
                    conversationK3.setSettingInfo(conversationSettingInfoI3);
                    ConversationExtUtilKt.LJJIIJ(conversationK3, this.imSdkContext);
                    writeKvDB("BatchUpsertConversationSettingExt", DbExePriority.NORMAL, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.conversation.BatchUpsertConversationSettingExtHandler$processResponse$1
                        @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                        public final Object LJLJLLL() {
                            return Integer.valueOf(this.a.getIMConversationKvDaoDelegate().insertOrUpdateKV(conversationK3.getConversationId(), MapsKt__MapsKt.toMap(ConversationExtUtilKt.LJFF(conversationK3, this.a.imSdkContext))));
                        }
                    });
                    hashSet.add(IMEnum.ConversationChangeReason.LOCAL_KV_CHANGE);
                }
                getIMConversationSettingDaoDelegate().insertOrUpdate(conversationSettingInfoI3);
                hashSet.add(IMEnum.ConversationChangeReason.SETTING_INFO_CHANGE);
                Map<String, String> ext = conversationSettingInfoI3.getExt();
                Intrinsics.checkNotNullExpressionValue(ext, "getExt(...)");
                if (Intrinsics.areEqual(this.e, "type_fold_box") && ext.get("a:s_is_folded") != null) {
                    if (Intrinsics.areEqual("0", String.valueOf(ext.get("a:s_is_folded")))) {
                        getIMConversationDaoDelegate().addOrRemoveConversationFromFoldBox(conversationSettingInfo2.conversation_id, 0);
                        hashSet.add(IMEnum.ConversationChangeReason.REFRESH_ALL);
                    } else if (Intrinsics.areEqual(ProfileManager.VERSION, String.valueOf(ext.get("a:s_is_folded")))) {
                        getIMConversationDaoDelegate().addOrRemoveConversationFromFoldBox(conversationSettingInfo2.conversation_id, 1);
                        hashSet.add(IMEnum.ConversationChangeReason.REFRESH_ALL);
                    }
                }
                if (conversationK3 != null) {
                    arrayList.add(conversationK3);
                }
                conversationSettingInfo = null;
            }
            final Pair pair = new Pair(arrayList, hashSet);
            final int i = iIntValue;
            getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.conversation.BatchUpsertConversationSettingExtHandler$handleResponse$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BatchUpsertConversationSettingExtHandler batchUpsertConversationSettingExtHandler = this.a;
                    Runnable runnable2 = runnable;
                    Intrinsics.checkNotNull(runnable2);
                    List<Long> list3 = list2;
                    Intrinsics.checkNotNull(list3);
                    Pair<ArrayList<Conversation>, HashSet<IMEnum.ConversationChangeReason>> pair2 = pair;
                    int i2 = i;
                    String str2 = objectRef.element;
                    String str3 = objectRef2.element;
                    Boolean bool = objectRef3.element;
                    if (!batchUpsertConversationSettingExtHandler.d && (!list3.isEmpty())) {
                        batchUpsertConversationSettingExtHandler.d = true;
                        if (i2 == 0) {
                            batchUpsertConversationSettingExtHandler.F3(batchUpsertConversationSettingExtHandler.e, list3);
                        } else {
                            batchUpsertConversationSettingExtHandler.G3(list3, null, str2, str3, bool);
                        }
                    }
                    if (pair2 != null) {
                        ConversationListModel conversationListModel = batchUpsertConversationSettingExtHandler.getConversationListModel();
                        UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                        builder.LIZ(pair2.getFirst());
                        builder.withOldReason(5);
                        HashSet<IMEnum.ConversationChangeReason> second = pair2.getSecond();
                        if (second == null) {
                            builder.getClass();
                        } else {
                            UpdateConversationInfo updateConversationInfo = builder.LIZ;
                            if (updateConversationInfo.LJFF == null) {
                                updateConversationInfo.LJFF = new HashSet<>();
                            }
                            builder.LIZ.LJFF.addAll(second);
                        }
                        builder.LIZ.LIZJ = true;
                        builder.from("BatchUpsertConversationSettingExtHandler");
                        conversationListModel.k1(builder.build());
                        batchUpsertConversationSettingExtHandler.n3(pair2.getFirst());
                    } else {
                        batchUpsertConversationSettingExtHandler.k3(RequestItem.g3(batchUpsertConversationSettingExtHandler.imSdkContext, -1015));
                    }
                    runnable2.run();
                }
            });
            return;
        }
        getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.conversation.BatchUpsertConversationSettingExtHandler$handleResponse$2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BatchUpsertConversationSettingExtHandler batchUpsertConversationSettingExtHandler = this.a;
                RequestItem requestItem = item;
                Runnable runnable2 = runnable;
                Intrinsics.checkNotNull(runnable2);
                batchUpsertConversationSettingExtHandler.k3(requestItem);
                runnable2.run();
            }
        });
    }

    public final void G3(final List<Long> list, final List<? extends Conversation> list2, final String str, final String str2, final Boolean bool) {
        if (str != null && str2 != null && bool != null) {
            execute("BatchUpsertConversationSettingExtHandler_batchUpsertSettingExtForLabel", new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.conversation.BatchUpsertConversationSettingExtHandler$batchUpsertSettingExtForLabel$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    String str3;
                    List<Long> list3 = list;
                    ArrayList arrayList = null;
                    if (list3 == null) {
                        List<Conversation> list4 = list2;
                        if (list4 != null) {
                            for (Conversation conversation : list4) {
                                if (conversation.getSettingInfo() != null) {
                                    HashMap map = new HashMap(conversation.getSettingInfo().getExt());
                                    map.put(str, str2);
                                    if (bool.booleanValue()) {
                                        str3 = ProfileManager.VERSION;
                                    } else {
                                        str3 = "0";
                                    }
                                    map.put("a:push_allowed_not_often_seen_v2", str3);
                                    conversation.getSettingInfo().setExt(map);
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(conversation);
                                }
                            }
                        }
                    } else if (list2 == null) {
                        Iterator<Long> it = list3.iterator();
                        while (it.hasNext()) {
                            Conversation conversationQ0 = this.getConversationListModel().Q0(it.next().longValue());
                            if (conversationQ0 != null && conversationQ0.getSettingInfo() != null) {
                                HashMap map2 = new HashMap(conversationQ0.getSettingInfo().getExt());
                                map2.put(str, str2);
                                conversationQ0.getSettingInfo().setExt(map2);
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                arrayList.add(conversationQ0);
                            }
                        }
                    }
                    return arrayList;
                }
            }, new ITaskCallback() { // from class: com.bytedance.im.core.internal.link.handler.conversation.BatchUpsertConversationSettingExtHandler$batchUpsertSettingExtForLabel$2
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    this.a.H3(str, str2, 1, (ArrayList) obj, bool);
                }
            });
        }
    }

    public final void I3(String str, String str2, int i, List list, Boolean bool) {
        RequestBody.Builder builder = new RequestBody.Builder();
        builder.batch_upsert_conversation_setting_ext_info_body(new BatchUpsertConversationSettingExtInfoRequestBody(list));
        C3(builder.build(), Integer.valueOf(i), str, str2, bool);
    }

    public final void H3(String str, String str2, int i, List list, Boolean bool) {
        ArrayList arrayList;
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            loop0: while (true) {
                arrayList = null;
                while (it.hasNext()) {
                    Conversation conversation = (Conversation) it.next();
                    UpsertConversationSettingExtInfoRequestBody.Builder builder = new UpsertConversationSettingExtInfoRequestBody.Builder();
                    builder.conversation_id(conversation.getConversationId());
                    builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
                    builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
                    builder.ext(conversation.getSettingInfo().getExt());
                    UpsertConversationSettingExtInfoRequestBody upsertConversationSettingExtInfoRequestBodyBuild = builder.build();
                    Intrinsics.checkNotNullExpressionValue(upsertConversationSettingExtInfoRequestBodyBuild, "build(...)");
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(upsertConversationSettingExtInfoRequestBodyBuild);
                    if (arrayList.size() == 50) {
                        break;
                    }
                }
                I3(str, str2, i, arrayList, bool);
            }
            if (arrayList != null && (!arrayList.isEmpty())) {
                I3(str, str2, i, arrayList, bool);
                return;
            }
            return;
        }
        l3(IMError.LIZIZ().LIZ);
    }
}

package com.bytedance.im.core.fold;

import X.C05OA;
import X.C1859830yOA;
import X.InterfaceC1861510yQs;
import X.InterfaceC20407614mV;
import X.InterfaceC20409714mq;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.UnreadCountCalculator;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.im.core.model.FoldGroupBox;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.UnReadCountHelper;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class FoldGroupBoxManager extends MultiInstanceBaseObject implements InterfaceC1861510yQs {
    public final CopyOnWriteArraySet<InterfaceC20409714mq> a;
    public final CopyOnWriteArraySet<InterfaceC20407614mV> b;
    public Map<String, Conversation> c;
    public FoldGroupBox d;

    @Override // X.InterfaceC1861510yQs
    public final List<Conversation> LJLJJL() {
        Map<String, Conversation> map = this.c;
        if (map == null) {
            return null;
        }
        if (g3()) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) map;
            if ((!concurrentHashMap.isEmpty()) && l3()) {
                logi("getAllConversations", "getByMessage all conversations");
                return CollectionsKt___CollectionsKt.filterNotNull(concurrentHashMap.values());
            }
        }
        loge("getAllConversations", "cannot getByMessage conversations");
        return null;
    }

    public final boolean g3() {
        int i;
        IMSdkContext context = this.imSdkContext;
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.isPigeon()) {
            i = 0;
        } else {
            i = 10;
        }
        ABSettingsManager.LIZ.getClass();
        if (ABSettingsManager.LIZIZ(context, "im_group_fold_box_exp", i, false) == 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1861510yQs
    public final void deleteBox() {
        if (g3() && this.d != null) {
            logi("deleteBox", "delete box");
            getSPUtils().y4(System.currentTimeMillis());
            this.d = null;
            CopyOnWriteArraySet<InterfaceC20409714mq> copyOnWriteArraySet = this.a;
            Intrinsics.checkNotNull(copyOnWriteArraySet);
            Iterator<InterfaceC20409714mq> it = copyOnWriteArraySet.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                InterfaceC20409714mq next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                next.LIZJ(this.d, null, 3);
            }
            return;
        }
        loge("deleteBox", "delete box failure");
    }

    public final void h3() {
        if (g3()) {
            logi("FoldBox.getAllConversationFromDB");
            List<? extends Conversation> list = (List) executeReadBlock("FoldBox.getAllConversationFromDB", DbType.CONV, DbExePriority.NORMAL, CollectionsKt__CollectionsKt.emptyList(), new ITaskRunnable() { // from class: com.bytedance.im.core.fold.FoldGroupBoxManager$getAllConversationFromDB$conversationBoxList$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    return this.a.getIMConversationDaoDelegate().LJJLI();
                }
            });
            if (list != null && !list.isEmpty()) {
                m3(list);
            }
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "FoldGroupBoxManager_getAllConversationFromDB");
            transmitHandler.post(new Runnable() { // from class: com.bytedance.im.core.fold.FoldGroupBoxManager$getAllConversationFromDB$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.k3("getAllConversationFromDB", true);
                }
            });
        }
    }

    public final Conversation i3() {
        logi("getLatestConversation");
        Map<String, Conversation> map = this.c;
        Intrinsics.checkNotNull(map);
        Iterator it = new ArrayList(((ConcurrentHashMap) map).values()).iterator();
        long jJ3 = 0;
        Conversation conversation = null;
        while (it.hasNext()) {
            Conversation conversation2 = (Conversation) it.next();
            Intrinsics.checkNotNull(conversation2);
            if (conversation2.getLastMessage() != null && jJ3 < conversation2.getLastMessage().getCreatedAt()) {
                jJ3 = conversation2.getLastMessage().getCreatedAt();
            } else if (getBridge().canShowEmptyConversation(conversation2) && jJ3 < j3(conversation2)) {
                jJ3 = j3(conversation2);
            }
            conversation = conversation2;
        }
        return conversation;
    }

    public final boolean l3() {
        Conversation conversationI3;
        logi("shouldDisplay");
        if (!g3() || (conversationI3 = i3()) == null) {
            return false;
        }
        if (conversationI3.getLastMessage() == null) {
            return true;
        }
        long createdAt = conversationI3.getLastMessage().getCreatedAt();
        SPUtils sPUtils = getSPUtils();
        if (createdAt <= sPUtils.a.getLong(sPUtils.f4("fold_box_delete_time"), 0L)) {
            return false;
        }
        getSPUtils().y4(0L);
        return true;
    }

    @Override // X.InterfaceC1861510yQs
    public final void LLLZZ(InterfaceC20407614mV interfaceC20407614mV) {
        if (g3()) {
            CopyOnWriteArraySet<InterfaceC20407614mV> copyOnWriteArraySet = this.b;
            Intrinsics.checkNotNull(copyOnWriteArraySet);
            copyOnWriteArraySet.remove(interfaceC20407614mV);
        }
    }

    @Override // X.InterfaceC1861510yQs
    public final void LLLJL(C1859830yOA observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (g3()) {
            CopyOnWriteArraySet<InterfaceC20409714mq> copyOnWriteArraySet = this.a;
            Intrinsics.checkNotNull(copyOnWriteArraySet);
            copyOnWriteArraySet.add(observer);
        }
    }

    @Override // X.InterfaceC1861510yQs
    public final void d3(InterfaceC20407614mV observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (g3()) {
            CopyOnWriteArraySet<InterfaceC20407614mV> copyOnWriteArraySet = this.b;
            Intrinsics.checkNotNull(copyOnWriteArraySet);
            copyOnWriteArraySet.add(observer);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoldGroupBoxManager(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.a = new CopyOnWriteArraySet<>();
        this.b = new CopyOnWriteArraySet<>();
        this.c = new ConcurrentHashMap();
        this.d = null;
    }

    public static long j3(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (conversation.isStickTop() && conversation.getSortOrder() > 0) {
            long sortOrder = conversation.getSortOrder() - ((long) (Math.pow(10.0d, 13) * 50));
            if (sortOrder <= 0) {
                return conversation.getSortOrder();
            }
            return sortOrder;
        }
        return conversation.getSortOrder();
    }

    public final boolean Jh(Conversation conversation) {
        if (g3() && conversation != null) {
            if (conversation.isFolded() && conversation.isDisplayed()) {
                logi("updateMemoryConversation", "conversation is in box");
                Map<String, Conversation> map = this.c;
                Intrinsics.checkNotNull(map);
                if (!((ConcurrentHashMap) map).containsKey(conversation.getConversationId())) {
                    getConversationListModel().a.remove(conversation.getConversationId());
                }
                Map<String, Conversation> map2 = this.c;
                Intrinsics.checkNotNull(map2);
                ((ConcurrentHashMap) map2).put(conversation.getConversationId(), conversation);
                return true;
            }
            logi("updateMemoryConversation", "conversation is not in box");
            Map<String, Conversation> map3 = this.c;
            Intrinsics.checkNotNull(map3);
            ((ConcurrentHashMap) map3).remove(conversation.getConversationId());
            Iterator<InterfaceC20407614mV> it = this.b.iterator();
            while (it.hasNext()) {
                it.next().onRemoveConversationFromBox(conversation);
            }
            return false;
        }
        return false;
    }

    public final void m3(List<? extends Conversation> list) {
        if (list != null && !list.isEmpty()) {
            for (Conversation conversation : list) {
                if (Intrinsics.areEqual("0", conversation.getConversationId())) {
                    logw("dirty conversation");
                    IMSdkContext iMSdkContext = this.imSdkContext;
                    String conversationId = conversation.getConversationId();
                    Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                    IMMonitor.LJ(iMSdkContext, "im_dirty_sync", conversationId);
                } else {
                    conversation.setFolded(true);
                    Jh(conversation);
                }
            }
            return;
        }
        loge("updateLoadedListToConversationBoxMemory", "conversationList is empty");
    }

    @Override // X.InterfaceC1861510yQs
    public final void LLLLJI(List list, final C05OA callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!g3()) {
            loge("batchAddConversation, conversation box is not enabled");
            IMError iMError = IMError.LIZIZ().LIZ;
            iMError.LIZJ = "disable conversation box";
            callback.onFailure(iMError);
            return;
        }
        if (list != null && list.size() > 0) {
            getIMHandlerCenter().batchUpsertBoxSettingExt(list, "type_fold_box", new IRequestListener<ArrayList<Conversation>>() { // from class: com.bytedance.im.core.fold.FoldGroupBoxManager$batchAddConversation$1
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    this.a.loge("batchAddConversation", "batchUpsertBoxSettingExt failure");
                    callback.onFailure(error);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(ArrayList<Conversation> arrayList) {
                    final ArrayList<Conversation> arrayList2 = arrayList;
                    if (arrayList2 != null) {
                        this.a.logi("batchAddConversation", "batchUpsertBoxSettingExt success");
                        final FoldGroupBoxManager foldGroupBoxManager = this.a;
                        final IRequestListener<Boolean> iRequestListener = callback;
                        if (foldGroupBoxManager.d == null) {
                            foldGroupBoxManager.d = new FoldGroupBox(foldGroupBoxManager.i3());
                        }
                        foldGroupBoxManager.execute("FoldGroupBoxManager_afterBatchAddConversation", new ITaskRunnable() { // from class: com.bytedance.im.core.fold.FoldGroupBoxManager$afterBatchAddConversation$1
                            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                            public final Object LJLJLLL() {
                                return null;
                            }
                        }, new ITaskCallback() { // from class: com.bytedance.im.core.fold.FoldGroupBoxManager$afterBatchAddConversation$2
                            @Override // com.bytedance.im.core.internal.task.ITaskCallback
                            public final void LLIIJI(Object obj) {
                                Iterator<Conversation> it = arrayList2.iterator();
                                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                                while (it.hasNext()) {
                                    Conversation next = it.next();
                                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                    Conversation conversation = next;
                                    String conversationId = conversation.getConversationId();
                                    Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                                    conversation.setFolded(true);
                                    foldGroupBoxManager.getConversationListModel().a.remove(conversationId);
                                    Map<String, Conversation> map = foldGroupBoxManager.c;
                                    Intrinsics.checkNotNull(map);
                                    ((ConcurrentHashMap) map).put(conversationId, conversation);
                                    foldGroupBoxManager.getUnReadCountHelper().p3(conversationId);
                                }
                                FoldGroupBoxManager foldGroupBoxManager2 = foldGroupBoxManager;
                                FoldGroupBox foldGroupBox = foldGroupBoxManager2.d;
                                if (foldGroupBox != null) {
                                    foldGroupBox.LIZ = foldGroupBoxManager2.i3();
                                }
                                FoldGroupBoxManager foldGroupBoxManager3 = foldGroupBoxManager;
                                System.currentTimeMillis();
                                foldGroupBoxManager3.getClass();
                                foldGroupBoxManager.getSPUtils().y4(0L);
                                CopyOnWriteArraySet<InterfaceC20409714mq> copyOnWriteArraySet = foldGroupBoxManager.a;
                                Intrinsics.checkNotNull(copyOnWriteArraySet);
                                Iterator<InterfaceC20409714mq> it2 = copyOnWriteArraySet.iterator();
                                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                                while (it2.hasNext()) {
                                    InterfaceC20409714mq next2 = it2.next();
                                    Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                                    next2.LIZLLL(arrayList2);
                                }
                                CopyOnWriteArraySet<InterfaceC20407614mV> copyOnWriteArraySet2 = foldGroupBoxManager.b;
                                Intrinsics.checkNotNull(copyOnWriteArraySet2);
                                Iterator<InterfaceC20407614mV> it3 = copyOnWriteArraySet2.iterator();
                                Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                                while (it3.hasNext()) {
                                    InterfaceC20407614mV next3 = it3.next();
                                    Intrinsics.checkNotNullExpressionValue(next3, "next(...)");
                                    next3.onBatchAddConversationToBox(arrayList2);
                                }
                                foldGroupBoxManager.getUnReadCountHelper().o3("afterBatchAddConversation");
                                iRequestListener.onSuccess(Boolean.TRUE);
                            }
                        });
                    }
                }
            });
            return;
        }
        loge("batchAddConversation, conversationShortIdList is null or empty");
        IMError iMError2 = IMError.LIZIZ().LIZ;
        iMError2.LIZJ = "conversation short id is empty";
        callback.onFailure(iMError2);
    }

    public final void k3(String from, boolean z) {
        FoldGroupBox foldGroupBox;
        Conversation conversation;
        Conversation conversation2;
        Intrinsics.checkNotNullParameter(from, "from");
        if (l3()) {
            foldGroupBox = new FoldGroupBox(i3());
        } else {
            foldGroupBox = null;
        }
        this.d = foldGroupBox;
        Iterator<InterfaceC20409714mq> it = this.a.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC20409714mq next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            InterfaceC20409714mq interfaceC20409714mq = next;
            FoldGroupBox foldGroupBox2 = this.d;
            if (foldGroupBox2 != null) {
                conversation2 = foldGroupBox2.LIZ;
            } else {
                conversation2 = null;
            }
            interfaceC20409714mq.LIZJ(foldGroupBox2, conversation2, 0);
        }
        Iterator<InterfaceC20407614mV> it2 = this.b.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            InterfaceC20407614mV next2 = it2.next();
            Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
            InterfaceC20407614mV interfaceC20407614mV = next2;
            FoldGroupBox foldGroupBox3 = this.d;
            if (foldGroupBox3 != null) {
                conversation = foldGroupBox3.LIZ;
            } else {
                conversation = null;
            }
            interfaceC20407614mV.onUpdateConversationInBox(conversation, 0);
        }
        if (z) {
            UnReadCountHelper unReadCountHelper = getUnReadCountHelper();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refreshFoldBox_");
            sb.append(from);
            unReadCountHelper.o3(StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1861510yQs
    public final void q1(String conversationId, final boolean z, final IRequestListener<Conversation> callback) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!g3()) {
            loge("addOrRemoveConversation, conversation box is not enabled");
            IMError iMError = IMError.LIZIZ().LIZ;
            iMError.LIZJ = "disable conversation box";
            callback.onFailure(iMError);
            return;
        }
        if (TextUtils.isEmpty(conversationId)) {
            loge("addOrRemoveConversation, conversation id is empty");
            IMError iMError2 = IMError.LIZIZ().LIZ;
            iMError2.LIZJ = "conversation id is empty";
            callback.onFailure(iMError2);
            return;
        }
        Conversation conversation = getConversationListModel().getConversation(conversationId);
        if (conversation == null) {
            loge("addOrRemoveConversation, conversation null");
            IMError iMError3 = IMError.LIZIZ().LIZ;
            iMError3.LIZJ = "conversation null";
            callback.onFailure(iMError3);
            return;
        }
        if (conversation.isLocal()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addOrRemoveConversation, conversation invalid, cid: ");
            sb.append(conversationId);
            sb.append(", isLocal: ");
            sb.append(conversation.isLocal());
            loge(StringBuilderCache.release(sb));
            IMError iMError4 = IMError.LIZIZ().LIZ;
            iMError4.LIZJ = "conversation invalid";
            callback.onFailure(iMError4);
            return;
        }
        if (z) {
            Map<String, Conversation> map = this.c;
            Intrinsics.checkNotNull(map);
            if (((ConcurrentHashMap) map).containsKey(conversationId) || conversation.isFolded()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("addOrRemoveConversation, conversation has been added, ignore: ");
                sb2.append(conversationId);
                loge(StringBuilderCache.release(sb2));
                IMError iMError5 = IMError.LIZIZ().LIZ;
                iMError5.LIZJ = "conversation has been added";
                callback.onFailure(iMError5);
                return;
            }
        } else {
            Map<String, Conversation> map2 = this.c;
            Intrinsics.checkNotNull(map2);
            if (!((ConcurrentHashMap) map2).containsKey(conversationId) && !conversation.isFolded()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("removeConversation, conversation has been removed, ignore: ");
                sb3.append(conversationId);
                loge(StringBuilderCache.release(sb3));
                IMError iMError6 = IMError.LIZIZ().LIZ;
                iMError6.LIZJ = "conversation has been removed";
                callback.onFailure(iMError6);
                return;
            }
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (z) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("addConversation: ");
            sb4.append(conversationId);
            logi(StringBuilderCache.release(sb4));
        } else {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("removeConversation: ");
            sb5.append(conversationId);
            logi(StringBuilderCache.release(sb5));
        }
        ConversationSettingInfo settingInfo = conversation.getSettingInfo();
        if (settingInfo != null && settingInfo.getExt() != null) {
            HashMap map3 = new HashMap(settingInfo.getExt());
            if (z) {
                map3.put("a:s_is_folded", ProfileManager.VERSION);
            } else {
                map3.put("a:s_is_folded", "0");
            }
            getIMHandlerCenter().upsertBoxSettingExt(conversationId, map3, new IRequestListener<Conversation>() { // from class: com.bytedance.im.core.fold.FoldGroupBoxManager$addOrRemoveConversation$1
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    this.a.loge("addOrRemoveConversation", "upsertBoxSettingExt failure");
                    this.a.getIMPerfMonitor().w3(false, z, System.currentTimeMillis() - jCurrentTimeMillis, error);
                    callback.onFailure(error);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Conversation conversation2) {
                    Conversation conversation3 = conversation2;
                    if (conversation3 != null) {
                        this.a.logi("addOrRemoveConversation", "upsertBoxSettingExt success");
                        FoldGroupBoxManager foldGroupBoxManager = this.a;
                        boolean z2 = z;
                        long j = jCurrentTimeMillis;
                        IRequestListener<Conversation> iRequestListener = callback;
                        if (foldGroupBoxManager.d == null) {
                            foldGroupBoxManager.d = new FoldGroupBox(foldGroupBoxManager.i3());
                        }
                        String conversationId2 = conversation3.getConversationId();
                        conversation3.setFolded(z2);
                        if (z2) {
                            foldGroupBoxManager.getConversationListModel().a.remove(conversationId2);
                            Map<String, Conversation> map4 = foldGroupBoxManager.c;
                            Intrinsics.checkNotNull(map4);
                            ((ConcurrentHashMap) map4).put(conversationId2, conversation3);
                            foldGroupBoxManager.getUnReadCountHelper().p3(conversationId2);
                        } else {
                            foldGroupBoxManager.getConversationListModel().a.put(conversationId2, conversation3);
                            Map<String, Conversation> map5 = foldGroupBoxManager.c;
                            Intrinsics.checkNotNull(map5);
                            ((ConcurrentHashMap) map5).remove(conversationId2);
                            UnReadCountHelper unReadCountHelper = foldGroupBoxManager.getUnReadCountHelper();
                            unReadCountHelper.getClass();
                            if (conversation3.getCoreInfo() == null) {
                                HashMap map6 = new HashMap();
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append(conversation3.getConversationId());
                                sb6.append("");
                                map6.put("conversationId", StringBuilderCache.release(sb6));
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append(2);
                                sb7.append("");
                                map6.put(MiPushCommandMessage.KEY_REASON, StringBuilderCache.release(sb7));
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append("ConversationBox.afterAddOrRemoveConversation");
                                sb8.append("");
                                map6.put("from", StringBuilderCache.release(sb8));
                                unReadCountHelper.logI(ImsdkModuleTag.UNREAD, "UnReadCountHelper_onUpdateConversation conversation core info is null", map6);
                                unReadCountHelper.p3(conversation3.getConversationId());
                            } else if (unReadCountHelper.d != null) {
                                UnreadCountCalculator unreadCountCalculator = unReadCountHelper.d;
                                StringBuilder sb9 = StringBuilderCache.get();
                                sb9.append("onUpdateConversation_");
                                sb9.append("ConversationBox.afterAddOrRemoveConversation");
                                long jH3 = unReadCountHelper.h3(conversation3, unreadCountCalculator, true, StringBuilderCache.release(sb9));
                                boolean zShouldShowNotify = unReadCountHelper.d.shouldShowNotify(conversation3);
                                StringBuilder sb10 = StringBuilderCache.get();
                                sb10.append("onUpdateConversation_");
                                sb10.append("ConversationBox.afterAddOrRemoveConversation");
                                unReadCountHelper.m3(jH3, conversation3, StringBuilderCache.release(sb10));
                                ((ConcurrentHashMap) unReadCountHelper.c).put(conversation3.getConversationId(), Boolean.valueOf(zShouldShowNotify));
                            } else {
                                long unreadCount = conversation3.getUnreadCount();
                                StringBuilder sb11 = StringBuilderCache.get();
                                sb11.append("onUpdateConversation_");
                                sb11.append("ConversationBox.afterAddOrRemoveConversation");
                                unReadCountHelper.m3(unreadCount, conversation3, StringBuilderCache.release(sb11));
                            }
                        }
                        FoldGroupBox foldGroupBox = foldGroupBoxManager.d;
                        if (foldGroupBox != null) {
                            foldGroupBox.LIZ = foldGroupBoxManager.i3();
                        }
                        if (!z2) {
                            ConversationListModel conversationListModel = foldGroupBoxManager.getConversationListModel();
                            UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                            builder.withConversation(conversation3);
                            builder.withOldReason(5);
                            builder.withNewReason(IMEnum.ConversationChangeReason.SETTING_INFO_CHANGE);
                            builder.from("FoldGroupBoxManager");
                            conversationListModel.k1(builder.build());
                        }
                        if (z2) {
                            System.currentTimeMillis();
                            foldGroupBoxManager.getSPUtils().y4(0L);
                            CopyOnWriteArraySet<InterfaceC20409714mq> copyOnWriteArraySet = foldGroupBoxManager.a;
                            Intrinsics.checkNotNull(copyOnWriteArraySet);
                            Iterator<InterfaceC20409714mq> it = copyOnWriteArraySet.iterator();
                            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                            while (it.hasNext()) {
                                InterfaceC20409714mq next = it.next();
                                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                next.LIZJ(foldGroupBoxManager.d, conversation3, 1);
                            }
                            CopyOnWriteArraySet<InterfaceC20407614mV> copyOnWriteArraySet2 = foldGroupBoxManager.b;
                            Intrinsics.checkNotNull(copyOnWriteArraySet2);
                            Iterator<InterfaceC20407614mV> it2 = copyOnWriteArraySet2.iterator();
                            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                            while (it2.hasNext()) {
                                InterfaceC20407614mV next2 = it2.next();
                                Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                                next2.onAddConversationToBox(conversation3);
                            }
                        } else {
                            CopyOnWriteArraySet<InterfaceC20409714mq> copyOnWriteArraySet3 = foldGroupBoxManager.a;
                            Intrinsics.checkNotNull(copyOnWriteArraySet3);
                            Iterator<InterfaceC20409714mq> it3 = copyOnWriteArraySet3.iterator();
                            Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                            while (it3.hasNext()) {
                                InterfaceC20409714mq next3 = it3.next();
                                Intrinsics.checkNotNullExpressionValue(next3, "next(...)");
                                next3.LIZJ(foldGroupBoxManager.d, conversation3, 2);
                            }
                            CopyOnWriteArraySet<InterfaceC20407614mV> copyOnWriteArraySet4 = foldGroupBoxManager.b;
                            Intrinsics.checkNotNull(copyOnWriteArraySet4);
                            Iterator<InterfaceC20407614mV> it4 = copyOnWriteArraySet4.iterator();
                            Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
                            while (it4.hasNext()) {
                                InterfaceC20407614mV next4 = it4.next();
                                Intrinsics.checkNotNullExpressionValue(next4, "next(...)");
                                next4.onRemoveConversationFromBox(conversation3);
                            }
                        }
                        foldGroupBoxManager.getIMPerfMonitor().w3(true, z2, System.currentTimeMillis() - j, null);
                        foldGroupBoxManager.getUnReadCountHelper().o3("afterAddOrRemoveConversation");
                        iRequestListener.onSuccess(conversation3);
                    }
                }
            });
        }
    }
}

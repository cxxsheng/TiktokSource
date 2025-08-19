package com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.internal;

import X.C1101110eeQ;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.AsyncRangeInfo;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationListModel;
import com.bytedance.im.core.model.IConversationListObserver;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.IConversionListModelHelper;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationListModel;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationObserver;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCreateConversationBean;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.internal.IMProxyConversationImpl;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.internal.IMProxyConversationListModelImpl;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMProxyConversationListModelImpl implements IMProxyConversationListModel {
    public final IConversationListModel LIZ;
    public final IConversionListModelHelper LIZIZ;
    public final Function0<Boolean> LIZJ;
    public long LIZLLL;
    public final Map<IMProxyConversationObserver, IConversationListObserver> LJ;

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationListModel
    public final void getAllConversation() {
        this.LIZ.getAllConversation();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationListModel
    public final void getAllRemainConversation() {
        this.LIZ.loadRemainConversations();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationListModel
    public final void markAllConversationRead() {
        this.LIZ.markAllConversationRead();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationListModel
    public final void refreshLoadedConversations() {
        this.LIZ.refreshLoadedConversations();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationListModel
    public final int getConversationCountNoSort() {
        return this.LIZ.getAllConversationSyncNoSort().size();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationListModel
    public final List<IMProxyConversation> getAllConversationSync() {
        List<Conversation> allConversationSync = this.LIZ.getAllConversationSync();
        Intrinsics.checkNotNullExpressionValue(allConversationSync, "getAllConversationSync(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(allConversationSync, 10));
        for (Conversation conversation : allConversationSync) {
            Intrinsics.checkNotNull(conversation);
            arrayList.add(new IMProxyConversationImpl(conversation, new WeakReference(this.LIZ)));
        }
        return arrayList;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationListModel
    public final void fetchAllConversation(int i) {
        this.LIZ.getAllConversationByInboxType(i);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationListModel
    public final void fetchAllOpenConversation(int i) {
        this.LIZ.fetchAllOpenConversation(i);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationListModel
    public final boolean isConversationForeground(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return this.LIZ.isConversationForeground(conversationId);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationListModel
    public final void markConversationRead(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        this.LIZ.markConversationRead(cid);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationListModel
    public final void addObserver(final IMProxyConversationObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        IConversationListObserver iConversationListObserver = new IConversationListObserver() { // from class: X.14oN
            @Override // com.bytedance.im.core.model.IConversationObserver
            public final int getSortSeq() {
                return 0;
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onLeaveConversation(Conversation conversation) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onLoadMember2(String str, List list) {
                IConversationObserver.CC.$default$onLoadMember2(this, str, list);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onPreloadMember(Map map) {
                IConversationObserver.CC.$default$onPreloadMember(this, map);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onTopMessageUpdate(Conversation conversation) {
                IConversationObserver.CC.$default$onTopMessageUpdate(this, conversation);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final boolean onUpdateConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
                return false;
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onUpdateConversationInternal(Conversation conversation, int i) {
                IConversationObserver.CC.$default$onUpdateConversationInternal(this, conversation, i);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onUpdateMembers(List<Member> list) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onUpdateStrangerConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
                IConversationObserver.CC.$default$onUpdateStrangerConversation(this, conversation, updateConversationInfo);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onCreateConversation(Conversation conversation) {
                if (conversation == null) {
                    return;
                }
                observer.onCreateConversation(new IMProxyConversationImpl(conversation, new WeakReference(this.LIZ)));
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onDissolveConversation(Conversation conversation) {
                if (conversation == null) {
                    return;
                }
                observer.onDissolveConversation(new IMProxyConversationImpl(conversation, new WeakReference(this.LIZ)));
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onAddMembers(List<Member> list) {
                Member member;
                if (list != null && (member = (Member) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                    String conversationId = member.getConversationId();
                    IMProxyConversationListModelImpl iMProxyConversationListModelImpl = this;
                    Intrinsics.checkNotNull(conversationId);
                    IMProxyConversation conversation = iMProxyConversationListModelImpl.getConversation(conversationId);
                    if (conversation != null) {
                        IMProxyConversationObserver iMProxyConversationObserver = observer;
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new C20407114mQ((Member) it.next()));
                        }
                        iMProxyConversationObserver.onAddMembers(conversation, arrayList);
                    }
                }
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onRemoveMembers(List<Member> list) {
                Member member;
                if (list != null && (member = (Member) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                    String conversationId = member.getConversationId();
                    IMProxyConversationListModelImpl iMProxyConversationListModelImpl = this;
                    Intrinsics.checkNotNull(conversationId);
                    IMProxyConversation conversation = iMProxyConversationListModelImpl.getConversation(conversationId);
                    if (conversation != null) {
                        IMProxyConversationObserver iMProxyConversationObserver = observer;
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new C20407114mQ((Member) it.next()));
                        }
                        iMProxyConversationObserver.onRemoveMembers(conversation, arrayList);
                    }
                }
            }

            @Override // com.bytedance.im.core.model.IConversationListObserver
            public final void onUpdateConversation2(UpdateConversationInfo updateConversationInfo) {
                if (updateConversationInfo != null) {
                    if (updateConversationInfo.isBatchConversations()) {
                        Conversation[] conversationArr = updateConversationInfo.conversations;
                        if (conversationArr != null && conversationArr.length != 0) {
                            Iterator it = ArrayIteratorKt.iterator(conversationArr);
                            while (it.hasNext()) {
                                Conversation conversation = (Conversation) it.next();
                                IMProxyConversationObserver iMProxyConversationObserver = observer;
                                Intrinsics.checkNotNull(conversation);
                                iMProxyConversationObserver.onUpdateConversation(new IMProxyConversationImpl(conversation, new WeakReference(this.LIZ)), updateConversationInfo.getOldReason());
                            }
                            return;
                        }
                        return;
                    }
                    if (updateConversationInfo.conversation != null) {
                        IMProxyConversationObserver iMProxyConversationObserver2 = observer;
                        Conversation conversation2 = updateConversationInfo.conversation;
                        Intrinsics.checkNotNullExpressionValue(conversation2, "conversation");
                        iMProxyConversationObserver2.onUpdateConversation(new IMProxyConversationImpl(conversation2, new WeakReference(this.LIZ)), updateConversationInfo.getOldReason());
                    }
                }
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onDeleteConversation(Conversation conversation, DeleteConversationInfo deleteConversationInfo) {
                if (conversation == null) {
                    return;
                }
                observer.onDeleteConversation(new IMProxyConversationImpl(conversation, new WeakReference(this.LIZ)));
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onUpdateConversation(Conversation conversation, int i) {
                if (conversation == null) {
                    return;
                }
                observer.onUpdateConversation(new IMProxyConversationImpl(conversation, new WeakReference(this.LIZ)), i);
            }

            @Override // com.bytedance.im.core.model.IConversationListObserver
            public final void onQueryConversationPage(List<Conversation> list, boolean z, long j, String str, TraceLog traceLog) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (list != null) {
                    IMProxyConversationListModelImpl iMProxyConversationListModelImpl = this;
                    for (Conversation conversation : list) {
                        linkedHashMap.put(conversation.getConversationId(), new IMProxyConversationImpl(conversation, new WeakReference(iMProxyConversationListModelImpl.LIZ)));
                    }
                }
                IMProxyConversationListModelImpl iMProxyConversationListModelImpl2 = this;
                iMProxyConversationListModelImpl2.LIZLLL = j;
                if (iMProxyConversationListModelImpl2.LIZJ.invoke().booleanValue()) {
                    observer.onQueryConversationPage(linkedHashMap, z);
                } else {
                    observer.onQueryConversation(linkedHashMap);
                }
            }
        };
        this.LIZ.addObserver(iConversationListObserver);
        this.LJ.put(observer, iConversationListObserver);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationListModel
    public final void clearUnreadCountInfoData(IMProxyCallback<Boolean> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.clearUnreadCountInfoData(C1101110eeQ.LIZIZ(callback, AFLambdaS397S0000000_39.get$arr$(193)));
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationListModel
    public final void fetchPageConversationList(int i) {
        AsyncRangeInfo asyncRangeInfo = new AsyncRangeInfo();
        asyncRangeInfo.LIZIZ = this.LIZLLL;
        asyncRangeInfo.LIZLLL = i;
        this.LIZ.C2(asyncRangeInfo);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationListModel
    public final IMProxyConversation getConversation(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Conversation conversation = this.LIZ.getConversation(conversationId);
        if (conversation == null) {
            return null;
        }
        return new IMProxyConversationImpl(conversation, new WeakReference(this.LIZ));
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationListModel
    public final void removeObserver(IMProxyConversationObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (this.LJ.containsKey(observer)) {
            this.LIZ.removeObserver((IConversationListObserver) ((LinkedHashMap) this.LJ).get(observer));
            this.LJ.remove(observer);
        }
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationListModel
    public final void deleteOldConversation(long j, int i) {
        this.LIZIZ.deleteOldConversions(j, i);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationListModel
    public final void createConversation(IMProxyCreateConversationBean bean, IMProxyCallback<IMProxyConversation> callback) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.createConversation(C1101110eeQ.LIZ(bean), C1101110eeQ.LIZIZ(callback, new ALambdaS925S0100000_41(this, 27)));
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationListModel
    public final void getConversationFromDB(String conversationId, final IMProxyCallback<IMProxyConversation> callback) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.getConversation(conversationId, new IRequestListener<Conversation>() { // from class: X.14r1
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                if (iMError != null) {
                    callback.onFailure(new C1867620yaj(iMError));
                }
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Conversation conversation) {
                Conversation conversation2 = conversation;
                if (conversation2 != null) {
                    callback.onSuccess(new IMProxyConversationImpl(conversation2, new WeakReference(this.LIZ)));
                }
            }
        });
    }

    public IMProxyConversationListModelImpl(IConversationListModel convListModel, IConversionListModelHelper conversationListModelHelper, Function0<Boolean> usePage) {
        Intrinsics.checkNotNullParameter(convListModel, "convListModel");
        Intrinsics.checkNotNullParameter(conversationListModelHelper, "conversationListModelHelper");
        Intrinsics.checkNotNullParameter(usePage, "usePage");
        this.LIZ = convListModel;
        this.LIZIZ = conversationListModelHelper;
        this.LIZJ = usePage;
        this.LIZLLL = Long.MAX_VALUE;
        this.LJ = new LinkedHashMap();
    }
}

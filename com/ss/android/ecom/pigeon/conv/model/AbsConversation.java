package com.ss.android.ecom.pigeon.conv.model;

import X.C1100250ed2;
import X.C1100270ed4;
import X.C1100310ed8;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ecom.pigeon.base.api.IOperationCallback;
import com.ss.android.ecom.pigeon.base.api.PigeonError;
import com.ss.android.ecom.pigeon.base.api.conversation.IMParticipant;
import com.ss.android.ecom.pigeon.base.utils.GsonUtils;
import com.ss.android.ecom.pigeon.conv.dto.HintContentModel;
import com.ss.android.ecom.pigeon.conv.model.impl.PigeonUnreadCountModel;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationModel;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyError;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMember;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
import com.ss.android.ecom.pigeon.message.model.IMessageModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes19.dex */
public abstract class AbsConversation implements IConversationModel {
    public Map<String, String> bizExtCache;
    public IMProxyConversation conversation;
    public final Lazy conversationModel$delegate;
    public Map<Integer, HintContentModel> hintModelMap;
    public long hintNextExpireTime;
    public Map<Integer, C1100270ed4> hintRawModel;
    public final IMProxyClient proxyClient;

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public abstract /* synthetic */ String getConGroupId();

    public abstract /* synthetic */ IMessageModel getLastMessage();

    public abstract Map<String, String> getSourceExt();

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public abstract /* synthetic */ boolean isMessageRead(IMessageModel iMessageModel);

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public abstract /* synthetic */ void markConversationRead(IMessageModel iMessageModel);

    public final IMProxyConversation getConversation() {
        return this.conversation;
    }

    public final IMProxyClient getProxyClient() {
        return this.proxyClient;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public String getBizConversationId() {
        return this.conversation.getConversationId();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public StringBuilder getConversationDebugInfo() {
        return this.conversation.getConversationDebugInfo();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public String getConversationIdIMCloud() {
        return this.conversation.getConversationId();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public long getConversationShortId() {
        return this.conversation.getConversationShortId();
    }

    public int getConversationType() {
        return this.conversation.getConversationType();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public Map<String, String> getCopyOfBizExtMap() {
        return ensureBizExtCache();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public boolean getHasMore() {
        return this.conversation.hasMore();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public int getInboxType() {
        return this.conversation.getInboxType();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public Map<String, String> getLocalExtMap() {
        return this.conversation.getLocalExt();
    }

    public long getMinIndex() {
        return this.conversation.getMinIndex();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public long getReadIndex() {
        return this.conversation.getReadIndex();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public long getUnreadCount() {
        return this.conversation.getUnreadCount();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public long getUpdateTime() {
        return this.conversation.getUpdateTime();
    }

    public boolean isMember() {
        return this.conversation.isMember();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public boolean isMuted() {
        return this.conversation.isMute();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public boolean isStickOnTop() {
        return this.conversation.isStickTop();
    }

    private final IMProxyConversationModel getConversationModel() {
        return (IMProxyConversationModel) this.conversationModel$delegate.getValue();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public Map<String, String> getCopyOfOriginExt() {
        Map<String, String> sourceExt = getSourceExt();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(sourceExt);
        return linkedHashMap;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public String getDraftText() {
        String strDraftContent = this.conversation.draftContent();
        if (strDraftContent == null) {
            return "";
        }
        return strDraftContent;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public long getDraftTime() {
        Long draftTime = this.conversation.getDraftTime();
        if (draftTime != null) {
            return draftTime.longValue();
        }
        return 0L;
    }

    public boolean isForeground() {
        return this.proxyClient.getConversationListModel().isConversationForeground(getBizConversationId());
    }

    public String getOriginExtString() {
        String json = GsonProtectorUtils.toJson(new Gson(), getCopyOfOriginExt());
        Intrinsics.checkNotNullExpressionValue(json, "Gson().toJson(copyOfOriginExt)");
        return json;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public long getStickOnTopTimestamp() {
        String str;
        Long longOrNull;
        Map<String, String> settingInfoExt = this.conversation.getSettingInfoExt();
        if (settingInfoExt != null && (str = settingInfoExt.get("set_top_time")) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            return longOrNull.longValue();
        }
        return 0L;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public List<IMParticipant> getOtherParticipants() {
        List<IMProxyMember> memberList = this.conversation.getMemberList();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(memberList, 10));
        Iterator<T> it = memberList.iterator();
        while (it.hasNext()) {
            arrayList.add(C1100250ed2.LIZ((IMProxyMember) it.next(), getBizConversationId()));
        }
        return arrayList;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AbsConversation(conversation=");
        sb.append(this.conversation);
        sb.append(", bizExtCache=");
        sb.append(this.bizExtCache);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0055 A[Catch: all -> 0x005b, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0005, B:8:0x0015, B:12:0x004f, B:11:0x003d, B:13:0x0051, B:15:0x0055, B:9:0x001a), top: B:21:0x0001, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.Map<java.lang.String, java.lang.String> ensureBizExtCache() {
        /*
            r6 = this;
            monitor-enter(r6)
            java.util.Map<java.lang.String, java.lang.String> r0 = r6.bizExtCache     // Catch: java.lang.Throwable -> L5b
            if (r0 != 0) goto L51
            java.util.Map r1 = r6.getSourceExt()     // Catch: java.lang.Throwable -> L5b
            java.lang.String r0 = "biz_ext"
            java.lang.Object r2 = r1.get(r0)     // Catch: java.lang.Throwable -> L5b
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L5b
            if (r2 != 0) goto L15
            java.lang.String r2 = ""
        L15:
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> L5b
            r5.<init>()     // Catch: java.lang.Throwable -> L5b
            com.google.gson.Gson r1 = new com.google.gson.Gson     // Catch: java.lang.Throwable -> L3c
            r1.<init>()     // Catch: java.lang.Throwable -> L3c
            X.0ed7 r0 = new X.0ed7     // Catch: java.lang.Throwable -> L3c
            r0.<init>()     // Catch: java.lang.Throwable -> L3c
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r1 = r1.fromJson(r2, r0)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r0 = "Gson().fromJson(extJSON, TypeTokenMap().type)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L3c
            java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Throwable -> L3c
            r5.putAll(r1)     // Catch: java.lang.Throwable -> L3c
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L3c
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L3c
            goto L4f
        L3c:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.eco.pig.conv.mo.AbsConversation"
            java.lang.String r2 = "ensureBizExtCache"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L5b
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)     // Catch: java.lang.Throwable -> L5b
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L5b
        L4f:
            r6.bizExtCache = r5     // Catch: java.lang.Throwable -> L5b
        L51:
            java.util.Map<java.lang.String, java.lang.String> r0 = r6.bizExtCache     // Catch: java.lang.Throwable -> L5b
            if (r0 != 0) goto L59
            java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()     // Catch: java.lang.Throwable -> L5b
        L59:
            monitor-exit(r6)
            return r0
        L5b:
            r0 = move-exception
            monitor-exit(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ecom.pigeon.conv.model.AbsConversation.ensureBizExtCache():java.util.Map");
    }

    private final Map<Integer, C1100270ed4> createHintRawModel() {
        String str;
        Object objCreateFailure;
        boolean z;
        Map<Integer, C1100270ed4> map = this.hintRawModel;
        if (map != null) {
            return map;
        }
        Map<String, String> coreInfoExt = this.conversation.getCoreInfoExt();
        if (coreInfoExt != null && (str = coreInfoExt.get("generic_conv_hints")) != null) {
            try {
                objCreateFailure = (List) ((Gson) GsonUtils.LIZ.getValue()).fromJson(str, new TypeToken<List<? extends C1100270ed4>>() { // from class: X.0ed6
                }.getType());
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.eco.pig.conv.mo.AbsConversation", "createHintRawModel", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            List<C1100270ed4> list = (List) objCreateFailure;
            if (list == null) {
                return MapsKt__MapsKt.emptyMap();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
            for (C1100270ed4 c1100270ed4 : list) {
                Pair pair = TuplesKt.to(Integer.valueOf(c1100270ed4.LIZJ()), c1100270ed4);
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                if (((C1100270ed4) entry.getValue()).LIZ() > System.currentTimeMillis()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            this.hintRawModel = linkedHashMap2;
            return linkedHashMap2;
        }
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public Map<Integer, HintContentModel> hintContentMap() {
        boolean z;
        Map<Integer, HintContentModel> map = this.hintModelMap;
        if (map != null && this.hintNextExpireTime > System.currentTimeMillis()) {
            return map;
        }
        Map<Integer, C1100270ed4> mapCreateHintRawModel = createHintRawModel();
        ArrayList arrayList = new ArrayList(mapCreateHintRawModel.size());
        for (Map.Entry<Integer, C1100270ed4> entry : mapCreateHintRawModel.entrySet()) {
            this.hintNextExpireTime = Math.min(this.hintNextExpireTime, entry.getValue().LIZ());
            Integer key = entry.getKey();
            C1100270ed4 hintRawModel = entry.getValue();
            IMessageModel lastMessage = getLastMessage();
            if (lastMessage != null && entry.getValue().LIZLLL() == lastMessage.getServerMessageId()) {
                z = true;
            } else {
                z = false;
            }
            Intrinsics.checkNotNullParameter(hintRawModel, "hintRawModel");
            arrayList.add(TuplesKt.to(key, new HintContentModel(hintRawModel.LIZIZ(), hintRawModel.LJ(), z)));
        }
        Map<Integer, HintContentModel> map2 = MapsKt__MapsKt.toMap(arrayList);
        this.hintModelMap = map2;
        return map2;
    }

    public long getUnreadCountWithType(int i) {
        return this.conversation.getUnreadCountWithType(i);
    }

    public final void setConversation(IMProxyConversation iMProxyConversation) {
        Intrinsics.checkNotNullParameter(iMProxyConversation, "<set-?>");
        this.conversation = iMProxyConversation;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public void deleteConversation(final IOperationCallback<? super String> iOperationCallback) {
        getConversationModel().deleteConversation(new IMProxyCallback<String>() { // from class: X.0ecS
            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback
            public final void onSuccess(String result) {
                Intrinsics.checkNotNullParameter(result, "result");
                IOperationCallback<String> iOperationCallback2 = iOperationCallback;
                if (iOperationCallback2 != null) {
                    iOperationCallback2.onSuccess(result);
                }
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback
            public final void onFailure(IMProxyError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                IOperationCallback<String> iOperationCallback2 = iOperationCallback;
                if (iOperationCallback2 != null) {
                    PigeonError.Companion.getClass();
                    iOperationCallback2.onFail(PigeonError.Companion.LIZJ(error));
                }
            }
        });
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public String getOriginExtValue(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getKvFromConversationAndMessage(key);
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public void saveDraft(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        getConversationModel().saveDraft(content);
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public String getBizExtValue(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String str = ensureBizExtCache().get(key);
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public void reloadWithModel(IMProxyConversation proxyConv) {
        Intrinsics.checkNotNullParameter(proxyConv, "proxyConv");
        synchronized (this) {
            this.bizExtCache = null;
            this.hintModelMap = null;
            this.hintRawModel = null;
        }
        this.conversation = proxyConv;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public void saveLocalExt(Map<String, String> localExt) {
        Intrinsics.checkNotNullParameter(localExt, "localExt");
        this.proxyClient.createConversationModel(this.conversation.getConversationId()).updateLocalExt(localExt);
    }

    public final String getKvFromConversationAndMessage(String key) {
        Map<String, String> ext;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        String str2 = getSourceExt().get(key);
        if (str2 == null) {
            str2 = "";
        }
        if (str2.length() == 0) {
            IMProxyMessage lastMessage = this.conversation.getLastMessage();
            if (lastMessage == null || (ext = lastMessage.getExt()) == null || (str = ext.get(key)) == null) {
                return "";
            }
            return str;
        }
        return str2;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public PigeonUnreadCountModel getUnreadCountBeanWithType(int i) {
        if (i == -1) {
            return new PigeonUnreadCountModel(this.conversation.getBadgeCount(), this.conversation.LIZ(), (int) this.conversation.getUnreadCount());
        }
        C1100310ed8 unreadCountTypeBean = this.conversation.LIZIZ(i);
        Intrinsics.checkNotNullParameter(unreadCountTypeBean, "unreadCountTypeBean");
        return new PigeonUnreadCountModel(unreadCountTypeBean.LIZIZ, unreadCountTypeBean.LIZJ, unreadCountTypeBean.LIZLLL);
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public void setMute(boolean z, final IOperationCallback<? super String> iOperationCallback) {
        getConversationModel().mute(z, new IMProxyCallback<IMProxyConversation>() { // from class: X.0ecV
            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback
            public final void onFailure(IMProxyError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                IOperationCallback<String> iOperationCallback2 = iOperationCallback;
                if (iOperationCallback2 != null) {
                    PigeonError.Companion.getClass();
                    iOperationCallback2.onFail(PigeonError.Companion.LIZJ(error));
                }
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback
            public final void onSuccess(IMProxyConversation iMProxyConversation) {
                IMProxyConversation result = iMProxyConversation;
                Intrinsics.checkNotNullParameter(result, "result");
                IOperationCallback<String> iOperationCallback2 = iOperationCallback;
                if (iOperationCallback2 != null) {
                    iOperationCallback2.onSuccess(result.getConversationId());
                }
            }
        });
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public void setStickOnTop(boolean z, final IOperationCallback<? super String> iOperationCallback) {
        getConversationModel().stickTop(z, new IMProxyCallback<IMProxyConversation>() { // from class: X.0ecW
            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback
            public final void onFailure(IMProxyError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                IOperationCallback<String> iOperationCallback2 = iOperationCallback;
                if (iOperationCallback2 != null) {
                    PigeonError.Companion.getClass();
                    iOperationCallback2.onFail(PigeonError.Companion.LIZJ(error));
                }
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback
            public final void onSuccess(IMProxyConversation iMProxyConversation) {
                IMProxyConversation result = iMProxyConversation;
                Intrinsics.checkNotNullParameter(result, "result");
                IOperationCallback<String> iOperationCallback2 = iOperationCallback;
                if (iOperationCallback2 != null) {
                    iOperationCallback2.onSuccess(result.getConversationId());
                }
            }
        });
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public void setLocalExtValue(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (str == null) {
            this.conversation.getLocalExt().remove(key);
        } else {
            this.conversation.getLocalExt().put(key, str);
        }
    }

    public AbsConversation(IMProxyClient proxyClient, IMProxyConversation conversation) {
        Intrinsics.checkNotNullParameter(proxyClient, "proxyClient");
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        this.proxyClient = proxyClient;
        this.conversation = conversation;
        this.hintNextExpireTime = Long.MAX_VALUE;
        this.conversationModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 107));
    }
}

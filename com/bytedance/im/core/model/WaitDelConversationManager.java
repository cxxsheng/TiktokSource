package com.bytedance.im.core.model;

import X.InterfaceC20379114hu;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.exp.ImColdLaunchIntAB;
import com.bytedance.im.core.exp.ImSdkWaitCheckerOptAB;
import com.bytedance.im.core.internal.link.handler.conversation.DeleteConversationHandler;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.proto.DeleteConversationRequestBody;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes37.dex */
public class WaitDelConversationManager extends MultiInstanceBaseObject {
    public final int a;
    public long b;
    public MultiInstanceBaseObject c;
    public final List<String> d;
    public Runnable e;

    public class FileCacheStore extends MultiInstanceBaseObject implements InterfaceC20379114hu {
        public final Map<String, DeleteConversationRequest> a;
        public volatile boolean b;

        public final void g3() {
            getExecutorFactory().I0().execute(new Runnable() { // from class: com.bytedance.im.core.model.WaitDelConversationManager.FileCacheStore.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        String json = GsonUtil.getGson().toJson(FileCacheStore.this.a);
                        if (json == null) {
                            json = "";
                        }
                        SPUtils sPUtils = FileCacheStore.this.getSPUtils();
                        sPUtils.a.putString(sPUtils.f4("wait_del_conversation"), json);
                        FileCacheStore.this.logi("updateSp, cache:" + ((ConcurrentHashMap) FileCacheStore.this.a).size());
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.i.co.mo.WaitDelConversationManager$FileCacheStore$3", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        FileCacheStore.this.loge("updateSp error ", th);
                    }
                }
            });
        }

        @Override // X.InterfaceC20379114hu
        public final void init() {
            final Runnable runnable = new Runnable() { // from class: com.bytedance.im.core.model.WaitDelConversationManager.FileCacheStore.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FileCacheStore fileCacheStore = FileCacheStore.this;
                    SPUtils sPUtils = fileCacheStore.getSPUtils();
                    String string = sPUtils.a.getString(sPUtils.f4("wait_del_conversation"), "");
                    if (!TextUtils.isEmpty(string)) {
                        try {
                            Map map = (Map) GsonUtil.getGson().fromJson(string, new TypeToken<ConcurrentHashMap<String, DeleteConversationRequest>>(fileCacheStore) { // from class: com.bytedance.im.core.model.WaitDelConversationManager.FileCacheStore.2
                            }.getType());
                            if (map != null) {
                                ((ConcurrentHashMap) fileCacheStore.a).putAll(map);
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("initFromSp success, cache:");
                            sb.append(((ConcurrentHashMap) fileCacheStore.a).size());
                            fileCacheStore.logi(StringBuilderCache.release(sb));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.i.co.mo.wai2", "reafsp", "java/lang/Throwable", ProfileManager.VERSION);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("initFromSp error, json:");
                            sb2.append(string);
                            fileCacheStore.loge(StringBuilderCache.release(sb2), th);
                        }
                    }
                    FileCacheStore.this.b = true;
                }
            };
            if (ImColdLaunchIntAB.LIZ(this.imSdkContext)) {
                execute2("FileCacheStore_init", new ITaskRunnable() { // from class: X.14hy
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        runnable.run();
                        return null;
                    }
                }, getExecutorFactory().LLIIIZ());
            } else {
                getExecutorFactory().LLIIIZ().execute(runnable);
            }
        }

        @Override // X.InterfaceC20379114hu
        public final Map<String, DeleteConversationRequest> trigger() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cache:");
            sb.append(((ConcurrentHashMap) this.a).size());
            sb.append(", isInit:");
            sb.append(this.b);
            logi(StringBuilderCache.release(sb));
            if (((ConcurrentHashMap) this.a).isEmpty()) {
                return new HashMap();
            }
            Iterator it = ((ConcurrentHashMap) this.a).values().iterator();
            while (it.hasNext()) {
                ((DeleteConversationRequest) it.next()).retryTimes++;
            }
            HashMap map = new HashMap(this.a);
            if (WaitDelConversationManager.this.a != 2) {
                ((ConcurrentHashMap) this.a).clear();
            }
            g3();
            return map;
        }

        @Override // X.InterfaceC20379114hu
        public final void remove(String str) {
            if (TextUtils.isEmpty(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("remove, invalid cid:");
                sb.append(str);
                loge(StringBuilderCache.release(sb));
                return;
            }
            if (((ConcurrentHashMap) this.a).remove(str) == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("remove not exist, cid:");
                sb2.append(str);
                loge(StringBuilderCache.release(sb2));
                return;
            }
            g3();
        }

        public FileCacheStore(IMSdkContext iMSdkContext) {
            super(iMSdkContext);
            this.a = new ConcurrentHashMap();
            this.b = false;
        }

        @Override // X.InterfaceC20379114hu
        public final void P1(int i, String str, DeleteConversationRequestBody deleteConversationRequestBody) {
            if (!TextUtils.isEmpty(str)) {
                if (!this.b) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("add, not init, cid:");
                    sb.append(str);
                    loge(StringBuilderCache.release(sb));
                }
                if (((ConcurrentHashMap) this.a).containsKey(str)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(", add, already in cache, cid:");
                    sb2.append(str);
                    loge(StringBuilderCache.release(sb2));
                }
                ((ConcurrentHashMap) this.a).put(str, DeleteConversationRequest.fromReqBody(i, str, deleteConversationRequestBody));
                g3();
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("add, invalid param, cid:");
            sb3.append(str);
            loge(StringBuilderCache.release(sb3));
        }
    }

    public static class CacheStore extends MultiInstanceBaseObject implements InterfaceC20379114hu {
        public final Map<String, DeleteConversationRequest> a;

        @Override // X.InterfaceC20379114hu
        public final void init() {
        }

        @Override // X.InterfaceC20379114hu
        public final Map<String, DeleteConversationRequest> trigger() {
            Iterator it = ((ConcurrentHashMap) this.a).values().iterator();
            while (it.hasNext()) {
                ((DeleteConversationRequest) it.next()).retryTimes++;
            }
            HashMap map = new HashMap(this.a);
            ((ConcurrentHashMap) this.a).clear();
            return map;
        }

        public CacheStore(IMSdkContext iMSdkContext) {
            super(iMSdkContext);
            this.a = new ConcurrentHashMap();
        }

        @Override // X.InterfaceC20379114hu
        public final void remove(String str) {
            if (!TextUtils.isEmpty(str)) {
                ((ConcurrentHashMap) this.a).remove(str);
            }
        }

        @Override // X.InterfaceC20379114hu
        public final void P1(int i, String str, DeleteConversationRequestBody deleteConversationRequestBody) {
            if (!TextUtils.isEmpty(str)) {
                if (((ConcurrentHashMap) this.a).containsKey(str)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(", add, already in cache, cid:");
                    sb.append(str);
                    loge(StringBuilderCache.release(sb));
                }
                ((ConcurrentHashMap) this.a).put(str, DeleteConversationRequest.fromReqBody(i, str, deleteConversationRequestBody));
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("add, invalid param, cid:");
            sb2.append(str);
            loge(StringBuilderCache.release(sb2));
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.14hu, com.bytedance.im.core.mi.MultiInstanceBaseObject] */
    public final void g3() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mode:");
        sb.append(this.a);
        logi(StringBuilderCache.release(sb));
        if (this.a == 0) {
            this.c = new CacheStore(this.imSdkContext);
        } else {
            this.c = new FileCacheStore(this.imSdkContext);
        }
        this.c.init();
    }

    public WaitDelConversationManager(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
        this.a = getIMClient().getOptions().retryDelConMode;
        this.b = 0L;
        this.c = null;
        this.d = new CopyOnWriteArrayList();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.14hu, com.bytedance.im.core.mi.MultiInstanceBaseObject] */
    public final void h3(boolean z) {
        boolean zR3;
        if (this.c == null) {
            loge("trigger, store null");
            return;
        }
        if (SystemClock.uptimeMillis() - this.b <= 30000) {
            loge("trigger, time limit");
            return;
        }
        if (z) {
            ((CopyOnWriteArrayList) this.d).clear();
        }
        this.b = SystemClock.uptimeMillis();
        Map<String, DeleteConversationRequest> mapTrigger = this.c.trigger();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("map:");
        sb.append(mapTrigger.size());
        sb.append(", mode:");
        sb.append(this.a);
        logi(StringBuilderCache.release(sb));
        for (Map.Entry<String, DeleteConversationRequest> entry : mapTrigger.entrySet()) {
            final String key = entry.getKey();
            final DeleteConversationRequest value = entry.getValue();
            if (value == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("trigger, invalid request, cid:");
                sb2.append(key);
                loge(StringBuilderCache.release(sb2));
            } else {
                if (ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
                    zR3 = getDelayTaskWrapperManager().a.p3(value.inboxType, key);
                } else {
                    zR3 = getWaitChecker().r3(value.inboxType, key);
                }
                if (zR3) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("cid:");
                    sb3.append(key);
                    sb3.append(" conversation waiting to create");
                    logi(StringBuilderCache.release(sb3));
                } else {
                    if (z) {
                        ((CopyOnWriteArrayList) this.d).add(key);
                    }
                    getConversationListModel().LLJJL(key, false, new IRequestListener<Conversation>() { // from class: com.bytedance.im.core.model.WaitDelConversationManager.1
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                            new DeleteConversationHandler(WaitDelConversationManager.this.imSdkContext).I3(value);
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onSuccess(Conversation conversation) {
                            if (conversation == null) {
                                new DeleteConversationHandler(WaitDelConversationManager.this.imSdkContext).I3(value);
                                return;
                            }
                            WaitDelConversationManager waitDelConversationManager = WaitDelConversationManager.this;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("cid:");
                            sb4.append(key);
                            sb4.append(" conversation ever created after deleted");
                            waitDelConversationManager.logi(StringBuilderCache.release(sb4));
                        }
                    });
                }
            }
        }
    }
}

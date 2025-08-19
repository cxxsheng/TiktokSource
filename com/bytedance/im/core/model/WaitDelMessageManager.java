package com.bytedance.im.core.model;

import X.InterfaceC20389614jb;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.WaitDelMessageManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class WaitDelMessageManager extends MultiInstanceBaseObject {
    public final int a;
    public long b;
    public MultiInstanceBaseObject c;

    public static final class Companion {
    }

    public static final class CacheStore extends MultiInstanceBaseObject implements InterfaceC20389614jb {
        public final Map<Long, DeleteMsgRequest> a;

        public static final class Companion {
        }

        @Override // X.InterfaceC20389614jb
        public final void init() {
        }

        static {
            new Companion();
        }

        @Override // X.InterfaceC20389614jb
        public final Map<Long, DeleteMsgRequest> trigger() {
            for (DeleteMsgRequest deleteMsgRequest : ((ConcurrentHashMap) this.a).values()) {
                deleteMsgRequest.retryTimes = Integer.valueOf(deleteMsgRequest.retryTimes.intValue() + 1);
            }
            HashMap map = new HashMap(this.a);
            ((ConcurrentHashMap) this.a).clear();
            return map;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CacheStore(IMSdkContext imSdkContext) {
            super(imSdkContext);
            Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
            this.a = new ConcurrentHashMap();
        }
    }

    static {
        new Companion();
    }

    public final class FileCacheStore extends MultiInstanceBaseObject implements InterfaceC20389614jb {
        public final Map<Long, DeleteMsgRequest> a;
        public volatile boolean b;
        public final String c;
        public final /* synthetic */ WaitDelMessageManager d;

        public final void g3() {
            getExecutorFactory().b1().execute(new Runnable() { // from class: com.bytedance.im.core.model.WaitDelMessageManager$FileCacheStore$writeToSp$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        String json = GsonUtil.getGson().toJson(this.a.a);
                        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                        SPUtils sPUtils = this.a.getSPUtils();
                        sPUtils.a.putString(sPUtils.f4("wait_del_message"), json);
                        this.a.logi(this.a.c + "updateSp, cache:" + ((ConcurrentHashMap) this.a.a).size());
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.i.co.mo.WaitDelMessageManager$FileCacheStore$writeToSp$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        this.a.loge(this.a.c + "updateSp error ", th);
                    }
                }
            });
        }

        @Override // X.InterfaceC20389614jb
        public final void init() {
            getExecutorFactory().LLIIIZ().execute(new Runnable() { // from class: com.bytedance.im.core.model.WaitDelMessageManager$FileCacheStore$init$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    WaitDelMessageManager.FileCacheStore fileCacheStore = this.a;
                    SPUtils sPUtils = fileCacheStore.getSPUtils();
                    String string = sPUtils.a.getString(sPUtils.f4("wait_del_message"), "");
                    Intrinsics.checkNotNullExpressionValue(string, "getWaitDeleteMsgJson(...)");
                    if (!TextUtils.isEmpty(string)) {
                        try {
                            Object objFromJson = GsonUtil.getGson().fromJson(string, new TypeToken<ConcurrentHashMap<Long, DeleteMsgRequest>>() { // from class: com.bytedance.im.core.model.WaitDelMessageManager$FileCacheStore$readFromSp$map$1
                            }.getType());
                            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                            ((ConcurrentHashMap) fileCacheStore.a).putAll((Map) objFromJson);
                            fileCacheStore.logi(fileCacheStore.c + "initFromSp success, cache:" + ((ConcurrentHashMap) fileCacheStore.a).size());
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.i.co.mo.wai1", "reafsp", "java/lang/Throwable", ProfileManager.VERSION);
                            fileCacheStore.loge(fileCacheStore.c + "initFromSp error, json:" + string, th);
                        }
                    }
                    this.a.b = true;
                }
            });
        }

        @Override // X.InterfaceC20389614jb
        public final Map<Long, DeleteMsgRequest> trigger() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.c);
            sb.append("trigger, cache:");
            sb.append(((ConcurrentHashMap) this.a).size());
            sb.append(", isInit:");
            sb.append(this.b);
            logi(StringBuilderCache.release(sb));
            if (((ConcurrentHashMap) this.a).isEmpty()) {
                return new HashMap();
            }
            for (DeleteMsgRequest deleteMsgRequest : ((ConcurrentHashMap) this.a).values()) {
                deleteMsgRequest.retryTimes = Integer.valueOf(deleteMsgRequest.retryTimes.intValue() + 1);
            }
            HashMap map = new HashMap(this.a);
            if (this.d.a != 5) {
                ((ConcurrentHashMap) this.a).clear();
            }
            g3();
            return map;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FileCacheStore(WaitDelMessageManager waitDelMessageManager, IMSdkContext imSdkContext) {
            super(imSdkContext);
            Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
            this.d = waitDelMessageManager;
            this.a = new ConcurrentHashMap();
            this.c = "WaitDelCon_FileStore ";
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.14jb, com.bytedance.im.core.mi.MultiInstanceBaseObject, java.lang.Object] */
    public final void g3() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WaitDelCon onLogin, mode:");
        sb.append(this.a);
        logi(StringBuilderCache.release(sb));
        if (this.a == 0) {
            this.c = new CacheStore(this.imSdkContext);
        } else {
            this.c = new FileCacheStore(this, this.imSdkContext);
        }
        ?? r0 = this.c;
        Intrinsics.checkNotNull(r0);
        r0.init();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WaitDelMessageManager(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.a = getIMClient().getOptions().retryMsgConMode;
    }
}

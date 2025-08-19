package com.bytedance.im.core.model.cache;

import android.os.Message;
import com.bytedance.im.core.client.RequestZTInfo;
import com.bytedance.im.core.exp.ImSdkSendMsgZTAuthCacheAB;
import com.bytedance.im.core.internal.queue.Urls;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.utils.IHandle;
import com.bytedance.im.core.utils.IImHandler;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes37.dex */
public final class SendMsgZTAuthCacheManager extends MultiInstanceBaseObject implements IHandle {
    public final IImHandler a;
    public volatile ZTAuthCache b;

    public static final class Companion {
    }

    static {
        new Companion();
    }

    public final void i3() {
        this.a.removeMessages(0);
        Message messageObtain = Message.obtain();
        messageObtain.what = 0;
        this.a.sendMessageDelayed(messageObtain, ImSdkSendMsgZTAuthCacheAB.LIZ(this.imSdkContext).LIZ());
    }

    public final void init() {
        this.a.postDelayed(new Runnable() { // from class: com.bytedance.im.core.model.cache.SendMsgZTAuthCacheManager.init.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SendMsgZTAuthCacheManager.this.logI(ImsdkModuleTag.IMSDK_GENERAL, "SendMsgZTAuthCacheManager init", null);
                SendMsgZTAuthCacheManager.this.j3();
                SendMsgZTAuthCacheManager.this.i3();
            }
        }, ImSdkSendMsgZTAuthCacheAB.LIZ(this.imSdkContext).LIZIZ());
    }

    public final ZTAuthCache g3() {
        String strLIZJ = Urls.LIZJ(this.imSdkContext, IMCMD.SEND_MESSAGE.getValue());
        Intrinsics.checkNotNull(strLIZJ);
        if (!StringsKt__StringsJVMKt.startsWith$default(strLIZJ, "/", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('/');
            sb.append(strLIZJ);
            strLIZJ = StringBuilderCache.release(sb);
        }
        return new ZTAuthCache(System.currentTimeMillis(), getBridge().getZTInfo("", strLIZJ));
    }

    public final Pair<Boolean, ZTAuthCache> j3() {
        boolean z;
        ZTAuthCache zTAuthCache = this.b;
        boolean z2 = false;
        if (h3(zTAuthCache)) {
            synchronized (this) {
                if (h3(zTAuthCache)) {
                    logI(ImsdkModuleTag.IMSDK_GENERAL, "SendMsgZTAuthCacheManager refreshIfNeed refreshCache", null);
                    this.b = g3();
                    z = false;
                } else {
                    z = true;
                }
            }
        } else {
            z = true;
        }
        ZTAuthCache zTAuthCacheG3 = this.b;
        if (z && zTAuthCacheG3 != null) {
            z2 = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z2);
        if (zTAuthCacheG3 == null) {
            zTAuthCacheG3 = g3();
        }
        return new Pair<>(boolValueOf, zTAuthCacheG3);
    }

    @Override // com.bytedance.im.core.utils.IHandle
    public final void handleMsg(Message message) {
        if (message != null && message.what == 0) {
            j3();
            i3();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SendMsgZTAuthCacheManager(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.a = getExecutorFactory().b3(this);
    }

    public final boolean h3(ZTAuthCache zTAuthCache) {
        RequestZTInfo requestZTInfo;
        String clientCert;
        String clientData;
        String token;
        String iterVersion;
        String reePublicKey;
        if (zTAuthCache != null) {
            requestZTInfo = zTAuthCache.LIZIZ;
        } else {
            requestZTInfo = null;
        }
        if (requestZTInfo == null || (clientCert = zTAuthCache.LIZIZ.getClientCert()) == null || clientCert.length() == 0 || (clientData = zTAuthCache.LIZIZ.getClientData()) == null || clientData.length() == 0 || (token = zTAuthCache.LIZIZ.getToken()) == null || token.length() == 0 || (iterVersion = zTAuthCache.LIZIZ.getIterVersion()) == null || iterVersion.length() == 0 || (reePublicKey = zTAuthCache.LIZIZ.getReePublicKey()) == null || reePublicKey.length() == 0 || System.currentTimeMillis() - zTAuthCache.LIZ > ImSdkSendMsgZTAuthCacheAB.LIZ(this.imSdkContext).LIZ()) {
            return true;
        }
        return false;
    }

    public static final class ZTAuthCache {
        public final long LIZ;
        public final RequestZTInfo LIZIZ;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ZTAuthCache)) {
                return false;
            }
            ZTAuthCache zTAuthCache = (ZTAuthCache) obj;
            return this.LIZ == zTAuthCache.LIZ && Intrinsics.areEqual(this.LIZIZ, zTAuthCache.LIZIZ);
        }

        public final int hashCode() {
            long j = this.LIZ;
            int i = ((int) (j ^ (j >>> 32))) * 31;
            RequestZTInfo requestZTInfo = this.LIZIZ;
            return i + (requestZTInfo == null ? 0 : requestZTInfo.hashCode());
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ZTAuthCache(createdTime=");
            sb.append(this.LIZ);
            sb.append(", requestZTInfo=");
            sb.append(this.LIZIZ);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public ZTAuthCache(long j, RequestZTInfo requestZTInfo) {
            this.LIZ = j;
            this.LIZIZ = requestZTInfo;
        }
    }
}

package com.bytedance.im.core.internal.queue;

import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class LongLinkMobManager extends MultiInstanceBaseObject {
    public final LruCache<Long, MobData> a;

    public static final class Companion {
    }

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongLinkMobManager(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.a = new LruCache<>(15);
    }

    public final Integer g3(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        Integer numLIZ = null;
        if (z) {
            return null;
        }
        try {
            CheckMsgInfo checkMsgInfo = (CheckMsgInfo) GsonUtil.getGson().fromJson(str, CheckMsgInfo.class);
            if (checkMsgInfo == null) {
                return null;
            }
            numLIZ = checkMsgInfo.LIZ();
            return numLIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.qu.lon36", "gchmsstacod", "java/lang/Exception", ProfileManager.VERSION);
            logi("getCheckMsgStatusCode throws Exception");
            return numLIZ;
        }
    }
}

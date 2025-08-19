package com.bytedance.im.core.internal.utils;

import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.abtest.GroupCheckUserInfoFallbackConfig;
import com.bytedance.im.core.exp.ImSdkWaitCheckerOptAB;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ConversationErrorUtils extends MultiInstanceBaseObject {
    public volatile int a;
    public CopyOnWriteArraySet<String> b;
    public final int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConversationErrorUtils(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.b = new CopyOnWriteArraySet<>();
        ABSettingsManager aBSettingsManager = ABSettingsManager.LIZ;
        GroupCheckUserInfoFallbackConfig groupCheckUserInfoFallbackConfig = new GroupCheckUserInfoFallbackConfig();
        aBSettingsManager.getClass();
        this.c = ((GroupCheckUserInfoFallbackConfig) ABSettingsManager.LIZLLL(imSdkContext, "im_sdk_group_check_user_info_fallback", groupCheckUserInfoFallbackConfig, true)).LIZ();
    }

    public final void g3(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeProcessedCid ");
        sb.append(cid);
        logi(StringBuilderCache.release(sb));
        this.b.add(cid);
        if (this.b.size() >= this.c || this.b.size() == this.a) {
            SPUtils sPUtils = getSPUtils();
            CopyOnWriteArraySet<String> copyOnWriteArraySet = this.b;
            synchronized (sPUtils) {
                String strL4 = sPUtils.l4(sPUtils.a.getString(sPUtils.f4("mark_del_error_conv"), ""), copyOnWriteArraySet);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("IMSDK_SPUtils remove group error: ");
                sb2.append(strL4);
                sPUtils.logi(StringBuilderCache.release(sb2));
                sPUtils.a.putString(sPUtils.f4("mark_del_error_conv"), strL4);
            }
            this.a -= this.b.size();
            this.b = new CopyOnWriteArraySet<>();
            if (!ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
                getWaitChecker().n3(false);
            } else {
                getWaitChecker().o3();
            }
        }
    }
}

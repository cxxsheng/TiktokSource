package com.ss.android.ugc.aweme.legoImp.task.kmp.common_service;

import X.C389090F7g;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.kmp.common.context.IAppContext;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AppContext implements IAppContext {
    public static volatile AppContext LIZ;

    public static AppContext LJJLIIJ() {
        if (LIZ == null) {
            synchronized (AppContext.class) {
                if (LIZ == null) {
                    LIZ = new AppContext();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.kmp.common.context.IAppContext
    public final void LJJIIZI(C389090F7g callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.bytedance.kmp.common.context.IAppContext
    public final void isDebug() {
    }

    @Override // com.bytedance.kmp.common.context.IAppContext
    public final int LJJJLL() {
        return !TiktokSkinHelper.isNightMode() ? 1 : 0;
    }

    @Override // com.bytedance.kmp.common.context.IAppContext
    public final String getChannel() {
        return AppContextManager.INSTANCE.getChannel();
    }

    @Override // com.bytedance.kmp.common.context.IAppContext
    public final String getAppId() {
        return String.valueOf(AppContextManager.INSTANCE.getAppId());
    }
}

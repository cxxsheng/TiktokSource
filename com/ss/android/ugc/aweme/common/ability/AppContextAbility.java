package com.ss.android.ugc.aweme.common.ability;

import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ability.IAppContextAbility;

/* loaded from: classes14.dex */
public final class AppContextAbility implements IAppContextAbility {
    public static volatile AppContextAbility LIZ;

    public static AppContextAbility LIZIZ() {
        if (LIZ == null) {
            synchronized (AppContextAbility.class) {
                if (LIZ == null) {
                    LIZ = new AppContextAbility();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ability.IAppContextAbility
    public final int getAppId() {
        return AppContextManager.INSTANCE.getAppId();
    }

    @Override // com.ss.android.ugc.aweme.ability.IAppContextAbility
    public final String getAppName() {
        return AppContextManager.INSTANCE.getAppName();
    }

    @Override // com.ss.android.ugc.aweme.ability.IAppContextAbility
    public final Context getApplicationContext() {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    @Override // com.ss.android.ugc.aweme.ability.IAppContextAbility
    public final String getChannel() {
        return AppContextManager.INSTANCE.getChannel();
    }

    @Override // com.ss.android.ugc.aweme.ability.IAppContextAbility
    public final String getStringAppName() {
        return AppContextManager.INSTANCE.getStringAppName();
    }

    @Override // com.ss.android.ugc.aweme.ability.IAppContextAbility
    public final long getVersionCode() {
        return AppContextManager.INSTANCE.getVersionCode();
    }

    @Override // com.ss.android.ugc.aweme.ability.IAppContextAbility
    public final String getVersionName() {
        return AppContextManager.INSTANCE.getVersionName();
    }

    public static IAppContextAbility LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAppContextAbility.class, false);
        if (serviceFromMap != null) {
            return (IAppContextAbility) serviceFromMap;
        }
        return LIZIZ();
    }
}

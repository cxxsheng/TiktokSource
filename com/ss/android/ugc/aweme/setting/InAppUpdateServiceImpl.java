package com.ss.android.ugc.aweme.setting;

import X.C19769112Gg;
import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.uikit.base.IComponent;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.update.SettingHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class InAppUpdateServiceImpl implements IInAppUpdatesService {
    public static volatile InAppUpdateServiceImpl singletonServiceImplInstanceOfSPI;

    public static InAppUpdateServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (InAppUpdateServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new InAppUpdateServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.setting.IInAppUpdatesService
    public void checkForUpdate(Activity activity, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.ss.android.ugc.aweme.setting.IInAppUpdatesService
    public void clearRemindVersion() {
        C19769112Gg.LIZIZ = false;
    }

    @Override // com.ss.android.ugc.aweme.setting.IInAppUpdatesService
    public void mobUpdateEvent(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // com.ss.android.ugc.aweme.setting.IInAppUpdatesService
    public boolean needRemindNewVersionAvaliable() {
        return C19769112Gg.LIZIZ;
    }

    public static IInAppUpdatesService createIInAppUpdatesServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IInAppUpdatesService.class, z);
        if (serviceFromMap != null) {
            return (IInAppUpdatesService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.setting.IInAppUpdatesService
    public void checkNewVersion(Context context, IComponent component) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(component, "component");
        new SettingHelper(context, component).LIZ();
    }
}

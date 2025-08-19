package com.ss.android.ugc.aweme.im.sdk.providedservices;

import X.AbstractC1846960y3P;
import X.C1730050v0q;
import X.C1866210yYS;
import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.im.core.sdk.SDKManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.im.abtest.IMFullyReleaseSlideBarEntranceSetting;
import com.ss.android.ugc.aweme.im.abtest.IMNewTitleBarRefactorExp;
import com.ss.android.ugc.aweme.im.sdk.messagepageactivity.MessagePageActivity;
import com.ss.android.ugc.aweme.im.service.IIMCoreService;
import com.ss.android.ugc.aweme.im.zoom.IMLargeFontModeOpt;
import com.ss.android.ugc.aweme.im.zoom.IMViewZoomHelper;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class IMCoreService implements IIMCoreService {
    public static volatile IMCoreService singletonServiceImplInstanceOfSPI;

    public static IMCoreService createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (IMCoreService.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new IMCoreService();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMCoreService
    public boolean isIMAirplaneEnable() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMCoreService
    public Class<? extends CommonPageFragment> getMessageFragmentClz() {
        return MessageFragmentProvided.getMessageFragmentClz();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMCoreService
    public float getScale() {
        if (((Boolean) IMLargeFontModeOpt.LIZJ.getValue()).booleanValue()) {
            return IMViewZoomHelper.LIZ();
        }
        return 1.0f;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMCoreService
    public boolean isImNewTitleBarEnablePlus() {
        C1866210yYS c1866210yYS = IMNewTitleBarRefactorExp.LIZ;
        if (!IMFullyReleaseSlideBarEntranceSetting.LIZ()) {
            return IMNewTitleBarRefactorExp.LIZIZ();
        }
        Boolean boolLIZ = ((C1866210yYS) IMNewTitleBarRefactorExp.LIZIZ.getValue()).LIZ();
        if (boolLIZ != null) {
            return boolLIZ.booleanValue();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMCoreService
    public boolean isInMessageList() {
        Activity[] activityStack = ActivityStack.getActivityStack();
        int length = activityStack.length - 1;
        while (true) {
            if (-1 >= length) {
                break;
            }
            Activity activity = activityStack[length];
            if (Intrinsics.areEqual(activity.getClass().getName(), "com.ss.android.ugc.aweme.splash.MainRedirectActivity")) {
                length--;
            } else if (activity instanceof MessagePageActivity) {
                return true;
            }
        }
        return false;
    }

    public static IIMCoreService createIIMCoreServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIMCoreService.class, z);
        if (serviceFromMap != null) {
            return (IIMCoreService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMCoreService
    public Context wrapZoomContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (((Boolean) IMLargeFontModeOpt.LIZJ.getValue()).booleanValue()) {
            return ZoomUtils.LJIILL(context, new AbstractC1846960y3P() { // from class: X.0y3Q
                @Override // X.AbstractC1846960y3P
                public final boolean LIZIZ() {
                    return ((Boolean) IMLargeFontModeOpt.LIZJ.getValue()).booleanValue();
                }

                @Override // X.AbstractC1846960y3P
                public final C1846730y32 LIZ(C1846740y33 fontMode) {
                    Intrinsics.checkNotNullParameter(fontMode, "fontMode");
                    return C1846920y3L.LIZ.LIZ(fontMode);
                }
            }, true);
        }
        return context;
    }

    public void hookSqlSubmit(String str, String str2) {
        C1730050v0q.LIZ().getClass();
        SDKManager.o.getIIMUtilService().getIMetricUtil().f3(str, str2);
    }
}

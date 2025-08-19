package com.ss.android.ugc.aweme.lancet.refact;

import X.C1346390l22;
import android.content.Context;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.toast.IDesignBugFixInvoker;
import com.ss.android.ugc.MonsterSingleTon;

/* loaded from: classes46.dex */
public class DesignBugFixInvoker implements IDesignBugFixInvoker {
    public static volatile DesignBugFixInvoker singletonServiceImplInstanceOfSPI;

    public static DesignBugFixInvoker createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (DesignBugFixInvoker.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new DesignBugFixInvoker();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    public static IDesignBugFixInvoker createIDesignBugFixInvokerbyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDesignBugFixInvoker.class, z);
        if (serviceFromMap != null) {
            return (IDesignBugFixInvoker) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.bytedance.ies.dmt.ui.toast.IDesignBugFixInvoker
    public DmtToast makeNegativeToast(Context context, int i) {
        if (C1346390l22.LIZ(context)) {
            return DmtToast.makeNegativeToast(context, i, 1, 2, (int) UIUtils.dip2Px(context, 12.0f));
        }
        if (C1346390l22.LIZIZ(context)) {
            return DmtToast.makeNegativeToast(context, i, 1, 2);
        }
        return null;
    }

    @Override // com.bytedance.ies.dmt.ui.toast.IDesignBugFixInvoker
    public DmtToast makeNeutralToast(Context context, String str) {
        if (C1346390l22.LIZ(context)) {
            return DmtToast.makeNeutralToast(context, str, 1, 2, (int) UIUtils.dip2Px(context, 12.0f));
        }
        if (C1346390l22.LIZIZ(context)) {
            return DmtToast.makeNeutralToast(context, str, 1, 2);
        }
        return null;
    }

    @Override // com.bytedance.ies.dmt.ui.toast.IDesignBugFixInvoker
    public DmtToast makePositiveToast(Context context, int i) {
        if (C1346390l22.LIZ(context)) {
            return DmtToast.makePositiveToast(context, i, 1, 2, (int) UIUtils.dip2Px(context, 12.0f));
        }
        if (C1346390l22.LIZIZ(context)) {
            return DmtToast.makePositiveToast(context, i, 1, 2);
        }
        return null;
    }

    @Override // com.bytedance.ies.dmt.ui.toast.IDesignBugFixInvoker
    public DmtToast makeNegativeToast(Context context, String str) {
        if (C1346390l22.LIZ(context)) {
            return DmtToast.makeNegativeToast(context, str, 1, 2, (int) UIUtils.dip2Px(context, 12.0f));
        }
        if (C1346390l22.LIZIZ(context)) {
            return DmtToast.makeNegativeToast(context, str, 1, 2);
        }
        return null;
    }

    @Override // com.bytedance.ies.dmt.ui.toast.IDesignBugFixInvoker
    public DmtToast makeNeutralToast(Context context, int i) {
        if (C1346390l22.LIZ(context)) {
            return DmtToast.makeNeutralToast(context, i, 1, 2, (int) UIUtils.dip2Px(context, 12.0f));
        }
        if (C1346390l22.LIZIZ(context)) {
            return DmtToast.makeNeutralToast(context, i, 1, 2);
        }
        return null;
    }

    @Override // com.bytedance.ies.dmt.ui.toast.IDesignBugFixInvoker
    public DmtToast makePositiveToast(Context context, String str) {
        if (C1346390l22.LIZ(context)) {
            return DmtToast.makePositiveToast(context, str, 1, 2, (int) UIUtils.dip2Px(context, 12.0f));
        }
        if (C1346390l22.LIZIZ(context)) {
            return DmtToast.makePositiveToast(context, str, 1, 2);
        }
        return null;
    }
}

package com.huawei.uikit.multiwindow;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.huawei.android.app.ActivityManagerEx;

/* loaded from: classes49.dex */
public class HwMultiWindow {
    public static ResultInfo getHwMultiWindowState() {
        try {
            return new ResultInfo(0, true, ActivityManagerEx.getHwMultiWindowState());
        } catch (NoClassDefFoundError | NoSuchFieldError | NoSuchMethodError unused) {
            return new ResultInfo(-3);
        }
    }

    public static ResultInfo isFreeFormVisible() {
        try {
            return new ResultInfo(0, ActivityManagerEx.isFreeFormVisible());
        } catch (NoClassDefFoundError | NoSuchFieldError | NoSuchMethodError unused) {
            return new ResultInfo(-3);
        }
    }

    public static class ResultInfo {
        public final int errCode;
        public final Bundle info;
        public final boolean isValue;

        public ResultInfo(int i) {
            this(i, false);
        }

        public ResultInfo(int i, boolean z) {
            this(i, z, null);
        }

        public ResultInfo(int i, boolean z, Bundle bundle) {
            this.errCode = i;
            this.isValue = z;
            this.info = bundle;
        }
    }

    public static ResultInfo isHwFreeFormState(Activity activity) {
        boolean z;
        if (activity == null) {
            return new ResultInfo(-1);
        }
        try {
            if (ActivityManagerEx.getActivityWindowMode(activity) == 102) {
                z = true;
            } else {
                z = false;
            }
            return new ResultInfo(0, z);
        } catch (NoClassDefFoundError | NoSuchFieldError | NoSuchMethodError unused) {
            return new ResultInfo(-3);
        }
    }

    public static ResultInfo startActivityOneStep(Intent intent, Context context) {
        if (intent != null && context != null) {
            try {
                ActivityManagerEx.startActivityOneStepWindow(context, intent, 102);
                return new ResultInfo(0, true);
            } catch (NoClassDefFoundError | NoSuchFieldError | NoSuchMethodError unused) {
                return new ResultInfo(-3);
            }
        }
        return new ResultInfo(-1);
    }
}

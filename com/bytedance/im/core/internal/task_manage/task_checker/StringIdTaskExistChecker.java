package com.bytedance.im.core.internal.task_manage.task_checker;

import android.text.TextUtils;

/* loaded from: classes37.dex */
public class StringIdTaskExistChecker extends TaskExistChecker<String> {
    public final void LJ(String str) {
        if (!TextUtils.isEmpty(str)) {
            LIZ(str);
        }
    }

    public final boolean LJFF(String str) {
        if (!TextUtils.isEmpty(str)) {
            return LIZJ(str);
        }
        return false;
    }

    public final boolean LJI(String str) {
        if (!TextUtils.isEmpty(str)) {
            return LIZLLL(str);
        }
        return false;
    }
}

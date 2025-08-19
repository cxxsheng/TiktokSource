package com.bytedance.minigame.merge.appbase.utils;

import android.app.Application;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BaseUIUtils {
    public static final BaseUIUtils INSTANCE = new BaseUIUtils();
    public static final Rect RECT = new Rect();

    @JvmStatic
    public static final String getString(int i) throws Resources.NotFoundException {
        Application hostApplication = HostAppInfoUtil.getHostApplication();
        if (hostApplication == null) {
            return "";
        }
        String string = hostApplication.getResources().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "context.resources.getString(resid)");
        return string;
    }

    @JvmStatic
    public static final boolean isShowInScreen(View view) {
        boolean localVisibleRect;
        if (view == null || view.getVisibility() != 0) {
            return false;
        }
        Rect rect = RECT;
        synchronized (rect) {
            localVisibleRect = view.getLocalVisibleRect(rect);
        }
        return localVisibleRect;
    }
}

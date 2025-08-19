package com.bytedance.android.livesdk.utils;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.Display;
import android.view.DisplayCutout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class LiveWindowController {
    public static final LiveWindowController LIZ = new LiveWindowController();

    @JvmStatic
    public static final Activity castActivity(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof Application) && (context instanceof ContextWrapper)) {
            return castActivity(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    @JvmStatic
    public static final boolean isInMultiWindowMode(Context context) {
        Activity activityCastActivity = castActivity(context);
        if (Build.VERSION.SDK_INT < 24 || activityCastActivity == null || !activityCastActivity.isInMultiWindowMode()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final Rect LIZ(Context context) {
        Rect rect;
        int i;
        Activity activityCastActivity = castActivity(context);
        if (activityCastActivity == null) {
            return null;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            rect = activityCastActivity.getWindowManager().getCurrentWindowMetrics().getBounds();
        } else {
            int dimensionPixelSize = 0;
            if (i2 >= 29) {
                LIZ.getClass();
                Configuration configuration = activityCastActivity.getResources().getConfiguration();
                try {
                    Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(configuration);
                    Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(obj.getClass().getDeclaredMethod("getBounds", new Class[0]), obj, new Object[0]);
                    Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type android.graphics.Rect");
                    rect = new Rect((Rect) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
                } catch (IllegalAccessException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ut.liv19", "com8wibouq", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                    rect = LIZIZ(activityCastActivity);
                } catch (NoSuchFieldException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.li.ut.liv19", "com8wibouq", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                    rect = LIZIZ(activityCastActivity);
                } catch (NoSuchMethodException e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.a.li.ut.liv19", "com8wibouq", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                    rect = LIZIZ(activityCastActivity);
                } catch (InvocationTargetException e4) {
                    CatcherTrace.reportThrowable(e4, "c.b.a.li.ut.liv19", "com8wibouq", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                    rect = LIZIZ(activityCastActivity);
                }
            } else if (i2 >= 28) {
                LIZ.getClass();
                rect = LIZIZ(activityCastActivity);
            } else if (i2 >= 24) {
                LIZ.getClass();
                rect = new Rect();
                Display defaultDisplay = activityCastActivity.getWindowManager().getDefaultDisplay();
                defaultDisplay.getRectSize(rect);
                if (!isInMultiWindowMode(activityCastActivity)) {
                    Intrinsics.checkNotNull(defaultDisplay);
                    Point point = new Point();
                    defaultDisplay.getRealSize(point);
                    Resources resources = activityCastActivity.getResources();
                    int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "navigation_bar_height", "dimen", "android");
                    if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
                        dimensionPixelSize = resources.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
                    }
                    int i3 = rect.bottom + dimensionPixelSize;
                    if (i3 == point.y) {
                        rect.bottom = i3;
                    } else {
                        int i4 = rect.right + dimensionPixelSize;
                        if (i4 == point.x) {
                            rect.right = i4;
                        }
                    }
                }
            } else {
                LIZ.getClass();
                Display defaultDisplay2 = activityCastActivity.getWindowManager().getDefaultDisplay();
                Intrinsics.checkNotNull(defaultDisplay2);
                Point point2 = new Point();
                defaultDisplay2.getRealSize(point2);
                rect = new Rect();
                int i5 = point2.x;
                if (i5 != 0 && (i = point2.y) != 0) {
                    rect.right = i5;
                    rect.bottom = i;
                } else {
                    defaultDisplay2.getRectSize(rect);
                }
            }
        }
        Intrinsics.checkNotNull(rect);
        return rect;
    }

    public static Rect LIZIZ(Activity activity) throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        DisplayCutout displayCutout;
        Object obj;
        int dimensionPixelSize;
        Rect rect = new Rect();
        Configuration configuration = activity.getResources().getConfiguration();
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(configuration);
            if (isInMultiWindowMode(activity)) {
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(obj2.getClass().getDeclaredMethod("getBounds", new Class[0]), obj2, new Object[0]);
                Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type android.graphics.Rect");
                rect.set((Rect) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
            } else {
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(obj2.getClass().getDeclaredMethod("getAppBounds", new Class[0]), obj2, new Object[0]);
                Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2, "null cannot be cast to non-null type android.graphics.Rect");
                rect.set((Rect) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2);
            }
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ut.liv19", "com8wiboup", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        } catch (NoSuchFieldException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ut.liv19", "com8wiboup", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        } catch (NoSuchMethodException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.ut.liv19", "com8wiboup", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        } catch (InvocationTargetException e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.li.ut.liv19", "com8wiboup", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        }
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        Intrinsics.checkNotNull(defaultDisplay);
        defaultDisplay.getRealSize(point);
        if (!isInMultiWindowMode(activity)) {
            Resources resources = activity.getResources();
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "navigation_bar_height", "dimen", "android");
            if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
                dimensionPixelSize = resources.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
            } else {
                dimensionPixelSize = 0;
            }
            int i = rect.bottom + dimensionPixelSize;
            if (i == point.y) {
                rect.bottom = i;
            } else {
                int i2 = rect.right + dimensionPixelSize;
                if (i2 == point.x) {
                    rect.right = i2;
                } else if (rect.left == dimensionPixelSize) {
                    rect.left = 0;
                }
            }
        }
        if ((rect.width() < point.x || rect.height() < point.y) && !isInMultiWindowMode(activity)) {
            try {
                Constructor constructor = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.DisplayInfo").getConstructor(new Class[0]);
                constructor.setAccessible(true);
                Object objNewInstance = constructor.newInstance(new Object[0]);
                Method declaredMethod = defaultDisplay.getClass().getDeclaredMethod("getDisplayInfo", objNewInstance.getClass());
                declaredMethod.setAccessible(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, defaultDisplay, new Object[]{objNewInstance});
                Field declaredField2 = objNewInstance.getClass().getDeclaredField("displayCutout");
                declaredField2.setAccessible(true);
                obj = declaredField2.get(objNewInstance);
            } catch (ClassNotFoundException e5) {
                CatcherTrace.reportThrowable(e5, "c.b.a.li.ut.liv19", "gcut1fodis1", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            } catch (IllegalAccessException e6) {
                CatcherTrace.reportThrowable(e6, "c.b.a.li.ut.liv19", "gcut1fodis1", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            } catch (InstantiationException e7) {
                CatcherTrace.reportThrowable(e7, "c.b.a.li.ut.liv19", "gcut1fodis1", "java/lang/InstantiationException", ProfileManager.VERSION);
            } catch (NoSuchFieldException e8) {
                CatcherTrace.reportThrowable(e8, "c.b.a.li.ut.liv19", "gcut1fodis1", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            } catch (NoSuchMethodException e9) {
                CatcherTrace.reportThrowable(e9, "c.b.a.li.ut.liv19", "gcut1fodis1", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            } catch (InvocationTargetException e10) {
                CatcherTrace.reportThrowable(e10, "c.b.a.li.ut.liv19", "gcut1fodis1", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            }
            if (obj instanceof DisplayCutout) {
                displayCutout = (DisplayCutout) obj;
            } else {
                displayCutout = null;
            }
            if (displayCutout != null) {
                if (rect.left == displayCutout.getSafeInsetLeft()) {
                    rect.left = 0;
                }
                if (point.x - rect.right == displayCutout.getSafeInsetRight()) {
                    rect.right += displayCutout.getSafeInsetRight();
                }
                if (rect.top == displayCutout.getSafeInsetTop()) {
                    rect.top = 0;
                }
                if (point.y - rect.bottom == displayCutout.getSafeInsetBottom()) {
                    rect.bottom += displayCutout.getSafeInsetBottom();
                }
            }
        }
        return rect;
    }
}

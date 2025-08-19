package com.ss.android.ugc.aweme.setting;

import android.content.res.Resources;
import android.os.Build;
import android.util.LongSparseArray;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.Map;

/* loaded from: classes.dex */
public class ResourcesFlusherExt {
    public static Field sColorDrawableCacheField;
    public static boolean sColorDrawableCacheFieldFetched;
    public static Field sDrawableCacheField;
    public static boolean sDrawableCacheFieldFetched;
    public static Field sResourcesImplField;
    public static boolean sResourcesImplFieldFetched;
    public static Class sThemedResourceCacheClazz;
    public static boolean sThemedResourceCacheClazzFetched;
    public static Field sThemedResourceCache_mThemedEntriesField;
    public static boolean sThemedResourceCache_mThemedEntriesFieldFetched;
    public static Field sThemedResourceCache_mUnthemedEntriesField;
    public static boolean sThemedResourceCache_mUnthemedEntriesFieldFetched;

    public static void flush(Resources resources) {
        int i = Build.VERSION.SDK_INT;
        if (i < 26) {
            if (i >= 24) {
                flushNougats(resources);
            } else {
                flushMarshmallows(resources);
            }
        }
    }

    public static void flushLollipops(Resources resources) throws NoSuchFieldException, SecurityException {
        if (!sDrawableCacheFieldFetched) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mDrawableCache");
                sDrawableCacheField = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.res5", "flulol", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            }
            sDrawableCacheFieldFetched = true;
        }
        Field field = sDrawableCacheField;
        if (field != null) {
            try {
                Map map = (Map) field.get(resources);
                if (map != null) {
                    map.clear();
                }
            } catch (IllegalAccessException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.set.res5", "flulol", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            }
        }
    }

    public static void flushMarshmallows(Resources resources) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (!sDrawableCacheFieldFetched) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mDrawableCache");
                sDrawableCacheField = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.res5", "flumar11", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            }
            sDrawableCacheFieldFetched = true;
        }
        Field field = sDrawableCacheField;
        if (field != null) {
            try {
                Object obj = field.get(resources);
                if (obj != null) {
                    flushThemedResourcesCache(obj);
                }
            } catch (IllegalAccessException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.set.res5", "flumar11", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            }
        }
    }

    public static void flushNougats(Resources resources) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (!sResourcesImplFieldFetched) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                sResourcesImplField = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.res5", "flunou", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            }
            sResourcesImplFieldFetched = true;
        }
        Field field = sResourcesImplField;
        if (field == null) {
            return;
        }
        try {
            Object obj = field.get(resources);
            if (obj != null) {
                if (!sDrawableCacheFieldFetched) {
                    try {
                        Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                        sDrawableCacheField = declaredField2;
                        declaredField2.setAccessible(true);
                    } catch (NoSuchFieldException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.set.res5", "flunou", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                    }
                    sDrawableCacheFieldFetched = true;
                }
                Field field2 = sDrawableCacheField;
                if (field2 != null) {
                    try {
                        Object obj2 = field2.get(obj);
                        if (obj2 != null) {
                            flushThemedResourcesCache(obj2);
                        }
                    } catch (IllegalAccessException e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.set.res5", "flunou", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                    }
                }
            }
        } catch (IllegalAccessException e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.set.res5", "flunou", "java/lang/IllegalAccessException", ProfileManager.VERSION);
        }
    }

    public static void flushThemedResourcesCache(Object obj) throws NoSuchFieldException, SecurityException {
        if (!sThemedResourceCacheClazzFetched) {
            try {
                sThemedResourceCacheClazz = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.content.res.ThemedResourceCache");
            } catch (ClassNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.res5", "fluthe1res8ca", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            }
            sThemedResourceCacheClazzFetched = true;
        }
        Class cls = sThemedResourceCacheClazz;
        if (cls == null) {
            return;
        }
        if (!sThemedResourceCache_mUnthemedEntriesFieldFetched) {
            try {
                Field declaredField = cls.getDeclaredField("mUnthemedEntries");
                sThemedResourceCache_mUnthemedEntriesField = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.set.res5", "fluthe1res8ca", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            }
            sThemedResourceCache_mUnthemedEntriesFieldFetched = true;
        }
        Field field = sThemedResourceCache_mUnthemedEntriesField;
        if (field == null) {
            return;
        }
        try {
            LongSparseArray longSparseArray = (LongSparseArray) field.get(obj);
            if (longSparseArray != null) {
                longSparseArray.clear();
            }
        } catch (IllegalAccessException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.set.res5", "fluthe1res8ca", "java/lang/IllegalAccessException", ProfileManager.VERSION);
        }
    }

    public static void flushThemedResourcesThemeCache(Object obj) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (!sThemedResourceCacheClazzFetched) {
            try {
                sThemedResourceCacheClazz = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.content.res.ThemedResourceCache");
            } catch (ClassNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.res5", "fluthe1res8theca", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            }
            sThemedResourceCacheClazzFetched = true;
        }
        Class cls = sThemedResourceCacheClazz;
        if (cls == null) {
            return;
        }
        if (!sThemedResourceCache_mThemedEntriesFieldFetched) {
            try {
                Field declaredField = cls.getDeclaredField("mThemedEntries");
                sThemedResourceCache_mThemedEntriesField = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.set.res5", "fluthe1res8theca", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            }
            sThemedResourceCache_mThemedEntriesFieldFetched = true;
        }
        Field field = sThemedResourceCache_mThemedEntriesField;
        if (field == null) {
            return;
        }
        try {
            Object obj2 = field.get(obj);
            if (obj2 != null && (obj2 instanceof Map)) {
                ((Map) obj2).clear();
            }
        } catch (IllegalAccessException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.set.res5", "fluthe1res8theca", "java/lang/IllegalAccessException", ProfileManager.VERSION);
        }
    }

    public static void flushOreos(Resources resources) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (!sResourcesImplFieldFetched) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                sResourcesImplField = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.res5", "fluore", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            }
            sResourcesImplFieldFetched = true;
        }
        Field field = sResourcesImplField;
        if (field == null) {
            return;
        }
        try {
            Object obj = field.get(resources);
            if (obj != null) {
                if (!sDrawableCacheFieldFetched) {
                    try {
                        Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                        sDrawableCacheField = declaredField2;
                        declaredField2.setAccessible(true);
                    } catch (NoSuchFieldException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.set.res5", "fluore", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                    }
                    sDrawableCacheFieldFetched = true;
                }
                Field field2 = sDrawableCacheField;
                if (field2 != null) {
                    try {
                        Object obj2 = field2.get(obj);
                        if (obj2 != null) {
                            flushThemedResourcesCache(obj2);
                            flushThemedResourcesThemeCache(obj2);
                        }
                    } catch (IllegalAccessException e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.set.res5", "fluore", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                    }
                }
                if (!sColorDrawableCacheFieldFetched) {
                    try {
                        Field declaredField3 = obj.getClass().getDeclaredField("mColorDrawableCache");
                        sColorDrawableCacheField = declaredField3;
                        declaredField3.setAccessible(true);
                    } catch (NoSuchFieldException e4) {
                        CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.set.res5", "fluore", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                    }
                    sColorDrawableCacheFieldFetched = true;
                }
                Field field3 = sColorDrawableCacheField;
                if (field3 != null) {
                    try {
                        Object obj3 = field3.get(obj);
                        if (obj3 != null) {
                            flushThemedResourcesCache(obj3);
                            flushThemedResourcesThemeCache(obj3);
                        }
                    } catch (IllegalAccessException e5) {
                        CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.set.res5", "fluore", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                    }
                }
            }
        } catch (IllegalAccessException e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.set.res5", "fluore", "java/lang/IllegalAccessException", ProfileManager.VERSION);
        }
    }
}

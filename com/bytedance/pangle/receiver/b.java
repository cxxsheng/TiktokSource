package com.bytedance.pangle.receiver;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.pangle.util.FieldUtils;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class b {
    public static final c a;

    public interface c {
        boolean a(Context context);
    }

    /* renamed from: com.bytedance.pangle.receiver.b$b, reason: collision with other inner class name */
    public static class C0117b extends e {
        @Override // com.bytedance.pangle.receiver.b.e, com.bytedance.pangle.receiver.b.a, com.bytedance.pangle.receiver.b.c
        public final boolean a(Context context) {
            return false;
        }

        public C0117b() {
            super((byte) 0);
        }

        public /* synthetic */ C0117b(byte b) {
            this();
        }
    }

    public static class d extends a {
        public d() {
            super((byte) 0);
        }

        public /* synthetic */ d(byte b) {
            this();
        }

        @Override // com.bytedance.pangle.receiver.b.a, com.bytedance.pangle.receiver.b.c
        public final boolean a(Context context) {
            Object objA = a.a(context, "mWhiteList");
            if (objA instanceof List) {
                ((List) objA).add(context.getPackageName());
                return true;
            }
            return false;
        }
    }

    public static class e extends a {
        public e() {
            super((byte) 0);
        }

        public /* synthetic */ e(byte b) {
            this();
        }

        @Override // com.bytedance.pangle.receiver.b.a, com.bytedance.pangle.receiver.b.c
        public boolean a(Context context) {
            Object objA = a.a(context, "mWhiteListMap");
            if (!(objA instanceof Map)) {
                return false;
            }
            Map map = (Map) objA;
            List arrayList = (List) map.get(0);
            if (arrayList == null) {
                arrayList = new ArrayList();
                map.put(0, arrayList);
            }
            arrayList.add(context.getPackageName());
            return true;
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        byte b = 0;
        if (i < 24) {
            a = new a(b);
            return;
        }
        if (i < 26) {
            a = new d(b);
        } else if (i < 28) {
            a = new e(b);
        } else {
            a = new C0117b(b);
        }
    }

    public static class a implements c {
        public a() {
        }

        public /* synthetic */ a(byte b) {
            this();
        }

        public static Object b(Context context) {
            Field field;
            Object field2;
            try {
                Field field3 = FieldUtils.getField(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.LoadedApk"), "mReceiverResource");
                if (field3 != null && (field = FieldUtils.getField(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ContextImpl"), "mPackageInfo")) != null && (field2 = FieldUtils.readField(field, context)) != null) {
                    return FieldUtils.readField(field3, field2);
                }
                return null;
            } catch (Throwable unused) {
                return null;
            }
        }

        @Override // com.bytedance.pangle.receiver.b.c
        public boolean a(Context context) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
            Object objB = b(context);
            Object objA = a(objB, "mWhiteList");
            if (objA instanceof String[]) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(context.getPackageName());
                Collections.addAll(arrayList, (Object[]) objA);
                FieldUtils.writeField(objB, "mWhiteList", arrayList.toArray(new String[arrayList.size()]));
                return true;
            }
            if (objB != null) {
                FieldUtils.writeField(objB, "mResourceConfig", (Object) null);
                return false;
            }
            return false;
        }

        public static Object a(Object obj, String str) {
            if (obj != null) {
                try {
                    return FieldUtils.readField(obj, str);
                } catch (Throwable unused) {
                    return null;
                }
            }
            return null;
        }

        public static Object a(Context context, String str) {
            return a(b(context), str);
        }
    }

    public static void a(Application application) {
        if (application != null) {
            try {
                if (TextUtils.equals(Build.BRAND.toLowerCase(), "huawei")) {
                    a.a(application.getBaseContext());
                }
            } catch (Throwable unused) {
            }
        }
    }
}

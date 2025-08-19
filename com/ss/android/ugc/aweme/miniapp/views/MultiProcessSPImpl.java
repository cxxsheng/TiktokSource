package com.ss.android.ugc.aweme.miniapp.views;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.thread.ThreadUtil;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.util.JsonBuilder;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MultiProcessSPImpl implements SharedPreferences {
    public final File a;
    public JSONObject b;

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return new MultiProcessSPEditor(this.b);
    }

    public class MultiProcessSPEditor implements SharedPreferences.Editor {
        public volatile JsonBuilder LIZ;
        public final Set<String> LIZIZ = new HashSet();
        public volatile JSONObject LIZJ;

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor clear() {
            ((HashSet) this.LIZIZ).clear();
            this.LIZ = new JsonBuilder();
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final void apply() {
            MultiProcessSPImpl.this.b = LIZ();
            ThreadUtil.runNotOnUIThread(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.views.MultiProcessSPImpl.MultiProcessSPEditor.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    MultiProcessSPEditor.this.commit();
                }
            });
        }

        public final JSONObject LIZ() throws JSONException {
            if (this.LIZJ != null && ((HashSet) this.LIZIZ).isEmpty()) {
                return this.LIZJ;
            }
            JSONObject jSONObjectBuild = this.LIZ.build();
            Iterator it = ((HashSet) this.LIZIZ).iterator();
            while (it.hasNext()) {
                jSONObjectBuild.remove((String) it.next());
            }
            ((HashSet) this.LIZIZ).clear();
            this.LIZJ = jSONObjectBuild;
            return jSONObjectBuild;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:61:0x0130 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:73:0x00dc A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:77:0x00f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
        @Override // android.content.SharedPreferences.Editor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean commit() throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 333
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp.views.MultiProcessSPImpl.MultiProcessSPEditor.commit():boolean");
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor remove(String str) {
            ((HashSet) this.LIZIZ).add(str);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putString(String str, String str2) {
            LIZIZ(str2, str);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putBoolean(String str, boolean z) {
            LIZIZ(Boolean.valueOf(z), str);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putFloat(String str, float f) {
            LIZIZ(Float.valueOf(f), str);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putInt(String str, int i) {
            LIZIZ(Integer.valueOf(i), str);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putLong(String str, long j) {
            LIZIZ(Long.valueOf(j), str);
            return this;
        }

        public final void LIZIZ(Object obj, String str) {
            this.LIZ.put(str, obj);
            this.LIZJ = null;
        }

        public MultiProcessSPEditor(JSONObject jSONObject) {
            this.LIZ = new JsonBuilder(jSONObject);
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putStringSet(String str, Set<String> set) {
            JSONArray jSONArray = new JSONArray();
            if (set != null) {
                Iterator<String> it = set.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
            }
            LIZIZ(jSONArray, str);
            return this;
        }
    }

    @Override // android.content.SharedPreferences
    public final Map<String, ?> getAll() {
        HashMap map = new HashMap();
        JSONArray jSONArrayNames = this.b.names();
        for (int i = 0; i < jSONArrayNames.length(); i++) {
            String strOptString = jSONArrayNames.optString(i);
            if (!TextUtils.isEmpty(strOptString)) {
                map.put(strOptString, this.b.opt(strOptString));
            }
        }
        return map;
    }

    @Override // android.content.SharedPreferences
    public final boolean contains(String str) {
        return this.b.has(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00df A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MultiProcessSPImpl(java.io.File r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp.views.MultiProcessSPImpl.<init>(java.io.File):void");
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z) {
        return this.b.optBoolean(str, z);
    }

    @Override // android.content.SharedPreferences
    public final int getInt(String str, int i) {
        return this.b.optInt(str, i);
    }

    @Override // android.content.SharedPreferences
    public final long getLong(String str, long j) {
        return this.b.optLong(str, j);
    }

    @Override // android.content.SharedPreferences
    public final String getString(String str, String str2) {
        return this.b.optString(str, str2);
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(String str, float f) {
        return (float) this.b.optDouble(str, f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.Set<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Set<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.HashSet] */
    @Override // android.content.SharedPreferences
    public final Set<String> getStringSet(String str, Set<String> set) {
        JSONArray jSONArrayOptJSONArray = this.b.optJSONArray(str);
        if (jSONArrayOptJSONArray != null) {
            set = new HashSet<>();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                set.add(String.valueOf(jSONArrayOptJSONArray.opt(i)));
            }
        }
        return set;
    }

    public static MultiProcessSPImpl newInst(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "/appbrand/mp_f_sp/");
            if (file.exists() || file.mkdirs()) {
                File file2 = new File(file, str);
                try {
                    if (!file2.exists()) {
                        if (!file2.createNewFile()) {
                            return null;
                        }
                    }
                    if (file2.canRead() && file2.canWrite()) {
                        try {
                            return new MultiProcessSPImpl(file2);
                        } catch (IOException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.vie3.mul9", "neins7", "java/io/IOException", ProfileManager.VERSION);
                            AppBrandLogger.e("MP.SP.File", e);
                            return null;
                        }
                    }
                } catch (IOException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.m.vie3.mul9", "neins7", "java/io/IOException", ProfileManager.VERSION);
                    AppBrandLogger.e("MP.SP.File", e2);
                    return null;
                }
            }
        }
        return null;
    }
}

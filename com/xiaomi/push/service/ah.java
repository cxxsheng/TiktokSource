package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Pair;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.push.gj;
import com.xiaomi.push.gk;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class ah {
    public static volatile ah a;

    /* renamed from: a, reason: collision with other field name */
    public SharedPreferences f1021a;

    /* renamed from: a, reason: collision with other field name */
    public HashSet<a> f1022a = new HashSet<>();
    public SharedPreferences b;

    public static abstract class a implements Runnable {
        public CallbackRunnable _d_p;
        public String mDescription;
        public int mId;

        public abstract void onCallback();

        public int hashCode() {
            return this.mId;
        }

        @Override // java.lang.Runnable
        public final void run() {
            onCallback();
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a) || this.mId != ((a) obj).mId) {
                return false;
            }
            return true;
        }

        public a(int i, String str) {
            this.mId = i;
            this.mDescription = str;
        }
    }

    public int a(int i, int i2) {
        try {
            String strA = a(i);
            if (this.b.contains(strA)) {
                return this.b.getInt(strA, 0);
            }
            return this.f1021a.contains(strA) ? this.f1021a.getInt(strA, 0) : i2;
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append(" oc int error ");
            sb.append(e);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            return i2;
        }
    }

    public String a(int i, String str) {
        try {
            String strA = a(i);
            if (this.b.contains(strA)) {
                return this.b.getString(strA, null);
            }
            return this.f1021a.contains(strA) ? this.f1021a.getString(strA, null) : str;
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append(" oc string error ");
            sb.append(e);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            return str;
        }
    }

    public boolean a(int i, boolean z) {
        try {
            String strA = a(i);
            if (this.b.contains(strA)) {
                return this.b.getBoolean(strA, false);
            }
            return this.f1021a.contains(strA) ? this.f1021a.getBoolean(strA, false) : z;
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append(" oc boolean error ");
            sb.append(e);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            return z;
        }
    }

    private String a(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("oc_");
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    private String a(gk gkVar) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("oc_version_");
        sb.append(gkVar.a());
        return StringBuilderCache.release(sb);
    }

    public synchronized void a() {
        this.f1022a.clear();
    }

    public void b() {
        com.xiaomi.channel.commonutils.logger.b.c("OC_Callback : receive new oc data");
        HashSet hashSet = new HashSet();
        synchronized (this) {
            hashSet.addAll(this.f1022a);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar != null) {
                aVar.run();
            }
        }
        hashSet.clear();
    }

    public ah(Context context) {
        this.f1021a = KevaSpAopHook.getSharedPreferences(context, "mipush_oc_normal", 0);
        this.b = KevaSpAopHook.getSharedPreferences(context, "mipush_oc_custom", 0);
    }

    public static ah a(Context context) {
        if (a == null) {
            synchronized (ah.class) {
                if (a == null) {
                    a = new ah(context);
                }
            }
        }
        return a;
    }

    public synchronized void a(a aVar) {
        if (!this.f1022a.contains(aVar)) {
            this.f1022a.add(aVar);
        }
    }

    public void a(List<Pair<Integer, Object>> list) {
        if (com.xiaomi.push.y.a(list)) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.b.edit();
        for (Pair<Integer, Object> pair : list) {
            Object obj = pair.first;
            if (obj != null) {
                String strA = a(((Integer) obj).intValue());
                if (pair.second == null) {
                    editorEdit.remove(strA);
                } else {
                    a(editorEdit, pair, strA);
                }
            }
        }
        editorEdit.apply();
    }

    public void a(List<Pair<gk, Integer>> list, List<Pair<Integer, Object>> list2) {
        if (!com.xiaomi.push.y.a(list) && !com.xiaomi.push.y.a(list2)) {
            SharedPreferences.Editor editorEdit = this.f1021a.edit();
            editorEdit.clear();
            for (Pair<gk, Integer> pair : list) {
                Object obj = pair.first;
                if (obj != null && pair.second != null) {
                    editorEdit.putInt(a((gk) obj), ((Integer) pair.second).intValue());
                }
            }
            for (Pair<Integer, Object> pair2 : list2) {
                Object obj2 = pair2.first;
                if (obj2 != null && pair2.second != null) {
                    a(editorEdit, pair2, a(((Integer) obj2).intValue()));
                }
            }
            editorEdit.apply();
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.m1119a("not update oc, because versions or configs are empty");
    }

    public int a(gk gkVar, int i) {
        try {
            return this.f1021a.getInt(a(gkVar), i);
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(gkVar);
            sb.append(" version error ");
            sb.append(e);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            return i;
        }
    }

    public long a(int i, long j) {
        try {
            String strA = a(i);
            if (this.b.contains(strA)) {
                return this.b.getLong(strA, 0L);
            }
            if (this.f1021a.contains(strA)) {
                return this.f1021a.getLong(strA, 0L);
            }
            return j;
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append(" oc long error ");
            sb.append(e);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            return j;
        }
    }

    private void a(SharedPreferences.Editor editor, Pair<Integer, Object> pair, String str) {
        Object obj = pair.second;
        if (obj instanceof Integer) {
            editor.putInt(str, ((Integer) obj).intValue());
            return;
        }
        if (obj instanceof Long) {
            editor.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (str.equals(a(gj.AppIsInstalledList.a()))) {
                editor.putString(str, com.xiaomi.push.ax.a(str2));
                return;
            } else {
                editor.putString(str, str2);
                return;
            }
        }
        if (!(obj instanceof Boolean)) {
            return;
        }
        editor.putBoolean(str, ((Boolean) obj).booleanValue());
    }
}

package com.loc;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class ff {
    public File b;
    public Handler d;
    public String e;
    public boolean f;
    public LinkedList<fe> a = new LinkedList<>();
    public boolean c = false;
    public Runnable g = new Runnable() { // from class: com.loc.ff.1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() throws IOException {
            if (ff.this.c) {
                return;
            }
            if (ff.this.f) {
                ff.this.b();
                ff.d(ff.this);
            }
            if (ff.this.d != null) {
                ff.this.d.postDelayed(ff.this.g, 60000L);
            }
        }
    };

    public ff(Context context, Handler handler) {
        this.e = null;
        this.d = handler;
        String path = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getPath();
        if (this.e == null) {
            this.e = gd.l(context);
        }
        try {
            this.b = new File(path, "hisloc");
        } catch (Throwable th) {
            el.a(th);
        }
        a();
        Handler handler2 = this.d;
        if (handler2 != null) {
            QmiHandler.removeCallbacks2(handler2, this.g);
            this.d.postDelayed(this.g, 60000L);
        }
    }

    private void a() {
        LinkedList<fe> linkedList = this.a;
        if (linkedList == null || linkedList.size() <= 0) {
            Iterator<String> it = gd.a(this.b).iterator();
            while (it.hasNext()) {
                try {
                    String str = new String(fk.b(q.b(it.next()), this.e), "UTF-8");
                    fe feVar = new fe();
                    feVar.a(new JSONObject(str));
                    this.a.add(feVar);
                } catch (UnsupportedEncodingException | JSONException e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }

    private void a(fe feVar, int i) {
        if (feVar == null) {
            return;
        }
        Iterator<fe> it = this.a.iterator();
        fe feVar2 = null;
        int i2 = 0;
        fe feVar3 = null;
        while (it.hasNext()) {
            fe next = it.next();
            if (next.a == i) {
                if (feVar3 == null) {
                    feVar3 = next;
                }
                i2++;
                feVar2 = next;
            }
        }
        if (feVar2 == null || feVar.d - feVar2.d >= 20000 || gd.a(new double[]{feVar.b, feVar.c, feVar2.b, feVar2.c}) >= 20.0f) {
            if (i2 >= 5) {
                this.a.remove(feVar3);
            }
            if (this.a.size() >= 10) {
                this.a.removeFirst();
            }
            this.a.add(feVar);
            this.f = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() throws IOException {
        StringBuilder sb = new StringBuilder();
        Iterator<fe> it = this.a.iterator();
        while (it.hasNext()) {
            try {
                String strA = it.next().a();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(q.b(fk.a(strA.getBytes("UTF-8"), this.e)));
                sb2.append("\n");
                sb.append(StringBuilderCache.release(sb2));
            } catch (UnsupportedEncodingException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        String string = sb.toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        gd.a(this.b, string);
    }

    public static boolean b(ArrayList<fc> arrayList, ArrayList<ei> arrayList2) {
        return arrayList == null || arrayList.size() <= 0 || arrayList2 == null || arrayList2.size() <= 0 || (((long) arrayList.size()) < 4 && ((long) arrayList2.size()) < 20);
    }

    public static /* synthetic */ boolean d(ff ffVar) {
        ffVar.f = false;
        return false;
    }

    public final List<fe> a(ArrayList<fc> arrayList, ArrayList<ei> arrayList2) {
        if (!b(arrayList, arrayList2)) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList3 = new ArrayList();
        Iterator<fe> it = this.a.iterator();
        int i = 0;
        while (it.hasNext()) {
            fe next = it.next();
            if (jCurrentTimeMillis - next.d < 21600000000L) {
                arrayList3.add(next);
                i++;
            }
            if (i == 10) {
                break;
            }
        }
        return arrayList3;
    }

    public final void a(fe feVar) {
        a(feVar, 1);
    }

    public final void a(boolean z) {
        if (!z) {
            this.g.run();
        }
        Handler handler = this.d;
        if (handler != null) {
            QmiHandler.removeCallbacks2(handler, this.g);
        }
        this.c = true;
    }

    public final void b(fe feVar) {
        a(feVar, 12);
    }

    public final void c(fe feVar) {
        if (this.a.size() > 0) {
            int i = feVar.a;
            if (i != 6 && i != 5) {
                if (this.a.contains(feVar)) {
                    return;
                }
                if (this.a.size() >= 10) {
                    this.a.removeFirst();
                }
                this.a.add(feVar);
                this.f = true;
                return;
            }
            fe last = this.a.getLast();
            if (last.c == feVar.c && last.b == feVar.b && last.e == feVar.e) {
                return;
            }
            if (this.a.size() >= 10) {
                this.a.removeFirst();
            }
            this.a.add(feVar);
            this.f = true;
        }
    }
}

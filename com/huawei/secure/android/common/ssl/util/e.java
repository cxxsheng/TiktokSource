package com.huawei.secure.android.common.ssl.util;

import android.content.Context;
import android.os.AsyncTask;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.InputStream;

/* loaded from: classes3.dex */
public class e extends AsyncTask<Context, Integer, Boolean> {
    public static final String a = "e";

    @Override // android.os.AsyncTask
    public void onPreExecute() {
        g.a(a, "onPreExecute");
    }

    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onProgressUpdate(Integer... numArr) {
        g.c(a, "onProgressUpdate");
    }

    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(Boolean bool) {
        if (bool.booleanValue()) {
            g.c(a, "onPostExecute: upate done");
        } else {
            g.b(a, "onPostExecute: upate failed");
        }
    }

    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Boolean doInBackground(Context... contextArr) {
        InputStream bksFromTss;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            bksFromTss = BksUtil.getBksFromTss(contextArr[0]);
        } catch (Exception e) {
            String str = a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doInBackground: exception : ");
            sb.append(e.getMessage());
            g.b(str, StringBuilderCache.release(sb));
            bksFromTss = null;
        }
        String str2 = a;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("doInBackground: get bks from hms tss cost : ");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb2.append(" ms");
        g.a(str2, StringBuilderCache.release(sb2));
        if (bksFromTss != null) {
            f.a(bksFromTss);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }
}

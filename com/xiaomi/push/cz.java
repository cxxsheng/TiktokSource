package com.xiaomi.push;

import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public class cz {
    public static String a = "/MiPushLog";

    /* renamed from: a, reason: collision with other field name */
    public int f332a;

    /* renamed from: a, reason: collision with other field name */
    public boolean f335a;

    /* renamed from: b, reason: collision with other field name */
    public String f336b;
    public String c;

    /* renamed from: a, reason: collision with other field name */
    public final SimpleDateFormat f333a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    public int b = 2097152;

    /* renamed from: a, reason: collision with other field name */
    public ArrayList<File> f334a = new ArrayList<>();

    public void a(int i) {
        if (i != 0) {
            this.b = i;
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public cz m1335a(File file) {
        if (file.exists()) {
            this.f334a.add(file);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.xiaomi.push.cz] */
    private void a(File file) throws Throwable {
        Object obj;
        Object obj2;
        ?? bufferedReader = "; sdk :48; andver :";
        Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}");
        BufferedWriter bufferedWriter = null;
        try {
            try {
                BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file)));
                try {
                    bufferedWriter2.write("model :" + Build.MODEL + "; os :" + Build.VERSION.INCREMENTAL + "; uid :" + com.xiaomi.push.service.ax.m1784a() + "; lng :" + Locale.getDefault().toString() + "; sdk :48; andver :" + Build.VERSION.SDK_INT + "\n");
                    this.f332a = 0;
                    Iterator<File> it = this.f334a.iterator();
                    while (it.hasNext()) {
                        bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(it.next())));
                        try {
                            a(bufferedReader, bufferedWriter2, patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile);
                            bufferedReader.close();
                            bufferedWriter = bufferedReader;
                        } catch (FileNotFoundException e) {
                            e = e;
                            bufferedWriter = bufferedWriter2;
                            obj2 = bufferedReader;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("LOG: filter error = ");
                            sb.append(e.getMessage());
                            com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb));
                            bufferedReader = obj2;
                            v.a(bufferedWriter);
                            v.a((Closeable) bufferedReader);
                            return;
                        } catch (IOException e2) {
                            e = e2;
                            bufferedWriter = bufferedWriter2;
                            obj = bufferedReader;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("LOG: filter error = ");
                            sb2.append(e.getMessage());
                            com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb2));
                            bufferedReader = obj;
                            v.a(bufferedWriter);
                            v.a((Closeable) bufferedReader);
                            return;
                        } catch (Throwable th) {
                            th = th;
                            bufferedWriter = bufferedWriter2;
                            v.a(bufferedWriter);
                            v.a((Closeable) bufferedReader);
                            throw th;
                        }
                    }
                    bufferedWriter2.write(cf.a().c());
                    v.a(bufferedWriter2);
                    v.a(bufferedWriter);
                } catch (FileNotFoundException e3) {
                    e = e3;
                    bufferedReader = bufferedWriter;
                } catch (IOException e4) {
                    e = e4;
                    bufferedReader = bufferedWriter;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader = bufferedWriter;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (FileNotFoundException e5) {
            e = e5;
            obj2 = null;
        } catch (IOException e6) {
            e = e6;
            obj = null;
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = 0;
        }
    }

    public cz a(Date date, Date date2) {
        if (date.after(date2)) {
            this.f336b = this.f333a.format(date2);
            this.c = this.f333a.format(date);
            return this;
        }
        this.f336b = this.f333a.format(date);
        this.c = this.f333a.format(date2);
        return this;
    }

    private void a(BufferedReader bufferedReader, BufferedWriter bufferedWriter, Pattern pattern) throws IOException {
        char[] cArr = new char[4096];
        int i = bufferedReader.read(cArr);
        boolean z = false;
        while (i != -1 && !z) {
            String str = new String(cArr, 0, i);
            Matcher matcher = pattern.matcher(str);
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i2 >= i || !matcher.find(i2)) {
                    break;
                }
                int iStart = matcher.start();
                String strSubstring = str.substring(iStart, this.f336b.length() + iStart);
                if (!this.f335a) {
                    if (strSubstring.compareTo(this.f336b) >= 0) {
                        this.f335a = true;
                        i3 = iStart;
                    }
                } else if (strSubstring.compareTo(this.c) > 0) {
                    z = true;
                    i = iStart;
                    break;
                }
                int iIndexOf = str.indexOf(10, iStart);
                if (iIndexOf == -1) {
                    iIndexOf = this.f336b.length();
                }
                i2 = iStart + iIndexOf;
            }
            if (this.f335a) {
                int i4 = i - i3;
                this.f332a += i4;
                if (z) {
                    bufferedWriter.write(cArr, i3, i4);
                    return;
                } else {
                    bufferedWriter.write(cArr, i3, i4);
                    if (this.f332a > this.b) {
                        return;
                    }
                }
            }
            i = bufferedReader.read(cArr);
        }
    }

    public File a(Context context, Date date, Date date2, File file) throws Throwable {
        File file2;
        if ("com.xiaomi.xmsf".equalsIgnoreCase(context.getPackageName())) {
            file2 = cy.a(context);
            if (file2 == null) {
                return null;
            }
            m1335a(new File(file2, "xmsf.log.1"));
            m1335a(new File(file2, "xmsf.log"));
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context));
            sb.append(a);
            file2 = new File(StringBuilderCache.release(sb));
            if (!u.m1843a(file2)) {
                return null;
            }
            m1335a(new File(file2, "log0.txt"));
            m1335a(new File(file2, "log1.txt"));
        }
        if (!file2.isDirectory()) {
            return null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(date.getTime());
        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb2.append(date2.getTime());
        sb2.append(".zip");
        File file3 = new File(file, StringBuilderCache.release(sb2));
        if (file3.exists()) {
            return null;
        }
        a(date, date2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        File file4 = new File(file, "log.txt");
        a(file4);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("LOG: filter cost = ");
        sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
        com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb3));
        if (file4.exists()) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            v.a(file3, file4);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("LOG: zip cost = ");
            sb4.append(System.currentTimeMillis() - jCurrentTimeMillis2);
            com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb4));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file4);
            if (file3.exists()) {
                return file3;
            }
        }
        return null;
    }
}

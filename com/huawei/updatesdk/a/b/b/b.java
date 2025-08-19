package com.huawei.updatesdk.a.b.b;

import O.O;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.huawei.updatesdk.a.a.c.d;
import com.huawei.updatesdk.service.c.g;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;

/* loaded from: classes3.dex */
public class b extends AsyncTask<Void, Void, Void> {
    public HttpURLConnection a;
    public boolean b;
    public com.huawei.updatesdk.a.b.b.a c;
    public Handler d;

    public static class a extends TransmitHandler {
        public a() {
        }

        public void com_huawei_updatesdk_a_b_b_b$a_fork_by_async_handleMessage(Message message) {
            super.handleMessage(message);
            Object obj = message.obj;
            if (obj instanceof com.huawei.updatesdk.a.b.b.a) {
                com.huawei.updatesdk.a.b.b.a aVar = (com.huawei.updatesdk.a.b.b.a) obj;
                Intent intent = new Intent();
                com.huawei.updatesdk.a.b.c.b bVarA = com.huawei.updatesdk.a.b.c.b.a(intent);
                int i = message.what;
                if (i == 2) {
                    intent.putExtra("download_apk_size", aVar.b());
                    intent.putExtra("download_apk_already", aVar.a());
                    com.huawei.updatesdk.service.b.c.a().b(bVarA);
                    return;
                }
                if (i != 3) {
                    if (i == 4) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(b.d());
                        sb.append("/appmarket.apk");
                        g.a(StringBuilderCache.release(sb), "com.huawei.appmarket");
                    } else if (i != 5) {
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putInt("download_status_param", message.what);
                intent.putExtras(bundle);
                com.huawei.updatesdk.service.b.c.a().a(bVarA);
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                com_huawei_updatesdk_a_b_b_b$a_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }
    }

    public b(com.huawei.updatesdk.a.b.b.a aVar) {
        a aVar2 = new a();
        QmiHandler.setName2(aVar2, "b_<init>_d");
        this.d = aVar2;
        this.c = aVar;
    }

    private void a(int i, long j, int i2) {
        com.huawei.updatesdk.a.b.b.a aVar = new com.huawei.updatesdk.a.b.b.a();
        aVar.a(i);
        aVar.a(j);
        Handler handler = this.d;
        if (handler == null) {
            return;
        }
        handler.sendMessage(handler.obtainMessage(i2, aVar));
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x007d, code lost:
    
        if (r6 == null) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(com.huawei.updatesdk.a.b.b.a r8, java.lang.String r9) throws java.lang.Throwable {
        /*
            r7 = this;
            java.lang.String r4 = "Close FileOutputStream failed!"
            java.lang.String r3 = "DownloadMarketTask"
            if (r8 == 0) goto L92
            java.lang.String r0 = r8.c()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L92
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r9)
            java.lang.String r0 = "/appmarket.apk"
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.io.File r0 = new java.io.File
            r0.<init>(r1)
            r6 = 0
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch: java.lang.Exception -> L4a java.io.FileNotFoundException -> L65 java.lang.Throwable -> L87
            r5.<init>(r0)     // Catch: java.lang.Exception -> L4a java.io.FileNotFoundException -> L65 java.lang.Throwable -> L87
            boolean r0 = r7.a(r8, r5, r1)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L44 java.io.FileNotFoundException -> L47
            if (r0 != 0) goto L3d
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L44 java.io.FileNotFoundException -> L47
            java.lang.String r0 = d()     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L44 java.io.FileNotFoundException -> L47
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L44 java.io.FileNotFoundException -> L47
            com.huawei.updatesdk.a.a.c.d.a(r1)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L44 java.io.FileNotFoundException -> L47
        L3d:
            r5.close()     // Catch: java.io.IOException -> L83
            return
        L41:
            r0 = move-exception
            r6 = r5
            goto L8a
        L44:
            r2 = move-exception
            r6 = r5
            goto L4b
        L47:
            r2 = move-exception
            r6 = r5
            goto L66
        L4a:
            r2 = move-exception
        L4b:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L87
            java.lang.String r0 = "DOWNLOAD market package Exception error:"
            r1.append(r0)     // Catch: java.lang.Throwable -> L87
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Throwable -> L87
            r1.append(r0)     // Catch: java.lang.Throwable -> L87
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L87
            com.huawei.updatesdk.a.a.b.a.a.a.d(r3, r0)     // Catch: java.lang.Throwable -> L87
            if (r6 == 0) goto L86
            goto L7f
        L65:
            r2 = move-exception
        L66:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L87
            java.lang.String r0 = "DOWNLOAD market package FileNotFoundException error:"
            r1.append(r0)     // Catch: java.lang.Throwable -> L87
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Throwable -> L87
            r1.append(r0)     // Catch: java.lang.Throwable -> L87
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L87
            com.huawei.updatesdk.a.a.b.a.a.a.d(r3, r0)     // Catch: java.lang.Throwable -> L87
            if (r6 == 0) goto L86
        L7f:
            r6.close()     // Catch: java.io.IOException -> L83
            return
        L83:
            com.huawei.updatesdk.a.a.b.a.a.a.d(r3, r4)
        L86:
            return
        L87:
            r0 = move-exception
            if (r6 == 0) goto L91
        L8a:
            r6.close()     // Catch: java.io.IOException -> L8e
            throw r0
        L8e:
            com.huawei.updatesdk.a.a.b.a.a.a.d(r3, r4)
        L91:
            throw r0
        L92:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.updatesdk.a.b.b.b.a(com.huawei.updatesdk.a.b.b.a, java.lang.String):void");
    }

    private void a(InputStream inputStream, OutputStream outputStream) throws IOException {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e) {
                com.huawei.updatesdk.a.a.b.a.a.a.d("DownloadMarketTask", O.C("downloadUrlToStream(String urlString,OutputStream outputStream) ", e.toString()));
            }
        }
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e2) {
                com.huawei.updatesdk.a.a.b.a.a.a.d("DownloadMarketTask", O.C("downloadUrlToStream(String urlString,OutputStream outputStream) ", e2.toString()));
            }
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:113:0x0106
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:131)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:57)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:49)
        */
    private boolean a(com.huawei.updatesdk.a.b.b.a r19, java.io.OutputStream r20, java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.updatesdk.a.b.b.b.a(com.huawei.updatesdk.a.b.b.a, java.io.OutputStream, java.lang.String):boolean");
    }

    public static String d() {
        String strC = com.huawei.updatesdk.a.b.a.a.a().c();
        if (TextUtils.isEmpty(strC)) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strC);
        sb.append("/updatesdk");
        String strRelease = StringBuilderCache.release(sb);
        File file = new File(strRelease);
        return (file.exists() || file.mkdirs()) ? strRelease : "";
    }

    private void e() {
        HttpURLConnection httpURLConnection = this.a;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Void doInBackground(Void... voidArr) throws Throwable {
        com.huawei.updatesdk.service.d.a.b.a(this);
        a(this.c, d());
        return null;
    }

    public void a() {
        HttpURLConnection httpURLConnection = this.a;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
            this.b = true;
        }
        d.a(new File(d()));
    }

    public void b() {
        this.d = null;
    }

    @Override // android.os.AsyncTask
    public void onCancelled() {
        super.onCancelled();
        a();
    }
}

package com.vivo.push.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadAsyncTask;
import com.vivo.push.g.u;
import com.vivo.push.model.InsideNotificationItem;
import com.vivo.push.model.NotifyArriveCallbackByUser;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes43.dex */
public final class o extends PthreadAsyncTask<String, Void, List<Bitmap>> {
    public Context a;
    public InsideNotificationItem b;
    public long c;
    public boolean d;
    public int e;
    public NotifyArriveCallbackByUser f;
    public u.a g;

    @Override // android.os.AsyncTask
    public final /* synthetic */ void onPostExecute(Object obj) {
        List list = (List) obj;
        super.onPostExecute(list);
        t.c("ImageDownTask", "onPostExecute");
        com.vivo.push.t.c(new p(this, list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public List<Bitmap> doInBackground(String... strArr) throws Throwable {
        InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
        this.e = this.b.getNotifyDisplayStatus();
        InputStream inputStream = null;
        if (!this.d) {
            t.d("ImageDownTask", "bitmap is not display by forbid net");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 2; i++) {
            String str = strArr[i];
            t.d("ImageDownTask", "imgUrl=" + str + " i=" + i);
            if (!TextUtils.isEmpty(str)) {
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(str));
                    httpURLConnection.setConnectTimeout(30000);
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.connect();
                    int iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection);
                    t.c("ImageDownTask", "code=".concat(String.valueOf(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode)));
                    if (iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode == 200) {
                        inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection);
                        try {
                            try {
                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                            } catch (Throwable th) {
                                th = th;
                                inputStream = inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream;
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Exception unused) {
                                    }
                                }
                                throw th;
                            }
                        } catch (MalformedURLException unused2) {
                            t.a("ImageDownTask", "MalformedURLException");
                            if (inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream != null) {
                                try {
                                    inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.close();
                                } catch (Exception unused3) {
                                }
                            }
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = null;
                            arrayList.add(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream);
                        } catch (IOException unused4) {
                            t.a("ImageDownTask", "IOException");
                            if (inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream != null) {
                                inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.close();
                            }
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = null;
                            arrayList.add(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream);
                        }
                    } else {
                        inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = null;
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = null;
                    }
                    if (inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream != null) {
                        try {
                            inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.close();
                        } catch (Exception unused5) {
                        }
                    }
                } catch (MalformedURLException unused6) {
                    inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = null;
                } catch (IOException unused7) {
                    inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                }
                arrayList.add(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream);
            } else if (i == 0) {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public o(Context context, InsideNotificationItem insideNotificationItem, long j, boolean z, u.a aVar, NotifyArriveCallbackByUser notifyArriveCallbackByUser) {
        this.a = context;
        this.b = insideNotificationItem;
        this.c = j;
        this.d = z;
        this.g = aVar;
        this.f = notifyArriveCallbackByUser;
    }
}

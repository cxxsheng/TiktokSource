package com.ss.android.ugc.aweme.launcher.config.jsbridge2;

import X.C1519850pXo;
import X.C1520250pYS;
import X.C1520410pYi;
import X.InterfaceC1520470pYo;
import Y.ARunnableS163S0200000_31;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.web.jsbridge2.IBridgePermissionConfigurator;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipInputStream;

/* loaded from: classes26.dex */
public final class JsBridge2PermissionConfigurator implements IBridgePermissionConfigurator {

    /* loaded from: classes6.dex */
    public interface NetRequest {
        @POST
        Call<String> postBody(@Url String str, @Body TypedOutput typedOutput, @HeaderList List<Header> list);
    }

    public final String LIZIZ() {
        try {
            StringBuilder sb = new StringBuilder();
            ZipInputStream zipInputStream = new ZipInputStream(AppContextManager.INSTANCE.getApplicationContext().getAssets().open("jsb_whitelist.zip"));
            if (zipInputStream.getNextEntry() != null) {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = zipInputStream.read(bArr, 0, 1024);
                    if (i < 0) {
                        break;
                    }
                    sb.append(new String(bArr, 0, i));
                }
            }
            zipInputStream.close();
            return sb.toString();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lau1.con1.jsb2.jsb13", "pro12peconres1", "java/io/IOException", ProfileManager.VERSION);
            return null;
        }
    }

    public final void LIZ(String str, byte[] bArr, final C1520410pYi c1520410pYi) {
        try {
            NetRequest netRequest = (NetRequest) RetrofitUtils.createSsService(str, NetRequest.class);
            ArrayList arrayList = new ArrayList();
            arrayList.add(new Header("ContentType", "application/json"));
            final String strBody = netRequest.postBody(str, new TypedByteArray(null, bArr, new String[0]), arrayList).execute().body();
            c1520410pYi.LIZJ.LJFF.execute(new Runnable() { // from class: X.0pYc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1520250pYS.LJ(strBody, "from_network", c1520410pYi.LIZJ.LJ);
                    C1520410pYi c1520410pYi2 = c1520410pYi;
                    c1520410pYi2.LIZJ.LIZLLL(false, strBody, c1520410pYi2.LIZ);
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lau1.con1.jsb2.jsb13", "dopo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            C1519850pXo c1519850pXo = new C1519850pXo();
            c1519850pXo.LIZJ(c1520410pYi.LIZJ.LJ, "url");
            c1519850pXo.LIZJ(c1520410pYi.LIZIZ, "param");
            c1519850pXo.LIZJ(e.getClass().getSimpleName(), "exception_name");
            c1519850pXo.LIZJ(e.getMessage(), "exception_message");
            c1519850pXo.LIZ("label_fetch_on_failed", JsBridge2.LJIIIZ);
            C1520250pYS c1520250pYS = c1520410pYi.LIZJ;
            InterfaceC1520470pYo interfaceC1520470pYo = c1520410pYi.LIZ;
            if (!c1520250pYS.LJIIIIZZ.compareAndSet(false, true)) {
                c1520250pYS.LJFF.execute(new ARunnableS163S0200000_31(c1520250pYS, interfaceC1520470pYo, 1));
            }
        }
    }
}

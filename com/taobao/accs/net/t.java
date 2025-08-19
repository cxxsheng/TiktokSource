package com.taobao.accs.net;

import android.text.TextUtils;
import anet.channel.IAuth;
import anet.channel.RequestCb;
import com.coremedia.iso.boxes.AuthorBox;
import com.taobao.accs.net.k;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class t implements RequestCb {
    public final /* synthetic */ IAuth.AuthCallback a;
    public final /* synthetic */ k.a b;

    public t(k.a aVar, IAuth.AuthCallback authCallback) {
        this.b = aVar;
        this.a = authCallback;
    }

    @Override // anet.channel.RequestCb
    public void onFinish(int i, String str) {
        if (i < 0) {
            ALog.e(this.b.b, "auth onFinish", "statusCode", Integer.valueOf(i));
            this.a.onAuthFail(i, "onFinish auth fail");
        }
    }

    @Override // anet.channel.RequestCb
    public void onResponseCode(int i, Map<String, List<String>> map) {
        ALog.e(this.b.b, AuthorBox.TYPE, "httpStatusCode", Integer.valueOf(i));
        if (i == 200) {
            this.a.onAuthSuccess();
            if (this.b.c instanceof k) {
                ((k) this.b.c).l();
            }
        } else {
            this.a.onAuthFail(i, "auth fail");
        }
        Map<String, String> mapA = UtilityImpl.a(map);
        ALog.d(this.b.b, AuthorBox.TYPE, "header", mapA);
        String str = mapA.get("x-at");
        if (!TextUtils.isEmpty(str)) {
            this.b.c.k = str;
        }
    }
}

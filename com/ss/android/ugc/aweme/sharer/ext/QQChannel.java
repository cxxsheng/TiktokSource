package com.ss.android.ugc.aweme.sharer.ext;

import X.C0IFT;
import X.C0IG7;
import X.C20673115oE;
import X.C467610IFg;
import X.C467640IFj;
import X.C467660IFl;
import X.InterfaceC467770IFw;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public class QQChannel extends IntentChannel {
    @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
    public final int LIZLLL() {
        return R.drawable.__res_0x7f0830db;
    }

    @Override // com.ss.android.ugc.aweme.sharer.IntentChannel
    public final String LJIIIIZZ() {
        return "com.tencent.mobileqq";
    }

    @Override // X.InterfaceC1094210eTI
    public int LJIIJ() {
        return R.drawable.__res_0x7f083369;
    }

    @Override // X.InterfaceC1094210eTI
    public String key() {
        return "qq";
    }

    @Override // X.InterfaceC1094210eTI
    public final String label() {
        return "QQ好友";
    }

    @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
    public final String LJIIIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.__res_0x7f1172b8);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel
    public final boolean LIZ(C20673115oE content, Context context) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        Activity context2 = (Activity) context;
        if (!LJ(context2, content)) {
            return false;
        }
        String strLIZJ = content.LIZJ("thumb_url_for_share");
        ArrayList arrayList = new ArrayList();
        arrayList.add(strLIZJ);
        C467660IFl c467660IFl = new C467660IFl();
        String str = content.LIZJ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = content.LJ;
        if (str3 == null) {
            str3 = "";
        }
        C467640IFj c467640IFj = new C467640IFj(str, str3, content.LIZLLL, arrayList);
        Intrinsics.checkNotNullParameter(context2, "context");
        C0IG7 c0ig7LIZJ = c467660IFl.LIZ;
        if (c0ig7LIZJ == null) {
            c0ig7LIZJ = C0IG7.LIZJ(context2, "1105602870");
            C0IG7.LJI();
            Intrinsics.checkNotNull(c0ig7LIZJ);
        }
        Bundle bundle = new Bundle();
        bundle.putInt("req_type", 1);
        bundle.putString(MiPushMessage.KEY_TITLE, c467640IFj.LIZIZ);
        bundle.putString("summary", c467640IFj.LIZJ);
        bundle.putString("targetUrl", c467640IFj.LIZLLL);
        String str4 = (String) CollectionsKt___CollectionsKt.getOrNull(c467640IFj.LIZ, 0);
        if (str4 != null) {
            str2 = str4;
        }
        bundle.putString("imageUrl", str2);
        bundle.putInt("cflag", 2);
        if (c0ig7LIZJ != null) {
            InterfaceC467770IFw interfaceC467770IFw = new InterfaceC467770IFw() { // from class: X.0IFm
                @Override // X.InterfaceC467770IFw
                public final void LIZIZ(C467840IGd c467840IGd) {
                }

                @Override // X.InterfaceC467770IFw
                public final void onCancel() {
                }

                @Override // X.InterfaceC467770IFw
                public final void onComplete(Object obj) {
                }
            };
            C0IFT.LJFF("openSDK_LOG.Tencent", "shareToQQ()");
            C0IG7.LIZ("shareToQQ", new Object[0]);
            TextUtils.isEmpty(null);
            new C467610IFg(c0ig7LIZJ.LIZ.LIZIZ).LJII(context2, bundle, interfaceC467770IFw);
        }
        return true;
    }
}

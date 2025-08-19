package com.ss.android.ugc.aweme.sharer.ext;

import X.C20673115oE;
import X.C20673515oI;
import android.app.Activity;
import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXWebpageObject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS524S0200000_52;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class WechatMomentChannel extends IntentChannel {
    public Activity a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 575));

    @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
    public final int LIZLLL() {
        return R.drawable.__res_0x7f0830e0;
    }

    @Override // com.ss.android.ugc.aweme.sharer.IntentChannel
    public final String LJIIIIZZ() {
        return "com.tencent.mm";
    }

    @Override // X.InterfaceC1094210eTI
    public int LJIIJ() {
        return R.drawable.__res_0x7f08337c;
    }

    @Override // X.InterfaceC1094210eTI
    public String key() {
        return "weixin_moments";
    }

    @Override // X.InterfaceC1094210eTI
    public final String label() {
        return "朋友圈";
    }

    @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
    public final String LJIIIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.__res_0x7f11b8a4);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel
    public final boolean LIZ(C20673115oE content, Context context) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = (Activity) context;
        if (!LJ(context, content)) {
            return false;
        }
        WXWebpageObject wXWebpageObject = new WXWebpageObject();
        wXWebpageObject.webpageUrl = content.LIZLLL;
        WXMediaMessage wXMediaMessage = new WXMediaMessage(wXWebpageObject);
        wXMediaMessage.title = content.LIZJ;
        wXMediaMessage.description = content.LJ;
        C20673515oI.LIZ(content, context, new ALambdaS524S0200000_52(wXMediaMessage, this, 41));
        return true;
    }
}

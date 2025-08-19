package com.ss.android.ugc.aweme.fe.method.share;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.share.CommonCommandChannel;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes.dex */
public class JsbShareCommandChannel extends CommonCommandChannel {
    @Override // com.ss.android.ugc.aweme.share.CommonCommandChannel
    public final String LJIIIIZZ() {
        return "0";
    }

    @Override // com.ss.android.ugc.aweme.share.CommonCommandChannel
    public final String LJIILJJIL() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.share.CommonCommandChannel
    public final int LJIJ() {
        return 11;
    }

    @Override // com.ss.android.ugc.aweme.share.CommonCommandChannel
    public final String LJIIZILJ() throws UnsupportedEncodingException {
        List listAsList;
        String[] strArr;
        try {
            strArr = (String[]) SettingsManager.getInstance().getValue("im_h5_card_legal_schemes", String[].class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fe.met.sha.jsb29", "gh5carshlegwhili", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (strArr != null) {
            listAsList = ArraysKt___ArraysJvmKt.asList(strArr);
        } else {
            listAsList = null;
        }
        boolean z = false;
        if (listAsList != null) {
            Iterator it = listAsList.iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                if (StringsKt__StringsJVMKt.startsWith$default(null, (String) it.next(), false, 2, null)) {
                    z2 = true;
                }
            }
            z = z2;
        }
        if (z) {
            String strEncode = URLEncoder.encode((String) null, "UTF-8");
            Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
            return strEncode;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://webview/?url=");
        sb.append(URLEncoder.encode((String) null, "UTF-8"));
        return StringBuilderCache.release(sb);
    }
}

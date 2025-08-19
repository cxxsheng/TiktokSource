package com.ss.android.ugc.aweme.openplatform.utils;

import X.C0LEE;
import X.C443330HJw;
import X.C444150HNa;
import X.C535900KtF;
import X.C543830LEk;
import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.net.FileNameMap;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes5.dex */
public final class MediaContentHelper {
    public static final Lazy<MediaContentHelper> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(348));
    public final String LIZ = "MediaContentRequester";
    public final HashMap<String, C543830LEk> LIZIZ = new HashMap<>(50);

    public final boolean LIZIZ(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        String str = LIZ(context, uri).LIZ;
        if (str == null) {
            return false;
        }
        return StringsKt__StringsJVMKt.startsWith$default(str, "image/", false, 2, null);
    }

    public final boolean LIZJ(FragmentActivity context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        String str = LIZ(context, uri).LIZ;
        if (str == null) {
            return false;
        }
        return StringsKt__StringsJVMKt.startsWith$default(str, "video/", false, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C543830LEk LIZ(Context context, Uri uri) throws InterruptedException {
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (Intrinsics.areEqual(MiPushMessage.KEY_CONTENT, uri.getScheme())) {
            C543830LEk c543830LEk = new C543830LEk();
            c543830LEk.LIZ = context.getContentResolver().getType(uri);
            return c543830LEk;
        }
        String strHexDigest = Md5Utils.hexDigest(uri.toString());
        if (this.LIZIZ.get(strHexDigest) != null) {
            C543830LEk c543830LEk2 = this.LIZIZ.get(strHexDigest);
            Intrinsics.checkNotNull(c543830LEk2);
            return c543830LEk2;
        }
        String scheme = uri.getScheme();
        Integer numValueOf = null;
        if (scheme != null && StringsKt__StringsJVMKt.startsWith$default(scheme, "http", false, 2, null)) {
            try {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                C443330HJw.LIZIZ(uri, new C444150HNa(countDownLatch, objectRef, objectRef2));
                countDownLatch.await(C0LEE.LIZJ().getGetMimeContentTimeout(), TimeUnit.SECONDS);
                String str2 = (String) objectRef.element;
                if (str2 == null || str2.length() <= 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z || ((str = (String) objectRef2.element) != null && str.length() > 0)) {
                    C543830LEk c543830LEk3 = new C543830LEk();
                    c543830LEk3.LIZ = (String) objectRef.element;
                    String str3 = (String) objectRef2.element;
                    if (str3 != null) {
                        numValueOf = Integer.valueOf(Integer.parseInt(str3));
                    }
                    c543830LEk3.LIZIZ = numValueOf;
                    this.LIZIZ.put(strHexDigest, c543830LEk3);
                    EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                    eventJsonBuilderNewBuilder.addValuePair("url", uri.toString());
                    eventJsonBuilderNewBuilder.addValuePair("content_type", (String) objectRef.element);
                    eventJsonBuilderNewBuilder.addValuePair("content_length", (String) objectRef2.element);
                    TerminalMonitor.monitorStatusRate("openplatform_parse_http_mime", 1, eventJsonBuilderNewBuilder.build());
                    return c543830LEk3;
                }
                EventJsonBuilder eventJsonBuilderNewBuilder2 = EventJsonBuilder.newBuilder();
                eventJsonBuilderNewBuilder2.addValuePair("url", uri.toString());
                eventJsonBuilderNewBuilder2.addValuePair("content_type", (String) objectRef.element);
                eventJsonBuilderNewBuilder2.addValuePair("content_length", (String) objectRef2.element);
                TerminalMonitor.monitorStatusRate("openplatform_parse_http_mime", 0, eventJsonBuilderNewBuilder2.build());
                String str4 = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get content_type timeout, uri=");
                sb.append(uri);
                C535900KtF.LIZJ(str4, StringBuilderCache.release(sb), null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ut.med51", "gmimcon2", "java/lang/Exception", ProfileManager.VERSION);
                C535900KtF.LIZLLL(this.LIZ, e);
            }
        }
        FileNameMap fileNameMap = URLConnection.getFileNameMap();
        C543830LEk c543830LEk4 = new C543830LEk();
        c543830LEk4.LIZ = fileNameMap.getContentTypeFor(uri.toString());
        return c543830LEk4;
    }
}

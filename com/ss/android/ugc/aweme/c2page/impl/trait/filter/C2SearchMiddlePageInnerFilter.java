package com.ss.android.ugc.aweme.c2page.impl.trait.filter;

import X.C1292410jcy;
import X.C8185031o;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.CustomFreeRideFilter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes12.dex */
public final class C2SearchMiddlePageInnerFilter implements CustomFreeRideFilter {
    public final String LIZIZ = "search_middle_page_inner";

    public static C2SearchMiddlePageInnerFilter LIZIZ() {
        return new C2SearchMiddlePageInnerFilter();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.CustomFreeRideFilter
    public final String getKey() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.CustomFreeRideFilter
    public final boolean LIZ(C8185031o context) throws IOException {
        C1292410jcy c1292410jcy;
        TypedOutput typedOutputLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        MutableRequest mutableRequest = context.LIZ;
        if (mutableRequest == null || ((typedOutputLIZ = (c1292410jcy = mutableRequest.LIZLLL).LIZIZ) == null && (typedOutputLIZ = c1292410jcy.LIZ()) == null)) {
            return false;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            typedOutputLIZ.writeTo(byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
            String str = new String(byteArray, UTF_8);
            byteArrayOutputStream.close();
            String strMimeType = typedOutputLIZ.mimeType();
            Intrinsics.checkNotNullExpressionValue(strMimeType, "mimeType(...)");
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = strMimeType.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "application/x-www-form-urlencoded", false, 2, (Object) null)) {
                Iterator it = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"&"}, false, 0, 6, (Object) null).iterator();
                while (it.hasNext()) {
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) it.next(), new String[]{"="}, false, 0, 6, (Object) null);
                    if (listSplit$default.size() != 2) {
                        return false;
                    }
                    if (Intrinsics.areEqual(listSplit$default.get(0), "inner_offset") && Integer.parseInt((String) listSplit$default.get(1)) >= 0) {
                        return true;
                    }
                }
            }
            return false;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.trait.fi.C2SearchMiddlePageInnerFilter", "botstr", "java/io/IOException", ProfileManager.VERSION);
            return false;
        }
    }
}

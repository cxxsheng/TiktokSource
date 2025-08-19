package com.ss.android.ugc.aweme.fund.redpacket.schema;

import X.C0MRZ;
import X.C2184411AUi;
import X.C2185231AXm;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class OpenPreviewCoverRoute extends BaseActionbarRoute {
    public static final C2185231AXm Companion = new Object() { // from class: X.1AXm
    };
    public static long schemaInvokeTime;

    private final boolean isInvokeValidTiming() {
        boolean z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = schemaInvokeTime;
        if (j != 0 && jCurrentTimeMillis - j < 800) {
            z = false;
        } else {
            z = true;
        }
        schemaInvokeTime = jCurrentTimeMillis;
        return z;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        try {
            if (!isInvokeValidTiming()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("doAction repeat invoke, time:");
                sb.append(System.currentTimeMillis());
                C0MRZ.LIZIZ("OpenPreviewCoverRoute", StringBuilderCache.release(sb));
                return Boolean.FALSE;
            }
            String param = getParam("cover_id");
            String name = "";
            if (param == null) {
                param = "";
            }
            String param2 = getParam("image_addr");
            if (param2 == null) {
                param2 = "";
            }
            String param3 = getParam("video_addr");
            if (param3 == null) {
                param3 = "";
            }
            String param4 = getParam("effect_key");
            if (param4 == null) {
                param4 = "";
            }
            String param5 = getParam("cover_desc");
            if (param5 == null) {
                param5 = "";
            }
            String param6 = getParam("cover_sub_title");
            if (param6 == null) {
                param6 = "";
            }
            if (!(context instanceof FragmentActivity)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("doAction params invalid,context:");
                if (context != null) {
                    name = context.getClass().getName();
                }
                sb2.append(name);
                sb2.append(", time:");
                sb2.append(System.currentTimeMillis());
                C0MRZ.LIZIZ("OpenPreviewCoverRoute", StringBuilderCache.release(sb2));
                return Boolean.FALSE;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("doAction, url:");
            sb3.append(url);
            sb3.append(", time:");
            sb3.append(System.currentTimeMillis());
            C0MRZ.LIZJ("OpenPreviewCoverRoute", StringBuilderCache.release(sb3));
            C2184411AUi.LIZ(context, param, param2, param3, param4, param5, param6);
            return Boolean.TRUE;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fun.red.sc.ope96", "doact", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("doAction exception: ");
            sb4.append(th.getMessage());
            C0MRZ.LIZIZ("OpenPreviewCoverRoute", StringBuilderCache.release(sb4));
            return Boolean.FALSE;
        }
    }
}

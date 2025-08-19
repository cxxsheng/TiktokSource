package com.ss.android.ugc.aweme.fund.transfer.schema;

import X.C0MRZ;
import X.C2185241AXn;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.fund.transfer.service.ITransferService;
import com.ss.android.ugc.aweme.fund.transfer.service.TransferService;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes42.dex */
public final class SendTransferRoute extends BaseActionbarRoute {
    public static final C2185241AXn Companion = new Object() { // from class: X.1AXn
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
                C0MRZ.LIZIZ("SendTransferRoute", StringBuilderCache.release(sb));
                return Boolean.FALSE;
            }
            String param = getParam("conversation_id");
            String name = "";
            if (param == null) {
                param = "";
            }
            String param2 = getParam("tea_source");
            if (param2 == null) {
                param2 = "unknown";
            }
            if ((context instanceof FragmentActivity) && !StringsKt__StringsKt.isBlank(url) && !StringsKt__StringsKt.isBlank(param)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("doAction, url:");
                sb2.append(url);
                sb2.append(", time:");
                sb2.append(System.currentTimeMillis());
                C0MRZ.LIZJ("SendTransferRoute", StringBuilderCache.release(sb2));
                ITransferService iTransferServiceLIZ = TransferService.LIZ();
                if (iTransferServiceLIZ != null) {
                    iTransferServiceLIZ.LJII((FragmentActivity) context, param, false, param2);
                }
                return Boolean.TRUE;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("doAction params invalid,url:");
            sb3.append(url);
            sb3.append(", conversationId:");
            sb3.append(param);
            sb3.append(", context:");
            if (context != null) {
                name = context.getClass().getName();
            }
            sb3.append(name);
            sb3.append(", time:");
            sb3.append(System.currentTimeMillis());
            C0MRZ.LIZIZ("SendTransferRoute", StringBuilderCache.release(sb3));
            return Boolean.FALSE;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fun.tra.sc.sen32", "doact", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("doAction exception: ");
            sb4.append(th.getMessage());
            C0MRZ.LIZIZ("SendTransferRoute", StringBuilderCache.release(sb4));
            return Boolean.FALSE;
        }
    }
}

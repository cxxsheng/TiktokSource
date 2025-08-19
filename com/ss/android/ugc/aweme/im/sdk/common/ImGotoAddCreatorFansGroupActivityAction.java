package com.ss.android.ugc.aweme.im.sdk.common;

import X.C1836060xlp;
import X.C580930Mjg;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes31.dex */
public final class ImGotoAddCreatorFansGroupActivityAction implements IRouteAction {
    public static final C1836060xlp Companion = new Object() { // from class: X.0xlp
    };

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(final Context context, String str, Bundle bundle) {
        final String string;
        final String string2;
        final String string3 = null;
        if (bundle != null) {
            string = bundle.getString("enter_from");
            string2 = bundle.getString("schema_link");
            string3 = bundle.getString("fans_group_create_info");
        } else {
            string = null;
            string2 = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enter_from: ");
        sb.append(string);
        sb.append(", schema_link: ");
        sb.append(string2);
        sb.append(", create info: ");
        sb.append(string3);
        IMLog.i(StringBuilderCache.release(sb));
        if (string3 == null) {
            C580930Mjg.LIZIZ(new Runnable() { // from class: X.0UYH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1745020vOz.LJII(context, R.string.__res_0x7f1145f0, 0, 12);
                }
            });
        } else {
            ImTask.callInBackground("GsonKt_toJsonStringOrNull", new Callable() { // from class: X.0xlo
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    final Object objLIZIZ = C0K4F.LIZIZ(C1833130xh6.class, string3);
                    final Context context2 = context;
                    final String str2 = string;
                    final String str3 = string2;
                    C580930Mjg.LIZIZ(new Runnable() { // from class: X.0xh5
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String str4;
                            String str5;
                            int iIntValue;
                            C1833130xh6 c1833130xh6 = (C1833130xh6) objLIZIZ;
                            int iIntValue2 = 0;
                            if (context2 != null && c1833130xh6 != null && (str4 = str2) != null && str4.length() != 0 && (str5 = str3) != null && str5.length() != 0) {
                                Integer numLJ = c1833130xh6.LJ();
                                if (numLJ != null) {
                                    iIntValue = numLJ.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                Integer numLIZLLL = c1833130xh6.LIZLLL();
                                if (numLIZLLL != null) {
                                    iIntValue2 = numLIZLLL.intValue();
                                }
                                int i = iIntValue - iIntValue2;
                                String str6 = str2;
                                String str7 = str3;
                                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                                c1849320y7D.LJIL(i, "remain_count");
                                c1849320y7D.LJJIFFI("enter_from", str6);
                                c1849320y7D.LJJIFFI("schema_link", str7);
                                C1866710yZG.LJFF("create_fan_group", c1849320y7D.builder());
                                C1833110xh4.LIZJ(context2, c1833130xh6, str2, 4);
                                return;
                            }
                            C1745020vOz.LJII(context2, R.string.__res_0x7f1145f0, 0, 12);
                        }
                    });
                    return Unit.INSTANCE;
                }
            });
        }
        return Boolean.TRUE;
    }
}

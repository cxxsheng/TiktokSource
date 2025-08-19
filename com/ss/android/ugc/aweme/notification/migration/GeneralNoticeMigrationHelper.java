package com.ss.android.ugc.aweme.notification.migration;

import X.C14PG;
import X.C158S;
import X.C1857550yKU;
import X.C1862210yS0;
import android.text.TextUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes37.dex */
public final class GeneralNoticeMigrationHelper {
    public static final GeneralNoticeMigrationHelper LIZ = new GeneralNoticeMigrationHelper();
    public static String LIZIZ;
    public static int LIZJ;

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onTabChanged(C1862210yS0 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(event.LIZ, event.LIZIZ)) {
            PlatformAbility.LIZIZ.getAwemeMain().h1();
            if (TextUtils.equals("NOTIFICATION", event.LIZ)) {
                String str = LIZIZ;
                Intrinsics.checkNotNull(str);
                LIZ(LIZJ, str);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 618
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.notification.migration.GeneralNoticeMigrationHelper.LIZIZ(java.lang.String):void");
    }

    public final void LIZ(int i, String str) {
        if (!C14PG.LIZ(i)) {
            IMLog.i("delete notice migration session");
            IMInternalProxy.get().getNoticeService().LIZ(str);
            EventBusWrapper.unregister(this);
            if (i == -1006) {
                Keva keva = C14PG.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(C1857550yKU.LIZIZ());
                sb2.append("_server_exit_");
                sb.append(StringBuilderCache.release(sb2));
                sb.append(i);
                if (!keva.getBoolean(StringBuilderCache.release(sb), false)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(C1857550yKU.LIZIZ());
                    sb4.append("_server_exit_");
                    sb3.append(StringBuilderCache.release(sb4));
                    sb3.append(i);
                    keva.storeBoolean(StringBuilderCache.release(sb3), true);
                    C158S.b.dispatchActionByNoticeMigrationHide(8).subscribeOn(Schedulers.io()).subscribe();
                }
            }
        }
    }
}

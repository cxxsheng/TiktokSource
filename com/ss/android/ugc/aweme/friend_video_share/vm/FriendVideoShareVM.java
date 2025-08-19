package com.ss.android.ugc.aweme.friend_video_share.vm;

import X.C1140330ffg;
import X.C1140340ffh;
import X.C1140350ffi;
import X.C1140360ffj;
import X.C409680Fv9;
import X.C961460b1B;
import X.InterfaceC5649022a;
import Y.AConsumerS112S0100000_25;
import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.friend_video_share.app_log.FriendVideoShareAppLog;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.net.URLEncoder;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class FriendVideoShareVM extends QViewModel {
    public static final /* synthetic */ int d = 0;
    public final QLiveData<C1140340ffh> a = new QLiveData<>();
    public final QLiveData<C961460b1B> b = new QLiveData<>();
    public long c;

    public final void Yk1() {
        C1140350ffi.LIZIZ.getVisitData().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 86), 50), new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 87), 50));
    }

    public final void bl1() {
        C1140350ffi.LIZIZ.getVisitData().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 88), 50), new AConsumerS112S0100000_25((Function1) AFLambdaS353S0000000_1.get$arr$(293), 50));
    }

    public static void Zk1(Context context, String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        InterfaceC5649022a.LIZ.getClass();
        InterfaceC5649022a interfaceC5649022aLIZ = C1140360ffj.LIZ();
        if (interfaceC5649022aLIZ != null) {
            interfaceC5649022aLIZ.LIZ("friend_video_share", context, schema, null, null, null, null, null);
        }
    }

    public final void al1(Aweme aweme, FriendVideoShareAppLog.ShareButton enterFrom) {
        C1140330ffg c1140330ffg;
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.c < 1500) {
            ALog.w("FriendVideoShareVM", "openSharePanel time limit, currentTimeMs=" + jElapsedRealtime + ", lastOpenSharePanelTimeMs=" + this.c);
            return;
        }
        this.c = jElapsedRealtime;
        try {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity == null) {
                currentActivity = ActivityStack.getTopActivity();
            }
            C1140340ffh value = this.a.getValue();
            if (value != null && (c1140330ffg = value.LIZ) != null && (strLIZLLL = c1140330ffg.LIZLLL()) != null && strLIZLLL.length() != 0) {
                Zk1(currentActivity, strLIZLLL + "&aweme_info=" + URLEncoder.encode(C409680Fv9.LIZ(aweme).LIZ(), "UTF-8"));
            }
            FriendVideoShareAppLog.LIZ(enterFrom);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.friend_video_share.vm.FriendVideoShareVM", "openSharePanel", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("FriendVideoShareVM", "openSharePanel err=" + th);
        }
    }
}

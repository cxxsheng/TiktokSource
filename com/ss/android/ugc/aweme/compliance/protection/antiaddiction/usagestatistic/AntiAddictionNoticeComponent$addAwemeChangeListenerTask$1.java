package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic;

import X.C08X3;
import X.C2002107m4;
import X.InterfaceC2137908Ja;
import Y.AConsumerS92S0100000_4;
import android.app.Activity;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.DisplayReminderManager;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class AntiAddictionNoticeComponent$addAwemeChangeListenerTask$1 implements Runnable {
    public static final AntiAddictionNoticeComponent$addAwemeChangeListenerTask$1 a = new AntiAddictionNoticeComponent$addAwemeChangeListenerTask$1();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        ComponentActivity componentActivity;
        C08X3 c08x3 = new InterfaceC2137908Ja() { // from class: X.08X3
            @Override // X.InterfaceC2137908Ja
            public final void Uj(final Aweme aweme) {
                Task.callInBackground(CallableC1317260kH3.a);
                Task.callInBackground(new Callable() { // from class: X.0kH4
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("播放视频: ");
                        sb.append(aweme.getAid());
                        sb.append(", ");
                        sb.append(aweme.getDesc());
                        C1316930kGW.LJ(StringBuilderCache.release(sb));
                        Aweme aweme2 = aweme;
                        if (aweme2 != null && aweme2.isRelieve()) {
                            AntiAddictionNoticeComponent antiAddictionNoticeComponent = AntiAddictionNoticeComponent.a;
                            Aweme aweme3 = aweme;
                            antiAddictionNoticeComponent.getClass();
                            Intrinsics.checkNotNullParameter(aweme3, "aweme");
                            DisplayReminderManager displayReminderManager = AntiAddictionNoticeComponent.i;
                            displayReminderManager.getClass();
                            C1317230kH0 c1317230kH0 = (C1317230kH0) displayReminderManager.LJIIJ.getValue();
                            c1317230kH0.getClass();
                            if (aweme3.isRelieve() && !aweme3.isOnTimeVideo()) {
                                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                                TimeManager timeManager = TimeManager.INSTANCE;
                                timeManager.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                                long seconds = timeUnit.toSeconds(timeManager.getCurrentTime());
                                C1317600kHb c1317600kHb = c1317230kH0.LIZ;
                                String aid = aweme3.getAid();
                                String str = "";
                                if (aid == null) {
                                    aid = "";
                                }
                                c1317600kHb.getClass();
                                Keva keva = C1317600kHb.LJJJJJ;
                                keva.storeString(c1317600kHb.LJII, aid);
                                keva.storeLong(c1317230kH0.LIZ.LJIIIIZZ, seconds);
                                C1317600kHb c1317600kHb2 = c1317230kH0.LIZ;
                                String str2 = aweme3.addicInfo;
                                if (str2 != null) {
                                    str = str2;
                                }
                                c1317600kHb2.LJIILL(str);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("markDisplay Relive Aweme: id=");
                                sb2.append(aweme3.getAid());
                                sb2.append(", timestamp=");
                                sb2.append(seconds);
                                sb2.append(", passback=");
                                sb2.append(aweme3.addicInfo);
                                C1316930kGW.LJ(StringBuilderCache.release(sb2));
                            }
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        };
        Activity[] activityStack = ActivityStack.getActivityStack();
        Intrinsics.checkNotNull(activityStack);
        for (Activity activity : activityStack) {
            if ((activity instanceof FragmentActivity) && (componentActivity = (ComponentActivity) activity) != null) {
                C2002107m4.Yk1((FragmentActivity) activity, componentActivity, c08x3);
            }
        }
        AppMonitor.INSTANCE.getActivityCreatedOb().observeOn(AndroidSchedulers.mainThread()).forEach(new AConsumerS92S0100000_4((Function1) new ALambdaS888S0100000_4((InterfaceC2137908Ja) c08x3, 170), 11));
    }
}

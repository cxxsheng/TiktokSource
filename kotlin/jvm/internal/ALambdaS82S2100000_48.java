package kotlin.jvm.internal;

import X.C0D43;
import X.C1734970v8m;
import X.C1735050v8u;
import X.C1735060v8v;
import X.C1744080vNT;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImPushNotificationWidget;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImPushNotificationWidgetNB;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActiveActionHelper;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendOnlineColdLaunchNotificationWidget;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.ScenarioSayHelloWidget;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.nb.FriendOnlineColdLaunchNotificationWidgetNB;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes44.dex */
public class ALambdaS82S2100000_48 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS82S2100000_48 aLambdaS82S2100000_48) {
        Context context = ((FriendOnlineColdLaunchNotificationWidget) aLambdaS82S2100000_48.l2).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        FriendActiveActionHelper.Companion.LJ(context, aLambdaS82S2100000_48.s1, "notify_online_friends", aLambdaS82S2100000_48.s0, "click_online_push", "single", "online_friend", ((FriendOnlineColdLaunchNotificationWidget) aLambdaS82S2100000_48.l2).getRootBannerView());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS82S2100000_48 aLambdaS82S2100000_48) {
        Context context = ((ScenarioSayHelloWidget) aLambdaS82S2100000_48.l2).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        FriendActiveActionHelper.Companion.LJ(context, aLambdaS82S2100000_48.s1, "scene_greeting", aLambdaS82S2100000_48.s0, null, "single", "hello_interaction", ((ScenarioSayHelloWidget) aLambdaS82S2100000_48.l2).getRootBannerView());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS82S2100000_48 aLambdaS82S2100000_48) {
        Context context = ((FriendOnlineColdLaunchNotificationWidgetNB) aLambdaS82S2100000_48.l2).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        FriendActiveActionHelper.Companion.LJ(context, aLambdaS82S2100000_48.s1, "notify_online_friends", aLambdaS82S2100000_48.s0, "click_online_push", "single", "online_friend", ((FriendOnlineColdLaunchNotificationWidgetNB) aLambdaS82S2100000_48.l2).getRootBannerView());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS82S2100000_48 aLambdaS82S2100000_48) {
        Ensure.ensureNotReachHereWithLogType(aLambdaS82S2100000_48.s0, (Throwable) aLambdaS82S2100000_48.l2, aLambdaS82S2100000_48.s1);
        ECExceptionMonitor.INSTANCE.getClass();
        if (C0D43.LIZ() == 1) {
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ECExceptionMonitor");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(aLambdaS82S2100000_48.s1);
            sb.append(",Throwable message: ");
            sb.append((Throwable) aLambdaS82S2100000_48.l2);
            sb.append(".message");
            ILogger.DefaultImpls.e$default(eCLoggerTag, StringBuilderCache.release(sb), null, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS82S2100000_48 aLambdaS82S2100000_48) {
        LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
        C1735060v8v c1735060v8v = new C1735060v8v();
        c1735060v8v.LJFF(((ImPushNotificationWidget) aLambdaS82S2100000_48.l2).entryConf);
        c1735060v8v.LJIILIIL(aLambdaS82S2100000_48.s1);
        c1735060v8v.LJI(new C1734970v8m("click_inner_push", aLambdaS82S2100000_48.s0, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("push_type", ((ImPushNotificationWidget) aLambdaS82S2100000_48.l2).pushType)), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("push_type", ((ImPushNotificationWidget) aLambdaS82S2100000_48.l2).pushType)), null, false, false, null, null, Intrinsics.areEqual(((ImPushNotificationWidget) aLambdaS82S2100000_48.l2).pushType, "chat_background"), null, null, null, null, null, null, null, 0, null, null, 1048048));
        C1735050v8u c1735050v8uLIZ = c1735060v8v.LIZ();
        View view = ((ImPushNotificationWidget) aLambdaS82S2100000_48.l2).mRootView;
        if (view != null) {
            C1744080vNT.LJI(view, c1735050v8uLIZ, LinkScene.INNER_PUSH);
        }
        lightInteractionService.LIZJ(c1735050v8uLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS82S2100000_48 aLambdaS82S2100000_48) {
        LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
        C1735060v8v c1735060v8v = new C1735060v8v();
        c1735060v8v.LJFF(((ImPushNotificationWidgetNB) aLambdaS82S2100000_48.l2).e);
        c1735060v8v.LJIILIIL(aLambdaS82S2100000_48.s1);
        c1735060v8v.LJI(new C1734970v8m("click_inner_push", aLambdaS82S2100000_48.s0, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("push_type", ((ImPushNotificationWidgetNB) aLambdaS82S2100000_48.l2).h)), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("push_type", ((ImPushNotificationWidgetNB) aLambdaS82S2100000_48.l2).h)), null, false, false, null, null, Intrinsics.areEqual(((ImPushNotificationWidgetNB) aLambdaS82S2100000_48.l2).h, "chat_background"), null, null, null, null, null, null, null, 0, null, null, 1048048));
        C1735050v8u c1735050v8uLIZ = c1735060v8v.LIZ();
        ViewGroup rootBannerView = ((ImPushNotificationWidgetNB) aLambdaS82S2100000_48.l2).getRootBannerView();
        if (rootBannerView != null) {
            C1744080vNT.LJI(rootBannerView, c1735050v8uLIZ, LinkScene.INNER_PUSH);
        }
        lightInteractionService.LIZJ(c1735050v8uLIZ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S2100000_48(ScenarioSayHelloWidget scenarioSayHelloWidget, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = scenarioSayHelloWidget;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S2100000_48(ImPushNotificationWidget imPushNotificationWidget, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = imPushNotificationWidget;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S2100000_48(FriendOnlineColdLaunchNotificationWidgetNB friendOnlineColdLaunchNotificationWidgetNB, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = friendOnlineColdLaunchNotificationWidgetNB;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S2100000_48(String str, Throwable th, String str2, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = th;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S2100000_48(FriendOnlineColdLaunchNotificationWidget friendOnlineColdLaunchNotificationWidget, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = friendOnlineColdLaunchNotificationWidget;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S2100000_48(ImPushNotificationWidgetNB imPushNotificationWidgetNB, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = imPushNotificationWidgetNB;
        this.s1 = str;
        this.s0 = str2;
    }
}

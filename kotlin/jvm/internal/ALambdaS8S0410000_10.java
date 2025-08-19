package kotlin.jvm.internal;

import X.C0HDC;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.RemoteViews;
import androidx.core.content.ContextCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.push.PushBody;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.util.HarmonyUtils;
import com.ss.android.socialbase.appdownloader.util.RomUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.playlet.push.PlayletCustomPushIconEnable;
import com.ss.android.ugc.aweme.playlet.push.PlayletCustomPushUtil;
import com.ss.android.ugc.aweme.playlet.push.PlayletPushBroadcastReceiver;
import com.ss.android.ugc.aweme.playlet.push.PletletPushResponse;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes3.dex */
public class ALambdaS8S0410000_10 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S0410000_10 aLambdaS8S0410000_10, Object obj) throws Resources.NotFoundException {
        if (((Boolean) obj).booleanValue()) {
            C0HDC c0hdc = C0HDC.LIZIZ;
            Activity activity = (Activity) aLambdaS8S0410000_10.l0;
            c0hdc.getClass();
            C0HDC.LJFF(activity);
        } else {
            ((Function3) aLambdaS8S0410000_10.l3).invoke(Boolean.valueOf(aLambdaS8S0410000_10.z4), (String[]) aLambdaS8S0410000_10.l2, (String[]) aLambdaS8S0410000_10.l1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v23, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v7, types: [android.graphics.drawable.Drawable] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S0410000_10 aLambdaS8S0410000_10, Object obj) throws PackageManager.NameNotFoundException {
        boolean z;
        int i;
        Drawable drawable;
        BitmapDrawable bitmapDrawable;
        Bitmap bitmap = (Bitmap) obj;
        String applicationIcon = ProfileManager.VERSION;
        RemoteViews remoteViews = new RemoteViews(((Context) aLambdaS8S0410000_10.l1).getPackageName(), R.layout.__res_0x7f0d282e);
        Context context = (Context) aLambdaS8S0410000_10.l1;
        PletletPushResponse pletletPushResponse = (PletletPushResponse) aLambdaS8S0410000_10.l3;
        boolean z2 = aLambdaS8S0410000_10.z4;
        PushBody pushBody = (PushBody) aLambdaS8S0410000_10.l2;
        Function1 function1 = (Function1) aLambdaS8S0410000_10.l0;
        PlayletCustomPushUtil.LIZ.getClass();
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.pus.PlayletCustomPushUtil", "isHarmony4x", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (RomUtils.isHarmony()) {
            String harmonyVersion = HarmonyUtils.getHarmonyVersion();
            Intrinsics.checkNotNull(harmonyVersion);
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) harmonyVersion, new String[]{"."}, false, 0, 6, (Object) null);
            if (!listSplit$default.isEmpty()) {
                if (Integer.parseInt((String) listSplit$default.get(0)) >= 4) {
                    z = true;
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
                z = false;
            } else {
                z = false;
            }
        } else {
            Result.m1866constructorimpl(Unit.INSTANCE);
            z = false;
        }
        if (z && ((Boolean) PlayletCustomPushIconEnable.LIZ.getValue()).booleanValue()) {
            remoteViews.setViewVisibility(R.id.v4__res_0x7f0a90bb, 0);
            try {
                applicationIcon = context.getPackageManager().getApplicationIcon(context.getPackageName());
                drawable = applicationIcon;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.pus.PlayletCustomPushUtil$generateLayout$dis$1", "inv1", "java/lang/Exception", applicationIcon);
                drawable = ContextCompat.getDrawable(context, R.drawable.icon);
            }
            if ((drawable instanceof BitmapDrawable) && (bitmapDrawable = (BitmapDrawable) drawable) != null) {
                remoteViews.setImageViewBitmap(R.id.icon, bitmapDrawable.getBitmap());
            }
            remoteViews.setTextViewText(R.id.title, AppContextManager.INSTANCE.getStringAppName());
        } else {
            remoteViews.setViewVisibility(R.id.v4__res_0x7f0a90bb, 8);
        }
        boolean zSystemNightMode = TiktokSkinHelper.systemNightMode();
        remoteViews.setTextViewText(R.id.tpg, pletletPushResponse.getPushTitle());
        remoteViews.setTextViewText(R.id.tnv, pletletPushResponse.getPushSubTitle());
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = 8;
        }
        remoteViews.setViewVisibility(R.id.d3u, ((Number) callScope.getCallResult().value).intValue());
        remoteViews.setTextViewText(R.id.cva, pletletPushResponse.getButtonTitle());
        if (zSystemNightMode) {
            i = R.drawable.__res_0x7f084c33;
        } else {
            i = R.drawable.__res_0x7f084c32;
        }
        remoteViews.setImageViewResource(R.id.cy4, i);
        remoteViews.setImageViewBitmap(R.id.tnu, bitmap);
        PlayletCustomPushUtil.LIZ.getClass();
        remoteViews.setOnClickPendingIntent(R.id.toz, PlayletCustomPushUtil.LIZJ(context, pletletPushResponse, z2, "playlet_cell", 1, pushBody));
        remoteViews.setOnClickPendingIntent(R.id.cva, PlayletCustomPushUtil.LIZJ(context, pletletPushResponse, z2, "btn", 2, pushBody));
        Intent intent = new Intent(context, (Class<?>) PlayletPushBroadcastReceiver.class);
        intent.setAction("playlet_push_notification_cancelled");
        intent.putExtra("playlet_push_notify_id", 74632);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 3, intent, 201326592);
        Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
        remoteViews.setOnClickPendingIntent(R.id.cy4, broadcast);
        function1.invoke(remoteViews);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS8S0410000_10(Context context, Context context2, PletletPushResponse pletletPushResponse, boolean z, PushBody pushBody, Function1<? super RemoteViews, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = context;
        this.l3 = context2;
        this.z4 = pletletPushResponse;
        this.l2 = z;
        this.l0 = pushBody;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS8S0410000_10(Activity activity, Activity activity2, Function3<? super Boolean, ? super String[], ? super String[], Unit> function3, boolean z, String[] strArr, String[] strArr2) {
        super(1);
        this.$t = strArr2;
        this.l0 = activity;
        this.l3 = activity2;
        this.z4 = function3;
        this.l2 = z;
        this.l1 = strArr;
    }
}

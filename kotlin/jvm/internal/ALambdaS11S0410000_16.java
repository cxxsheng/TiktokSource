package kotlin.jvm.internal;

import X.C0GW1;
import X.C0RB9;
import X.C0RBD;
import X.C0RSJ;
import X.C685860QoX;
import X.C697550RHq;
import X.C698620RLt;
import X.C703670RcA;
import android.app.Activity;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.ecommerce.ECommerceRecordActivity;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.services.external.IScanExtService;
import com.ss.android.ugc.aweme.services.external.ScanHistory;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper;
import com.ss.android.ugc.aweme.shortvideo.shootmode.LiveBottomTabMob;
import com.ss.android.ugc.aweme.shortvideo.shootmode.live.LiveShootModeComponent;
import com.ss.android.ugc.aweme.xemoji.record.XmojiFaceRecordActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS11S0410000_16 extends Lambda implements Function1 {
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
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS11S0410000_16 aLambdaS11S0410000_16, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ShortVideoContext shortVideoContext = (ShortVideoContext) aLambdaS11S0410000_16.l3;
            C685860QoX.LIZ(shortVideoContext, aLambdaS11S0410000_16.z4, new LiveBottomTabMob((ObjectContainer) aLambdaS11S0410000_16.l0, shortVideoContext), new ALambdaS541S0200000_16((ObjectContainer) aLambdaS11S0410000_16.l2, (LiveShootModeComponent) aLambdaS11S0410000_16.l1, 70));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS11S0410000_16 aLambdaS11S0410000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ShortVideoContext shortVideoContext = ((ECommerceRecordActivity) aLambdaS11S0410000_16.l2).j;
        ShortVideoContext shortVideoContext2 = null;
        if (shortVideoContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
            shortVideoContext = null;
        }
        CameraComponentModel cameraComponentModel = shortVideoContext.b;
        C0RB9 c0rb9 = (C0RB9) aLambdaS11S0410000_16.l1;
        ShortVideoContext shortVideoContext3 = ((ECommerceRecordActivity) aLambdaS11S0410000_16.l2).j;
        if (shortVideoContext3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
        } else {
            shortVideoContext2 = shortVideoContext3;
        }
        C703670RcA c703670RcA = new C703670RcA(it, cameraComponentModel, c0rb9, shortVideoContext2.F, aLambdaS11S0410000_16.z4, true, false, new C0RSJ((C0RB9) aLambdaS11S0410000_16.l1), false, false, AFLambdaS314S0000000_16.get$arr$(168));
        c703670RcA.T1 = true;
        c703670RcA.V1 = true;
        c703670RcA.b2 = true;
        ((AlsComponentBuilder) aLambdaS11S0410000_16.l3).getClass();
        c703670RcA.afterInit$als_release(jUptimeMillis);
        return c703670RcA;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS11S0410000_16 aLambdaS11S0410000_16, Object obj) {
        ISearchService execute = (ISearchService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        C697550RHq.LIZ.e("Scan-Route", "load search success");
        ScanMobHelper.LJIIJ(((IScanExtService.MobBuilder) aLambdaS11S0410000_16.l2).getEnterFrom(), ((IScanExtService.MobBuilder) aLambdaS11S0410000_16.l2).getScanType(), ((IScanExtService.MobBuilder) aLambdaS11S0410000_16.l2).getScanId(), ((IScanExtService.MobBuilder) aLambdaS11S0410000_16.l2).getSpecies(), ((IScanExtService.MobBuilder) aLambdaS11S0410000_16.l2).getLabel());
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute((Activity) aLambdaS11S0410000_16.l0, "aweme://search/visual?");
        IScanExtService.Builder builder = (IScanExtService.Builder) aLambdaS11S0410000_16.l1;
        Intrinsics.checkNotNull(smartRouteBuildRoute);
        C698620RLt.LIZ(builder, smartRouteBuildRoute);
        ScanHistory scanHistory = (ScanHistory) aLambdaS11S0410000_16.l3;
        Intrinsics.checkNotNull(scanHistory, "null cannot be cast to non-null type android.os.Parcelable");
        smartRouteBuildRoute.withParam("scan_data", scanHistory);
        smartRouteBuildRoute.withParam("is_shoot", aLambdaS11S0410000_16.z4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult((Activity) aLambdaS11S0410000_16.l0, smartRouteBuildRoute.buildIntent(), 10001);
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS11S0410000_16 aLambdaS11S0410000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ShortVideoContext shortVideoContext = ((XmojiFaceRecordActivity) aLambdaS11S0410000_16.l2).k;
        ShortVideoContext shortVideoContext2 = null;
        if (shortVideoContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
            shortVideoContext = null;
        }
        CameraComponentModel cameraComponentModel = shortVideoContext.b;
        C0RBD c0rbd = (C0RBD) aLambdaS11S0410000_16.l1;
        ShortVideoContext shortVideoContext3 = ((XmojiFaceRecordActivity) aLambdaS11S0410000_16.l2).k;
        if (shortVideoContext3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
        } else {
            shortVideoContext2 = shortVideoContext3;
        }
        C703670RcA c703670RcA = new C703670RcA(it, cameraComponentModel, c0rbd, shortVideoContext2.F, aLambdaS11S0410000_16.z4, true, false, new C0RSJ((C0RBD) aLambdaS11S0410000_16.l1), false, false, AFLambdaS314S0000000_16.get$arr$(813));
        ((AlsComponentBuilder) aLambdaS11S0410000_16.l3).getClass();
        c703670RcA.afterInit$als_release(jUptimeMillis);
        return c703670RcA;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S0410000_16(ShortVideoContext shortVideoContext, boolean z, ObjectContainer objectContainer, ObjectContainer objectContainer2, LiveShootModeComponent liveShootModeComponent, int i) {
        super(1);
        this.$t = i;
        this.l3 = shortVideoContext;
        this.z4 = z;
        this.l0 = objectContainer;
        this.l2 = objectContainer2;
        this.l1 = liveShootModeComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S0410000_16(IScanExtService.MobBuilder mobBuilder, Activity activity, IScanExtService.Builder builder, ScanHistory scanHistory, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l2 = mobBuilder;
        this.l0 = activity;
        this.l1 = builder;
        this.l3 = scanHistory;
        this.z4 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S0410000_16(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, ECommerceRecordActivity eCommerceRecordActivity, C0RB9 c0rb9, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l2 = eCommerceRecordActivity;
        this.l1 = c0rb9;
        this.z4 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S0410000_16(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, XmojiFaceRecordActivity xmojiFaceRecordActivity, C0RBD c0rbd, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l2 = xmojiFaceRecordActivity;
        this.l1 = c0rbd;
        this.z4 = z;
    }
}

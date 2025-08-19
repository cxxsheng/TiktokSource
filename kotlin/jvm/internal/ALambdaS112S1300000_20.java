package kotlin.jvm.internal;

import X.C0WR6;
import X.C537390Kve;
import X.C829980WaP;
import X.C829990WaQ;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import bolts.Task;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.base.monitor.MonitorCenter;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.fp.compat.ConsumerC;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.bullet.initialize.DefaultAnnieXActionService;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;

/* loaded from: classes14.dex */
public class ALambdaS112S1300000_20 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS112S1300000_20 aLambdaS112S1300000_20, Object obj, Object obj2) {
        View view = (View) obj;
        final DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        AnnieX.INSTANCE.getClass();
        MonitorCenter.LIZJ.onEvent(((C0WR6) aLambdaS112S1300000_20.l1).LIZ, MapsKt__MapsKt.mapOf(TuplesKt.to("event_type", "event_type_click"), TuplesKt.to("event_source", "event_source_press_picture_panel"), TuplesKt.to("button_name", "search")), null);
        final String str = aLambdaS112S1300000_20.s0;
        final DefaultAnnieXActionService defaultAnnieXActionService = (DefaultAnnieXActionService) aLambdaS112S1300000_20.l3;
        final Context context = (Context) aLambdaS112S1300000_20.l2;
        final C0WR6 c0wr6 = (C0WR6) aLambdaS112S1300000_20.l1;
        Task.callInBackground(new Callable() { // from class: X.0WQt
            @Override // java.util.concurrent.Callable
            public final Object call() {
                UrlModel urlModel = new UrlModel();
                urlModel.setUrlList(CollectionsKt__CollectionsKt.arrayListOf(str));
                final DialogFragment dialogFragment = dialog;
                final DefaultAnnieXActionService defaultAnnieXActionService2 = defaultAnnieXActionService;
                final Context context2 = context;
                final C0WR6 c0wr62 = c0wr6;
                FrescoHelper.loadBitmapSynchronized(urlModel, -1, -1, new ConsumerC() { // from class: X.0WQu
                    @Override // com.ss.android.ugc.aweme.base.fp.compat.ConsumerC
                    public final void accept(Object obj3) {
                        int width;
                        final Bitmap bitmap = (Bitmap) obj3;
                        BulletLogger bulletLogger = BulletLogger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("load bitmap success, start identify, width: ");
                        int height = -1;
                        if (bitmap != null) {
                            width = bitmap.getWidth();
                        } else {
                            width = -1;
                        }
                        sb.append(width);
                        sb.append(", height: ");
                        if (bitmap != null) {
                            height = bitmap.getHeight();
                        }
                        sb.append(height);
                        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "");
                        final DialogFragment dialogFragment2 = dialogFragment;
                        final DefaultAnnieXActionService defaultAnnieXActionService3 = defaultAnnieXActionService2;
                        final Context context3 = context2;
                        final C0WR6 c0wr63 = c0wr62;
                        Task.call(new Callable() { // from class: X.0nDd
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                dialogFragment2.dismiss();
                                if (bitmap != null) {
                                    DefaultAnnieXActionService defaultAnnieXActionService4 = defaultAnnieXActionService3;
                                    Context context4 = context3;
                                    C1430440nDb c1430440nDb = new C1430440nDb();
                                    Bitmap bitmap2 = bitmap;
                                    C1430450nDc c1430450nDc = c1430440nDb.LIZ;
                                    c1430450nDc.LIZIZ = bitmap2;
                                    c1430450nDc.LIZJ = c0wr63.LIZJ;
                                    c1430450nDc.LIZLLL = "longpress_h5";
                                    defaultAnnieXActionService4.LJJLL(context4, c1430450nDc);
                                }
                                return Unit.INSTANCE;
                            }
                        }, Task.UI_THREAD_EXECUTOR);
                    }
                });
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS112S1300000_20 aLambdaS112S1300000_20, Object obj, Object obj2) {
        View view = (View) obj;
        final DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        AnnieX.INSTANCE.getClass();
        MonitorCenter.LIZJ.onEvent(((C0WR6) aLambdaS112S1300000_20.l1).LIZ, MapsKt__MapsKt.mapOf(TuplesKt.to("event_type", "event_type_click"), TuplesKt.to("event_source", "event_source_press_picture_panel"), TuplesKt.to("button_name", "save")), null);
        final DefaultAnnieXActionService defaultAnnieXActionService = (DefaultAnnieXActionService) aLambdaS112S1300000_20.l3;
        final Context context = (Context) aLambdaS112S1300000_20.l2;
        C829990WaQ c829990WaQ = new C829990WaQ(aLambdaS112S1300000_20.s0);
        final Context context2 = (Context) aLambdaS112S1300000_20.l2;
        C537390Kve c537390Kve = new C537390Kve() { // from class: X.0Kvf
            @Override // X.C537390Kve
            public final void LIZ() {
                dialog.dismiss();
            }

            @Override // X.C537390Kve
            public final void LIZIZ() {
                dialog.dismiss();
                DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                Context context3 = context2;
                DuxToastV2.makeShowSystemToast$default(duxToastV2, context3, context3.getString(R.string.__res_0x7f11b881), null, null, 0, true, null, false, 204, null);
            }
        };
        final C829980WaP c829980WaP = c829990WaQ.LIZ;
        c829980WaP.LIZIZ = c537390Kve;
        defaultAnnieXActionService.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT >= 29 || EzPermission.isGranted(context, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            DefaultAnnieXActionService.LJJZ(context, c829980WaP);
        } else {
            Activity activity = ViewUtils.getActivity(context);
            Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
            EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity, TokenCert.Companion.with("bpea-crossplatform_long_press_save_image_requset_storage"));
            ezPermissionRequestBuilderWith.permissions("android.permission.WRITE_EXTERNAL_STORAGE");
            ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0WaO
                @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                public final void onResult(boolean z, List<String> list, List<String> list2) {
                    if (z) {
                        DefaultAnnieXActionService defaultAnnieXActionService2 = defaultAnnieXActionService;
                        Context context3 = context;
                        InterfaceC830000WaR interfaceC830000WaR = c829980WaP;
                        defaultAnnieXActionService2.getClass();
                        DefaultAnnieXActionService.LJJZ(context3, interfaceC830000WaR);
                        return;
                    }
                    DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                    Context context4 = context;
                    DuxToastV2.makeShowSystemToast$default(duxToastV2, context4, context4.getString(R.string.__res_0x7f11b880), null, null, 0, true, null, false, 204, null);
                    C537390Kve listener = c829980WaP.getListener();
                    if (listener == null) {
                        return;
                    }
                    new Throwable("no write external storage permission");
                    listener.LIZ();
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS112S1300000_20(C0WR6 c0wr6, DefaultAnnieXActionService defaultAnnieXActionService, Context context, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = c0wr6;
        this.l3 = defaultAnnieXActionService;
        this.l2 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS112S1300000_20(C0WR6 c0wr6, String str, DefaultAnnieXActionService defaultAnnieXActionService, Context context, int i) {
        super(2);
        this.$t = i;
        this.l1 = c0wr6;
        this.s0 = str;
        this.l3 = defaultAnnieXActionService;
        this.l2 = context;
    }
}

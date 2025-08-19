package kotlin.jvm.internal;

import X.InterfaceC473960IbX;
import X.InterfaceC480990Ims;
import android.app.Activity;
import android.app.ActivityOptions;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.CompoundButton;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.app.MetaSource;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayCardService;
import com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.minigame.merge.miniapp.prefetch.PreTTRequestManager;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.container.TranslucentHelper;
import com.tt.miniapp.debug.DebugSettingHelper;
import com.tt.miniapp.permission.subpage.LifeServicePermissionSettingActivity;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes4.dex */
public class ALambdaS78S0210000_11 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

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
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS78S0210000_11 aLambdaS78S0210000_11) {
        InterfaceC480990Ims interfaceC480990Ims = (InterfaceC480990Ims) aLambdaS78S0210000_11.l1;
        if (interfaceC480990Ims instanceof InterfaceC473960IbX) {
            Intrinsics.checkNotNull(interfaceC480990Ims, "null cannot be cast to non-null type com.minigame.merge.miniapphost.game.IGameSnapshotProvider");
            ((Function1) aLambdaS78S0210000_11.l0).invoke(((InterfaceC473960IbX) interfaceC480990Ims).getSnapshot(aLambdaS78S0210000_11.z2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS78S0210000_11 aLambdaS78S0210000_11) {
        ((DebugSettingHelper.RequestMultiLatestVersionCallback) aLambdaS78S0210000_11.l0).onFailed();
        if (aLambdaS78S0210000_11.z2) {
            DebugSettingHelper.showResult((Context) aLambdaS78S0210000_11.l1, 0, DebugSettingHelper.ErrorReason.ERROR);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS78S0210000_11 aLambdaS78S0210000_11) {
        ((DebugSettingHelper.RequestMultiLatestVersionCallback) aLambdaS78S0210000_11.l0).onFailed();
        if (aLambdaS78S0210000_11.z2) {
            DebugSettingHelper.showResult((Context) aLambdaS78S0210000_11.l1, 0, DebugSettingHelper.ErrorReason.ERROR);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS78S0210000_11 aLambdaS78S0210000_11) {
        if (aLambdaS78S0210000_11.z2) {
            DebugSettingHelper.showResult((Context) aLambdaS78S0210000_11.l0, 0, DebugSettingHelper.ErrorReason.NONE);
        }
        ((Runnable) aLambdaS78S0210000_11.l1).run();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS78S0210000_11 aLambdaS78S0210000_11) {
        if (aLambdaS78S0210000_11.z2) {
            DebugSettingHelper.showResult((Context) aLambdaS78S0210000_11.l0, 0, DebugSettingHelper.ErrorReason.ERROR);
        }
        ((Runnable) aLambdaS78S0210000_11.l1).run();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS78S0210000_11 aLambdaS78S0210000_11) {
        if (aLambdaS78S0210000_11.z2) {
            DebugSettingHelper.showResult((Context) aLambdaS78S0210000_11.l0, 0, DebugSettingHelper.ErrorReason.ERROR);
        }
        ((Runnable) aLambdaS78S0210000_11.l1).run();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS78S0210000_11 aLambdaS78S0210000_11) {
        if (((FeedDirectPlayCardService) aLambdaS78S0210000_11.l1).getGameActivityProxy() instanceof InterfaceC473960IbX) {
            MiniGameActivityProxyHelper gameActivityProxy = ((FeedDirectPlayCardService) aLambdaS78S0210000_11.l1).getGameActivityProxy();
            Intrinsics.checkNotNull(gameActivityProxy, "null cannot be cast to non-null type com.minigame.merge.miniapphost.game.IGameSnapshotProvider");
            ((Function1) aLambdaS78S0210000_11.l0).invoke(gameActivityProxy.getSnapshot(aLambdaS78S0210000_11.z2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS78S0210000_11 aLambdaS78S0210000_11) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener((CompoundButton) aLambdaS78S0210000_11.l0, null);
        ((CompoundButton) aLambdaS78S0210000_11.l0).setChecked(!aLambdaS78S0210000_11.z2);
        BdpHostBaseUIService bdpHostBaseUIService = (BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class);
        LifeServicePermissionSettingActivity lifeServicePermissionSettingActivity = (LifeServicePermissionSettingActivity) aLambdaS78S0210000_11.l1;
        bdpHostBaseUIService.showToast(lifeServicePermissionSettingActivity, lifeServicePermissionSettingActivity.getString(R.string.__res_0x7f115af1), null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener((CompoundButton) aLambdaS78S0210000_11.l0, (LifeServicePermissionSettingActivity) aLambdaS78S0210000_11.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS78S0210000_11 aLambdaS78S0210000_11) {
        String startPage;
        ((MiniAppFileDao) aLambdaS78S0210000_11.l0).updateLastStartupTime(System.currentTimeMillis());
        if (aLambdaS78S0210000_11.z2 && Intrinsics.areEqual(((MiniAppFileDao) aLambdaS78S0210000_11.l0).metaInfo.source, MetaSource.Net.INSTANCE)) {
            ((PkgSources) aLambdaS78S0210000_11.l1).getSCPkgService().reportMetaTimeline(((MiniAppFileDao) aLambdaS78S0210000_11.l0).metaInfo);
        }
        ((GameTimeline) ((PkgSources) aLambdaS78S0210000_11.l1).getAppContext().getService(GameTimeline.class)).metaLoadEnd(((MiniAppFileDao) aLambdaS78S0210000_11.l0).metaInfo);
        SchemaInfo schemeInfo = ((PkgSources) aLambdaS78S0210000_11.l1).getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo == null || (startPage = schemeInfo.getStartPage()) == null) {
            startPage = "";
        }
        if (!aLambdaS78S0210000_11.z2) {
            if (!((PkgSources) aLambdaS78S0210000_11.l1).getAppContext().getAppInfo().isCloudNormalGame()) {
                ((GameTimeline) ((PkgSources) aLambdaS78S0210000_11.l1).getAppContext().getService(GameTimeline.class)).codePkgLoadEvent((MiniAppFileDao) aLambdaS78S0210000_11.l0, startPage);
            }
            ((PkgSources) aLambdaS78S0210000_11.l1).reportAppConfigEvent();
            PreTTRequestManager preTTRequestManager = PreTTRequestManager.LIZ;
            String str = ((MiniAppFileDao) aLambdaS78S0210000_11.l0).metaInfo.appId;
            preTTRequestManager.getClass();
            if (PreTTRequestManager.LIZIZ(str)) {
                MiniAppPkgInfo[] pkgInfoDependByPageUrl = ((MiniAppFileDao) aLambdaS78S0210000_11.l0).getPkgInfoDependByPageUrl(startPage);
                if (pkgInfoDependByPageUrl.length != 0) {
                    PreTTRequestManager.LIZLLL(((PkgSources) aLambdaS78S0210000_11.l1).getAppContext(), ((MiniAppFileDao) aLambdaS78S0210000_11.l0).getPkgReaderAndCached(pkgInfoDependByPageUrl[0]), true);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS78S0210000_11 aLambdaS78S0210000_11) {
        try {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(TranslucentHelper.INSTANCE.getActivityMethodByReflect("getActivityOptions", new Class[0]), (Activity) aLambdaS78S0210000_11.l0, new Object[0]);
            Class<?>[] declaredClasses = Activity.class.getDeclaredClasses();
            Intrinsics.checkNotNullExpressionValue(declaredClasses, "Activity::class.java.declaredClasses");
            Class<?> cls = null;
            for (Class<?> cls2 : declaredClasses) {
                String simpleName = cls2.getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "clazz.simpleName");
                if (StringsKt__StringsKt.contains$default((CharSequence) simpleName, (CharSequence) "TranslucentConversionListener", false, 2, (Object) null)) {
                    cls = cls2;
                }
            }
            final Activity activity = (Activity) aLambdaS78S0210000_11.l0;
            final boolean z = aLambdaS78S0210000_11.z2;
            final TranslucentHelper.TranslucentListener translucentListener = (TranslucentHelper.TranslucentListener) aLambdaS78S0210000_11.l1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(TranslucentHelper.INSTANCE.getActivityMethodByReflect("convertToTranslucent", cls, ActivityOptions.class), (Activity) aLambdaS78S0210000_11.l0, new Object[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(Activity.class.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: com.tt.miniapp.container.TranslucentHelper$convertActivityToTranslucent$1$translucentConversionListener$1
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method, Object[] objArr) {
                    try {
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        Object obj2 = objArr[0];
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("translucentConversionListener callback, result=");
                        sb.append(zBooleanValue);
                        sb.append(", activity=");
                        sb.append(activity);
                        sb.append(", cost=");
                        TranslucentHelper translucentHelper = TranslucentHelper.INSTANCE;
                        sb.append(translucentHelper.duration(jCurrentTimeMillis2, jCurrentTimeMillis));
                        sb.append("ms, isHostStack=");
                        sb.append(z);
                        BdpLogger.i("TranslucentHelper", StringBuilderCache.release(sb));
                        if (z) {
                            translucentListener.onConvertToTranslucent(zBooleanValue, translucentHelper.duration(jCurrentTimeMillis2, jCurrentTimeMillis));
                        } else {
                            translucentListener.onConvertToTranslucent(true, translucentHelper.duration(jCurrentTimeMillis2, jCurrentTimeMillis));
                        }
                        return null;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.con.TranslucentHelper$convertActivityToTranslucent$1$translucentConversionListener$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("TranslucentHelper", "invoke catch exception");
                        TranslucentHelper.TranslucentListener.DefaultImpls.onConvertToTranslucent$default(translucentListener, false, 0L, 2, null);
                        return null;
                    }
                }
            }), objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke});
            BdpLogger.i("TranslucentHelper", "convertToTranslucent execute end");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.con.TranslucentHelper$convertActivityToTranslucent$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("TranslucentHelper", "convertToTranslucent catch throwable", th);
            TranslucentHelper.TranslucentListener.DefaultImpls.onConvertToTranslucent$default((TranslucentHelper.TranslucentListener) aLambdaS78S0210000_11.l1, false, 0L, 2, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS78S0210000_11(InterfaceC480990Ims interfaceC480990Ims, InterfaceC480990Ims interfaceC480990Ims2, boolean z, Function1<? super Bitmap, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = interfaceC480990Ims;
        this.z2 = interfaceC480990Ims2;
        this.l0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS78S0210000_11(FeedDirectPlayCardService feedDirectPlayCardService, FeedDirectPlayCardService feedDirectPlayCardService2, boolean z, Function1<? super Bitmap, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = feedDirectPlayCardService;
        this.z2 = feedDirectPlayCardService2;
        this.l0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS78S0210000_11(CompoundButton compoundButton, boolean z, LifeServicePermissionSettingActivity lifeServicePermissionSettingActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = compoundButton;
        this.z2 = z;
        this.l1 = lifeServicePermissionSettingActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS78S0210000_11(MiniAppFileDao miniAppFileDao, boolean z, PkgSources pkgSources, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniAppFileDao;
        this.z2 = z;
        this.l1 = pkgSources;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS78S0210000_11(DebugSettingHelper.RequestMultiLatestVersionCallback requestMultiLatestVersionCallback, boolean z, Context context, int i) {
        super(0);
        this.$t = i;
        this.l0 = requestMultiLatestVersionCallback;
        this.z2 = z;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS78S0210000_11(Activity activity, TranslucentHelper.TranslucentListener translucentListener, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
        this.l1 = translucentListener;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS78S0210000_11(boolean z, Context context, Runnable runnable, int i) {
        super(0);
        this.$t = i;
        this.z2 = z;
        this.l0 = context;
        this.l1 = runnable;
    }
}

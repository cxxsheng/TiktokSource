package com.ss.ugc.aweme.large_font_mode_impl.service;

import X.C0W5X;
import X.C19307210Yp;
import X.C1IQR;
import X.C1IQS;
import X.C20644115jY;
import X.C20644315ja;
import X.InterfaceC19307510Ys;
import X.InterfaceC20643615jT;
import X.InterfaceC20644215jZ;
import X.InterfaceC955550are;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.widget.TextView;
import androidx.lifecycle.ViewModel;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.activity.ElderModeSettingActivity;
import com.ss.ugc.aweme.large_font_mode_impl.activity.FontModeSettingActivity;
import com.ss.ugc.aweme.large_font_mode_impl.cache.ColdBootAbReader;
import com.ss.ugc.aweme.large_font_mode_impl.cache.FontUserSetting;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.settings.LargeFontCommentHotSwitchAdaptSettings;
import com.ss.ugc.aweme.large_font_mode_impl.system.SystemFontScaleHelper;
import com.ss.ugc.aweme.large_font_mode_impl.system.SystemFontStatus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes38.dex */
public final class LargeFontModeService implements ILargeFontModeService {
    public static volatile LargeFontModeService LIZJ;
    public final ArrayList<FontMode> LIZ = CollectionsKt__CollectionsKt.arrayListOf(FontMode.LargeFont115, FontMode.LargeFont125, FontMode.LargeFont130, FontMode.LargeFont160, FontMode.LargeFont115V2, FontMode.LargeFont130V2);
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 616));

    public static LargeFontModeService LIZIZ() {
        if (LIZJ == null) {
            synchronized (LargeFontModeService.class) {
                if (LIZJ == null) {
                    LIZJ = new LargeFontModeService();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final boolean feedCacheNeedAvoidElderMode() {
        return false;
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final boolean inFeatureListExperimentGroup2() {
        return false;
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final boolean isViewZoomEnable() {
        return false;
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final InterfaceC955550are getViewZoomImpl() {
        return ViewZoomImpl.LIZ;
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final boolean enableLargeFontCommentHotSwitch() {
        return LargeFontCommentHotSwitchAdaptSettings.LIZ();
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final boolean fontHotSwitchEnable() {
        return LargeFontHotSwitchExp.LIZ();
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final float getCurrentFontScale() {
        return FontUserSetting.LJIIIIZZ.getFontScale();
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final List<C1IQR> getFontDebugInfo() {
        return C1IQS.LIZ();
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final FontMode getFontMode() {
        Keva keva = FontUserSetting.LIZ;
        return FontUserSetting.LJIIIIZZ;
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final IInterceptor getRouterInterceptor() {
        return new IInterceptor() { // from class: X.0VUE
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "LargeFontModeSettingInterceptor";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                Uri uri;
                if (routeIntent != null) {
                    uri = routeIntent.getUri();
                } else {
                    uri = null;
                }
                String strValueOf = String.valueOf(uri);
                if (!StringsKt__StringsKt.contains$default((CharSequence) strValueOf, (CharSequence) "//large/font/setting", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) strValueOf, (CharSequence) "//large/font/elder", false, 2, (Object) null)) {
                    return false;
                }
                return true;
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                Uri uri;
                if (LargeFontModeService.LIZ() != null) {
                    String string = null;
                    if (routeIntent != null) {
                        uri = routeIntent.getUri();
                    } else {
                        uri = null;
                    }
                    String strValueOf = String.valueOf(uri);
                    if ((StringsKt__StringsKt.contains$default((CharSequence) strValueOf, (CharSequence) "//large/font/setting", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) strValueOf, (CharSequence) "//large/font/elder", false, 2, (Object) null)) && !AccountProxyService.userService().isLogin()) {
                        ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
                        IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
                        Bundle bundle = new Bundle();
                        if (context != null) {
                            string = context.getString(R.string.__res_0x7f1154c5);
                        }
                        bundle.putString("login_title", string);
                        bundle.putString("enter_method", "large_font_mode_settings_page");
                        loginParamBuilder.LIZLLL = bundle;
                        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                        if (currentActivity != null) {
                            loginParamBuilder.setActivity(currentActivity);
                        }
                        iLoginServiceLoginService.showLoginAndRegisterView(loginParamBuilder.build());
                        return true;
                    }
                }
                return false;
            }
        };
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final C0W5X getSettingCallback() {
        return new C0W5X() { // from class: X.15jM
            public static final AtomicBoolean b = new AtomicBoolean(true);
            public final ILargeFontModeService a = LargeFontModeService.LIZ();

            @Override // X.C0W5X
            public final boolean S() {
                return false;
            }

            @Override // X.C0W5X
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            /* JADX WARN: Removed duplicated region for block: B:24:0x0053 A[Catch: all -> 0x00eb, TryCatch #0 {all -> 0x00eb, blocks: (B:3:0x0007, B:6:0x0017, B:8:0x0029, B:10:0x002d, B:30:0x007d, B:32:0x0081, B:33:0x0088, B:35:0x0099, B:37:0x009f, B:38:0x00a7, B:39:0x00b1, B:41:0x00b5, B:43:0x00bb, B:45:0x00c7, B:50:0x00e0, B:51:0x00e3, B:13:0x0034, B:15:0x003a, B:17:0x003e, B:24:0x0053, B:26:0x0064, B:28:0x006a, B:29:0x0072), top: B:56:0x0007 }] */
            @Override // X.C0W5X
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSuccess(com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings r11) {
                /*
                    r10 = this;
                    java.lang.String r5 = "font_scale_change_flag"
                    java.lang.String r0 = "settings"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                    int r1 = r11.LLFFF()     // Catch: java.lang.Throwable -> Leb
                    r0 = -1
                    java.lang.String r8 = ".elderMode, service?.getFontMode() = "
                    java.lang.String r7 = "settings.elderMode = "
                    java.lang.String r2 = "user_settings_font_state"
                    r3 = 0
                    r6 = 1
                    r4 = 0
                    if (r1 == r0) goto L53
                    int r9 = r11.LLFFF()     // Catch: java.lang.Throwable -> Leb
                    kotlin.Lazy r0 = com.ss.ugc.aweme.large_font_mode_impl.settings.ElderModeUploadOptExp.LIZ     // Catch: java.lang.Throwable -> Leb
                    java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> Leb
                    java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> Leb
                    boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> Leb
                    if (r0 == 0) goto L34
                    com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService r0 = r10.a     // Catch: java.lang.Throwable -> Leb
                    if (r0 == 0) goto L4d
                    boolean r0 = r0.isElderModeEnable()     // Catch: java.lang.Throwable -> Leb
                    if (r0 != r6) goto L4d
                    goto L4f
                L34:
                    com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService r1 = r10.a     // Catch: java.lang.Throwable -> Leb
                    boolean r0 = r1 instanceof com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService     // Catch: java.lang.Throwable -> Leb
                    if (r0 == 0) goto L4d
                    com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService r1 = (com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService) r1     // Catch: java.lang.Throwable -> Leb
                    if (r1 == 0) goto L4d
                    kotlin.Lazy r0 = r1.LIZIZ     // Catch: java.lang.Throwable -> Leb
                    java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> Leb
                    java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> Leb
                    boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> Leb
                    if (r0 != r6) goto L4d
                    goto L4f
                L4d:
                    r0 = 0
                    goto L50
                L4f:
                    r0 = 1
                L50:
                    if (r9 == r0) goto L53
                    goto L7d
                L53:
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Leb
                    r1.append(r7)     // Catch: java.lang.Throwable -> Leb
                    r1.append(r11)     // Catch: java.lang.Throwable -> Leb
                    r1.append(r8)     // Catch: java.lang.Throwable -> Leb
                    com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService r0 = r10.a     // Catch: java.lang.Throwable -> Leb
                    if (r0 == 0) goto L72
                    com.ss.ugc.aweme.large_font_mode_api.enums.FontMode r0 = r0.getFontMode()     // Catch: java.lang.Throwable -> Leb
                    if (r0 == 0) goto L72
                    int r0 = r0.getModeLevel()     // Catch: java.lang.Throwable -> Leb
                    java.lang.Integer r3 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> Leb
                L72:
                    r1.append(r3)     // Catch: java.lang.Throwable -> Leb
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Leb
                    X.C0T5W.LIZ(r4, r2, r0)     // Catch: java.lang.Throwable -> Leb
                    goto Lb1
                L7d:
                    com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService r1 = r10.a     // Catch: java.lang.Throwable -> Leb
                    if (r1 == 0) goto L88
                    com.ss.ugc.aweme.large_font_mode_api.enums.FontMode r0 = r1.getFontMode()     // Catch: java.lang.Throwable -> Leb
                    r1.updateUserSettingFontConfig(r0)     // Catch: java.lang.Throwable -> Leb
                L88:
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Leb
                    r1.append(r7)     // Catch: java.lang.Throwable -> Leb
                    r1.append(r11)     // Catch: java.lang.Throwable -> Leb
                    r1.append(r8)     // Catch: java.lang.Throwable -> Leb
                    com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService r0 = r10.a     // Catch: java.lang.Throwable -> Leb
                    if (r0 == 0) goto La7
                    com.ss.ugc.aweme.large_font_mode_api.enums.FontMode r0 = r0.getFontMode()     // Catch: java.lang.Throwable -> Leb
                    if (r0 == 0) goto La7
                    int r0 = r0.getModeLevel()     // Catch: java.lang.Throwable -> Leb
                    java.lang.Integer r3 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> Leb
                La7:
                    r1.append(r3)     // Catch: java.lang.Throwable -> Leb
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Leb
                    X.C0T5W.LIZ(r6, r2, r0)     // Catch: java.lang.Throwable -> Leb
                Lb1:
                    com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService r0 = r10.a     // Catch: java.lang.Throwable -> Leb
                    if (r0 == 0) goto Le3
                    com.ss.ugc.aweme.large_font_mode_api.enums.FontMode r3 = r0.getFontMode()     // Catch: java.lang.Throwable -> Leb
                    if (r3 == 0) goto Le3
                    int r2 = r11.LLFFF()     // Catch: java.lang.Throwable -> Leb
                    java.util.concurrent.atomic.AtomicBoolean r0 = X.C20642915jM.b     // Catch: java.lang.Throwable -> Leb
                    boolean r0 = r0.compareAndSet(r6, r4)     // Catch: java.lang.Throwable -> Leb
                    if (r0 == 0) goto Le3
                    int r0 = X.C20643915jW.LIZ     // Catch: java.lang.Throwable -> Leb
                    com.bytedance.keva.Keva r0 = com.ss.android.ugc.aweme.nunki.NunkiDegradeV5ExpKt.LIZ()     // Catch: java.lang.Throwable -> Leb
                    boolean r1 = r0.getBoolean(r5, r4)     // Catch: java.lang.Throwable -> Leb
                    com.bytedance.keva.Keva r0 = com.ss.android.ugc.aweme.nunki.NunkiDegradeV5ExpKt.LIZ()     // Catch: java.lang.Throwable -> Leb
                    r0.storeBoolean(r5, r4)     // Catch: java.lang.Throwable -> Leb
                    if (r1 == 0) goto Ldb
                    goto Lde
                Ldb:
                    java.lang.String r0 = "cold_launch"
                    goto Le0
                Lde:
                    java.lang.String r0 = "cold_launch_change"
                Le0:
                    X.C20643915jW.LIZIZ(r3, r2, r0)     // Catch: java.lang.Throwable -> Leb
                Le3:
                    com.ss.android.ugc.aweme.legou.biz.api.IFontModeSyncService r0 = com.ss.android.ugc.aweme.legou.biz.api.FontModeSyncServiceDefaultImpl.LJFF()     // Catch: java.lang.Throwable -> Leb
                    r0.LJ(r11)     // Catch: java.lang.Throwable -> Leb
                    return
                Leb:
                    r4 = move-exception
                    java.lang.String r3 = "c.s.u.aw.lar.se.fon6"
                    java.lang.String r2 = "osu"
                    java.lang.String r1 = "java/lang/Throwable"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20642915jM.onSuccess(com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings):void");
            }
        };
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final float getSpecialFontScale() {
        return FontUserSetting.LJIIIIZZ.getSpecialScale();
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final float getSystemFontScaleLimited() {
        return SystemFontStatus.LIZIZ();
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final LegoTask getSystemFontScaleTask() {
        return new SystemFontScaleTask();
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final boolean inFeatureListExperimentGroups() {
        return isLargeFontMode();
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final boolean isElderModeEnable() {
        Keva keva = FontUserSetting.LIZ;
        return FontUserSetting.LJFF;
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final boolean needLimitFontScale() {
        return SystemFontStatus.LIZ();
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final int getDefaultBitmapDensity() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().densityDpi;
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final int getHomepageZoomType() {
        return ((Number) ColdBootAbReader.LJFF.getValue()).intValue();
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final BaseComponent<? extends ViewModel> getMAHotSwitchComponent() {
        if (LargeFontHotSwitchExp.LIZ()) {
            return new MAFontSwitchComponent();
        }
        return null;
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final BaseComponent<? extends ViewModel> getMPFHotSwitchComponent() {
        if (LargeFontHotSwitchExp.LIZ()) {
            return new MPFFontSwitchComponent();
        }
        return null;
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final float getSystemViewZoom() {
        return ((Number) SystemFontStatus.LIZIZ.getValue()).floatValue();
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final boolean isFollowSystemFontScale() {
        if (FontUserSetting.LJIIIIZZ == FontMode.FollowSystem) {
            return true;
        }
        return false;
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final boolean isLargeFontMode() {
        if (getCurrentFontScale() > 1.0f) {
            return true;
        }
        return false;
    }

    public static ILargeFontModeService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILargeFontModeService.class, false);
        if (serviceFromMap != null) {
            return (ILargeFontModeService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final float getSystemFontScale() {
        Lazy lazy = SystemFontStatus.LIZ;
        if (SystemFontScaleHelper.LJI()) {
            return SystemFontStatus.LJFF;
        }
        return ((Number) SystemFontStatus.LIZLLL.getValue()).floatValue();
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final float getViewZoomForFontMode() {
        if (getSystemViewZoom() >= 1.05f) {
            return getSystemViewZoom();
        }
        return 1.15f;
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final float getSpecialDipSize(float f) {
        return f * getSpecialFontScale();
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final float getSpecialPxSize(float f) {
        return UnitUtils.dp2px(f * getSpecialFontScale());
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final void registerFontModeChangeListener(InterfaceC20643615jT listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Keva keva = FontUserSetting.LIZ;
        FontUserSetting.LIZLLL.add(listener);
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final void setBitmapDensity(Bitmap bitmap) {
        if (bitmap != null) {
            bitmap.setDensity(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().densityDpi);
        }
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final void setFontMode(FontMode fontMode) {
        Intrinsics.checkNotNullParameter(fontMode, "fontMode");
        Keva keva = FontUserSetting.LIZ;
        FontUserSetting.LJFF(fontMode);
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final void unregisterFontModeChangeListener(InterfaceC20643615jT listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Keva keva = FontUserSetting.LIZ;
        FontUserSetting.LIZLLL.remove(listener);
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final void updateUserSettingFontConfig(FontMode fontMode) {
        Intrinsics.checkNotNullParameter(fontMode, "fontMode");
        Task.callInBackground(new Callable() { // from class: X.15jd
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object objCreateFailure;
                try {
                    objCreateFailure = SettingServiceImpl.LIZ().setPushSettingItem("elder_mode", FontUserSetting.LJFF ? 1 : 0);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.u.aw.lar.se.LargeFontModeService$updateUserSettingFontConfig$1", "call-xLWZpok", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                return Result.m1865boximpl(objCreateFailure);
            }
        });
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final float getSpecialFontScale(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (Intrinsics.areEqual(from, UGCMonitor.EVENT_COMMENT)) {
            if (LargeFontCommentHotSwitchAdaptSettings.LIZ() && LIZ().getFontMode() == FontMode.FollowSystem) {
                float fLIZJ = SystemFontStatus.LIZJ();
                Configuration configuration = SystemFontScaleHelper.LIZLLL;
                if (configuration != null) {
                    float f = configuration.fontScale;
                    if (f > 0.0f && fLIZJ > 0.0f && f != fLIZJ) {
                        float fLIZLLL = SystemFontStatus.LIZLLL(f);
                        if (f >= 1.3f) {
                            return C20644115jY.LIZ(f, fLIZLLL);
                        }
                        return fLIZLLL;
                    }
                }
                return C20644115jY.LIZIZ();
            }
            return C20644115jY.LIZIZ();
        }
        return LIZ().getFontMode().getSpecialScale();
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final void restartApp(Context context) {
        if (context != null) {
            Activity[] activityArrLIZ = AhaUtil.Companion.activity().LIZ();
            Class<?> cls = null;
            if (activityArrLIZ != null) {
                for (Activity activity : activityArrLIZ) {
                    if (activity != null && (activity instanceof IMainActivity)) {
                        cls = activity.getClass();
                    }
                }
                if (cls != null) {
                    Intent intent = new Intent(context, cls);
                    intent.addFlags(268468224);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                }
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_exit(10);
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final void textSpecialDipSize(TextView textView, float f) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        textView.setTextSize(1, f * getSpecialFontScale());
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final void textSpecialPxSize(TextView textView, float f) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        textView.setTextSize(0, getSpecialPxSize(f));
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final float getSpecialDipSize(float f, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (from.length() != 0 && FontUserSetting.LJIIIIZZ == FontMode.FollowSystem) {
            return f * getSpecialFontScale(from);
        }
        return f * getSpecialFontScale();
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final float getSpecialPxSize(float f, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        return UnitUtils.dp2px(f * getSpecialFontScale(from));
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final void startElderModeActivity(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) ElderModeSettingActivity.class);
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final void startSwitchFontModeSettingActivity(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) FontModeSettingActivity.class);
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    public final void updateResourceFontScale(Resources resources, Context context) {
        InterfaceC20644215jZ interfaceC20644215jZ;
        Intrinsics.checkNotNullParameter(resources, "resources");
        try {
            FontMode fontMode = FontUserSetting.LJIIIIZZ;
            Intrinsics.checkNotNullParameter(fontMode, "originFont");
            Iterator<T> it = C19307210Yp.LIZ.iterator();
            while (it.hasNext()) {
                fontMode = ((InterfaceC19307510Ys) it.next()).LIZ(context, fontMode);
            }
            Intrinsics.checkNotNullParameter(fontMode, "fontMode");
            if (fontMode.getViewZoom() > 1.0f) {
                interfaceC20644215jZ = C20644315ja.LIZ;
            } else {
                interfaceC20644215jZ = C20644315ja.LIZIZ;
            }
            if (!interfaceC20644215jZ.LIZIZ(resources, fontMode)) {
                interfaceC20644215jZ.LIZ(resources, fontMode);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.aw.lar.se.lar11", "ures2fonsca1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b2  */
    @Override // com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean hotSwitchFontMode(android.app.Activity r11, android.os.Bundle r12) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService.hotSwitchFontMode(android.app.Activity, android.os.Bundle):boolean");
    }
}

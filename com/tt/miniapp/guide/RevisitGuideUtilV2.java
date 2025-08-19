package com.tt.miniapp.guide;

import X.C0XNL;
import X.C2227361Bzn;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpAnimationConfig;
import com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpAnimationService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpAnimationView;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterDialog;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.guide.entity.GuideComponentToastInfo;
import com.tt.miniapp.guide.entity.GuideCondition;
import com.tt.miniapp.guide.entity.GuidePopupInfo;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.storage.kv.StorageUtils;
import defpackage.v2;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public final class RevisitGuideUtilV2 {
    public static final RevisitGuideUtilV2 INSTANCE = new RevisitGuideUtilV2();

    public final int getBdpSidebarAnimGuideImageOpt() {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_sidebar_anim_guide_image_opt");
        if (settingJson == null) {
            return 0;
        }
        return settingJson.optInt("enable_opt", 0);
    }

    public final SharedPreferences buildSharedPreferenceV2(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return StorageUtils.INSTANCE.getSharedPreferences(appContext.getCurrentActivity(), getRevisitGuideSpKeyV2(appContext));
    }

    public final List<String> getRevisitGuidanceTypeList(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        List<String> listString = SettingsDAO.getListString(appContext.getApplicationContext(), Settings.BDP_SIDEBAR_GUIDE_SETTINGS, Settings.BdpSidebarGuideConfig.REVISIT_GUIDANCE_TYPE_LIST);
        Intrinsics.checkNotNullExpressionValue(listString, "getListString(\n         …DANCE_TYPE_LIST\n        )");
        return listString;
    }

    public final List<String> getSidebarRevisitGuideScene(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        List<String> listString = SettingsDAO.getListString(appContext.getApplicationContext(), Settings.BDP_SIDEBAR_GUIDE_SETTINGS, Settings.BdpSidebarGuideConfig.SIDEBAR_REVISIT_GUIDE_SCENE);
        Intrinsics.checkNotNullExpressionValue(listString, "getListString(\n         …SIT_GUIDE_SCENE\n        )");
        return listString;
    }

    public final void isAwemeSideMenuInMainPage(Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).isSideMenuInMainPage(callback);
    }

    public final void saveShowAwemeSideBarGuideLastTime(SharedPreferences sp) {
        Intrinsics.checkNotNullParameter(sp, "sp");
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor editorEdit = sp.edit();
        editorEdit.putLong("show_aweme_sidebar_guide_last_time", jCurrentTimeMillis);
        editorEdit.apply();
    }

    private final String getRevisitGuideSpKeyV2(BdpAppContext bdpAppContext) {
        BdpUserInfo userInfo = ((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).getUserInfo(bdpAppContext.getAppInfo().getAppId());
        if (TextUtils.isEmpty(userInfo.userId)) {
            return "sp_revisit_guide_key_v2";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(userInfo.userId);
        sb.append("sp_revisit_guide_key_v2");
        return StringBuilderCache.release(sb);
    }

    private final long getStartOfDayTimestamp(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public final boolean isTodayAwemeSideBarGuideShow(SharedPreferences sp) {
        Intrinsics.checkNotNullParameter(sp, "sp");
        long j = sp.getLong("show_aweme_sidebar_guide_last_time", 0L);
        if (j <= 0 || getStartOfDayTimestamp(System.currentTimeMillis()) != getStartOfDayTimestamp(j)) {
            return false;
        }
        return true;
    }

    public final void saveShowSideBarCaptionLastTime(SharedPreferences sp) {
        Intrinsics.checkNotNullParameter(sp, "sp");
        long jCurrentTimeMillis = System.currentTimeMillis();
        long startOfDayTimestamp = getStartOfDayTimestamp(jCurrentTimeMillis);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show_sidebar_caption_day_count_");
        sb.append(startOfDayTimestamp);
        String strRelease = StringBuilderCache.release(sb);
        long j = sp.getLong(strRelease, 0L);
        long j2 = sp.getLong("show_sidebar_caption_total_count", 0L);
        SharedPreferences.Editor editorEdit = sp.edit();
        editorEdit.putLong("show_sidebar_caption_last_time", jCurrentTimeMillis);
        editorEdit.putLong(strRelease, j + 1);
        editorEdit.putLong("show_sidebar_caption_total_count", 1 + j2);
        editorEdit.apply();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("saveShowSideBarCaptionLastTime! dayCntSpKey=");
        sb2.append(strRelease);
        sb2.append(",curDayCnt=");
        sb2.append(j);
        sb2.append(",curTotalCnt=");
        sb2.append(j2);
        BdpLogger.i("RevisitGuideUtilV2", StringBuilderCache.release(sb2));
    }

    public final boolean isReachedSideBarCaptionTotalCount(SharedPreferences sp, long j) {
        Intrinsics.checkNotNullParameter(sp, "sp");
        if (sp.getLong("show_sidebar_caption_total_count", 0L) < j) {
            return true;
        }
        return false;
    }

    public final GuideCondition.TriggerConditionStruct getTriggerConditionForType(GuideCondition guideCondition, int i) {
        Intrinsics.checkNotNullParameter(guideCondition, "guideCondition");
        List<GuideCondition.TriggerConditionStruct> triggerChecks = guideCondition.getTriggerChecks();
        if (triggerChecks == null) {
            return null;
        }
        for (GuideCondition.TriggerConditionStruct triggerConditionStruct : triggerChecks) {
            if (triggerConditionStruct.getTriggerType() == i) {
                return triggerConditionStruct;
            }
        }
        return null;
    }

    public final boolean isPassedSideBarCaptionDayInterval(SharedPreferences sp, long j) {
        Intrinsics.checkNotNullParameter(sp, "sp");
        long j2 = sp.getLong("show_sidebar_caption_last_time", 0L);
        if (j2 <= 0 || j <= 0) {
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (getStartOfDayTimestamp(jCurrentTimeMillis) == getStartOfDayTimestamp(j2) || getStartOfDayTimestamp(jCurrentTimeMillis) - getStartOfDayTimestamp(j2) >= j * 86400000) {
            return true;
        }
        return false;
    }

    public final boolean isReachedSideBarCaptionDayCnt(SharedPreferences sp, long j) {
        Intrinsics.checkNotNullParameter(sp, "sp");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show_sidebar_caption_day_count_");
        sb.append(getStartOfDayTimestamp(System.currentTimeMillis()));
        if (sp.getLong(StringBuilderCache.release(sb), 0L) < j) {
            return true;
        }
        return false;
    }

    public final boolean matchRevisitGuidanceType(String type, BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (type.length() == 0) {
            return false;
        }
        Iterator<T> it = getRevisitGuidanceTypeList(appContext).iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next(), type)) {
                return true;
            }
        }
        return false;
    }

    public final void showAwemeSideMenuCaption(GuideComponentToastInfo toast, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).showAwemeSideMenuCaption(toast.getTitle(), toast.getIconLight(), toast.getIconDark(), toast.getSchema(), toast.getComponentId(), "recently_apps", "micro_app", callback);
    }

    public final Bitmap roundedCornerBitmap(Bitmap bitmap, float f) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, height, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(width, heig… Bitmap.Config.ARGB_8888)");
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            Paint paint = new Paint();
            Rect rect = new Rect(0, 0, width, height);
            paint.setAntiAlias(true);
            canvas.drawARGB(0, 0, 0, 0);
            paint.setColor(ViewCompat.MEASURED_STATE_MASK);
            canvas.drawRoundRect(new RectF(rect), f, f, paint);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            canvas.drawBitmap(bitmap, new Rect(0, 0, width, height), rect, paint);
            canvas.setBitmap(null);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.gu.rev9", "rou3cor3bit", "java/lang/Exception", ProfileManager.VERSION);
            return bitmap;
        }
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [android.app.Dialog, com.tt.miniapp.guide.RevisitGuideUtilV2$showRevisitGuideDialog$dialog$1] */
    public final void showRevisitGuideDialog(final BdpAppContext appContext, final View.OnClickListener onClickListener, final Runnable callbackRun, final GuidePopupInfo guidePopupInfo) {
        ConstraintLayout.LayoutParams layoutParams;
        WindowManager.LayoutParams attributes;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(callbackRun, "callbackRun");
        Intrinsics.checkNotNullParameter(guidePopupInfo, "guidePopupInfo");
        final Activity currentActivity = appContext.getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        final int i = R.style.__res_0x7f120982;
        final ?? r7 = new WindowAdapterDialog(currentActivity, i) { // from class: com.tt.miniapp.guide.RevisitGuideUtilV2$showRevisitGuideDialog$dialog$1
        };
        View viewInflate = LayoutInflater.from(currentActivity).inflate(R.layout.__res_0x7f0d2516, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q3t);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q6n);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q6m);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q29);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q7_);
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q7__res_0x7f0a71b8);
        String mainTitle = guidePopupInfo.getMainTitle();
        if (mainTitle.length() == 0) {
            mainTitle = RevisitGuideUtil.INSTANCE.getGuideMainTitle(appContext);
        }
        textView3.setText(mainTitle);
        String subTitle = guidePopupInfo.getSubTitle();
        if (subTitle.length() == 0) {
            subTitle = RevisitGuideUtil.INSTANCE.getGuideSubTitle(appContext);
        }
        textView4.setText(subTitle);
        String rightButton = guidePopupInfo.getRightButton();
        if (rightButton.length() == 0) {
            rightButton = ResUtils.getString(R.string.__res_0x7f115aa0);
        }
        textView.setText(rightButton);
        if (guidePopupInfo.getLeftButton().length() == 0) {
            textView2.setText("");
            textView2.setVisibility(8);
        } else {
            textView2.setText(guidePopupInfo.getLeftButton());
            textView2.setVisibility(0);
        }
        final BdpAnimationView bdpAnimationViewCreateBdpAnimationView = ((BdpAnimationService) BdpManager.getInst().getService(BdpAnimationService.class)).createBdpAnimationView(currentActivity, new BdpAnimationConfig(BdpAnimationConfig.ResMode.URL, guidePopupInfo.getImageUrl(), null, false, BdpAnimationConfig.LifecycleListener.EMPTY, AFLambdaS364S0000000_11.get$arr$(26)));
        bdpAnimationViewCreateBdpAnimationView.setRepeatCount(-1);
        bdpAnimationViewCreateBdpAnimationView.setScaleType(ImageView.ScaleType.FIT_START);
        final boolean z = true;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
        if (layoutParams2 instanceof ConstraintLayout.LayoutParams) {
            layoutParams = (ConstraintLayout.LayoutParams) layoutParams2;
            if (layoutParams != null) {
                ((ViewGroup.MarginLayoutParams) layoutParams).width = -1;
                ((ViewGroup.MarginLayoutParams) layoutParams).height = 0;
            }
        } else {
            layoutParams = null;
        }
        if (guidePopupInfo.getVersion() == GuidePopupInfo.GuideVersion.AWARD) {
            if (layoutParams != null) {
                layoutParams.dimensionRatio = "375:220";
            }
        } else if (layoutParams != null) {
            layoutParams.dimensionRatio = "375:188";
        }
        viewGroup.addView(bdpAnimationViewCreateBdpAnimationView, -1, -1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: com.tt.miniapp.guide.RevisitGuideUtilV2.showRevisitGuideDialog.4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialog$4_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialog$4__onClick$___twin___(View view) {
                BdpLogger.e("RevisitGuideUtilV2", "popup close!");
                dismiss();
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                RevisitGuideUtil.INSTANCE.mpRevisitGuidancePushClick(appContext, guidePopupInfo.getConditionName(), "close", z, guidePopupInfo.getGuideType(), guidePopupInfo.getAwardType(), jCurrentTimeMillis2);
                RevisitGuideService revisitGuideService = (RevisitGuideService) appContext.getService(RevisitGuideService.class);
                C2227361Bzn c2227361Bzn = new C2227361Bzn();
                GuidePopupInfo guidePopupInfo2 = guidePopupInfo;
                c2227361Bzn.LJFF = "close";
                c2227361Bzn.LIZLLL = 1L;
                c2227361Bzn.LJIIJ = Long.valueOf(jCurrentTimeMillis2);
                c2227361Bzn.LIZ = guidePopupInfo2.getGuideType();
                c2227361Bzn.LIZIZ = guidePopupInfo2.getAwardType();
                c2227361Bzn.LIZJ = guidePopupInfo2.getConditionName();
                c2227361Bzn.LJ = guidePopupInfo2.getExtra();
                revisitGuideService.uploadUseInfoAfterWindowClose(false, null, c2227361Bzn);
            }

            public static void com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialog$4_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass4 anonymousClass4, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialog$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass4, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass4.getClass().getName());
                    com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialog$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass4, view);
                }
            }

            public static void com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialog$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass4 anonymousClass4, View view) {
                String simpleName;
                anonymousClass4.com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialog$4__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass4.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.gu.RevisitGuideUtilV2$showRevisitGuideDialog$4", "com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialog$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: com.tt.miniapp.guide.RevisitGuideUtilV2.showRevisitGuideDialog.5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialog$5_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialog$5__onClick$___twin___(View view) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("popup confirm! version=");
                sb.append(guidePopupInfo.getVersion());
                BdpLogger.i("RevisitGuideUtilV2", StringBuilderCache.release(sb));
                View.OnClickListener onClickListener2 = onClickListener;
                if (onClickListener2 != null) {
                    onClickListener2.onClick(view);
                }
                dismiss();
                String rightButtonDaKey = guidePopupInfo.getRightButtonDaKey();
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                RevisitGuideUtil.INSTANCE.mpRevisitGuidancePushClick(appContext, guidePopupInfo.getConditionName(), rightButtonDaKey, z, guidePopupInfo.getGuideType(), guidePopupInfo.getAwardType(), jCurrentTimeMillis2);
                RevisitGuideService revisitGuideService = (RevisitGuideService) appContext.getService(RevisitGuideService.class);
                C2227361Bzn c2227361Bzn = new C2227361Bzn();
                GuidePopupInfo guidePopupInfo2 = guidePopupInfo;
                c2227361Bzn.LJFF = rightButtonDaKey;
                c2227361Bzn.LIZLLL = 1L;
                c2227361Bzn.LJIIJ = Long.valueOf(jCurrentTimeMillis2);
                c2227361Bzn.LIZ = guidePopupInfo2.getGuideType();
                c2227361Bzn.LIZIZ = guidePopupInfo2.getAwardType();
                c2227361Bzn.LIZJ = guidePopupInfo2.getConditionName();
                c2227361Bzn.LJ = guidePopupInfo2.getExtra();
                revisitGuideService.uploadUseInfoAfterWindowClose(false, null, c2227361Bzn);
                final String jumpSchema = guidePopupInfo.getJumpSchema();
                if (guidePopupInfo.getVersion() == GuidePopupInfo.GuideVersion.AWARD && !StringsKt__StringsKt.isBlank(jumpSchema)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("popup confirm! openSchema=");
                    sb2.append(guidePopupInfo.getJumpSchema());
                    BdpLogger.i("RevisitGuideUtilV2", StringBuilderCache.release(sb2));
                    final BdpAppContext bdpAppContext = appContext;
                    BdpPool.postMain(new Runnable() { // from class: com.tt.miniapp.guide.RevisitGuideUtilV2.showRevisitGuideDialog.5.2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).openSchema(bdpAppContext.getApplicationContext(), jumpSchema);
                        }
                    });
                    return;
                }
                BdpLogger.i("RevisitGuideUtilV2", "award popup confirm openSchema canceled!");
            }

            public static void com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialog$5_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass5 anonymousClass5, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialog$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass5, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass5.getClass().getName());
                    com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialog$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass5, view);
                }
            }

            public static void com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialog$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass5 anonymousClass5, View view) {
                String simpleName;
                anonymousClass5.com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialog$5__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass5.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.gu.RevisitGuideUtilV2$showRevisitGuideDialog$5", "com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialog$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new View.OnClickListener() { // from class: com.tt.miniapp.guide.RevisitGuideUtilV2.showRevisitGuideDialog.6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialog$6_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialog$6__onClick$___twin___(View view) {
                dismiss();
                BdpLogger.i("RevisitGuideUtilV2", "popup cancel!");
                String leftButtonDaKey = guidePopupInfo.getLeftButtonDaKey();
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                RevisitGuideUtil.INSTANCE.mpRevisitGuidancePushClick(appContext, guidePopupInfo.getConditionName(), leftButtonDaKey, z, guidePopupInfo.getGuideType(), guidePopupInfo.getAwardType(), jCurrentTimeMillis2);
                RevisitGuideService revisitGuideService = (RevisitGuideService) appContext.getService(RevisitGuideService.class);
                C2227361Bzn c2227361Bzn = new C2227361Bzn();
                GuidePopupInfo guidePopupInfo2 = guidePopupInfo;
                c2227361Bzn.LJFF = leftButtonDaKey;
                c2227361Bzn.LIZLLL = 1L;
                c2227361Bzn.LJIIJ = Long.valueOf(jCurrentTimeMillis2);
                c2227361Bzn.LIZ = guidePopupInfo2.getGuideType();
                c2227361Bzn.LIZIZ = guidePopupInfo2.getAwardType();
                c2227361Bzn.LIZJ = guidePopupInfo2.getConditionName();
                c2227361Bzn.LJ = guidePopupInfo2.getExtra();
                revisitGuideService.uploadUseInfoAfterWindowClose(false, null, c2227361Bzn);
            }

            public static void com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialog$6_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass6 anonymousClass6, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialog$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass6, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass6.getClass().getName());
                    com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialog$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass6, view);
                }
            }

            public static void com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialog$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass6 anonymousClass6, View view) {
                String simpleName;
                anonymousClass6.com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialog$6__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass6.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.gu.RevisitGuideUtilV2$showRevisitGuideDialog$6", "com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialog$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        r7.setContentView(viewInflate);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(r7, new DialogInterface.OnDismissListener() { // from class: com.tt.miniapp.guide.RevisitGuideUtilV2.showRevisitGuideDialog.7
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                BdpLogger.i("RevisitGuideUtilV2", "popup dismiss!");
                bdpAnimationViewCreateBdpAnimationView.stop();
                ((RevisitGuideService) appContext.getService(RevisitGuideService.class)).tryShowSideBarRevisitAnimGuide(2, guidePopupInfo.getGuideType());
                callbackRun.run();
            }
        });
        r7.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.tt.miniapp.guide.RevisitGuideUtilV2.showRevisitGuideDialog.8
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                bdpAnimationViewCreateBdpAnimationView.start();
            }
        });
        r7.setCanceledOnTouchOutside(true);
        Window window = r7.getWindow();
        if (window != null && (attributes = window.getAttributes()) != null) {
            attributes.gravity = 80;
        }
        Window window2 = r7.getWindow();
        if (window2 != null) {
            window2.setLayout(WindowAdapterUtil.getScreenAvailableWidth(currentActivity), -2);
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(r7);
            BdpLogger.i("RevisitGuideUtilV2", "popup show!");
            RevisitGuideUtil.INSTANCE.mpRevisitGuidancePushShow(appContext, guidePopupInfo.getConditionName(), true, guidePopupInfo.getGuideType(), guidePopupInfo.getAwardType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.gu.rev9", "srev1gudi", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error when popup show,return!e=");
            sb.append(e);
            BdpLogger.i("RevisitGuideUtilV2", StringBuilderCache.release(sb));
            callbackRun.run();
        }
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [android.app.Dialog, com.tt.miniapp.guide.RevisitGuideUtilV2$showRevisitGuideDialogNew$dialog$1] */
    public final void showRevisitGuideDialogNew(final BdpAppContext appContext, final View.OnClickListener onClickListener, final Runnable callbackRun, final GuidePopupInfo guidePopupInfo) {
        ConstraintLayout.LayoutParams layoutParams;
        WindowManager.LayoutParams attributes;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(callbackRun, "callbackRun");
        Intrinsics.checkNotNullParameter(guidePopupInfo, "guidePopupInfo");
        final Activity currentActivity = appContext.getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        final int i = R.style.__res_0x7f120982;
        final ?? r8 = new WindowAdapterDialog(currentActivity, i) { // from class: com.tt.miniapp.guide.RevisitGuideUtilV2$showRevisitGuideDialogNew$dialog$1
        };
        View viewInflate = LayoutInflater.from(currentActivity).inflate(R.layout.__res_0x7f0d2517, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q3t);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q6n);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q6m);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q29);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q7_);
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q7__res_0x7f0a71b8);
        String mainTitle = guidePopupInfo.getMainTitle();
        if (mainTitle.length() == 0) {
            mainTitle = RevisitGuideUtil.INSTANCE.getGuideMainTitle(appContext);
        }
        textView3.setText(mainTitle);
        String subTitle = guidePopupInfo.getSubTitle();
        if (subTitle.length() == 0) {
            subTitle = RevisitGuideUtil.INSTANCE.getGuideSubTitle(appContext);
        }
        textView4.setText(subTitle);
        String rightButton = guidePopupInfo.getRightButton();
        if (rightButton.length() == 0) {
            rightButton = ResUtils.getString(R.string.__res_0x7f115aa0);
        }
        textView.setText(rightButton);
        if (guidePopupInfo.getLeftButton().length() == 0) {
            textView2.setText("");
            textView2.setVisibility(8);
        } else {
            textView2.setText(guidePopupInfo.getLeftButton());
            textView2.setVisibility(0);
        }
        final BdpAnimationView bdpAnimationViewCreateBdpAnimationView = ((BdpAnimationService) BdpManager.getInst().getService(BdpAnimationService.class)).createBdpAnimationView(currentActivity, new BdpAnimationConfig(BdpAnimationConfig.ResMode.URL, guidePopupInfo.getImageUrl(), null, false, BdpAnimationConfig.LifecycleListener.EMPTY, AFLambdaS364S0000000_11.get$arr$(26)));
        bdpAnimationViewCreateBdpAnimationView.setRepeatCount(-1);
        bdpAnimationViewCreateBdpAnimationView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        final boolean z = true;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
        if (layoutParams2 instanceof ConstraintLayout.LayoutParams) {
            layoutParams = (ConstraintLayout.LayoutParams) layoutParams2;
            if (layoutParams != null) {
                ((ViewGroup.MarginLayoutParams) layoutParams).width = -1;
                ((ViewGroup.MarginLayoutParams) layoutParams).height = 0;
            }
        } else {
            layoutParams = null;
        }
        if (guidePopupInfo.getVersion() == GuidePopupInfo.GuideVersion.AWARD) {
            if (layoutParams != null) {
                layoutParams.dimensionRatio = "375:220";
            }
        } else if (layoutParams != null) {
            layoutParams.dimensionRatio = "375:188";
        }
        viewGroup.addView(bdpAnimationViewCreateBdpAnimationView, -1, -1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: com.tt.miniapp.guide.RevisitGuideUtilV2.showRevisitGuideDialogNew.4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialogNew$4_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialogNew$4__onClick$___twin___(View view) {
                BdpLogger.e("RevisitGuideUtilV2", "popup close!");
                dismiss();
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                RevisitGuideUtil.INSTANCE.mpRevisitGuidancePushClick(appContext, guidePopupInfo.getConditionName(), "close", z, guidePopupInfo.getGuideType(), guidePopupInfo.getAwardType(), jCurrentTimeMillis2);
                RevisitGuideService revisitGuideService = (RevisitGuideService) appContext.getService(RevisitGuideService.class);
                C2227361Bzn c2227361Bzn = new C2227361Bzn();
                GuidePopupInfo guidePopupInfo2 = guidePopupInfo;
                c2227361Bzn.LJFF = "close";
                c2227361Bzn.LIZLLL = 1L;
                c2227361Bzn.LJIIJ = Long.valueOf(jCurrentTimeMillis2);
                c2227361Bzn.LIZ = guidePopupInfo2.getGuideType();
                c2227361Bzn.LIZIZ = guidePopupInfo2.getAwardType();
                c2227361Bzn.LIZJ = guidePopupInfo2.getConditionName();
                c2227361Bzn.LJ = guidePopupInfo2.getExtra();
                revisitGuideService.uploadUseInfoAfterWindowClose(false, null, c2227361Bzn);
            }

            public static void com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialogNew$4_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC2435494 viewOnClickListenerC2435494, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialogNew$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2435494, view);
                } else {
                    OperateMonitor.onClick(view, viewOnClickListenerC2435494.getClass().getName());
                    com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialogNew$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2435494, view);
                }
            }

            public static void com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialogNew$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC2435494 viewOnClickListenerC2435494, View view) {
                String simpleName;
                viewOnClickListenerC2435494.com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialogNew$4__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC2435494.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.gu.RevisitGuideUtilV2$showRevisitGuideDialogNew$4", "com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialogNew$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: com.tt.miniapp.guide.RevisitGuideUtilV2.showRevisitGuideDialogNew.5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialogNew$5_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialogNew$5__onClick$___twin___(View view) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("popup confirm! version=");
                sb.append(guidePopupInfo.getVersion());
                BdpLogger.i("RevisitGuideUtilV2", StringBuilderCache.release(sb));
                View.OnClickListener onClickListener2 = onClickListener;
                if (onClickListener2 != null) {
                    onClickListener2.onClick(view);
                }
                dismiss();
                String rightButtonDaKey = guidePopupInfo.getRightButtonDaKey();
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                RevisitGuideUtil.INSTANCE.mpRevisitGuidancePushClick(appContext, guidePopupInfo.getConditionName(), rightButtonDaKey, z, guidePopupInfo.getGuideType(), guidePopupInfo.getAwardType(), jCurrentTimeMillis2);
                RevisitGuideService revisitGuideService = (RevisitGuideService) appContext.getService(RevisitGuideService.class);
                C2227361Bzn c2227361Bzn = new C2227361Bzn();
                GuidePopupInfo guidePopupInfo2 = guidePopupInfo;
                c2227361Bzn.LJFF = rightButtonDaKey;
                c2227361Bzn.LIZLLL = 1L;
                c2227361Bzn.LJIIJ = Long.valueOf(jCurrentTimeMillis2);
                c2227361Bzn.LIZ = guidePopupInfo2.getGuideType();
                c2227361Bzn.LIZIZ = guidePopupInfo2.getAwardType();
                c2227361Bzn.LIZJ = guidePopupInfo2.getConditionName();
                c2227361Bzn.LJ = guidePopupInfo2.getExtra();
                revisitGuideService.uploadUseInfoAfterWindowClose(false, null, c2227361Bzn);
                final String jumpSchema = guidePopupInfo.getJumpSchema();
                if (guidePopupInfo.getVersion() == GuidePopupInfo.GuideVersion.AWARD && !StringsKt__StringsKt.isBlank(jumpSchema)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("popup confirm! openSchema=");
                    sb2.append(guidePopupInfo.getJumpSchema());
                    BdpLogger.i("RevisitGuideUtilV2", StringBuilderCache.release(sb2));
                    final BdpAppContext bdpAppContext = appContext;
                    BdpPool.postMain(new Runnable() { // from class: com.tt.miniapp.guide.RevisitGuideUtilV2.showRevisitGuideDialogNew.5.2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).openSchema(bdpAppContext.getApplicationContext(), jumpSchema);
                        }
                    });
                    return;
                }
                BdpLogger.i("RevisitGuideUtilV2", "award popup confirm openSchema canceled!");
            }

            public static void com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialogNew$5_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC2435505 viewOnClickListenerC2435505, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialogNew$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2435505, view);
                } else {
                    OperateMonitor.onClick(view, viewOnClickListenerC2435505.getClass().getName());
                    com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialogNew$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2435505, view);
                }
            }

            public static void com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialogNew$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC2435505 viewOnClickListenerC2435505, View view) {
                String simpleName;
                viewOnClickListenerC2435505.com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialogNew$5__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC2435505.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.gu.RevisitGuideUtilV2$showRevisitGuideDialogNew$5", "com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialogNew$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new View.OnClickListener() { // from class: com.tt.miniapp.guide.RevisitGuideUtilV2.showRevisitGuideDialogNew.6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialogNew$6_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialogNew$6__onClick$___twin___(View view) {
                dismiss();
                BdpLogger.i("RevisitGuideUtilV2", "popup cancel!");
                String leftButtonDaKey = guidePopupInfo.getLeftButtonDaKey();
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                RevisitGuideUtil.INSTANCE.mpRevisitGuidancePushClick(appContext, guidePopupInfo.getConditionName(), leftButtonDaKey, z, guidePopupInfo.getGuideType(), guidePopupInfo.getAwardType(), jCurrentTimeMillis2);
                RevisitGuideService revisitGuideService = (RevisitGuideService) appContext.getService(RevisitGuideService.class);
                C2227361Bzn c2227361Bzn = new C2227361Bzn();
                GuidePopupInfo guidePopupInfo2 = guidePopupInfo;
                c2227361Bzn.LJFF = leftButtonDaKey;
                c2227361Bzn.LIZLLL = 1L;
                c2227361Bzn.LJIIJ = Long.valueOf(jCurrentTimeMillis2);
                c2227361Bzn.LIZ = guidePopupInfo2.getGuideType();
                c2227361Bzn.LIZIZ = guidePopupInfo2.getAwardType();
                c2227361Bzn.LIZJ = guidePopupInfo2.getConditionName();
                c2227361Bzn.LJ = guidePopupInfo2.getExtra();
                revisitGuideService.uploadUseInfoAfterWindowClose(false, null, c2227361Bzn);
            }

            public static void com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialogNew$6_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC2435516 viewOnClickListenerC2435516, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialogNew$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2435516, view);
                } else {
                    OperateMonitor.onClick(view, viewOnClickListenerC2435516.getClass().getName());
                    com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialogNew$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2435516, view);
                }
            }

            public static void com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialogNew$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC2435516 viewOnClickListenerC2435516, View view) {
                String simpleName;
                viewOnClickListenerC2435516.com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialogNew$6__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC2435516.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.gu.RevisitGuideUtilV2$showRevisitGuideDialogNew$6", "com_tt_miniapp_guide_RevisitGuideUtilV2$showRevisitGuideDialogNew$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        r8.setContentView(viewInflate);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(r8, new DialogInterface.OnDismissListener() { // from class: com.tt.miniapp.guide.RevisitGuideUtilV2.showRevisitGuideDialogNew.7
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                BdpLogger.i("RevisitGuideUtilV2", "popup dismiss!");
                bdpAnimationViewCreateBdpAnimationView.stop();
                ((RevisitGuideService) appContext.getService(RevisitGuideService.class)).tryShowSideBarRevisitAnimGuide(2, guidePopupInfo.getGuideType());
                callbackRun.run();
            }
        });
        final View viewInflate2 = LayoutInflater.from(currentActivity).inflate(R.layout.__res_0x7f0d24e1, (ViewGroup) null);
        final ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.nmf);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.nq6)).setText(appContext.getAppInfo().getAppName());
        viewInflate2.measure(View.MeasureSpec.makeMeasureSpec((int) UIUtils.dip2Px(currentActivity, 48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec((int) UIUtils.dip2Px(currentActivity, 53.0f), 1073741824));
        viewInflate2.layout(0, 0, viewInflate2.getMeasuredWidth(), viewInflate2.getMeasuredHeight());
        r8.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.tt.miniapp.guide.RevisitGuideUtilV2.showRevisitGuideDialogNew.8
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                bdpAnimationViewCreateBdpAnimationView.start();
                final BdpAnimationView bdpAnimationView = bdpAnimationViewCreateBdpAnimationView;
                final BdpAppContext bdpAppContext = appContext;
                final ImageView imageView2 = imageView;
                final View view = viewInflate2;
                TimonTransmit.android_view_View_postDelayed(bdpAnimationView, new Runnable() { // from class: com.tt.miniapp.guide.RevisitGuideUtilV2.showRevisitGuideDialogNew.8.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        BdpImageService bdpImageService = (BdpImageService) BdpManager.getInst().getService(BdpImageService.class);
                        String icon = bdpAppContext.getAppInfo().getIcon();
                        final BdpAnimationView bdpAnimationView2 = bdpAnimationView;
                        final ImageView imageView3 = imageView2;
                        final View view2 = view;
                        bdpImageService.getBitmap(icon, new BdpImageService.GetBitmapListener() { // from class: com.tt.miniapp.guide.RevisitGuideUtilV2.showRevisitGuideDialogNew.8.1.1
                            @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService.GetBitmapListener
                            public void consume(String url, Bitmap bitmap) {
                                Intrinsics.checkNotNullParameter(url, "url");
                                if (bitmap != null) {
                                    imageView3.setImageBitmap(RevisitGuideUtilV2.INSTANCE.roundedCornerBitmap(bitmap, UIUtils.dip2Px(bdpAnimationView2.getContext(), 8.0f)));
                                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(view2.getMeasuredWidth(), view2.getMeasuredHeight(), Bitmap.Config.RGB_565);
                                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(\n          …                        )");
                                    view2.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
                                    try {
                                        bdpAnimationView2.updateBitmap("image_4", bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                                        Result.m1866constructorimpl(Unit.INSTANCE);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.tt.m.gu.RevisitGuideUtilV2$showRevisitGuideDialogNew$8$1$1", "con15", "java/lang/Throwable", ProfileManager.VERSION);
                                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                                    }
                                }
                            }
                        });
                    }
                }, 1000L);
            }
        });
        r8.setCanceledOnTouchOutside(true);
        Window window = r8.getWindow();
        if (window != null && (attributes = window.getAttributes()) != null) {
            attributes.gravity = 80;
        }
        Window window2 = r8.getWindow();
        if (window2 != null) {
            window2.setLayout(WindowAdapterUtil.getScreenAvailableWidth(currentActivity), -2);
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(r8);
            BdpLogger.i("RevisitGuideUtilV2", "popup show!");
            RevisitGuideUtil.INSTANCE.mpRevisitGuidancePushShow(appContext, guidePopupInfo.getConditionName(), true, guidePopupInfo.getGuideType(), guidePopupInfo.getAwardType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.gu.rev9", "srev1gudine", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error when popup show,return!e=");
            sb.append(e);
            BdpLogger.i("RevisitGuideUtilV2", StringBuilderCache.release(sb));
            callbackRun.run();
        }
    }
}

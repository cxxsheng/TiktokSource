package com.tt.miniapp.guide;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.manager.SnapshotManager;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.util.PictureService;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class SideBarRevisitAnimGuideHandler {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;
    public final Lazy sp$delegate;
    public Bitmap tmpBitmap;

    public static final class Companion {
    }

    public final void clearSnapshotBitmap() {
        this.tmpBitmap = null;
    }

    private final SharedPreferences getSp() {
        return (SharedPreferences) this.sp$delegate.getValue();
    }

    private final boolean showSideBarRevisitGuide() {
        if (isShowSideBarRevisitGuide(this.appContext)) {
            BdpPool.execute(new ALambdaS878S0100000_47(this, 303));
            RevisitGuideUtilV2.INSTANCE.saveShowAwemeSideBarGuideLastTime(getSp());
            return true;
        }
        return false;
    }

    public final void saveSnapshotBitmap() {
        if (isShowSideBarRevisitGuide(this.appContext)) {
            BdpPool.execute(new ALambdaS878S0100000_47(this, 302));
        }
    }

    public final Bitmap getSnapshotBitmap() {
        AppbrandSinglePage currentPage;
        Activity currentActivity = this.appContext.getCurrentActivity();
        Bitmap pageSnapshotByPixelCopyNoCache = null;
        if (currentActivity == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) this.appContext.getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
                if (topNormalViewWindow == null || (currentPage = topNormalViewWindow.getCurrentPage()) == null) {
                    return null;
                }
                pageSnapshotByPixelCopyNoCache = ((PictureService) this.appContext.getService(PictureService.class)).getPageSnapshotByPixelCopyNoCache(currentPage, 240.0f);
                return pageSnapshotByPixelCopyNoCache;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.gu.sid2", "gsnbit", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("SideBarRevisitAnimGuideHandler", "deal with screen shot exception: ", e);
                return pageSnapshotByPixelCopyNoCache;
            }
        }
        Bitmap snapshot = SnapshotManager.getSnapshot(currentActivity, false);
        if (snapshot == null) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.setScale(0.3f, 0.3f);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(snapshot, 0, 0, snapshot.getWidth(), snapshot.getHeight(), matrix, true);
    }

    public SideBarRevisitAnimGuideHandler(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        this.sp$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS878S0100000_47(this, 304));
    }

    public final boolean isShowSideBarRevisitGuide(BdpAppContext appContext) {
        Object objCreateFailure;
        String customField;
        JSONObject bdpLog;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        List<String> sidebarRevisitGuideScene = RevisitGuideUtilV2.INSTANCE.getSidebarRevisitGuideScene(appContext);
        if (!sidebarRevisitGuideScene.isEmpty()) {
            Iterator<T> it = sidebarRevisitGuideScene.iterator();
            while (it.hasNext()) {
                try {
                    objCreateFailure = new JSONObject((String) it.next());
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.tt.m.gu.sid2", "isssidbarrev1gu", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                JSONObject jSONObject = new JSONObject();
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = jSONObject;
                }
                JSONObject jSONObject2 = (JSONObject) objCreateFailure;
                Iterator<String> itKeys = jSONObject2.keys();
                int i = 0;
                while (itKeys.hasNext()) {
                    String key = itKeys.next();
                    String string = JSONObjectProtectorUtils.getString(jSONObject2, key);
                    SchemaInfo schemeInfo = appContext.getAppInfo().getSchemeInfo();
                    String strOptString = null;
                    if (schemeInfo != null) {
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        customField = schemeInfo.getCustomField(key, "");
                    } else {
                        customField = null;
                    }
                    if (!Intrinsics.areEqual(customField, string)) {
                        SchemaInfo schemeInfo2 = appContext.getAppInfo().getSchemeInfo();
                        if (schemeInfo2 != null && (bdpLog = schemeInfo2.getBdpLog()) != null) {
                            strOptString = bdpLog.optString(key, "");
                        }
                        if (Intrinsics.areEqual(strOptString, string)) {
                        }
                    }
                    i++;
                }
                if (i != 0 && i == jSONObject2.length()) {
                    return true;
                }
            }
        } else {
            String launchFrom = appContext.getAppInfo().getLaunchFrom();
            String location = appContext.getAppInfo().getLocation();
            if (Intrinsics.areEqual(launchFrom, "feed_card") || ((Intrinsics.areEqual(launchFrom, "homepage_hot") && Intrinsics.areEqual(location, "in_video_tag")) || ((Intrinsics.areEqual(launchFrom, "homepage_fresh") && Intrinsics.areEqual(location, "in_video_tag")) || (Intrinsics.areEqual(launchFrom, "homepage_follow") && Intrinsics.areEqual(location, "in_video_tag"))))) {
                return true;
            }
        }
        return false;
    }

    public final boolean tryShowSideBarRevisitAnimGuide(int i, String dialogType) {
        Intrinsics.checkNotNullParameter(dialogType, "dialogType");
        boolean zMatchRevisitGuidanceType = RevisitGuideUtilV2.INSTANCE.matchRevisitGuidanceType(dialogType, this.appContext);
        if (i == 0) {
            return showSideBarRevisitGuide();
        }
        if (i == 1 || i != 2 || zMatchRevisitGuidanceType) {
            return false;
        }
        return showSideBarRevisitGuide();
    }
}

package com.minigame.merge.miniapp.game.more;

import X.C0J18;
import X.C0J4H;
import X.C0J4I;
import X.C0J4L;
import X.C0J4N;
import X.C0J4Q;
import X.C0J4R;
import X.C0J4X;
import X.C0J9U;
import X.C477550IhK;
import X.C488540Iz3;
import X.C490180J4b;
import X.C490470J5e;
import X.C491450J8y;
import X.C492590JDi;
import X.C496360JRv;
import X.SharedPreferencesC490270J4k;
import android.app.Activity;
import android.app.Dialog;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.minigame.merge.miniapp.game.more.common.MGDataManager;
import com.minigame.merge.miniapp.game.more.common.MGUtil;
import com.minigame.merge.miniapp.game.more.common.entity.MGMetaInfoDataEntity;
import com.minigame.merge.miniapp.game.more.v2.io.MGBoxIPCFileUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapphost.AppBrandLogger;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MoreGameManager extends ContextService<BdpAppContext> {
    public WeakReference<FragmentActivity> a;
    public volatile C0J4L b;
    public volatile C0J4I c;
    public WeakReference<FrameLayout> d;
    public volatile boolean e;
    public volatile IApiRuntime f;
    public volatile boolean mBoxEnvPreloaded;
    public volatile Runnable mBoxEnvRun;
    public WeakReference<ImageView> mImageViewRef;
    public volatile boolean mMetaReady;
    public WeakReference<View> mParentLayoutRef;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public void initOnMetaReady() {
        if (this.mMetaReady) {
            return;
        }
        C0J9U.LIZLLL(new Runnable() { // from class: X.0J4V
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                ImageView imageView;
                if (this.a.mMetaReady) {
                    return;
                }
                this.a.mMetaReady = true;
                WeakReference<ImageView> weakReference = this.a.mImageViewRef;
                if (weakReference == null) {
                    imageView = null;
                } else {
                    imageView = weakReference.get();
                }
                Object[] objArr = new Object[4];
                boolean z = false;
                objArr[0] = "initOnMetaReady: isViewReady?";
                if (imageView != null) {
                    z = true;
                }
                objArr[1] = Boolean.valueOf(z);
                objArr[2] = "isBoxEnvPreloaded?";
                objArr[3] = Boolean.valueOf(this.a.mBoxEnvPreloaded);
                AppBrandLogger.d("_MG_Mgr", objArr);
                this.a.getBoxHelper().LIZ(imageView);
            }
        }, true);
    }

    public void onBoxEnvPreloaded() {
        if (this.mBoxEnvPreloaded) {
            return;
        }
        C0J9U.LIZLLL(new Runnable() { // from class: X.0J4W
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                ImageView imageView;
                if (this.a.mBoxEnvPreloaded) {
                    return;
                }
                this.a.mBoxEnvPreloaded = true;
                WeakReference<ImageView> weakReference = this.a.mImageViewRef;
                if (weakReference == null) {
                    imageView = null;
                } else {
                    imageView = weakReference.get();
                }
                Object[] objArr = new Object[4];
                boolean z = false;
                objArr[0] = "onBoxEnvPreloaded: isViewReady?";
                if (imageView != null) {
                    z = true;
                }
                objArr[1] = Boolean.valueOf(z);
                objArr[2] = "isMetaReady?";
                objArr[3] = Boolean.valueOf(this.a.mMetaReady);
                AppBrandLogger.d("_MG_Mgr", objArr);
                this.a.getBoxHelper().LIZ(imageView);
            }
        }, true);
    }

    public C0J4I getBoxHelper() {
        if (this.c != null) {
            return this.c;
        }
        synchronized ("_MG_Mgr") {
            if (this.c != null) {
                return this.c;
            }
            C0J4I c0j4i = new C0J4I(getAppContext());
            this.c = c0j4i;
            return c0j4i;
        }
    }

    public IApiRuntimeBase getCallbackApiRuntime() {
        IApiRuntime iApiRuntime = this.f;
        if (iApiRuntime != null) {
            return iApiRuntime;
        }
        JsRuntime orNull = ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).loadJsRuntime().getOrNull();
        if (orNull == null) {
            return null;
        }
        return orNull.jsBridge.getJSCoreApiRuntime();
    }

    public C0J4L getDialogHelper() {
        if (this.b != null) {
            return this.b;
        }
        synchronized ("_MG_Mgr") {
            if (this.b != null) {
                return this.b;
            }
            C0J4L c0j4l = new C0J4L(getAppContext());
            this.b = c0j4l;
            return c0j4l;
        }
    }

    public FragmentActivity getGameActivity() {
        FragmentActivity fragmentActivity;
        WeakReference<FragmentActivity> weakReference = this.a;
        if (weakReference != null && (fragmentActivity = weakReference.get()) != null) {
            return fragmentActivity;
        }
        FragmentActivity fragmentActivity2 = (FragmentActivity) getAppContext().getCurrentActivity();
        if (fragmentActivity2 == null) {
            return null;
        }
        this.a = new WeakReference<>(fragmentActivity2);
        return fragmentActivity2;
    }

    public void initOnGameFirstPaint() {
        Runnable runnable = this.mBoxEnvRun;
        if (runnable != null) {
            BdpPool.cancelRunnable(runnable);
        }
        this.mBoxEnvRun = new Runnable() { // from class: X.0J4i
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.onBoxEnvPreloaded();
                this.a.mBoxEnvRun = null;
            }
        };
        long j = ((MGDataManager) getAppContext().getService(MGDataManager.class)).getSetting().LJJ;
        C0J9U.LIZJ(this.mBoxEnvRun, j);
        AppBrandLogger.d("_MG_Mgr", "initOnGameFirstPaint: delay", Long.valueOf(j), "ms show box entrance");
    }

    public boolean isMGOnlyDialog() {
        if (((MGDataManager) getAppContext().getService(MGDataManager.class)).getSetting().LIZJ) {
            return false;
        }
        AppBrandLogger.w("_MG_Mgr", "initBoxHelper: not isSpecialCenter");
        return true;
    }

    public void initOnGameRendered() {
        AppBrandLogger.d("_MG_Mgr", "initOnGameRendered: preload start...");
        ((MGDataManager) getAppContext().getService(MGDataManager.class)).preload();
        if (!isMGOnlyDialog()) {
            AppBrandLogger.d("_MG_Mgr", "initOnGameRendered: preload boxMoreGame");
            WeakReference<ImageView> weakReference = this.mImageViewRef;
            if (weakReference != null) {
                weakReference.get();
            }
            final C0J4I boxHelper = getBoxHelper();
            final C0J4H setting = ((MGDataManager) boxHelper.LIZJ.getService(MGDataManager.class)).getSetting();
            C0J9U.LJFF(new Runnable() { // from class: X.0J3n
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((MGDataManager) boxHelper.LIZJ.getService(MGDataManager.class)).fetchGuide().start(null);
                }
            }, ThreadPools.longIO(), true);
            C0J9U.LIZLLL(new Runnable() { // from class: X.0J4K
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("preload: bannerImg ");
                    sb.append(setting.LJI);
                    AppBrandLogger.d("_MG_B.Helper", StringBuilderCache.release(sb));
                    boxHelper.LIZIZ(setting.LJI, null, null);
                }
            }, true);
        }
    }

    public MoreGameManager(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }

    public void setCallbackApiRuntime(IApiRuntime iApiRuntime) {
        this.f = iApiRuntime;
    }

    public void initOnActivityReady(FragmentActivity fragmentActivity) {
        this.a = new WeakReference<>(fragmentActivity);
    }

    public void updateFixedEntrance(final boolean z) {
        C0J9U.LIZLLL(new Runnable() { // from class: X.0J4T
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view;
                View view2;
                View view3;
                if (z) {
                    if (!this.b.isMGOnlyDialog() && !((MGDataManager) this.b.getAppContext().getService(MGDataManager.class)).isFixedEntranceHidden()) {
                        WeakReference<View> weakReference = this.b.mParentLayoutRef;
                        if (weakReference != null && (view3 = weakReference.get()) != null) {
                            view3.setVisibility(0);
                            view3.setTag(null);
                            return;
                        }
                        return;
                    }
                    AppBrandLogger.d("_MG_Mgr", "updateFixedEntrance: onlyDialog or no Box Entrance");
                    return;
                }
                WeakReference<View> weakReference2 = this.b.mParentLayoutRef;
                if (weakReference2 != null && (view2 = weakReference2.get()) != null) {
                    view2.setVisibility(4);
                    view2.setTag(Boolean.TRUE);
                }
                C0J4X c0j4x = this.b.getBoxHelper().LIZ;
                if (c0j4x != null && (view = c0j4x.LIZJ) != null) {
                    view.setVisibility(8);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c0j4x.LIZ, c0j4x.LIZJ);
                    c0j4x.LIZJ = null;
                }
            }
        }, true);
    }

    public boolean onBackPressed(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBackPressed: exitType = ");
        sb.append(i);
        sb.append(", launchFrom=");
        sb.append(getAppContext().getAppInfo().getLaunchFrom());
        BdpLogger.i("_MG_Mgr", StringBuilderCache.release(sb));
        if ((i != 2 && i != 3 && i != 100) || !"desktop".equals(getAppContext().getAppInfo().getLaunchFrom())) {
            return false;
        }
        onV2EntranceTrigger("fixed", new C492590JDi(getCallbackApiRuntime(), ((CpApiService) getAppContext().getService(CpApiService.class)).getApiRuntime()));
        ((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).tryFinishApp(i, ExitReason.BEFORE_EXIT, "");
        return true;
    }

    public void initOnPkgInstalled(JSONArray jSONArray) {
        C0J4H setting = ((MGDataManager) getAppContext().getService(MGDataManager.class)).getSetting();
        ArrayList arrayList = new ArrayList();
        String appId = getAppContext().getAppInfo().getAppId();
        List<String> list = setting.LJIJI;
        if (list != null && !list.isEmpty()) {
            for (String str : setting.LJIJI) {
                if (!TextUtils.equals(appId, str)) {
                    arrayList.add(str);
                }
            }
        }
        if (jSONArray != null && jSONArray.length() > 0) {
            int iMin = Math.min(jSONArray.length(), setting.LJJIFFI);
            for (int i = 0; i < iMin; i++) {
                if (!TextUtils.equals(appId, jSONArray.optString(i))) {
                    arrayList.add(jSONArray.optString(i));
                }
            }
        }
        BdpLogger.d("_MG_Mgr", "onPkgInstalled: config BatchMeta");
        ((MGDataManager) getAppContext().getService(MGDataManager.class)).setAppIds(arrayList);
    }

    public void refreshBoxGuide(boolean z) {
        FrameLayout frameLayout;
        View view;
        boolean z2;
        if (!z && !this.e) {
            return;
        }
        boolean z3 = true;
        this.e = true;
        if (!isMGOnlyDialog() && !((MGDataManager) getAppContext().getService(MGDataManager.class)).isFixedEntranceHidden()) {
            WeakReference<FrameLayout> weakReference = this.d;
            ImageView imageView = null;
            if (weakReference == null) {
                frameLayout = null;
            } else {
                frameLayout = weakReference.get();
            }
            WeakReference<View> weakReference2 = this.mParentLayoutRef;
            if (weakReference2 == null) {
                view = null;
            } else {
                view = weakReference2.get();
            }
            WeakReference<ImageView> weakReference3 = this.mImageViewRef;
            if (weakReference3 != null) {
                imageView = weakReference3.get();
            }
            if (frameLayout != null && view != null && imageView != null && view.getVisibility() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            Object[] objArr = new Object[4];
            objArr[0] = "refreshBoxGuide:";
            objArr[1] = Boolean.valueOf(z2);
            objArr[2] = "view?";
            if (frameLayout == null || view == null || imageView == null) {
                z3 = false;
            }
            objArr[3] = Boolean.valueOf(z3);
            AppBrandLogger.d("_MG_Mgr", objArr);
            if (z2) {
                final C0J4I boxHelper = getBoxHelper();
                boxHelper.getClass();
                if (frameLayout != null && view != null) {
                    if (boxHelper.LIZ == null) {
                        boxHelper.LIZ = new C0J4X(boxHelper.LIZJ, frameLayout, view);
                    }
                    if (boxHelper.LIZIZ == null) {
                        boxHelper.LIZIZ = new C490180J4b(boxHelper.LIZJ, frameLayout, imageView);
                    }
                    Chain<C0J4N> chainFetchGuide = ((MGDataManager) boxHelper.LIZJ.getService(MGDataManager.class)).fetchGuide();
                    chainFetchGuide.runOnMain();
                    chainFetchGuide.onLifecycle(boxHelper.LIZJ);
                    chainFetchGuide.map((ICnCall<C0J4N, N>) new ICnCall<C0J4N, Object>() { // from class: X.0J4M
                        /* JADX WARN: Removed duplicated region for block: B:30:0x012c  */
                        /* JADX WARN: Removed duplicated region for block: B:33:0x0139  */
                        /* JADX WARN: Removed duplicated region for block: B:44:0x017a  */
                        /* JADX WARN: Removed duplicated region for block: B:47:0x0180  */
                        /* JADX WARN: Removed duplicated region for block: B:71:0x029e  */
                        /* JADX WARN: Removed duplicated region for block: B:72:0x02a2  */
                        /* JADX WARN: Removed duplicated region for block: B:80:0x02d0  */
                        /* JADX WARN: Removed duplicated region for block: B:81:0x02fa  */
                        @Override // com.bytedance.bdp.appbase.chain.ICnCall
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object call(X.C0J4N r18, com.bytedance.bdp.appbase.chain.Flow r19) throws java.lang.Exception {
                            /*
                                Method dump skipped, instructions count: 788
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C0J4M.call(java.lang.Object, com.bytedance.bdp.appbase.chain.Flow):java.lang.Object");
                        }
                    }).start();
                    return;
                }
                return;
            }
            return;
        }
        AppBrandLogger.d("_MG_Mgr", "refreshBoxGuide: onlyDialog or no Box Entrance");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onV2EntranceTrigger(String str, C492590JDi c492590JDi) {
        String str2;
        MGMetaInfoDataEntity mGMetaInfoDataEntityExtractMetaInfoData;
        int i;
        JSONObject jSONObjectOptJSONObject;
        int i2;
        MGMetaInfoDataEntity mGMetaInfoDataEntityExtractMetaInfoData2;
        int i3;
        JSONObject jSONObjectOptJSONObject2;
        int i4;
        SharedPreferencesC490270J4k sharedPreferencesC490270J4k;
        if (("fixed".equals(str) || "tips".equals(str)) && ((MGDataManager) getAppContext().getService(MGDataManager.class)).removeGuide()) {
            refreshBoxGuide(false);
        }
        if (isMGOnlyDialog()) {
            FragmentActivity gameActivity = getGameActivity();
            if (gameActivity != null) {
                onV1EntranceTrigger(gameActivity, ((MGDataManager) getAppContext().getService(MGDataManager.class)).getLaunchOptionsOrigin(), true, c492590JDi);
                return;
            }
            return;
        }
        final C0J4I boxHelper = getBoxHelper();
        if (!((MGUtil) boxHelper.LIZJ.getService(MGUtil.class)).disableClick()) {
            C0J4H setting = ((MGDataManager) boxHelper.LIZJ.getService(MGDataManager.class)).getSetting();
            MetaInfo boxMetaInfo = ((MGDataManager) boxHelper.LIZJ.getService(MGDataManager.class)).getBoxMetaInfo();
            if ("schema".equals(setting.LJIIIIZZ)) {
                String str3 = setting.LJIJ;
                if (!TextUtils.isEmpty(str3)) {
                    MGMetaInfoDataEntity mGMetaInfoDataEntityExtractMetaInfoData3 = MGUtil.extractMetaInfoData(boxHelper.LIZJ.getAppInfo().getMetaInfo(), boxHelper.LIZJ.getAppInfo().getVersionType());
                    if (mGMetaInfoDataEntityExtractMetaInfoData3 == null) {
                        BdpLogger.i("_MG_B.Helper", "current metaInfo is null");
                        return;
                    }
                    C0J4R c0j4r = new C0J4R(boxHelper.LIZJ);
                    c0j4r.LJ(Long.valueOf(System.currentTimeMillis()));
                    C0J4Q.LJFF = true;
                    C490180J4b c490180J4b = boxHelper.LIZIZ;
                    if (c490180J4b != null && c490180J4b.LIZ() && ((sharedPreferencesC490270J4k = C0J4R.LIZIZ) == null || (!sharedPreferencesC490270J4k.getBoolean("mg_in_with_bubble_before", false)))) {
                        c0j4r.LIZLLL(Boolean.TRUE);
                    }
                    c0j4r.LIZ();
                    final FragmentActivity gameActivity2 = ((MoreGameManager) boxHelper.LIZJ.getService(MoreGameManager.class)).getGameActivity();
                    String queryParameter = Uri.parse(str3).getQueryParameter("launchflag");
                    C490470J5e c490470J5e = new C490470J5e();
                    c490470J5e.LIZJ = queryParameter;
                    c490470J5e.LIZLLL = 0;
                    Activity currentActivity = boxHelper.LIZJ.getCurrentActivity();
                    if (currentActivity == null) {
                        BdpLogger.i("_MG_B.Helper", "current activity is null");
                        return;
                    }
                    C491450J8y.LJIIIZ(boxHelper.LIZJ, currentActivity, str3, c490470J5e);
                    if (c492590JDi != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("jumping to: ");
                        sb.append(str3);
                        c492590JDi.LIZIZ(0, StringBuilderCache.release(sb));
                    }
                    if (!mGMetaInfoDataEntityExtractMetaInfoData3.e) {
                        return;
                    }
                    BdpPool.postMain(boxHelper.LIZJ, 1500L, new Runnable() { // from class: X.0J4e
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            KeyEventDispatcher.Component component = gameActivity2;
                            if (component instanceof InterfaceC490260J4j) {
                                if (((InterfaceC490260J4j) component).LIZ()) {
                                    return;
                                }
                            } else if (component instanceof ActivityC489520J1n) {
                                InterfaceC489530J1o interfaceC489530J1o = ((ActivityC489520J1n) component).c;
                                if ((interfaceC489530J1o instanceof AbstractC484000Irj) && ((AbstractC484000Irj) interfaceC489530J1o).isShowingVideoAd()) {
                                    return;
                                }
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(gameActivity2, 0);
                        }
                    });
                    return;
                }
                return;
            }
            if (!TextUtils.isEmpty(setting.LJII)) {
                if ("microapp".equals(setting.LJIIIIZZ)) {
                    str2 = setting.LJII;
                } else {
                    String str4 = setting.LJII;
                    if (boxMetaInfo == null) {
                        mGMetaInfoDataEntityExtractMetaInfoData2 = new MGMetaInfoDataEntity();
                    } else {
                        mGMetaInfoDataEntityExtractMetaInfoData2 = MGUtil.extractMetaInfoData(boxMetaInfo, SchemaInfo.VersionType.current);
                    }
                    mGMetaInfoDataEntityExtractMetaInfoData2.a = str4;
                    MGMetaInfoDataEntity mGMetaInfoDataEntityExtractMetaInfoData4 = MGUtil.extractMetaInfoData(boxHelper.LIZJ.getAppInfo().getMetaInfo(), boxHelper.LIZJ.getAppInfo().getVersionType());
                    mGMetaInfoDataEntityExtractMetaInfoData2.h = str;
                    if (mGMetaInfoDataEntityExtractMetaInfoData4 == null) {
                        BdpLogger.d("_MG_B.Helper", "current or box metaInfo is null");
                        return;
                    }
                    mGMetaInfoDataEntityExtractMetaInfoData2.g = SchemaInfo.VersionType.current.name();
                    C0J4R c0j4r2 = new C0J4R(boxHelper.LIZJ);
                    c0j4r2.LJ(Long.valueOf(System.currentTimeMillis()));
                    C0J4Q.LJFF = true;
                    C490180J4b c490180J4b2 = boxHelper.LIZIZ;
                    if (c490180J4b2 != null && c490180J4b2.LIZ()) {
                        C0J4Q c0j4q = boxHelper.LIZIZ.LJFF;
                        if (c0j4q == null) {
                            c0j4q = new C0J4Q();
                        }
                        mGMetaInfoDataEntityExtractMetaInfoData2.j = c0j4q.LJ;
                        SharedPreferencesC490270J4k sharedPreferencesC490270J4k2 = C0J4R.LIZIZ;
                        if (sharedPreferencesC490270J4k2 == null) {
                            i4 = 0;
                        } else {
                            i4 = sharedPreferencesC490270J4k2.getBoolean("mg_in_with_bubble_before", false);
                        }
                        i3 = i4 ^ 1;
                        if (i3 == 1) {
                            c0j4r2.LIZLLL(Boolean.TRUE);
                        }
                    } else {
                        i3 = 0;
                    }
                    c0j4r2.LIZ();
                    JSONObject jSONObject = new JSONObject();
                    if ("grid_ad".equals(str) || "grid_cp".equals(str)) {
                        JSONObject launchOption = ((MGDataManager) boxHelper.LIZJ.getService(MGDataManager.class)).getLaunchOption(mGMetaInfoDataEntityExtractMetaInfoData2.a);
                        if (launchOption != null) {
                            jSONObjectOptJSONObject2 = launchOption.optJSONObject("extraData");
                        } else {
                            jSONObjectOptJSONObject2 = null;
                        }
                        C477550IhK c477550IhK = new C477550IhK(jSONObjectOptJSONObject2);
                        ((ArrayMap) c477550IhK.LIZIZ).put("inner_launch_from", "more_game");
                        ((ArrayMap) c477550IhK.LIZIZ).put("location", str);
                        ((ArrayMap) c477550IhK.LIZIZ).put("first_entry_with_bubble", Integer.valueOf(i3));
                        JSONObject jSONObjectLIZ = c477550IhK.LIZ();
                        C477550IhK c477550IhK2 = new C477550IhK(launchOption);
                        ((ArrayMap) c477550IhK2.LIZIZ).put("extraData", jSONObjectLIZ);
                        jSONObject = c477550IhK2.LIZ();
                    }
                    final FragmentActivity gameActivity3 = ((MoreGameManager) boxHelper.LIZJ.getService(MoreGameManager.class)).getGameActivity();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(gameActivity3, 1);
                    String strLIZ = C488540Iz3.LIZ(boxHelper.LIZJ, mGMetaInfoDataEntityExtractMetaInfoData4, mGMetaInfoDataEntityExtractMetaInfoData2, jSONObject, false, true);
                    int i5 = !MGUtil.getResFromMsg(strLIZ) ? 1 : 0;
                    if (c492590JDi != null) {
                        c492590JDi.LIZIZ(i5, strLIZ);
                    }
                    if (!mGMetaInfoDataEntityExtractMetaInfoData4.e || i5 != 0) {
                        return;
                    }
                    BdpPool.postMain(boxHelper.LIZJ, 1500L, new Runnable() { // from class: X.0J4c
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            KeyEventDispatcher.Component component = gameActivity3;
                            if (component instanceof InterfaceC490260J4j) {
                                if (((InterfaceC490260J4j) component).LIZ()) {
                                    return;
                                }
                            } else if (component instanceof ActivityC489520J1n) {
                                InterfaceC489530J1o interfaceC489530J1o = ((ActivityC489520J1n) component).c;
                                if ((interfaceC489530J1o instanceof AbstractC484000Irj) && ((AbstractC484000Irj) interfaceC489530J1o).isShowingVideoAd()) {
                                    return;
                                }
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(gameActivity3, 0);
                        }
                    });
                    return;
                }
            } else {
                str2 = "";
            }
            if (boxMetaInfo == null) {
                mGMetaInfoDataEntityExtractMetaInfoData = new MGMetaInfoDataEntity();
                mGMetaInfoDataEntityExtractMetaInfoData.a = setting.LIZIZ;
            } else {
                mGMetaInfoDataEntityExtractMetaInfoData = MGUtil.extractMetaInfoData(boxMetaInfo, SchemaInfo.VersionType.current);
            }
            if (!TextUtils.isEmpty(str2)) {
                mGMetaInfoDataEntityExtractMetaInfoData.a = str2;
            }
            MGMetaInfoDataEntity mGMetaInfoDataEntityExtractMetaInfoData5 = MGUtil.extractMetaInfoData(boxHelper.LIZJ.getAppInfo().getMetaInfo(), boxHelper.LIZJ.getAppInfo().getVersionType());
            if (mGMetaInfoDataEntityExtractMetaInfoData5 != null && mGMetaInfoDataEntityExtractMetaInfoData != null) {
                final String strBuildDelimiter = MGUtil.buildDelimiter(boxHelper.LIZJ.getService(MoreGameManager.class).getAppContext().getApplicationContext(), mGMetaInfoDataEntityExtractMetaInfoData.a);
                final String strBuildTicket = ((MGUtil) boxHelper.LIZJ.getService(MGUtil.class)).buildTicket(strBuildDelimiter);
                C0J9U.LJFF(new Runnable() { // from class: X.0J34
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        MGBoxIPCFileUtil.LIZLLL(boxHelper.LIZJ, strBuildTicket, strBuildDelimiter);
                    }
                }, ThreadPools.longIO(), true);
                mGMetaInfoDataEntityExtractMetaInfoData.g = SchemaInfo.VersionType.current.name();
                C0J4R c0j4r3 = new C0J4R(boxHelper.LIZJ);
                c0j4r3.LJ(Long.valueOf(System.currentTimeMillis()));
                C0J4Q.LJFF = true;
                C490180J4b c490180J4b3 = boxHelper.LIZIZ;
                if (c490180J4b3 != null && c490180J4b3.LIZ()) {
                    C0J4Q c0j4q2 = boxHelper.LIZIZ.LJFF;
                    if (c0j4q2 == null) {
                        c0j4q2 = new C0J4Q();
                    }
                    mGMetaInfoDataEntityExtractMetaInfoData.j = c0j4q2.LJ;
                    SharedPreferencesC490270J4k sharedPreferencesC490270J4k3 = C0J4R.LIZIZ;
                    if (sharedPreferencesC490270J4k3 == null) {
                        i2 = 0;
                    } else {
                        i2 = sharedPreferencesC490270J4k3.getBoolean("mg_in_with_bubble_before", false);
                    }
                    i = i2 ^ 1;
                    if (i == 1) {
                        c0j4r3.LIZLLL(Boolean.TRUE);
                    }
                } else {
                    i = 0;
                }
                c0j4r3.LIZ();
                JSONObject launchOption2 = ((MGDataManager) boxHelper.LIZJ.getService(MGDataManager.class)).getLaunchOption(mGMetaInfoDataEntityExtractMetaInfoData.a);
                if (launchOption2 != null) {
                    jSONObjectOptJSONObject = launchOption2.optJSONObject("extraData");
                } else {
                    jSONObjectOptJSONObject = null;
                }
                C477550IhK c477550IhK3 = new C477550IhK(jSONObjectOptJSONObject);
                ((ArrayMap) c477550IhK3.LIZIZ).put("inner_launch_from", "more_game");
                ((ArrayMap) c477550IhK3.LIZIZ).put("location", str);
                ((ArrayMap) c477550IhK3.LIZIZ).put("first_entry_with_bubble", Integer.valueOf(i));
                ((ArrayMap) c477550IhK3.LIZIZ).put("ticket", strBuildTicket);
                JSONObject jSONObjectLIZ2 = c477550IhK3.LIZ();
                final FragmentActivity gameActivity4 = ((MoreGameManager) boxHelper.LIZJ.getService(MoreGameManager.class)).getGameActivity();
                if (gameActivity4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(gameActivity4, 1);
                }
                BdpAppContext bdpAppContext = boxHelper.LIZJ;
                C477550IhK c477550IhK4 = new C477550IhK(launchOption2);
                ((ArrayMap) c477550IhK4.LIZIZ).put("extraData", jSONObjectLIZ2);
                String strLIZ2 = C488540Iz3.LIZ(bdpAppContext, mGMetaInfoDataEntityExtractMetaInfoData5, mGMetaInfoDataEntityExtractMetaInfoData, c477550IhK4.LIZ(), false, false);
                int i6 = !MGUtil.getResFromMsg(strLIZ2) ? 1 : 0;
                if (c492590JDi != null) {
                    c492590JDi.LIZIZ(i6, strLIZ2);
                }
                if (gameActivity4 == null || !mGMetaInfoDataEntityExtractMetaInfoData5.e || i6 != 0) {
                    return;
                }
                BdpPool.postMain(boxHelper.LIZJ, 1500L, new Runnable() { // from class: X.0J4d
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        KeyEventDispatcher.Component component = gameActivity4;
                        if (component instanceof InterfaceC490260J4j) {
                            if (((InterfaceC490260J4j) component).LIZ()) {
                                return;
                            }
                        } else if (component instanceof ActivityC489520J1n) {
                            InterfaceC489530J1o interfaceC489530J1o = ((ActivityC489520J1n) component).c;
                            if ((interfaceC489530J1o instanceof AbstractC484000Irj) && ((AbstractC484000Irj) interfaceC489530J1o).isShowingVideoAd()) {
                                return;
                            }
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(gameActivity4, 0);
                    }
                });
                return;
            }
            AppBrandLogger.d("_MG_B.Helper", "current or box metaInfo is null");
        }
    }

    public void initFixedView(FrameLayout frameLayout, View view, ImageView imageView) {
        AppBrandLogger.d("_MG_Mgr", "initFixedView: isMetaReady?", Boolean.valueOf(this.mMetaReady), "isBoxEnvPreloaded?", Boolean.valueOf(this.mBoxEnvPreloaded));
        this.d = new WeakReference<>(frameLayout);
        this.mParentLayoutRef = new WeakReference<>(view);
        this.mImageViewRef = new WeakReference<>(imageView);
        getBoxHelper().LIZ(imageView);
    }

    public String onV1EntranceTrigger(final FragmentActivity fragmentActivity, JSONArray jSONArray, final boolean z, final C492590JDi c492590JDi) {
        String str;
        Dialog dialog;
        if (isMGOnlyDialog()) {
            final C0J4L dialogHelper = getDialogHelper();
            if (((MGUtil) dialogHelper.LIZJ.getService(MGUtil.class)).disableClick()) {
                return MGUtil.mkMsg(false, "call too fast");
            }
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            if (!fragmentActivity.isFinishing() && supportFragmentManager != null && !supportFragmentManager.isStateSaved()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showMoreGamesDialog: ");
                sb.append(jSONArray);
                BdpLogger.d("_MG_D.Helper", StringBuilderCache.release(sb));
                if (z) {
                    str = "createMoreGamesButton";
                } else {
                    str = "showMoreGamesModal";
                }
                dialogHelper.LIZLLL = str;
                if (((MGDataManager) dialogHelper.LIZJ.getService(MGDataManager.class)).getConfigAppIdList().isEmpty()) {
                    BdpLogger.d("_MG_D.Helper", "showMoreGamesDialog：empty config.");
                    dialogHelper.LIZIZ(fragmentActivity, c492590JDi);
                    return MGUtil.mkMsg(false, "empty config");
                }
                ((MGDataManager) dialogHelper.LIZJ.getService(MGDataManager.class)).initLaunchOptions(jSONArray);
                if (((MGDataManager) dialogHelper.LIZJ.getService(MGDataManager.class)).getConfigAppIdListRequestFinish()) {
                    AppBrandLogger.d("_MG_D.Helper", "showMoreGamesDialog: meta is ready");
                    return dialogHelper.LIZLLL(fragmentActivity, z, c492590JDi);
                }
                WeakReference<Dialog> weakReference = dialogHelper.LIZIZ;
                if (weakReference != null && (dialog = weakReference.get()) != null && dialog.isShowing()) {
                    return MGUtil.mkMsg(false, "repeat requesting meta");
                }
                final Dialog loadingDialog = ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).getLoadingDialog(fragmentActivity, C496360JRv.LJIIJJI(R.string.__res_0x7f1158d9));
                if (loadingDialog != null) {
                    loadingDialog.setCancelable(true);
                    loadingDialog.setCanceledOnTouchOutside(false);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(loadingDialog);
                    dialogHelper.LIZIZ = new WeakReference<>(loadingDialog);
                }
                BdpLogger.d("_MG_D.Helper", "showMoreGamesDialog: request meta again");
                Chain<List<C0J18>> chainFetchDialogRecData = ((MGDataManager) dialogHelper.LIZJ.getService(MGDataManager.class)).fetchDialogRecData();
                chainFetchDialogRecData.runOnMain();
                chainFetchDialogRecData.onLifecycle(dialogHelper.LIZJ);
                chainFetchDialogRecData.map((ICnCall<List<C0J18>, N>) new ICnCall<List<C0J18>, Object>() { // from class: X.0J4Y
                    @Override // com.bytedance.bdp.appbase.chain.ICnCall
                    public final Object call(List<C0J18> list, Flow flow) {
                        if (list != null) {
                            BdpLogger.d("_MG_D.Helper", "showMoreGamesDialog: re requestAllData succeed.");
                            Dialog dialog2 = loadingDialog;
                            if (dialog2 != null && dialog2.isShowing()) {
                                loadingDialog.dismiss();
                            }
                            dialogHelper.LIZLLL(fragmentActivity, z, c492590JDi);
                            return null;
                        }
                        BdpLogger.d("_MG_D.Helper", "showMoreGamesDialog: re requestAllData failed.");
                        Dialog dialog3 = loadingDialog;
                        if (dialog3 == null || !dialog3.isShowing()) {
                            return null;
                        }
                        loadingDialog.dismiss();
                        return null;
                    }
                }).start(null);
                return MGUtil.mkMsg(true, "requesting meta");
            }
            return MGUtil.mkMsg(false, "activity destroyed");
        }
        ((MGDataManager) getAppContext().getService(MGDataManager.class)).initLaunchOptions(jSONArray);
        onV2EntranceTrigger("define", c492590JDi);
        return MGUtil.mkMsg(true, "jumping to game center");
    }
}

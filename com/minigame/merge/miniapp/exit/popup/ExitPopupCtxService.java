package com.minigame.merge.miniapp.exit.popup;

import X.C0HV1;
import X.C0JBS;
import X.C0JBX;
import X.C0JJ3;
import X.C472780IZd;
import X.C492020JBd;
import X.C492230JBy;
import X.C496360JRv;
import X.InterfaceC492010JBc;
import X.InterfaceC492130JBo;
import X.SharedPreferencesC490270J4k;
import X.SharedPreferencesEditorC490300J4n;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.helper.AlertDialogHelper;
import com.bytedance.minigame.merge.appbase.interaction.util.InteractionSdkKt;
import com.bytedance.minigame.merge.appbase.service.protocol.permission.PermissionService;
import com.bytedance.minigame.merge.appbase.service.protocol.subscribe.entity.SubscribeMsgError;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.exit.popup.ExitPopupCtxService;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.minigame.merge.miniapp.subscribe.SubscribeMsgService;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapphost.AppBrandLogger;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class ExitPopupCtxService extends ContextService<BdpAppContext> {
    public static final C492020JBd Companion = new Object() { // from class: X.0JBd
    };
    public final String TAG;
    public C0JBS a;
    public boolean b;
    public List<C492230JBy> queryList;
    public String sPreloadImage;
    public int subMainSwitch;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExitPopupCtxService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "ExitPopupCtxService";
        this.queryList = new ArrayList();
        this.subMainSwitch = 3;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0JBS] */
    public boolean onBackPressed(final int i) {
        Activity currentActivity;
        boolean z;
        if (3 == i) {
            return false;
        }
        JSONObject jSONObjectLIZLLL = C472780IZd.LIZLLL("mg_exit_popup");
        if ((jSONObjectLIZLLL != null && jSONObjectLIZLLL.optBoolean("isExitPopupAndroidSupport", false)) || (currentActivity = getAppContext().getCurrentActivity()) == null || currentActivity.isFinishing() || currentActivity.isDestroyed() || this.b) {
            return false;
        }
        if (this.a == null) {
            SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
            if (schemeInfo != null && InteractionSdkKt.openGameUseInteractionSdk(schemeInfo)) {
                z = true;
            } else {
                z = false;
            }
            final BdpAppContext appContext = getAppContext();
            ?? r2 = new C0JBX(appContext, i) { // from class: X.0JBS
                public final BdpAppContext LIZ;
                public final int LIZIZ;
                public final ArrayList<InterfaceC492010JBc> LIZJ;
                public int LIZLLL;

                @Override // X.C0JBX
                public final int LIZ() {
                    return this.LIZIZ;
                }

                @Override // X.C0JBX
                public final BdpAppContext getContext() {
                    return this.LIZ;
                }

                @Override // X.C0JBX
                public final boolean process() {
                    if (this.LIZLLL >= this.LIZJ.size() || ((PermissionService) this.LIZ.getService(PermissionService.class)).enableTeenMode()) {
                        return false;
                    }
                    InterfaceC492010JBc interfaceC492010JBc = this.LIZJ.get(this.LIZLLL);
                    Intrinsics.checkNotNullExpressionValue(interfaceC492010JBc, "interceptors[index]");
                    this.LIZLLL++;
                    return interfaceC492010JBc.LIZ(this);
                }

                public final void LIZIZ(InterfaceC492010JBc interceptor) {
                    Intrinsics.checkNotNullParameter(interceptor, "interceptor");
                    this.LIZJ.add(interceptor);
                }

                {
                    Intrinsics.checkNotNullParameter(appContext, "bdpAppContext");
                    this.LIZ = appContext;
                    this.LIZIZ = i;
                    this.LIZJ = new ArrayList<>();
                }
            };
            this.a = r2;
            if (z) {
                r2.LIZIZ(new RetrieveInterceptor(this.sPreloadImage));
            } else {
                r2.LIZIZ(new NoticeTaskExitInterceptor(getAppContext()));
                C0JBS c0jbs = this.a;
                if (c0jbs != null) {
                    c0jbs.LIZIZ(new RetrieveInterceptor(this.sPreloadImage));
                }
                C0JBS c0jbs2 = this.a;
                if (c0jbs2 != null) {
                    final int i2 = this.subMainSwitch;
                    final List<C492230JBy> list = this.queryList;
                    c0jbs2.LIZIZ(new InterfaceC492010JBc(i2, list) { // from class: X.0JBU
                        public final int LIZ;
                        public final List<C492230JBy> LIZIZ;
                        public final int LIZJ;
                        public BdpAppContext LIZLLL;

                        /* JADX WARN: Removed duplicated region for block: B:24:0x0061  */
                        @Override // X.InterfaceC492010JBc
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final boolean LIZ(X.C0JBX r15) throws java.security.NoSuchAlgorithmException {
                            /*
                                Method dump skipped, instructions count: 342
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C0JBU.LIZ(X.0JBX):boolean");
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            Intrinsics.checkNotNullParameter(list, "queryList");
                            this.LIZ = i2;
                            this.LIZIZ = list;
                            this.LIZJ = 3;
                        }
                    });
                }
                C0JBS c0jbs3 = this.a;
                if (c0jbs3 != null) {
                    c0jbs3.LIZIZ(new ShortCutPopupInterceptor());
                }
            }
            this.b = true;
        }
        C0JBS c0jbs4 = this.a;
        if (c0jbs4 != null) {
            return c0jbs4.process();
        }
        return false;
    }

    public boolean recordLoginTime(BdpAppContext bdpAppContext) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        C0JJ3 hostClientUserInfo = ((UserInfoManager) bdpAppContext.getService(UserInfoManager.class)).getHostClientUserInfo();
        if (!hostClientUserInfo.LJFF) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferencesC490270J4k sharedPreferencesC490270J4kLIZJ = SharedPreferencesC490270J4k.LIZJ(bdpAppContext.getApplicationContext(), "mgl_subcribe_popup");
        if (sharedPreferencesC490270J4kLIZJ == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hostClientUserInfo.LJI);
        sb.append("subscribecurtime");
        String strLIZIZ = C0HV1.LIZIZ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(hostClientUserInfo.LJI);
        sb2.append("subscribelasttime");
        String strLIZIZ2 = C0HV1.LIZIZ(StringBuilderCache.release(sb2));
        long j = sharedPreferencesC490270J4kLIZJ.getLong(strLIZIZ, 0L);
        SharedPreferences.Editor editorEdit = sharedPreferencesC490270J4kLIZJ.edit();
        Intrinsics.checkNotNullExpressionValue(editorEdit, "sp.edit()");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-DD");
        if (simpleDateFormat.format(Long.valueOf(j)).equals(simpleDateFormat.format(Long.valueOf(jCurrentTimeMillis)))) {
            return true;
        }
        SharedPreferencesEditorC490300J4n sharedPreferencesEditorC490300J4n = (SharedPreferencesEditorC490300J4n) editorEdit;
        sharedPreferencesEditorC490300J4n.putLong(strLIZIZ2, j);
        sharedPreferencesEditorC490300J4n.apply();
        sharedPreferencesEditorC490300J4n.putLong(strLIZIZ, jCurrentTimeMillis);
        sharedPreferencesEditorC490300J4n.apply();
        return true;
    }

    public boolean preload(Context context, BdpAppContext bdpAppContext) {
        JSONObject jSONObjectOptJSONObject;
        final String strOptString;
        JSONObject jSONObjectOptJSONObject2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        ((SubscribeMsgService) bdpAppContext.getService(SubscribeMsgService.class)).querySubscriptionsOnline(new InterfaceC492130JBo() { // from class: X.0JBV
            @Override // X.InterfaceC492130JBo
            public void LIZJ(String errMsg) {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                BdpLogger.d("SubscribeInterceptor", "onNetworkError");
            }

            @Override // X.InterfaceC492130JBo
            public void onInternalError(String errMsg) {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                BdpLogger.d("SubscribeInterceptor", "onInternalError");
            }

            @Override // X.InterfaceC492130JBo
            public final void LIZ(int i, List<C492230JBy> list) {
                if (list != null) {
                    this.LIZ.queryList = list;
                }
                this.LIZ.subMainSwitch = i;
            }

            @Override // X.InterfaceC492130JBo
            public void LIZIZ(SubscribeMsgError errorType, String errMsg) {
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                BdpLogger.d("SubscribeInterceptor", "onServerError");
            }
        });
        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions("https://lf9-mg-developer.dailygn.com/obj/minigame-developer-public/static/images/exit_popup/mgl_m_recommend_background3.png");
        bdpLoadImageOptions.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: X.0JBY
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
            public final void onFail(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
            public final void onSuccess() {
            }
        });
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).prefetchImage(bdpAppContext.getCurrentActivity(), bdpLoadImageOptions);
        BdpLoadImageOptions bdpLoadImageOptions2 = new BdpLoadImageOptions("https://lf9-mg-developer.dailygn.com/obj/minigame-developer-public/static/images/exit_popup/mgl_m_subcribe_background.png");
        bdpLoadImageOptions2.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: X.0JBZ
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
            public final void onFail(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
            public final void onSuccess() {
            }
        });
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).prefetchImage(bdpAppContext.getCurrentActivity(), bdpLoadImageOptions2);
        JSONObject jSONObjectLIZLLL = C472780IZd.LIZLLL(GameSettings.MGL_EXIT_POPUP_CONFIG.toString());
        if (jSONObjectLIZLLL == null || (jSONObjectOptJSONObject = jSONObjectLIZLLL.optJSONObject("exit_popup_revisit_education")) == null || !jSONObjectOptJSONObject.optBoolean("open", true)) {
            return false;
        }
        RetrieveGameDialog.Companion.getClass();
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ(GameSettings.MGL_REVISIT_GUIDE_VIEW_CONFIG.toString());
        if (jSONObjectLIZIZ != null && (jSONObjectOptJSONObject2 = jSONObjectLIZIZ.optJSONObject("exit_popup")) != null) {
            strOptString = jSONObjectOptJSONObject2.optString("image_url");
        } else {
            strOptString = null;
        }
        Resources resources = ResUtils.getResources();
        float dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.__res_0x7f0707b7);
        float dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.__res_0x7f0707b6);
        int[] adjustWidthAndHeight = AlertDialogHelper.getAdjustWidthAndHeight(context, true);
        float fLIZIZ = (dimensionPixelSize2 / dimensionPixelSize) * C496360JRv.LIZIZ(adjustWidthAndHeight[0]);
        float fLIZIZ2 = C496360JRv.LIZIZ(adjustWidthAndHeight[0]);
        final ImageView imageView = new ImageView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new FrameLayout.LayoutParams((int) fLIZIZ2, (int) fLIZIZ));
        AppBrandLogger.d(this.TAG, "retrieve window: preload start.");
        try {
            BdpLoadImageOptions bdpLoadImageOptions3 = new BdpLoadImageOptions(strOptString);
            bdpLoadImageOptions3.placeholder(new ColorDrawable(0));
            bdpLoadImageOptions3.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: X.0JB6
                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                public final void onSuccess() {
                    ExitPopupCtxService exitPopupCtxService = this.LIZ;
                    exitPopupCtxService.sPreloadImage = strOptString;
                    String str = exitPopupCtxService.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("retrieve window: preload: succeed.");
                    sb.append(imageView.hashCode());
                    AppBrandLogger.d(str, StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                public final void onFail(Exception e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    ExitPopupCtxService exitPopupCtxService = this.LIZ;
                    exitPopupCtxService.sPreloadImage = null;
                    String str = exitPopupCtxService.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("retrieve window: preload: failed.");
                    sb.append(imageView.hashCode());
                    AppBrandLogger.d(str, StringBuilderCache.release(sb));
                }
            });
            bdpLoadImageOptions3.into(imageView);
            ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(context, bdpLoadImageOptions3);
            return true;
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.exi1.po.exi6", "pre", "java/lang/RuntimeException", ProfileManager.VERSION);
            AppBrandLogger.eWithThrowable(this.TAG, "retrieve window: preload error", e);
            return true;
        }
    }
}

package kotlin.jvm.internal;

import X.C0XNL;
import X.C496940JUb;
import X.C496950JUc;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.media.BdpChooseMediaCallback;
import com.bytedance.bdp.appbase.media.BdpMediaEntity;
import com.bytedance.bdp.appbase.media.BdpMediaService;
import com.bytedance.bdp.appbase.media.chooser.view.ChooseMediaMenuDialog;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetRequest;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.route.contextservice.RouterService;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.appbase.service.protocol.media.ImageService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.image.BdpAlbumConfig;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.miniapp.webviewpage.independent.jsbridge.FeedBackJsBridge;
import com.ss.android.ugc.aweme.miniapp.webviewpage.independent.jsbridge.FeedBackJsBridge$chooseImage$callback$1;
import com.ss.android.ugc.aweme.miniapp.webviewpage.independent.media.MediaSelector;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.permission.AuthorizeConfig;
import com.tt.miniapp.permission.PermissionSettingActivity;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS60S0301000_11 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS60S0301000_11 aLambdaS60S0301000_11) {
        View viewCreatePermissionView = ((PermissionSettingActivity) aLambdaS60S0301000_11.l2).createPermissionView((LinearLayout) aLambdaS60S0301000_11.l1, (PermissionSettingActivity.Companion.PermissionData) aLambdaS60S0301000_11.l0);
        if (viewCreatePermissionView != null) {
            PermissionSettingActivity permissionSettingActivity = (PermissionSettingActivity) aLambdaS60S0301000_11.l2;
            LinearLayout linearLayout = (LinearLayout) aLambdaS60S0301000_11.l1;
            permissionSettingActivity.addPermissionViewWithPriority(linearLayout, viewCreatePermissionView, aLambdaS60S0301000_11.i3);
            if (!permissionSettingActivity.mHasHostPermission) {
                permissionSettingActivity.mHasHostPermission = true;
                LinearLayout linearLayout2 = permissionSettingActivity.permissionRoot;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("permissionRoot");
                    linearLayout2 = null;
                }
                linearLayout2.addView(linearLayout, 0);
            }
        }
        ((PermissionSettingActivity) aLambdaS60S0301000_11.l2).updatePermissionView();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r12v1, types: [com.bytedance.bdp.appbase.media.BdpChooseMediaCallback, com.ss.android.ugc.aweme.miniapp.webviewpage.independent.media.MediaSelector$chooseImages$bdpChooseMediaCallback$1] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS60S0301000_11 aLambdaS60S0301000_11) {
        boolean z;
        boolean z2;
        String str;
        MediaSelector mediaSelector = MediaSelector.LIZ;
        final Activity activity = ((FeedBackJsBridge) aLambdaS60S0301000_11.l2).LIZ;
        int i = aLambdaS60S0301000_11.i3;
        final BdpAlbumConfig config = (BdpAlbumConfig) aLambdaS60S0301000_11.l1;
        final FeedBackJsBridge$chooseImage$callback$1 callback = (FeedBackJsBridge$chooseImage$callback$1) aLambdaS60S0301000_11.l0;
        mediaSelector.getClass();
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (activity == null) {
            callback.onFailed(3, "Can't get current activity.");
        } else {
            if ((i & 2) > 0) {
                z = true;
            } else {
                z = false;
            }
            if ((i & 1) > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            final ?? r12 = new BdpChooseMediaCallback() { // from class: com.ss.android.ugc.aweme.miniapp.webviewpage.independent.media.MediaSelector$chooseImages$bdpChooseMediaCallback$1
                @Override // com.bytedance.bdp.appbase.media.BdpChooseMediaCallback
                public final void onCancel() {
                    callback.onFailed(7, "Canceled");
                }

                @Override // com.bytedance.bdp.appbase.media.BdpChooseMediaCallback
                public final void onSuccess(List<BdpMediaEntity> list) {
                    if (list != null && (!list.isEmpty())) {
                        ArrayList arrayList = new ArrayList(list.size());
                        for (BdpMediaEntity bdpMediaEntity : list) {
                            arrayList.add(new com.bytedance.bdp.appbase.service.protocol.media.entity.BdpMediaEntity(bdpMediaEntity.path, bdpMediaEntity.name, bdpMediaEntity.time, bdpMediaEntity.mediaType, bdpMediaEntity.size, bdpMediaEntity.id, bdpMediaEntity.parentDir, bdpMediaEntity.isOriginal));
                        }
                        callback.onSucceed(arrayList);
                        return;
                    }
                    callback.onFailed(7, "Canceled");
                }

                @Override // com.bytedance.bdp.appbase.media.BdpChooseMediaCallback
                public final void onFail(Integer num, String str2) {
                    ImageService.ResultCallback<List<com.bytedance.bdp.appbase.service.protocol.media.entity.BdpMediaEntity>> resultCallback = callback;
                    if (str2 == null) {
                        str2 = "unknown error";
                    }
                    resultCallback.onFailed(3, str2);
                }
            };
            if (z2) {
                if (!z) {
                    MediaSelector.LIZ(activity, "android.permission.CAMERA", new MediaSelector.IOnPermissionRequest() { // from class: com.ss.android.ugc.aweme.miniapp.webviewpage.independent.media.MediaSelector$chooseImages$1
                        @Override // com.ss.android.ugc.aweme.miniapp.webviewpage.independent.media.MediaSelector.IOnPermissionRequest
                        public final void LIZIZ() {
                            ((BdpMediaService) BdpManager.getInst().getService(BdpMediaService.class)).openImageCapture(activity, r12);
                        }

                        @Override // com.ss.android.ugc.aweme.miniapp.webviewpage.independent.media.MediaSelector.IOnPermissionRequest
                        public final void LIZ(List<BdpPermissionResult> permissions) {
                            Intrinsics.checkNotNullParameter(permissions, "permissions");
                            callback.onFailed(3, "camera permission auth deny.");
                        }
                    });
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ChooseMediaMenuDialog(activity, 100, config.getSelectMaxCount(), 0, z, z2, config.getMode(), r12));
                }
            } else if (z) {
                if (Build.VERSION.SDK_INT >= 33 && activity.getApplicationInfo().targetSdkVersion >= 33) {
                    str = "android.permission.READ_MEDIA_IMAGES";
                } else {
                    str = "android.permission.READ_EXTERNAL_STORAGE";
                }
                MediaSelector.LIZ(activity, str, new MediaSelector.IOnPermissionRequest() { // from class: com.ss.android.ugc.aweme.miniapp.webviewpage.independent.media.MediaSelector$chooseImages$2
                    @Override // com.ss.android.ugc.aweme.miniapp.webviewpage.independent.media.MediaSelector.IOnPermissionRequest
                    public final void LIZIZ() {
                        BdpAlbumConfig.Builder builder = new BdpAlbumConfig.Builder(config);
                        builder.setPickMediaType(100);
                        ((BdpMediaService) BdpManager.getInst().getService(BdpMediaService.class)).startMediaPickActivity(activity, builder.build(), r12);
                    }

                    @Override // com.ss.android.ugc.aweme.miniapp.webviewpage.independent.media.MediaSelector.IOnPermissionRequest
                    public final void LIZ(List<BdpPermissionResult> permissions) {
                        Intrinsics.checkNotNullParameter(permissions, "permissions");
                        callback.onFailed(3, "read_external_storage permission auth deny.");
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS60S0301000_11 aLambdaS60S0301000_11) {
        View viewCreatePermissionView = ((PermissionSettingActivity) aLambdaS60S0301000_11.l2).createPermissionView((LinearLayout) aLambdaS60S0301000_11.l0, (PermissionSettingActivity.Companion.PermissionData) aLambdaS60S0301000_11.l1);
        if (viewCreatePermissionView != null) {
            final PermissionSettingActivity permissionSettingActivity = (PermissionSettingActivity) aLambdaS60S0301000_11.l2;
            LinearLayout linearLayout = (LinearLayout) aLambdaS60S0301000_11.l0;
            int i = aLambdaS60S0301000_11.i3;
            final PermissionSettingActivity.Companion.PermissionData permissionData = (PermissionSettingActivity.Companion.PermissionData) aLambdaS60S0301000_11.l1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCreatePermissionView, new View.OnClickListener() { // from class: com.tt.miniapp.permission.PermissionSettingActivity$createShowDouyinOpenAuthView$1$1$1$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_permission_PermissionSettingActivity$createShowDouyinOpenAuthView$1$1$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public final void com_tt_miniapp_permission_PermissionSettingActivity$createShowDouyinOpenAuthView$1$1$1$1__onClick$___twin___(View view) {
                    String schema;
                    AuthorizeConfig.SubPagePermissionConfig subPage;
                    try {
                        BdpAppContext bdpAppContext = permissionSettingActivity.appContext;
                        BdpAppContext bdpAppContext2 = null;
                        if (bdpAppContext == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("appContext");
                            bdpAppContext = null;
                        }
                        String userId = ((HostInfoService) bdpAppContext.getService(HostInfoService.class)).getHostAppUserInfo().getUserId();
                        AuthorizeConfig authorizeConfig = permissionSettingActivity.authorizeConfig;
                        if (authorizeConfig == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("authorizeConfig");
                            authorizeConfig = null;
                        }
                        AuthorizeConfig.PermissionConfig permissionConfig = authorizeConfig.getPermissionConfig(permissionData.getPermissionScope());
                        if (permissionConfig != null && (subPage = permissionConfig.getSubPage()) != null) {
                            schema = subPage.getSchema();
                        } else {
                            schema = null;
                        }
                        Uri.Builder builderBuildUpon = Uri.parse(schema).buildUpon();
                        BdpAppContext bdpAppContext3 = permissionSettingActivity.appContext;
                        if (bdpAppContext3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("appContext");
                            bdpAppContext3 = null;
                        }
                        Uri uri = builderBuildUpon.appendQueryParameter("client_key", bdpAppContext3.getAppInfo().getAppId()).appendQueryParameter("uid", userId).build();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("open schema:");
                        sb.append(schema);
                        BdpLogger.d("PermissionSettingActivity", StringBuilderCache.release(sb));
                        Intrinsics.checkNotNullExpressionValue(uri, "uri");
                        RouterService.OpenSchemaEntity openSchemaEntity = new RouterService.OpenSchemaEntity(uri, true, false);
                        BdpAppContext bdpAppContext4 = permissionSettingActivity.appContext;
                        if (bdpAppContext4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("appContext");
                        } else {
                            bdpAppContext2 = bdpAppContext4;
                        }
                        ((RouterService) bdpAppContext2.getService(RouterService.class)).openSchema(openSchemaEntity, permissionSettingActivity.getOpenSchemaListener());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.per.PermissionSettingActivity$createShowDouyinOpenAuthView$1$1$1$1", "com_tt_miniapp_permission_PermissionSettingActivity$createShowDouyinOpenAuthView$1$1$1$1__onClick$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("PermissionSettingActivity", e);
                    }
                }

                public static void com_tt_miniapp_permission_PermissionSettingActivity$createShowDouyinOpenAuthView$1$1$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(PermissionSettingActivity$createShowDouyinOpenAuthView$1$1$1$1 permissionSettingActivity$createShowDouyinOpenAuthView$1$1$1$1, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_permission_PermissionSettingActivity$createShowDouyinOpenAuthView$1$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(permissionSettingActivity$createShowDouyinOpenAuthView$1$1$1$1, view);
                    } else {
                        OperateMonitor.onClick(view, permissionSettingActivity$createShowDouyinOpenAuthView$1$1$1$1.getClass().getName());
                        com_tt_miniapp_permission_PermissionSettingActivity$createShowDouyinOpenAuthView$1$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(permissionSettingActivity$createShowDouyinOpenAuthView$1$1$1$1, view);
                    }
                }

                public static void com_tt_miniapp_permission_PermissionSettingActivity$createShowDouyinOpenAuthView$1$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(PermissionSettingActivity$createShowDouyinOpenAuthView$1$1$1$1 permissionSettingActivity$createShowDouyinOpenAuthView$1$1$1$1, View view) {
                    String simpleName;
                    permissionSettingActivity$createShowDouyinOpenAuthView$1$1$1$1.com_tt_miniapp_permission_PermissionSettingActivity$createShowDouyinOpenAuthView$1$1$1$1__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(permissionSettingActivity$createShowDouyinOpenAuthView$1$1$1$1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.tt.m.per.PermissionSettingActivity$createShowDouyinOpenAuthView$1$1$1$1", "com_tt_miniapp_permission_PermissionSettingActivity$createShowDouyinOpenAuthView$1$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            permissionSettingActivity.addPermissionViewWithPriority(linearLayout, viewCreatePermissionView, i);
            if (!permissionSettingActivity.mHasHostPermission) {
                permissionSettingActivity.mHasHostPermission = true;
                LinearLayout linearLayout2 = permissionSettingActivity.permissionRoot;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("permissionRoot");
                    linearLayout2 = null;
                }
                linearLayout2.addView(linearLayout, 0);
            }
        }
        ((PermissionSettingActivity) aLambdaS60S0301000_11.l2).updatePermissionView();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS60S0301000_11 aLambdaS60S0301000_11) {
        View viewCreatePermissionView;
        PermissionSettingActivity permissionSettingActivity = (PermissionSettingActivity) aLambdaS60S0301000_11.l2;
        if (!permissionSettingActivity.mHasCacheLifeServicePermission && (viewCreatePermissionView = permissionSettingActivity.createPermissionView((LinearLayout) aLambdaS60S0301000_11.l1, (PermissionSettingActivity.Companion.PermissionData) aLambdaS60S0301000_11.l0)) != null) {
            PermissionSettingActivity permissionSettingActivity2 = (PermissionSettingActivity) aLambdaS60S0301000_11.l2;
            LinearLayout linearLayout = (LinearLayout) aLambdaS60S0301000_11.l1;
            int i = aLambdaS60S0301000_11.i3;
            permissionSettingActivity2.mHasCacheLifeServicePermission = true;
            permissionSettingActivity2.addPermissionViewWithPriority(linearLayout, viewCreatePermissionView, i);
            if (!permissionSettingActivity2.mHasHostPermission) {
                permissionSettingActivity2.mHasHostPermission = true;
                LinearLayout linearLayout2 = permissionSettingActivity2.permissionRoot;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("permissionRoot");
                    linearLayout2 = null;
                }
                linearLayout2.addView(linearLayout, 0);
            }
        }
        ((PermissionSettingActivity) aLambdaS60S0301000_11.l2).updatePermissionView();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS60S0301000_11 r8) {
        /*
            java.lang.Object r0 = r8.l0
            X.0JUb r0 = (X.C496940JUb) r0
            java.lang.Integer r0 = r0.LIZ
            r5 = 0
            r4 = 1
            if (r0 == 0) goto L9c
            java.lang.Object r1 = r8.l2
            X.0JUc r1 = (X.C496950JUc) r1
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r3 = r0.intValue()
            r1.getClass()
            kotlin.Lazy r0 = com.bytedance.bdp.cpapi.impl.handler.media.image.BdpChooseImageHelper.LIZ
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r1.LIZ
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            java.lang.String r2 = r0.getAppId()
            if (r2 == 0) goto L8f
            int r0 = r2.length()
            if (r0 == 0) goto L8f
            kotlin.Lazy r0 = com.bytedance.bdp.cpapi.impl.handler.media.image.BdpChooseImageHelper.LIZIZ
            java.lang.Object r1 = r0.getValue()
            org.json.JSONObject r1 = (org.json.JSONObject) r1
            kotlin.Lazy r0 = com.bytedance.bdp.cpapi.impl.handler.media.image.BdpChooseImageHelper.LIZJ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r1 == 0) goto L46
            int r0 = r1.optInt(r2, r0)
        L46:
            if (r3 <= 0) goto L9c
            if (r3 <= r0) goto L4b
            r3 = r0
        L4b:
            com.bytedance.bdp.serviceapi.defaults.image.BdpAlbumConfig$Builder r2 = new com.bytedance.bdp.serviceapi.defaults.image.BdpAlbumConfig$Builder
            r2.<init>()
            java.lang.Object r0 = r8.l1
            org.json.JSONArray r0 = (org.json.JSONArray) r0
            if (r0 == 0) goto La9
            int r0 = r0.length()
            if (r0 <= 0) goto La9
            java.lang.Object r0 = r8.l1
            org.json.JSONArray r0 = (org.json.JSONArray) r0
            int r7 = r0.length()
            r6 = 0
        L65:
            if (r5 >= r7) goto L9f
            java.lang.Object r0 = r8.l1
            org.json.JSONArray r0 = (org.json.JSONArray) r0
            java.lang.Object r1 = r0.get(r5)
            java.lang.String r0 = "original"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L7c
            r6 = r6 | 1
        L79:
            int r5 = r5 + 1
            goto L65
        L7c:
            java.lang.Object r0 = r8.l1
            org.json.JSONArray r0 = (org.json.JSONArray) r0
            java.lang.Object r1 = r0.get(r5)
            java.lang.String r0 = "compressed"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L79
            r6 = r6 | 2
            goto L79
        L8f:
            kotlin.Lazy r0 = com.bytedance.bdp.cpapi.impl.handler.media.image.BdpChooseImageHelper.LIZJ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            goto L46
        L9c:
            r3 = 9
            goto L4b
        L9f:
            if (r6 == r4) goto Ld6
            r0 = 3
            if (r6 == r0) goto Ld0
            com.bytedance.bdp.serviceapi.defaults.image.AlbumMode r0 = com.bytedance.bdp.serviceapi.defaults.image.AlbumMode.CHOICE_COMPRESS
            r2.setAlbumMode(r0)
        La9:
            r2.setSelectMaxCount(r3)
            java.lang.Object r0 = r8.l2
            X.0JUc r0 = (X.C496950JUc) r0
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r0.LIZ
            java.lang.Class<com.bytedance.bdp.appbase.service.protocol.media.ImageService> r0 = com.bytedance.bdp.appbase.service.protocol.media.ImageService.class
            com.bytedance.bdp.appbase.context.service.ContextService r4 = r1.getService(r0)
            com.bytedance.bdp.appbase.service.protocol.media.ImageService r4 = (com.bytedance.bdp.appbase.service.protocol.media.ImageService) r4
            int r3 = r8.i3
            com.bytedance.bdp.serviceapi.defaults.image.BdpAlbumConfig r2 = r2.build()
            X.0JUX r1 = new X.0JUX
            java.lang.Object r0 = r8.l2
            X.0JUc r0 = (X.C496950JUc) r0
            r1.<init>()
            r0 = 0
            r4.chooseImages(r0, r3, r2, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Ld0:
            com.bytedance.bdp.serviceapi.defaults.image.AlbumMode r0 = com.bytedance.bdp.serviceapi.defaults.image.AlbumMode.CHOICE_OPTIONAL
            r2.setAlbumMode(r0)
            goto La9
        Ld6:
            com.bytedance.bdp.serviceapi.defaults.image.AlbumMode r0 = com.bytedance.bdp.serviceapi.defaults.image.AlbumMode.CHOICE_ORIGIN
            r2.setAlbumMode(r0)
            goto La9
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS60S0301000_11.invoke$0(kotlin.jvm.internal.ALambdaS60S0301000_11):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS60S0301000_11 aLambdaS60S0301000_11) {
        JSONArray jSONArrayOptJSONArray;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://security.snssdk.com/safe_info/user/get/authorization/?client_key=");
        BdpAppContext bdpAppContext = ((PermissionSettingActivity) aLambdaS60S0301000_11.l2).mAppContext;
        Intrinsics.checkNotNull(bdpAppContext);
        sb.append(bdpAppContext.getAppInfo().getAppId());
        BdpNetRequest.Builder builder = new BdpNetRequest.Builder(((PermissionSettingActivity) aLambdaS60S0301000_11.l2).mAppContext, StringBuilderCache.release(sb), BdpFromSource.merge);
        builder.addHostCommonParams(true);
        builder.get();
        BdpNetRequest bdpNetRequestBuild = builder.build();
        BdpNetworkManager.Companion companion = BdpNetworkManager.Companion;
        Context applicationContext = ((PermissionSettingActivity) aLambdaS60S0301000_11.l2).getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        String strStringBody = companion.with(applicationContext).newCall(bdpNetRequestBuild).execute().stringBody();
        if (TextUtils.isEmpty(strStringBody)) {
            BdpLogger.e("PermissionSettingActivity", "response is null");
        } else {
            try {
                JSONObject jSONObject = new JSONObject(strStringBody);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                int iOptInt = jSONObject.optInt("error_code", 0);
                if (jSONObjectOptJSONObject != null && iOptInt == 0) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("authorize");
                    if (jSONObjectOptJSONObject2 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("scopes")) != null) {
                        if (jSONArrayOptJSONArray.length() > 0) {
                            BdpPool.postMain(new ALambdaS60S0301000_11((PermissionSettingActivity) aLambdaS60S0301000_11.l2, (LinearLayout) aLambdaS60S0301000_11.l0, (PermissionSettingActivity.Companion.PermissionData) aLambdaS60S0301000_11.l1, aLambdaS60S0301000_11.i3, 2));
                        }
                    } else {
                        BdpLogger.i("PermissionSettingActivity", "request authorize scopes is null response:", strStringBody);
                    }
                } else {
                    BdpLogger.e("PermissionSettingActivity", "request user authorization data fail response:", strStringBody);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.per.PermissionSettingActivity$createShowDouyinOpenAuthView$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("PermissionSettingActivity", "parse request data fail e:", e);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS60S0301000_11(C496940JUb c496940JUb, C496950JUc c496950JUc, JSONArray jSONArray, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = c496940JUb;
        this.l2 = c496950JUc;
        this.l1 = jSONArray;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS60S0301000_11(FeedBackJsBridge feedBackJsBridge, int i, BdpAlbumConfig bdpAlbumConfig, FeedBackJsBridge$chooseImage$callback$1 feedBackJsBridge$chooseImage$callback$1, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = feedBackJsBridge;
        this.i3 = i;
        this.l1 = bdpAlbumConfig;
        this.l0 = feedBackJsBridge$chooseImage$callback$1;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS60S0301000_11(com.tt.miniapp.permission.PermissionSettingActivity r3, android.widget.LinearLayout r4, com.tt.miniapp.permission.PermissionSettingActivity.Companion.PermissionData r5, int r6, int r7) {
        /*
            r2 = this;
            r2.$t = r7
            switch(r7) {
                case 2: goto L13;
                case 3: goto L13;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.l2 = r3
            r1.l1 = r4
            r1.l0 = r5
            r1.i3 = r6
            r0 = 0
        Lf:
            r1.<init>(r0)
            return
        L13:
            r1 = r2
            r1.l2 = r3
            r1.l0 = r4
            r1.l1 = r5
            r1.i3 = r6
            r0 = 0
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS60S0301000_11.<init>(com.tt.miniapp.permission.PermissionSettingActivity, android.widget.LinearLayout, com.tt.miniapp.permission.PermissionSettingActivity$Companion$PermissionData, int, int):void");
    }
}

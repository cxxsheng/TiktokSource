package com.ss.android.ugc.aweme.external.ui;

import X.C0RXU;
import X.C0RZF;
import X.C0RZI;
import X.C0TRM;
import X.C2268221DjV;
import X.C368470EPy;
import X.C420420GTt;
import X.C422890GbM;
import X.C430240GnD;
import X.C432620Gr3;
import X.C434060GtN;
import X.C434200Gtb;
import X.C676810QZw;
import X.C756900Tfp;
import X.InterfaceC433860Gt3;
import X.InterfaceC434190Gta;
import X.InterfaceC497690JWy;
import X.InterfaceC545460LKr;
import X.InterfaceC757120TgB;
import X.InterfaceC765020Tsv;
import Y.ACallableS396S0100000_9;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import androidx.fragment.app.Fragment;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.mediapublic.NLEPlayerPublic;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublic;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.NoteEnterAlbumActivityAction;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.jumper.RecordServiceAIGCJumperBuilder;
import com.ss.android.ugc.aweme.ecommerce.ECommerceRecordPermissionActivity;
import com.ss.android.ugc.aweme.external.ui.RecordServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.mvtheme.cutsame.CutSameParams;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.external.ui.AICreationStickerInfo;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.external.ui.StickerDownloadConfig;
import com.ss.android.ugc.aweme.services.video.VideoRecordEntranceServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.mvtemplate.choosemedia.RecordServiceEnterAlbumAction;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.teen.TeenRecordActivity;
import com.ss.android.ugc.aweme.tools.cutsamemv.imuse.TemplateMonitor;
import com.ss.android.ugc.aweme.tools.mvtemplate.ImuseTemplateEntranceService;
import com.ss.android.ugc.aweme.tools.mvtemplate.MvChooseMediaEntranceService;
import com.ss.android.ugc.aweme.tools.mvtemplate.MvThemeData;
import com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameTemplateLogicPresenter;
import com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameThemeUtils;
import com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.singlelogic.SingleLogicPresenter;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.xemoji.record.XmojiFaceRecordPermissionActivity;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.creative.RecordInspireModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticContextModel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS283S0300000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS89S0400000_9;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes2.dex */
public final class RecordServiceImpl extends RecordServiceBaseImpl {
    public CutSameTemplateLogicPresenter LIZJ;

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final InterfaceC545460LKr createLocalChooseMediaController() {
        return new C434200Gtb();
    }

    @Override // com.ss.android.ugc.aweme.external.ui.RecordServiceBaseImpl, com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void cancelCutSame() {
        INLEPlayer iNLEPlayerLJIIIIZZ;
        INLEPlayer iNLEPlayerLJIIIIZZ2;
        CutSameTemplateLogicPresenter cutSameTemplateLogicPresenter = this.LIZJ;
        if (cutSameTemplateLogicPresenter != null) {
            cutSameTemplateLogicPresenter.LIZ = true;
            SingleLogicPresenter singleLogicPresenter = cutSameTemplateLogicPresenter.LIZIZ;
            if (singleLogicPresenter != null) {
                singleLogicPresenter.h = true;
                if (singleLogicPresenter.g == 1003) {
                    NLEMediaSessionPublic nLEMediaSessionPublic = singleLogicPresenter.b;
                    if (nLEMediaSessionPublic != null && (iNLEPlayerLJIIIIZZ2 = nLEMediaSessionPublic.LJIIIIZZ()) != null) {
                        ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ2).stop();
                    }
                    NLEMediaSessionPublic nLEMediaSessionPublic2 = singleLogicPresenter.b;
                    if (nLEMediaSessionPublic2 != null && (iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic2.LJIIIIZZ()) != null) {
                        ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).prepare();
                    }
                }
                singleLogicPresenter.f = null;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void setAllowCameraReopen(boolean z) {
        C0RZI.LIZ = z;
    }

    public static Activity LJIIJ(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextThemeWrapper) {
            ContextWrapper contextWrapper = (ContextWrapper) context;
            if (contextWrapper.getBaseContext() instanceof Activity) {
                Context baseContext = contextWrapper.getBaseContext();
                Intrinsics.checkNotNull(baseContext, "null cannot be cast to non-null type android.app.Activity");
                return (Activity) baseContext;
            }
        }
        return AppMonitor.INSTANCE.getCurrentActivity();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startTeenRecord(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) TeenRecordActivity.class);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startChooseMedia(final Context context, final RecordConfig config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Intent intentBasicIntent = basicIntent(config);
        C0TRM.LJIIIIZZ(intentBasicIntent);
        final ShortVideoContext shortVideoContextLIZIZ = C0RXU.LIZIZ(intentBasicIntent);
        Intrinsics.checkNotNullExpressionValue(shortVideoContextLIZIZ, "createFromIntent(...)");
        C434060GtN.LIZ(LJIIJ(context), new InterfaceC433860Gt3() { // from class: X.0GtU
            @Override // X.InterfaceC433860Gt3
            public final void LIZ() {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1166c4, context);
            }

            @Override // X.InterfaceC433860Gt3
            public final void LIZIZ() {
                RecordServiceImpl recordServiceImpl = this.LIZ;
                Context context2 = context;
                recordServiceImpl.getClass();
                Activity activityLJIIJ = RecordServiceImpl.LJIIJ(context2);
                if (activityLJIIJ != null) {
                    ShortVideoContext shortVideoContext = shortVideoContextLIZIZ;
                    RecordConfig recordConfig = config;
                    C0RK2 c0rk2 = C0RK2.LIZ;
                    RecordServiceEnterAlbumAction recordServiceEnterAlbumAction = new RecordServiceEnterAlbumAction(activityLJIIJ, shortVideoContext, recordConfig.getAvAlbumConfig(), recordConfig.getEnterFrom());
                    c0rk2.getClass();
                    recordServiceEnterAlbumAction.LIZ();
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startChooseMediaByXiguaLongVideo(final Context context, final RecordConfig config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).asyncService(context, "", new IExternalService.ServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.external.ui.RecordServiceImpl.startChooseMediaByXiguaLongVideo.1
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                boolean zIsLogin;
                InterfaceC497690JWy accountService;
                Intrinsics.checkNotNullParameter(service, "service");
                if (CreativeLoginDSLKt.LJIIIIZZ()) {
                    Context context2 = context;
                    RecordServiceImpl recordServiceImpl = this;
                    RecordConfig recordConfig = config;
                    InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
                    if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
                        zIsLogin = accountService.isLogin();
                    } else {
                        zIsLogin = false;
                    }
                    CreativeLoginDSLKt.LIZJ(CreativeLoginDSLKt.LJ(new C420420GTt(zIsLogin), new C430240GnD(context2, "", "schema_xigua_long_video", 8)), new ALambdaS283S0300000_9(context2, recordServiceImpl, recordConfig, 6));
                    return;
                }
                Context context3 = context;
                Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type android.app.Activity");
                MvChooseMediaEntranceService.LIZJ((Activity) context3, this.basicIntent(config), config);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startXEmojiFaceRecord(Context context, Bundle argus) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(argus, "argus");
        Intent intent = new Intent(context, (Class<?>) XmojiFaceRecordPermissionActivity.class);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        intent.putExtras(argus);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startXiguaVideoManager(final Context context, final RecordConfig config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).asyncService(context, "", new IExternalService.ServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.external.ui.RecordServiceImpl.startXiguaVideoManager.1
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                boolean zIsLogin;
                InterfaceC497690JWy accountService;
                Intrinsics.checkNotNullParameter(service, "service");
                if (CreativeLoginDSLKt.LJIIIIZZ()) {
                    Context context2 = context;
                    RecordServiceImpl recordServiceImpl = this;
                    RecordConfig recordConfig = config;
                    InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
                    if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
                        zIsLogin = accountService.isLogin();
                    } else {
                        zIsLogin = false;
                    }
                    CreativeLoginDSLKt.LIZJ(CreativeLoginDSLKt.LJ(new C420420GTt(zIsLogin), new C430240GnD(context2, "", "schema_xigua_long_video_manager", 8)), new ALambdaS283S0300000_9(context2, recordServiceImpl, recordConfig, 7));
                    return;
                }
                C0RZF c0rzfLIZ = C756900Tfp.LIZ();
                Context context3 = context;
                Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type android.app.Activity");
                c0rzfLIZ.LJJIJ((Activity) context3, this.basicIntent(config));
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startTemplateChooseMedia(Activity activity, String mvId, RecordConfig config) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mvId, "mvId");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ.LJI(null, false);
        Intent intentBasicIntent = basicIntent(config);
        ALambdaS939S0100000_2 aLambdaS939S0100000_2 = new ALambdaS939S0100000_2(activity, 31);
        Bundle extras = intentBasicIntent.getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        ImuseTemplateEntranceService.LJ(activity, mvId, extras, aLambdaS939S0100000_2);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startTemplateDetailActivity(Activity activity, String mvId, RecordConfig config) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mvId, "mvId");
        Intrinsics.checkNotNullParameter(config, "config");
        Intent intentBasicIntent = basicIntent(config);
        ALambdaS939S0100000_2 aLambdaS939S0100000_2 = new ALambdaS939S0100000_2(activity, 32);
        Bundle extras = intentBasicIntent.getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        ImuseTemplateEntranceService.LJI(activity, mvId, extras, aLambdaS939S0100000_2);
    }

    public final void LJIIIZ(Context context, RecordConfig recordConfig, StickerDownloadConfig stickerDownloadConfig) {
        C368470EPy c368470EPy;
        Integer type = stickerDownloadConfig.getType();
        int iIntValue = 1;
        if (type != null && 14 == type.intValue()) {
            c368470EPy = new C368470EPy(Long.parseLong(stickerDownloadConfig.getStickerId()), 1);
        } else {
            c368470EPy = new C368470EPy(Long.parseLong(stickerDownloadConfig.getStickerId()), 0);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(c368470EPy);
        Integer templateSource = stickerDownloadConfig.getTemplateSource();
        if (templateSource != null) {
            iIntValue = templateSource.intValue();
        } else if (stickerDownloadConfig.getEnterFromType() != 10004) {
            iIntValue = 0;
        }
        C432620Gr3.LIZ(arrayList, iIntValue, false, new ALambdaS89S0400000_9(this, context, recordConfig, stickerDownloadConfig, 3), new ALambdaS482S0200000_9(this, stickerDownloadConfig, 30));
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startRecordMV(final Context context, final RecordConfig config, final StickerDownloadConfig stickerDownloadConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(stickerDownloadConfig, "stickerDownloadConfig");
        if (!TextUtils.isEmpty(stickerDownloadConfig.getStickerId())) {
            Integer type = stickerDownloadConfig.getType();
            if (type != null) {
                if (type.intValue() == 13) {
                    if (Intrinsics.areEqual(config.getReuseForMvChallenge(), Boolean.TRUE) || (stickerDownloadConfig.getEnterFromType() == 10007 && config.getMvTemplateStyleType() != 1)) {
                        LJIIIZ(context, config, stickerDownloadConfig);
                        return;
                    } else {
                        final long jUptimeMillis = SystemClock.uptimeMillis();
                        RecordServiceBaseImpl.LIZLLL(context, stickerDownloadConfig, new IFetchEffectListener() { // from class: X.0GrD
                            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                            public final void onStart(Effect effect) {
                            }

                            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                            public final void onSuccess(Effect effect) {
                                String id;
                                final Effect effect2 = effect;
                                this.getClass();
                                String musicId = null;
                                if (effect2 != null && effect2.getUnzipPath() != null) {
                                    String unzipPath = effect2.getUnzipPath();
                                    if (FileUtils.LIZJ(unzipPath) && VEUtils.checkMVResourceIntegrity(unzipPath) == 0) {
                                        Intent intentBasicIntent = this.basicIntent(config);
                                        Function0<Unit> onSuccess = stickerDownloadConfig.getOnSuccess();
                                        if (onSuccess != null) {
                                            onSuccess.invoke();
                                        }
                                        this.LIZ.LJI(null, false);
                                        final Context context2 = context;
                                        final Bundle extras = intentBasicIntent.getExtras();
                                        if (extras == null) {
                                            extras = new Bundle();
                                        }
                                        stickerDownloadConfig.getEnterFromType();
                                        Intrinsics.checkNotNullParameter(context2, "context");
                                        Intent intent = new Intent();
                                        intent.putExtras(extras);
                                        C0TRM.LJIIIIZZ(intent);
                                        Parcelable parcelableCreateShortVideoContextFromIntent = C2268221DjV.LIZ().LJIILLIIL().createShortVideoContextFromIntent(intent);
                                        Intrinsics.checkNotNull(parcelableCreateShortVideoContextFromIntent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.ShortVideoContext");
                                        final ShortVideoContext shortVideoContext = (ShortVideoContext) parcelableCreateShortVideoContextFromIntent;
                                        final Bundle bundleLIZ = MvChooseMediaEntranceService.LIZ(extras);
                                        shortVideoContext.e6 = "feed_mv_detail";
                                        RecordPresetResource recordPresetResource = shortVideoContext.L1;
                                        if (recordPresetResource != null) {
                                            musicId = recordPresetResource.getMusicId();
                                        }
                                        shortVideoContext.d = musicId;
                                        if (effect2 == null || (id = effect2.getId()) == null) {
                                            id = "";
                                        }
                                        MvChooseMediaEntranceService.LIZIZ(shortVideoContext, id);
                                        final Context contextLIZ = C430610Gno.LIZ(context2);
                                        if (contextLIZ == null) {
                                            contextLIZ = context2;
                                        }
                                        C434060GtN.LIZ(contextLIZ, new InterfaceC433860Gt3() { // from class: X.0GrV
                                            @Override // X.InterfaceC433860Gt3
                                            public final void LIZ() {
                                                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1166c4, context2.getApplicationContext());
                                            }

                                            /* JADX WARN: Multi-variable type inference failed */
                                            @Override // X.InterfaceC433860Gt3
                                            public final void LIZIZ() {
                                                String str;
                                                if ((contextLIZ instanceof Activity) && effect2 != null) {
                                                    MvThemeData mvThemeData = new MvThemeData();
                                                    mvThemeData.LJFF(effect2);
                                                    Bundle bundle = extras;
                                                    if (bundle != null && (bundle.containsKey("challenge_id") || bundle.containsKey("av_challenge_list"))) {
                                                        ArrayList<String> arrayList = new ArrayList<>();
                                                        Object obj = bundle.get("challenge_id");
                                                        if ((obj instanceof String) && obj != null) {
                                                            arrayList.add(obj);
                                                        }
                                                        Object obj2 = bundle.get("av_challenge_list");
                                                        if ((obj2 instanceof String) && (str = (String) obj2) != null && !StringsKt__StringsKt.isBlank(str)) {
                                                            arrayList.addAll(new Regex(Constants.ACCEPT_TIME_SEPARATOR_SP).split(str, 0));
                                                        }
                                                        mvThemeData.x = arrayList;
                                                    }
                                                    C433890Gt6.LIZ((Activity) contextLIZ, mvThemeData, shortVideoContext, bundleLIZ);
                                                }
                                            }
                                        });
                                        TemplateMonitor.LIZ.LJIIIIZZ(stickerDownloadConfig.getStickerId(), SystemClock.uptimeMillis() - jUptimeMillis, true, 0, "");
                                        return;
                                    }
                                }
                                Task.callInBackground(new ACallableS396S0100000_9(effect2, 5));
                                onFail(effect2, new ExceptionResult(new Exception("isLegal return false")));
                            }

                            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                            public final void onFail(Effect effect, ExceptionResult e) {
                                Intrinsics.checkNotNullParameter(e, "e");
                                Function1<Integer, Unit> onFail = stickerDownloadConfig.getOnFail();
                                if (onFail != null) {
                                    onFail.invoke(Integer.valueOf(e.getErrorCode()));
                                }
                                TemplateMonitor.LIZ.LJIIIIZZ(stickerDownloadConfig.getStickerId(), SystemClock.uptimeMillis() - jUptimeMillis, false, Integer.valueOf(e.getErrorCode()), e.getMsg());
                            }
                        });
                        return;
                    }
                }
                if (type.intValue() == 14) {
                    LJIIIZ(context, config, stickerDownloadConfig);
                    return;
                }
            }
            RecordServiceBaseImpl.LIZLLL(context, stickerDownloadConfig, new IFetchEffectListener(this) { // from class: X.0GrF
                public final /* synthetic */ RecordServiceImpl LIZIZ;

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect) {
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect) {
                    Effect effect2 = effect;
                    Intent intentBasicIntent = this.LIZIZ.basicIntent(config);
                    if (effect2 != null) {
                        intentBasicIntent.putExtra("reuse_mvtheme_enter", true);
                        intentBasicIntent.putExtra("extra_bind_mv_id", effect2.getEffectId());
                        intentBasicIntent.putExtra("first_sticker", (Parcelable) effect2);
                    }
                    Function0<Unit> onSuccess = stickerDownloadConfig.getOnSuccess();
                    if (onSuccess != null) {
                        onSuccess.invoke();
                    }
                    this.LIZIZ.LIZ.LJI(null, false);
                    C701580RXd.LIZ = null;
                    VideoRecordEntranceServiceImpl.Companion.getINSTANCE().startToolPermissionActivity(context, intentBasicIntent);
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect, ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    Function1<Integer, Unit> onFail = stickerDownloadConfig.getOnFail();
                    if (onFail != null) {
                        onFail.invoke(Integer.valueOf(e.getErrorCode()));
                    }
                }

                {
                    this.LIZIZ = this;
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0GtX] */
    /* JADX WARN: Type inference failed for: r10v0, types: [X.0GtZ] */
    @Override // com.ss.android.ugc.aweme.external.ui.RecordServiceBaseImpl, com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startCutSame(Activity activity, CutSameParams cutSameParams, final InterfaceC434190Gta interfaceC434190Gta) {
        if (activity != null && !activity.isFinishing()) {
            if (cutSameParams != null && !TextUtils.isEmpty(cutSameParams.a) && !TextUtils.isEmpty(cutSameParams.b)) {
                if (C676810QZw.LIZ(cutSameParams.d) && cutSameParams.c == 1002) {
                    if (interfaceC434190Gta != null) {
                        interfaceC434190Gta.onError(-1009, "input path list not valid");
                        return;
                    }
                    return;
                }
                CutSameTemplateLogicPresenter cutSameTemplateLogicPresenter = new CutSameTemplateLogicPresenter();
                this.LIZJ = cutSameTemplateLogicPresenter;
                cutSameTemplateLogicPresenter.LIZJ = cutSameParams.b;
                Bundle bundle = cutSameParams.f;
                if (bundle != null) {
                    cutSameTemplateLogicPresenter.LJ = bundle;
                }
                cutSameTemplateLogicPresenter.LIZLLL = cutSameParams.e;
                int i = cutSameParams.c;
                if (i == 1002) {
                    cutSameTemplateLogicPresenter.LJFF(activity, cutSameParams.a, cutSameParams.d, bundle.getString("last_group_id"), new InterfaceC757120TgB() { // from class: X.0GtZ
                        @Override // X.InterfaceC757120TgB
                        public final void onProgress(int i2) {
                            InterfaceC434190Gta interfaceC434190Gta2 = interfaceC434190Gta;
                            if (interfaceC434190Gta2 != null) {
                                interfaceC434190Gta2.onProgress(i2);
                            }
                        }

                        @Override // X.InterfaceC757120TgB
                        public final void onSuccess(String str) {
                            InterfaceC434190Gta interfaceC434190Gta2 = interfaceC434190Gta;
                            if (interfaceC434190Gta2 != null) {
                                interfaceC434190Gta2.onSuccess(str);
                            }
                        }

                        @Override // X.InterfaceC757120TgB
                        public final void onError(int i2, String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            InterfaceC434190Gta interfaceC434190Gta2 = interfaceC434190Gta;
                            if (interfaceC434190Gta2 != null) {
                                interfaceC434190Gta2.onError(i2, msg);
                            }
                        }
                    });
                    return;
                } else {
                    if (i != 1001) {
                        return;
                    }
                    cutSameTemplateLogicPresenter.LJ(activity, cutSameParams.a, bundle.getString("last_group_id"), new InterfaceC757120TgB() { // from class: X.0GtX
                        @Override // X.InterfaceC757120TgB
                        public final void onProgress(int i2) {
                        }

                        @Override // X.InterfaceC757120TgB
                        public final void onSuccess(String str) {
                            InterfaceC434190Gta interfaceC434190Gta2 = interfaceC434190Gta;
                            if (interfaceC434190Gta2 != null) {
                                interfaceC434190Gta2.onSuccess(str);
                            }
                        }

                        @Override // X.InterfaceC757120TgB
                        public final void onError(int i2, String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            InterfaceC434190Gta interfaceC434190Gta2 = interfaceC434190Gta;
                            if (interfaceC434190Gta2 != null) {
                                interfaceC434190Gta2.onError(i2, msg);
                            }
                        }
                    });
                    return;
                }
            }
            if (interfaceC434190Gta != null) {
                interfaceC434190Gta.onError(-1009, "template id or enterfrom not valid");
                return;
            }
            return;
        }
        if (interfaceC434190Gta != null) {
            interfaceC434190Gta.onError(-1009, "activity not valid");
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void recordActivityResult(Activity activity, int i, int i2, Intent intent) {
        CutSameThemeUtils.LIZ.getClass();
        CutSameThemeUtils.LIZ(activity, i, i2, intent, CutSameThemeUtils.LIZIZ, CutSameThemeUtils.LIZJ);
        CutSameThemeUtils.LIZJ(activity, i, intent, CutSameThemeUtils.LIZIZ, CutSameThemeUtils.LIZJ);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startNoteImageTemplate(Activity context, Effect effect, String str, RecordConfig recordConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        new NoteEnterAlbumActivityAction(context, effect, str, null, recordConfig, null, 40).LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startNotePixelTemplate(Activity activity, String id, PixelPlasticContextModel contextModel, HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(contextModel, "contextModel");
        new C422890GbM(activity, id, contextModel, map).LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startNoteImageTemplate(Activity context, Effect effect, String str, Creation creation) {
        Intrinsics.checkNotNullParameter(context, "context");
        new NoteEnterAlbumActivityAction(context, effect, str, null, null, creation, 24).LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startRecordAndChooseMediaFromGallery(Activity activity, int i, int i2, int i3, int i4, int i5, String str, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intent = new Intent(activity, (Class<?>) ECommerceRecordPermissionActivity.class);
        intent.putExtra("params.shooting.pick.image.count", i2);
        intent.putExtra("params.shooting.pick.video.count", i3);
        intent.putExtra("params.video.evaluation.scene", i4);
        intent.putExtra("params.shooting.feature.flag", i5);
        intent.putExtra("params.shooting.tips", str);
        intent.putExtra("prefer_camera_type", z);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, i);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void getCutSameIntent(Activity activity, String templateId, int i, int i2, String lastGroupId, String creationId, Function1<? super Intent, Unit> function1, final Function1<? super Integer, Unit> function12) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(lastGroupId, "lastGroupId");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        if (activity != null && !activity.isFinishing()) {
            if (TextUtils.isEmpty(templateId)) {
                if (function12 != null) {
                    function12.invoke(-1009);
                    return;
                }
                return;
            }
            this.LIZJ = new CutSameTemplateLogicPresenter();
            Bundle bundle = new Bundle();
            bundle.putInt("template_source", i2);
            CutSameTemplateLogicPresenter cutSameTemplateLogicPresenter = this.LIZJ;
            if (cutSameTemplateLogicPresenter != null) {
                cutSameTemplateLogicPresenter.LJ = bundle;
                cutSameTemplateLogicPresenter.LIZIZ(activity, templateId, i, i2, lastGroupId, creationId, new ALambdaS893S0100000_9((Function1) function1, 166), new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.external.ui.RecordServiceImpl.getCutSameIntent.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                        int iIntValue = num.intValue();
                        Function1<Integer, Unit> function13 = function12;
                        if (function13 != null) {
                            function13.invoke(Integer.valueOf(iIntValue));
                        }
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            return;
        }
        if (function12 != null) {
            function12.invoke(-1009);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startRecordAndChooseMediaFromGalleryUseFragment(Fragment fragment, int i, int i2, int i3, int i4, int i5, String str, boolean z, String str2, Boolean bool, Boolean bool2) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intent intent = new Intent(fragment.getContext(), (Class<?>) ECommerceRecordPermissionActivity.class);
        intent.putExtra("params.shooting.pick.image.count", i2);
        intent.putExtra("params.shooting.pick.video.count", i3);
        intent.putExtra("params.video.evaluation.scene", i4);
        intent.putExtra("params.shooting.feature.flag", i5);
        intent.putExtra("params.shooting.tips", str);
        intent.putExtra("prefer_camera_type", z);
        intent.putExtra("track_params", str2);
        intent.putExtra("is_from_comment_scene", bool);
        intent.putExtra("block_album", bool2);
        fragment.startActivityForResult(intent, i);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startAICreationPage(Activity context, Creation creation, AICreationModel aiCreationModel, String aiEnterFrom, RecordInspireModel recordInspireModel, boolean z, boolean z2, Aweme aweme, Map<String, String> map, List<String> loraInspireCoverUrl, String str, Map<String, ? extends Object> map2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creation, "creation");
        Intrinsics.checkNotNullParameter(aiCreationModel, "aiCreationModel");
        Intrinsics.checkNotNullParameter(aiEnterFrom, "aiEnterFrom");
        Intrinsics.checkNotNullParameter(loraInspireCoverUrl, "loraInspireCoverUrl");
        RecordServiceAIGCJumperBuilder.LIZ(context, creation, aiCreationModel, aiEnterFrom, recordInspireModel, z, z2, aweme, map, loraInspireCoverUrl, str, map2);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final Creation buildCreationForAIGC(String enterFrom, String shootWay, String shootEnterFrom, String str, String str2, Integer num, String str3, String str4, String str5, String str6, String str7, InteractStickerStruct interactStickerStruct, AICreationStickerInfo aICreationStickerInfo) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(shootEnterFrom, "shootEnterFrom");
        return RecordServiceAIGCJumperBuilder.LIZIZ(enterFrom, shootWay, shootEnterFrom, str, str2, num, str3, str4, str5, str6, str7, interactStickerStruct, aICreationStickerInfo);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    @Deprecated(message = "", replaceWith = @ReplaceWith(expression = "startAICreationPage & buildCreationForAIGC", imports = {}))
    public final void startAiCreationPage(Activity context, AICreationModel aiCreationModel, String enterFrom, String shootWay, String shootEnterFrom, String aiEnterFrom, String str, String str2, Integer num, String str3, String str4, RecordInspireModel recordInspireModel, String str5, String str6, String str7, boolean z, InteractStickerStruct interactStickerStruct, boolean z2, AICreationStickerInfo aICreationStickerInfo, Aweme aweme, Map<String, String> map, Creation creation, List<String> loraInspireCoverUrl, String str8, Map<String, ? extends Object> map2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aiCreationModel, "aiCreationModel");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(shootEnterFrom, "shootEnterFrom");
        Intrinsics.checkNotNullParameter(aiEnterFrom, "aiEnterFrom");
        Intrinsics.checkNotNullParameter(loraInspireCoverUrl, "loraInspireCoverUrl");
        IRecordService.DefaultImpls.startAICreationPage$default(this, context, buildCreationForAIGC(enterFrom, shootWay, shootEnterFrom, str, str2, num, str3, str4, str5, str6, str7, interactStickerStruct, aICreationStickerInfo), aiCreationModel, aiEnterFrom, recordInspireModel, z, z2, aweme, map, null, str8, map2, 512, null);
    }
}

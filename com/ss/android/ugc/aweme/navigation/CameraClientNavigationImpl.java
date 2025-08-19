package com.ss.android.ugc.aweme.navigation;

import X.C01ZR;
import X.C02D8;
import X.C0R65;
import X.C0RZF;
import X.C0RZI;
import X.C0S9H;
import X.C0SB9;
import X.C0SDW;
import X.C0TDB;
import X.C0TJX;
import X.C1898460zOT;
import X.C1FEY;
import X.C1FEZ;
import X.C1FTD;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C421870GZi;
import X.C701690RXo;
import X.C708040RjD;
import X.C717980RzF;
import X.C747830TFa;
import X.C753190TZq;
import X.C754840TcV;
import X.C765560Ttn;
import X.InterfaceC2276261DwT;
import Y.AActionS202S0300000_16;
import Y.AConsumerS105S0100000_18;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope;
import com.ss.android.ugc.aweme.applet.publish.AppletEditInfoResponse;
import com.ss.android.ugc.aweme.applet.publish.AppletPublishModifyApi;
import com.ss.android.ugc.aweme.applet.publish.XiguaPublishActivity;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.experiment.CreationModelExperiment;
import com.ss.android.ugc.aweme.infoSticker.customsticker.activity.CustomStickerPreviewActivity;
import com.ss.android.ugc.aweme.live.ILiveHostOuterService;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.main.MainActivity;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.property.ToolVideoRecordFragment;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.aweme.publish.PublishPageAnimation;
import com.ss.android.ugc.aweme.shortvideo.AVApiImpl;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.cut.VECutVideoActivity;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditImportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.mob.PublishEnterMobKt;
import com.ss.android.ugc.aweme.shortvideo.model.ShortVideoCommonParams;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.publish.RealStartPublishServiceFrom;
import com.ss.android.ugc.aweme.shortvideo.publish.SmartCompileModelSetting;
import com.ss.android.ugc.aweme.shortvideo.publish.entrance.ShortCutPublishEntrance;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishActivity;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoPublishActivity;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordNewActivity;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordPermissionActivity;
import com.ss.android.ugc.aweme.shortvideo.ui.common.PublishActivity;
import com.ss.android.ugc.aweme.shortvideo.ui.scan.ScanNewActivity;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.singlecreation.SCreationPageTag;
import com.ss.android.ugc.aweme.tools.draft.service.DraftMobService;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.DraftBoxActivity;
import com.ss.android.ugc.aweme.tools.infini.core.EditPageLauncher;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.VideoCutActivity;
import com.ss.android.ugc.aweme.videomanage.XGWorksManageActivity;
import com.ss.android.ugc.dynamic.ui.DynamicVideoRecordActivity;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.text.util.TextUtil;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import com.ss.android.ugc.tools.utils.EnterOldEditPageMarker;
import com.ss.ugc.aweme.creative.BeautyModel;
import com.ss.ugc.aweme.creative.PublishModel;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS12S0410000_17;
import kotlin.jvm.internal.ALambdaS21S0000100_16;
import kotlin.jvm.internal.ALambdaS26S0010000_16;
import kotlin.jvm.internal.ALambdaS69S0201000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public final class CameraClientNavigationImpl implements C0RZF {
    @Override // X.C0RZF
    public final void LJIILLIIL(C753190TZq launcherParams) {
        Intrinsics.checkNotNullParameter(launcherParams, "launcherParams");
        EditPageLauncher.LIZIZ(launcherParams);
    }

    @Override // X.C0RZF
    public final void LJJIIJZLJL(boolean z) {
        PerfStepMonitor perfStepMonitor = PerfStepMonitor.LIZ;
        perfStepMonitor.path("creative_tools_pref_path_record_first_frame", new ALambdaS26S0010000_16(z, 13));
        perfStepMonitor.path("creative_tools_pref_path_beauty_first_frame", new ALambdaS26S0010000_16(z, 14));
        perfStepMonitor.path("creative_tools_pref_path_effect_record_first_frame", new ALambdaS26S0010000_16(z, 15));
        perfStepMonitor.path("creative_tools_pref_path_music_record_first_frame", new ALambdaS26S0010000_16(z, 16));
    }

    @Override // X.C0RZF
    public final void LJIL(Activity context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.setClass(context, VideoRecordPermissionActivity.class);
    }

    @Override // X.C0RZF
    public final void LIZ(Activity context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.setClass(context, XiguaPublishActivity.class);
        intent.putExtra("fromDraft", 1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // X.C0RZF
    public final void LJI(Activity context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (ToolVideoRecordFragment.LIZ() && C2317371Fga.LIZJ != null) {
            intent.setClass(context, MainActivity.class);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    @Override // X.C0RZF
    public final void LJIIJ(Activity context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.setClass(context, DraftBoxActivity.class);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // X.C0RZF
    public final void LJIILL(Activity context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.setClass(context, ScanNewActivity.class);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        LJJIIJZLJL(false);
    }

    @Override // X.C0RZF
    public final void LJJIJ(Activity context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        int i = XGWorksManageActivity.B;
        intent.setClass(context, XGWorksManageActivity.class);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // X.C0RZF
    public final void LIZJ(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        C0SDW.LIZIZ();
        intent.putExtra("publish_page_launch_point", "draft");
        intent.setClass(context, ImagesPublishActivity.class);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LJIIIIZZ(context, intent, false);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    @Override // X.C0RZF
    public final void LJ(Activity ctx, Intent it) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(it, "it");
        long longExtra = it.getLongExtra("extra_start_enter_edit_page", System.currentTimeMillis());
        VEVideoPublishEditActivity.g5(ctx, it);
        PerfStepMonitor.LIZ.pathStart("creative_tools_pref_path_edit_first_frame", new ALambdaS21S0000100_16(longExtra, 2));
    }

    @Override // X.C0RZF
    public final void LJFF(Context ctx, Intent it) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(it, "it");
        long longExtra = it.getLongExtra("extra_start_enter_edit_page", System.currentTimeMillis());
        VEVideoPublishEditActivity.f5(ctx, it);
        PerfStepMonitor.LIZ.pathStart("creative_tools_pref_path_edit_first_frame", new ALambdaS21S0000100_16(longExtra, 2));
    }

    @Override // X.C0RZF
    public final void LJIJI(Activity activity, PublishPageParams params) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LIZ()) {
            Intent intent = new Intent();
            C0TJX.LIZJ(intent, params);
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LJII(activity, 3001, intent);
            activity.finish();
        }
    }

    @Override // X.C0RZF
    public final void LJIJJ(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        VideoPublishActivity.a4();
        intent.setClass(context, VideoPublishActivity.class);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LJIIIIZZ(context, intent, false);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
        PerfStepMonitor.LIZ.pathStart("creative_tools_pref_path_publish_first_frame", AFLambdaS371S0000000_16.get$arr$(118));
    }

    @Override // X.C0RZF
    public final void LJJII(Activity activity, PublishPageParams params) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LIZ()) {
            Intent intent = new Intent();
            C0TJX.LIZJ(intent, params);
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LJII(activity, 3000, intent);
            activity.finish();
        }
    }

    @Override // X.C0RZF
    public final void LJJIII(Activity context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.setClass(context, DynamicVideoRecordActivity.class);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LJIIIIZZ(context, intent, false);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    @Override // X.C0RZF
    public final void LJJIJIIJI(Activity context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LJIIIIZZ(context, intent, false);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
        LJJIIJZLJL(false);
    }

    @Override // X.C0RZF
    public final void LJIIIIZZ(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        int i = VideoCutActivity.f13374m;
        intent.setClass(context, VideoCutActivity.class);
        if (intent.getLongExtra("extra_start_enter_cut_page", -1L) == -1) {
            intent.putExtra("extra_start_enter_cut_page", System.currentTimeMillis());
        }
        if (!(context instanceof Activity)) {
            if (EnableLargeTransaction.LIZ()) {
                LargeTransaction.LIZ.getClass();
                LargeTransaction.LJIIIIZZ(context, intent, false);
                return;
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                return;
            }
        }
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LJIIJ(12350, (Activity) context, intent, false);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult((Activity) context, intent, 12350);
        }
    }

    @Override // X.C0RZF
    public final void LJIIZILJ(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        PublishEnterMobKt.LIZ();
        SmartCompileModelSetting.LIZIZ();
        C2268221DjV.LIZ().getPublishService().LJIIZILJ();
        Lazy lazy = DraftMonitorLog.LJ;
        if (intent.getBooleanExtra("isFromDraft", false)) {
            intent.putExtra("extra_need_mob_draft_to_edt", true);
            C2268221DjV.LIZ().LJJJZ();
            DraftMobService.LIZ.LJIIJ(null, null, "video_edit", "START_ACTIVITY");
        }
        intent.setClass(context, VEVideoPublishEditActivity.class);
        long longExtra = intent.getLongExtra("extra_start_enter_edit_page", System.currentTimeMillis());
        Lazy lazy2 = EnterOldEditPageMarker.LIZ;
        EnterOldEditPageMarker.LIZJ("DraftEditHelper.jumpToActivity", new IllegalStateException("openVideoEditPage"));
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LJIIIIZZ(context, intent, false);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
        PerfStepMonitor.LIZ.pathStart("creative_tools_pref_path_edit_first_frame", new ALambdaS21S0000100_16(longExtra, 2));
    }

    @Override // X.C0RZF
    public final void LJIJJLI(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.setClass(context, VECutVideoActivity.class);
        if (intent.getLongExtra("extra_start_enter_cut_page", -1L) == -1) {
            intent.putExtra("extra_start_enter_cut_page", System.currentTimeMillis());
        }
        if (!(context instanceof Activity)) {
            if (EnableLargeTransaction.LIZ()) {
                LargeTransaction.LIZ.getClass();
                LargeTransaction.LJIIIIZZ(context, intent, false);
                return;
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                return;
            }
        }
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LJIIJ(BuildConfig.VERSION_CODE, (Activity) context, intent, false);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult((Activity) context, intent, BuildConfig.VERSION_CODE);
        }
    }

    @Override // X.C0RZF
    public final void LJJIIJ(FragmentActivity context, Intent intent) {
        long j;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Bundle extras = intent.getExtras();
        if (extras != null) {
            j = extras.getLong("item_id");
        } else {
            j = 0;
        }
        final ALambdaS69S0201000_18 aLambdaS69S0201000_18 = new ALambdaS69S0201000_18(intent, context, 1, 1);
        C754840TcV.LIZJ = j;
        String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAPI_URL_PREFIX_SI(...)");
        ((AppletPublishModifyApi) CreativeNetworkFactory.LIZ(strLIZIZ, AppletPublishModifyApi.class, 1303, null)).getEditInfor(String.valueOf(j)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<AppletEditInfoResponse>() { // from class: X.0GEZ
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onNext(AppletEditInfoResponse config) {
                Intrinsics.checkNotNullParameter(config, "config");
                C545560LLb c545560LLb = C545560LLb.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("XiguaApplet | getEditInformation onSuccess : ");
                sb.append(config);
                c545560LLb.LJIIJ(StringBuilderCache.release(sb));
                aLambdaS69S0201000_18.invoke(config);
            }
        });
    }

    @Override // X.C0RZF
    public final void LJIILJJIL(Context context, PublishPageParams params) {
        PublishPageAnimation pageAnimation;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.a.isSingleCreation()) {
            pageAnimation = C0S9H.LIZLLL();
        } else {
            pageAnimation = C0S9H.LIZJ();
        }
        Intrinsics.checkNotNullParameter(pageAnimation, "pageAnimation");
        if (params.LIZ()) {
            Intent intent = new Intent(context, (Class<?>) PublishActivity.class);
            C0TJX.LIZJ(intent, params);
            Lazy lazy = SCreationConfig.LIZ;
            if (SCreationConfig.LIZJ()) {
                C765560Ttn.LIZIZ(context, intent.getExtras(), null, 12);
            } else {
                intent.putExtra("key_publish_publish_page_anim", pageAnimation);
                if (EnableLargeTransaction.LIZ() && !CreationModelExperiment.LIZ()) {
                    LargeTransaction largeTransaction = LargeTransaction.LIZ;
                    boolean editBigIntentOpt = EditorPerfOptSwitch.LIZ().getEditBigIntentOpt();
                    largeTransaction.getClass();
                    LargeTransaction.LJIIIIZZ(context, intent, editBigIntentOpt);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                }
                if (context instanceof Activity) {
                    pageAnimation.LIZLLL((Activity) context);
                }
            }
        }
        PerfStepMonitor.LIZ.pathStart("creative_tools_pref_path_publish_first_frame", AFLambdaS371S0000000_16.get$arr$(118));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0RZF
    public final void LJJIIZ(Activity context, Intent intent) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LJIIIZ() && (context instanceof C0R65) && ((C0R65) context).LJJJJZI()) {
            z = true;
        } else {
            z = false;
        }
        SingleCreativeCallScope singleCreativeCallScope = new SingleCreativeCallScope(z);
        if (singleCreativeCallScope.getEnable()) {
            CallResult callResult = singleCreativeCallScope.getCallResult();
            C765560Ttn.LIZJ(context, intent.getExtras(), 10008, null);
            callResult.setValue(Unit.INSTANCE);
        }
        if (!singleCreativeCallScope.getEnable()) {
            CallResult callResult2 = singleCreativeCallScope.getCallResult();
            intent.setClass(context, VideoRecordNewActivity.class);
            if (EnableLargeTransaction.LIZ()) {
                LargeTransaction.LIZ.getClass();
                LargeTransaction.LJIIJ(10008, context, intent, false);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(context, intent, 10008);
            }
            LJJIIJZLJL(false);
            callResult2.setValue(Unit.INSTANCE);
        }
        if (singleCreativeCallScope.getCallResult().getValue() != null) {
            return;
        }
        "single_creation , singleCreationRecordEditMerge call value is null !!!".toString();
        throw new IllegalStateException("single_creation , singleCreationRecordEditMerge call value is null !!!");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0RZF
    public final void LJIIJJI(Activity context, Intent intent) {
        boolean z;
        Bundle extras;
        ILiveHostOuterService iLiveHostOuterServiceLJ;
        boolean z2;
        ILiveOuterService iLiveOuterServiceLLLLLLIL;
        Bundle extras2;
        ILiveHostOuterService iLiveHostOuterServiceLJ2;
        boolean z3;
        ILiveOuterService iLiveOuterServiceLLLLLLIL2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (C2317371Fga.LJJIIZI != 0 && (iLiveOuterServiceLLLLLLIL2 = LiveOuterService.LLLLLLIL()) != null) {
            iLiveOuterServiceLLLLLLIL2.checkAndFinishBroadcastActivityBefore();
        }
        if (C2317371Fga.LJIIZILJ.LJIIJ() && (iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL()) != null && iLiveOuterServiceLLLLLLIL.LLILLJJLI() && (extras2 = intent.getExtras()) != null && extras2.getBoolean("to_live", false) && (iLiveHostOuterServiceLJ2 = LiveHostOuterService.LJ()) != null) {
            String stringExtra = intent.getStringExtra("extra_live_source_params");
            intent.putExtra("extra_start_live_optimization", true);
            intent.putExtra("extra_start_live_all_in_one", true);
            intent.putExtra("direct_enter_activity", true);
            intent.setClass(context, iLiveHostOuterServiceLJ2.LJJJLIIL());
            try {
                HashMap<String, String> mapLIZIZ = C01ZR.LIZIZ(stringExtra);
                if (mapLIZIZ != null) {
                    if (mapLIZIZ.get("recreate_enable") == "true") {
                        z3 = true;
                        intent.putExtra("sourceParams", stringExtra);
                        intent.putExtra("duration", System.currentTimeMillis());
                    } else {
                        z3 = false;
                    }
                    intent.putExtra("recreate_enable", z3);
                }
                intent.setFlags(603979776);
                if (EnableLargeTransaction.LIZ()) {
                    LargeTransaction.LIZ.getClass();
                    LargeTransaction.LJIIIIZZ(context, intent, false);
                    return;
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.navigation.CameraClientNavigationImpl", "openRecordPage", "java/lang/Exception", ProfileManager.VERSION);
                e.getMessage();
            }
        }
        Bundle extras3 = intent.getExtras();
        if (extras3 != null && extras3.getBoolean("to_live", false) && (extras = intent.getExtras()) != null && extras.getBoolean("extra_only_show_live_tab", false) && (iLiveHostOuterServiceLJ = LiveHostOuterService.LJ()) != null) {
            Boolean bool = Boolean.FALSE;
            Boolean bool2 = (Boolean) iLiveHostOuterServiceLJ.getLiveSettingValue("live_use_start_live_all_in_one", bool);
            if (!((Boolean) iLiveHostOuterServiceLJ.getLiveSettingValue("live_no_fix_double_start_live_page", bool)).booleanValue() && C0RZI.LIZ()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (bool2.booleanValue() && !z2) {
                intent.putExtra("extra_start_live_optimization", true);
                intent.putExtra("extra_start_live_all_in_one", true);
                intent.setClass(context, iLiveHostOuterServiceLJ.LJJJLIIL());
                if (EnableLargeTransaction.LIZ()) {
                    LargeTransaction.LIZ.getClass();
                    LargeTransaction.LJIIIIZZ(context, intent, false);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                }
                LJJIIJZLJL(false);
                return;
            }
        }
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LJIIIZ() && (context instanceof C0R65) && ((C0R65) context).LJJJJZI()) {
            z = true;
        } else {
            z = false;
        }
        SingleCreativeCallScope singleCreativeCallScope = new SingleCreativeCallScope(z);
        if (singleCreativeCallScope.getEnable()) {
            CallResult callResult = singleCreativeCallScope.getCallResult();
            intent.putExtra("sc_activity", true);
            C765560Ttn.LIZJ(context, intent.getExtras(), null, null);
            callResult.setValue(Unit.INSTANCE);
        }
        if (!singleCreativeCallScope.getEnable()) {
            CallResult callResult2 = singleCreativeCallScope.getCallResult();
            intent.setClass(context, VideoRecordNewActivity.class);
            if (EnableLargeTransaction.LIZ()) {
                LargeTransaction.LIZ.getClass();
                LargeTransaction.LJIIIIZZ(context, intent, false);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            }
            LJJIIJZLJL(false);
            callResult2.setValue(Unit.INSTANCE);
        }
        if (singleCreativeCallScope.getCallResult().getValue() != null) {
            return;
        }
        "single_creation , singleCreationRecordEditMerge call value is null !!!".toString();
        throw new IllegalStateException("single_creation , singleCreationRecordEditMerge call value is null !!!");
    }

    @Override // X.C0RZF
    public final void LIZIZ(FragmentActivity context, Intent intent) {
        ShortVideoContext shortVideoContext;
        String str;
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        VideoPublishEditModel videoPublishEditModel = new VideoPublishEditModel();
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("key_choose_media_data");
        if (parcelableArrayListExtra == null) {
            parcelableArrayListExtra = new ArrayList();
        }
        videoPublishEditModel.realVideoSize = Long.valueOf(((MediaModel) parcelableArrayListExtra.get(0)).getFileSize() / 1048576);
        Parcelable parcelableExtra = intent.getParcelableExtra("key_short_video_context");
        if ((parcelableExtra instanceof ShortVideoContext) && (shortVideoContext = (ShortVideoContext) parcelableExtra) != null) {
            Object obj = parcelableArrayListExtra.get(0);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            MediaModel mediaModel = (MediaModel) obj;
            Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
            C2268221DjV.LIZ().LJJJJLL().initVESDK();
            ArrayList arrayList = new ArrayList();
            arrayList.add(new VideoSegment(mediaModel));
            Workspace mWorkspace = C1FEZ.LIZ();
            videoPublishEditModel.mWorkspace = mWorkspace;
            Intrinsics.checkNotNullExpressionValue(mWorkspace, "mWorkspace");
            videoPublishEditModel.setPreviewInfo(C0SB9.LIZ(true, mWorkspace, arrayList, new long[]{-1, -1}));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[VideoPublishModelValidity] createPreviewInfo: ");
            sb.append(videoPublishEditModel.isPreviewInfoValid());
            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
            videoPublishEditModel.getTranscodingModel().setOutputHeight(videoPublishEditModel.getPreviewInfo().getVideoList().get(0).getVideoFileInfo().getHeight());
            videoPublishEditModel.getTranscodingModel().setOutputWidth(videoPublishEditModel.getPreviewInfo().getVideoList().get(0).getVideoFileInfo().getWidth());
            videoPublishEditModel.mVideoCanvasHeight = videoPublishEditModel.getTranscodingModel().getOutputHeight();
            videoPublishEditModel.mVideoCanvasWidth = videoPublishEditModel.getTranscodingModel().getOutputWidth();
            if (videoPublishEditModel.getPreviewInfo().getVideoList().get(0).getVideoCutInfo() != null) {
                VideoCutInfo videoCutInfo = videoPublishEditModel.getPreviewInfo().getVideoList().get(0).getVideoCutInfo();
                Intrinsics.checkNotNull(videoCutInfo);
                long end = videoCutInfo.getEnd();
                VideoCutInfo videoCutInfo2 = videoPublishEditModel.getPreviewInfo().getVideoList().get(0).getVideoCutInfo();
                Intrinsics.checkNotNull(videoCutInfo2);
                float start = end - videoCutInfo2.getStart();
                VideoCutInfo videoCutInfo3 = videoPublishEditModel.getPreviewInfo().getVideoList().get(0).getVideoCutInfo();
                Intrinsics.checkNotNull(videoCutInfo3);
                videoPublishEditModel.setVideoLength((int) (start / videoCutInfo3.getSpeed()));
            }
            videoPublishEditModel.getPreviewInfo().setPreviewVideoLength((int) mediaModel.getDuration());
            videoPublishEditModel.getEditImportModel().setVideoCount(1);
            if (TextUtils.isEmpty(videoPublishEditModel.mDir)) {
                str = C1FEY.LIZ;
            } else {
                str = videoPublishEditModel.mDir;
            }
            videoPublishEditModel.mDir = str;
            videoPublishEditModel.mEncodedAudioOutputFile = videoPublishEditModel.mWorkspace.KR().getPath();
            videoPublishEditModel.mParallelUploadOutputFile = videoPublishEditModel.mWorkspace.Qn().getPath();
            videoPublishEditModel.getFilterModel().setFilter(0);
            videoPublishEditModel.getFilterModel().setFilterIntensity(Float.valueOf(-1.0f));
            videoPublishEditModel.mRecordVideoSelectedFilterIndex = 0;
            videoPublishEditModel.mRecordVideoSelectedFilterIntensity = -1.0f;
            videoPublishEditModel.mCameraPosition = 0;
            BeautyModel beautyModel = new BeautyModel(null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), null, new ArrayList(), 0, 0, -1, new ArrayList(), null);
            beautyModel.setBeautyType(-1);
            beautyModel.setFaceBeauty(0);
            beautyModel.setUseBeauty(0);
            videoPublishEditModel.setBeautyModel(beautyModel);
            videoPublishEditModel.setPublishModel(new PublishModel(null, 0.0f, null, null, null, false, null, 0.0f, 0.0f, null, new ArrayList(), null, null, false, false, 0, 0, null, null, new ArrayList(), new ArrayList(), false, null, null, null, null, new ArrayList(), null, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, new ArrayList(), false, null, null, null, null, null, null, null, null, null, null, null, null, null, null));
            videoPublishEditModel.mOutputFile = videoPublishEditModel.mWorkspace.NR().getPath();
            EditReportModel editReportModel = shortVideoContext.getEditReportModel();
            editReportModel.setDraftId(0);
            videoPublishEditModel.setEditReportModel(editReportModel);
            EditContextModel editContextModel = new EditContextModel();
            editContextModel.setOrigin(0);
            editContextModel.setShootMode(-1);
            editContextModel.setRecordMode(0);
            editContextModel.setCreationId(shortVideoContext.F);
            editContextModel.setActivityVideoType(-1);
            videoPublishEditModel.setEditContextModel(editContextModel);
            videoPublishEditModel.voiceVolume = 1.0f;
            videoPublishEditModel.mWorkspace = C1FEZ.LIZ();
            videoPublishEditModel.setFromDraft(false);
            videoPublishEditModel.mHardEncode = 0;
            videoPublishEditModel.isOpenSyncToTTByVideoCut = false;
            if (videoPublishEditModel.getFilterModel().getFilter() == 0) {
                i = 0;
            } else {
                i = 1;
            }
            videoPublishEditModel.setIsUseFilter(i);
            videoPublishEditModel.setVideoCoverStartTimeInSeconds(0);
            videoPublishEditModel.generateVideoCoverPath(videoPublishEditModel.getEditContextModel().getCreationId());
            C747830TFa.LIZ(0);
            EditPermissionModel editPermissionModel = videoPublishEditModel.getEditPermissionModel();
            Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
            C0TDB.LJIIL(new C1FTD(AwemePermissionModifierTag.OLD_XIGUA_PUBLISH, C0TDB.LJIILIIL(videoPublishEditModel).LIZ, null), editPermissionModel);
            videoPublishEditModel.getEditPermissionModel().setAllowRecommend(0);
            videoPublishEditModel.getEditPermissionModel().setCommentSetting(0);
            EditImportModel editImportModel = new EditImportModel();
            editImportModel.setMultiVideoUpload(false);
            editImportModel.setFastImport(true);
            editImportModel.setFastImportResolution(C02D8.LIZ());
            editImportModel.setClipSupportCut(false);
            editImportModel.setFromCut(false);
            editImportModel.setFromMultiCut(false);
            videoPublishEditModel.setEditImportModel(editImportModel);
            EditMusicModel editMusicModel = new EditMusicModel();
            editMusicModel.setUseMusicBeforeEdit(false);
            videoPublishEditModel.setEditMusicModel(editMusicModel);
            videoPublishEditModel.getEditGameModel().setBackToMiniGameAfterPublish(true);
            videoPublishEditModel.isSimpleShootMode = false;
            videoPublishEditModel.getEditReportModel().setShootEnterFrom("xigua_publish");
            videoPublishEditModel.getEditReportModel().setEnterFrom("xigua_publish");
            videoPublishEditModel.getEditContextModel().setCreationId(UUID.randomUUID().toString());
            intent.putExtra("args", (Serializable) videoPublishEditModel);
            intent.setClass(context, XiguaPublishActivity.class);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
        context.finish();
    }

    @Override // X.C0RZF
    public final void LJJI(RealStartPublishServiceFrom from, FragmentActivity activity, Intent intent) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        VideoPublishEditModel videoPublishEditModel = VEVideoPublishEditActivity.J4(activity, intent).LIZ;
        Bundle extras = intent.getExtras();
        Intrinsics.checkNotNull(extras);
        new ShortCutPublishEntrance(activity, extras, videoPublishEditModel, from, true, "video_shoot_page").realPublish();
    }

    @Override // X.C0RZF
    public final void LJII(Activity activity, Intent intent, PublishPageAnimation publishPageAnimation) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        VideoPublishActivity.a4();
        if (publishPageAnimation == null) {
            publishPageAnimation = C0S9H.LIZIZ();
        }
        publishPageAnimation.LIZ(intent);
        intent.setClass(activity, VideoPublishActivity.class);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LJIIIIZZ(activity, intent, false);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        }
        publishPageAnimation.LIZLLL(activity);
        PerfStepMonitor.LIZ.pathStart("creative_tools_pref_path_publish_first_frame", AFLambdaS371S0000000_16.get$arr$(118));
    }

    @Override // X.C0RZF
    public final void LJIILIIL(FragmentActivity ctx, MediaModel mediaModel, ShortVideoCommonParams shortVideoCommonParams) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        Intent intent = new Intent();
        intent.setClass(ctx, CustomStickerPreviewActivity.class);
        intent.putExtra("preview_sticker_params", mediaModel);
        intent.putExtra("shoot_way", shortVideoCommonParams.LJII());
        intent.putExtra("content_source", shortVideoCommonParams.LIZ());
        intent.putExtra("content_type", shortVideoCommonParams.LIZIZ());
        intent.putExtra("creation_id", shortVideoCommonParams.LIZJ());
        intent.putExtra("entrance", shortVideoCommonParams.LIZLLL());
        intent.putExtra("requestCode", 10009);
        Boolean boolLJIIL = shortVideoCommonParams.LJIIL();
        if (boolLJIIL != null) {
            zBooleanValue = boolLJIIL.booleanValue();
        } else {
            zBooleanValue = false;
        }
        intent.putExtra("is_social_camera", zBooleanValue);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(ctx, intent, 10009);
    }

    @Override // X.C0RZF
    public final void LJIJ(Context context, Bundle bundle, Integer num, InterfaceC2276261DwT interfaceC2276261DwT) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1898460zOT c1898460zOT = C1898460zOT.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("single_creation launchTextPage args: ");
        sb.append(bundle);
        ToolsLogUtil.i(c1898460zOT, StringBuilderCache.release(sb));
        C765560Ttn.LJ(interfaceC2276261DwT, context, bundle, SCreationPageTag.TEXT, num);
    }

    @Override // X.C0RZF
    public final void LJJIIZI(Activity activity, CreationData creationData, String enterFrom, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C717980RzF.LIZ(activity, creationData, enterFrom, i);
    }

    @Override // X.C0RZF
    public final void LIZLLL(Activity activity, Intent intent, String launchPoint, PublishPageAnimation publishPageAnimation) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(launchPoint, "launchPoint");
        C0SDW.LIZIZ();
        if (publishPageAnimation == null) {
            publishPageAnimation = C0S9H.LIZ();
        }
        publishPageAnimation.LIZ(intent);
        intent.putExtra("publish_page_launch_point", launchPoint);
        intent.setClass(activity, ImagesPublishActivity.class);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LJIIIIZZ(activity, intent, false);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        }
        publishPageAnimation.LIZLLL(activity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0RZF
    public final void LJIIIZ(Context context, Intent intent, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = intent;
        AVMusic aVMusic = C701690RXo.LJ().LIZ;
        C421870GZi.LIZ = aVMusic;
        if (!z) {
            TextUtil.LIZ().doOnNext(new AConsumerS105S0100000_18((Function1) new ALambdaS12S0410000_17(z2, (boolean) aVMusic, (AVMusic) intent, (Intent) objectRef, (Ref.ObjectRef<Intent>) context, (Context) 0), 8)).doOnComplete(new AActionS202S0300000_16(aVMusic, context, objectRef, 1)).subscribe();
            return;
        }
        Lazy lazy = DraftMonitorLog.LJ;
        if (intent.getBooleanExtra("isFromDraft", false)) {
            intent.putExtra("extra_need_mob_draft_to_edt", true);
            C2268221DjV.LIZ().LJJJZ();
            DraftMobService.LIZ.LJIIJ(null, null, "text_edit", "START_ACTIVITY");
        }
        C708040RjD.LIZ(context, (Intent) objectRef.element);
    }

    @Override // X.C0RZF
    public final void LJIIL(Activity activity, Intent intent, int i, PublishPageAnimation publishPageAnimation) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        VideoPublishActivity.a4();
        if (publishPageAnimation == null) {
            publishPageAnimation = C0S9H.LIZIZ();
        }
        publishPageAnimation.LIZ(intent);
        intent.setClass(activity, VideoPublishActivity.class);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LJIIJ(i, activity, intent, false);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, i);
        }
        publishPageAnimation.LIZLLL(activity);
        PerfStepMonitor.LIZ.pathStart("creative_tools_pref_path_publish_first_frame", AFLambdaS371S0000000_16.get$arr$(118));
    }

    @Override // X.C0RZF
    public final void LJJIFFI(FragmentActivity ctx, MediaModel mediaModel, Effect effect, ShortVideoCommonParams shortVideoCommonParams) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        Intent intent = new Intent();
        intent.setClass(ctx, CustomStickerPreviewActivity.class);
        intent.putExtra("preview_sticker_params", mediaModel);
        if (!(effect instanceof Parcelable)) {
            effect = null;
        }
        intent.putExtra("custom_sticker", (Parcelable) effect);
        intent.putExtra("shoot_way", shortVideoCommonParams.LJII());
        intent.putExtra("content_source", shortVideoCommonParams.LIZ());
        intent.putExtra("content_type", shortVideoCommonParams.LIZIZ());
        intent.putExtra("creation_id", shortVideoCommonParams.LIZJ());
        intent.putExtra("entrance", shortVideoCommonParams.LIZLLL());
        intent.putExtra("requestCode", 10004);
        Boolean boolLJIIL = shortVideoCommonParams.LJIIL();
        if (boolLJIIL != null) {
            zBooleanValue = boolLJIIL.booleanValue();
        } else {
            zBooleanValue = false;
        }
        intent.putExtra("is_social_camera", zBooleanValue);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(ctx, intent, 10004);
    }

    @Override // X.C0RZF
    public final void LJJ(Activity activity, PublishPageParams params, Integer num, PublishPageAnimation pageAnimation) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        if (pageAnimation == null) {
            pageAnimation = C0S9H.LIZJ();
        }
        Intrinsics.checkNotNullParameter(pageAnimation, "pageAnimation");
        if (params.LIZ()) {
            Intent intent = new Intent();
            C0TJX.LIZJ(intent, params);
            if (params.a.isSingleCreation()) {
                C765560Ttn.LIZIZ(activity, intent.getExtras(), num, 8);
            } else {
                intent.putExtra("key_publish_publish_page_anim", pageAnimation);
                intent.setClass(activity, PublishActivity.class);
                if (EnableLargeTransaction.LIZ() && !CreationModelExperiment.LIZ()) {
                    if (num != null) {
                        LargeTransaction largeTransaction = LargeTransaction.LIZ;
                        int iIntValue = num.intValue();
                        boolean editBigIntentOpt = EditorPerfOptSwitch.LIZ().getEditBigIntentOpt();
                        largeTransaction.getClass();
                        LargeTransaction.LJIIJ(iIntValue, activity, intent, editBigIntentOpt);
                    } else {
                        LargeTransaction largeTransaction2 = LargeTransaction.LIZ;
                        boolean editBigIntentOpt2 = EditorPerfOptSwitch.LIZ().getEditBigIntentOpt();
                        largeTransaction2.getClass();
                        LargeTransaction.LJIIIIZZ(activity, intent, editBigIntentOpt2);
                    }
                } else if (num != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, num.intValue());
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
                }
                pageAnimation.LIZLLL(activity);
            }
        }
        PerfStepMonitor.LIZ.pathStart("creative_tools_pref_path_publish_first_frame", AFLambdaS371S0000000_16.get$arr$(118));
    }
}

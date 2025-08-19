package kotlin.jvm.internal;

import X.C1146530fpg;
import X.C1325400kUB;
import X.C1345490l0a;
import X.InterfaceC1655406Tl;
import X.RunnableC1303830jvO;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.api.DetailApi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.shortvideo.LikeCollectionType;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.tools.external.duet.DuetWithMovieComposerHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class ALambdaS23S2200000_28 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS23S2200000_28 aLambdaS23S2200000_28, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final MusicBuzModel musicBuzModel = (MusicBuzModel) aLambdaS23S2200000_28.l3;
        final Activity activity = (Activity) aLambdaS23S2200000_28.l2;
        final String str = aLambdaS23S2200000_28.s1;
        final String str2 = aLambdaS23S2200000_28.s0;
        execute.asyncService("MusicCollect", new SimpleServiceLoadCallback() { // from class: X.0kpS
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                eventMapBuilder.appendParam("enter_method", "click_music_publish");
                eventMapBuilder.appendParam("enter_from", "collection_music");
                eventMapBuilder.appendParam("music_id", musicBuzModel.getMusic().getMid());
                eventMapBuilder.appendParam("shoot_way", "collection_music");
                eventMapBuilder.appendParam("shoot_entrance", "collection_music");
                eventMapBuilder.appendParam(AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams());
                eventMapBuilder.appendParam("previous_page", "personal_homepage");
                eventMapBuilder.appendParam("previous_tab", "collection_music");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("shoot", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.favorites.ui.MusicCollectListFragment", "com.ss.android.ugc.aweme.favorites.ui.MusicCollectListFragment$onMusicDownloadSuccess$1$1", "onLoad", "(Lcom/ss/android/ugc/aweme/services/AsyncAVService;J)V", "0");
                C1289670jYY.LJ = Integer.valueOf(LikeCollectionType.COLLECTION_MUSIC.getType());
                IRecordService iRecordServiceRecordService = service.uiService().recordService();
                Activity activity2 = activity;
                RecordConfig.Builder builder = new RecordConfig.Builder();
                String str3 = str;
                String str4 = "";
                if (str3 == null) {
                    str3 = "";
                }
                builder.musicPath(str3);
                String str5 = str2;
                if (str5 != null) {
                    str4 = str5;
                }
                builder.musicOrigin(str4);
                builder.shootWay("collection_music");
                builder.enterFrom("collection_music");
                builder.musicOrigin("collection_music");
                builder.enterMethod("click_music_publish");
                builder.shootPreviousPage("collection_music");
                RecordConfig recordConfigBuild = builder.build();
                MusicModel musicModelConvertToMusicModel = musicBuzModel.getMusic().convertToMusicModel();
                Intrinsics.checkNotNullExpressionValue(musicModelConvertToMusicModel, "convertToMusicModel(...)");
                iRecordServiceRecordService.startRecord(activity2, recordConfigBuild, musicModelConvertToMusicModel, true);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS23S2200000_28 aLambdaS23S2200000_28, Object obj) {
        String authorUid;
        String realSchema = (String) obj;
        Intrinsics.checkNotNullParameter(realSchema, "realSchema");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute((Context) aLambdaS23S2200000_28.l3, realSchema);
        String str = aLambdaS23S2200000_28.s0;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        smartRouteBuildRoute.withParam("enter_from", str);
        Aweme aweme = (Aweme) aLambdaS23S2200000_28.l2;
        if (aweme != null && (authorUid = aweme.getAuthorUid()) != null) {
            str2 = authorUid;
        }
        smartRouteBuildRoute.withParam("author_id", str2);
        smartRouteBuildRoute.withParam("from_entrance", "anchor");
        smartRouteBuildRoute.withParam("diversion_enter_from", aLambdaS23S2200000_28.s0);
        Uri uri = Uri.parse(aLambdaS23S2200000_28.s1);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        smartRouteBuildRoute.withParam("server_jump_lv_schema", C1325400kUB.LJI(uri));
        smartRouteBuildRoute.withParam("is_install_retouch", C1325400kUB.LJII());
        smartRouteBuildRoute.open();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS23S2200000_28 aLambdaS23S2200000_28, Object obj) {
        Activity validTopActivity;
        DoubleBallLoadingDialog doubleBallLoadingDialog;
        final DuetWithMovieComposerHelper duetWithMovieComposerHelper = (DuetWithMovieComposerHelper) aLambdaS23S2200000_28.l3;
        final String str = aLambdaS23S2200000_28.s0;
        final Activity activity = (Activity) aLambdaS23S2200000_28.l2;
        final String str2 = aLambdaS23S2200000_28.s1;
        duetWithMovieComposerHelper.getClass();
        if (!C1146530fpg.LIZIZ(str)) {
            Intrinsics.checkNotNullParameter(activity, "<set-?>");
            duetWithMovieComposerHelper.LJ = activity;
            IExternalService orDefault$default = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null);
            duetWithMovieComposerHelper.LJIIIZ = str2;
            if (!AccountProxyService.userService().isLogin() && orDefault$default.configService().avsettingsConfig().needLoginBeforeRecord()) {
                Worker.postMain(new RunnableC1303830jvO(duetWithMovieComposerHelper, str2));
            } else {
                final long jCurrentTimeMillis = System.currentTimeMillis();
                duetWithMovieComposerHelper.LJJIFFI.put(Long.valueOf(jCurrentTimeMillis), Boolean.FALSE);
                if (duetWithMovieComposerHelper.LIZLLL == null) {
                    if (!activity.isFinishing() && !activity.isDestroyed()) {
                        validTopActivity = activity;
                    } else {
                        validTopActivity = ActivityStack.getValidTopActivity();
                        if (validTopActivity != null) {
                        }
                    }
                    C1345490l0a c1345490l0a = DoubleBallLoadingDialog.Companion;
                    DoubleBallLoadingDialog.CancelType cancelType = DoubleBallLoadingDialog.CancelType.VISIBLE;
                    InterfaceC1655406Tl interfaceC1655406Tl = new InterfaceC1655406Tl() { // from class: X.0l0W
                        @Override // X.InterfaceC1655406Tl
                        public final void LIZ() {
                            duetWithMovieComposerHelper.LJJIFFI.put(Long.valueOf(jCurrentTimeMillis), Boolean.TRUE);
                        }
                    };
                    c1345490l0a.getClass();
                    DoubleBallLoadingDialog doubleBallLoadingDialogLIZIZ = C1345490l0a.LIZIZ(validTopActivity, cancelType, interfaceC1655406Tl);
                    duetWithMovieComposerHelper.LIZLLL = doubleBallLoadingDialogLIZIZ;
                    Intrinsics.checkNotNull(doubleBallLoadingDialogLIZIZ);
                    doubleBallLoadingDialogLIZIZ.setMessage(validTopActivity.getResources().getString(R.string.__res_0x7f1126bd));
                    try {
                        DoubleBallLoadingDialog doubleBallLoadingDialog2 = duetWithMovieComposerHelper.LIZLLL;
                        if ((doubleBallLoadingDialog2 == null || !doubleBallLoadingDialog2.isShowing()) && (doubleBallLoadingDialog = duetWithMovieComposerHelper.LIZLLL) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(doubleBallLoadingDialog);
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext.due.due1", "goduewawid", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                Worker.postWorker(new Runnable() { // from class: X.0l0Q
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            final Aweme awemeLIZIZ = DetailApi.LIZIZ(str, str2);
                            final Activity activity2 = activity;
                            final DuetWithMovieComposerHelper duetWithMovieComposerHelper2 = duetWithMovieComposerHelper;
                            final long j = jCurrentTimeMillis;
                            final String str3 = str2;
                            Worker.postMain(new Runnable() { // from class: X.0l0R
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Aweme aweme;
                                    if (activity2 != null && (aweme = awemeLIZIZ) != null) {
                                        if (PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
                                            Activity activity3 = activity2;
                                            Intrinsics.checkNotNull(activity3);
                                            DmtToast.makeNeutralToast(activity3.getApplicationContext(), R.string.__res_0x7f110abb).show();
                                            duetWithMovieComposerHelper2.LIZIZ();
                                            return;
                                        }
                                        if (awemeLIZIZ.getStatus() != null) {
                                            AwemeStatus status = awemeLIZIZ.getStatus();
                                            Intrinsics.checkNotNull(status);
                                            if (status.isDelete()) {
                                                Activity activity4 = activity2;
                                                Intrinsics.checkNotNull(activity4);
                                                DmtToast.makeNeutralToast(activity4.getApplicationContext(), R.string.__res_0x7f110abb).show();
                                                duetWithMovieComposerHelper2.LIZIZ();
                                                return;
                                            }
                                        }
                                        if (duetWithMovieComposerHelper2.LJJIFFI.containsKey(Long.valueOf(j))) {
                                            Boolean bool = duetWithMovieComposerHelper2.LJJIFFI.get(Long.valueOf(j));
                                            Intrinsics.checkNotNull(bool);
                                            if (bool.booleanValue()) {
                                                duetWithMovieComposerHelper2.LIZIZ();
                                                return;
                                            }
                                        }
                                        DuetWithMovieComposerHelper duetWithMovieComposerHelper3 = duetWithMovieComposerHelper2;
                                        duetWithMovieComposerHelper3.LIZ(awemeLIZIZ, activity2, str3, duetWithMovieComposerHelper3.LJIIJJI, null, null, null);
                                        return;
                                    }
                                    duetWithMovieComposerHelper2.LIZIZ();
                                    Activity activity5 = activity2;
                                    Intrinsics.checkNotNull(activity5);
                                    DmtToast.makeNeutralToast(activity5.getApplicationContext(), R.string.__res_0x7f110abc).show();
                                }
                            });
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.due.DuetWithMovieComposerHelper$goDuetWithAwemeId$3", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            DuetWithMovieComposerHelper.LJFF(duetWithMovieComposerHelper, jCurrentTimeMillis);
                        }
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S2200000_28(MusicBuzModel musicBuzModel, Activity activity, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l3 = musicBuzModel;
        this.l2 = activity;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S2200000_28(DuetWithMovieComposerHelper duetWithMovieComposerHelper, String str, Activity activity, String str2, int i) {
        super(1);
        this.$t = i;
        this.l3 = duetWithMovieComposerHelper;
        this.s0 = str;
        this.l2 = activity;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S2200000_28(Context context, String str, Aweme aweme, String str2, int i) {
        super(1);
        this.$t = i;
        this.l3 = context;
        this.s0 = str;
        this.l2 = aweme;
        this.s1 = str2;
    }
}

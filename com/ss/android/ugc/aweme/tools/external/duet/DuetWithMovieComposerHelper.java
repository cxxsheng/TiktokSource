package com.ss.android.ugc.aweme.tools.external.duet;

import X.C1280850jKK;
import X.C13S7;
import X.C21629519e6;
import X.InterfaceC1345410l0S;
import X.RunnableC1303830jvO;
import X.RunnableC1345310l0I;
import android.app.Activity;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.ss.com.vboost.CapabilityScheduler;
import android.ss.com.vboost.CustomScene;
import android.ss.com.vboost.Status;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.GameInfo;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.IComposerSchemaService;
import com.ss.android.ugc.aweme.services.external.IInfoService;
import com.ss.android.ugc.aweme.services.external.ui.CommentVideoConfig;
import com.ss.android.ugc.aweme.services.external.ui.DuetConfig;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.external.ui.StickerDownloadConfig;
import com.ss.android.ugc.aweme.shortvideo.model.DuetRecordShortcutConfig;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.model.SwitchMain;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.aweme.tools.external.duet.DuetWithMovieComposerHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.creation.BizData;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS1S3500000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.android.HandlerDispatcher;
import kotlinx.coroutines.android.HandlerDispatcherKt;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class DuetWithMovieComposerHelper implements InterfaceC1345410l0S {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public DoubleBallLoadingDialog LIZLLL;
    public Activity LJ;
    public List<String> LJFF;
    public final TransmitHandler LJI;
    public Aweme LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public Challenge LJIILJJIL;
    public JSONObject LJIILL;
    public String LJIILLIIL;
    public Boolean LJIIZILJ;
    public boolean LJIJ;
    public Integer LJIJI;
    public String LJIJJ;
    public String LJIJJLI;
    public String LJIL;
    public String LJJ;
    public SwitchMain LJJI;
    public final HashMap<Long, Boolean> LJJIFFI;
    public Object LJJII;
    public Object LJJIII;
    public Object LJJIIJ;
    public Object LJJIIJZLJL;
    public Object LJJIIZ;
    public Object LJJIIZI;
    public int LJJIJ;
    public long LJJIJIIJI;
    public String LJJIJIIJIL;
    public String LJJIJIL;
    public Integer LJJIJL;
    public int LJJIJLIJ;
    public int LJJIL;
    public String LJJIZ;
    public int LJJJ;
    public final HandlerDispatcher LJJJI;

    public final Activity LIZJ() {
        Activity activity = this.LJ;
        if (activity != null) {
            return activity;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    public final void LJIIJJI() {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.LJJIFFI.put(Long.valueOf(jCurrentTimeMillis), Boolean.FALSE);
        Worker.postMain(new Runnable() { // from class: X.0l0U
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final String str;
                Activity validTopActivity;
                DoubleBallLoadingDialog doubleBallLoadingDialog;
                DuetWithMovieComposerHelper duetWithMovieComposerHelper = this;
                if (duetWithMovieComposerHelper.LIZLLL == null) {
                    if (duetWithMovieComposerHelper.LIZJ() != null && !this.LIZJ().isFinishing() && !this.LIZJ().isDestroyed()) {
                        validTopActivity = this.LIZJ();
                    } else {
                        validTopActivity = ActivityStack.getValidTopActivity();
                    }
                    if (validTopActivity != null) {
                        final DuetWithMovieComposerHelper duetWithMovieComposerHelper2 = this;
                        C1345490l0a c1345490l0a = DoubleBallLoadingDialog.Companion;
                        DoubleBallLoadingDialog.CancelType cancelType = DoubleBallLoadingDialog.CancelType.VISIBLE;
                        final long j = jCurrentTimeMillis;
                        InterfaceC1655406Tl interfaceC1655406Tl = new InterfaceC1655406Tl() { // from class: X.0l0V
                            @Override // X.InterfaceC1655406Tl
                            public final void LIZ() {
                                DuetWithMovieComposerHelper duetWithMovieComposerHelper3 = duetWithMovieComposerHelper2;
                                duetWithMovieComposerHelper3.LJIIIZ(duetWithMovieComposerHelper3.LJJIJIIJI);
                                duetWithMovieComposerHelper2.LJJIFFI.put(Long.valueOf(j), Boolean.TRUE);
                            }
                        };
                        c1345490l0a.getClass();
                        duetWithMovieComposerHelper2.LIZLLL = C1345490l0a.LIZIZ(validTopActivity, cancelType, interfaceC1655406Tl);
                        DoubleBallLoadingDialog doubleBallLoadingDialog2 = this.LIZLLL;
                        Intrinsics.checkNotNull(doubleBallLoadingDialog2);
                        doubleBallLoadingDialog2.setMessage(validTopActivity.getResources().getString(R.string.__res_0x7f1126bd));
                        DuetWithMovieComposerHelper duetWithMovieComposerHelper3 = this;
                        try {
                            DoubleBallLoadingDialog doubleBallLoadingDialog3 = duetWithMovieComposerHelper3.LIZLLL;
                            if ((doubleBallLoadingDialog3 == null || !doubleBallLoadingDialog3.isShowing()) && (doubleBallLoadingDialog = duetWithMovieComposerHelper3.LIZLLL) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(doubleBallLoadingDialog);
                            }
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext.due.DuetWithMovieComposerHelper$videoDuet$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                }
                if (TextUtils.isEmpty(this.LJIIJJI)) {
                    str = "duet_with_movie";
                } else {
                    str = this.LJIIJJI;
                    Intrinsics.checkNotNull(str);
                }
                final DuetWithMovieComposerHelper duetWithMovieComposerHelper4 = this;
                final long j2 = jCurrentTimeMillis;
                Worker.postWorker(new Runnable() { // from class: X.0l0P
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        final IExternalService orDefault$default = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null);
                        Activity activityLIZJ = duetWithMovieComposerHelper4.LIZJ();
                        String str2 = str;
                        final DuetWithMovieComposerHelper duetWithMovieComposerHelper5 = duetWithMovieComposerHelper4;
                        final long j3 = j2;
                        orDefault$default.asyncService(activityLIZJ, str2, new SimpleServiceLoadCallback() { // from class: X.0l0O
                            @Override // com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback, com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                            public final void onFailed() {
                                super.onOK();
                                DuetWithMovieComposerHelper.LJFF(duetWithMovieComposerHelper5, j3);
                            }

                            @Override // com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback, com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                            public final void onOK() {
                                super.onOK();
                                DuetWithMovieComposerHelper.LJFF(duetWithMovieComposerHelper5, j3);
                            }

                            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                            public final void onLoad(AsyncAVService service, long j4) {
                                Intrinsics.checkNotNullParameter(service, "service");
                                if (TextUtils.equals(duetWithMovieComposerHelper5.LJIIIZ, "duet_page")) {
                                    orDefault$default.duetAndDuetSingService().quitRecordPage();
                                    orDefault$default.duetAndDuetSingService().markRecreate(true);
                                }
                                DuetWithMovieComposerHelper duetWithMovieComposerHelper6 = duetWithMovieComposerHelper5;
                                Aweme aweme = duetWithMovieComposerHelper6.LJII;
                                duetWithMovieComposerHelper6.getClass();
                                Intrinsics.checkNotNull(aweme);
                                Intrinsics.checkNotNull(aweme.getVideo());
                                if ((r1.getWidth() * 1.0d) / r1.getHeight() > 1.0d) {
                                    orDefault$default.legacyService().setDuetShouldUseVerticalLayout(true);
                                    duetWithMovieComposerHelper5.LJII(service, j4, j3);
                                } else {
                                    orDefault$default.legacyService().setDuetShouldUseVerticalLayout(false);
                                    duetWithMovieComposerHelper5.LJII(service, j4, j3);
                                }
                            }
                        });
                    }
                });
            }
        });
    }

    public final void LIZIZ() {
        if (this.LIZLLL != null && !Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS859S0100000_28(this, 969));
            return;
        }
        DoubleBallLoadingDialog doubleBallLoadingDialog = this.LIZLLL;
        if (doubleBallLoadingDialog != null) {
            try {
                Intrinsics.checkNotNull(doubleBallLoadingDialog);
                doubleBallLoadingDialog.dismiss();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.due.due1", "disdi", "java/lang/Exception", ProfileManager.VERSION);
            }
            this.LIZLLL = null;
        }
    }

    public DuetWithMovieComposerHelper() throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Handler transmitHandler;
        TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler2, "DuetWithMovieComposerHelper_<init>_mHandler");
        this.LJI = transmitHandler2;
        this.LJIIIIZZ = "";
        this.LJIIIZ = "";
        this.LJIIJ = "";
        this.LJIIJJI = "";
        this.LJIIL = "";
        this.LJIILIIL = "";
        this.LJIILLIIL = "";
        this.LJJIFFI = new HashMap<>();
        this.LJJJ = -1;
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkNotNullExpressionValue(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "getMainLooper(...)");
        if (Build.VERSION.SDK_INT >= 28) {
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Handler.class.getDeclaredMethod("createAsync", Looper.class), null, new Object[]{looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper});
            Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type android.os.Handler");
            transmitHandler = (Handler) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        } else {
            try {
                Constructor declaredConstructor = Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE);
                Intrinsics.checkNotNullExpressionValue(declaredConstructor, "getDeclaredConstructor(...)");
                Object objNewInstance = declaredConstructor.newInstance(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, null, Boolean.TRUE);
                Intrinsics.checkNotNullExpressionValue(objNewInstance, "newInstance(...)");
                transmitHandler = (Handler) objNewInstance;
            } catch (NoSuchMethodException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.due.due7", "ashan", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
                QmiHandler.setName2(transmitHandler, "DuetWithMovieComposerHelperKt_asHandler");
            }
        }
        this.LJJJI = HandlerDispatcherKt.from(transmitHandler, "fast-main");
    }

    public final void LJIIIZ(long j) {
        String aid;
        IExternalService orDefault$default = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("creation_id", this.LJIIL);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LJIIIZ);
        eventMapBuilderNewBuilder.appendParam("enter_method", this.LJIIJ);
        eventMapBuilderNewBuilder.appendParam("shoot_way", this.LJIIJJI);
        eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - j);
        eventMapBuilderNewBuilder.appendParam("duet_from_type", this.LJJJ);
        if (this.LJII != null) {
            if (TextUtils.isEmpty(this.LJIIIIZZ)) {
                Aweme aweme = this.LJII;
                Intrinsics.checkNotNull(aweme);
                aid = aweme.getAid();
            } else {
                aid = this.LJIIIIZZ;
            }
            eventMapBuilderNewBuilder.appendParam("duet_original_group_id", aid);
            Aweme aweme2 = this.LJII;
            Intrinsics.checkNotNull(aweme2);
            eventMapBuilderNewBuilder.appendParam("duet_group_id", aweme2.getAid());
        }
        orDefault$default.monitorService().provideMobService().onEventV3("quit_duet_entrance", eventMapBuilderNewBuilder.builder());
    }

    public static void LJFF(DuetWithMovieComposerHelper duetWithMovieComposerHelper, long j) {
        Activity activityLIZJ = duetWithMovieComposerHelper.LIZJ();
        Intrinsics.checkNotNull(activityLIZJ);
        String string = activityLIZJ.getString(R.string.__res_0x7f112620);
        duetWithMovieComposerHelper.getClass();
        Worker.postMain(new RunnableC1345310l0I(j, duetWithMovieComposerHelper, string));
    }

    public final void LIZLLL(Activity context, String aid, String enterFrom) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, this.LJJJI, null, new DuetWithMovieComposerHelper$goDuetWithMovie$2(this, context, enterFrom, aid, null), 2, null);
    }

    public final void LJIIJ(Activity activity, String str, Function1<? super IExternalService, Unit> function1) {
        Intrinsics.checkNotNullParameter(activity, "<set-?>");
        this.LJ = activity;
        if (!AccountProxyService.userService().isLogin() && AvOutsideServiceImpl.LIZ().abTestService().needLoginBeforeRecord()) {
            Worker.postMain(new RunnableC1303830jvO(this, str));
            return;
        }
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        Intrinsics.checkNotNull(activity);
        asyncServiceAsyncSpi.withDialog(activity);
        asyncServiceAsyncSpi.execute(function1);
    }

    public final void LJIIIIZZ(Aweme aweme, long j, int i) {
        String aid;
        IExternalService orDefault$default = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("creation_id", this.LJIIL);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LJIIIZ);
        eventMapBuilderNewBuilder.appendParam("enter_method", this.LJIIJ);
        eventMapBuilderNewBuilder.appendParam("shoot_way", this.LJIIJJI);
        if (TextUtils.isEmpty(this.LJIIIIZZ)) {
            aid = aweme.getAid();
        } else {
            aid = this.LJIIIIZZ;
        }
        eventMapBuilderNewBuilder.appendParam("duet_original_group_id", aid);
        eventMapBuilderNewBuilder.appendParam("duet_group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - j);
        eventMapBuilderNewBuilder.appendParam("status", i);
        Integer numValueOf = Integer.valueOf(this.LJJJ);
        if (numValueOf.intValue() != -1) {
            eventMapBuilderNewBuilder.appendParam("duet_from_type", numValueOf.intValue());
        }
        orDefault$default.monitorService().provideMobService().onEventV3("duet_request_permission_duration", eventMapBuilderNewBuilder.builder());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJII(AsyncAVService asyncAVService, long j, long j2) {
        String aid;
        String str;
        BizData bizData;
        String str2;
        String str3;
        Aweme aweme;
        Aweme aweme2;
        String region;
        if (this.LJJIFFI.containsKey(Long.valueOf(j2))) {
            Boolean bool = this.LJJIFFI.get(Long.valueOf(j2));
            Intrinsics.checkNotNull(bool);
            if (bool.booleanValue()) {
                LIZIZ();
                return;
            }
        }
        if (LIZJ() != null) {
            IExternalService orDefault$default = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null);
            if (TextUtils.isEmpty(this.LJIIJJI)) {
                this.LJIIJJI = "duet";
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - this.LJJIJIIJI;
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("duration", Long.valueOf(jCurrentTimeMillis));
            eventJsonBuilderNewBuilder.addValuePair("task", "entire duet loading succeed");
            TerminalMonitor.monitorStatusRate("duet_loading_success_rate", -1, eventJsonBuilderNewBuilder.build());
            int i = this.LJJJ;
            String str4 = this.LIZ;
            Intrinsics.checkNotNull(str4);
            String str5 = this.LIZIZ;
            Intrinsics.checkNotNull(str5);
            String str6 = this.LIZJ;
            Intrinsics.checkNotNull(str6);
            Aweme aweme3 = this.LJII;
            Intrinsics.checkNotNull(aweme3);
            User author = aweme3.getAuthor();
            Intrinsics.checkNotNull(author);
            Aweme aweme4 = this.LJII;
            Intrinsics.checkNotNull(aweme4);
            String aid2 = aweme4.getAid();
            Intrinsics.checkNotNull(aid2);
            DuetConfig duetConfig = new DuetConfig(i, str4, str5, str6, author, aid2, 1000);
            duetConfig.setDuetVideoWidth(this.LJJIJLIJ);
            duetConfig.setDuetVideoHeight(this.LJJIL);
            if (TextUtils.isEmpty(this.LJIIIIZZ)) {
                Aweme aweme5 = this.LJII;
                Intrinsics.checkNotNull(aweme5);
                aid = aweme5.getAid();
            } else {
                aid = this.LJIIIIZZ;
            }
            Intrinsics.checkNotNull(aid);
            duetConfig.setDuetOrigin(aid);
            duetConfig.setDuetSing(Boolean.valueOf(this.LJIJ));
            duetConfig.setDuetOriginalGroupId(this.LJJIJIIJIL);
            duetConfig.setDuetGroupId(this.LJJIJIL);
            Integer num = this.LJJIJL;
            if (num == null) {
                Aweme aweme6 = this.LJII;
                Intrinsics.checkNotNull(aweme6);
                num = aweme6.duration;
            }
            duetConfig.setDuetVideoDuration(num);
            duetConfig.setOriginDuetResourceUri(this.LJJIZ);
            if (this.LJIJ) {
                duetConfig.setChorusMethod(this.LJIIJ);
                if (Intrinsics.areEqual("chorus_feed_button", this.LJIIJJI) || Intrinsics.areEqual("chorus_panel", this.LJIIJJI)) {
                    duetConfig.setChorusMethod("feed_chorus_video");
                }
            }
            if (TextUtils.isEmpty(this.LJIILIIL) && (aweme2 = this.LJII) != null) {
                Intrinsics.checkNotNull(aweme2);
                if (aweme2.getGameInfo() != null) {
                    Aweme aweme7 = this.LJII;
                    Intrinsics.checkNotNull(aweme7);
                    Intrinsics.checkNotNullParameter(aweme7, "aweme");
                    if (aweme7.getStickerIDs() != null) {
                        String stickerIDs = aweme7.getStickerIDs();
                        Intrinsics.checkNotNull(stickerIDs);
                        if (stickerIDs.length() != 0) {
                            String stickerIDs2 = aweme7.getStickerIDs();
                            Intrinsics.checkNotNull(stickerIDs2);
                            try {
                                String str7 = ((String[]) StringsKt__StringsKt.split$default((CharSequence) stickerIDs2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).toArray(new String[0]))[0];
                                if (str7 != null) {
                                    Aweme aweme8 = this.LJII;
                                    Intrinsics.checkNotNull(aweme8);
                                    GameInfo gameInfo = aweme8.getGameInfo();
                                    Intrinsics.checkNotNull(gameInfo);
                                    duetConfig.setDuetGameScore(Integer.valueOf(gameInfo.getGameScore()));
                                    IInfoService iInfoServiceInfoService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).infoService();
                                    if (iInfoServiceInfoService == null || (region = iInfoServiceInfoService.getRegion(15)) == null) {
                                        region = "";
                                    }
                                    duetConfig.setMStickerDownloadConfig(new StickerDownloadConfig(str7, region, C1280850jKK.LIZLLL.LIZIZ()));
                                }
                            } catch (NumberFormatException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.due.due8", "ggastiid", "java/lang/NumberFormatException", ProfileManager.VERSION);
                                CrashlyticsWrapper.log("id format error");
                            }
                        }
                    }
                }
            }
            duetConfig.setOutputDir(orDefault$default.configService().cacheConfig().cacheDir());
            Aweme aweme9 = this.LJII;
            if (aweme9 != null) {
                Intrinsics.checkNotNull(aweme9);
                if (aweme9.getFromRawChallenge() != null) {
                    Aweme aweme10 = this.LJII;
                    Intrinsics.checkNotNull(aweme10);
                    if (aweme10.getFromRawChallenge().isCommerce()) {
                        Aweme aweme11 = this.LJII;
                        Intrinsics.checkNotNull(aweme11);
                        duetConfig.setDuetChallenge(aweme11.getFromRawChallenge().getChallengeName());
                    }
                }
            }
            duetConfig.setSwitchMain(this.LJJI);
            RecordConfig.Builder builder = new RecordConfig.Builder();
            builder.creationId(this.LJIIL);
            builder.startRecordTime(this.LJJIJIIJI);
            builder.videoDownloadDuration(jCurrentTimeMillis);
            builder.decompressTime(j);
            builder.shootWay(this.LJIIJJI);
            builder.enterFrom(this.LJIIIZ);
            builder.enterMethod(this.LJIIJ);
            Aweme aweme12 = this.LJII;
            Intrinsics.checkNotNull(aweme12);
            builder.groupId(aweme12.getAid());
            builder.challenge(this.LJIILJJIL);
            builder.challengeId(this.LJIILLIIL);
            builder.enableMicOnStart(this.LJIIZILJ);
            Aweme aweme13 = this.LJII;
            Intrinsics.checkNotNull(aweme13);
            builder.lastGroupId(aweme13.getAid());
            builder.musicOrigin("duet");
            ArrayList<String> arrayListLJJIIZ = ToolsExternalBusinessServiceImpl.LJJJJZI().LJJIIZ(this.LJII);
            if (arrayListLJJIIZ.size() <= 0) {
                str = "";
            } else {
                str = arrayListLJJIIZ.get(0);
            }
            Intrinsics.checkNotNull(str);
            builder.recordPresetResource(new RecordPresetResource(str, null, null, null, null, null, null, null, null, null, null, null));
            Aweme aweme14 = this.LJII;
            Intrinsics.checkNotNull(aweme14);
            VideoUrlModel videoUrlModelLJI = C13S7.LJI(aweme14.getVideo());
            if (videoUrlModelLJI != null && videoUrlModelLJI.getHitBitrate() != null) {
                builder.videoCoding(Integer.valueOf(videoUrlModelLJI.getHitBitrate().isBytevc1()));
            }
            Aweme aweme15 = this.LJII;
            Intrinsics.checkNotNull(aweme15);
            if (aweme15.duration != null) {
                Aweme aweme16 = this.LJII;
                Intrinsics.checkNotNull(aweme16);
                Intrinsics.checkNotNull(aweme16.duration);
                builder.awemeDuration(Long.valueOf(r2.intValue()));
            }
            JSONObject jSONObject = this.LJIILL;
            if (jSONObject != null) {
                Intrinsics.checkNotNull(jSONObject);
                if (jSONObject.has("star_atlas_object")) {
                    JSONObject jSONObject2 = this.LJIILL;
                    Intrinsics.checkNotNull(jSONObject2);
                    String strOptString = jSONObject2.optString("star_atlas_object", "");
                    if (!TextUtils.isEmpty(strOptString)) {
                        HashMap<String, String> map = new HashMap<>();
                        map.put("star_atlas_object", strOptString);
                        JSONObject jSONObject3 = this.LJIILL;
                        Intrinsics.checkNotNull(jSONObject3);
                        map.put("mission_id", jSONObject3.optString("mission_id"));
                        JSONObject jSONObject4 = this.LJIILL;
                        Intrinsics.checkNotNull(jSONObject4);
                        map.put("mission_type", jSONObject4.optString("mission_type"));
                        builder.starAtlasConfig(map);
                    }
                }
            }
            if (TextUtils.isEmpty(this.LJIILIIL) && (aweme = this.LJII) != null) {
                Intrinsics.checkNotNull(aweme);
                if (aweme.hasStickerID()) {
                    builder.stickers(ToolsExternalBusinessServiceImpl.LJJJJZI().LJJIIZ(this.LJII));
                }
            }
            if (!TextUtils.isEmpty(this.LJIILIIL)) {
                String strFirst = this.LJIILIIL;
                try {
                    Intrinsics.checkNotNull(strFirst);
                    boolean zContains$default = StringsKt__StringsKt.contains$default((CharSequence) strFirst, (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP, false, 2, (Object) null);
                    strFirst = strFirst;
                    if (zContains$default) {
                        String str8 = this.LJIILIIL;
                        Intrinsics.checkNotNull(str8);
                        strFirst = CollectionsKt___CollectionsKt.first((List<? extends String>) StringsKt__StringsKt.split$default((CharSequence) str8, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                    str3 = strFirst;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext.due.due1", "seconandstdue", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    str3 = strFirst;
                }
                builder.sticker(str3);
            }
            Aweme aweme17 = this.LJII;
            if (aweme17 != null) {
                Intrinsics.checkNotNull(aweme17);
                if (aweme17.getMusic() != null) {
                    Aweme aweme18 = this.LJII;
                    Intrinsics.checkNotNull(aweme18);
                    Music music = aweme18.getMusic();
                    Intrinsics.checkNotNull(music);
                    builder.musicModel(music.convertToMusicModel());
                }
            }
            if (!TextUtils.isEmpty(this.LJIJJ)) {
                builder.activityExtraJsonContent(this.LJIJJ);
            }
            if (!TextUtils.isEmpty(this.LJIJJLI)) {
                builder.activityMobContent(this.LJIJJLI);
            }
            Integer num2 = this.LJIJI;
            if (num2 != null) {
                Intrinsics.checkNotNull(num2);
                if (num2.intValue() > 0) {
                    Integer num3 = this.LJIJI;
                    Intrinsics.checkNotNull(num3);
                    builder.activityVideoType(num3.intValue());
                }
            }
            if (!TextUtils.isEmpty(this.LJIL)) {
                builder.commerceModel((CommerceModel) GsonProtectorUtils.fromJson(new Gson(), this.LJIL, CommerceModel.class));
            }
            if (!TextUtils.isEmpty(this.LJJ)) {
                CommentVideoConfig commentVideoConfig = (CommentVideoConfig) GsonProtectorUtils.fromJson(new Gson(), this.LJJ, CommentVideoConfig.class);
                Intrinsics.checkNotNull(commentVideoConfig);
                builder.commentVideoConfig(commentVideoConfig);
            }
            Aweme aweme19 = this.LJII;
            if (aweme19 != null) {
                Intrinsics.checkNotNull(aweme19);
                if (aweme19.getDesc() != null) {
                    Aweme aweme20 = this.LJII;
                    Intrinsics.checkNotNull(aweme20);
                    String desc = aweme20.getDesc();
                    Intrinsics.checkNotNull(desc);
                    builder.isDuetSingInClient(StringsKt__StringsKt.contains$default((CharSequence) desc, (CharSequence) "唱", false, 2, (Object) null));
                }
            }
            Object obj = this.LJJIIJZLJL;
            if (obj == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bizData");
                obj = Unit.INSTANCE;
            }
            if ((obj instanceof BizData) && (bizData = (BizData) obj) != null && (str2 = this.LJIIL) != null && !StringsKt__StringsKt.isBlank(str2)) {
                bizData.setCreationId(this.LJIIL);
            }
            builder.decompressTime(j);
            LIZIZ();
            IComposerSchemaService iComposerSchemaServiceComposerSchemaService = asyncAVService.composerSchemaService();
            Activity activityLIZJ = LIZJ();
            Object obj2 = this.LJJII;
            if (obj2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cameraComposer");
                obj2 = Unit.INSTANCE;
            }
            Object obj3 = this.LJJIII;
            if (obj3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editComposerCompat");
                obj3 = Unit.INSTANCE;
            }
            Object obj4 = this.LJJIIJ;
            if (obj4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("publishComposer");
                obj4 = Unit.INSTANCE;
            }
            Object obj5 = this.LJJIIJZLJL;
            if (obj5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bizData");
                obj5 = Unit.INSTANCE;
            }
            Object obj6 = this.LJJIIZI;
            Object obj7 = this.LJJIIZ;
            if (obj7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callback");
                obj7 = Unit.INSTANCE;
            }
            iComposerSchemaServiceComposerSchemaService.startCamera(activityLIZJ, obj2, obj3, obj4, null, obj5, obj6, obj7, builder.build(), duetConfig);
            return;
        }
        LJFF(this, j2);
    }

    @Override // X.InterfaceC1345410l0S
    public final void LIZ(Aweme aweme, Activity context, String enterFrom, String shootWay, String str, Challenge challenge, JSONObject jSONObject) {
        String aid;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        this.LJJIJIIJI = System.currentTimeMillis();
        CapabilityScheduler.requestOptimizedScene(CustomScene.DY_GO_DUET, Status.BEGIN);
        if (TextUtils.isEmpty(aweme.duetOriginItemId)) {
            aid = aweme.getAid();
        } else {
            aid = aweme.duetOriginItemId;
        }
        this.LJIIIIZZ = aid;
        LJIIJ(context, enterFrom, new ALambdaS1S3500000_28(aweme, this, context, enterFrom, shootWay, str, challenge, jSONObject, 1));
    }

    public final void LJ(DuetRecordShortcutConfig config, Object cameraComposer, Object editComposerCompat, Object publishComposer, Object bizData, Object obj, Object callback) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(cameraComposer, "cameraComposer");
        Intrinsics.checkNotNullParameter(editComposerCompat, "editComposerCompat");
        Intrinsics.checkNotNullParameter(publishComposer, "publishComposer");
        Intrinsics.checkNotNullParameter(bizData, "bizData");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJJII = cameraComposer;
        this.LJJIII = editComposerCompat;
        this.LJJIIJ = publishComposer;
        this.LJJIIJZLJL = bizData;
        this.LJJIIZI = obj;
        this.LJJIIZ = callback;
        if (config.LJII() != null) {
            this.LJIIL = config.LJII();
        }
        if (config.LJIILLIIL() != null) {
            this.LJIIJ = config.LJIILLIIL();
        }
        if (config.LJIJI() != null) {
            String strLJIJI = config.LJIJI();
            Intrinsics.checkNotNull(strLJIJI);
            this.LJIIJJI = strLJIJI;
        }
        if (config.LJIJJ() != null) {
            this.LJIILIIL = config.LJIJJ();
        }
        if (config.LIZLLL() != null) {
            this.LJIILLIIL = config.LIZLLL();
        }
        if (config.LIZJ() != null) {
            this.LJIJI = config.LIZJ();
        }
        if (config.LIZ() != null) {
            this.LJIJJ = config.LIZ();
        }
        if (config.LIZIZ() != null) {
            this.LJIJJLI = config.LIZIZ();
        }
        if (config.LJFF() != null) {
            this.LJIL = config.LJFF();
        }
        if (config.LJ() != null) {
            this.LJJ = config.LJ();
        }
        this.LJJIJIIJIL = config.LJIIL();
        this.LJJIJIL = config.LJIIJJI();
        this.LJIIZILJ = config.LJIILJJIL();
        Boolean boolLJIL = config.LJIL();
        if (boolLJIL != null) {
            zBooleanValue = boolLJIL.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.LJIJ = zBooleanValue;
        this.LJJI = config.LJIJJLI();
        if (config.LJIIJ() != null) {
            this.LJJIZ = config.LJIJ();
            String strLJIIJ = config.LJIIJ();
            Intrinsics.checkNotNull(strLJIIJ);
            Activity activityLJI = config.LJI();
            Intrinsics.checkNotNull(activityLJI);
            String strLJIILL = config.LJIILL();
            Intrinsics.checkNotNull(strLJIILL);
            LIZLLL(activityLJI, strLJIIJ, strLJIILL);
            return;
        }
        if (config.LJIIIZ() == null) {
            return;
        }
        Aweme awemeLJIIIZ = config.LJIIIZ();
        Intrinsics.checkNotNull(awemeLJIIIZ);
        String str = awemeLJIIIZ.duetOriginItemId;
        if (C21629519e6.LJJIJIIJI(awemeLJIIIZ)) {
            if (!TextUtils.isEmpty(str) && IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().duetWithOriginImageProfile()) {
                this.LJJIZ = awemeLJIIIZ.originDuetResourceUri;
                Intrinsics.checkNotNull(str);
                Activity activityLJI2 = config.LJI();
                Intrinsics.checkNotNull(activityLJI2);
                String strLJIILL2 = config.LJIILL();
                Intrinsics.checkNotNull(strLJIILL2);
                LIZLLL(activityLJI2, str, strLJIILL2);
                return;
            }
            Aweme awemeLJIIIZ2 = config.LJIIIZ();
            Intrinsics.checkNotNull(awemeLJIIIZ2);
            Activity activityLJI3 = config.LJI();
            Intrinsics.checkNotNull(activityLJI3);
            String strLJIILL3 = config.LJIILL();
            Intrinsics.checkNotNull(strLJIILL3);
            String strLJIJI2 = config.LJIJI();
            Intrinsics.checkNotNull(strLJIJI2);
            LIZ(awemeLJIIIZ2, activityLJI3, strLJIILL3, strLJIJI2, null, null, null);
            return;
        }
        if (!TextUtils.isEmpty(str) && IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().duetWithOriginVideoProfile()) {
            this.LJJIZ = awemeLJIIIZ.originDuetResourceUri;
            Intrinsics.checkNotNull(str);
            Activity activityLJI4 = config.LJI();
            Intrinsics.checkNotNull(activityLJI4);
            String strLJIILL4 = config.LJIILL();
            Intrinsics.checkNotNull(strLJIILL4);
            LIZLLL(activityLJI4, str, strLJIILL4);
            return;
        }
        Aweme awemeLJIIIZ3 = config.LJIIIZ();
        Intrinsics.checkNotNull(awemeLJIIIZ3);
        Activity activityLJI5 = config.LJI();
        Intrinsics.checkNotNull(activityLJI5);
        String strLJIILL5 = config.LJIILL();
        Intrinsics.checkNotNull(strLJIILL5);
        String strLJIJI3 = config.LJIJI();
        Intrinsics.checkNotNull(strLJIJI3);
        LIZ(awemeLJIIIZ3, activityLJI5, strLJIILL5, strLJIJI3, null, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(final com.ss.android.ugc.aweme.feed.model.Aweme r25, final android.app.Activity r26, java.lang.String r27, java.lang.String r28, java.lang.String r29, com.ss.android.ugc.aweme.discover.model.Challenge r30, org.json.JSONObject r31) {
        /*
            Method dump skipped, instructions count: 1235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.external.duet.DuetWithMovieComposerHelper.LJI(com.ss.android.ugc.aweme.feed.model.Aweme, android.app.Activity, java.lang.String, java.lang.String, java.lang.String, com.ss.android.ugc.aweme.discover.model.Challenge, org.json.JSONObject):void");
    }
}

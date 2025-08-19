package com.ss.android.ugc.aweme.profile.widget;

import X.C1113610eya;
import X.C1121360fB5;
import X.C1121370fB6;
import X.C1121380fB7;
import X.C1121390fB8;
import X.C1335550kkY;
import X.C464620I3t;
import X.InterfaceC1121400fB9;
import X.InterfaceC2247141Cqb;
import Y.AConsumerS112S0100000_25;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.widget.RemoteViews;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeCollectEventDispatcher;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.util.ProfileSchemaKey;
import com.ss.android.ugc.aweme.profile.widget.ProfileCollectWidgetManager;
import com.ss.android.ugc.aweme.profile.widget.model.ProfileCollectWidgetData;
import com.ss.android.ugc.aweme.profile.widget.model.ProfileCollectWidgetRepo;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS107S1200000_25;
import kotlin.jvm.internal.ALambdaS150S1100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes19.dex */
public final class ProfileCollectWidgetManager {
    public static ProfileCollectWidgetData LIZIZ;
    public static boolean LJ;
    public static final ProfileCollectWidgetManager LIZ = new ProfileCollectWidgetManager();
    public static int LIZJ = ProfileCollectWidgetRepo.LIZ.getInt("current_mode", 4);
    public static int LIZLLL = -1;
    public static final C1121370fB6 LJFF = new InterfaceC1121400fB9() { // from class: X.0fB6
        @Override // X.InterfaceC1121400fB9
        public final void po(IAwemeCollectEventDispatcher.CollectEventReason collectEventReason, Aweme aweme, boolean z) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            if (z) {
                ProfileCollectWidgetManager.LJ = true;
            }
        }
    };
    public static final C1121360fB5 LJI = new InterfaceC2247141Cqb() { // from class: X.0fB5
        @Override // X.InterfaceC2247141Cqb
        public final void onAppEnterForeground() {
        }

        @Override // X.InterfaceC2247141Cqb
        public final void onMainActivityResumed() {
        }

        @Override // X.InterfaceC2247141Cqb
        public final void onAppEnterBackGround() {
            int i;
            ProfileCollectWidgetManager profileCollectWidgetManager = ProfileCollectWidgetManager.LIZ;
            if (ProfileCollectWidgetManager.LJ || ((i = ProfileCollectWidgetManager.LIZJ) != 2 && i != 6)) {
                ProfileCollectWidgetManager.LIZJ();
                ProfileCollectWidgetManager.LJ = false;
            }
        }
    };
    public static final C1113610eya LJII = new IAccountUserService.IAccountUserChangeListener() { // from class: X.0eya
        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final /* synthetic */ AccountListenerParam getListenerParam() {
            return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final String getListenerTag() {
            return "ProfileCollectWidgetManager";
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserInfoUpdate(User user, User newUser) {
            Intrinsics.checkNotNullParameter(newUser, "newUser");
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserLogin(User user) {
            ProfileCollectWidgetManager.LIZIZ = null;
            ProfileCollectWidgetRepo.LIZ();
            ProfileCollectWidgetManager profileCollectWidgetManager = ProfileCollectWidgetManager.LIZ;
            ProfileCollectWidgetManager.LIZJ();
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserLogout(User user) {
            Intrinsics.checkNotNullParameter(user, "user");
            ProfileCollectWidgetManager.LIZIZ = null;
            ProfileCollectWidgetManager profileCollectWidgetManager = ProfileCollectWidgetManager.LIZ;
            ProfileCollectWidgetManager.LIZJ();
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserSwitched(User oldUser, User newUser) {
            Intrinsics.checkNotNullParameter(oldUser, "oldUser");
            Intrinsics.checkNotNullParameter(newUser, "newUser");
            ProfileCollectWidgetManager.LIZIZ = null;
            ProfileCollectWidgetManager profileCollectWidgetManager = ProfileCollectWidgetManager.LIZ;
            ProfileCollectWidgetManager.LJ(4, null);
            ProfileCollectWidgetRepo.LIZ();
            ProfileCollectWidgetManager.LIZJ();
        }
    };
    public static final C1121380fB7 LJIIIIZZ = new TeenModeStatusListener() { // from class: X.0fB7
        @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
        public final void onReceiveServerStatus(boolean z) {
            if (z) {
                ProfileCollectWidgetManager profileCollectWidgetManager = ProfileCollectWidgetManager.LIZ;
                ProfileCollectWidgetManager.LIZJ();
            }
        }

        @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
        public final void onTeenModeStatusChange(boolean z) {
            ProfileCollectWidgetManager profileCollectWidgetManager = ProfileCollectWidgetManager.LIZ;
            ProfileCollectWidgetManager.LIZJ();
        }
    };

    public static void LIZJ() {
        Lego.Transaction transaction = new Lego.Transaction(null);
        transaction.add(new LegoTask() { // from class: com.ss.android.ugc.aweme.profile.widget.ProfileCollectWidgetManager$manualUpdate$1
            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
            public final /* synthetic */ Worker.Result doWork() {
                return LegoTask.CC.$default$doWork(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ Condition getCondition() {
                return LegoTask.CC.$default$getCondition(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ int getPriority() {
                return LegoTask.CC.$default$getPriority(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ ResourceType getResourceType() {
                return LegoTask.CC.$default$getResourceType(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ ScheduleType getScheduleType() {
                return LegoTask.CC.$default$getScheduleType(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask
            public final /* synthetic */ int getState() {
                return LegoTask.CC.$default$getState(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ Worker getWorker() {
                LegoComponent.CC.$default$getWorker(this);
                return this;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ String key() {
                return getClass().getSimpleName();
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask
            public final /* synthetic */ ProcessType process() {
                return ProcessType.MAIN;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask
            public final /* synthetic */ boolean serialExecute() {
                return LegoTask.CC.$default$serialExecute(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoComponent
            public final /* synthetic */ int targetProcess() {
                return LegoComponent.CC.$default$targetProcess(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoComponent
            public final /* synthetic */ TriggerType triggerType() {
                return TriggerType.TASK_BOOT_FINISH;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask
            public final WorkType type() {
                return WorkType.BACKGROUND;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
            public final void run(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                ProfileCollectWidgetManager profileCollectWidgetManager = ProfileCollectWidgetManager.LIZ;
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                MyCollectionWidgetAction.f.getClass();
                C464620I3t.LIZJ(applicationContext, null, MyCollectionWidgetAction.g);
            }
        });
        transaction.commit();
    }

    public static String LIZ() {
        Uri.Builder builderAppendQueryParameter = Uri.parse("aweme://user/homepage").buildUpon().appendQueryParameter(ProfileSchemaKey.TARGET_LANDING_TAB.getKeyStr(), "16").appendQueryParameter(ProfileSchemaKey.TARGET_LANDING_FAVORITE_SUB_TAB.getKeyStr(), "0");
        MyCollectionWidgetAction.f.getClass();
        String string = builderAppendQueryParameter.appendQueryParameter("enter_from", MyCollectionWidgetAction.g.getValue()).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Subscribe
    public final void favoritesFolderVideoMoveEventHappened(C1121390fB8 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ != null) {
            LJ = true;
        }
    }

    @Subscribe
    public final void updateOnMusicCollectEventHappened(C1335550kkY event) {
        Intrinsics.checkNotNullParameter(event, "event");
        MusicModel musicModel = event.LIZIZ;
        if (musicModel != null && musicModel.getMusic() != null && event.LIZ == 1) {
            LJ = true;
        }
    }

    public final void LIZLLL(boolean z) {
        try {
            AccountProxyService.userService().removeUserChangeListener(LJII);
            ComplianceServiceProvider.teenModeService().removeTeenModeStatusListener(LJIIIIZZ);
            IIMMainProxy imMainProxy = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getImMainProxy();
            if (imMainProxy != null) {
                imMainProxy.unregisterAppStateCallback(LJI);
            }
            EventBus.getDefault().unregister(this);
            if (z) {
                Keva keva = ProfileCollectWidgetRepo.LIZ;
                ProfileCollectWidgetRepo.LIZ.storeInt("current_mode", -1);
            }
            LIZIZ = null;
            ALog.e("ProfileCollectWidgetManager", "removeObservers().");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.w.pro74", "remobs2", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("ProfileCollectWidgetManager", "removeObservers() failed.");
        }
    }

    public static String LIZIZ(ProfileCollectWidgetData profileCollectWidgetData) {
        LIZLLL = profileCollectWidgetData.getType();
        int type = profileCollectWidgetData.getType();
        if (type != 1) {
            if (type != 2) {
                if (type != 14) {
                    return LIZ();
                }
                Uri.Builder builderAppendQueryParameter = Uri.parse("aweme://user/homepage").buildUpon().appendQueryParameter(ProfileSchemaKey.TARGET_LANDING_TAB.getKeyStr(), "16").appendQueryParameter(ProfileSchemaKey.TARGET_LANDING_FAVORITE_SUB_TAB.getKeyStr(), "13");
                String keyStr = ProfileSchemaKey.TARGET_LANDING_SCHEMA.getKeyStr();
                Uri.Builder builderAppendQueryParameter2 = Uri.parse("//user/my_collection_activity").buildUpon().appendQueryParameter("folder_id", profileCollectWidgetData.getId()).appendQueryParameter("user_favorites_type_key", "0").appendQueryParameter("open_fav_detail", "true").appendQueryParameter("is_my_profile", "true");
                MyCollectionWidgetAction.f.getClass();
                AppWidgetKey appWidgetKey = MyCollectionWidgetAction.g;
                String string = builderAppendQueryParameter2.appendQueryParameter("enter_from", appWidgetKey.getValue()).build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                String string2 = builderAppendQueryParameter.appendQueryParameter(keyStr, string).appendQueryParameter("enter_from", appWidgetKey.getValue()).build().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                return string2;
            }
            return LIZ();
        }
        Uri.Builder builderAppendQueryParameter3 = Uri.parse("aweme://user/homepage").buildUpon().appendQueryParameter(ProfileSchemaKey.TARGET_LANDING_TAB.getKeyStr(), "16").appendQueryParameter(ProfileSchemaKey.TARGET_LANDING_FAVORITE_SUB_TAB.getKeyStr(), "5");
        MyCollectionWidgetAction.f.getClass();
        String string3 = builderAppendQueryParameter3.appendQueryParameter("enter_from", MyCollectionWidgetAction.g.getValue()).build().toString();
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        return string3;
    }

    public static void LJ(final int i, final ProfileCollectWidgetData profileCollectWidgetData) {
        Lego.Transaction transaction = new Lego.Transaction(null);
        transaction.add(new LegoTask() { // from class: com.ss.android.ugc.aweme.profile.widget.ProfileCollectWidgetManager$updateWidgetsUI$1
            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
            public final /* synthetic */ Worker.Result doWork() {
                return LegoTask.CC.$default$doWork(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ Condition getCondition() {
                return LegoTask.CC.$default$getCondition(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ int getPriority() {
                return LegoTask.CC.$default$getPriority(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ ResourceType getResourceType() {
                return LegoTask.CC.$default$getResourceType(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ ScheduleType getScheduleType() {
                return LegoTask.CC.$default$getScheduleType(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask
            public final /* synthetic */ int getState() {
                return LegoTask.CC.$default$getState(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ Worker getWorker() {
                LegoComponent.CC.$default$getWorker(this);
                return this;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
            public final /* synthetic */ String key() {
                return getClass().getSimpleName();
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask
            public final /* synthetic */ ProcessType process() {
                return ProcessType.MAIN;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask
            public final /* synthetic */ boolean serialExecute() {
                return LegoTask.CC.$default$serialExecute(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoComponent
            public final /* synthetic */ int targetProcess() {
                return LegoComponent.CC.$default$targetProcess(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoComponent
            public final /* synthetic */ TriggerType triggerType() {
                return TriggerType.TASK_BOOT_FINISH;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask
            public final WorkType type() {
                return WorkType.BACKGROUND;
            }

            /* JADX WARN: Type inference failed for: r0v36, types: [T, kotlin.Unit] */
            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
            public final void run(Context context) {
                String schema;
                Intrinsics.checkNotNullParameter(context, "context");
                ProfileCollectWidgetManager profileCollectWidgetManager = ProfileCollectWidgetManager.LIZ;
                int i2 = i;
                ProfileCollectWidgetData profileCollectWidgetData2 = profileCollectWidgetData;
                ProfileCollectWidgetManager.LIZLLL = -1;
                MyCollectionWidgetAction myCollectionWidgetAction = MyCollectionWidgetAction.f;
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    int i3 = R.drawable.__res_0x7f080123;
                    int i4 = R.id.djl;
                    switch (i2) {
                        case 0:
                            String schema2 = ProfileCollectWidgetManager.LIZ();
                            myCollectionWidgetAction.getClass();
                            Intrinsics.checkNotNullParameter(schema2, "schema");
                            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                            AppWidgetUtils.LIZ.getClass();
                            InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
                            AppWidgetKey appWidgetKey = MyCollectionWidgetAction.g;
                            installStatusUtilLIZIZ.getClass();
                            for (int i5 : InstallStatusUtil.LJ(applicationContext, appWidgetKey)) {
                                RemoteViews remoteViews = new RemoteViews(applicationContext.getPackageName(), R.layout.__res_0x7f0d0054);
                                PendingIntent pendingIntentLJIILLIIL = MyCollectionWidgetAction.f.LJIILLIIL(i5, applicationContext, MyCollectionWidgetAction.g, schema2, String.valueOf(R.id.container), "widget", MyCollectionWidgetAction.h.invoke(), null);
                                MyCollectionWidgetAction.LJJIJL(remoteViews);
                                remoteViews.setImageViewResource(R.id.djl, R.drawable.__res_0x7f080123);
                                remoteViews.setTextViewText(R.id.uvg, applicationContext.getString(R.string.__res_0x7f11003c));
                                remoteViews.setOnClickPendingIntent(R.id.container, pendingIntentLJIILLIIL);
                                C464620I3t.LJ(i5, remoteViews, null);
                            }
                            break;
                        case 1:
                            String string = Uri.parse("aweme://teen_mode_only/main").buildUpon().build().toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            myCollectionWidgetAction.getClass();
                            Context applicationContext2 = AppContextManager.INSTANCE.getApplicationContext();
                            AppWidgetUtils.LIZ.getClass();
                            InstallStatusUtil installStatusUtilLIZIZ2 = AppWidgetUtils.LIZIZ();
                            AppWidgetKey appWidgetKey2 = MyCollectionWidgetAction.g;
                            installStatusUtilLIZIZ2.getClass();
                            for (int i6 : InstallStatusUtil.LJ(applicationContext2, appWidgetKey2)) {
                                RemoteViews remoteViews2 = new RemoteViews(applicationContext2.getPackageName(), R.layout.__res_0x7f0d0056);
                                remoteViews2.setOnClickPendingIntent(R.id.container, MyCollectionWidgetAction.f.LJIILLIIL(i6, applicationContext2, MyCollectionWidgetAction.g, string, String.valueOf(R.id.container), "widget", MyCollectionWidgetAction.h.invoke(), null));
                                C464620I3t.LJ(i6, remoteViews2, null);
                            }
                            break;
                        case 2:
                            if (profileCollectWidgetData2 != null) {
                                String schema3 = ProfileCollectWidgetManager.LIZIZ(profileCollectWidgetData2);
                                myCollectionWidgetAction.getClass();
                                Intrinsics.checkNotNullParameter(schema3, "schema");
                                final Context context2 = AppContextManager.INSTANCE.getApplicationContext();
                                final ImageModel cover = profileCollectWidgetData2.getCover();
                                Keva keva = ProfileCollectWidgetRepo.LIZ;
                                final float fDp2px = UnitUtils.dp2px(155.0d);
                                final float fDp2px2 = UnitUtils.dp2px(155.0d);
                                final float fDp2px3 = UnitUtils.dp2px(24.0d);
                                Intrinsics.checkNotNullParameter(context2, "context");
                                Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0Go0
                                    @Override // io.reactivex.ObservableOnSubscribe
                                    public final void subscribe(final ObservableEmitter<Bitmap> it) {
                                        Intrinsics.checkNotNullParameter(it, "it");
                                        ImageModel imageModel = cover;
                                        if (imageModel != null && imageModel.getUrls() != null && cover.getUrls().size() > 0) {
                                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(cover.getUrls()));
                                            lightenImageRequestBuilderLoad.with(context2);
                                            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.RGB_565);
                                            final Context context3 = context2;
                                            final float f = fDp2px;
                                            final float f2 = fDp2px2;
                                            final float f3 = fDp2px3;
                                            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0Go1
                                                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                                public final void onCompleted(Bitmap bitmap) {
                                                    if (bitmap != null && !bitmap.isRecycled()) {
                                                        ObservableEmitter<Bitmap> observableEmitter = it;
                                                        Keva keva2 = ProfileCollectWidgetRepo.LIZ;
                                                        observableEmitter.onNext(ProfileCollectWidgetRepo.LIZIZ(f, f2, f3, context3, bitmap));
                                                        return;
                                                    }
                                                    try {
                                                        Keva keva3 = ProfileCollectWidgetRepo.LIZ;
                                                        Context context4 = context3;
                                                        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context4.getResources(), R.color.BGPrimary);
                                                        Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(...)");
                                                        it.onNext(ProfileCollectWidgetRepo.LIZIZ(f, f2, f3, context4, bitmapDecodeResource));
                                                    } catch (Throwable th) {
                                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.w.mo.ProfileCollectWidgetRepo$createLoadImageObservable$1$1", "ocom21", "java/lang/Throwable", ProfileManager.VERSION);
                                                        StringBuilder sb = StringBuilderCache.get();
                                                        sb.append("createLoadImageObservable() err, ");
                                                        sb.append(th.getMessage());
                                                        PandaLog.LIZLLL("ProfileCollectWidgetRepo", StringBuilderCache.release(sb));
                                                    }
                                                }

                                                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                                public final void onFailed(Throwable th) {
                                                    try {
                                                        Keva keva2 = ProfileCollectWidgetRepo.LIZ;
                                                        Context context4 = context3;
                                                        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context4.getResources(), R.color.BGPrimary);
                                                        Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(...)");
                                                        it.onNext(ProfileCollectWidgetRepo.LIZIZ(f, f2, f3, context4, bitmapDecodeResource));
                                                    } catch (Throwable th2) {
                                                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pr.w.mo.ProfileCollectWidgetRepo$createLoadImageObservable$1$1", "ofai", "java/lang/Throwable", ProfileManager.VERSION);
                                                        StringBuilder sb = StringBuilderCache.get();
                                                        sb.append("createLoadImageObservable() err, ");
                                                        sb.append(th2.getMessage());
                                                        PandaLog.LIZLLL("ProfileCollectWidgetRepo", StringBuilderCache.release(sb));
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        Keva keva2 = ProfileCollectWidgetRepo.LIZ;
                                        Context context4 = context2;
                                        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context4.getResources(), R.color.BGPrimary);
                                        Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(...)");
                                        it.onNext(ProfileCollectWidgetRepo.LIZIZ(fDp2px, fDp2px2, fDp2px3, context4, bitmapDecodeResource));
                                    }
                                });
                                Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                                observableCreate.subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS107S1200000_25(context2, profileCollectWidgetData2, schema3, 9), 98), new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(499), 98));
                                break;
                            }
                            break;
                        case 3:
                            String string2 = Uri.parse("aweme://user/homepage").buildUpon().appendQueryParameter("target_landing_area", "login").build().toString();
                            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                            myCollectionWidgetAction.getClass();
                            final Context context3 = AppContextManager.INSTANCE.getApplicationContext();
                            Keva keva2 = ProfileCollectWidgetRepo.LIZ;
                            final float fDp2px4 = UnitUtils.dp2px(155.0d);
                            final float fDp2px5 = UnitUtils.dp2px(72.0d);
                            Intrinsics.checkNotNullParameter(context3, "context");
                            final float f = 0.0f;
                            Observable observableCreate2 = Observable.create(new ObservableOnSubscribe() { // from class: X.0Go3
                                public final /* synthetic */ String LIZ = "profile_collect_widget_un_login_ic.png";

                                @Override // io.reactivex.ObservableOnSubscribe
                                public final void subscribe(final ObservableEmitter<Bitmap> it) {
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    String str = this.LIZ;
                                    final Context context4 = context3;
                                    final float f2 = fDp2px4;
                                    final float f3 = fDp2px5;
                                    final float f4 = f;
                                    C19427610sp.LIZLLL(str, new DummyImageLoadListener() { // from class: X.0Go2
                                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                        public final void onCompleted(Bitmap bitmap) {
                                            if (bitmap != null && !bitmap.isRecycled()) {
                                                Keva keva3 = ProfileCollectWidgetRepo.LIZ;
                                                it.onNext(ProfileCollectWidgetRepo.LIZIZ(f2, f3, f4, context4, bitmap));
                                                return;
                                            }
                                            try {
                                                Keva keva4 = ProfileCollectWidgetRepo.LIZ;
                                                Context context5 = context4;
                                                Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context5.getResources(), R.color.BGPrimary);
                                                Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(...)");
                                                it.onNext(ProfileCollectWidgetRepo.LIZIZ(f2, f3, f4, context5, bitmapDecodeResource));
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.w.mo.ProfileCollectWidgetRepo$loadImageForUnLoginMode$1$1", "ocom21", "java/lang/Throwable", ProfileManager.VERSION);
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("loadImageForUnLoginMode() err, ");
                                                sb.append(th.getMessage());
                                                PandaLog.LIZLLL("ProfileCollectWidgetRepo", StringBuilderCache.release(sb));
                                            }
                                        }

                                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                        public final void onFailed(Throwable th) {
                                            try {
                                                Keva keva3 = ProfileCollectWidgetRepo.LIZ;
                                                Context context5 = context4;
                                                Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context5.getResources(), R.color.BGPrimary);
                                                Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(...)");
                                                it.onNext(ProfileCollectWidgetRepo.LIZIZ(f2, f3, f4, context5, bitmapDecodeResource));
                                            } catch (Throwable th2) {
                                                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pr.w.mo.ProfileCollectWidgetRepo$loadImageForUnLoginMode$1$1", "ofai", "java/lang/Throwable", ProfileManager.VERSION);
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("loadImageForUnLoginMode() err, ");
                                                sb.append(th2.getMessage());
                                                PandaLog.LIZLLL("ProfileCollectWidgetRepo", StringBuilderCache.release(sb));
                                            }
                                        }
                                    });
                                }
                            });
                            Intrinsics.checkNotNullExpressionValue(observableCreate2, "create(...)");
                            observableCreate2.subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS150S1100000_25(context3, string2, 11), 98), new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(LivePhotoEditExperiments.DEFAULT), 98));
                            break;
                        case 4:
                            String strLIZ = ProfileCollectWidgetManager.LIZ();
                            myCollectionWidgetAction.getClass();
                            MyCollectionWidgetAction.LJJIJLIJ(strLIZ);
                            break;
                        case 5:
                            String schema4 = ProfileCollectWidgetManager.LIZ();
                            myCollectionWidgetAction.getClass();
                            Intrinsics.checkNotNullParameter(schema4, "schema");
                            Context applicationContext3 = AppContextManager.INSTANCE.getApplicationContext();
                            AppWidgetUtils.LIZ.getClass();
                            InstallStatusUtil installStatusUtilLIZIZ3 = AppWidgetUtils.LIZIZ();
                            AppWidgetKey appWidgetKey3 = MyCollectionWidgetAction.g;
                            installStatusUtilLIZIZ3.getClass();
                            for (int i7 : InstallStatusUtil.LJ(applicationContext3, appWidgetKey3)) {
                                RemoteViews remoteViews3 = new RemoteViews(applicationContext3.getPackageName(), R.layout.__res_0x7f0d0054);
                                PendingIntent pendingIntentLJIILLIIL2 = MyCollectionWidgetAction.f.LJIILLIIL(i7, applicationContext3, MyCollectionWidgetAction.g, schema4, String.valueOf(R.id.container), "widget", MyCollectionWidgetAction.h.invoke(), null);
                                MyCollectionWidgetAction.LJJIJL(remoteViews3);
                                remoteViews3.setTextViewText(R.id.uvg, applicationContext3.getString(R.string.__res_0x7f11712b));
                                remoteViews3.setImageViewResource(R.id.djl, R.drawable.__res_0x7f085188);
                                remoteViews3.setOnClickPendingIntent(R.id.container, pendingIntentLJIILLIIL2);
                                C464620I3t.LJ(i7, remoteViews3, null);
                            }
                            break;
                        case 6:
                            if (profileCollectWidgetData2 == null) {
                                schema = ProfileCollectWidgetManager.LIZ();
                            } else {
                                schema = ProfileCollectWidgetManager.LIZIZ(profileCollectWidgetData2);
                            }
                            myCollectionWidgetAction.getClass();
                            Intrinsics.checkNotNullParameter(schema, "schema");
                            Context applicationContext4 = AppContextManager.INSTANCE.getApplicationContext();
                            AppWidgetUtils.LIZ.getClass();
                            InstallStatusUtil installStatusUtilLIZIZ4 = AppWidgetUtils.LIZIZ();
                            AppWidgetKey appWidgetKey4 = MyCollectionWidgetAction.g;
                            installStatusUtilLIZIZ4.getClass();
                            int[] iArrLJ = InstallStatusUtil.LJ(applicationContext4, appWidgetKey4);
                            int length = iArrLJ.length;
                            int i8 = 0;
                            while (i8 < length) {
                                int i9 = iArrLJ[i8];
                                RemoteViews remoteViews4 = new RemoteViews(applicationContext4.getPackageName(), R.layout.__res_0x7f0d0054);
                                PendingIntent pendingIntentLJIILLIIL3 = MyCollectionWidgetAction.f.LJIILLIIL(i9, applicationContext4, MyCollectionWidgetAction.g, schema, String.valueOf(R.id.container), "widget", MyCollectionWidgetAction.h.invoke(), null);
                                MyCollectionWidgetAction.LJJIJL(remoteViews4);
                                remoteViews4.setImageViewResource(i4, i3);
                                remoteViews4.setTextViewText(R.id.uvg, applicationContext4.getString(R.string.__res_0x7f11712c));
                                remoteViews4.setOnClickPendingIntent(R.id.container, pendingIntentLJIILLIIL3);
                                C464620I3t.LJ(i9, remoteViews4, null);
                                i8++;
                                i3 = R.drawable.__res_0x7f080123;
                                i4 = R.id.djl;
                            }
                            break;
                    }
                    callResult.value = Unit.INSTANCE;
                }
                callScope.getCallResult();
                ProfileCollectWidgetManager.LIZJ = i2;
                Keva keva3 = ProfileCollectWidgetRepo.LIZ;
                keva3.storeInt("current_mode", i2);
                keva3.storeInt("current_data_type", ProfileCollectWidgetManager.LIZLLL);
            }
        });
        transaction.commit();
    }
}

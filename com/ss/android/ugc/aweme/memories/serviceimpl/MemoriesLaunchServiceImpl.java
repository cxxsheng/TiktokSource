package com.ss.android.ugc.aweme.memories.serviceimpl;

import X.C0LCR;
import X.C1381520lwh;
import X.C1387290m60;
import X.C1387490m6K;
import X.C1387510m6M;
import X.C1387520m6N;
import X.C1387660m6b;
import X.C1387700m6f;
import X.C2268221DjV;
import X.C535270KsE;
import X.C677010QaG;
import X.C717970RzE;
import X.InterfaceC497690JWy;
import X.InterfaceC765020Tsv;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryHelperImpl;
import com.ss.android.ugc.aweme.memories.player.MemoriesPlayerView;
import com.ss.android.ugc.aweme.memories.player.model.MemoriesFeedParams;
import com.ss.android.ugc.aweme.memories.player.widgets.MemoriesDataExt;
import com.ss.android.ugc.aweme.memories.player.widgets.MemoriesFeedsUIExt;
import com.ss.android.ugc.aweme.memories.settings.MemoriesPlayerRefactor;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesLaunchService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IStartEditPageCallback;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.ShareMemoryMockFav;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfigKt;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Mob;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.PlaceholderAweme;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniScenario;
import com.ss.android.ugc.aweme.tools.infini.core.MemoriesPlayerData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS45S2000000_29;
import kotlin.jvm.internal.ALambdaS7S2400000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes24.dex */
public final class MemoriesLaunchServiceImpl implements IMemoriesLaunchService {

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesLaunchServiceImpl$startEditPage$1", f = "MemoriesLaunchServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesLaunchServiceImpl$startEditPage$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ FragmentActivity $activity;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FragmentActivity fragmentActivity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$activity = fragmentActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$activity, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                C0LCR.LIZ.getClass();
                C1387660m6b.LIZ().LIZIZ(this.$activity);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesLaunchService
    public final int getPastMemoryLaunchTime(String version) {
        InterfaceC497690JWy accountService;
        User curUser;
        String secUid;
        Intrinsics.checkNotNullParameter(version, "version");
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null && (curUser = accountService.getCurUser()) != null && (secUid = curUser.getSecUid()) != null) {
            return C1387510m6M.LIZ(version, secUid);
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesLaunchService
    public final Object getMemoriesPlayerView(ViewGroup rootView, Object params) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof VideoViewHolderProducerParams) {
            return new MemoriesPlayerView(rootView, (VideoViewHolderProducerParams) params);
        }
        throw new IllegalArgumentException("memories player 参数异常！");
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesLaunchService
    public final void startMemoriesFeedsPage(FragmentActivity ctx, List<? extends Aweme> list) {
        LaunchConfig launchConfigLauncherConfig;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(list, "list");
        if (ShareMemoryMockFav.INSTANCE.mockFav()) {
            List<Aweme> list2 = MemoriesDataCenter.LIZ;
            List awemes = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            Intrinsics.checkNotNullParameter(awemes, "awemes");
            ArrayList arrayList = (ArrayList) MemoriesDataCenter.LJIIIIZZ;
            arrayList.clear();
            arrayList.addAll(awemes);
            launchConfigLauncherConfig = LaunchConfigKt.launcherConfig(AFLambdaS387S0000000_29.get$arr$(138));
        } else {
            launchConfigLauncherConfig = LaunchConfigKt.launcherConfig(AFLambdaS387S0000000_29.get$arr$(140));
        }
        IMemoriesLaunchService.DefaultImpls.startMemoriesFeedsPage$default(this, ctx, launchConfigLauncherConfig, null, 4, null);
    }

    public static void LIZ(Context context, LaunchConfig launchConfig) {
        String enterMethod;
        String enterFrom;
        String enterFrom2;
        Lazy<Keva> lazy = LocalMemoryHelperImpl.LIZLLL;
        boolean zCheckLocalMemoryPermission = C1387290m60.LIZ().checkLocalMemoryPermission(context);
        Mob mob = launchConfig.getMob();
        if (mob == null || (enterMethod = mob.getEnterMethod()) == null) {
            enterMethod = "unknow";
        }
        Mob mob2 = launchConfig.getMob();
        if (mob2 == null || (enterFrom = mob2.getEnterFrom()) == null) {
            enterFrom = "unknown";
        }
        launchConfig.getScene();
        MemoriesPlayerMob.LJIILJJIL(enterMethod, enterFrom, zCheckLocalMemoryPermission, launchConfig);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PlaceholderAweme());
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(C1387520m6N.LJI(arrayList));
        if (((Boolean) MemoriesPlayerRefactor.LIZ.getValue()).booleanValue()) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            Activity activity = (Activity) context;
            Intent intentPutExtra = C717970RzE.LIZ(activity, InfiniScenario.MEMORIES_PLAYER, new MemoriesPlayerData(launchConfig)).putExtra("infini_composer", CreationDslKt.infini(AFLambdaS375S0000000_18.get$arr$(27)));
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            C717970RzE.LIZIZ(activity, intentPutExtra);
            return;
        }
        DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
        MemoriesFeedParams memoriesFeedParams = new MemoriesFeedParams();
        memoriesFeedParams.setLaunchConfig(launchConfig);
        memoriesFeedParams.setEventType("inside_flashback");
        memoriesFeedParams.setEnterFrom("inside_flashback");
        Mob mob3 = launchConfig.getMob();
        if (mob3 != null) {
            enterFrom2 = mob3.getEnterFrom();
        } else {
            enterFrom2 = null;
        }
        memoriesFeedParams.setPreviousPage(enterFrom2);
        detailFeedRouterBuildRoute.feedParam(memoriesFeedParams);
        detailFeedRouterBuildRoute.uiExtension(MemoriesFeedsUIExt.class);
        detailFeedRouterBuildRoute.dataExtension(MemoriesDataExt.class, listListOf);
        detailFeedRouterBuildRoute.open();
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesLaunchService
    public final void startMemoriesFeedsPage(final FragmentActivity ctx, final LaunchConfig config, final Function1<? super Boolean, Unit> function1) {
        String enterFrom;
        Mob mob;
        InterfaceC497690JWy accountService;
        User curUser;
        String secUid;
        String enterMethod;
        String enterFrom2;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(config, "config");
        C1387700m6f.LIZ("memories startMemoriesFeedsPage:start");
        IMemoriesService iMemoriesServiceMemoriesService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService();
        Mob mob2 = config.getMob();
        String str = "unknown";
        if (mob2 == null || (enterFrom = mob2.getEnterFrom()) == null) {
            enterFrom = "unknown";
        }
        MemoriesPlayerMob.LJIJI(ctx, enterFrom);
        if ((C1387520m6N.LIZIZ(config) || C1387520m6N.LIZJ(config)) && ((mob = config.getMob()) == null || (enterMethod = mob.getEnterMethod()) == null || !enterMethod.equals("click_favourite_tab"))) {
            String str2 = C535270KsE.LIZ.format(new Date());
            Keva keva = C535270KsE.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1381520lwh.LIZIZ());
            sb.append("_has_enter_player_toady_%s");
            String str3 = String.format(StringBuilderCache.release(sb), Arrays.copyOf(new Object[]{str2}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            keva.storeBoolean(str3, true);
            String version = IMemoriesService.DefaultImpls.getMemoryVersion$default(iMemoriesServiceMemoriesService, null, 1, null);
            InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
            if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null && (curUser = accountService.getCurUser()) != null && (secUid = curUser.getSecUid()) != null) {
                Intrinsics.checkNotNullParameter(version, "version");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("key_launcher_");
                sb2.append(secUid);
                sb2.append("_launch_time_");
                sb2.append(version);
                keva.storeInt(StringBuilderCache.release(sb2), C1387510m6M.LIZ(version, secUid) + 1);
                if (!C1387520m6N.LIZLLL(config) && !C1387490m6K.LIZ(secUid, version)) {
                    iMemoriesServiceMemoriesService.reportPastMemoryAlbums(CollectionsKt__CollectionsJVMKt.listOf(version), 1, new ALambdaS45S2000000_29(secUid, version, 3), AFLambdaS377S0000000_19.get$arr$(400));
                }
            }
        }
        if (config.getVerifyAuthorization()) {
            ILocalMemoryHelper iLocalMemoryHelperLocalMemoryHelper = iMemoriesServiceMemoriesService.localMemoryHelper();
            Mob mob3 = config.getMob();
            if (mob3 != null && (enterFrom2 = mob3.getEnterFrom()) != null) {
                str = enterFrom2;
            }
            iLocalMemoryHelperLocalMemoryHelper.ensureLocalMemoryCanShow(ctx, str, config, new Function2<Boolean, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesLaunchServiceImpl.startMemoriesFeedsPage.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2) {
                    String enterFrom3;
                    boolean zBooleanValue = bool.booleanValue();
                    boolean zBooleanValue2 = bool2.booleanValue();
                    if (zBooleanValue) {
                        Lazy<Keva> lazy = LocalMemoryHelperImpl.LIZLLL;
                        C1387290m60.LIZ().LIZLLL(ctx, C677010QaG.LIZLLL(config));
                        MemoriesLaunchServiceImpl memoriesLaunchServiceImpl = this;
                        FragmentActivity fragmentActivity = ctx;
                        LaunchConfig launchConfig = config;
                        memoriesLaunchServiceImpl.getClass();
                        MemoriesLaunchServiceImpl.LIZ(fragmentActivity, launchConfig);
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("memories startMemoriesFeedsPage-ensureLocalMemoryCanShow result=");
                    sb3.append(zBooleanValue);
                    sb3.append("; initiative=");
                    sb3.append(zBooleanValue2);
                    C1387700m6f.LIZ(StringBuilderCache.release(sb3));
                    Function1<Boolean, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(Boolean.valueOf(zBooleanValue));
                    }
                    if (zBooleanValue2) {
                        LaunchConfig launchConfig2 = config;
                        Mob mob4 = launchConfig2.getMob();
                        if (mob4 == null || (enterFrom3 = mob4.getEnterFrom()) == null) {
                            enterFrom3 = "unknown";
                        }
                        Mob mob5 = config.getMob();
                        if (mob5 == null || mob5.getMobTitle() == null) {
                            config.getScene();
                        }
                        MemoriesPlayerMob.LJI(zBooleanValue, enterFrom3, launchConfig2);
                    }
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        if (iMemoriesServiceMemoriesService.localMemoryHelper().checkLocalMemoryPermission(ctx)) {
            C1387700m6f.LIZ("memories startMemoriesFeedsPage-prepareLocalMemories");
            Lazy<Keva> lazy = LocalMemoryHelperImpl.LIZLLL;
            C1387290m60.LIZ().LIZLLL(ctx, C677010QaG.LIZLLL(config));
        }
        C1387700m6f.LIZ("memories startMemoriesFeedsPage-actualGoPlayer");
        LIZ(ctx, config);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesLaunchService
    public final void startEditPage(FragmentActivity activity, LaunchConfig config, String composerConfig, String str, IStartEditPageCallback iStartEditPageCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(composerConfig, "composerConfig");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AnonymousClass1(activity, null), 2, null);
        IExternalService.Companion.asyncSpi(null).execute(new ALambdaS7S2400000_12(this, config, composerConfig, activity, iStartEditPageCallback, str, 1));
    }
}

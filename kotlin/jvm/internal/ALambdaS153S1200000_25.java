package kotlin.jvm.internal;

import X.C1040103vI;
import X.C1099170ebI;
import X.C1102220egD;
import X.C1104920ekZ;
import X.C1105170eky;
import X.C1105510elW;
import X.C1132360fSp;
import X.C1133120fU3;
import X.C1141390fhO;
import X.C1141410fhQ;
import X.C1147850fro;
import X.C1157360g79;
import X.C1788920wXn;
import X.C19362310iI;
import X.C910510Zh0;
import Y.AConsumerS112S0100000_25;
import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.view.ILuckyLynxView;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.module.BaseCampaignPresenter;
import com.ss.android.ugc.aweme.closefriends.moment.MomentListFragment;
import com.ss.android.ugc.aweme.closefriends.moment.api.IMomentFeedApi;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.closefriends.service.MomentVersionScene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.deeplink.route.SearchMiuiWidgetDeeplinkRoute;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lottie.AnimationDelegate;
import com.ss.android.ugc.aweme.lottie.NewAnimationDelegate;
import com.ss.android.ugc.aweme.normalize.NormalizedExtendData;
import com.ss.android.ugc.aweme.share_fission.request_api.share_done_api.ShareFissionFeedShareDoneApi;
import com.ss.android.ugc.aweme.share_fission.view_model.ShareFissionFeedVM;
import com.ss.android.ugc.aweme.task.business.BizContactFollowTaskServiceImpl;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.core.api.ITaskService;
import com.ss.android.ugc.aweme.task.core.api.IUploadCallback;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.aweme.task.handler.BaseUGBizTaskHandler;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.pendant.atom.impl.task.CountDownTaskBaseServiceImpl;
import com.ss.android.ugc.pendant_base.normalize.component.NormalizedExtendComponent;
import com.ss.android.ugc.push.permission_dialog.pushnotification.RewardPushNotification;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes19.dex */
public class ALambdaS153S1200000_25 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S1200000_25(FrameLayout frameLayout, String str, BaseCampaignPresenter baseCampaignPresenter, int i) {
        super(0);
        this.$t = i;
        this.l1 = frameLayout;
        this.s0 = str;
        this.l2 = baseCampaignPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S1200000_25(MomentListFragment momentListFragment, Activity activity, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = momentListFragment;
        this.l1 = activity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S1200000_25(SearchMiuiWidgetDeeplinkRoute searchMiuiWidgetDeeplinkRoute, Context context, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = searchMiuiWidgetDeeplinkRoute;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS153S1200000_25(NewAnimationDelegate newAnimationDelegate, NewAnimationDelegate newAnimationDelegate2, String str, Function2<? super Boolean, ? super String, Unit> function2) {
        super(0);
        this.$t = function2;
        this.l2 = newAnimationDelegate;
        this.s0 = newAnimationDelegate2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S1200000_25(ShareFissionFeedVM shareFissionFeedVM, Aweme aweme, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = shareFissionFeedVM;
        this.l1 = aweme;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS153S1200000_25(BizContactFollowTaskServiceImpl bizContactFollowTaskServiceImpl, BizContactFollowTaskServiceImpl bizContactFollowTaskServiceImpl2, String str, Function2<? super Boolean, ? super C1105510elW, Unit> function2) {
        super(0);
        this.$t = function2;
        this.l2 = bizContactFollowTaskServiceImpl;
        this.s0 = bizContactFollowTaskServiceImpl2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S1200000_25(RewardPushNotification rewardPushNotification, C1105170eky c1105170eky, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = rewardPushNotification;
        this.l1 = c1105170eky;
        this.s0 = str;
    }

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
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS153S1200000_25 aLambdaS153S1200000_25) {
        CancellableContinuation cancellableContinuation = (CancellableContinuation) aLambdaS153S1200000_25.l1;
        C1099170ebI c1099170ebI = new C1099170ebI(true, "", ((MediaItem) aLambdaS153S1200000_25.l2).l, aLambdaS153S1200000_25.s0);
        Result.m1866constructorimpl(c1099170ebI);
        cancellableContinuation.resumeWith(c1099170ebI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS153S1200000_25 aLambdaS153S1200000_25) {
        ((CountDownTaskBaseServiceImpl) aLambdaS153S1200000_25.l2).LIZIZ.remove(aLambdaS153S1200000_25.s0);
        C1102220egD.LIZJ("CountDownTaskBaseService", "start Taskfail");
        ((Function1) aLambdaS153S1200000_25.l1).invoke(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS153S1200000_25 aLambdaS153S1200000_25) {
        C1132360fSp c1132360fSp = (C1132360fSp) aLambdaS153S1200000_25.l2;
        String str = aLambdaS153S1200000_25.s0;
        String strLIZJ = ((C1133120fU3) aLambdaS153S1200000_25.l1).LIZJ();
        c1132360fSp.getClass();
        C1132360fSp.LIZLLL(str, C1132360fSp.LJ(strLIZJ), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS153S1200000_25 aLambdaS153S1200000_25) {
        ((RewardPushNotification) aLambdaS153S1200000_25.l2).showNotification((C1105170eky) aLambdaS153S1200000_25.l1, (BitmapDrawable) null, aLambdaS153S1200000_25.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS153S1200000_25 aLambdaS153S1200000_25) {
        LottieAnimationView lottieAnimationView = ((NewAnimationDelegate) aLambdaS153S1200000_25.l2).LIZJ;
        Intrinsics.checkNotNull(lottieAnimationView);
        lottieAnimationView.setAnimation(aLambdaS153S1200000_25.s0);
        ((Function2) aLambdaS153S1200000_25.l1).invoke(Boolean.TRUE, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS153S1200000_25 aLambdaS153S1200000_25) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("url", String.valueOf((Uri) aLambdaS153S1200000_25.l2));
        linkedHashMap.put("state", aLambdaS153S1200000_25.s0);
        BulletContext bulletContext = (BulletContext) aLambdaS153S1200000_25.l1;
        if (bulletContext != null) {
            linkedHashMap.put("bid", bulletContext.getBid());
            ISchemaData schemaData = ((BulletContext) aLambdaS153S1200000_25.l1).getSchemaData();
            if (schemaData != null) {
                linkedHashMap.put("schema", schemaData.getUrl().toString());
            }
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS153S1200000_25 aLambdaS153S1200000_25) {
        BulletCardView bulletCardView;
        ILuckyLynxView luckyLynxView = C1157360g79.LIZIZ().getLuckyLynxView(((FrameLayout) aLambdaS153S1200000_25.l1).getContext());
        View realView = null;
        if (luckyLynxView != null) {
            realView = luckyLynxView.getRealView();
        }
        if ((realView instanceof BulletContainerView) && (bulletCardView = (BulletCardView) realView) != null) {
            ((FrameLayout) aLambdaS153S1200000_25.l1).addView(bulletCardView);
            Uri uri = Uri.parse(aLambdaS153S1200000_25.s0);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            IBulletContainer.DefaultImpls.loadUri$default(bulletCardView, uri, null, ((BaseCampaignPresenter) aLambdaS153S1200000_25.l2).a, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS153S1200000_25 aLambdaS153S1200000_25) {
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(aLambdaS153S1200000_25.s0)) {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), aLambdaS153S1200000_25.s0).show();
        } else {
            ((BaseUGBizTaskHandler) aLambdaS153S1200000_25.l2).showInnerPushPopup((C1105170eky) aLambdaS153S1200000_25.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS153S1200000_25 aLambdaS153S1200000_25) {
        Intent intentBuildIntent = ((SearchMiuiWidgetDeeplinkRoute) aLambdaS153S1200000_25.l2).buildIntent(!r3.shouldInterceptJumpToSearch((Context) aLambdaS153S1200000_25.l1), (Context) aLambdaS153S1200000_25.l1, aLambdaS153S1200000_25.s0);
        Context context = (Context) aLambdaS153S1200000_25.l1;
        if (context != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intentBuildIntent);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS153S1200000_25 aLambdaS153S1200000_25) {
        boolean z;
        String str;
        String str2;
        String str3 = aLambdaS153S1200000_25.s0;
        if (str3 != null && str3.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            NormalizedExtendData normalizedExtendData = (NormalizedExtendData) aLambdaS153S1200000_25.l1;
            if (normalizedExtendData != null) {
                str2 = normalizedExtendData.LIZIZ;
            } else {
                str2 = null;
            }
            if (Intrinsics.areEqual(str2, aLambdaS153S1200000_25.s0)) {
                NormalizedExtendComponent normalizedExtendComponent = (NormalizedExtendComponent) aLambdaS153S1200000_25.l2;
                normalizedExtendComponent.d = null;
                Animator animator = normalizedExtendComponent.f;
                if (animator != null) {
                    animator.cancel();
                }
            }
        }
        String str4 = aLambdaS153S1200000_25.s0;
        if (str4 != null && str4.length() != 0) {
            NormalizedExtendData normalizedExtendData2 = ((NormalizedExtendComponent) aLambdaS153S1200000_25.l2).e;
            if (normalizedExtendData2 != null) {
                str = normalizedExtendData2.LIZIZ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, aLambdaS153S1200000_25.s0)) {
                ((NormalizedExtendComponent) aLambdaS153S1200000_25.l2).e = null;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS153S1200000_25 aLambdaS153S1200000_25) {
        IMomentFeedApi.LIZ.getClass();
        IMomentFeedApi iMomentFeedApi = C1147850fro.LIZIZ;
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        iMomentFeedApi.fetchBasicUserResponse(30, 6, 9223372036854775L, Long.parseLong(curUserId), 9223372036854775L, null, null, null, null, Integer.valueOf(C1788920wXn.LIZ.LIZ(MomentVersionScene.PATH_CF_FEED)), null, null, null, null, null, null, C19362310iI.LIZIZ.LJIIIIZZ(), CloseFriendsRelationService.LIZIZ.LIZLLL()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS94S1200000_12((MomentListFragment) aLambdaS153S1200000_25.l2, (Activity) aLambdaS153S1200000_25.l1, aLambdaS153S1200000_25.s0, 4), 33));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS153S1200000_25 r4) {
        /*
            java.lang.Object r0 = r4.l2
            com.ss.android.ugc.aweme.lottie.AnimationDelegate r0 = (com.ss.android.ugc.aweme.lottie.AnimationDelegate) r0
            java.lang.String r2 = r0.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "setSrc "
            r1.append(r0)
            java.lang.String r0 = r4.s0
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.i(r2, r0)
            java.lang.String r1 = r4.s0
            java.lang.Object r0 = r4.l2
            com.ss.android.ugc.aweme.lottie.AnimationDelegate r0 = (com.ss.android.ugc.aweme.lottie.AnimationDelegate) r0
            java.lang.String r0 = r0.LIZLLL
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L46
            java.lang.Object r1 = r4.l2
            com.ss.android.ugc.aweme.lottie.AnimationDelegate r1 = (com.ss.android.ugc.aweme.lottie.AnimationDelegate) r1
            boolean r0 = r1.LJ
            if (r0 == 0) goto L46
            java.lang.String r1 = r1.LIZ
            java.lang.String r0 = "lottie ob: has loaded success"
            com.ss.android.agilelogger.ALog.i(r1, r0)
            java.lang.Object r2 = r4.l1
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            java.lang.String r0 = ""
            r2.invoke(r1, r0)
        L43:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L46:
            java.lang.Object r0 = r4.l2
            com.ss.android.ugc.aweme.lottie.AnimationDelegate r0 = (com.ss.android.ugc.aweme.lottie.AnimationDelegate) r0
            X.1Gqj r3 = r0.LIZJ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            X.0feB r2 = new X.0feB
            java.lang.Object r1 = r4.l2
            com.ss.android.ugc.aweme.lottie.AnimationDelegate r1 = (com.ss.android.ugc.aweme.lottie.AnimationDelegate) r1
            java.lang.Object r0 = r4.l1
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r2.<init>()
            com.lynx.animax.AnimaXPlayer r0 = r3.f4926m
            com.lynx.animax.ability.BaseAbility r0 = r0.LIZIZ
            java.util.List<X.0feG> r0 = r0.LIZIZ
            java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
            r0.add(r2)
            java.lang.Object r1 = r4.l2
            com.ss.android.ugc.aweme.lottie.AnimationDelegate r1 = (com.ss.android.ugc.aweme.lottie.AnimationDelegate) r1
            java.lang.String r0 = r4.s0
            r1.LIZLLL = r0
            r0 = 0
            r1.LJ = r0
            X.1Gqj r1 = r1.LIZJ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.String r0 = r4.s0
            r1.setSrc(r0)
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS153S1200000_25.invoke$4(kotlin.jvm.internal.ALambdaS153S1200000_25):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$6(kotlin.jvm.internal.ALambdaS153S1200000_25 r5) {
        /*
            java.lang.String r0 = r5.s0
            java.lang.String r4 = X.C1139390feA.LIZ(r0)
            java.lang.Object r0 = r5.l2
            com.ss.android.ugc.aweme.lottie.NewAnimationDelegate r0 = (com.ss.android.ugc.aweme.lottie.NewAnimationDelegate) r0
            java.lang.String r0 = r0.LJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L2e
            java.lang.Object r1 = r5.l2
            com.ss.android.ugc.aweme.lottie.NewAnimationDelegate r1 = (com.ss.android.ugc.aweme.lottie.NewAnimationDelegate) r1
            boolean r0 = r1.LJI
            if (r0 == 0) goto L2e
            java.lang.String r1 = r1.LIZIZ
            java.lang.String r0 = "2lottie ob: has loaded success"
            com.ss.android.agilelogger.ALog.i(r1, r0)
            java.lang.Object r2 = r5.l1
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0 = 0
            r2.invoke(r1, r0)
        L2b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2e:
            java.lang.Object r0 = r5.l2
            com.ss.android.ugc.aweme.lottie.NewAnimationDelegate r0 = (com.ss.android.ugc.aweme.lottie.NewAnimationDelegate) r0
            X.1Gqj r1 = r0.LIZLLL
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r0 = 1
            r1.setIgnoreAttachStatus(r0)
            java.lang.Object r3 = r5.l2
            com.ss.android.ugc.aweme.lottie.NewAnimationDelegate r3 = (com.ss.android.ugc.aweme.lottie.NewAnimationDelegate) r3
            kotlin.jvm.internal.ALambdaS601S0200000_25 r2 = new kotlin.jvm.internal.ALambdaS601S0200000_25
            java.lang.Object r1 = r5.l1
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r0 = 10
            r2.<init>(r1, r3, r0)
            r3.LIZ = r2
            java.lang.Object r1 = r5.l2
            com.ss.android.ugc.aweme.lottie.NewAnimationDelegate r1 = (com.ss.android.ugc.aweme.lottie.NewAnimationDelegate) r1
            r1.LJ = r4
            r0 = 0
            r1.LJI = r0
            X.1Gqj r0 = r1.LIZLLL
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r0.setSrc(r4)
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS153S1200000_25.invoke$6(kotlin.jvm.internal.ALambdaS153S1200000_25):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$7(kotlin.jvm.internal.ALambdaS153S1200000_25 r4) {
        /*
            java.lang.Object r0 = r4.l2
            com.ss.android.ugc.aweme.lottie.NewAnimationDelegate r0 = (com.ss.android.ugc.aweme.lottie.NewAnimationDelegate) r0
            java.lang.String r2 = r0.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "setSrc "
            r1.append(r0)
            java.lang.String r0 = r4.s0
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.i(r2, r0)
            java.lang.String r1 = r4.s0
            java.lang.Object r0 = r4.l2
            com.ss.android.ugc.aweme.lottie.NewAnimationDelegate r0 = (com.ss.android.ugc.aweme.lottie.NewAnimationDelegate) r0
            java.lang.String r0 = r0.LJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L45
            java.lang.Object r1 = r4.l2
            com.ss.android.ugc.aweme.lottie.NewAnimationDelegate r1 = (com.ss.android.ugc.aweme.lottie.NewAnimationDelegate) r1
            boolean r0 = r1.LJI
            if (r0 == 0) goto L45
            java.lang.String r1 = r1.LIZIZ
            java.lang.String r0 = "2lottie ob: has loaded success"
            com.ss.android.agilelogger.ALog.i(r1, r0)
            java.lang.Object r2 = r4.l1
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0 = 0
            r2.invoke(r1, r0)
        L42:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L45:
            java.lang.Object r0 = r4.l2
            com.ss.android.ugc.aweme.lottie.NewAnimationDelegate r0 = (com.ss.android.ugc.aweme.lottie.NewAnimationDelegate) r0
            X.1Gqj r1 = r0.LIZLLL
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r0 = 1
            r1.setIgnoreAttachStatus(r0)
            java.lang.Object r3 = r4.l2
            com.ss.android.ugc.aweme.lottie.NewAnimationDelegate r3 = (com.ss.android.ugc.aweme.lottie.NewAnimationDelegate) r3
            kotlin.jvm.internal.ALambdaS601S0200000_25 r2 = new kotlin.jvm.internal.ALambdaS601S0200000_25
            java.lang.Object r1 = r4.l1
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r0 = 11
            r2.<init>(r1, r3, r0)
            r3.LIZ = r2
            java.lang.Object r1 = r4.l2
            com.ss.android.ugc.aweme.lottie.NewAnimationDelegate r1 = (com.ss.android.ugc.aweme.lottie.NewAnimationDelegate) r1
            java.lang.String r0 = r4.s0
            r1.LJ = r0
            r0 = 0
            r1.LJI = r0
            X.1Gqj r1 = r1.LIZLLL
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.String r0 = r4.s0
            r1.setSrc(r0)
            goto L42
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS153S1200000_25.invoke$7(kotlin.jvm.internal.ALambdaS153S1200000_25):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS153S1200000_25 aLambdaS153S1200000_25) {
        String strLJIIJ;
        final BizContactFollowTaskServiceImpl bizContactFollowTaskServiceImpl = (BizContactFollowTaskServiceImpl) aLambdaS153S1200000_25.l2;
        String str = aLambdaS153S1200000_25.s0;
        final Function2 function2 = (Function2) aLambdaS153S1200000_25.l1;
        bizContactFollowTaskServiceImpl.getClass();
        ITaskService iTaskServiceLJJII = TaskServiceImpl.LJJII();
        if (iTaskServiceLJJII != null) {
            HashMap map = new HashMap();
            C1104920ekZ c1104920ekZ = bizContactFollowTaskServiceImpl.LIZJ;
            if (c1104920ekZ == null || (strLJIIJ = c1104920ekZ.LJIIJ()) == null) {
                strLJIIJ = "";
            }
            map.put("token", strLJIIJ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(':');
            sb.append(AccountProxyService.get().userService().getCurUserId());
            map.put("unique_id", StringBuilderCache.release(sb));
            iTaskServiceLJJII.LJJIFFI(map, new IUploadCallback() { // from class: X.0ekp
                @Override // com.ss.android.ugc.aweme.task.core.api.IUploadCallback
                public final void LIZ(Integer num, List list, List list2, boolean z) {
                    if (z && list2 != null && (!list2.isEmpty())) {
                        ALog.i(bizContactFollowTaskServiceImpl.LIZ, "upload task success");
                        bizContactFollowTaskServiceImpl.LJ(new ALambdaS909S0100000_25(function2, (Function2<? super Boolean, ? super ITask, Unit>) 196));
                    } else {
                        ALog.i(bizContactFollowTaskServiceImpl.LIZ, "upload task fail");
                        function2.invoke(Boolean.FALSE, null);
                    }
                }

                @Override // com.ss.android.ugc.aweme.task.core.api.IUploadCallback
                public final void uploadTaskResult2(boolean z, List<String> list, List<C1105170eky> list2, Integer num, String str2) {
                    IUploadCallback.DefaultImpls.uploadTaskResult2(this, z, list, list2, num, str2);
                }
            }, "https://activity-ag.awemeughun.com", "/aweme/ug/task/do_action");
        } else {
            ALog.i(bizContactFollowTaskServiceImpl.LIZ, "service null");
            function2.invoke(Boolean.FALSE, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS153S1200000_25 aLambdaS153S1200000_25) {
        boolean z;
        String strLIZJ;
        String aid;
        C1141410fhQ c1141410fhQLJII;
        C1141390fhO value = ((ShareFissionFeedVM) aLambdaS153S1200000_25.l2).f.getValue();
        if (value != null && value.LJIILIIL()) {
            z = true;
        } else {
            z = false;
        }
        String str = "";
        if (z) {
            ShareFissionFeedVM shareFissionFeedVM = (ShareFissionFeedVM) aLambdaS153S1200000_25.l2;
            Aweme aweme = (Aweme) aLambdaS153S1200000_25.l1;
            shareFissionFeedVM.getClass();
            C1141390fhO value2 = shareFissionFeedVM.f.getValue();
            String authorUid = null;
            if (value2 != null && (c1141410fhQLJII = value2.LJII()) != null) {
                strLIZJ = c1141410fhQLJII.LIZJ();
            } else {
                strLIZJ = null;
            }
            if (aweme != null) {
                aid = aweme.getAid();
                authorUid = aweme.getAuthorUid();
            } else {
                aid = null;
            }
            C910510Zh0 c910510Zh0 = new C910510Zh0(strLIZJ, aid, authorUid);
            long jCurrentTimeMillis = System.currentTimeMillis();
            ShareFissionFeedShareDoneApi.LIZ.getClass();
            JsonObject jsonObject = new JsonObject();
            if (aid == null) {
                aid = "";
            }
            jsonObject.addProperty("video_id", aid);
            if (authorUid == null) {
                authorUid = "";
            }
            jsonObject.addProperty("video_author_id", authorUid);
            C1040103vI.LIZIZ.request(jsonObject).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS34S0200100_25(c910510Zh0, shareFissionFeedVM, jCurrentTimeMillis, 2), 110), new AConsumerS112S0100000_25((Function1) new ALambdaS52S0100100_25(c910510Zh0, jCurrentTimeMillis, 8), 110));
            ShareFissionFeedVM shareFissionFeedVM2 = (ShareFissionFeedVM) aLambdaS153S1200000_25.l2;
            long j = shareFissionFeedVM2.h;
            long j2 = 1 + j;
            if (j != j2) {
                shareFissionFeedVM2.h = j2;
                ShareFissionFeedVM.s.LIZ.storeLong("share_fission_share_times", j2);
            }
        }
        String str2 = aLambdaS153S1200000_25.s0;
        if (str2 != null) {
            str = str2;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("params_for_activity", "ug_activity");
        eventMapBuilderNewBuilder.appendParam("activity_name", "fission_video_share");
        eventMapBuilderNewBuilder.appendParam("share_scene", "share_fission_inner_feed");
        eventMapBuilderNewBuilder.appendParam("channel_type", 0);
        eventMapBuilderNewBuilder.appendParam("style", str);
        eventMapBuilderNewBuilder.appendParam("channel", "wechat");
        eventMapBuilderNewBuilder.appendParam("form", "token");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_page_success", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share_fission.applog.ShareFissionAppLog", "com.ss.android.ugc.aweme.share_fission.applog.ShareFissionAppLog", "mobShareSuccess", "(Ljava/lang/String;)V", "0");
        ((ShareFissionFeedVM) aLambdaS153S1200000_25.l2).n = true;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS153S1200000_25(String str, String str2, NewAnimationDelegate newAnimationDelegate, Function2<? super Boolean, ? super String, Unit> function2) {
        super(0);
        this.$t = function2;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = newAnimationDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS153S1200000_25(String str, String str2, BaseUGBizTaskHandler<Object> baseUGBizTaskHandler, C1105170eky c1105170eky) {
        super(0);
        this.$t = c1105170eky;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = baseUGBizTaskHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S1200000_25(String str, NormalizedExtendData normalizedExtendData, NormalizedExtendComponent normalizedExtendComponent, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = normalizedExtendData;
        this.l2 = normalizedExtendComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS153S1200000_25(CancellableContinuation cancellableContinuation, CancellableContinuation<? super C1099170ebI> cancellableContinuation2, MediaItem mediaItem, String str) {
        super(0);
        this.$t = str;
        this.l1 = cancellableContinuation;
        this.l2 = cancellableContinuation2;
        this.s0 = mediaItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS153S1200000_25(CountDownTaskBaseServiceImpl countDownTaskBaseServiceImpl, CountDownTaskBaseServiceImpl countDownTaskBaseServiceImpl2, String str, Function1<? super ITask, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l2 = countDownTaskBaseServiceImpl;
        this.s0 = countDownTaskBaseServiceImpl2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S1200000_25(C1132360fSp c1132360fSp, String str, C1133120fU3 c1133120fU3, int i) {
        super(0);
        this.$t = i;
        this.l2 = c1132360fSp;
        this.s0 = str;
        this.l1 = c1133120fU3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS153S1200000_25(Uri uri, String str, BulletContext bulletContext, int i) {
        super(0);
        this.$t = i;
        this.l2 = uri;
        this.s0 = str;
        this.l1 = bulletContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS153S1200000_25(AnimationDelegate animationDelegate, AnimationDelegate animationDelegate2, String str, Function2<? super Boolean, ? super String, Unit> function2) {
        super(0);
        this.$t = function2;
        this.l2 = animationDelegate;
        this.s0 = animationDelegate2;
        this.l1 = str;
    }
}

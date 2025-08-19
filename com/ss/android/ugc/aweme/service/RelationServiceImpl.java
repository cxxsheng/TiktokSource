package com.ss.android.ugc.aweme.service;

import X.AbstractC19824012aZ;
import X.AbstractC856610XcG;
import X.C01YN;
import X.C034E;
import X.C055H;
import X.C0VKI;
import X.C0VWE;
import X.C0W1N;
import X.C0XM0;
import X.C1021030cZG;
import X.C104R;
import X.C10G0;
import X.C10VK;
import X.C10W6;
import X.C10Y3;
import X.C1141670fhq;
import X.C1149230fu2;
import X.C1149240fu3;
import X.C115E;
import X.C192288104l;
import X.C19288710Rm;
import X.C19303710Xg;
import X.C19320510bY;
import X.C19337710eK;
import X.C19337910eM;
import X.C19343610fH;
import X.C19349010g9;
import X.C19362110iG;
import X.C19362210iH;
import X.C19364610if;
import X.C19376010kV;
import X.C19376110kW;
import X.C19377310ki;
import X.C19379010kz;
import X.C19423510sA;
import X.C19423610sB;
import X.C19428810t1;
import X.C19428910t2;
import X.C19429310t6;
import X.C19429410t7;
import X.C19440110uq;
import X.C2251071Cww;
import X.C2264311DdC;
import X.C2396831IlS;
import X.C394701Yo;
import X.C784770Ujg;
import X.C803230VWc;
import X.C808810VhM;
import X.C971390bHC;
import X.InterfaceC1019820cXJ;
import X.InterfaceC1019840cXL;
import X.InterfaceC1020980cZB;
import X.InterfaceC1085040eEV;
import X.InterfaceC1142810fjg;
import X.InterfaceC1682460tm5;
import X.InterfaceC192309105g;
import X.InterfaceC19303210Xb;
import X.InterfaceC19304210Xl;
import X.InterfaceC19305110Xu;
import X.InterfaceC19320710ba;
import X.InterfaceC19325910cQ;
import X.InterfaceC19326510cW;
import X.InterfaceC19328310co;
import X.InterfaceC19331610dL;
import X.InterfaceC19338610eT;
import X.InterfaceC19339010eX;
import X.InterfaceC19364310ic;
import X.InterfaceC19369110jO;
import X.InterfaceC19375910kU;
import X.InterfaceC19377010kf;
import X.InterfaceC19377110kg;
import X.InterfaceC19377210kh;
import X.InterfaceC19378710kw;
import X.InterfaceC19378810kx;
import X.InterfaceC19388310mU;
import X.InterfaceC19423310s8;
import X.InterfaceC19427010sj;
import X.InterfaceC19437510uQ;
import X.InterfaceC1967807gX;
import X.InterfaceC20665015mv;
import X.InterfaceC21437418oD;
import X.InterfaceC2251081Cwx;
import X.InterfaceC2255241D8t;
import X.InterfaceC378750EmM;
import X.InterfaceC812220Vmr;
import X.InterfaceC820140Vzd;
import Y.AConsumerS125S0100000_38;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.PopViewManagerDelegate;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.router.interceptor.IInterceptor;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.bigcard.manager.FamiliarFeedInsertRecommendUserCardManager;
import com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateCardProvider;
import com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateInsertFrequency;
import com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateListProvider;
import com.ss.android.ugc.aweme.bizlogic.diffusion.sharepanel.RelationSharePanelAddWeChatFriendHolder;
import com.ss.android.ugc.aweme.bizlogic.diffusion.sharepanel.SharePanelAddContactExperiment;
import com.ss.android.ugc.aweme.bizlogic.diffusion.sharepanel.SharePanelAddWeChatFriendExperiment;
import com.ss.android.ugc.aweme.bizlogic.diffusion.sharereflow.ShareRecommendFrequency;
import com.ss.android.ugc.aweme.bizlogic.discover.loginrec.AfterLoginRecommendUserDataManager;
import com.ss.android.ugc.aweme.bizlogic.follow.greeting.FamiliarFollowBtnDowngradeSettings;
import com.ss.android.ugc.aweme.bizlogic.follow.greeting.RecommendGreetingAfterFollowDialogManager;
import com.ss.android.ugc.aweme.bizlogic.imcontact.SocialContactDataServiceImpl;
import com.ss.android.ugc.aweme.bizlogic.lightinteraction.RemoteImageSpanLoader;
import com.ss.android.ugc.aweme.bizlogic.login.otherprofile.OtherProfileLoginGuideUtils;
import com.ss.android.ugc.aweme.bizlogic.maintain.remark.RemarkEditDialogConfig;
import com.ss.android.ugc.aweme.bizlogic.maintain.remark.RemarkEditDialogMobParams;
import com.ss.android.ugc.aweme.bizlogic.maintain.remark.api.RemarkApi;
import com.ss.android.ugc.aweme.bizlogic.maintain.remark.dialog.RemarkEditDialogDelegate;
import com.ss.android.ugc.aweme.bizlogic.relationtag.UserRelationTagWidget;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.follow.FollowUserButtonTextConfig;
import com.ss.android.ugc.aweme.common.follow.RecommendScene;
import com.ss.android.ugc.aweme.common.frequency.KevaStorageImpl;
import com.ss.android.ugc.aweme.common.lego.RelationLaunchLegoTask;
import com.ss.android.ugc.aweme.common.lego.RelationUtilsInitTask;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.experiment.ProfileAddMateTimConfigSettings;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.familiar.snackbar.RemoveFansSnackBarTitleSetting;
import com.ss.android.ugc.aweme.feed.FamiliarVideoFollowPopViewTrigger;
import com.ss.android.ugc.aweme.feed.RelationFeedServiceImpl;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.param.ProfileToFeedDetailParam;
import com.ss.android.ugc.aweme.feed.tag.template.constant.TemplateTagContainerTemplate;
import com.ss.android.ugc.aweme.feed.utils.RelationStatistics;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.friends.model.TokenShareDialogParams;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushConfig;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.aweme.invite.RelationF2fServiceImpl;
import com.ss.android.ugc.aweme.keva.RelationUserSettingService;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.pineapple.RelationInnerPushWidget;
import com.ss.android.ugc.aweme.pineapple.RelationRPServiceImpl;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.qrcode.IRelationQRCodeService;
import com.ss.android.ugc.aweme.qrcode.QRCodeParams;
import com.ss.android.ugc.aweme.qrcode.experiments.QrCodeConfigExperiments;
import com.ss.android.ugc.aweme.qrcode.logic.MyQRImageDownloader;
import com.ss.android.ugc.aweme.qrcode.logic.QRCodeRouteInterceptor;
import com.ss.android.ugc.aweme.qrcode.userqr.QRCodeCardModule;
import com.ss.android.ugc.aweme.qrcode.userqr.UserQRActivity;
import com.ss.android.ugc.aweme.recentlyremoved.RemovedFriendListActivity;
import com.ss.android.ugc.aweme.recuser.core.RecUserListModule;
import com.ss.android.ugc.aweme.recuser.core.model.RecUserShareResponseDataSource;
import com.ss.android.ugc.aweme.recuser.decoupling.AbsRecUserBizModule;
import com.ss.android.ugc.aweme.recuser.decoupling.RecUserBizFoldModeModule;
import com.ss.android.ugc.aweme.recuser.decoupling.RecUserBizModule;
import com.ss.android.ugc.aweme.recuser.service.RecUserHorizontalListModule;
import com.ss.android.ugc.aweme.recuser.service.RecommendRequestApiImpl;
import com.ss.android.ugc.aweme.recuserbiz.experiment.RecommendUserFollowUserButtonTextSettings;
import com.ss.android.ugc.aweme.recuserbiz.familiartab.StoryFlowRecUserInserter;
import com.ss.android.ugc.aweme.recuserbiz.follow.SelfFollowingListRecUserDelegate;
import com.ss.android.ugc.aweme.recuserbiz.profile.OtherProfileRecUserTriangleBtnDelegate;
import com.ss.android.ugc.aweme.recuserdialog.IRecommendDialogService;
import com.ss.android.ugc.aweme.recuserdialog.RecommendUserDialogPopViewTask;
import com.ss.android.ugc.aweme.relation.RelationDowngradeSettings;
import com.ss.android.ugc.aweme.remark.model.RemarkTipsResponse;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.share.utils.SocialShareExt;
import com.ss.android.ugc.aweme.usercenter.experiment.UserCenterFixProfileUserWriteSettings;
import com.ss.android.ugc.aweme.userview.dislike.RecommendMateNegativeLogic;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.SocialLog;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ThirdApkUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.FeedEventCardInfo;
import com.ss.ugc.aweme.LabelContainer;
import com.ss.ugc.aweme.LabelData;
import com.ss.ugc.aweme.LabelElement;
import com.ss.ugc.aweme.MateRelationStructData;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.io.File;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class RelationServiceImpl implements IRelationService, IInnerPushHandler {
    public static volatile RelationServiceImpl singletonServiceImplInstanceOfSPI;
    public final PublishSubject<C01YN> mainPageTabChangeSubject;

    public static RelationServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (RelationServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new RelationServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    public int getRelationItemViewDislikeBtn4DpResId() {
        return R.drawable.__res_0x7f080cf9;
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public InterfaceC19325910cQ abService() {
        return C19377310ki.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public C115E appArchService() {
        return new C115E() { // from class: X.0g2S
            public static final PublishSubject<Unit> LIZIZ;

            @Override // X.C115E
            public final PublishSubject LIZIZ() {
                return LIZIZ;
            }

            @Override // X.C115E
            public final void LIZ() {
                LIZIZ.onNext(Unit.INSTANCE);
            }

            @Override // X.C115E
            public final boolean LIZLLL() {
                return Lego.INSTANCE.isBootFinish();
            }

            @Override // X.C115E
            public final void LIZJ() {
                RelationLog.i("relation_log", "startLaunchInitTask");
                C378720EmJ.LIZ();
                C19362310iI.LIZIZ.LJ();
            }

            static {
                PublishSubject<Unit> publishSubjectCreate = PublishSubject.create();
                Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
                LIZIZ = publishSubjectCreate;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public C055H debugService() {
        return RelationDebugServiceImpl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public InterfaceC19331610dL downgradeService() {
        return new InterfaceC19331610dL() { // from class: X.10db
            @Override // X.InterfaceC19331610dL
            public final int LIZ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                C19333510de c19333510de = (C19333510de) RelationDowngradeSettings.LIZ.getValue();
                if (c19333510de == null) {
                    c19333510de = C19333510de.LJFF;
                }
                int iLIZJ = c19333510de.LIZJ();
                if (iLIZJ > 0) {
                    return UnitUtils.dp2px(iLIZJ);
                }
                int i = C14HE.LJIIL;
                C920003bv.LIZ.getClass();
                return C14HE.LJFF(context);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public InterfaceC21437418oD f2fService() {
        return RelationF2fServiceImpl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public InterfaceC1682460tm5 familiarFeedInsertRecommendUserCardManager() {
        return FamiliarFeedInsertRecommendUserCardManager.LJFF;
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public InterfaceC1019820cXJ familiarFeedMateCardProvider() {
        return FamiliarFeedMateCardProvider.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public InterfaceC1019840cXL familiarFeedMateInsertFrequency() {
        return FamiliarFeedMateInsertFrequency.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public InterfaceC1019820cXJ familiarFeedMateListProvider() {
        return FamiliarFeedMateListProvider.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public InterfaceC19423310s8 feedService() {
        return RelationFeedServiceImpl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public InterfaceC19304210Xl followService() {
        return new InterfaceC19304210Xl() { // from class: X.10YJ
            @Override // X.InterfaceC19304210Xl
            public final void LIZ() {
            }

            @Override // X.InterfaceC19304210Xl
            public final boolean LIZLLL() {
                FragmentActivity fragmentActivity;
                Fragment fragmentFindFragmentByTag;
                Activity topActivity = ActivityStack.getTopActivity();
                if ((topActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) topActivity) != null && (fragmentFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag("follow_back_dialog")) != null && (fragmentFindFragmentByTag instanceof DialogFragment) && fragmentFindFragmentByTag.isVisible()) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [X.10Xh] */
            @Override // X.InterfaceC19304210Xl
            public final C19303810Xh LIZJ(String str) {
                return new AbstractC19823812aX<Dialog>(str) { // from class: X.10Xh
                    public final String b;
                    public C19303610Xf c;

                    {
                        this.b = str;
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        InterfaceC19304210Xl interfaceC19304210XlFollowService = RelationService.INSTANCE.followService();
                        C19303610Xf c19303610Xf = this.c;
                        if (c19303610Xf == null) {
                            return null;
                        }
                        return interfaceC19304210XlFollowService.LIZIZ(c19303610Xf);
                    }

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        String str2 = this.b;
                        if (str2 == null) {
                            str2 = "";
                        }
                        C19303610Xf c19303610Xf = (C19303610Xf) PopViewManager.LIZLLL(str2);
                        if (c19303610Xf == null) {
                            return false;
                        }
                        this.c = c19303610Xf;
                        if (Intrinsics.areEqual(c19303610Xf.LJI, "recommend_user_dialog") || !Intrinsics.areEqual(this.b, "EditRemarkNameGuideRegistry")) {
                            return false;
                        }
                        return C19303710Xg.LIZ.LIZ(c19303610Xf);
                    }
                };
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x0053  */
            @Override // X.InterfaceC19304210Xl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.bytedance.dux.dialog.alert.DuxAlertDialog LIZIZ(X.C19303610Xf r6) {
                /*
                    r5 = this;
                    java.lang.String r0 = "params"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    com.ss.android.ugc.aweme.bizlogic.maintain.remark.RemarkEditDialogConfig$Builder r4 = new com.ss.android.ugc.aweme.bizlogic.maintain.remark.RemarkEditDialogConfig$Builder
                    r4.<init>()
                    com.ss.android.ugc.aweme.profile.model.User r0 = r6.LIZ
                    r4.LIZ = r0
                    r0 = 1
                    r4.LIZLLL = r0
                    r0 = 113(0x71, float:1.58E-43)
                    kotlin.jvm.internal.AFLambdaS396S0000000_38 r1 = kotlin.jvm.internal.AFLambdaS396S0000000_38.get$arr$(r0)
                    kotlin.jvm.internal.AFLambdaS396S0000000_38 r1 = (kotlin.jvm.internal.AFLambdaS396S0000000_38) r1
                    java.lang.String r0 = "<set-?>"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                    r4.LJ = r1
                    r0 = 0
                    r4.LJFF = r0
                    X.10Xg r0 = X.C19303710Xg.LIZ
                    com.ss.android.ugc.aweme.profile.model.User r3 = r6.LIZ
                    if (r3 == 0) goto L53
                    com.ss.android.ugc.aweme.profile.model.FollowStatus r2 = r6.LIZIZ
                    if (r2 == 0) goto L53
                    java.lang.String r1 = r6.LIZLLL
                    java.lang.String r0 = "unknown"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 != 0) goto L7c
                    java.lang.String r0 = "contact"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 != 0) goto L7c
                    java.lang.String r1 = r2.getMobileKey()
                L43:
                    X.10fH r0 = X.C19343610fH.LIZIZ
                    X.0gED r0 = r0.LJIILJJIL()
                    java.lang.String r1 = r0.LIZIZ(r1)
                    boolean r0 = kotlin.text.StringsKt.isBlank(r1)
                    if (r0 == 0) goto L54
                L53:
                    r1 = 0
                L54:
                    r4.LIZJ = r1
                    X.10YK r0 = new X.10YK
                    r0.<init>()
                    r4.LIZIZ = r0
                    com.ss.android.ugc.aweme.bizlogic.maintain.remark.RemarkEditDialogConfig r2 = r4.LIZ()
                    X.0XYg r1 = new X.0XYg
                    r1.<init>()
                    java.lang.String r0 = r6.LIZJ
                    if (r0 != 0) goto L6c
                    java.lang.String r0 = ""
                L6c:
                    r1.LIZ = r0
                    com.ss.android.ugc.aweme.bizlogic.maintain.remark.RemarkEditDialogMobParams r1 = r1.LIZ()
                    com.ss.android.ugc.aweme.bizlogic.maintain.remark.dialog.RemarkEditDialogDelegate r0 = new com.ss.android.ugc.aweme.bizlogic.maintain.remark.dialog.RemarkEditDialogDelegate
                    r0.<init>(r2, r1)
                    com.bytedance.dux.dialog.alert.DuxAlertDialog r0 = r0.LJFF()
                    return r0
                L7c:
                    java.lang.String r1 = r3.mkey
                    goto L43
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C10YJ.LIZIZ(X.10Xf):com.bytedance.dux.dialog.alert.DuxAlertDialog");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public C0VKI getAfterLoginRecommendUserDataManager() {
        return AfterLoginRecommendUserDataManager.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public InterfaceC2251081Cwx getFamiliarInviteService() {
        return C2251071Cww.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public InterfaceC19338610eT getFeedRecUserCardCommonKeva() {
        return C19337910eM.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public InterfaceC19364310ic getFeedRecommendUserExitActionMobHelper() {
        return C19364610if.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public InterfaceC1967807gX getGreetingService() {
        return new InterfaceC1967807gX() { // from class: X.10kT
            @Override // X.InterfaceC1967807gX
            public final void LIZ(C2080407yh params) {
                Aweme aweme;
                LifecycleOwner lifecycleOwner;
                Intrinsics.checkNotNullParameter(params, "params");
                Context context = params.LIZ;
                if (context == null || (aweme = params.LIZIZ) == null || params.LIZJ == null || (lifecycleOwner = params.LIZLLL) == null) {
                    return;
                }
                if (!aweme.isFamiliar() && !C381700Er7.LIZIZ.LJIIJ(aweme.getAuthorUid())) {
                    return;
                }
                PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, context, lifecycleOwner), FamiliarVideoFollowPopViewTrigger.LIZ);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public InterfaceC19303210Xb getGuideEditRemarkNameManager() {
        return C19303710Xg.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public InterfaceC19320710ba getGuideLightInteractionAfterFollowRecUserCard() {
        return C19379010kz.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public C10Y3 getLogService() {
        return new C10Y3() { // from class: X.10kX
            @Override // X.C10Y3
            public final void e(String tag, String str) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                SocialLog.LIZ.LIZIZ(tag, str);
            }

            @Override // X.C10Y3
            public final void i(String tag, String str) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                SocialLog.LIZ.LIZLLL(tag, str);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public InterfaceC1020980cZB getRecFeedCardShowController() {
        return C1021030cZG.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public InterfaceC1020980cZB getRecFeedSocialCardShowController() {
        return C1021030cZG.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public InterfaceC19326510cW getRecUserListExitManager() {
        return C808810VhM.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public InterfaceC820140Vzd getRecentlyRemovedService() {
        return new InterfaceC820140Vzd() { // from class: X.0LyU
            @Override // X.InterfaceC820140Vzd
            public final void LIZ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, new Intent(context, (Class<?>) RemovedFriendListActivity.class));
            }

            @Override // X.InterfaceC820140Vzd
            public final void LIZIZ(FragmentActivity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, new Intent(activity, (Class<?>) RemovedFriendListActivity.class), 1);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public C104R getRelationListPerformanceImproveManager() {
        return C192288104l.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public InterfaceC19328310co getRelationListPerformanceMonitor() {
        return C784770Ujg.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public InterfaceC19378810kx getRelationUtils() {
        return C1141670fhq.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public InterfaceC378750EmM imContactService() {
        return SocialContactDataServiceImpl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public InterfaceC19437510uQ lightInteractionService() {
        return new InterfaceC19437510uQ() { // from class: X.10uJ
            @Override // X.InterfaceC19437510uQ
            public final C19436910uK LIZJ(C19437210uN config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return new C19436910uK(config);
            }

            @Override // X.InterfaceC19437510uQ
            public final boolean LIZIZ(String str) {
                if (StringExtKt.isNotNullOrEmpty(str)) {
                    IExternalExperimentService experimentService = IMProxy.get().getExperimentService();
                    if (str == null) {
                        str = "";
                    }
                    return experimentService.LIZIZ(str);
                }
                return false;
            }

            @Override // X.InterfaceC19437510uQ
            public final RemoteImageSpanLoader LIZLLL(C19437110uM config) {
                CharSequence charSequenceLJIIIZ;
                String strLJ;
                Intrinsics.checkNotNullParameter(config, "config");
                TextView textView = config.LIZ;
                User user = config.LIZIZ;
                if (textView != null && user != null) {
                    EntryLightInteractionConf entryLightInteractionConfLJIIIIZZ = IMProxy.get().getInteractionService().LJIIIIZZ("friend_recommand", user.getSecUid());
                    String str = "";
                    if (entryLightInteractionConfLJIIIIZZ == null || (charSequenceLJIIIZ = IMProxy.get().getInteractionService().LJIIIZ(entryLightInteractionConfLJIIIIZZ, textView.getLineHeight())) == null) {
                        charSequenceLJIIIZ = "";
                    }
                    if (charSequenceLJIIIZ.length() != 0) {
                        if (entryLightInteractionConfLJIIIIZZ != null && (strLJ = entryLightInteractionConfLJIIIIZZ.LJ()) != null) {
                            str = strLJ;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("showButtonTextWithLoader ");
                        sb.append((Object) charSequenceLJIIIZ);
                        RelationLog.i("relation_interaction", StringBuilderCache.release(sb));
                        if (str.length() != 0 && config.LJI) {
                            RemoteImageSpanLoader remoteImageSpanLoader = new RemoteImageSpanLoader(textView, charSequenceLJIIIZ, str);
                            remoteImageSpanLoader.LJ = config.LIZJ;
                            remoteImageSpanLoader.LJFF = config.LIZLLL;
                            remoteImageSpanLoader.LJI = config.LJII;
                            remoteImageSpanLoader.LJII = config.LJ;
                            remoteImageSpanLoader.LJIIIIZZ = config.LJFF;
                            return remoteImageSpanLoader;
                        }
                        return null;
                    }
                    return null;
                }
                return null;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public C10VK mobService() {
        return new C10VK() { // from class: X.0jq9
            @Override // X.C10VK
            public final void LIZ(int i, String str, String str2) {
                if (str == null) {
                    str = "";
                }
                if (str2 == null) {
                    str2 = "";
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "others_homepage");
                eventMapBuilderNewBuilder.appendParam("previous_page", str);
                eventMapBuilderNewBuilder.appendParam("card_type", str2);
                eventMapBuilderNewBuilder.appendParam("match_type", i);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_card_relation_show_match", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.common.utils.RelationMobHelper", "com.ss.android.ugc.aweme.common.utils.RelationMobHelper", "mobFollowCardRelationShowMatchEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "0");
            }

            @Override // X.C10VK
            public final void LJIILL(String str, String str2, Map<String, String> map) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("user_role", str);
                eventMapBuilderNewBuilder.appendParam("card_type", str2);
                if (map != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
                    }
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("im_share_card_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.common.utils.RelationMobHelper", "com.ss.android.ugc.aweme.common.utils.RelationMobHelper", "mobShowShareUserCardFromRecommend", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "0");
            }

            @Override // X.C10VK
            public final void LJIIIIZZ(String str, String str2, String str3, String str4) {
                if (TextUtils.equals(str, str2)) {
                    str2 = AccountProxyService.userService().getCurUserId();
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("sender_uid", str);
                eventMapBuilderNewBuilder.appendParam("to_user_id", str3);
                eventMapBuilderNewBuilder.appendParam("receiver_uid", str2);
                eventMapBuilderNewBuilder.appendParam("card_type", str4);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("share_card_follow_source", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.common.utils.RelationMobHelper", "com.ss.android.ugc.aweme.common.utils.RelationMobHelper", "mobFollowInIMShareCard", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public InterfaceC19388310mU promoteService() {
        return new InterfaceC19388310mU() { // from class: X.10kb
            @Override // X.InterfaceC19388310mU
            public final void LIZ() {
            }

            @Override // X.InterfaceC19388310mU
            public final void LIZIZ() {
                FamiliarFollowBtnDowngradeSettings familiarFollowBtnDowngradeSettings = FamiliarFollowBtnDowngradeSettings.LIZ;
            }

            @Override // X.InterfaceC19388310mU
            public final void LIZJ() {
            }

            @Override // X.InterfaceC19388310mU
            public final void LIZLLL() {
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public IRelationQRCodeService qrService() {
        return new IRelationQRCodeService() { // from class: X.115u
            @Override // com.ss.android.ugc.aweme.qrcode.IRelationQRCodeService
            public final String LIZ() {
                return C0LXU.LIZ;
            }

            @Override // com.ss.android.ugc.aweme.qrcode.IRelationQRCodeService
            public final Observable<File> getQrCodeForAIGC() {
                return new MyQRImageDownloader().LIZ();
            }

            @Override // com.ss.android.ugc.aweme.qrcode.IRelationQRCodeService
            public final int getSendAigcMsgArg2() {
                return QrCodeConfigExperiments.LIZ().LJII();
            }

            @Override // com.ss.android.ugc.aweme.qrcode.IRelationQRCodeService
            public final String LIZIZ() {
                String strLJ = C0LXU.LJ();
                if (StringsKt__StringsJVMKt.startsWith$default(strLJ, "aigc", false, 2, null)) {
                    return "ai_douid";
                }
                return strLJ;
            }

            @Override // com.ss.android.ugc.aweme.qrcode.IRelationQRCodeService
            public final boolean LIZJ() {
                Class<?> cls;
                Activity topActivity = ActivityStack.getTopActivity();
                if (topActivity != null) {
                    cls = topActivity.getClass();
                } else {
                    cls = null;
                }
                return Intrinsics.areEqual(cls, UserQRActivity.class);
            }

            @Override // com.ss.android.ugc.aweme.qrcode.IRelationQRCodeService
            public final boolean LIZLLL() {
                if (ABManager.getInstance().getIntValue(true, "qr_code_icon_enlarge", 31744, 0) != 0) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.qrcode.IRelationQRCodeService
            public final void LJ(Context context) {
                if (context == null) {
                    return;
                }
                User curUser = AccountProxyService.userService().getCurUser();
                C20701015sj c20701015sj = new C20701015sj();
                c20701015sj.LIZIZ(C10W6.LJII(curUser), "scan");
                c20701015sj.LIZ(C10W6.LJFF(curUser), C10W6.LJI(curUser), C10W6.LJIIJJI(curUser));
                QRCodeParams qRCodeParams = c20701015sj.LIZ;
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://qrcodev2");
                smartRouteBuildRoute.withParam("extra_params", qRCodeParams);
                smartRouteBuildRoute.open();
            }

            @Override // com.ss.android.ugc.aweme.qrcode.IRelationQRCodeService
            public final Drawable LJII(FragmentActivity fragmentActivity) {
                Resources resources;
                Resources resources2;
                int intValue = ABManager.getInstance().getIntValue(true, "qr_code_icon_enlarge", 31744, 0);
                if (intValue == 1) {
                    if (fragmentActivity != null && (resources2 = fragmentActivity.getResources()) != null) {
                        return resources2.getDrawable(R.drawable.__res_0x7f08529d);
                    }
                    return null;
                }
                if (intValue == 2 && fragmentActivity != null && (resources = fragmentActivity.getResources()) != null) {
                    return resources.getDrawable(R.drawable.__res_0x7f08529e);
                }
                return null;
            }

            @Override // com.ss.android.ugc.aweme.qrcode.IRelationQRCodeService
            public final AnonymousClass1160 LJFF(C194870115t param) {
                Intrinsics.checkNotNullParameter(param, "param");
                C20701015sj c20701015sj = new C20701015sj();
                String strLJII = C10W6.LJII(param.LIZJ);
                String str = param.LIZLLL;
                if (str == null) {
                    str = "";
                }
                c20701015sj.LIZIZ(strLJII, str);
                c20701015sj.LIZ(C10W6.LJFF(param.LIZJ), C10W6.LJI(param.LIZJ), C10W6.LJIIJJI(param.LIZJ));
                QRCodeParams qRCodeParams = c20701015sj.LIZ;
                Context context = param.LIZ;
                LifecycleOwner lifecycleOwner = param.LIZIZ;
                Intrinsics.checkNotNull(qRCodeParams);
                QRCodeCardModule qRCodeCardModule = new QRCodeCardModule(new C194872115v(context, lifecycleOwner, qRCodeParams, param.LJ));
                qRCodeCardModule.a.LIZIZ.getLifecycle().addObserver(qRCodeCardModule);
                return qRCodeCardModule.LIZIZ();
            }

            @Override // com.ss.android.ugc.aweme.qrcode.IRelationQRCodeService
            public final void LJI(Context context, UrlModel urlModel, final C20714415ut callback) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (urlModel == null) {
                    return;
                }
                InterfaceC1406400map interfaceC1406400map = new InterfaceC1406400map() { // from class: X.115x
                    @Override // X.InterfaceC1406400map
                    public final void LIZ(int i, int i2) {
                        callback.onSuccess(i, i2);
                    }
                };
                Runnable runnable = new Runnable() { // from class: X.115w
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        callback.onFailed();
                    }
                };
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
                lightenImageRequestBuilderLoad.with(context);
                lightenImageRequestBuilderLoad.callerId("url2color");
                lightenImageRequestBuilderLoad.loadBitmap(new C1406390mao(interfaceC1406400map, runnable));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public InterfaceC19378710kw recUserBigCardService() {
        return new InterfaceC19378710kw() { // from class: X.10eU
            @Override // X.InterfaceC19378710kw
            public final void LIZ() {
                C19336510e8 c19336510e8 = C19336510e8.LIZ;
            }

            @Override // X.InterfaceC19378710kw
            public final boolean LIZIZ(Aweme aweme) {
                String str;
                if (aweme == null || aweme.getAwemeType() != 145) {
                    return false;
                }
                FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
                if (feedEventCardInfo != null) {
                    str = feedEventCardInfo.businessId;
                } else {
                    str = null;
                }
                if (!Intrinsics.areEqual(str, BusinessIdModel.RECOMMEND_USER_BIG_CARD_V2.getBusinessId())) {
                    return false;
                }
                return true;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public InterfaceC812220Vmr recUserLegacyService() {
        return new InterfaceC812220Vmr() { // from class: X.0kS8
            @Override // X.InterfaceC812220Vmr
            public final void LIZ() {
                Intrinsics.checkNotNullExpressionValue(C818920Vxf.LIZ, "getInstance(...)");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public InterfaceC192309105g recUserService() {
        return new InterfaceC192309105g() { // from class: X.105f
            @Override // X.InterfaceC192309105g
            public final void LIZJ() {
                StoryFlowRecUserInserter.LIZJ();
            }

            @Override // X.InterfaceC192309105g
            public final RecUserHorizontalListModule LIZIZ(C105I param) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new RecUserHorizontalListModule(param);
            }

            @Override // X.InterfaceC192309105g
            public final boolean LJIIJJI(int i) {
                if (C01BC.LIZ()) {
                    return true;
                }
                return C808810VhM.LIZ.LJIILIIL(i);
            }

            @Override // X.InterfaceC192309105g
            public final SelfFollowingListRecUserDelegate LJIIL(C2121408Cr param) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new SelfFollowingListRecUserDelegate(param);
            }

            @Override // X.InterfaceC192309105g
            public final void LIZ(String str) {
                RecUserShareResponseDataSource.LJFF.getClass();
                if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                    RecUserShareResponseDataSource.LJI.remove(str);
                }
            }

            @Override // X.InterfaceC192309105g
            public final void LJ(List<FamiliarFeed> list) {
                int iLIZ;
                StoryFlowRecUserInserter.LIZ = true;
                if (list != null && (iLIZ = StoryFlowRecUserInserter.LIZ(list)) >= 0) {
                    Aweme awemeLIZ = C19259510Gg.LIZ();
                    FamiliarFeed familiarFeed = new FamiliarFeed();
                    familiarFeed.setAweme(awemeLIZ);
                    list.add(iLIZ, familiarFeed);
                }
            }

            @Override // X.InterfaceC192309105g
            public final void LJI(C192310105h param) {
                Intrinsics.checkNotNullParameter(param, "param");
                UrlModel urlModel = param.LIZ;
                if (urlModel == null) {
                    return;
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
                lightenImageRequestBuilderLoad.with(AppContextManager.INSTANCE.getApplicationContext());
                lightenImageRequestBuilderLoad.callerId(param.LIZLLL);
                lightenImageRequestBuilderLoad.transform(new C0L0Q(param.LIZIZ, param.LIZJ, param.LIZLLL));
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                lightenImageRequestBuilderLoad.loadBitmap();
            }

            @Override // X.InterfaceC192309105g
            public final void LJFF(int i) {
                C808810VhM c808810VhM = C808810VhM.LIZ;
                SimpleDateFormat simpleDateFormat = C535280KsF.LIZ;
                JsonObject jsonObjectLIZIZ = C01MW.LIZIZ(i);
                if (jsonObjectLIZIZ != null) {
                    Keva kevaLIZ = C535280KsF.LIZ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("last_click_close_timestamp_");
                    sb.append(i);
                    kevaLIZ.storeLong(StringBuilderCache.release(sb), System.currentTimeMillis());
                    if (C810840Vkd.LIZ(jsonObjectLIZIZ, "close_times_threshold", 1) >= 0) {
                        int i2 = kevaLIZ.getInt(C535280KsF.LIZIZ(i), 0) + 1;
                        kevaLIZ.storeInt(C535280KsF.LIZIZ(i), i2);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("markClickClose: 点击叉次数变为 ");
                        sb2.append(i2);
                        C810840Vkd.LIZIZ(i, StringBuilderCache.release(sb2));
                    }
                }
            }

            @Override // X.InterfaceC192309105g
            public final C10DW LIZLLL(Context context, C192304105b config) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(config, "config");
                return new C10DW(context, config);
            }

            @Override // X.InterfaceC192309105g
            public final RecUserListModule LJIIIIZZ(Context context, C104P config) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(config, "config");
                return new RecUserListModule(context, config);
            }

            @Override // X.InterfaceC192309105g
            public final AbsRecUserBizModule LJIIIZ(Context context, InterfaceC19334510do bizHost) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(bizHost, "bizHost");
                if (bizHost instanceof InterfaceC19334910ds) {
                    InterfaceC19334910ds interfaceC19334910ds = (InterfaceC19334910ds) bizHost;
                    C104P c104pLJIILJJIL = interfaceC19334910ds.LJIILJJIL();
                    AnonymousClass1052 anonymousClass1052 = AnonymousClass1052.LIZ;
                    c104pLJIILJJIL.getClass();
                    Intrinsics.checkNotNullParameter(anonymousClass1052, "<set-?>");
                    c104pLJIILJJIL.LIZIZ = anonymousClass1052;
                    return new RecUserBizFoldModeModule(context, interfaceC19334910ds);
                }
                C104P c104pLJIILJJIL2 = bizHost.LJIILJJIL();
                AnonymousClass1053 anonymousClass1053 = AnonymousClass1053.LIZ;
                c104pLJIILJJIL2.getClass();
                Intrinsics.checkNotNullParameter(anonymousClass1053, "<set-?>");
                c104pLJIILJJIL2.LIZIZ = anonymousClass1053;
                return new RecUserBizModule(context, bizHost);
            }

            @Override // X.InterfaceC192309105g
            public final OtherProfileRecUserTriangleBtnDelegate LJII(Context context, C10PX c10px, ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                return new OtherProfileRecUserTriangleBtnDelegate(context, c10px, parentView);
            }

            @Override // X.InterfaceC192309105g
            public final C10Q6 LJIIJ(Context context, C10PX c10px, ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                return new C10Q6(context, c10px, parentView);
            }
        };
    }

    public InterfaceC19377110kg recommendDialogDebugService() {
        return new InterfaceC19377110kg() { // from class: X.10kZ
        };
    }

    public InterfaceC19377210kh recommendListDebugService() {
        return new InterfaceC19377210kh() { // from class: X.10ka
        };
    }

    public InterfaceC19377010kf recommendPostService() {
        return new InterfaceC19377010kf() { // from class: X.10kc
        };
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public InterfaceC19339010eX recommendService() {
        return new InterfaceC19339010eX() { // from class: X.10eV
            @Override // X.InterfaceC19339010eX
            public final void LIZ() {
            }

            @Override // X.InterfaceC19339010eX
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC19339010eX
            public final void LJ() {
            }

            @Override // X.InterfaceC19339010eX
            public final void LJFF() {
            }

            @Override // X.InterfaceC19339010eX
            public final RecommendRequestApiImpl LIZIZ() {
                return new RecommendRequestApiImpl();
            }

            @Override // X.InterfaceC19339010eX
            public final boolean LIZJ() {
                return C1141680fhr.LIZLLL();
            }

            @Override // X.InterfaceC19339010eX
            public final void LJIIIZ() {
                if (ABManager.getInstance().getBooleanValue(true, "use_numerical_add_friends_dot", 31744, false) && C1141680fhr.LIZLLL()) {
                    C1141680fhr.LIZIZ().storeInt("show_number_notice_but_not_click_days", 0);
                    C1141680fhr.LIZIZ().storeLong("last_click_timestamp", C1141680fhr.LIZ());
                }
            }

            @Override // X.InterfaceC19339010eX
            public final String LJIIIIZZ(User user) {
                if (user != null && user.getFollowerCount() >= 1000) {
                    return "above_1000";
                }
                return "below_1000";
            }

            @Override // X.InterfaceC19339010eX
            public final int LJIILLIIL(User user) {
                if (user != null && user.getFollowStatus() == 0) {
                    if (user.isSecret()) {
                        return 4;
                    }
                    if (user.getFollowerStatus() == 1) {
                        return 2;
                    }
                    return 1;
                }
                return 0;
            }

            @Override // X.InterfaceC19339010eX
            public final void LJIIJ(String eventType, String str) {
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                if (Intrinsics.areEqual(eventType, "homepage_hot")) {
                    C19338010eN.LIZ.LIZJ(str);
                    return;
                }
                if (!Intrinsics.areEqual(eventType, "homepage_familiar")) {
                    return;
                }
                int i = C19337810eL.LIZ;
                if (str == null) {
                    return;
                }
                Set<String> set = C19337810eL.LIZIZ;
                if (set.contains(str)) {
                    return;
                }
                set.add(str);
                C19337810eL.LIZLLL();
                int i2 = C19337810eL.LIZ().getInt("show_counts_one_day", C19337810eL.LIZ) - 1;
                C19337810eL.LIZ().storeInt("show_counts_one_day", i2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IMGreetCard FamiliarFeedRecommendUserCardKeva.updateLeftCountsAfterCardImpression: 今日剩余可展示次数=");
                sb.append(i2);
                C192315105m.LIZLLL(StringBuilderCache.release(sb));
                if (i2 <= 0) {
                    C19337810eL.LIZJ();
                }
                C19337910eM.LIZ.LIZIZ(str);
            }

            @Override // X.InterfaceC19339010eX
            public final void LJII(Context context, User user, C19314610ab config) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(config, "config");
                RecommendGreetingAfterFollowDialogManager.LIZ.getClass();
                RecommendGreetingAfterFollowDialogManager.LIZ(context, user, config);
            }

            @Override // X.InterfaceC19339010eX
            public final C19370510jc LJI(C19368510jI context, C19357310hU initConfig, DmtTextView view, InterfaceC19357510hW interfaceC19357510hW, Function2 function2) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(initConfig, "initConfig");
                Intrinsics.checkNotNullParameter(view, "view");
                RelationService.INSTANCE.userViewService().LIZ();
                C19338910eW c19338910eW = C19338910eW.LIZ;
                RecommendMateNegativeLogic recommendMateNegativeLogicLIZ = c19338910eW.LIZ(context, initConfig);
                recommendMateNegativeLogicLIZ.LJFF = interfaceC19357510hW;
                Intrinsics.checkNotNullParameter(function2, "<set-?>");
                recommendMateNegativeLogicLIZ.LJI = function2;
                return new C19370510jc(c19338910eW.LIZIZ(context, c19338910eW.LIZJ(context.LIZ, view), recommendMateNegativeLogicLIZ), recommendMateNegativeLogicLIZ);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public InterfaceC19427010sj relationTagService() {
        return new InterfaceC19427010sj() { // from class: X.10kY
            @Override // X.InterfaceC19427010sj
            public final UserRelationTagWidget LIZ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new UserRelationTagWidget(context, null, 0);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public InterfaceC19305110Xu remarkNameService() {
        return new InterfaceC19305110Xu() { // from class: X.10Xt
            @Override // X.InterfaceC19305110Xu
            public final boolean LIZJ() {
                return AccountProxyService.userService().getCurUser().isDisableSetRemarkName();
            }

            @Override // X.InterfaceC19305110Xu
            public final boolean LJII(InterfaceC1844670xzi interfaceC1844670xzi) {
                if (interfaceC1844670xzi == null || !AccountProxyService.userService().isLogin()) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC19305110Xu
            public final boolean LIZ(InterfaceC1844670xzi interfaceC1844670xzi) {
                if (interfaceC1844670xzi != null && AccountProxyService.userService().isLogin() && !AccountProxyService.userService().getCurUser().isDisableSetRemarkName()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC19305110Xu
            public final void LJFF(C19304810Xr params) {
                String uid;
                Intrinsics.checkNotNullParameter(params, "params");
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", params.LIZIZ);
                User user = params.LIZ;
                Object objValueOf = null;
                if (user != null) {
                    uid = user.getUid();
                } else {
                    uid = null;
                }
                eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
                User user2 = params.LIZ;
                if (user2 != null) {
                    objValueOf = Integer.valueOf(user2.getFollowStatus());
                }
                eventMapBuilderNewBuilder.appendParam("relation_tag", objValueOf);
                eventMapBuilderNewBuilder.appendParam("action_type", params.LIZJ);
                eventMapBuilderNewBuilder.appendParam("action_status", params.LIZLLL);
                eventMapBuilderNewBuilder.appendParam("previous_page", params.LJ);
                eventMapBuilderNewBuilder.appendParam("enter_method", params.LJFF);
                eventMapBuilderNewBuilder.appendParam("address_fill", params.LJI ? 1 : 0);
                eventMapBuilderNewBuilder.appendParam("remarks_type", params.LJII);
                eventMapBuilderNewBuilder.appendParam("is_friend", ObjectExtKt.toInt(C1DCZ.LIZIZ.LIZ().LJI(params.LIZ, "remark_mob")));
                Object obj = params.LJIIIIZZ;
                if (obj != null) {
                    eventMapBuilderNewBuilder.appendParam("contacts_remark", obj);
                }
                eventMapBuilderNewBuilder.appendParam("source", params.LJIIIZ);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("edit_remarks", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bizlogic.maintain.remark.RemarkNameUtils", "com.ss.android.ugc.aweme.bizlogic.maintain.remark.RemarkNameUtils", "mobEditRemarkName", "(Lcom/ss/android/ugc/aweme/bizlogic/maintain/remark/MobEditRemarkNameParams;)V", "0");
            }

            @Override // X.InterfaceC19305110Xu
            public final Observable<RemarkTipsResponse> LIZIZ(String uid, C19314110aW params) {
                Intrinsics.checkNotNullParameter(uid, "uid");
                Intrinsics.checkNotNullParameter(params, "params");
                return RemarkApi.LIZ(uid, params);
            }

            @Override // X.InterfaceC19305110Xu
            public final void LIZLLL(C19340310ek params, C10YM callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                C556160Lkp.LIZ.LJJJJLI(params).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(callback, 126), 22), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(callback, NitaOptAB.OPEN_ALL), 22));
            }

            @Override // X.InterfaceC19305110Xu
            public final void LJ(C19340310ek params, C19311310a4 callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                C556160Lkp.LIZ.LJJJJLI(params).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(callback, 128), 22), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(callback, 129), 22));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public InterfaceC2255241D8t rpService() {
        return RelationRPServiceImpl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public InterfaceC1142810fjg shakeService() {
        return new InterfaceC1142810fjg() { // from class: X.1GME
            @Override // X.InterfaceC1142810fjg
            public final boolean LIZ() {
                if (C3209016e.LIZ() != 0) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [X.1GMF] */
            /* JADX WARN: Type inference failed for: r1v0, types: [X.1GMG] */
            @Override // X.InterfaceC1142810fjg
            public final C2337411GUu LIZIZ(final Function0 onShake) {
                Intrinsics.checkNotNullParameter(onShake, "onShake");
                final ?? r1 = new C1GMH() { // from class: X.1GMG
                    @Override // X.C1GMH
                    public final void hearShake() {
                        onShake.invoke();
                    }
                };
                C2337411GUu c2337411GUu = new C2337411GUu(new C1GMI() { // from class: X.1GMF
                    @Override // X.C1GMI
                    public final void hearShake() {
                        r1.hearShake();
                    }
                });
                int iLIZLLL = C1GMB.LIZ().LIZLLL();
                c2337411GUu.c = iLIZLLL * iLIZLLL;
                long jLIZIZ = C1GMB.LIZ().LIZIZ();
                long jLIZ = C1GMB.LIZ().LIZ();
                C2337431GUw c2337431GUw = c2337411GUu.d;
                c2337431GUw.LJI = jLIZIZ;
                c2337431GUw.LJFF = jLIZ;
                c2337411GUu.i = C1GMB.LIZ().LIZJ();
                c2337411GUu.h = "bpea-device_douyidou_gold_booster";
                return c2337411GUu;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public InterfaceC1085040eEV sharePanelEntryService() {
        return new InterfaceC1085040eEV() { // from class: X.10lK
            @Override // X.InterfaceC1085040eEV
            public final void LIZJ() {
            }

            @Override // X.InterfaceC1085040eEV
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC1085040eEV
            public final void LJFF() {
            }

            @Override // X.InterfaceC1085040eEV
            public final void LJIIL() {
            }

            @Override // X.InterfaceC1085040eEV
            public final void LJIILIIL() {
            }

            @Override // X.InterfaceC1085040eEV
            public final boolean LIZIZ() {
                int[] iArrLIZ;
                Integer orNull;
                if (C19381410lN.LIZ(SharePanelAddContactExperiment.LIZ()) && (iArrLIZ = SharePanelAddContactExperiment.LIZ()) != null && (orNull = ArraysKt___ArraysKt.getOrNull(iArrLIZ, 0)) != null && orNull.intValue() == 3 && LJIILLIIL()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1085040eEV
            public final boolean LJI() {
                int[] iArrLIZ;
                Integer orNull;
                if (C19381410lN.LIZ(SharePanelAddWeChatFriendExperiment.LIZ()) && (iArrLIZ = SharePanelAddWeChatFriendExperiment.LIZ()) != null && (orNull = ArraysKt___ArraysKt.getOrNull(iArrLIZ, 0)) != null && orNull.intValue() == 1 && LJIILL(this)) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1085040eEV
            public final boolean LJIIIIZZ() {
                int[] iArrLIZ;
                Integer orNull;
                if (C19381410lN.LIZ(SharePanelAddWeChatFriendExperiment.LIZ()) && (iArrLIZ = SharePanelAddWeChatFriendExperiment.LIZ()) != null && (orNull = ArraysKt___ArraysKt.getOrNull(iArrLIZ, 0)) != null && orNull.intValue() == 3 && LJIILL(this)) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1085040eEV
            public final boolean LJIIJ() {
                int[] iArrLIZ;
                Integer orNull;
                if (C19381410lN.LIZ(SharePanelAddContactExperiment.LIZ()) && (iArrLIZ = SharePanelAddContactExperiment.LIZ()) != null && (orNull = ArraysKt___ArraysKt.getOrNull(iArrLIZ, 0)) != null && orNull.intValue() == 1 && LJIILLIIL()) {
                    return true;
                }
                return false;
            }

            public static boolean LJIILJJIL() {
                if (!AccountProxyService.userService().isLogin()) {
                    return false;
                }
                User curUser = AccountProxyService.userService().getCurUser();
                if (curUser.isGovMediaVip()) {
                    return false;
                }
                User curUser2 = AccountProxyService.userService().getCurUser();
                if ((curUser2 != null && (!TextUtils.isEmpty(curUser2.getCustomVerify()) || !TextUtils.isEmpty(curUser2.getWeiboVerify()) || curUser2.getVerificationType() == 2 || curUser2.getVerificationType() == 3 || curUser2.isEffectArtist() || curUser2.getVerificationType() == 6)) || EnterpriseServiceImpl.LJJJJLL().isEnterpriseVerified(curUser)) {
                    return false;
                }
                return true;
            }

            /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
            /* JADX WARN: Removed duplicated region for block: B:16:0x005c A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:18:0x005e  */
            /* JADX WARN: Removed duplicated region for block: B:76:0x01b3  */
            /* JADX WARN: Removed duplicated region for block: B:79:0x01bd  */
            /* JADX WARN: Removed duplicated region for block: B:81:0x01cf  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static boolean LJIILLIIL() {
                /*
                    Method dump skipped, instructions count: 468
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C19381110lK.LJIILLIIL():boolean");
            }

            @Override // X.InterfaceC1085040eEV
            public final void LJ(String str) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("button_type", str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("share_panel_relation_button_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bizlogic.diffusion.sharepanel.RelationSharePanelEntryServiceImpl", "com.ss.android.ugc.aweme.bizlogic.diffusion.sharepanel.RelationSharePanelEntryServiceImpl", "mobSharePanelRelationEntryShow", "(Ljava/lang/String;)V", "0");
            }

            public static boolean LJIILL(C19381110lK c19381110lK) {
                c19381110lK.getClass();
                if (LJIILJJIL() && SharePanelAddWeChatFriendExperiment.LIZIZ() >= 0 && ThirdApkUtils.isAppInstall(AppContextManager.INSTANCE.getApplicationContext(), "com.tencent.mm")) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1085040eEV
            public final boolean LJIIIZ(Aweme aweme) {
                AwemeStatus status;
                AwemeStatus status2;
                AwemeStatus status3;
                if (aweme == null || (((status = aweme.getStatus()) != null && status.shouldShowReviewStatus()) || (((status2 = aweme.getStatus()) != null && Intrinsics.areEqual(status2.reviewedFriendSee, Boolean.TRUE)) || (((status3 = aweme.getStatus()) != null && status3.isSelfSee()) || C21629519e6.LJIJI(aweme))))) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1085040eEV
            public final void LIZ(String str) {
                String str2;
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity != null) {
                    InterfaceC19333710dg interfaceC19333710dgLIZ = C19343610fH.LIZIZ.LIZ();
                    TokenCert tokenCertWith = TokenCert.Companion.with("bpea-contact_share_panel_item");
                    tokenCertWith.auth("utxr");
                    C1146250fpE c1146250fpE = new C1146250fpE();
                    if (str == null) {
                        str2 = "recommend_contact";
                    } else {
                        str2 = str;
                    }
                    c1146250fpE.LIZJ(str2);
                    c1146250fpE.LJ("click_share_button");
                    C821120W2x c821120W2x = new C821120W2x(currentActivity, tokenCertWith, c1146250fpE.LIZ());
                    c821120W2x.LIZLLL = new InterfaceC19353310gq() { // from class: X.01fF
                        @Override // X.InterfaceC19353310gq
                        public final void onSuccess() {
                        }

                        @Override // X.InterfaceC19353310gq
                        public final void onFail() {
                            ALog.i("share_panel_relation_item", "通讯录未授权成功， 记录频控");
                            C430901fE.LIZ().storeInt("find_contact_refuse_time", C430901fE.LIZ().getInt("find_contact_refuse_time", 0) + 1);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("已拒绝次数：");
                            sb.append(C430901fE.LIZ().getInt("find_contact_refuse_time", 0));
                            ALog.i("share_panel_relation_item", StringBuilderCache.release(sb));
                        }
                    };
                    c821120W2x.LJ = true;
                    c821120W2x.LJFF = true;
                    c821120W2x.LJI = true;
                    interfaceC19333710dgLIZ.LJIIJ(c821120W2x.LIZ());
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_method", "click_share_button");
                    eventMapBuilderNewBuilder.appendParam("enter_from", str);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("add_contact_friends", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bizlogic.diffusion.sharepanel.SharePanelAddRelationItemKevaManager", "com.ss.android.ugc.aweme.bizlogic.diffusion.sharepanel.SharePanelAddRelationItemKevaManager", "enterContact", "(Ljava/lang/String;)V", "0");
                }
            }

            @Override // X.InterfaceC1085040eEV
            public final RelationSharePanelAddWeChatFriendHolder LJII(ViewGroup parent, C19326010cR sharePanelParam) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(sharePanelParam, "sharePanelParam");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2cd0, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new RelationSharePanelAddWeChatFriendHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, sharePanelParam);
            }

            @Override // X.InterfaceC1085040eEV
            public final void LJIIJJI(String str, Function1<? super Boolean, Unit> function1) {
                String str2 = str;
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity != null) {
                    if (str2 == null) {
                        str2 = "";
                    }
                    TokenShareDialogParams tokenShareDialogParams = new TokenShareDialogParams(str2, "", 0, false, -1, null, "click_share_button");
                    tokenShareDialogParams.onlyWechatCompact();
                    tokenShareDialogParams.setNeedMobShow(true);
                    if (function1 == null) {
                        C19453610x1.LIZIZ.inviteFriends(currentActivity, tokenShareDialogParams);
                    } else {
                        C19453610x1.LIZIZ.inviteFriendsWithoutPanel(currentActivity, tokenShareDialogParams, function1);
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public InterfaceC20665015mv shareService() {
        return new InterfaceC20665015mv() { // from class: X.15nV
            public static SocialShareExt LIZJ(String str) {
                boolean z;
                Object objCreateFailure;
                if (str != null && str.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    return null;
                }
                try {
                    objCreateFailure = (SocialShareExt) GsonUtil.fromJson(str, SocialShareExt.class);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.biz1.sha.soc10", "pashext1fj", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                SocialShareExt socialShareExt = (SocialShareExt) objCreateFailure;
                if (socialShareExt == null || !socialShareExt.isValid()) {
                    return null;
                }
                return socialShareExt;
            }

            @Override // X.InterfaceC20665015mv
            public final C194888116l LIZIZ(LifecycleOwner lifecycleOwner, boolean z) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                return new C194888116l(lifecycleOwner, z);
            }

            /* JADX WARN: Removed duplicated region for block: B:111:0x0192  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x0076  */
            @Override // X.InterfaceC20665015mv
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Map<java.lang.String, java.lang.String> LIZ(com.ss.android.ugc.aweme.share.command.Schema r12, java.lang.String r13) {
                /*
                    Method dump skipped, instructions count: 405
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20668615nV.LIZ(com.ss.android.ugc.aweme.share.command.Schema, java.lang.String):java.util.Map");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public C0XM0 socialProfileService() {
        return new C0XM0() { // from class: X.10aM
            @Override // X.C0XM0
            public final void LIZIZ(RemarkEditDialogConfig config, RemarkEditDialogMobParams mobParams) {
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(mobParams, "mobParams");
                new RemarkEditDialogDelegate(config, mobParams).LJFF();
            }

            @Override // X.C0XM0
            public final void LIZ(RemarkEditDialogConfig config, RemarkEditDialogMobParams mobParams) {
                RemarkEditDialogDelegate remarkEditDialogDelegate;
                DuxAlertDialog duxAlertDialog;
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(mobParams, "mobParams");
                C19313510aQ.LIZ.getClass();
                WeakReference<RemarkEditDialogDelegate> weakReference = C19313510aQ.LIZIZ;
                if (weakReference != null && (remarkEditDialogDelegate = weakReference.get()) != null && (((duxAlertDialog = remarkEditDialogDelegate.LIZJ) != null && duxAlertDialog.isShowing()) || remarkEditDialogDelegate.LJIIJJI)) {
                    return;
                }
                RemarkEditDialogDelegate remarkEditDialogDelegate2 = new RemarkEditDialogDelegate(config, mobParams);
                remarkEditDialogDelegate2.LJFF();
                C19313510aQ.LIZIZ = new WeakReference<>(remarkEditDialogDelegate2);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public C10G0 tagService() {
        return new C10G0() { // from class: X.14Fh
            @Override // X.C10G0
            public final boolean LIZ(Aweme aweme) {
                if (aweme != null) {
                    RelationDynamicLabel relationLabel = aweme.getRelationLabel();
                    if ((relationLabel != null && relationLabel.getType() == 5) || C14F4.LJI(aweme, "recommend_follow_reason")) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.C10G0
            public final boolean LIZIZ(Aweme aweme) {
                if (aweme != null) {
                    RelationDynamicLabel relationLabel = aweme.getRelationLabel();
                    if ((relationLabel != null && relationLabel.getType() == 0) || C14F4.LJI(aweme, "user_relation")) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.C10G0
            public final String LIZJ(Aweme aweme) {
                boolean z;
                Integer numValueOf;
                String str;
                List<LabelElement> list;
                LabelElement labelElement;
                RelationDynamicLabel relationLabel;
                int i = 1;
                if (aweme != null && (relationLabel = aweme.getRelationLabel()) != null && relationLabel.getType() == 5) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    RelationDynamicLabel relationLabel2 = aweme.getRelationLabel();
                    if (relationLabel2 == null) {
                        return null;
                    }
                    return relationLabel2.getLabelInfo();
                }
                if (aweme == null || !C14F4.LJI(aweme, "recommend_follow_reason")) {
                    return null;
                }
                LabelContainer labelContainerLIZJ = C14F4.LIZJ(aweme);
                if (labelContainerLIZJ != null) {
                    numValueOf = Integer.valueOf(labelContainerLIZJ.template);
                } else {
                    numValueOf = null;
                }
                int value = TemplateTagContainerTemplate.IMAGE_TEXT.getValue();
                if (numValueOf == null || numValueOf.intValue() != value) {
                    TemplateTagContainerTemplate.TEXT.getValue();
                    if (numValueOf != null) {
                        numValueOf.intValue();
                    }
                    i = 0;
                }
                if (labelContainerLIZJ != null && (list = labelContainerLIZJ.elements) != null && (labelElement = list.get(i)) != null) {
                    str = labelElement.dataRef;
                } else {
                    str = null;
                }
                LabelData labelData = (LabelData) ((LinkedHashMap) C14F4.LIZLLL(aweme)).get(str);
                if (labelData == null) {
                    return null;
                }
                return labelData.recommendReason;
            }

            @Override // X.C10G0
            public final boolean LIZLLL(QModel qModel) {
                VideoItemParams videoItemParams;
                FeedParam feedParamLJJ;
                ProfileToFeedDetailParam profileToFeedDetailParam;
                if ((qModel instanceof VideoItemParams) && (feedParamLJJ = (videoItemParams = (VideoItemParams) qModel).LJJ()) != null && !feedParamLJJ.isShowFollowReqeustBottomBar() && ((profileToFeedDetailParam = feedParamLJJ.getProfileToFeedDetailParam()) == null || !profileToFeedDetailParam.isFromPhoneNumber())) {
                    RelationService relationService = RelationService.INSTANCE;
                    if (relationService.abService().LJIJ(videoItemParams.getEventType()) && relationService.feedService().LJIILJJIL(new C19423210s7(videoItemParams.getAweme(), videoItemParams.getEventType(), feedParamLJJ, relationService.feedService().LJIJI(videoItemParams.fragment, videoItemParams.getAweme())))) {
                        return true;
                    }
                }
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public InterfaceC19369110jO userViewService() {
        return new InterfaceC19369110jO() { // from class: X.10jP
            @Override // X.InterfaceC19369110jO
            public final void LIZ() {
            }

            /* JADX WARN: Type inference failed for: r0v4, types: [X.10jd] */
            @Override // X.InterfaceC19369110jO
            public final C19370610jd LIZIZ(C19368510jI context, C19373010k1 config, final InterfaceC19370910jg logic, final InterfaceC19374910kK ui) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(logic, "logic");
                Intrinsics.checkNotNullParameter(ui, "ui");
                return new AbstractC19374510kG<InterfaceC19374910kK<InterfaceC19372810jz>, InterfaceC19370910jg, InterfaceC19372810jz, InterfaceC19373110k2, C19373010k1, C19373210k3>(ui, logic) { // from class: X.10jd
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(ui, logic);
                        Intrinsics.checkNotNullParameter(ui, "ui");
                        Intrinsics.checkNotNullParameter(logic, "logic");
                    }
                };
            }

            /* JADX WARN: Type inference failed for: r0v4, types: [X.10jo] */
            @Override // X.InterfaceC19369110jO
            public final C19371710jo LIZJ(C19368510jI context, C19372010jr config, InterfaceC19371910jq logic, InterfaceC19374910kK ui) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(logic, "logic");
                Intrinsics.checkNotNullParameter(ui, "ui");
                return new AbstractC19374510kG<InterfaceC19374910kK<InterfaceC19372610jx>, InterfaceC19371910jq, InterfaceC19372610jx, InterfaceC19372210jt, C19372010jr, C19372310ju>(ui, logic) { // from class: X.10jo
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(ui, logic);
                        Intrinsics.checkNotNullParameter(ui, "ui");
                        Intrinsics.checkNotNullParameter(logic, "logic");
                    }
                };
            }

            @Override // X.InterfaceC19369110jO
            public final C19370510jc LIZLLL(C19368510jI context, C19357310hU config, InterfaceC19371110ji logic, InterfaceC19374910kK ui) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(logic, "logic");
                Intrinsics.checkNotNullParameter(ui, "ui");
                return new C19370510jc(ui, logic);
            }

            /* JADX WARN: Type inference failed for: r0v4, types: [X.10je] */
            @Override // X.InterfaceC19369110jO
            public final C19370710je LJ(C19368510jI context, C19370010jX config, final InterfaceC19370810jf logic, final InterfaceC19374910kK ui) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(logic, "logic");
                Intrinsics.checkNotNullParameter(ui, "ui");
                return new AbstractC19374510kG<InterfaceC19374910kK<InterfaceC19371510jm>, InterfaceC19370810jf, InterfaceC19371510jm, InterfaceC19371310jk, C19370010jX, C19371210jj>(ui, logic) { // from class: X.10je
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(ui, logic);
                        Intrinsics.checkNotNullParameter(ui, "ui");
                        Intrinsics.checkNotNullParameter(logic, "logic");
                    }
                };
            }

            /* JADX WARN: Type inference failed for: r0v4, types: [X.10jb] */
            @Override // X.InterfaceC19369110jO
            public final C19370410jb LJFF(C19368510jI context, C19345910fe config, final InterfaceC19371010jh logic, final InterfaceC19374910kK ui) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(logic, "logic");
                Intrinsics.checkNotNullParameter(ui, "ui");
                return new AbstractC19374510kG<InterfaceC19374910kK<InterfaceC19367210j5>, InterfaceC19371010jh, InterfaceC19367210j5, C19360110hw, C19345910fe, C19366110iu>(ui, logic) { // from class: X.10jb
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(ui, logic);
                        Intrinsics.checkNotNullParameter(ui, "ui");
                        Intrinsics.checkNotNullParameter(logic, "logic");
                    }
                };
            }
        };
    }

    public int getAutoFollowBackToggleStatus() {
        return RelationUserSettingService.INSTANCE.getAutoFollowBackToggleStatus();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public AbstractC856610XcG getOtherProfileLoginGuidePopViewTask() {
        return new C803230VWc();
    }

    public RelationServiceImpl() {
        PublishSubject<C01YN> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.mainPageTabChangeSubject = publishSubjectCreate;
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public List<LegoTask> createAppLaunchBootFinishTask() {
        return CollectionsKt__CollectionsJVMKt.listOf(new RelationLaunchLegoTask());
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public List<LegoTask> createAppLaunchLegoTasks() {
        return CollectionsKt__CollectionsJVMKt.listOf(new RelationUtilsInitTask());
    }

    public Observable<C01YN> getMainPageTabSwitchEvent() {
        Observable<C01YN> observableObserveOn = this.mainPageTabChangeSubject.observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public List<IInterceptor> getRouteInterceptors() {
        return CollectionsKt__CollectionsJVMKt.listOf(new QRCodeRouteInterceptor());
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public int getCurUserDoubleFollowCount() {
        int i = C971390bHC.LIZ;
        int intValue = SettingsManager.getInstance().getIntValue("douyin_mutual_all_t1", -1);
        if (intValue < 0) {
            return C971390bHC.LIZ;
        }
        return intValue;
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public IRecommendDialogService getRecommendDialogService() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = null;
        }
        return (IRecommendDialogService) callScope.getCallResult().value;
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public String getRevertAssistInfoTargetId() {
        InterfaceC19375910kU interfaceC19375910kU;
        C19362110iG info;
        C19320510bY c19320510bY;
        Object objLIZ = C2264311DdC.LIZIZ.LJIILL().LIZ();
        if (!(objLIZ instanceof InterfaceC19375910kU) || (interfaceC19375910kU = (InterfaceC19375910kU) objLIZ) == null || (info = interfaceC19375910kU.getInfo()) == null || (c19320510bY = info.LJI) == null) {
            return null;
        }
        return c19320510bY.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public boolean isShowProfileNameGuide() {
        if (!isCurrentYellowAccount() && !C10W6.LJIIJJI(AccountProxyService.userService().getCurUser())) {
            return true;
        }
        return false;
    }

    public void tryCloseRecUserDialog() {
        PopViewManagerDelegate.LIZIZ(C19429410t7.LIZ);
        PopViewManagerDelegate.LIZIZ(C19428810t1.LIZ);
        PopViewManagerDelegate.LIZIZ(C19429310t6.LIZ);
        PopViewManagerDelegate.LIZIZ(C19428910t2.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public void updateBackFlowHint() {
        String str = C19376010kV.LIZIZ;
        Keva keva = C19376110kW.LIZ().LIZ;
        keva.storeInt("SHARE_HINT_SHOWN_COUNT", keva.getInt("SHARE_HINT_SHOWN_COUNT", 0) + 1);
    }

    private final boolean isCurrentYellowAccount() {
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser == null) {
            return false;
        }
        if (TextUtils.isEmpty(curUser.getCustomVerify()) && TextUtils.isEmpty(curUser.getWeiboVerify()) && curUser.getVerificationType() != 2 && curUser.getVerificationType() != 3 && !curUser.isEffectArtist() && curUser.getVerificationType() != 6) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public boolean shouldShowShowShareHint() {
        String str = C19376010kV.LIZIZ;
        if (C19376110kW.LIZ().LIZ.getInt("SHARE_HINT_SHOWN_COUNT", 0) >= ((ShareRecommendFrequency.ShareRecommendFrequencyConfig) ShareRecommendFrequency.LIZIZ.getValue()).getShareCountLimit() || C0W1N.LIZIZ.LIZ(0, "key_can_be_searched_by_share") != 0 || !AccountProxyService.userService().isLogin()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public String getFollowCardType(Aweme aweme) {
        return RelationStatistics.LIZIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public String getRecUserBigCardAwemeUniqueKey(Aweme aweme) {
        return C19337710eK.LIZJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public boolean needMobFollowCardFromFamiliarVideo(Aweme aweme) {
        return RelationStatistics.LJIIJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public String replaceBrand(String str) {
        return BrandService.INSTANCE.getString(str);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public void setAutoFollowBackToggleStatus(int i) {
        RelationUserSettingService.INSTANCE.saveAutoFollowBackToggleStatus(i);
    }

    public static IRelationService createIRelationServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRelationService.class, z);
        if (serviceFromMap != null) {
            return (IRelationService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public FollowUserButtonTextConfig getFollowUserButtonTextConfig(RecommendScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return RecommendUserFollowUserButtonTextSettings.LIZIZ(scene);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public String getRecUserBigCardTypeKey(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return C19337710eK.LIZIZ(eventType);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public AbstractC19824012aZ<?> getRecommendUserDialogPopViewTask(String triggerTag) {
        Intrinsics.checkNotNullParameter(triggerTag, "triggerTag");
        return new RecommendUserDialogPopViewTask(triggerTag);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public boolean isAwemeFamiliar(String str) {
        return isAwemeFamiliar(AwemeService.LJIJI().getAwemeById(str));
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public boolean isUserFamiliar(User user) {
        if (user != null) {
            return C10W6.LJIIJ(user);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public void mobFollowCardBind(C19423610sB param) {
        Intrinsics.checkNotNullParameter(param, "param");
        RelationStatistics.LJII(param);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public boolean mobFollowFromCard(C19423510sA param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return RelationStatistics.LJIIIIZZ(param);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public void onMainPageTabSwitched(final String str) {
        Observer observer = this.mainPageTabChangeSubject;
        if (str == null) {
            str = "";
        }
        observer.onNext(new Object(str) { // from class: X.01YN
            public final String LIZ;

            public final int hashCode() {
                return Objects.hash(this.LIZ);
            }

            public final String toString() {
                return CheckNpe.toStringFormat("MainPageTabSwitchAction:%s", this.LIZ);
            }

            {
                Intrinsics.checkNotNullParameter(str, "tabId");
                this.LIZ = str;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C01YN)) {
                    return false;
                }
                return CheckNpe.checkEqual(new Object[]{((C01YN) obj).LIZ}, new Object[]{this.LIZ});
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public void registerJsb(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        C1149240fu3.LJFF(scene);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public boolean isAwemeFamiliar(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        if (!isUserFamiliar(aweme.getAuthor()) && (!aweme.isFamiliar() || !C10W6.LJIILIIL(aweme.getAuthor()))) {
            return false;
        }
        return true;
    }

    public final Triple<Integer, Integer, Integer> convertTimestampToDateParts(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j * 1000);
        return new Triple<>(Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(5)));
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public String getAccessibilityHintWhenFollow(FollowStatus followStatus) {
        Integer numValueOf;
        if (followStatus != null && (numValueOf = Integer.valueOf(followStatus.getFollowStatus())) != null) {
            if (numValueOf.intValue() == 0) {
                return "取消关注成功";
            }
            if (numValueOf.intValue() == 4) {
                return "已请求关注";
            }
            return "关注成功";
        }
        return "关注成功";
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001d  */
    @Override // com.ss.android.ugc.aweme.service.IRelationService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean isRecUserBigCard(com.ss.android.ugc.aweme.feed.model.Aweme r4) {
        /*
            r3 = this;
            r2 = 1
            if (r4 == 0) goto L38
            int r1 = r4.getAwemeType()
            r0 = 145(0x91, float:2.03E-43)
            if (r1 != r0) goto L1d
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r4.feedEventCardInfo
            if (r0 == 0) goto L36
            java.lang.String r1 = r0.businessId
        L11:
            com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel r0 = com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel.RECOMMEND_USER_BIG_CARD_V2
            java.lang.String r0 = r0.getBusinessId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L35
        L1d:
            int r1 = r4.getAwemeType()
            r0 = 4000(0xfa0, float:5.605E-42)
            if (r1 == r0) goto L35
            int r1 = r4.getAwemeType()
            r0 = 4020(0xfb4, float:5.633E-42)
            if (r1 == r0) goto L35
            int r1 = r4.getAwemeType()
            r0 = 4021(0xfb5, float:5.635E-42)
            if (r1 != r0) goto L38
        L35:
            return r2
        L36:
            r1 = 0
            goto L11
        L38:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.service.RelationServiceImpl.isRecUserBigCard(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    @Override // com.ss.android.ugc.aweme.service.IRelationService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mobRemarkEntranceStatus(com.ss.android.ugc.aweme.profile.model.User r11) {
        /*
            r10 = this;
            java.lang.String r3 = "app_launch_remark_info"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            if (r11 == 0) goto L26
            boolean r0 = r11.isDisableSetRemarkName()
            r1 = 1
            if (r0 != r1) goto L26
        Lf:
            java.lang.String r0 = "ban_remark"
            r2.appendParam(r0, r1)
            java.util.Map r4 = r2.builder()
            java.lang.String r5 = "com.ss.android.ugc.aweme.bizlogic.maintain.remark.experiment.RemarkNameReverseExperiment"
            java.lang.String r6 = "com.ss.android.ugc.aweme.bizlogic.maintain.remark.experiment.RemarkNameReverseExperiment"
            java.lang.String r7 = "mobUserRemarkEntranceStatus"
            java.lang.String r8 = "(Lcom/ss/android/ugc/aweme/profile/model/User;)V"
            java.lang.String r9 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r3, r4, r5, r6, r7, r8, r9)
            return
        L26:
            r1 = 0
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.service.RelationServiceImpl.mobRemarkEntranceStatus(com.ss.android.ugc.aweme.profile.model.User):void");
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public void mobFollowPushOffLineFriends(C19349010g9 param) {
        Intrinsics.checkNotNullParameter(param, "param");
        Set<String> set = RelationStatistics.LIZ;
        String str = param.LIZIZ;
        String str2 = param.LIZJ;
        String str3 = param.LIZLLL;
        if (str3 == null) {
            str3 = "";
        }
        if (TextUtils.equals(str3, "click_push_offline_friends") && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "others_homepage");
            eventMapBuilderNewBuilder.appendParam("previous_page", "out_push");
            eventMapBuilderNewBuilder.appendParam("user_id", AccountProxyService.userService().getCurUserId());
            eventMapBuilderNewBuilder.appendParam("to_user_id", str);
            eventMapBuilderNewBuilder.appendParam("push_id", str2);
            eventMapBuilderNewBuilder.appendParam("gd_label", str3);
            eventMapBuilderNewBuilder.appendParam("card_type", "card");
            eventMapBuilderNewBuilder.appendParam("now_type", "others");
            if (param.LIZ) {
                eventMapBuilderNewBuilder.appendParam("is_add_friend", ProfileManager.VERSION);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_from_card", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.utils.RelationStatistics", "com.ss.android.ugc.aweme.feed.utils.RelationStatistics", "mobFollowPushOffLineFriends", "(Lcom/ss/android/ugc/aweme/recuserbiz/data/RecommendFollowFromCardParam;)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public void convertData(C0VWE loginGuideKevaModel) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(loginGuideKevaModel, "loginGuideKevaModel");
        Lazy lazy = OtherProfileLoginGuideUtils.LIZ;
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OtherProfileLoginGuideUtils convertData, has convert is ");
        Lazy lazy2 = OtherProfileLoginGuideUtils.LIZ;
        int i = 0;
        sb.append(((Keva) lazy2.getValue()).getBoolean("other_profile_login_guide_convert_v2", false));
        log.d("AwemeAccount-AccountLoginGuidePlatformization", StringBuilderCache.release(sb));
        if (!((Keva) lazy2.getValue()).getBoolean("other_profile_login_guide_convert_v2", false)) {
            log.d("AwemeAccount-AccountLoginGuidePlatformization", "OtherProfileLoginGuideUtils convertData,  convert start");
            KevaStorageImpl kevaStorageImpl = C394701Yo.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("did");
            sb2.append("_max_count_");
            String strRelease = StringBuilderCache.release(sb2);
            KevaStorageImpl kevaStorageImpl2 = C394701Yo.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append("count");
            int i2 = kevaStorageImpl2.getInt(StringBuilderCache.release(sb3));
            loginGuideKevaModel.LJIIJ(i2);
            if (i2 > 0) {
                i = 1;
            }
            loginGuideKevaModel.LJIILIIL(i);
            loginGuideKevaModel.LJIIIZ(i2);
            Long l = (Long) CollectionsKt___CollectionsKt.maxOrNull((Iterable) C394701Yo.LIZ());
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            loginGuideKevaModel.LJIIL(jLongValue);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("did");
            sb4.append("_continuous_count_");
            String strRelease2 = StringBuilderCache.release(sb4);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(strRelease2);
            sb5.append("count");
            loginGuideKevaModel.LJIIIIZZ(kevaStorageImpl2.getInt(StringBuilderCache.release(sb5)));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("did");
            sb6.append("_continuous_count_");
            String strRelease3 = StringBuilderCache.release(sb6);
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(strRelease3);
            sb7.append("exit_start_time");
            loginGuideKevaModel.LJIIJJI(kevaStorageImpl2.getLong(StringBuilderCache.release(sb7)));
            C0VWE.LJIILJJIL(loginGuideKevaModel, C394701Yo.LIZ());
            ((Keva) lazy2.getValue()).storeBoolean("other_profile_login_guide_convert_v2", true);
        }
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public String getAddMateTime(User user) {
        MateRelationStructData mateRelation;
        Long lValueOf;
        if (user == null || (mateRelation = user.getMateRelation()) == null || (lValueOf = Long.valueOf(mateRelation.getMateCreateTime())) == null || lValueOf.longValue() == 0) {
            return null;
        }
        long serverTime = NetworkUtils.getServerTime();
        if (serverTime < lValueOf.longValue()) {
            return null;
        }
        String str = (String) ProfileAddMateTimConfigSettings.LIZ.getValue();
        Long lCalculateDaysBetweenTimestamps = calculateDaysBetweenTimestamps(lValueOf.longValue(), serverTime);
        Triple<Integer, Integer, Integer> tripleConvertTimestampToDateParts = convertTimestampToDateParts(lValueOf.longValue());
        return StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(str, "%x", String.valueOf(tripleConvertTimestampToDateParts.getFirst().intValue()), false, 4, (Object) null), "%y", String.valueOf(tripleConvertTimestampToDateParts.getSecond().intValue()), false, 4, (Object) null), "%z", String.valueOf(tripleConvertTimestampToDateParts.getThird().intValue()), false, 4, (Object) null), "%t", String.valueOf(lCalculateDaysBetweenTimestamps), false, 4, (Object) null);
    }

    private final Long calculateDaysBetweenTimestamps(long j, long j2) {
        return Long.valueOf(((j2 - j) / 86400) + 1);
    }

    private final void dealProfileFullUserLoaded(User user, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call onOtherProfileFullUserLoaded: ");
        sb.append(str);
        RelationLog.i("user_center_log", StringBuilderCache.release(sb));
        C2396831IlS.LIZIZ.LJFF().LIZLLL(user);
        C19288710Rm.LIZ(user, "profile/other", null);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public void onOtherProfileFullUserLoaded(User user, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        Lazy lazy = UserCenterFixProfileUserWriteSettings.LIZ;
        if (((Boolean) UserCenterFixProfileUserWriteSettings.LIZ.getValue()).booleanValue()) {
            if (Intrinsics.areEqual(from, "API_LOAD")) {
                dealProfileFullUserLoaded(user, from);
            }
        } else {
            if (!Intrinsics.areEqual(from, "METHOD_LOAD_FULL_USER")) {
                return;
            }
            dealProfileFullUserLoaded(user, from);
        }
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public boolean isUnFollowFamiliarVideo(Aweme aweme, String str) {
        if (aweme == null) {
            return false;
        }
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            if (C19343610fH.LIZIZ.LJIIJ(aweme) || aweme.getAuthor() == null || C10W6.LJIIL(aweme)) {
                return false;
            }
            if ((!aweme.isFamiliar() || !Intrinsics.areEqual(str, "homepage_hot")) && !Intrinsics.areEqual(str, "homepage_familiar")) {
                return false;
            }
            return true;
        }
        CrashlyticsWrapper.log("FamiliarUtils", "eventType is empty!");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public int getRevertAssistInfoRightPosition(Map<String, Integer> map, String str, List<String> list) {
        return C034E.LIZ(str, list, map);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public void showRelationInnerPush(C1149230fu2 param, Map<String, String> extraMob, Function1<? super View, Unit> clickCallback) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(extraMob, "extraMob");
        Intrinsics.checkNotNullParameter(clickCallback, "clickCallback");
        IInnerPushService iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin = InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
        InnerPushConfig innerPushConfig = new InnerPushConfig(new RelationInnerPushWidget.InnerPushContent(param.LIZ, param.LIZIZ, param.LIZJ, param.LIZLLL, param.LJ, param.LJFF), new RelationInnerPushWidget(extraMob, clickCallback), "face_to_face", InnerPushPriority.Priority60, 5000, true, KickInnerPushPolicy.None, false, true, false, 180000, 30, 0, AFLambdaS346S0000000_48.get$arr$(359));
        innerPushConfig.setEvadeGlobalDialog(false);
        innerPushConfig.setForceUseDialogWindow(true);
        iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin.showLocalInnerPush(innerPushConfig, this);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public void addRevertAction(Object revertScene, Object obj, String str, Integer num, List<String> list, Function4<? super Integer, ? super String, Object, ? super List<String>, Unit> revert) {
        InterfaceC19375910kU interfaceC19375910kU;
        Intrinsics.checkNotNullParameter(revertScene, "revertScene");
        Intrinsics.checkNotNullParameter(revert, "revert");
        Object objLIZ = C2264311DdC.LIZIZ.LJIILL().LIZ();
        if ((objLIZ instanceof InterfaceC19375910kU) && (interfaceC19375910kU = (InterfaceC19375910kU) objLIZ) != null) {
            interfaceC19375910kU.LIZJ(this, new C19320510bY(num, obj, str, list), revert);
        }
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public void tryToShowRemoveFansSnackBar(User user, String enterFrom, LifecycleOwner lifecycleOwner, Function1<? super Integer, Unit> removeEvent, Function4<? super Integer, ? super String, Object, ? super List<String>, Unit> revert, Function0<Unit> sendRequest, Object obj, String str, Integer num, List<String> list, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(removeEvent, "removeEvent");
        Intrinsics.checkNotNullParameter(revert, "revert");
        Intrinsics.checkNotNullParameter(sendRequest, "sendRequest");
        C2264311DdC c2264311DdC = C2264311DdC.LIZIZ;
        C19362210iH c19362210iH = new C19362210iH((String) RemoveFansSnackBarTitleSetting.LIZ.getValue(), null);
        String uid = user.getUid();
        c2264311DdC.LJII(new C19362110iG(lifecycleOwner, c19362210iH, new C19440110uq(user.isSecret() ? 1 : 0, "remove_fans_toast", enterFrom, uid, (String) null, 48), removeEvent, revert, sendRequest, new C19320510bY(num, obj, str, list))).LIZ();
    }
}

package com.ss.android.ugc.aweme.feed.ui.masklayer2;

import X.AbstractC1083370eBo;
import X.AnonymousClass1164;
import X.AnonymousClass1463;
import X.C07FN;
import X.C0XD7;
import X.C1022300cbJ;
import X.C1080810e7g;
import X.C1080840e7j;
import X.C1083870eCc;
import X.C1084530eDg;
import X.C1085650eFU;
import X.C1086910eHW;
import X.C1086980eHd;
import X.C1087900eJ7;
import X.C1090470eNG;
import X.C1090560eNP;
import X.C1090570eNQ;
import X.C1090650eNY;
import X.C1090690eNc;
import X.C1092220eQ5;
import X.C1092280eQB;
import X.C1092440eQR;
import X.C1092470eQU;
import X.C1092490eQW;
import X.C1092510eQY;
import X.C1092520eQZ;
import X.C1092530eQa;
import X.C1092560eQd;
import X.C1093290eRo;
import X.C1093350eRu;
import X.C10W6;
import X.C1115400f1T;
import X.C14BS;
import X.C1656390t62;
import X.C1669500tRB;
import X.C1670810tTI;
import X.C1690690tzM;
import X.C16CJ;
import X.C16CK;
import X.C19315810an;
import X.C19452010wl;
import X.C19512111Fk;
import X.C1BTL;
import X.C1DCZ;
import X.C2002007m3;
import X.C20224513y4;
import X.C21629419e5;
import X.C21629519e6;
import X.C2199921Awd;
import X.C2253641D2p;
import X.C2397141Ilx;
import X.C923600a27;
import X.C924950a4I;
import X.C926260a6P;
import X.C928660aAH;
import X.C960100ayz;
import X.InterfaceC19301810Wn;
import X.InterfaceC19380410lD;
import X.InterfaceC1969707gq;
import X.InterfaceC2238708j8;
import X.InterfaceC945000aad;
import Y.AConsumerS111S0100000_24;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.live.base.model.longpresspanel.ItemIdentity;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.livesdkapi.ILiveLongPressPanelService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.bizlogic.diffusion.sharepanel.LongPressPanelRemoveDownloadBtnExp;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commercialize.model.AdDislikeModel;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeFeedServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.discover.absettings.SearchOuterLongPressAddPlaybackRate;
import com.ss.android.ugc.aweme.dislike.FeedDislikeHelperKt;
import com.ss.android.ugc.aweme.downgradeimpl.GoldLikeInteractionDowngradeImpl;
import com.ss.android.ugc.aweme.exp.RemoveFamiliarMarkFriendExperiment;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.experiment.FollowUpPlaybackSequenceSwitchExperiment;
import com.ss.android.ugc.aweme.feed.experiment.LongPressNotInterestingReason;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LongPressPanelSpeedOptimize;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.AutoNextViewModel;
import com.ss.android.ugc.aweme.feed.recommend.panel.RecommendToFriendsAction;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.DanMakuSwitchAction;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.LiveNotifyAction;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.PermissionAction;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.notintersting.NotInterestingCommonFeedReasonAction;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.feed.vm.RevisitAutoPlayViewModel;
import com.ss.android.ugc.aweme.feedliveshare.api.service.FlsExpService;
import com.ss.android.ugc.aweme.feedliveshare.impl.FlsExpServiceImpl;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.listen.ListenAwemeServiceImpl;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemeABKt;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.local_test.services.young.ILearningLocalService;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.playable.feed.service.PlayableServiceImpl;
import com.ss.android.ugc.aweme.playable.interactive.service.InteractivePlayableServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiCreateInstanceImpl;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.IFollowRelationService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.ShareExtService;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.AdmireAuth;
import com.ss.ugc.aweme.VideoTagStruct;
import io.reactivex.Single;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS1008S0100000_22;
import kotlin.jvm.internal.ALambdaS100S0400000_22;
import kotlin.jvm.internal.ALambdaS229S0300000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes18.dex */
public final class ActionsManager implements InterfaceC2238708j8<C21629419e5>, InterfaceC1969707gq {
    public static final /* synthetic */ int A = 0;
    public final InterfaceC945000aad a;
    public final Aweme b;
    public final String c;
    public final String d;
    public final String e;
    public final Context f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final Function1<SharePackage, Unit> k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final String f10108m;
    public SharePackage n;
    public final Room o;
    public final List<String> p;
    public final Lazy q;
    public final boolean r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public String f10109t;
    public String u;
    public final Lazy v;
    public boolean w;
    public String x;
    public Map<String, String> y;
    public final Lazy z;

    public ActionsManager() {
        throw null;
    }

    @Override // X.InterfaceC2238708j8
    public void onInternalEvent(C21629419e5 c21629419e5) {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ActionType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ActionType[] $VALUES;
        public static final ActionType ADD_CACHE_VIDEO;
        public static final ActionType ADD_WATCH_LATER;
        public static final ActionType AD_COMMENT;
        public static final ActionType AD_REPORT;
        public static final ActionType BULLET_SCREEN;
        public static final ActionType CANCEL_NOT_SEE_HIM;
        public static final ActionType COLLECT_TO_EMOJI;
        public static final ActionType CREATE_MIX;
        public static final ActionType DELETE;
        public static final ActionType DISLIKE;
        public static final ActionType DOWNLOAD;
        public static final ActionType DOWNLOADING;
        public static final ActionType DRAFT;
        public static final ActionType ECOM_PRODUCT_CARD;
        public static final ActionType EXTERNAL_SHARE;
        public static final ActionType FAVORITE;
        public static final ActionType FEED_LIVE_SHARE;
        public static final ActionType FOLLOW;
        public static final ActionType LIVE_OPT_RECOMMEND;
        public static final ActionType LIVE_REPORT;
        public static final ActionType NORMAL_REPORT;
        public static final ActionType NOT_INTERESTED;
        public static final ActionType NOT_SEE_HIM;
        public static final ActionType NOT_SEE_SIYU_PRODUCT_CARD;
        public static final ActionType PERMISSION;
        public static final ActionType PUBLISH_PRIVATE;
        public static final ActionType REMOVE_FRIEND;
        public static final ActionType REPOST;
        public static final ActionType REWARD;
        public static final ActionType SAVE_LOCAL;
        public static final ActionType SCAN_QR_CODE;
        public static final ActionType SEARCH_SAME_STYLE;
        public static final ActionType SELF_AD;
        public static final ActionType SHOOT_DUET;
        public static final ActionType SHOOT_SAME;
        public static final ActionType UNFOLLOW;
        public static final ActionType UPDATE_REMINDER;
        public static final ActionType WHY_SEE_AD;

        public static EnumEntries<ActionType> getEntries() {
            return $ENTRIES;
        }

        public static ActionType[] values() {
            return (ActionType[]) $VALUES.clone();
        }

        static {
            ActionType actionType = new ActionType("FAVORITE", 0);
            FAVORITE = actionType;
            ActionType actionType2 = new ActionType("DOWNLOAD", 1);
            DOWNLOAD = actionType2;
            ActionType actionType3 = new ActionType("DELETE", 2);
            DELETE = actionType3;
            ActionType actionType4 = new ActionType("SCAN_QR_CODE", 3);
            SCAN_QR_CODE = actionType4;
            ActionType actionType5 = new ActionType("COLLECT_TO_EMOJI", 4);
            COLLECT_TO_EMOJI = actionType5;
            ActionType actionType6 = new ActionType("UPDATE_REMINDER", 5);
            UPDATE_REMINDER = actionType6;
            ActionType actionType7 = new ActionType("SHOOT_SAME", 6);
            SHOOT_SAME = actionType7;
            ActionType actionType8 = new ActionType("SHOOT_DUET", 7);
            SHOOT_DUET = actionType8;
            ActionType actionType9 = new ActionType("WHY_SEE_AD", 8);
            WHY_SEE_AD = actionType9;
            ActionType actionType10 = new ActionType("REPOST", 9);
            REPOST = actionType10;
            ActionType actionType11 = new ActionType("SELF_AD", 10);
            SELF_AD = actionType11;
            ActionType actionType12 = new ActionType("FOLLOW", 11);
            FOLLOW = actionType12;
            ActionType actionType13 = new ActionType("UNFOLLOW", 12);
            UNFOLLOW = actionType13;
            ActionType actionType14 = new ActionType("DISLIKE", 13);
            DISLIKE = actionType14;
            ActionType actionType15 = new ActionType("NOT_INTERESTED", 14);
            NOT_INTERESTED = actionType15;
            ActionType actionType16 = new ActionType("NORMAL_REPORT", 15);
            NORMAL_REPORT = actionType16;
            ActionType actionType17 = new ActionType("AD_REPORT", 16);
            AD_REPORT = actionType17;
            ActionType actionType18 = new ActionType("AD_COMMENT", 17);
            AD_COMMENT = actionType18;
            ActionType actionType19 = new ActionType("LIVE_REPORT", 18);
            LIVE_REPORT = actionType19;
            ActionType actionType20 = new ActionType("SEARCH_SAME_STYLE", 19);
            SEARCH_SAME_STYLE = actionType20;
            ActionType actionType21 = new ActionType("NOT_SEE_HIM", 20);
            NOT_SEE_HIM = actionType21;
            ActionType actionType22 = new ActionType("CANCEL_NOT_SEE_HIM", 21);
            CANCEL_NOT_SEE_HIM = actionType22;
            ActionType actionType23 = new ActionType("FEED_LIVE_SHARE", 22);
            FEED_LIVE_SHARE = actionType23;
            ActionType actionType24 = new ActionType("REMOVE_FRIEND", 23);
            REMOVE_FRIEND = actionType24;
            ActionType actionType25 = new ActionType("PERMISSION", 24);
            PERMISSION = actionType25;
            ActionType actionType26 = new ActionType("ECOM_PRODUCT_CARD", 25);
            ECOM_PRODUCT_CARD = actionType26;
            ActionType actionType27 = new ActionType("NOT_SEE_SIYU_PRODUCT_CARD", 26);
            NOT_SEE_SIYU_PRODUCT_CARD = actionType27;
            ActionType actionType28 = new ActionType("EXTERNAL_SHARE", 27);
            EXTERNAL_SHARE = actionType28;
            ActionType actionType29 = new ActionType("CREATE_MIX", 28);
            CREATE_MIX = actionType29;
            ActionType actionType30 = new ActionType("REWARD", 29);
            REWARD = actionType30;
            ActionType actionType31 = new ActionType("LIVE_OPT_RECOMMEND", 30);
            LIVE_OPT_RECOMMEND = actionType31;
            ActionType actionType32 = new ActionType("BULLET_SCREEN", 31);
            BULLET_SCREEN = actionType32;
            ActionType actionType33 = new ActionType("DRAFT", 32);
            DRAFT = actionType33;
            ActionType actionType34 = new ActionType("PUBLISH_PRIVATE", 33);
            PUBLISH_PRIVATE = actionType34;
            ActionType actionType35 = new ActionType("DOWNLOADING", 34);
            DOWNLOADING = actionType35;
            ActionType actionType36 = new ActionType("ADD_WATCH_LATER", 35);
            ADD_WATCH_LATER = actionType36;
            ActionType actionType37 = new ActionType("ADD_CACHE_VIDEO", 36);
            ADD_CACHE_VIDEO = actionType37;
            ActionType actionType38 = new ActionType("SAVE_LOCAL", 37);
            SAVE_LOCAL = actionType38;
            ActionType[] actionTypeArr = {actionType, actionType2, actionType3, actionType4, actionType5, actionType6, actionType7, actionType8, actionType9, actionType10, actionType11, actionType12, actionType13, actionType14, actionType15, actionType16, actionType17, actionType18, actionType19, actionType20, actionType21, actionType22, actionType23, actionType24, actionType25, actionType26, actionType27, actionType28, actionType29, actionType30, actionType31, actionType32, actionType33, actionType34, actionType35, actionType36, actionType37, actionType38};
            $VALUES = actionTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(actionTypeArr);
        }

        public static ActionType valueOf(String str) {
            return (ActionType) Enum.valueOf(ActionType.class, str);
        }

        public ActionType(String str, int i) {
        }
    }

    public final void LJJJJI() {
        InterfaceC945000aad interfaceC945000aad = this.a;
        if (interfaceC945000aad != null) {
            interfaceC945000aad.dismiss("button");
        }
    }

    public final C1656390t62 LJJJJIZL() {
        return (C1656390t62) this.s.getValue();
    }

    public final int LJJJJJL() {
        return this.n.getExtras().getInt("is_from_graphic_detail", 0);
    }

    public final List<String> LJJJJL() {
        return (List) this.q.getValue();
    }

    public final C1092510eQY LJIILLIIL() {
        Object objCreateFeedbackItem = ((ILearningLocalService) ServiceManager.get().getService(ILearningLocalService.class)).createFeedbackItem(this, this.f, this.b);
        if (objCreateFeedbackItem == null || !(objCreateFeedbackItem instanceof C1092510eQY)) {
            return null;
        }
        return (C1092510eQY) objCreateFeedbackItem;
    }

    public final boolean LJJJJLL() {
        if (!Intrinsics.areEqual(this.c, "general_search") && !Intrinsics.areEqual(this.c, "search_result")) {
            return false;
        }
        return true;
    }

    public final C1092510eQY LIZJ() {
        if (!CommercializeFeedServiceImpl.LJJJJZI().LJIIIIZZ().LIZ(this.b)) {
            return null;
        }
        int i = 0;
        return new C1092510eQY(new C1092220eQ5(LJJJJLI(ActionType.AD_COMMENT), R.string.__res_0x7f111983, i, 12, i), new OptionAction(this) { // from class: X.0ePu
            public final ActionsManager h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "actionsManager");
                this.h = this;
            }

            @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                CommercializeFeedServiceImpl.LJJJJZI().LJIIIIZZ().LIZIZ(this.h.f, this.b);
            }
        });
    }

    public final C1092510eQY LIZLLL() {
        ShareExtService shareExtServiceExtService;
        int iLJJJJLI = LJJJJLI(ActionType.AD_REPORT);
        Aweme aweme = this.b;
        if (aweme == null || (shareExtServiceExtService = ShareProxyService.extService()) == null || !shareExtServiceExtService.LJJII(aweme)) {
            return null;
        }
        int i = 0;
        return new C1092510eQY(new C1092220eQ5(iLJJJJLI, R.string.__res_0x7f117601, i, 12, i), new OptionAction(this) { // from class: X.0eKS
            public final SharePackage h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "actionsManager");
                this.h = this.n;
            }

            @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
            public final void LIZ(View v) {
                AwemeRawAd awemeRawAdLIZIZ;
                Aweme aweme2;
                boolean z;
                Long groupId;
                Intrinsics.checkNotNullParameter(v, "v");
                Aweme aweme3 = this.b;
                if (aweme3 != null) {
                    if (aweme3.isAd() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme3)) != null && awemeRawAdLIZIZ.isReportEnable() && (aweme2 = this.b) != null) {
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", this.c);
                        eventMapBuilderNewBuilder.appendParam("author_id", aweme2.getAuthorUid());
                        eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme2)));
                        eventMapBuilderNewBuilder.appendParam("enter_method", "long_press");
                        eventMapBuilderNewBuilder.appendParam("scene_id", "1003");
                        eventMapBuilderNewBuilder.appendParam("is_from_ad", CommonAdDataBaseUtils.LJIIIZ(aweme2));
                        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                        Aweme aweme4 = this.b;
                        String str = this.c;
                        if (aweme4 != null && CommonAdDataBaseUtils.LJJJJJL(str)) {
                            eventMapBuilderNewBuilder.appendParam("search_id", C877410YNk.LJIIIIZZ(aweme4));
                        }
                        if (aweme2.isAd()) {
                            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2);
                            if (awemeRawAdLIZIZ2 != null) {
                                groupId = awemeRawAdLIZIZ2.getGroupId();
                            } else {
                                groupId = null;
                            }
                            eventMapBuilderNewBuilder.appendParam("group_id", groupId);
                        } else {
                            eventMapBuilderNewBuilder.appendParam("group_id", aweme2.getAid());
                        }
                        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme2);
                        if (awemeRawAdLIZIZ3 != null && awemeRawAdLIZIZ3.isFeedPlayable()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            PlayableServiceImpl.LJIIIIZZ().LIZIZ("report");
                        } else {
                            AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme2);
                            if (awemeRawAdLIZIZ4 != null && awemeRawAdLIZIZ4.isInteractiveVideo()) {
                                InteractivePlayableServiceImpl.LJI().LIZJ(this.b, "report");
                            } else {
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("report", C16EO.LJJJJLL(eventMapBuilderNewBuilder.builder()), "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.AdVideoReportAction", "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.AdVideoReportAction", "mobReport", "()V", "0");
                            }
                        }
                    }
                    C1085510eFG c1085510eFGLJIJI = ShareProxyService.extService().LJIJI(aweme3);
                    if (c1085510eFGLJIJI != null) {
                        Context context = v.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        c1085510eFGLJIJI.execute(context, this.h);
                    }
                }
            }
        });
    }

    public final List<C1092510eQY> LJIIIIZZ() {
        String aid;
        ArrayList arrayList = new ArrayList();
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        if (!iDanmakuServiceLIZ.v0(this.b) || iDanmakuServiceLIZ.U() >= 0) {
            return arrayList;
        }
        C20224513y4.LIZIZ(arrayList, LJIIJ());
        String str = this.f10108m;
        Aweme aweme = this.b;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (iDanmakuServiceLIZ.J(str, aid)) {
            C20224513y4.LIZIZ(arrayList, LJIIIZ());
        }
        return arrayList;
    }

    public final C1092510eQY LJIIIZ() {
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        if (!iDanmakuServiceLIZ.v0(this.b)) {
            return null;
        }
        int i = 0;
        return new C1092510eQY(new C1092220eQ5(R.drawable.__res_0x7f08138e, R.string.__res_0x7f111a30, i, 12, i), new C1080810e7g(this));
    }

    public final C1092510eQY LJIIZILJ() {
        Aweme aweme = this.b;
        if (aweme == null || !aweme.isLifeSpuCard()) {
            return null;
        }
        int i = 0;
        C1092220eQ5 c1092220eQ5 = new C1092220eQ5(LJJJJLI(ActionType.NOT_INTERESTED), R.string.__res_0x7f116314, i, 12, i);
        C16CJ c16cjLJJIJLIJ = PoiCreateInstanceImpl.LJJJJIZL().LJJIJLIJ(this);
        Intrinsics.checkNotNull(c16cjLJJIJLIJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction");
        return new C1092510eQY(c1092220eQ5, c16cjLJJIJLIJ);
    }

    public final C1092510eQY LJIJI() {
        List<String> list = this.p;
        if ((list != null && !list.contains("dislike")) || !ArraysKt___ArraysKt.contains(C924950a4I.LIZ, this.c)) {
            return null;
        }
        int iLJJJJLI = LJJJJLI(ActionType.NOT_INTERESTED);
        OptionAction optionActionLJJJ = LiveOuterService.LLLLLLIL().LJJJ(this);
        if (!(optionActionLJJJ instanceof OptionAction) || optionActionLJJJ == null) {
            return null;
        }
        int i = 0;
        return new C1092510eQY(new C1092220eQ5(iLJJJJLI, R.string.__res_0x7f116314, i, 12, i), optionActionLJJJ);
    }

    public final C1092510eQY LJJIIJ() {
        Aweme aweme = this.b;
        if (aweme == null || !aweme.isLifeSpuCard()) {
            return null;
        }
        int i = 0;
        C1092220eQ5 c1092220eQ5 = new C1092220eQ5(LJJJJLI(ActionType.NOT_SEE_SIYU_PRODUCT_CARD), R.string.__res_0x7f111b3e, i, 12, i);
        C16CK c16ckLJIIJ = PoiCreateInstanceImpl.LJJJJIZL().LJIIJ(this);
        Intrinsics.checkNotNull(c16ckLJIIJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction");
        return new C1092510eQY(c1092220eQ5, c16ckLJIIJ);
    }

    public final C1092520eQZ LJJIIZI() {
        Aweme aweme = this.b;
        if (aweme == null || !C21629519e6.LJJJJLL(aweme) || C21629519e6.LJIJI(this.b) || this.f == null) {
            return null;
        }
        int iLJJJJLI = LJJJJLI(ActionType.PERMISSION);
        String string = this.f.getString(R.string.__res_0x7f111c72);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new C1092520eQZ(new C1092440eQR(iLJJJJLI, string), new PermissionAction(this));
    }

    public final C1092510eQY LJJIJIIJIL() {
        ShareExtService shareExtServiceExtService;
        int iLJJJJLI = LJJJJLI(ActionType.NORMAL_REPORT);
        Aweme aweme = this.b;
        if (aweme == null || (shareExtServiceExtService = ShareProxyService.extService()) == null || !shareExtServiceExtService.LJJIIJZLJL(aweme) || !ComplianceServiceProvider.reportService().LJIIL()) {
            return null;
        }
        int i = 0;
        return new C1092510eQY(new C1092220eQ5(iLJJJJLI, R.string.__res_0x7f117601, i, 12, i), new C1090470eNG(this));
    }

    public final C1092510eQY LJJIJIL() {
        AdmireAuth admireAuth;
        Aweme aweme = this.b;
        if (aweme != null && (admireAuth = aweme.admireAuth) != null && admireAuth.isAdmire == 1 && !aweme.isStory()) {
            int i = 0;
            return new C1092510eQY(new C1092220eQ5(LJJJJLI(ActionType.REWARD), R.string.__res_0x7f1176ad, i, 12, i), new OptionAction(this) { // from class: X.0e7e
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    long jLongValue;
                    Long l;
                    String aid;
                    super(this);
                    Intrinsics.checkNotNullParameter(this, "actionsManager");
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    Aweme aweme2 = this.b;
                    eventMapBuilderNewBuilder.appendParam("group_id", (aweme2 == null || (aid = aweme2.getAid()) == null) ? "" : aid);
                    Aweme aweme3 = this.b;
                    if (aweme3 != null && (l = aweme3.authorUserId) != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    eventMapBuilderNewBuilder.appendParam("author_id", jLongValue);
                    eventMapBuilderNewBuilder.appendParam("enter_from", this.c);
                    eventMapBuilderNewBuilder.appendParam("enter_method", "long_press");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("show_zanshang_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.RewardAction", "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.RewardAction", "<init>", "(Lcom/ss/android/ugc/aweme/feed/ui/masklayer2/ActionsManager;)V", "0");
                }

                @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
                public final void LIZ(final View v) {
                    String secAuthorUid;
                    String aid;
                    String nickname;
                    String aid2;
                    long jLongValue;
                    Long l;
                    User author;
                    UrlModel avatarThumb;
                    List<String> urlList;
                    User author2;
                    UrlModel avatarThumb2;
                    List<String> urlList2;
                    User author3;
                    Intrinsics.checkNotNullParameter(v, "v");
                    String aid3 = null;
                    if (!AccountProxyService.userService().isLogin()) {
                        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                        String str = this.c;
                        C0VSS c0vss = new C0VSS();
                        Aweme aweme2 = this.b;
                        if (aweme2 != null) {
                            aid3 = aweme2.getAid();
                        }
                        c0vss.LIZ.putString("group_id", aid3);
                        AccountProxyService.showLogin(currentActivity, str, "click_share_button", c0vss.LIZ, new AccountProxyService.OnLoginCallback() { // from class: X.0e7f
                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                            }

                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final void onResultOK() {
                                LIZ(v);
                            }
                        });
                        return;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Aweme aweme3 = this.b;
                    if (aweme3 != null) {
                        secAuthorUid = aweme3.getSecAuthorUid();
                    } else {
                        secAuthorUid = null;
                    }
                    linkedHashMap.put("author_id", secAuthorUid);
                    Aweme aweme4 = this.b;
                    if (aweme4 != null) {
                        aid = aweme4.getAid();
                    } else {
                        aid = null;
                    }
                    linkedHashMap.put("item_id", aid);
                    Aweme aweme5 = this.b;
                    if (aweme5 != null && (author3 = aweme5.getAuthor()) != null) {
                        nickname = author3.getNickname();
                    } else {
                        nickname = null;
                    }
                    linkedHashMap.put("username", nickname);
                    Aweme aweme6 = this.b;
                    if (aweme6 != null && (author = aweme6.getAuthor()) != null && (avatarThumb = author.getAvatarThumb()) != null && (urlList = avatarThumb.getUrlList()) != null && !urlList.isEmpty()) {
                        Aweme aweme7 = this.b;
                        if (aweme7 != null && (author2 = aweme7.getAuthor()) != null && (avatarThumb2 = author2.getAvatarThumb()) != null && (urlList2 = avatarThumb2.getUrlList()) != null) {
                            aid3 = urlList2.get(0);
                        }
                        linkedHashMap.put("avatar", aid3);
                    }
                    linkedHashMap.put("enter_from", this.c);
                    linkedHashMap.put("enter_method", "long_press");
                    CommentService.LIZ.getClass();
                    CommentServiceImpl.LLLL().LLJJLIIIJLLLLLLLZ(linkedHashMap);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    Aweme aweme8 = this.b;
                    if (aweme8 == null || (aid2 = aweme8.getAid()) == null) {
                        aid2 = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("group_id", aid2);
                    Aweme aweme9 = this.b;
                    if (aweme9 != null && (l = aweme9.authorUserId) != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    eventMapBuilderNewBuilder.appendParam("author_id", jLongValue);
                    eventMapBuilderNewBuilder.appendParam("enter_from", this.c);
                    eventMapBuilderNewBuilder.appendParam("enter_method", "long_press");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("click_zanshang_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.RewardAction", "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.RewardAction", "doClick", "(Landroid/view/View;)V", "0");
                }
            });
        }
        return null;
    }

    public final boolean LJJJJZI() {
        boolean z;
        User author;
        List<String> list = this.p;
        if (list != null && !list.contains("message")) {
            z = true;
        } else {
            z = false;
        }
        if (this.b != null && AccountProxyService.userService().isLogin() && !C1086910eHW.LIZJ(this.b)) {
            Aweme aweme = this.b;
            if (aweme != null) {
                author = aweme.getAuthor();
            } else {
                author = null;
            }
            if (!C10W6.LJIJJLI(author) && !z) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final C1092510eQY LJ() {
        boolean z;
        boolean z2;
        Aweme aweme = this.b;
        if (aweme == null) {
            return null;
        }
        boolean z3 = true;
        if (!aweme.isAd() && !aweme.isMultiImage() && !aweme.isCopyRightLongVideo()) {
            z = true;
        } else {
            z = false;
        }
        if (LJJJJLL() && (Intrinsics.areEqual("search_result_all_cover", this.h) || Intrinsics.areEqual("search_result_video_cover", this.h))) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (Intrinsics.areEqual(this.c, "watch_later_play") || z2 || XrtcProxyServiceImpl.LJJIJ().LJIIJJI()) {
            z3 = false;
        }
        if (!C2199921Awd.LIZIZ.enable() || !z || !z3) {
            return null;
        }
        int i = 0;
        return new C1092510eQY(new C1092220eQ5(LJJJJLI(ActionType.ADD_WATCH_LATER), R.string.__res_0x7f11199d, i, 12, i), new C0XD7(this));
    }

    public final C1092510eQY LJI() {
        int i;
        C1092510eQY c1092510eQY = null;
        if (PhotosService.LIZIZ.LJJJ().isSlides(this.b)) {
            return null;
        }
        C19452010wl c19452010wl = C19452010wl.LIZIZ;
        if (c19452010wl.LIZLLL().LJII(Integer.valueOf(C1087900eJ7.LIZ(this.f)), this.c, this.b, null) && c19452010wl.LIZLLL().LJ() && FeedPinchService.INSTANCE.isFromPinchStableView(this.f, this.c, this.b) != 1) {
            boolean zLJFF = c19452010wl.LIZLLL().LJFF();
            int iLJJJJLI = LJJJJLI(ActionType.BULLET_SCREEN);
            if (zLJFF) {
                i = R.string.__res_0x7f111b5d;
            } else {
                i = R.string.__res_0x7f111b5e;
            }
            int i2 = 0;
            c1092510eQY = new C1092510eQY(new C1092220eQ5(iLJJJJLI, i, i2, 12, i2), new OptionAction(this) { // from class: X.0ePD
                public final ActionsManager h;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this);
                    Intrinsics.checkNotNullParameter(this, "am");
                    this.h = this;
                }

                @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
                public final void LIZ(View v) {
                    String str;
                    Intrinsics.checkNotNullParameter(v, "v");
                    C19452010wl c19452010wl2 = C19452010wl.LIZIZ;
                    boolean zLJFF2 = c19452010wl2.LIZLLL().LJFF();
                    InterfaceC1384310m1C interfaceC1384310m1CLIZLLL = c19452010wl2.LIZLLL();
                    boolean z = !zLJFF2;
                    Aweme aweme = this.h.b;
                    if (aweme != null) {
                        aweme.getAid();
                    }
                    interfaceC1384310m1CLIZLLL.LJIIIIZZ(z);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_method", this.h.e);
                    if (zLJFF2) {
                        str = "turn_off";
                    } else {
                        str = "turn_on";
                    }
                    eventMapBuilderNewBuilder.appendParam("click_status", str);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("bullet_chatting_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.BulletScreenAction", "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.BulletScreenAction", "doClick", "(Landroid/view/View;)V", "0");
                    EventBusWrapper.post(new C1353540lDZ(z, null, 6));
                }
            });
        }
        return c1092510eQY;
    }

    public final C1092510eQY LJII() {
        Aweme aweme = this.b;
        if (aweme == null || aweme.isAd() || C21629519e6.LJJJJLL(this.b)) {
            return null;
        }
        C19512111Fk.LIZIZ.getBlockService().LJ();
        if (TextUtils.equals(this.c, "homepage_familiar") && C10W6.LJIIL(this.b)) {
            return null;
        }
        boolean zEquals = TextUtils.equals(this.c, "homepage_hot");
        if ((!TextUtils.equals(this.c, "homepage_follow") && !TextUtils.equals(this.c, "homepage_follow_ecom") && !TextUtils.equals(this.c, "homepage_familiar") && !zEquals) || !C10W6.LJIIL(this.b)) {
            return null;
        }
        int i = 0;
        return new C1092510eQY(new C1092220eQ5(LJJJJLI(ActionType.UNFOLLOW), R.string.__res_0x7f11b5cf, i, 12, i), new C923600a27(this));
    }

    public final C1092510eQY LJIIJ() {
        int i;
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        String aid = null;
        if (!iDanmakuServiceLIZ.v0(this.b)) {
            return null;
        }
        String str = this.f10108m;
        Aweme aweme = this.b;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        boolean zT = iDanmakuServiceLIZ.T(str, aid);
        int iX0 = iDanmakuServiceLIZ.x0(zT);
        if (zT) {
            i = R.string.__res_0x7f111a34;
        } else {
            i = R.string.__res_0x7f111a33;
        }
        int i2 = 0;
        return new C1092510eQY(new C1092220eQ5(iX0, i, i2, 12, i2), new DanMakuSwitchAction(this, LJJJJIZL()));
    }

    public final C1092510eQY LJIIL() {
        ShareExtService shareExtServiceExtService;
        int iLJJJJLI = LJJJJLI(ActionType.DOWNLOAD);
        Aweme aweme = this.b;
        if (aweme != null && (shareExtServiceExtService = ShareProxyService.extService()) != null && shareExtServiceExtService.needDownloadAction(aweme, this.c) && (C21629519e6.LJJJJLL(aweme) || !((Boolean) LongPressPanelRemoveDownloadBtnExp.LIZ.getValue()).booleanValue())) {
            C1086980eHd.LIZ(this.b, this.c, true);
            int i = 0;
            return new C1092510eQY(new C1092220eQ5(iLJJJJLI, R.string.__res_0x7f117776, i, 12, i), new C1090690eNc(this));
        }
        C1086980eHd.LIZ(this.b, this.c, false);
        return null;
    }

    public final C1092510eQY LJIILIIL() {
        ShareExtService shareExtServiceExtService;
        int i;
        VideoControl videoControl;
        IGoldLikeInteraction iGoldLikeInteractionLIZ = GoldLikeInteractionDowngradeImpl.LIZ();
        if (ShareProxyService.shareService().isRemoveLongPressPanelFavoriteBtn()) {
            if (!FeedDislikeHelperKt.LIZJ(this.b, this.c) && (iGoldLikeInteractionLIZ == null || !iGoldLikeInteractionLIZ.shouldHideCollectFeedButton(this.b))) {
                return null;
            }
        }
        Aweme aweme = this.b;
        if (aweme != null && (videoControl = aweme.getVideoControl()) != null && videoControl.timerStatus == 0) {
            return null;
        }
        int iLJJJJLI = LJJJJLI(ActionType.FAVORITE);
        Aweme aweme2 = this.b;
        if (aweme2 == null || (shareExtServiceExtService = ShareProxyService.extService()) == null || !shareExtServiceExtService.LJJIIJ(aweme2)) {
            return null;
        }
        if (aweme2.isCollected()) {
            i = R.string.__res_0x7f110fa0;
        } else {
            i = R.string.__res_0x7f118616;
        }
        return new C1092510eQY(new C1092220eQ5(iLJJJJLI, i, -1, 4, 0), new C1085650eFU(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Integer] */
    public final C1092510eQY LJIJ() {
        if (!ListenAwemeABKt.LIZ() || !ListenAwemeServiceImpl.LJIILIIL().LIZJ(this.b, this.c, this.i, this.h)) {
            return null;
        }
        int i = R.drawable.__res_0x7f0814d0;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Integer.valueOf(R.string.__res_0x7f111ad1);
        }
        int i2 = 0;
        return new C1092510eQY(new C1092220eQ5(i, ((Number) callScope.getCallResult().value).intValue(), i2, 12, i2), new OptionAction(this) { // from class: X.0ePG
            public final ActionsManager h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "actionsManager");
                this.h = this;
            }

            @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                if (!ListenAwemeABKt.LIZ()) {
                    return;
                }
                Context context = this.h.f;
                if (context instanceof FragmentActivity) {
                    ((C1399840mQF) ViewModelProviders.of((FragmentActivity) context).get(C1399840mQF.class)).a.postValue(new C815310Vrq(this.c, "long_press"));
                }
            }
        });
    }

    public final C1092490eQW LJIJJ() {
        ILiveLongPressPanelService iLiveLongPressPanelService;
        if (!AccountProxyService.userService().isLogin() || (iLiveLongPressPanelService = (ILiveLongPressPanelService) com.bytedance.android.live.utility.ServiceManager.getService(ILiveLongPressPanelService.class)) == null) {
            return null;
        }
        if (iLiveLongPressPanelService.isNewLiveLongPressPanelEnable()) {
            List<String> listLJJJJL = LJJJJL();
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = "DOU_PLUS".toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!listLJJJJL.contains(lowerCase)) {
                return null;
            }
        }
        if (!iLiveLongPressPanelService.enableDouplus()) {
            return null;
        }
        int i = 0;
        return new C1092490eQW(new C1092220eQ5(R.drawable.__res_0x7f08151f, R.string.__res_0x7f1151fe, i, 12, i), new OptionAction(this) { // from class: X.0aAK
            public final ActionsManager h;
            public final ILiveLongPressPanelService i;
            public final int j;

            @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
            public final void LIZJ(Function1<? super Map<String, ? extends Object>, Unit> function1) {
                ILiveLongPressPanelService iLiveLongPressPanelService2 = this.i;
                if (iLiveLongPressPanelService2 != null) {
                    iLiveLongPressPanelService2.logDouPlusShow(this.j);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "actionsManager");
                this.h = this;
                this.i = (ILiveLongPressPanelService) com.bytedance.android.live.utility.ServiceManager.getService(ILiveLongPressPanelService.class);
                this.j = 6;
            }

            @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
            public final void LIZ(View v) {
                long id;
                Context context;
                ILiveLongPressPanelService iLiveLongPressPanelService2;
                Intrinsics.checkNotNullParameter(v, "v");
                Room room = this.h.o;
                if (room != null) {
                    id = room.getId();
                } else {
                    id = 0;
                }
                String curSecUserId = AccountService.LIZLLL().userService().getCurSecUserId();
                if (curSecUserId == null) {
                    curSecUserId = "";
                }
                InterfaceC945000aad interfaceC945000aad = this.h.a;
                if (interfaceC945000aad != null && (context = interfaceC945000aad.getContext()) != null && (iLiveLongPressPanelService2 = this.i) != null) {
                    iLiveLongPressPanelService2.clickDouPlus(id, curSecUserId, context);
                }
            }
        }, ItemIdentity.DOU_PLUS);
    }

    public final C1092510eQY LJJIIZ() {
        int i;
        int i2;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = ActivityStack.getTopActivity();
        }
        IPadCommonServiceDelegate iPadCommonServiceDelegate = IPadCommonServiceDelegate.INSTANCE;
        if ((!iPadCommonServiceDelegate.LJII() && !iPadCommonServiceDelegate.LJIILJJIL()) || (!(currentActivity instanceof IMainActivity) && !(currentActivity instanceof AnonymousClass1463))) {
            return null;
        }
        if (Intrinsics.areEqual(this.c, "compilation_play") && !C1BTL.LIZIZ.LIZLLL()) {
            return null;
        }
        C1670810tTI c1670810tTI = AutoNextViewModel.e;
        Context context = this.f;
        c1670810tTI.getClass();
        AutoNextViewModel autoNextViewModelLIZ = C1670810tTI.LIZ(context);
        if (autoNextViewModelLIZ != null && autoNextViewModelLIZ.Zk1()) {
            i = R.drawable.__res_0x7f081527;
            i2 = R.string.__res_0x7f111a04;
        } else {
            i = R.drawable.__res_0x7f081528;
            i2 = R.string.__res_0x7f111b56;
        }
        int i3 = 0;
        return new C1092510eQY(new C1092220eQ5(i, i2, i3, 12, i3), new OptionAction(this) { // from class: X.0eRY
            public final ActionsManager h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "actionsManager");
                this.h = this;
            }

            @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
            public final void LIZ(View v) {
                String aid;
                String authorUid;
                LogPbBean logPbBean;
                String imprId;
                String groupId;
                QLiveData<Boolean> qLiveDataYk1;
                String groupId2;
                Intrinsics.checkNotNullParameter(v, "v");
                Lazy lazy = FollowUpPlaybackSequenceSwitchExperiment.LIZ;
                String requestId = null;
                if (FollowUpPlaybackSequenceSwitchExperiment.LIZJ(this.c, this.h.i)) {
                    RevisitAutoPlayViewModel revisitAutoPlayViewModelLIZ = C1093440eS3.LIZ(this.h.f);
                    if (revisitAutoPlayViewModelLIZ != null && (qLiveDataYk1 = revisitAutoPlayViewModelLIZ.Yk1()) != null && Intrinsics.areEqual(qLiveDataYk1.getValue(), Boolean.TRUE)) {
                        RevisitAutoPlayViewModel revisitAutoPlayViewModelLIZ2 = C1093440eS3.LIZ(this.h.f);
                        if (revisitAutoPlayViewModelLIZ2 != null) {
                            String str = this.c;
                            ActionsManager actionsManager = this.h;
                            String str2 = actionsManager.i;
                            Aweme aweme = actionsManager.b;
                            if (aweme != null) {
                                groupId2 = aweme.getGroupId();
                            } else {
                                groupId2 = null;
                            }
                            Aweme aweme2 = this.h.b;
                            if (aweme2 != null) {
                                requestId = aweme2.getAuthorUid();
                            }
                            revisitAutoPlayViewModelLIZ2.al1(str, str2, groupId2, requestId, false);
                            return;
                        }
                        return;
                    }
                    RevisitAutoPlayViewModel revisitAutoPlayViewModelLIZ3 = C1093440eS3.LIZ(this.h.f);
                    if (revisitAutoPlayViewModelLIZ3 == null) {
                        return;
                    }
                    String str3 = this.c;
                    ActionsManager actionsManager2 = this.h;
                    String str4 = actionsManager2.i;
                    Aweme aweme3 = actionsManager2.b;
                    if (aweme3 != null) {
                        groupId = aweme3.getGroupId();
                    } else {
                        groupId = null;
                    }
                    Aweme aweme4 = this.h.b;
                    if (aweme4 != null) {
                        requestId = aweme4.getAuthorUid();
                    }
                    revisitAutoPlayViewModelLIZ3.al1(str3, str4, groupId, requestId, true);
                    return;
                }
                C1670810tTI c1670810tTI2 = AutoNextViewModel.e;
                Context context2 = this.h.f;
                c1670810tTI2.getClass();
                AutoNextViewModel autoNextViewModelLIZ2 = C1670810tTI.LIZ(context2);
                if (autoNextViewModelLIZ2 == null) {
                    return;
                }
                String str5 = this.c;
                Aweme aweme5 = this.b;
                if (aweme5 != null) {
                    aid = aweme5.getAid();
                } else {
                    aid = null;
                }
                Aweme aweme6 = this.b;
                if (aweme6 != null) {
                    authorUid = aweme6.getAuthorUid();
                } else {
                    authorUid = null;
                }
                Aweme aweme7 = this.b;
                if (aweme7 != null && (logPbBean = aweme7.logPb) != null && (imprId = logPbBean.getImprId()) != null) {
                    requestId = imprId;
                } else {
                    Aweme aweme8 = this.b;
                    if (aweme8 != null) {
                        requestId = aweme8.getRequestId();
                    }
                }
                autoNextViewModelLIZ2.bl1("long_press", str5, aid, authorUid, requestId);
            }
        });
    }

    public final C1092520eQZ LJJIJIIJI() {
        User curUser;
        Aweme aweme;
        Aweme aweme2;
        User author;
        User author2;
        boolean zLIZ = false;
        if (!((Boolean) RemoveFamiliarMarkFriendExperiment.LIZ.getValue()).booleanValue() && (((curUser = AccountProxyService.userService().getCurUser()) == null || !curUser.isBusinessAccount()) && (((aweme = this.b) == null || (author2 = aweme.getAuthor()) == null || !author2.isBusinessAccount()) && ((aweme2 = this.b) == null || (author = aweme2.getAuthor()) == null || C19315810an.LIZJ(author))))) {
            zLIZ = C2002007m3.LIZ(this.b);
        }
        if (!zLIZ || this.f == null) {
            return null;
        }
        int iLJJJJLI = LJJJJLI(ActionType.REMOVE_FRIEND);
        String string = this.f.getString(R.string.__res_0x7f111c73);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new C1092520eQZ(new C1092440eQR(iLJJJJLI, string), new OptionAction(this) { // from class: X.0eR9
            public final ActionsManager h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "actionsManager");
                this.h = this;
            }

            @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
            public final void LIZ(View v) {
                Aweme aweme3;
                User author3;
                String authorUid;
                Intrinsics.checkNotNullParameter(v, "v");
                Context context = this.h.f;
                if (context != null && (aweme3 = this.b) != null && (author3 = aweme3.getAuthor()) != null) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", this.c);
                    eventMapBuilderNewBuilder.appendParam("enter_method", this.d);
                    Aweme aweme4 = this.b;
                    String aid = null;
                    if (aweme4 != null) {
                        authorUid = aweme4.getAuthorUid();
                    } else {
                        authorUid = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("to_user_id", authorUid);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("click_remove_friend", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.RemoveFriendAction", "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.RemoveFriendAction", "mobClickRemoveFriendBtn", "()V", "0");
                    C19391710n2 c19391710n2 = C19391710n2.LIZIZ;
                    String str = this.c;
                    String str2 = this.d;
                    Aweme aweme5 = this.b;
                    if (aweme5 != null) {
                        aid = aweme5.getAid();
                    }
                    c19391710n2.LJJIJ(context, new C10YA(str, str2, aid, 2), author3);
                }
            }
        });
    }

    public final C1092510eQY LJJJ() {
        float speed;
        int i;
        int i2;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        if (!C1669500tRB.LIZJ(this.b, this.c) || Intrinsics.areEqual("search_result_video_cover", this.h)) {
            return null;
        }
        if (Intrinsics.areEqual("search_result_all_cover", this.h)) {
            Lazy lazy = SearchOuterLongPressAddPlaybackRate.LIZ;
            if (!SearchOuterLongPressAddPlaybackRate.LIZ(this.b)) {
                return null;
            }
        }
        C1690690tzM.LIZJ().getClass();
        ISimPlayer iSimPlayerLJI = DPlayerFeedUtilsKt.LJI();
        if (iSimPlayerLJI != null && (videoInfoProvider = iSimPlayerLJI.getVideoInfoProvider()) != null) {
            speed = videoInfoProvider.getSpeed();
        } else {
            speed = 1.0f;
        }
        List listLIZ = LongPressPanelSpeedOptimize.LIZ();
        if (speed != 1.0f && listLIZ.contains(Float.valueOf(speed))) {
            i = R.drawable.__res_0x7f0813bf;
            i2 = R.color.__res_0x7f06103a;
        } else {
            i = R.drawable.__res_0x7f0813bd;
            i2 = -1;
        }
        return new C1092510eQY(new C1092220eQ5(i, R.string.__res_0x7f111c46, 0, i2), new C1080840e7j(this, LJJJJIZL()));
    }

    public final C1092510eQY LJJJIL() throws Resources.NotFoundException {
        C07FN c07fn;
        ILive live;
        Context context = this.f;
        if (context == null) {
            return null;
        }
        int iLJJJJLI = LJJJJLI(ActionType.LIVE_OPT_RECOMMEND);
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL == null || (live = iLiveOuterServiceLLLLLLIL.getLive()) == null || (c07fn = (C07FN) live.getLiveSettingValue("live_long_press_dislike", new C07FN())) == null) {
            c07fn = new C07FN();
        }
        String strLIZLLL = c07fn.LIZLLL();
        int i = R.string.__res_0x7f111b5c;
        if (strLIZLLL == null) {
            strLIZLLL = context.getResources().getString(R.string.__res_0x7f111b5c);
            Intrinsics.checkNotNullExpressionValue(strLIZLLL, "getString(...)");
        }
        return new C1092510eQY(new C1092220eQ5(iLJJJJLI, i, strLIZLLL), new C926260a6P(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [T, X.0eNE] */
    public final C1092520eQZ LJJJJ() {
        AwemeRawAd awemeRawAdLIZIZ;
        AdDislikeModel adDislikeModel;
        Aweme aweme = this.b;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (adDislikeModel = awemeRawAdLIZIZ.getAdDislikeModel()) != null && !TextUtils.isEmpty(adDislikeModel.getName())) {
            int iLJJJJLI = LJJJJLI(ActionType.WHY_SEE_AD);
            String name = adDislikeModel.getName();
            Intrinsics.checkNotNull(name);
            C1092440eQR c1092440eQR = new C1092440eQR(iLJJJJLI, name);
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = new OptionAction(this) { // from class: X.0eNE
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "actionsManager");
                    }

                    /* JADX WARN: Removed duplicated region for block: B:33:0x0089  */
                    /* JADX WARN: Removed duplicated region for block: B:43:0x00b7  */
                    /* JADX WARN: Removed duplicated region for block: B:46:0x00c0  */
                    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZ(android.view.View r7) {
                        /*
                            r6 = this;
                            java.lang.String r0 = "v"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.b
                            r3 = 1
                            r5 = 0
                            if (r0 == 0) goto Lc4
                            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
                            if (r0 == 0) goto Lc4
                            com.ss.android.ugc.aweme.commercialize.model.AdDislikeModel r0 = r0.getAdDislikeModel()
                            if (r0 == 0) goto Lc4
                            java.lang.String r4 = r0.getDislikeUrl(r3)
                        L1b:
                            boolean r0 = android.text.TextUtils.isEmpty(r4)
                            if (r0 != 0) goto Lbf
                            android.content.Context r2 = r7.getContext()
                            android.content.Context r0 = r7.getContext()
                            boolean r0 = r0 instanceof android.app.Activity
                            if (r0 != 0) goto L44
                            android.content.Context r0 = r7.getContext()
                            boolean r0 = r0 instanceof android.view.ContextThemeWrapper
                            if (r0 == 0) goto L44
                            android.content.Context r1 = r7.getContext()
                            java.lang.String r0 = "null cannot be cast to non-null type android.view.ContextThemeWrapper"
                            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                            android.content.ContextWrapper r1 = (android.content.ContextWrapper) r1
                            android.content.Context r2 = r1.getBaseContext()
                        L44:
                            com.ss.android.ugc.aweme.feed.service.IFeedComponentService r1 = X.C1349370l6q.LIZIZ()
                            r0 = 46
                            r1.LJII(r0, r2, r4)
                            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.b
                            if (r0 == 0) goto Lbf
                            boolean r0 = r0.isAd()
                            if (r0 != r3) goto Lbf
                            java.lang.String r1 = r6.c
                            java.lang.String r0 = "search_result"
                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                            if (r0 != 0) goto L6b
                            java.lang.String r1 = r6.c
                            java.lang.String r0 = "general_search"
                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                            if (r0 == 0) goto Lbf
                        L6b:
                            com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager r0 = r6.a
                            com.ss.android.ugc.aweme.sharer.ui.SharePackage r0 = r0.n
                            if (r0 == 0) goto Lc2
                            android.os.Bundle r4 = r0.getExtras()
                            if (r4 == 0) goto L7f
                            java.lang.String r0 = "tag"
                            java.lang.String r3 = r4.getString(r0)
                            if (r3 != 0) goto L81
                        L7f:
                            java.lang.String r3 = "draw_ad"
                        L81:
                            com.ss.android.ugc.aweme.commercialize.log.IAdLogService r2 = com.ss.android.ugc.aweme.commercialize.log.AdLogService.LJI()
                            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.b
                            if (r0 == 0) goto Lc0
                            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r1 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
                        L8d:
                            java.lang.String r0 = "otherclick"
                            X.12Zc r2 = r2.LJ(r3, r1, r0, r5)
                            java.lang.String r1 = "refer"
                            java.lang.String r0 = "ad_show_reason_longpress"
                            r2.LIZLLL(r0, r1)
                            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.b
                            if (r0 == 0) goto La8
                            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getAuthor()
                            if (r0 == 0) goto La8
                            java.lang.String r5 = r0.getUid()
                        La8:
                            java.lang.String r0 = "author_id"
                            r2.LIZJ(r5, r0)
                            java.lang.String r1 = "column_type"
                            if (r4 == 0) goto Lb7
                            java.lang.String r0 = r4.getString(r1)
                            if (r0 != 0) goto Lb9
                        Lb7:
                            java.lang.String r0 = "single"
                        Lb9:
                            r2.LIZJ(r0, r1)
                            r2.LJIIIZ()
                        Lbf:
                            return
                        Lc0:
                            r1 = r5
                            goto L8d
                        Lc2:
                            r4 = r5
                            goto L7f
                        Lc4:
                            r4 = r5
                            goto L1b
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1090450eNE.LIZ(android.view.View):void");
                    }
                };
            }
            return new C1092520eQZ(c1092440eQR, (OptionAction) callScope.getCallResult().value);
        }
        return null;
    }

    public final boolean LJJJLZIJ() {
        Aweme aweme;
        Aweme aweme2 = this.b;
        if (aweme2 != null && aweme2.getAuthor() != null && ((aweme = this.b) == null || !aweme.isAd())) {
            C19512111Fk.LIZIZ.getBlockService().LIZJ();
            if (TextUtils.equals(this.c, "homepage_familiar") && C10W6.LJIIL(this.b)) {
                return true;
            }
            Aweme aweme3 = this.b;
            User author = null;
            if (aweme3 != null && aweme3.getAuthor() != null) {
                Aweme aweme4 = this.b;
                if (aweme4 != null) {
                    author = aweme4.getAuthor();
                }
                if (C10W6.LJIIJ(author) && TextUtils.equals(this.c, "homepage_hot")) {
                    return true;
                }
            }
            if (C21629519e6.LJIJI(this.b)) {
                MomentService.INSTANCE.LJJJI().LIZLLL();
                return !C21629519e6.LJJJJLL(this.b);
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1092510eQY LJFF() {
        /*
            r8 = this;
            boolean r0 = com.ss.android.ugc.aweme.feed.experiment.FollowUpPlaybackSequenceSwitchExperiment.LIZ()
            r6 = 0
            if (r0 == 0) goto L16
            java.lang.String r1 = r8.c
            java.lang.String r0 = r8.i
            boolean r0 = com.ss.android.ugc.aweme.feed.experiment.FollowUpPlaybackSequenceSwitchExperiment.LIZJ(r1, r0)
            if (r0 == 0) goto L16
        L11:
            r0 = 1
        L12:
            r7 = 0
            if (r0 != 0) goto L59
            return r7
        L16:
            java.lang.String r1 = r8.c
            java.lang.String r0 = "homepage_mediumvideo"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L25
            boolean r0 = X.C1092630eQk.LIZ
            if (r0 == 0) goto L25
            goto L11
        L25:
            X.0M0g r2 = X.AbstractC21647719h2.w
            android.content.Context r1 = r8.f
            java.lang.String r0 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            r2.getClass()
            X.19h2 r0 = X.C565630M0g.LIZ(r1)
            java.lang.String r1 = r0.Tl1()
            java.lang.String r0 = "homepage_hot"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L57
            com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.experiment.AutoPlayExperiment r0 = com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.experiment.AutoPlayExperiment.LIZ
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.experiment.AutoPlayExperiment.LIZJ()
            if (r0 != 0) goto L57
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.b
            boolean r0 = X.C13E4.LIZJ(r0, r1)
            if (r0 != 0) goto L57
            goto L11
        L57:
            r0 = 0
            goto L12
        L59:
            android.content.Context r0 = r8.f
            com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.AutoPlayViewModel r0 = X.C1093450eS4.LIZ(r0)
            if (r0 == 0) goto L69
            boolean r0 = r0.Zk1()
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r0)
        L69:
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r5)
            if (r0 == 0) goto L9d
            r4 = 2131235493(0x7f0812a5, float:1.8087182E38)
        L74:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r5)
            if (r0 == 0) goto L9b
            r3 = 2131103802(0x7f06103a, float:1.782008E38)
        L7d:
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r8.b
            java.lang.String r1 = "long_press"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r5)
            X.C1093160eRb.LIZJ(r2, r1, r0)
            X.0eQY r2 = new X.0eQY
            X.0eQ5 r1 = new X.0eQ5
            r0 = 2131827136(0x7f1119c0, float:1.9287176E38)
            r1.<init>(r4, r0, r6, r3)
            X.0eRZ r0 = new X.0eRZ
            r0.<init>(r8)
            r2.<init>(r1, r0)
            return r2
        L9b:
            r3 = -1
            goto L7d
        L9d:
            r4 = 2131235494(0x7f0812a6, float:1.8087184E38)
            goto L74
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager.LJFF():X.0eQY");
    }

    public final C1092510eQY LJIILJJIL() {
        String str;
        if (!LJJJJZ(this.b)) {
            return null;
        }
        if (TextUtils.equals(this.c, "chat")) {
            str = "chat_video";
        } else {
            str = this.c;
        }
        FlsExpService flsExpServiceLJIIJ = FlsExpServiceImpl.LJIIJ();
        if (flsExpServiceLJIIJ == null || !flsExpServiceLJIIJ.LJI(this.b) || C14BS.LIZIZ.LJII().LLLIILIL(AppMonitor.INSTANCE.getCurrentActivity())) {
            return null;
        }
        String curUserId = AccountService.LIZLLL().userService().getCurUserId();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("function_type", "co_play_watch");
        eventMapBuilderNewBuilder.appendParam("anchor_id", curUserId);
        eventMapBuilderNewBuilder.appendParam("event_page", "trans_layer");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_co_play_icon_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager", "com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager", "createFeedLiveShareItem", "()Lcom/ss/android/ugc/aweme/feed/ui/masklayer2/NormalItem;", "0");
        int i = 0;
        return new C1092510eQY(new C1092220eQ5(LJJJJLI(ActionType.FEED_LIVE_SHARE), R.string.__res_0x7f111adf, i, 12, i), new C1093290eRo(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1092490eQW LJIJJLI() {
        /*
            r9 = this;
            java.lang.Class<com.bytedance.android.livesdkapi.ILiveLongPressPanelService> r0 = com.bytedance.android.livesdkapi.ILiveLongPressPanelService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdkapi.ILiveLongPressPanelService r0 = (com.bytedance.android.livesdkapi.ILiveLongPressPanelService) r0
            if (r0 == 0) goto L31
            boolean r1 = r0.isNewLiveLongPressPanelEnable()
            r0 = 1
            if (r1 != r0) goto L31
        L11:
            r3 = 0
            if (r0 == 0) goto L33
            java.util.List r2 = r9.LJJJJL()
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = "ROOT"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "FOLLOW"
            java.lang.String r1 = r0.toLowerCase(r1)
            java.lang.String r0 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = r2.contains(r1)
            if (r0 != 0) goto L33
            return r3
        L31:
            r0 = 0
            goto L11
        L33:
            java.util.List<java.lang.String> r1 = r9.p
            if (r1 == 0) goto L40
            java.lang.String r0 = "follow"
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L40
            return r3
        L40:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r9.b
            boolean r0 = X.C10W6.LJIIL(r0)
            if (r0 == 0) goto L67
            com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager$ActionType r0 = com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager.ActionType.UNFOLLOW
            int r4 = r9.LJJJJLI(r0)
            X.0eQW r2 = new X.0eQW
            X.0eQ5 r3 = new X.0eQ5
            r5 = 2131867087(0x7f11b5cf, float:1.9368206E38)
            r6 = 0
            r7 = 12
            r8 = r6
            r3.<init>(r4, r5, r6, r7, r8)
            X.0a27 r1 = new X.0a27
            r1.<init>(r9)
            com.bytedance.android.live.base.model.longpresspanel.ItemIdentity r0 = com.bytedance.android.live.base.model.longpresspanel.ItemIdentity.UNFOLLOW
            r2.<init>(r3, r1, r0)
            return r2
        L67:
            com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager$ActionType r0 = com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager.ActionType.FOLLOW
            int r4 = r9.LJJJJLI(r0)
            X.0eQW r2 = new X.0eQW
            X.0eQ5 r3 = new X.0eQ5
            r5 = 2131833167(0x7f11314f, float:1.9299408E38)
            r6 = 0
            r7 = 12
            r8 = r6
            r3.<init>(r4, r5, r6, r7, r8)
            X.0a23 r1 = new X.0a23
            r1.<init>(r9)
            com.bytedance.android.live.base.model.longpresspanel.ItemIdentity r0 = com.bytedance.android.live.base.model.longpresspanel.ItemIdentity.FOLLOW
            r2.<init>(r3, r1, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager.LJIJJLI():X.0eQW");
    }

    public final List<AbstractC1083370eBo> LJJI() throws Resources.NotFoundException {
        String str;
        ArrayList arrayList = new ArrayList();
        ALambdaS1008S0100000_22 aLambdaS1008S0100000_22 = new ALambdaS1008S0100000_22(this, 4);
        C1092490eQW c1092490eQWLJIL = LJIL(true);
        if (c1092490eQWLJIL != null) {
            arrayList.add(c1092490eQWLJIL);
        }
        C1092470eQU c1092470eQULJJIIJZLJL = LJJIIJZLJL(true);
        if (c1092470eQULJJIIJZLJL != null) {
            arrayList.add(c1092470eQULJJIIJZLJL);
        }
        arrayList.addAll(LJJJI(true, true));
        C1092490eQW c1092490eQWLJJ = LJJ(aLambdaS1008S0100000_22, true);
        if (c1092490eQWLJJ != null) {
            arrayList.add(c1092490eQWLJJ);
        }
        C1092560eQd c1092560eQdLJJIJ = LJJIJ(true);
        if (c1092560eQdLJJIJ != null) {
            arrayList.add(c1092560eQdLJJIJ);
        }
        C1092490eQW c1092490eQWLJIJJLI = LJIJJLI();
        if (c1092490eQWLJIJJLI != null) {
            arrayList.add(c1092490eQWLJIJJLI);
        }
        if (LJJJJZ(this.b)) {
            List<String> listLJJJJL = LJJJJL();
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = "FEED_LIVE_SHARE".toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (listLJJJJL.contains(lowerCase)) {
                if (TextUtils.equals(this.c, "chat")) {
                    str = "chat_video";
                } else {
                    str = this.c;
                }
                FlsExpService flsExpServiceLJIIJ = FlsExpServiceImpl.LJIIJ();
                if (flsExpServiceLJIIJ != null && flsExpServiceLJIIJ.LJI(this.b) && !C14BS.LIZIZ.LJII().LLLIILIL(AppMonitor.INSTANCE.getCurrentActivity())) {
                    String curUserId = AccountService.LIZLLL().userService().getCurUserId();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", str);
                    eventMapBuilderNewBuilder.appendParam("function_type", "co_play_watch");
                    eventMapBuilderNewBuilder.appendParam("anchor_id", curUserId);
                    eventMapBuilderNewBuilder.appendParam("event_page", "trans_layer");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_co_play_icon_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager", "com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager", "createLiveFeedShareItem", "(Z)Lcom/ss/android/ugc/aweme/feed/ui/masklayer2/NormalItem;", "0");
                    int i = 0;
                    arrayList.add(new C1092490eQW(new C1092220eQ5(LJJJJLI(ActionType.FEED_LIVE_SHARE), R.string.__res_0x7f111adf, i, 12, i), new C1093290eRo(this), ItemIdentity.FEED_LIVE_SHARE));
                }
            }
        }
        C1092490eQW c1092490eQWLJIJJ = LJIJJ();
        if (c1092490eQWLJIJJ != null) {
            arrayList.add(c1092490eQWLJIJJ);
        }
        return arrayList;
    }

    public final C1092520eQZ LJJIII() {
        User author;
        boolean z;
        Object next;
        OptionAction optionActionLIZ;
        User author2;
        if (!LJJJLZIJ() || this.f == null) {
            return null;
        }
        AnonymousClass1164 anonymousClass1164 = AnonymousClass1164.LIZIZ;
        InterfaceC19301810Wn interfaceC19301810WnLJIJI = anonymousClass1164.LJIJI();
        Aweme aweme = this.b;
        if (aweme != null) {
            author = aweme.getAuthor();
        } else {
            author = null;
        }
        String strLJFF = interfaceC19301810WnLJIJI.LJFF(author);
        int iLJJJJLI = LJJJJLI(ActionType.NOT_SEE_HIM);
        Aweme aweme2 = this.b;
        Intrinsics.checkNotNull(aweme2);
        User author3 = aweme2.getAuthor();
        if (author3 != null && author3.userNotSee == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            InterfaceC19301810Wn interfaceC19301810WnLJIJI2 = anonymousClass1164.LJIJI();
            Aweme aweme3 = this.b;
            if (aweme3 != null) {
                author2 = aweme3.getAuthor();
            } else {
                author2 = null;
            }
            strLJFF = interfaceC19301810WnLJIJI2.LJIILL(author2);
            iLJJJJLI = LJJJJLI(ActionType.CANCEL_NOT_SEE_HIM);
            PrivacyPermissionService.LIZIZ.LJIJ(1, "长按面板", "添加按钮：不看Ta");
        } else {
            PrivacyPermissionService.LIZIZ.LJIJ(0, "长按面板", "添加按钮：不看Ta");
        }
        C1083870eCc c1083870eCc = new C1083870eCc();
        c1083870eCc.LIZ = this;
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_feed_ui_masklayer2_OptionActionExtension = MonsterSingleTon.com_ss_android_ugc_aweme_feed_ui_masklayer2_OptionActionExtension(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_feed_ui_masklayer2_OptionActionExtension, "getServices(...)");
        Iterator it = setCom_ss_android_ugc_aweme_feed_ui_masklayer2_OptionActionExtension.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((OptionActionExtension) next).actionType() == 103) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        OptionActionExtension optionActionExtension = (OptionActionExtension) next;
        if (optionActionExtension == null || (optionActionLIZ = optionActionExtension.LIZ(c1083870eCc)) == null) {
            return null;
        }
        return new C1092520eQZ(new C1092440eQR(iLJJJJLI, strLJFF), optionActionLIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0201  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1092510eQY LJJIFFI() {
        /*
            Method dump skipped, instructions count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager.LJJIFFI():X.0eQY");
    }

    public final C1092510eQY LJJIJL(final String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (C1090650eNY.LIZ && C10W6.LJIIL(this.b) && !C1115400f1T.LIZIZ()) {
            int i = 0;
            return new C1092510eQY(new C1092220eQ5(LJJJJLI(ActionType.UPDATE_REMINDER), R.string.__res_0x7f111b5f, i, 12, i), new OptionAction(this, enterMethod) { // from class: X.0eNa
                public final ActionsManager h;
                public final String i;

                @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
                public final void LIZ(View v) {
                    Aweme aweme;
                    User author;
                    Intrinsics.checkNotNullParameter(v, "v");
                    ActionsManager actionsManager = this.h;
                    if ((actionsManager.f instanceof FragmentActivity) && (aweme = actionsManager.b) != null && (author = aweme.getAuthor()) != null) {
                        IFollowRelationService iFollowRelationService = C985103mQ.LIZ;
                        FragmentManager supportFragmentManager = ((FragmentActivity) this.h.f).getSupportFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                        iFollowRelationService.LJIIJJI(supportFragmentManager, author, this.h.c, this.i, 0);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this);
                    Intrinsics.checkNotNullParameter(this, "am");
                    Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                    this.h = this;
                    this.i = enterMethod;
                }
            });
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x000f  */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.15rE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1092500eQX LJJIL(final java.lang.ref.WeakReference<com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient> r5) {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.b
            if (r0 == 0) goto Lf
            boolean r1 = r0.isLive()
            r0 = 1
            if (r1 != r0) goto Lf
        Lb:
            r3 = 0
            if (r0 != 0) goto L11
            return r3
        Lf:
            r0 = 0
            goto Lb
        L11:
            com.bytedance.android.livesdkapi.service.ILiveService r2 = com.bytedance.android.livesdkapi.TTLiveService.getLiveService()
            if (r2 == 0) goto L38
            X.06tl r1 = new X.06tl
            r1.<init>()
            java.lang.String r0 = "live_long_press_item_config"
            java.lang.Object r0 = r2.getLiveSettingValue(r0, r1)
            X.06tl r0 = (X.C1795006tl) r0
            if (r0 == 0) goto L38
            boolean r0 = r0.LJ()
            if (r0 == 0) goto L38
            X.0eQX r3 = new X.0eQX
            X.15rE r1 = new X.15rE
            r1.<init>(r4, r5)
            com.bytedance.android.live.base.model.longpresspanel.ItemIdentity r0 = com.bytedance.android.live.base.model.longpresspanel.ItemIdentity.SHARE_LIVE_TO_DAILY
            r3.<init>(r1, r0)
        L38:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager.LJJIL(java.lang.ref.WeakReference):X.0eQX");
    }

    public final void LJJJLL(String str) {
        Object objCreateFailure;
        try {
            this.n.getExtras().putString("from_group_id", str);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ui.mas1.ActionsManager", "setFromGroupId", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
    }

    public final List<C1092510eQY> LJIILL(String str) {
        List<C1090570eNQ> arrayList;
        int i = C1022300cbJ.LIZ;
        C2397141Ilx c2397141Ilx = C2397141Ilx.LIZIZ;
        C960100ayz c960100ayzLJIIJJI = c2397141Ilx.LJIIJJI(str);
        if (c960100ayzLJIIJJI != null && c960100ayzLJIIJJI.LIZ) {
            arrayList = c2397141Ilx.LJJJJJ();
        } else if (C1022300cbJ.LIZ(str)) {
            arrayList = c2397141Ilx.LJJJLIIL();
        } else {
            arrayList = new ArrayList<>();
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        for (C1090570eNQ c1090570eNQ : arrayList) {
            int i2 = 0;
            arrayList2.add(new C1092510eQY(new C1092220eQ5(c1090570eNQ.LIZ, c1090570eNQ.LIZIZ, i2, 12, i2), new C1090560eNP(this, c1090570eNQ)));
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
    }

    public final C1092470eQU LJJIIJZLJL(boolean z) throws Resources.NotFoundException {
        C07FN c07fn;
        ILive live;
        if (z) {
            List<String> listLJJJJL = LJJJJL();
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = "OPT_RECOMMEND".toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!listLJJJJL.contains(lowerCase)) {
                return null;
            }
        }
        Context context = this.f;
        if (context == null) {
            return null;
        }
        int iLJJJJLI = LJJJJLI(ActionType.LIVE_OPT_RECOMMEND);
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL == null || (live = iLiveOuterServiceLLLLLLIL.getLive()) == null || (c07fn = (C07FN) live.getLiveSettingValue("live_long_press_dislike", new C07FN())) == null) {
            c07fn = new C07FN();
        }
        String strLIZLLL = c07fn.LIZLLL();
        if (strLIZLLL == null) {
            strLIZLLL = context.getResources().getString(R.string.__res_0x7f111b5c);
            Intrinsics.checkNotNullExpressionValue(strLIZLLL, "getString(...)");
        }
        return new C1092470eQU(new C1092440eQR(iLJJJJLI, strLIZLLL), new C926260a6P(this), ItemIdentity.OPT_RECOMMEND);
    }

    public final boolean LJJJJZ(Aweme aweme) {
        IRoom liveRoom;
        Room room;
        if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null && (room = AwemeUtilsKt.toRoom(liveRoom)) != null) {
            if ((room.paidLiveData != null && r0.paidType == 1) || room.isPaidSubscribeRoom() || room.isOfficialChannelRoom || room.getLiveRoomMode() == 5) {
                return false;
            }
            com.bytedance.android.live.base.model.user.User owner = room.getOwner();
            if (owner != null && owner.getSecret() == 1) {
                return false;
            }
            return true;
        }
        FlsExpService flsExpServiceLJIIJ = FlsExpServiceImpl.LJIIJ();
        if (flsExpServiceLJIIJ == null) {
            return false;
        }
        return flsExpServiceLJIIJ.LJ();
    }

    public final void LJJJZ(List<AbstractC1083370eBo> list) {
        C1092510eQY c1092510eQYLJIIL = LJIIL();
        Aweme aweme = this.b;
        if (aweme == null) {
            LIZ(list, c1092510eQYLJIIL);
            return;
        }
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        if (iIMServiceCreateIIMServicebyMonsterPlugin == null) {
            LIZ(list, c1092510eQYLJIIL);
        } else {
            if (!iIMServiceCreateIIMServicebyMonsterPlugin.getEmojiService().LJIIJ(aweme)) {
                LIZ(list, c1092510eQYLJIIL);
                return;
            }
            int i = 0;
            LIZ(list, new C1092510eQY(new C1092220eQ5(LJJJJLI(ActionType.COLLECT_TO_EMOJI), R.string.__res_0x7f111a18, i, 12, i), new OptionAction(this) { // from class: X.0e7y
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this);
                    Intrinsics.checkNotNullParameter(this, "actionsManager");
                }

                @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
                public final void LIZ(View v) {
                    Context context;
                    Aweme aweme2;
                    Intrinsics.checkNotNullParameter(v, "v");
                    IIMService iIMServiceCreateIIMServicebyMonsterPlugin2 = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
                    if (iIMServiceCreateIIMServicebyMonsterPlugin2 != null && (context = this.a.f) != null && (aweme2 = this.b) != null) {
                        iIMServiceCreateIIMServicebyMonsterPlugin2.getEmojiService().LJIIIIZZ(context, aweme2, this.c, "long_press");
                    }
                }
            }));
            LIZ(list, c1092510eQYLJIIL);
        }
    }

    public static C1092510eQY LJJIZ(final ActionsManager actionsManager) {
        User author;
        User author2;
        Aweme aweme;
        User author3;
        if (!C1115400f1T.LIZIZ() || !C10W6.LJIIL(actionsManager.b)) {
            return null;
        }
        Aweme aweme2 = actionsManager.b;
        if (aweme2 != null && (author2 = aweme2.getAuthor()) != null && author2.newFriendType == 1 && ((aweme = actionsManager.b) == null || (author3 = aweme.getAuthor()) == null || author3.specialFollowStatus != 1)) {
            return null;
        }
        InterfaceC19380410lD interfaceC19380410lDLIZ = C1DCZ.LIZIZ.LIZ();
        Aweme aweme3 = actionsManager.b;
        if (aweme3 != null) {
            author = aweme3.getAuthor();
        } else {
            author = null;
        }
        if (interfaceC19380410lDLIZ.LJI(author, "special_follow")) {
            return null;
        }
        if (!TextUtils.equals(actionsManager.c, "homepage_follow") && !TextUtils.equals(actionsManager.c, "homepage_hot") && !TextUtils.equals(actionsManager.c, "others_homepage") && !TextUtils.equals(actionsManager.c, "follow_recent_update")) {
            return null;
        }
        int i = 0;
        final String str = "trans_layer";
        return new C1092510eQY(new C1092220eQ5(actionsManager.LJJJJLI(ActionType.UPDATE_REMINDER), R.string.__res_0x7f111b5f, i, 12, i), new OptionAction(actionsManager, str) { // from class: X.0eDi
            public final ActionsManager h;
            public final String i;

            @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
            public final void LIZ(View v) {
                Map<String, String> mapMapOf;
                User author4;
                FragmentActivity fragmentActivity;
                Intrinsics.checkNotNullParameter(v, "v");
                FragmentManager supportFragmentManager = null;
                if (Intrinsics.areEqual(this.h.c, "homepage_follow") && Intrinsics.areEqual(this.h.h, "follow_new_feed")) {
                    mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_follow_outer", ProfileManager.VERSION));
                } else {
                    mapMapOf = null;
                }
                Aweme aweme4 = this.h.b;
                if (aweme4 != null && (author4 = aweme4.getAuthor()) != null) {
                    C19456510xU c19456510xU = C19456510xU.LIZIZ;
                    String uid = author4.getUid();
                    if (uid == null) {
                        uid = "";
                    }
                    String secUid = author4.getSecUid();
                    int i2 = 1;
                    if (author4.specialFollowStatus == 1) {
                        i2 = 0;
                    }
                    ActionsManager actionsManager2 = this.h;
                    String str2 = actionsManager2.c;
                    String str3 = this.i;
                    Context context = actionsManager2.f;
                    if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                        supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                    }
                    c19456510xU.LIZJ(uid, secUid, i2, str2, str3, mapMapOf, supportFragmentManager, null, -1, null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(actionsManager);
                Intrinsics.checkNotNullParameter(actionsManager, "am");
                Intrinsics.checkNotNullParameter(str, "enterMethod");
                this.h = actionsManager;
                this.i = str;
            }
        });
    }

    public final C1092490eQW LJIL(boolean z) {
        boolean zAreEqual;
        Boolean boolValueOf;
        long pushStatus;
        int notificationIconResId;
        com.bytedance.android.live.base.model.user.User owner;
        FollowInfo followInfo;
        com.bytedance.android.live.base.model.user.User owner2;
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null) {
            zAreEqual = Intrinsics.areEqual(iLiveOuterServiceLLLLLLIL.LLIIL(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (!zAreEqual) {
            return null;
        }
        if (z) {
            List<String> listLJJJJL = LJJJJL();
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = "LIVE_NOTIFICATION".toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!listLJJJJL.contains(lowerCase)) {
                return null;
            }
        }
        List<String> list = this.p;
        if (list != null && !list.contains("follow")) {
            return null;
        }
        Room room = this.o;
        if (room != null && (owner2 = room.getOwner()) != null) {
            boolValueOf = Boolean.valueOf(owner2.isFollowing());
        } else {
            boolValueOf = null;
        }
        if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            return null;
        }
        Room room2 = this.o;
        if (room2 != null && (owner = room2.getOwner()) != null && (followInfo = owner.getFollowInfo()) != null) {
            pushStatus = followInfo.getPushStatus();
        } else {
            pushStatus = 2;
        }
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        ILiveService iLiveService = (ILiveService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ILiveService.class));
        if (iLiveService != null) {
            notificationIconResId = iLiveService.getNotificationIconResId(pushStatus);
        } else {
            notificationIconResId = R.drawable.__res_0x7f081512;
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("enter_from_merge", this.c);
        map.put("enter_method", "live_cell");
        map.put("action_type", "click");
        ServiceManager serviceManager2 = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager2, "get(...)");
        ILiveService iLiveService2 = (ILiveService) ServiceManagerExt.getOrNull(serviceManager2, Reflection.getOrCreateKotlinClass(ILiveService.class));
        if (iLiveService2 != null) {
            iLiveService2.setLiveNotificationLogParams(map);
        }
        int i = 0;
        return new C1092490eQW(new C1092220eQ5(notificationIconResId, R.string.__res_0x7f116247, i, 12, i), new LiveNotifyAction(this, pushStatus, z), ItemIdentity.LIVE_NOTIFICATION);
    }

    public final C1092530eQa LJJII(LongPressNotInterestingReason reason) {
        OptionAction c1084530eDg;
        Aweme aweme;
        User author;
        String nickname;
        User author2;
        String uid;
        Aweme aweme2;
        Music music;
        Music music2;
        String musicName;
        String str;
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (reason != LongPressNotInterestingReason.DISLIKE_NO_REASON_IN_MENU && reason != LongPressNotInterestingReason.DISLIKE_DISLIKE_IN_PLACE) {
            if (reason != LongPressNotInterestingReason.DISLIKE_AUTHOR_IN_MENU && reason != LongPressNotInterestingReason.DISLIKE_AUTHOR_IN_PLACE) {
                if (reason != LongPressNotInterestingReason.DISLIKE_MUSIC_IN_MENU && reason != LongPressNotInterestingReason.DISLIKE_MUSIC_IN_PLACE) {
                    if (reason != LongPressNotInterestingReason.DISLIKE_TAG_IN_MENU && reason != LongPressNotInterestingReason.DISLIKE_TAG_IN_PLACE) {
                        c1084530eDg = new C1084530eDg(this, false);
                    } else {
                        C1093350eRu c1093350eRu = C1093350eRu.LIZ;
                        Aweme aweme3 = this.b;
                        c1093350eRu.getClass();
                        VideoTagStruct videoTagStructLIZJ = C1093350eRu.LIZJ(aweme3);
                        if (videoTagStructLIZJ != null && (str = videoTagStructLIZJ.tagName) != null && (!StringsKt__StringsKt.isBlank(str))) {
                            c1084530eDg = new NotInterestingCommonFeedReasonAction(this, reason);
                        } else {
                            c1084530eDg = new C1084530eDg(this, false);
                        }
                    }
                } else {
                    Aweme aweme4 = this.b;
                    if ((aweme4 != null && (music2 = aweme4.getMusic()) != null && (musicName = music2.getMusicName()) != null && StringsKt__StringsKt.isBlank(musicName)) || (aweme2 = this.b) == null || (music = aweme2.getMusic()) == null || Long.valueOf(music.getId()) == null) {
                        c1084530eDg = new C1084530eDg(this, false);
                    } else {
                        c1084530eDg = new NotInterestingCommonFeedReasonAction(this, reason);
                    }
                }
            } else {
                Aweme aweme5 = this.b;
                if ((aweme5 != null && (author2 = aweme5.getAuthor()) != null && (uid = author2.getUid()) != null && StringsKt__StringsKt.isBlank(uid)) || ((aweme = this.b) != null && (author = aweme.getAuthor()) != null && (nickname = author.getNickname()) != null && StringsKt__StringsKt.isBlank(nickname))) {
                    c1084530eDg = new C1084530eDg(this, false);
                } else {
                    c1084530eDg = new NotInterestingCommonFeedReasonAction(this, reason);
                }
            }
        } else {
            c1084530eDg = new C1084530eDg(this, false);
        }
        return new C1092530eQa(reason, c1084530eDg);
    }

    public final C1092560eQd LJJIJ(boolean z) {
        Object next;
        RecommendToFriendsAction recommendToFriendsActionLIZ;
        if (!C2253641D2p.LIZIZ.LJJL(this.b)) {
            return null;
        }
        if (z) {
            List<String> listLJJJJL = LJJJJL();
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = "RECOMMEND_TO_FRIENDS".toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!listLJJJJL.contains(lowerCase)) {
                return null;
            }
        }
        if (!AccountProxyService.userService().isLogin() || C14BS.LIZIZ.LJII().LLLIILIL(AppMonitor.INSTANCE.getCurrentActivity())) {
            return null;
        }
        Set services = ServiceManager.get().getServices(LPPActionOldExtension.class);
        Intrinsics.checkNotNullExpressionValue(services, "getServices(...)");
        Iterator it = services.iterator();
        if (it.hasNext()) {
            next = it.next();
            ((LPPActionOldExtension) next).type();
        } else {
            next = null;
        }
        LPPActionOldExtension lPPActionOldExtension = (LPPActionOldExtension) next;
        if (lPPActionOldExtension == null || (recommendToFriendsActionLIZ = lPPActionOldExtension.LIZ(this)) == null) {
            return null;
        }
        return new C1092560eQd(recommendToFriendsActionLIZ, ItemIdentity.RECOMMEND_TO_FRIENDS);
    }

    public final void LJJJLIIL(Function1<? super Long, Unit> execute) {
        Room roomLIZ;
        String idStr;
        String secUid;
        Long lValueOf;
        Single<Long> singleQueryLivePushStatus;
        com.bytedance.android.live.base.model.user.User owner;
        com.bytedance.android.live.base.model.user.User owner2;
        String idStr2;
        com.bytedance.android.live.base.model.user.User owner3;
        com.bytedance.android.live.base.model.user.User owner4;
        Intrinsics.checkNotNullParameter(execute, "execute");
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        ILiveService iLiveService = (ILiveService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ILiveService.class));
        Aweme aweme = this.b;
        String secUid2 = null;
        if (aweme != null) {
            roomLIZ = com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.LIZ(aweme);
        } else {
            roomLIZ = null;
        }
        HashMap<String, String> map = new HashMap<>();
        String str = "";
        if (roomLIZ == null || (owner4 = roomLIZ.getOwner()) == null || (idStr = owner4.getIdStr()) == null) {
            idStr = "";
        }
        map.put("target_uid", idStr);
        if (roomLIZ != null && (owner3 = roomLIZ.getOwner()) != null) {
            secUid = owner3.getSecUid();
        } else {
            secUid = null;
        }
        map.put("sec_target_uid", String.valueOf(secUid));
        map.put("packed_level", "2");
        map.put("request_from", "live_push_settings");
        if (roomLIZ != null) {
            lValueOf = Long.valueOf(roomLIZ.getId());
        } else {
            lValueOf = null;
        }
        map.put("current_room_id", String.valueOf(lValueOf));
        if (roomLIZ != null && (owner2 = roomLIZ.getOwner()) != null && (idStr2 = owner2.getIdStr()) != null) {
            str = idStr2;
        }
        map.put("anchor_id", str);
        if (roomLIZ != null && (owner = roomLIZ.getOwner()) != null) {
            secUid2 = owner.getSecUid();
        }
        map.put("sec_anchor_id", String.valueOf(secUid2));
        ServiceManager serviceManager2 = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager2, "get(...)");
        ILiveService iLiveService2 = (ILiveService) ServiceManagerExt.getOrNull(serviceManager2, Reflection.getOrCreateKotlinClass(ILiveService.class));
        if (iLiveService2 != null && (singleQueryLivePushStatus = iLiveService2.queryLivePushStatus(map)) != null) {
            singleQueryLivePushStatus.subscribe(new AConsumerS111S0100000_24(new ALambdaS229S0300000_6((Function1) execute, (Function1<? super Long, Unit>) iLiveService, (ILiveService) roomLIZ, (Room) 18), 43), new AConsumerS111S0100000_24(new ALambdaS100S0400000_22(this, (ActionsManager) execute, (Function1<? super Long, Unit>) iLiveService, (ILiveService) roomLIZ, (Room) 14), 43));
        }
    }

    public final int LJJJJLI(ActionType actionType) {
        switch (C1092280eQB.LIZ[actionType.ordinal()]) {
            case 1:
                Aweme aweme = this.b;
                if (aweme != null && aweme.isCollected()) {
                    return R.drawable.__res_0x7f0833b3;
                }
                return R.drawable.__res_0x7f0833b4;
            case 2:
            case 5:
                return R.drawable.__res_0x7f0833b2;
            case 3:
                return R.drawable.__res_0x7f081421;
            case 4:
                return R.drawable.__res_0x7f082f62;
            case 6:
                return R.drawable.__res_0x7f082914;
            case 7:
                return R.drawable.__res_0x7f081bf1;
            case 8:
                return R.drawable.__res_0x7f081470;
            case 9:
                return R.drawable.__res_0x7f081443;
            case 10:
                return R.drawable.__res_0x7f081401;
            case 11:
                return R.drawable.__res_0x7f0833bc;
            case 12:
                return R.drawable.__res_0x7f081482;
            case 13:
            case 14:
            case 16:
                return R.drawable.__res_0x7f0833bb;
            case 15:
                return R.drawable.__res_0x7f082913;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
            case 18:
                return R.drawable.__res_0x7f0833ba;
            case 19:
                return R.drawable.__res_0x7f08140e;
            case 20:
                return R.drawable.__res_0x7f0833b5;
            case 21:
                return R.drawable.__res_0x7f0833b0;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return R.drawable.__res_0x7f082915;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return R.drawable.__res_0x7f081511;
            case 24:
                return R.drawable.__res_0x7f081510;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return R.drawable.__res_0x7f08592a;
            case 26:
                return R.drawable.__res_0x7f081434;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return R.drawable.__res_0x7f081422;
            case 28:
                return R.drawable.__res_0x7f08145e;
            case 29:
                return R.drawable.__res_0x7f08148c;
            case 30:
                return R.drawable.__res_0x7f08148f;
            case 31:
                return R.drawable.__res_0x7f08141f;
            case 32:
                return R.drawable.__res_0x7f081467;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return R.drawable.__res_0x7f08142a;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                if (C19452010wl.LIZIZ.LIZLLL().LJFF()) {
                    return R.drawable.__res_0x7f081410;
                }
                return R.drawable.__res_0x7f081444;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return R.drawable.__res_0x7f081438;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return R.drawable.__res_0x7f081430;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return R.drawable.__res_0x7f082e3f;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return R.drawable.__res_0x7f082bbb;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static void LIZ(List list, AbstractC1083370eBo abstractC1083370eBo) {
        if (abstractC1083370eBo == null) {
            return;
        }
        ((ArrayList) list).add(abstractC1083370eBo);
    }

    public final C1092490eQW LJJ(final Function3 function3, boolean z) {
        if (z) {
            List<String> listLJJJJL = LJJJJL();
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = "REPORT".toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!listLJJJJL.contains(lowerCase)) {
                return null;
            }
        }
        List<String> list = this.p;
        if (list != null && !list.contains("report")) {
            return null;
        }
        int i = 0;
        return new C1092490eQW(new C1092220eQ5(LJJJJLI(ActionType.LIVE_REPORT), R.string.__res_0x7f1152a2, i, 12, i), new OptionAction() { // from class: X.0a24
            /* JADX WARN: Type inference failed for: r0v31, types: [T, kotlin.Unit] */
            @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
            public final void LIZ(View v) {
                String requestId;
                String requestId2;
                LogPbBean logPbBean;
                Room roomLIZ;
                Intrinsics.checkNotNullParameter(v, "v");
                if (!AccountProxyService.userService().isLogin()) {
                    AccountProxyService.showLogin(ViewUtils.getActivity(v), this.c, "live_cell");
                    return;
                }
                Room room = this.h.o;
                if (room != null) {
                    Function3<Room, String, String, Unit> function32 = function3;
                    String strLJJIII = CommonAdDataBaseUtils.LJJIII(this.b, this.c);
                    String str = this.c;
                    Aweme aweme = this.b;
                    if (aweme == null || (requestId = aweme.getRequestId()) == null) {
                        requestId = "";
                    }
                    function32.invoke(room, str, requestId);
                    Aweme aweme2 = this.b;
                    if (aweme2 != null && (roomLIZ = com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.LIZ(aweme2)) != null && roomLIZ.getLiveRoomMode() == 5) {
                        return;
                    }
                    C882420Ycn c882420Ycn = C1972707hK.LIZ;
                    Aweme aweme3 = this.b;
                    String requestId3 = null;
                    if (aweme3 != null) {
                        requestId2 = aweme3.getRequestId();
                    } else {
                        requestId2 = null;
                    }
                    String strLIZIZ = c882420Ycn.LIZIZ(requestId2);
                    Intrinsics.checkNotNull(strLIZIZ);
                    if (strLIZIZ.length() <= 0) {
                        Aweme aweme4 = this.b;
                        if (aweme4 != null) {
                            logPbBean = aweme4.logPb;
                        } else {
                            logPbBean = null;
                        }
                        strLIZIZ = c882420Ycn.LJ(logPbBean);
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from_merge", strLJJIII);
                    eventMapBuilderNewBuilder.appendParam("enter_method", "live_cell");
                    eventMapBuilderNewBuilder.appendParam("anchor_id", room.getOwnerUserIdString());
                    eventMapBuilderNewBuilder.appendParam("IESLiveEffectAdTrackExtraServiceKey", CommonAdDataBaseUtils.LJIL(this.b));
                    eventMapBuilderNewBuilder.appendParam("is_other_channel", CommonAdDataBaseUtils.LJJIIZ(this.b));
                    eventMapBuilderNewBuilder.appendParam("room_id", room.getId());
                    Aweme aweme5 = this.b;
                    if (aweme5 != null) {
                        requestId3 = aweme5.getRequestId();
                    }
                    eventMapBuilderNewBuilder.appendParam("request_id", requestId3);
                    eventMapBuilderNewBuilder.appendParam("action_type", "click");
                    eventMapBuilderNewBuilder.appendParam("event_page", "live");
                    eventMapBuilderNewBuilder.appendParam("log_pb", strLIZIZ);
                    eventMapBuilderNewBuilder.appendParam("layer_show_page", "live_view");
                    eventMapBuilderNewBuilder.appendParam("request_page", "keep_press_out");
                    eventMapBuilderNewBuilder.appendParam("report_type", "report_anchor");
                    eventMapBuilderNewBuilder.appendParam("to_user_id", room.getOwnerUserIdString());
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = Unit.INSTANCE;
                    }
                    callScope.getCallResult();
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_user_report", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager", "com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager$createLiveReportItem$1", "doClick", "(Landroid/view/View;)V", "0");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(this.h);
            }
        }, ItemIdentity.REPORT);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.AbstractC1083370eBo> LJJJI(boolean r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager.LJJJI(boolean, boolean):java.util.List");
    }

    public static void LIZIZ(List list, int i, C1092510eQY c1092510eQY) {
        if (c1092510eQY == null) {
            return;
        }
        if (i < 0) {
            ((ArrayList) list).add(0, c1092510eQY);
            return;
        }
        ArrayList arrayList = (ArrayList) list;
        if (i > arrayList.size()) {
            arrayList.add(c1092510eQY);
        } else {
            arrayList.add(i, c1092510eQY);
        }
    }

    public final AbstractC1083370eBo LJJJJJ(ItemIdentity itemIdentity, boolean z, C928660aAH c928660aAH, boolean z2) {
        C1092490eQW c1092490eQWLLLLLJLJLL = LiveOuterService.LLLLLLIL().LLLLLJLJLL(this, itemIdentity, z, c928660aAH, z2);
        Intrinsics.checkNotNull(c1092490eQWLLLLLJLJLL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.ui.masklayer2.Item");
        return c1092490eQWLLLLLJLJLL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x016c A[PHI: r6
      0x016c: PHI (r6v1 java.util.List<java.lang.String>) = 
      (r6v0 java.util.List<java.lang.String>)
      (r6v0 java.util.List<java.lang.String>)
      (r6v0 java.util.List<java.lang.String>)
      (r6v13 java.util.List<java.lang.String>)
      (r6v13 java.util.List<java.lang.String>)
      (r6v13 java.util.List<java.lang.String>)
     binds: [B:27:0x009c, B:108:0x025e, B:113:0x0279, B:67:0x0152, B:69:0x0158, B:71:0x016a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0244  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ActionsManager(X.InterfaceC945000aad r34, com.ss.android.ugc.aweme.feed.model.Aweme r35, java.lang.String r36, java.lang.String r37, java.lang.String r38, android.content.Context r39, java.lang.String r40, java.lang.String r41, java.lang.String r42, java.lang.String r43, kotlin.jvm.functions.Function1 r44, java.lang.String r45, int r46) {
        /*
            Method dump skipped, instructions count: 785
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager.<init>(X.0aad, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.String, java.lang.String, android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, java.lang.String, int):void");
    }
}

package kotlin.jvm.internal;

import X.AbstractC20284114Ii;
import X.C03B7;
import X.C03I7;
import X.C0G0D;
import X.C101M;
import X.C1027510cji;
import X.C1067440dm7;
import X.C10JK;
import X.C13HO;
import X.C13QJ;
import X.C13QO;
import X.C13QS;
import X.C13QU;
import X.C13ZS;
import X.C143W;
import X.C146D;
import X.C14IC;
import X.C14J1;
import X.C14K1;
import X.C14K2;
import X.C14LT;
import X.C14LU;
import X.C14MK;
import X.C1667170tNQ;
import X.C19919812q1;
import X.C19920012q3;
import X.C19RT;
import X.C20055213Sh;
import X.C20122613hd;
import X.C20132713jG;
import X.C20283914Ig;
import X.C20284014Ih;
import X.C20285214It;
import X.C20285714Iy;
import X.C20848616bR;
import X.C960310azK;
import X.InterfaceC1067450dm8;
import X.InterfaceC1095190eUs;
import X.InterfaceC19929012rV;
import X.InterfaceC20054213Rx;
import X.InterfaceC20106313f0;
import X.InterfaceC20267514By;
import X.InterfaceC20268814Cl;
import Y.AContinuationS685S0100000_40;
import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.Surface;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.widget.ecvideoplayer.ECVideoPlayer;
import com.bytedance.android.ug.UGClipboardUtils;
import com.bytedance.android.xrtc.api.proxy.IXrtcProxyService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.aweme.hangout.feed.api.CardRequestParam;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.PageReportPresenter;
import com.bytedance.ies.ugc.aweme.hangout.feed.config.FeedScene;
import com.bytedance.ies.ugc.aweme.hangout.utils.HangoutUtilsKt;
import com.bytedance.imc.resource.db.IMCResourceDataBaseHelper;
import com.bytedance.imc.resource.impl.repository.ResoureRequestKt$doResourceRequest$1$1;
import com.bytedance.imc.resource.model.AdjustType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.backflow.service.CommandServiceImpl;
import com.ss.android.ugc.aweme.backflow.service.ICommandService;
import com.ss.android.ugc.aweme.commercialize.pitaya.similar.SimilarAdFeedComponent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.GoldenHouse;
import com.ss.android.ugc.aweme.feed.cache.unconsumed.FirstUnreadCacheService;
import com.ss.android.ugc.aweme.feed.cache.unconsumed.UnConsumedFeedCacheService;
import com.ss.android.ugc.aweme.feed.cache.unconsumed.UnConsumedFeedListCacheService;
import com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.listener.InsertResult;
import com.ss.android.ugc.aweme.feed.mensa.core.MensaTransformEngine;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BitRate;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.QuestionnaireType;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.RestoreChooseFirstFeedVideoBitrateConfig;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.feed.quick.component.digg.DiggAction;
import com.ss.android.ugc.aweme.feed.quick.component.digg.GlobalDiggStateManager;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotDelayUtil;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.groot.log.QuestionnaireAILogger;
import com.ss.android.ugc.aweme.groot.model.QuestionCache;
import com.ss.android.ugc.aweme.groot.model.QuestionnaireInfo;
import com.ss.android.ugc.aweme.groot.questionnaire.interact.QuestionCacheComponent;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert.DynamicInsertComponent;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert.LocalInsertFailReason;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.pad_impl.performance.ability.impl.GoldenHouseBufferingAbility;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.publish.PublishProgressPresenter;
import com.ss.android.ugc.aweme.share.component.MAShareComponent;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishAweme;
import com.ss.android.ugc.aweme.tools.external.ma.MAPublishComponent;
import com.ss.android.ugc.aweme.tools.music.ability.uniplayer.player.UniMusicPlaySession;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.aweme.video.preload.DVideoPreloadManager;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.aweme.video.simplayer.tt.TTAsyncSimPlayer;
import com.ss.android.ugc.playerkit.cache.DebugWrapper;
import com.ss.android.ugc.playerkit.cache.ICacheManager;
import com.ss.android.ugc.playerkit.model.PrepareData;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.ugc.aweme.QuestionnaireStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class ALambdaS565S0200000_40 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS565S0200000_40(C20122613hd c20122613hd, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = c20122613hd;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS565S0200000_40(InterfaceC20267514By interfaceC20267514By, DiggAction diggAction, int i) {
        super(0);
        this.$t = i;
        this.l1 = interfaceC20267514By;
        this.l0 = diggAction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS565S0200000_40(C14K2 c14k2, IXrtcProxyService iXrtcProxyService, int i) {
        super(0);
        this.$t = i;
        this.l0 = c14k2;
        this.l1 = iXrtcProxyService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS565S0200000_40(C14LT c14lt, C14LU c14lu, int i) {
        super(0);
        this.$t = i;
        this.l0 = c14lt;
        this.l1 = c14lu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS565S0200000_40(C14LU c14lu, C14LT c14lt, int i) {
        super(0);
        this.$t = i;
        this.l0 = c14lu;
        this.l1 = c14lt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS565S0200000_40(SQLiteDatabase sQLiteDatabase, Collection collection, int i) {
        super(0);
        this.$t = i;
        this.l1 = sQLiteDatabase;
        this.l0 = collection;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS565S0200000_40(TextView textView, MensaContext mensaContext, int i) {
        super(0);
        this.$t = i;
        this.l0 = textView;
        this.l1 = mensaContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS565S0200000_40(LifecycleOwner lifecycleOwner, LifecycleOwner lifecycleOwner2, Observer<C10JK> observer) {
        super(0);
        this.$t = observer;
        this.l0 = lifecycleOwner;
        this.l1 = lifecycleOwner2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS565S0200000_40(CardRequestParam.PullTrigger pullTrigger, CardRequestParam cardRequestParam, int i) {
        super(0);
        this.$t = i;
        this.l1 = pullTrigger;
        this.l0 = cardRequestParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS565S0200000_40(ResoureRequestKt$doResourceRequest$1$1 resoureRequestKt$doResourceRequest$1$1, List list, int i) {
        super(0);
        this.$t = i;
        this.l1 = resoureRequestKt$doResourceRequest$1$1;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS565S0200000_40(SimilarAdFeedComponent similarAdFeedComponent, C146D c146d, int i) {
        super(0);
        this.$t = i;
        this.l1 = similarAdFeedComponent;
        this.l0 = c146d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS565S0200000_40(FirstUnreadCacheService firstUnreadCacheService, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = firstUnreadCacheService;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS565S0200000_40(MensaContext mensaContext, MensaTransformEngine mensaTransformEngine, int i) {
        super(0);
        this.$t = i;
        this.l0 = mensaContext;
        this.l1 = mensaTransformEngine;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS565S0200000_40(Aweme aweme, UnConsumedFeedCacheService unConsumedFeedCacheService, int i) {
        super(0);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = unConsumedFeedCacheService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS565S0200000_40(Aweme aweme, GoldenHouseBufferingAbility goldenHouseBufferingAbility, int i) {
        super(0);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = goldenHouseBufferingAbility;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS565S0200000_40(QuestionCache questionCache, QuestionCacheComponent questionCacheComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = questionCache;
        this.l1 = questionCacheComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS565S0200000_40(DynamicInsertComponent dynamicInsertComponent, C14IC c14ic, int i) {
        super(0);
        this.$t = i;
        this.l1 = dynamicInsertComponent;
        this.l0 = c14ic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS565S0200000_40(User user, TextExtraStruct textExtraStruct, int i) {
        super(0);
        this.$t = i;
        this.l1 = user;
        this.l0 = textExtraStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS565S0200000_40(MAPublishComponent mAPublishComponent, C20848616bR c20848616bR, int i) {
        super(0);
        this.$t = i;
        this.l1 = mAPublishComponent;
        this.l0 = c20848616bR;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS565S0200000_40(UniMusicPlaySession uniMusicPlaySession, C960310azK c960310azK, int i) {
        super(0);
        this.$t = i;
        this.l1 = uniMusicPlaySession;
        this.l0 = c960310azK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS565S0200000_40(UniMusicPlaySession uniMusicPlaySession, C14J1 c14j1, int i) {
        super(0);
        this.$t = i;
        this.l1 = uniMusicPlaySession;
        this.l0 = c14j1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS565S0200000_40(DVideoPreloadManager dVideoPreloadManager, InterfaceC20054213Rx interfaceC20054213Rx, int i) {
        super(0);
        this.$t = i;
        this.l1 = dVideoPreloadManager;
        this.l0 = interfaceC20054213Rx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS565S0200000_40(DVideoPreloadManager dVideoPreloadManager, IVideoPreloadManager.IODemandType iODemandType, int i) {
        super(0);
        this.$t = i;
        this.l1 = dVideoPreloadManager;
        this.l0 = iODemandType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS565S0200000_40(DVideoPreloadManager dVideoPreloadManager, SimVideoUrlModel simVideoUrlModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = dVideoPreloadManager;
        this.l0 = simVideoUrlModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS565S0200000_40(DVideoPreloadManager dVideoPreloadManager, DVideoPreloadManager dVideoPreloadManager2, Map<String, String> map) {
        super(0);
        this.$t = map;
        this.l1 = dVideoPreloadManager;
        this.l0 = dVideoPreloadManager2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS565S0200000_40(DVideoPreloadManager dVideoPreloadManager, DVideoPreloadManager dVideoPreloadManager2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = dVideoPreloadManager;
        this.l0 = dVideoPreloadManager2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS565S0200000_40(TTAsyncSimPlayer tTAsyncSimPlayer, Surface surface, int i) {
        super(0);
        this.$t = i;
        this.l1 = tTAsyncSimPlayer;
        this.l0 = surface;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS565S0200000_40(TTAsyncSimPlayer tTAsyncSimPlayer, PlayRequest playRequest, int i) {
        super(0);
        this.$t = i;
        this.l1 = tTAsyncSimPlayer;
        this.l0 = playRequest;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS565S0200000_40(TTAsyncSimPlayer tTAsyncSimPlayer, PrepareData prepareData, int i) {
        super(0);
        this.$t = i;
        this.l1 = tTAsyncSimPlayer;
        this.l0 = prepareData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS565S0200000_40(DebugWrapper debugWrapper, SimVideoUrlModel simVideoUrlModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = debugWrapper;
        this.l0 = simVideoUrlModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS565S0200000_40(Integer num, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = num;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS565S0200000_40(CopyOnWriteArrayList copyOnWriteArrayList, CopyOnWriteArrayList<Aweme> copyOnWriteArrayList2, UnConsumedFeedListCacheService unConsumedFeedListCacheService) {
        super(0);
        this.$t = unConsumedFeedListCacheService;
        this.l0 = copyOnWriteArrayList;
        this.l1 = copyOnWriteArrayList2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS565S0200000_40(Ref.BooleanRef booleanRef, PageReportPresenter pageReportPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = booleanRef;
        this.l1 = pageReportPresenter;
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
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this);
            case 40:
                return invoke$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this);
            case 48:
                return invoke$48(this);
            case 49:
                return invoke$49(this);
            case 50:
                return invoke$50(this);
            case 51:
                return invoke$51(this);
            case 52:
                return invoke$52(this);
            case 53:
                return invoke$53(this);
            case 54:
                return invoke$54(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        ((InterfaceC20267514By) aLambdaS565S0200000_40.l1).LIZIZ((DiggAction) aLambdaS565S0200000_40.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        ((InterfaceC20267514By) aLambdaS565S0200000_40.l1).LJII((DiggAction) aLambdaS565S0200000_40.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        ((C14LT) aLambdaS565S0200000_40.l0).LJFF((C14LU) aLambdaS565S0200000_40.l1, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        ((DVideoPreloadManager) aLambdaS565S0200000_40.l1).LIZLLL.LJJJJIZL((InterfaceC20054213Rx) aLambdaS565S0200000_40.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        ((DVideoPreloadManager) aLambdaS565S0200000_40.l1).LIZLLL.LJJIFFI((SimVideoUrlModel) aLambdaS565S0200000_40.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        ((DVideoPreloadManager) aLambdaS565S0200000_40.l1).LIZLLL.LIZLLL((InterfaceC20054213Rx) aLambdaS565S0200000_40.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        ((DVideoPreloadManager) aLambdaS565S0200000_40.l1).LIZLLL.LJIILLIIL((Map) aLambdaS565S0200000_40.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        super/*com.ss.android.ugc.aweme.video.simplayer.SimPlayer*/.configGaussianParams((Bundle) aLambdaS565S0200000_40.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        super/*com.ss.android.ugc.aweme.video.simplayer.SimPlayer*/.prepare((PrepareData) aLambdaS565S0200000_40.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        super/*com.ss.android.ugc.aweme.video.simplayer.SimPlayer*/.prepare((PlayRequest) aLambdaS565S0200000_40.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        super/*com.ss.android.ugc.aweme.video.simplayer.SimPlayer*/.prepare((C13ZS) aLambdaS565S0200000_40.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        super/*com.ss.android.ugc.aweme.video.simplayer.SimPlayer*/.prepareMidRoll((PlayRequest) aLambdaS565S0200000_40.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        super/*com.ss.android.ugc.aweme.video.simplayer.SimPlayer*/.prepareNext((PrepareData) aLambdaS565S0200000_40.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        super/*com.ss.android.ugc.aweme.video.simplayer.SimPlayer*/.prepareNext((PlayRequest) aLambdaS565S0200000_40.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        super/*com.ss.android.ugc.aweme.video.simplayer.SimPlayer*/.prepareNext((C13ZS) aLambdaS565S0200000_40.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        super/*com.ss.android.ugc.aweme.video.simplayer.SimPlayer*/.prepareNext((InterfaceC20106313f0) aLambdaS565S0200000_40.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        super/*com.ss.android.ugc.aweme.video.simplayer.SimPlayer*/.setMidRollSurface((Surface) aLambdaS565S0200000_40.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        super/*com.ss.android.ugc.aweme.video.simplayer.SimPlayer*/.setSurface((Surface) aLambdaS565S0200000_40.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        ((DebugWrapper) aLambdaS565S0200000_40.l1).LIZIZ.LIZJ((SimVideoUrlModel) aLambdaS565S0200000_40.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS565S0200000_40.l0;
        if (lifecycleOwner != null) {
            GlobalDiggStateManager.LIZJ.observe(lifecycleOwner, (Observer) aLambdaS565S0200000_40.l1);
        } else {
            GlobalDiggStateManager.LIZJ.observeForever((Observer) aLambdaS565S0200000_40.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        ((User) aLambdaS565S0200000_40.l1).roomId = JSONObjectProtectorUtils.getLong(new JSONObject(((TextExtraStruct) aLambdaS565S0200000_40.l0).getLiveData()), "id");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        DynamicInsertComponent dynamicInsertComponent = (DynamicInsertComponent) aLambdaS565S0200000_40.l1;
        C14IC c14ic = (C14IC) aLambdaS565S0200000_40.l0;
        String reason = LocalInsertFailReason.LOW_PRIORITY.getReason();
        dynamicInsertComponent.getClass();
        DynamicInsertComponent.LJJIJIIJIL(c14ic, "fail", null, null, reason);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        C20285714Iy c20285714IyLJII = ((UniMusicPlaySession) aLambdaS565S0200000_40.l1).LJII();
        C14J1 listener = (C14J1) aLambdaS565S0200000_40.l0;
        c20285714IyLJII.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        c20285714IyLJII.LIZIZ.set(listener);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        ((DVideoPreloadManager) aLambdaS565S0200000_40.l1).LJJZZIII();
        ((Function0) aLambdaS565S0200000_40.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        if (((DVideoPreloadManager) aLambdaS565S0200000_40.l1).LJ) {
            DVideoPreloadManager.LJL((SimVideoUrlModel) aLambdaS565S0200000_40.l0);
            ((DVideoPreloadManager) aLambdaS565S0200000_40.l1).LIZLLL.LJIJJ((SimVideoUrlModel) aLambdaS565S0200000_40.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        DVideoPreloadManager dVideoPreloadManager = (DVideoPreloadManager) aLambdaS565S0200000_40.l1;
        if (dVideoPreloadManager.LJ) {
            return Integer.valueOf(dVideoPreloadManager.LIZLLL.LJJLJ(((IVideoPreloadManager.IODemandType) aLambdaS565S0200000_40.l0).type));
        }
        return -2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        ((InterfaceC19929012rV) ((ResoureRequestKt$doResourceRequest$1$1) aLambdaS565S0200000_40.l1).LIZ.l0).onSucceed((List) aLambdaS565S0200000_40.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doRequest: triggerFrom=");
        sb.append(((CardRequestParam.PullTrigger) aLambdaS565S0200000_40.l1).getFrom());
        sb.append(", requestParam=");
        sb.append(((CardRequestParam) aLambdaS565S0200000_40.l0).LIZ);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ocr pile result:");
        sb.append(((C20122613hd) aLambdaS565S0200000_40.l1).LIZIZ);
        sb.append('/');
        sb.append(((C20122613hd) aLambdaS565S0200000_40.l1).LJIL);
        sb.append('/');
        sb.append(((Aweme) aLambdaS565S0200000_40.l0).getAid());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        ((TextView) aLambdaS565S0200000_40.l0).setAlpha(1.0f);
        MensaParams mParams = ((MensaContext) aLambdaS565S0200000_40.l1).getMParams();
        CharSequence text = ((TextView) aLambdaS565S0200000_40.l0).getText();
        if (text == null) {
            text = ((MensaContext) aLambdaS565S0200000_40.l1).getMParams().LJJIIJZLJL;
        }
        mParams.getClass();
        Intrinsics.checkNotNullParameter(text, "<set-?>");
        mParams.LJJIIJZLJL = text;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishProgressPresenter delete ");
        PublishAweme publishAweme = ((PublishProgressPresenter) aLambdaS565S0200000_40.l1).d;
        String aid2 = null;
        if (publishAweme != null) {
            aid = publishAweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        C03I7.LIZ(StringBuilderCache.release(sb));
        IFeedDataContext iFeedDataContext = (IFeedDataContext) aLambdaS565S0200000_40.l0;
        PublishAweme publishAweme2 = ((PublishProgressPresenter) aLambdaS565S0200000_40.l1).d;
        if (publishAweme2 != null) {
            aid2 = publishAweme2.getAid();
        }
        iFeedDataContext.LJIIJ(aid2, "none");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        Lazy lazy = SnapShotDelayUtil.LIZ;
        SnapShotDelayUtil.LIZ(SnapShotDelayUtil.STAGE.MAIN_FRAGMENT_CREATED, new ALambdaS573S0200000_48((MAPublishComponent) aLambdaS565S0200000_40.l1, (C20848616bR) aLambdaS565S0200000_40.l0, 94), AFLambdaS325S0000000_27.get$arr$(1397));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        String nickname;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStart: position=");
        sb.append((Integer) aLambdaS565S0200000_40.l1);
        sb.append(", isCache=");
        sb.append(HangoutUtilsKt.LJFF((Aweme) aLambdaS565S0200000_40.l0));
        sb.append(", user=");
        User author = ((Aweme) aLambdaS565S0200000_40.l0).getAuthor();
        if (author != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        if (((DVideoPreloadManager) aLambdaS565S0200000_40.l1).LJ) {
            DVideoPreloadManager.LJL((SimVideoUrlModel) aLambdaS565S0200000_40.l0);
            String strLJIJJLI = ((DVideoPreloadManager) aLambdaS565S0200000_40.l1).LIZLLL.LJIJJLI((SimVideoUrlModel) aLambdaS565S0200000_40.l0);
            Intrinsics.checkNotNullExpressionValue(strLJIJJLI, "getCachePath(...)");
            return strLJIJJLI;
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        String nickname;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResult: position=");
        sb.append((Integer) aLambdaS565S0200000_40.l1);
        sb.append(", isCache=");
        sb.append(HangoutUtilsKt.LJFF((Aweme) aLambdaS565S0200000_40.l0));
        sb.append(", user=");
        User author = ((Aweme) aLambdaS565S0200000_40.l0).getAuthor();
        if (author != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        QArchLiveData<Integer> qArchLiveData;
        Integer value;
        C13HO c13ho = ((SimilarAdFeedComponent) aLambdaS565S0200000_40.l1).I;
        if (c13ho == null || (qArchLiveData = c13ho.a) == null || (value = qArchLiveData.getValue()) == null || value.intValue() != 1) {
            EventBusWrapper.post(new DeleteAwemeEvent(((C146D) aLambdaS565S0200000_40.l0).getAweme(), "homepage_hot"));
            DuxToast.showText(((C146D) aLambdaS565S0200000_40.l0).getContext(), "网络问题，已为您自动滑走");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        int i = ((ECVideoPlayer) aLambdaS565S0200000_40.l1).h.LIZLLL;
        if (i != -1) {
            if (i != 0) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 6) {
                            if (i != 7) {
                                if (i == 8) {
                                    ((InterfaceC20268814Cl) aLambdaS565S0200000_40.l0).onBuffering();
                                }
                            } else {
                                ((InterfaceC20268814Cl) aLambdaS565S0200000_40.l0).onPreparing();
                            }
                        } else {
                            ((InterfaceC20268814Cl) aLambdaS565S0200000_40.l0).onRelease();
                        }
                    } else {
                        ((InterfaceC20268814Cl) aLambdaS565S0200000_40.l0).onPaused();
                    }
                } else {
                    ((InterfaceC20268814Cl) aLambdaS565S0200000_40.l0).onPlaying();
                }
            } else {
                ((InterfaceC20268814Cl) aLambdaS565S0200000_40.l0).onIdle();
            }
        } else {
            ((InterfaceC20268814Cl) aLambdaS565S0200000_40.l0).onError(((ECVideoPlayer) aLambdaS565S0200000_40.l1).f7293m);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        ScrollMentionTextView scrollMentionTextViewLIZLLL;
        ViewTreeObserver viewTreeObserver;
        Unit unit;
        ViewTreeObserver viewTreeObserver2;
        ViewTreeObserver.OnGlobalLayoutListener curGlobalLayoutListener = ((MensaContext) aLambdaS565S0200000_40.l0).getCurGlobalLayoutListener();
        if (curGlobalLayoutListener != null && (scrollMentionTextViewLIZLLL = C19RT.LIZLLL((MensaContext) aLambdaS565S0200000_40.l0)) != null && (viewTreeObserver = scrollMentionTextViewLIZLLL.getViewTreeObserver()) != null && viewTreeObserver.isAlive()) {
            try {
                ScrollMentionTextView scrollMentionTextViewLIZLLL2 = C19RT.LIZLLL((MensaContext) aLambdaS565S0200000_40.l0);
                if (scrollMentionTextViewLIZLLL2 != null && (viewTreeObserver2 = scrollMentionTextViewLIZLLL2.getViewTreeObserver()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, curGlobalLayoutListener);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.men1.co.MensaTransformEngine$removePreTaskIfNeeded$3", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        ((Ref.BooleanRef) aLambdaS565S0200000_40.l0).element = true;
        FeedScene scene = ((PageReportPresenter) aLambdaS565S0200000_40.l1).d;
        Intrinsics.checkNotNullParameter(scene, "scene");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", scene.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("is_related_sug", "0");
        InterfaceC1067450dm8 interfaceC1067450dm8 = scene.LJ;
        if (interfaceC1067450dm8 != null) {
            C03B7 c03b7 = new C03B7();
            C1067440dm7.LIZ(interfaceC1067450dm8, c03b7);
            eventMapBuilderNewBuilder.appendParamIfNotNull("tab_name", (String) C03B7.LIZ(c03b7, "tab_name", null, 6));
        }
        C14MK.LJIIIIZZ(eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hangout_slide", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.hangout.utils.HangoutMob", "com.bytedance.ies.ugc.aweme.hangout.utils.HangoutMob", "mobHangoutSlide", "(Lcom/bytedance/ies/ugc/aweme/hangout/feed/config/FeedScene;)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current [");
        sb.append(((Aweme) aLambdaS565S0200000_40.l0).getAid());
        sb.append("]-[");
        sb.append(C20132713jG.LIZ((Aweme) aLambdaS565S0200000_40.l0));
        sb.append("], is from gold house [");
        sb.append(GoldenHouse.LIZ().LJIL(((Aweme) aLambdaS565S0200000_40.l0).getAid()));
        sb.append("], preload [");
        sb.append(((GoldenHouseBufferingAbility) aLambdaS565S0200000_40.l1).LIZLLL.get((Object) ((Aweme) aLambdaS565S0200000_40.l0).getAid()));
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        Integer numValueOf;
        C20285714Iy c20285714IyLJII = ((UniMusicPlaySession) aLambdaS565S0200000_40.l1).LJII();
        C960310azK c960310azK = (C960310azK) aLambdaS565S0200000_40.l0;
        c20285714IyLJII.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPlayOption, ");
        Integer numValueOf2 = null;
        if (c960310azK != null) {
            numValueOf = Integer.valueOf(c960310azK.LIZ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", ");
        if (c960310azK != null) {
            numValueOf2 = Integer.valueOf(c960310azK.LIZIZ);
        }
        sb.append(numValueOf2);
        C20285214It.LIZJ(StringBuilderCache.release(sb));
        if (c960310azK != null) {
            c20285714IyLJII.LIZ().setIntOption(24, c960310azK.LIZ);
            c20285714IyLJII.LIZ().setIntOption(25, c960310azK.LIZIZ);
            c20285714IyLJII.LIZ().setIntOption(415, 1);
            c20285714IyLJII.LIZ().setLooping(c960310azK.LIZJ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        if (((DVideoPreloadManager) aLambdaS565S0200000_40.l1).LJ) {
            DVideoPreloadManager.LJL((SimVideoUrlModel) aLambdaS565S0200000_40.l0);
            if (((DVideoPreloadManager) aLambdaS565S0200000_40.l1).LIZ.booleanValue()) {
                ICacheManager.LIZ.getClass();
                return Integer.valueOf((int) C13QU.LIZ().LIZLLL((SimVideoUrlModel) aLambdaS565S0200000_40.l0, ICacheManager.CacheMode.FirstMemoryThenDisk).LIZIZ());
            }
            return Integer.valueOf(((DVideoPreloadManager) aLambdaS565S0200000_40.l1).LIZLLL.LJJJJZI((SimVideoUrlModel) aLambdaS565S0200000_40.l0));
        }
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        long jLJJIZ = -1;
        if (((DVideoPreloadManager) aLambdaS565S0200000_40.l1).LJ) {
            SimVideoUrlModel simVideoUrlModel = (SimVideoUrlModel) aLambdaS565S0200000_40.l0;
            if (simVideoUrlModel != null) {
                DVideoPreloadManager.LJL(simVideoUrlModel);
                if (((DVideoPreloadManager) aLambdaS565S0200000_40.l1).LIZ.booleanValue()) {
                    ICacheManager.LIZ.getClass();
                    jLJJIZ = C13QU.LIZ().LIZLLL((SimVideoUrlModel) aLambdaS565S0200000_40.l0, ICacheManager.CacheMode.FirstMemoryThenDisk).LIZJ();
                } else if (((SimVideoUrlModel) aLambdaS565S0200000_40.l0).hasDashBitrateAndSelectAsMp4()) {
                    jLJJIZ = ((DVideoPreloadManager) aLambdaS565S0200000_40.l1).LIZLLL.LJJLIIIJL((SimVideoUrlModel) aLambdaS565S0200000_40.l0);
                } else {
                    jLJJIZ = ((DVideoPreloadManager) aLambdaS565S0200000_40.l1).LIZLLL.LJJIZ(((SimVideoUrlModel) aLambdaS565S0200000_40.l0).getBitRatedRatioUri());
                }
            }
            return Long.valueOf(jLJJIZ);
        }
        return -1L;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        if (((DVideoPreloadManager) aLambdaS565S0200000_40.l1).LJ) {
            DVideoPreloadManager.LJL((SimVideoUrlModel) aLambdaS565S0200000_40.l0);
            if (((DVideoPreloadManager) aLambdaS565S0200000_40.l1).LIZ.booleanValue()) {
                ICacheManager.LIZ.getClass();
                return Boolean.valueOf(C13QU.LIZ().LIZLLL((SimVideoUrlModel) aLambdaS565S0200000_40.l0, ICacheManager.CacheMode.FirstMemoryThenDisk).isCached());
            }
            return Boolean.valueOf(((DVideoPreloadManager) aLambdaS565S0200000_40.l1).LIZLLL.isCache((SimVideoUrlModel) aLambdaS565S0200000_40.l0));
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        boolean z;
        if (((DVideoPreloadManager) aLambdaS565S0200000_40.l1).LJ) {
            DVideoPreloadManager.LJL((SimVideoUrlModel) aLambdaS565S0200000_40.l0);
            if (((DVideoPreloadManager) aLambdaS565S0200000_40.l1).LIZ.booleanValue()) {
                ICacheManager.LIZ.getClass();
                return Boolean.valueOf(C13QU.LIZ().LIZLLL((SimVideoUrlModel) aLambdaS565S0200000_40.l0, ICacheManager.CacheMode.FirstMemoryThenDisk).LJFF());
            }
            if (((DVideoPreloadManager) aLambdaS565S0200000_40.l1).isCache((SimVideoUrlModel) aLambdaS565S0200000_40.l0) && ((DVideoPreloadManager) aLambdaS565S0200000_40.l1).LIZLLL.LJJIIZI((SimVideoUrlModel) aLambdaS565S0200000_40.l0)) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        FeedScene scene = (FeedScene) aLambdaS565S0200000_40.l1;
        Aweme aweme = (Aweme) aLambdaS565S0200000_40.l0;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (aweme != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
            C14MK.LIZIZ(eventMapBuilderNewBuilder, scene, aweme);
            eventMapBuilderNewBuilder.appendParam("enter_method", "click");
            if (scene.LIZ == FeedScene.ID.LEARNING) {
                eventMapBuilderNewBuilder.appendParam("inner_rank", -1);
                eventMapBuilderNewBuilder.appendParam("outer_type", "small_card");
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.hangout.utils.HangoutMob", "com.bytedance.ies.ugc.aweme.hangout.utils.HangoutMob", "mobEnterProfile", "(Lcom/bytedance/ies/ugc/aweme/hangout/feed/config/FeedScene;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        C13QJ c13qjLIZIZ;
        String urlKey;
        VideoUrlModel playAddr;
        List<BitRate> bitRate;
        Video video;
        List<BitRate> bitRate2;
        VideoUrlModel playAddr2;
        int iLIZ = RestoreChooseFirstFeedVideoBitrateConfig.LIZ();
        Object obj = null;
        if (iLIZ == 1) {
            Video video2 = ((Aweme) aLambdaS565S0200000_40.l0).getVideo();
            if (video2 != null) {
                playAddr2 = video2.getPlayAddr();
            } else {
                playAddr2 = null;
            }
            SimVideoUrlModel simVideoUrlModelLJIIJJI = C20055213Sh.LJIIJJI(playAddr2);
            ICacheManager.LIZ.getClass();
            c13qjLIZIZ = C13QU.LIZ().LIZLLL(simVideoUrlModelLJIIJJI, ICacheManager.CacheMode.FromMemory);
        } else if (iLIZ == 2) {
            ICacheManager.LIZ.getClass();
            ICacheManager iCacheManagerLIZ = C13QU.LIZ();
            Video video3 = ((Aweme) aLambdaS565S0200000_40.l0).getVideo();
            if (video3 != null && (playAddr = video3.getPlayAddr()) != null) {
                urlKey = playAddr.getUrlKey();
            } else {
                urlKey = null;
            }
            c13qjLIZIZ = iCacheManagerLIZ.LIZIZ(urlKey);
        } else {
            c13qjLIZIZ = C13QS.LIZ;
        }
        if (c13qjLIZIZ.isCached() && (c13qjLIZIZ instanceof C13QO)) {
            Aweme aweme = (Aweme) aLambdaS565S0200000_40.l0;
            try {
                Video video4 = aweme.getVideo();
                if (video4 != null && (bitRate = video4.getBitRate()) != null) {
                    Iterator<T> it = bitRate.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Intrinsics.areEqual(((BitRate) next).getUrlKey(), ((C13QO) c13qjLIZIZ).LIZIZ)) {
                            obj = next;
                            break;
                        }
                    }
                    BitRate bitRate3 = (BitRate) obj;
                    if (bitRate3 != null && (video = aweme.getVideo()) != null && (bitRate2 = video.getBitRate()) != null) {
                        CollectionsKt__MutableCollectionsKt.removeAll((List) bitRate2, (Function1) new ALambdaS924S0100000_40(bitRate3, 72));
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ca.unconsumed.UnConsumedFeedCacheService$chooseAndSaveUnreadCacheSerial$result$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return (Aweme) aLambdaS565S0200000_40.l0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        C13QJ c13qjLIZIZ;
        String urlKey;
        VideoUrlModel playAddr;
        Video video;
        List<BitRate> bitRate;
        List<BitRate> bitRate2;
        VideoUrlModel playAddr2;
        Iterator it = ((CopyOnWriteArrayList) aLambdaS565S0200000_40.l0).iterator();
        while (it.hasNext()) {
            Aweme aweme = (Aweme) it.next();
            int iLIZ = RestoreChooseFirstFeedVideoBitrateConfig.LIZ();
            BitRate bitRate3 = null;
            if (iLIZ == 1) {
                Video video2 = aweme.getVideo();
                if (video2 != null) {
                    playAddr2 = video2.getPlayAddr();
                } else {
                    playAddr2 = null;
                }
                SimVideoUrlModel simVideoUrlModelLJIIJJI = C20055213Sh.LJIIJJI(playAddr2);
                ICacheManager.LIZ.getClass();
                c13qjLIZIZ = C13QU.LIZ().LIZLLL(simVideoUrlModelLJIIJJI, ICacheManager.CacheMode.FromMemory);
            } else if (iLIZ == 2) {
                ICacheManager.LIZ.getClass();
                ICacheManager iCacheManagerLIZ = C13QU.LIZ();
                Video video3 = aweme.getVideo();
                if (video3 != null && (playAddr = video3.getPlayAddr()) != null) {
                    urlKey = playAddr.getUrlKey();
                } else {
                    urlKey = null;
                }
                c13qjLIZIZ = iCacheManagerLIZ.LIZIZ(urlKey);
            } else {
                c13qjLIZIZ = C13QS.LIZ;
            }
            if (c13qjLIZIZ.isCached() && (c13qjLIZIZ instanceof C13QO)) {
                try {
                    Video video4 = aweme.getVideo();
                    if (video4 != null && (bitRate2 = video4.getBitRate()) != null) {
                        Iterator<T> it2 = bitRate2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            Object next = it2.next();
                            if (Intrinsics.areEqual(((BitRate) next).getUrlKey(), ((C13QO) c13qjLIZIZ).LIZIZ)) {
                                bitRate3 = next;
                                break;
                            }
                        }
                        bitRate3 = bitRate3;
                    }
                    if (bitRate3 != null && (video = aweme.getVideo()) != null && (bitRate = video.getBitRate()) != null) {
                        CollectionsKt__MutableCollectionsKt.removeAll((List) bitRate, (Function1) new ALambdaS924S0100000_40(bitRate3, 73));
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ca.unconsumed.UnConsumedFeedListCacheService$chooseAndSaveUnreadCache$result$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
        return (CopyOnWriteArrayList) aLambdaS565S0200000_40.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS565S0200000_40 aLambdaS565S0200000_40) throws NumberFormatException {
        String str;
        long j;
        Long lValueOf;
        C14K2 c14k2 = (C14K2) aLambdaS565S0200000_40.l0;
        c14k2.getClass();
        ArrayList arrayList = null;
        List<IMContact> list = c14k2.LJIJI;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof IMUser) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                IMUser iMUser = (IMUser) it.next();
                String uid = iMUser.getUid();
                if (uid != null) {
                    lValueOf = Long.valueOf(Long.parseLong(uid));
                } else {
                    lValueOf = null;
                }
                arrayList3.add(new Pair(Long.valueOf(C0G0D.LJII(lValueOf)), iMUser.getNickName()));
            }
            arrayList = arrayList3;
        }
        ArrayList arrayList4 = new ArrayList();
        C14K2 c14k22 = (C14K2) aLambdaS565S0200000_40.l0;
        if (c14k22.LIZ && (str = c14k22.LJIILL) != null && str.length() != 0) {
            String str2 = ((C14K2) aLambdaS565S0200000_40.l0).LJIILL;
            if (str2 != null) {
                j = Long.parseLong(str2);
            } else {
                j = 0;
            }
            arrayList4.add(new Pair(Long.valueOf(j), ((C14K2) aLambdaS565S0200000_40.l0).LJIILLIIL));
        }
        C14K1 c14k1 = C14K1.a;
        if (arrayList == null) {
            arrayList = arrayList4;
        }
        C14K2 c14k23 = (C14K2) aLambdaS565S0200000_40.l0;
        IXrtcProxyService iXrtcProxyService = (IXrtcProxyService) aLambdaS565S0200000_40.l1;
        c14k1.getClass();
        C14K1.LJI(c14k23, arrayList, iXrtcProxyService);
        return Unit.INSTANCE;
    }

    public static final Object invoke$24(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        ((MAShareComponent) aLambdaS565S0200000_40.l1).getClass();
        if (!ComplianceServiceProvider.businessService().isGuestMode() && !ComplianceServiceProvider.teenModeService().isTeenModeON() && PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            UGClipboardUtils uGClipboardUtils = UGClipboardUtils.INSTANCE;
            if ((!uGClipboardUtils.canReadClipboard() || !UGClipboardUtils.LJ(uGClipboardUtils)) && !CommandServiceImpl.LIZJ().LJIIJ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("UGClipboardUtils.canReadClipboard() ");
                sb.append(uGClipboardUtils.canReadClipboard());
                sb.append(" UGClipboardUtils.hasPrimaryClip() ");
                sb.append(UGClipboardUtils.LJ(uGClipboardUtils));
                sb.append(" ServiceManager.get()\n isEnableColdStartUse() ");
                sb.append(CommandServiceImpl.LIZJ().LJIIJ());
                CrashlyticsWrapper.log("UgCommandTimeReporter", StringBuilderCache.release(sb));
            } else {
                MAShareComponent mAShareComponent = (MAShareComponent) aLambdaS565S0200000_40.l1;
                ICommandService iCommandService = (ICommandService) aLambdaS565S0200000_40.l0;
                Intrinsics.checkNotNull(iCommandService);
                mAShareComponent.getClass();
                MAShareComponent.LLFZ(iCommandService, "no_delay");
                ((ICommandService) aLambdaS565S0200000_40.l0).LJI();
                MAShareComponent mAShareComponent2 = (MAShareComponent) aLambdaS565S0200000_40.l1;
                ICommandService iCommandService2 = (ICommandService) aLambdaS565S0200000_40.l0;
                Intrinsics.checkNotNull(iCommandService2);
                mAShareComponent2.getClass();
                Task.delay(5000L).continueWithTask(new AContinuationS685S0100000_40(iCommandService2, 14), Task.UI_THREAD_EXECUTOR);
                return Unit.INSTANCE;
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ComplianceServiceProvider.businessService().isGuestMode() ");
            sb2.append(ComplianceServiceProvider.businessService().isGuestMode());
            sb2.append(" ComplianceServiceProvider.teenModeService()\n.isTeenModeON() ");
            sb2.append(ComplianceServiceProvider.teenModeService().isTeenModeON());
            sb2.append(" isUserAgreePrivacyPolicy ");
            sb2.append(PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy());
            CrashlyticsWrapper.log("UgCommandTimeReporter", StringBuilderCache.release(sb2));
        }
        Task<Void> taskDelay = Task.delay(6000L);
        final ICommandService iCommandService3 = (ICommandService) aLambdaS565S0200000_40.l0;
        final MAShareComponent mAShareComponent3 = (MAShareComponent) aLambdaS565S0200000_40.l1;
        return taskDelay.continueWithTask(new Continuation() { // from class: X.13yA
            @Override // bolts.Continuation
            public final Object then(Task task) {
                iCommandService3.LJI();
                MAShareComponent mAShareComponent4 = mAShareComponent3;
                ICommandService iCommandService4 = iCommandService3;
                Intrinsics.checkNotNull(iCommandService4);
                mAShareComponent4.getClass();
                Task.delay(5000L).continueWithTask(new AContinuationS685S0100000_40(iCommandService4, 14), Task.UI_THREAD_EXECUTOR);
                MAShareComponent mAShareComponent5 = mAShareComponent3;
                ICommandService iCommandService5 = iCommandService3;
                Intrinsics.checkNotNull(iCommandService5);
                mAShareComponent5.getClass();
                MAShareComponent.LLFZ(iCommandService5, "delay");
                return null;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        try {
            C143W c143w = ((C14LU) aLambdaS565S0200000_40.l0).a;
            if (((C14LT) aLambdaS565S0200000_40.l1).b.get(c143w.LIZ) == null) {
                ((C14LT) aLambdaS565S0200000_40.l1).b.put(c143w.LIZ, new LinkedList<>());
            }
            LinkedList<RecyclerView.ViewHolder> linkedList = ((C14LT) aLambdaS565S0200000_40.l1).b.get(c143w.LIZ);
            int size = linkedList.size();
            int i = c143w.LIZIZ;
            if (size < i) {
                for (int i2 = 0; i2 < i; i2++) {
                    RecyclerView.ViewHolder viewHolderLIZ = ((C14LT) aLambdaS565S0200000_40.l1).a.LIZ(c143w.LIZ);
                    Intrinsics.checkNotNull(linkedList);
                    synchronized (linkedList) {
                        linkedList.add(viewHolderLIZ);
                    }
                    if (linkedList.size() >= c143w.LIZIZ || ((C14LT) aLambdaS565S0200000_40.l1).isDisposed()) {
                        break;
                    }
                }
            }
            if (((C14LT) aLambdaS565S0200000_40.l1).isDisposed()) {
                ((C14LT) aLambdaS565S0200000_40.l1).LJFF((C14LU) aLambdaS565S0200000_40.l0, false);
            } else {
                while (linkedList.size() > c143w.LIZIZ) {
                    Intrinsics.checkNotNull(linkedList);
                    synchronized (linkedList) {
                        linkedList.poll();
                    }
                }
                C14LU c14lu = (C14LU) aLambdaS565S0200000_40.l0;
                C143W c143w2 = c14lu.a;
                if (c143w2.LIZJ) {
                    C14LT c14lt = c14lu.d;
                    c14lu.c = c14lt.LIZIZ(c143w2.LIZLLL, new ALambdaS565S0200000_40(c14lt, c14lu, 29));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.uti.ViewHolderPreloadHelper$preload$action$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        int i;
        for (C19919812q1 c19919812q1 : (Collection) aLambdaS565S0200000_40.l0) {
            SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) aLambdaS565S0200000_40.l1;
            SQLiteDatabase sQLiteDatabase2 = IMCResourceDataBaseHelper.LIZ;
            ContentValues contentValues = new ContentValues();
            contentValues.put("resourceId", c19919812q1.LIZ);
            AdjustType adjustType2Value = c19919812q1.LIZJ;
            Intrinsics.checkNotNullParameter(adjustType2Value, "$this$adjustType2Value");
            switch (C19920012q3.LIZ[adjustType2Value.ordinal()]) {
                case 1:
                    i = 1;
                    break;
                case 2:
                    i = 2;
                    break;
                case 3:
                    i = 3;
                    break;
                case 4:
                    i = 4;
                    break;
                case 5:
                    i = 5;
                    break;
                case 6:
                    i = 6;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            contentValues.put("adjustType", Integer.valueOf(i));
            contentValues.put("adjustNum", Integer.valueOf(c19919812q1.LIZLLL));
            contentValues.put("assetIdList", CollectionsKt___CollectionsKt.joinToString$default(c19919812q1.LJFF, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            contentValues.put("currentAssetIndexList", CollectionsKt___CollectionsKt.joinToString$default(c19919812q1.LJ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            contentValues.put("currentAdjustIdList", CollectionsKt___CollectionsKt.joinToString$default(c19919812q1.LJI, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            contentValues.put("dynamicReset", Integer.valueOf(c19919812q1.LJII));
            contentValues.put("lastClearTime", Long.valueOf(c19919812q1.LJIIIIZZ));
            sQLiteDatabase.replace("DynamicResource", null, contentValues);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        C13QJ c13qjLIZIZ;
        String urlKey;
        VideoUrlModel playAddr;
        List<BitRate> bitRate;
        Video video;
        List<BitRate> bitRate2;
        VideoUrlModel playAddr2;
        FirstUnreadCacheService firstUnreadCacheService = (FirstUnreadCacheService) aLambdaS565S0200000_40.l1;
        Aweme aweme = (Aweme) aLambdaS565S0200000_40.l0;
        firstUnreadCacheService.getClass();
        Object obj = null;
        if (aweme == null) {
            return null;
        }
        int iLIZ = RestoreChooseFirstFeedVideoBitrateConfig.LIZ();
        if (iLIZ == 1) {
            Video video2 = aweme.getVideo();
            if (video2 != null) {
                playAddr2 = video2.getPlayAddr();
            } else {
                playAddr2 = null;
            }
            SimVideoUrlModel simVideoUrlModelLJIIJJI = C20055213Sh.LJIIJJI(playAddr2);
            ICacheManager.LIZ.getClass();
            c13qjLIZIZ = C13QU.LIZ().LIZLLL(simVideoUrlModelLJIIJJI, ICacheManager.CacheMode.FromMemory);
        } else if (iLIZ == 2) {
            ICacheManager.LIZ.getClass();
            ICacheManager iCacheManagerLIZ = C13QU.LIZ();
            Video video3 = aweme.getVideo();
            if (video3 != null && (playAddr = video3.getPlayAddr()) != null) {
                urlKey = playAddr.getUrlKey();
            } else {
                urlKey = null;
            }
            c13qjLIZIZ = iCacheManagerLIZ.LIZIZ(urlKey);
        } else {
            c13qjLIZIZ = C13QS.LIZ;
        }
        if (c13qjLIZIZ.isCached() && (c13qjLIZIZ instanceof C13QO)) {
            try {
                Video video4 = aweme.getVideo();
                if (video4 != null && (bitRate = video4.getBitRate()) != null) {
                    Iterator<T> it = bitRate.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Intrinsics.areEqual(((BitRate) next).getUrlKey(), ((C13QO) c13qjLIZIZ).LIZIZ)) {
                            obj = next;
                            break;
                        }
                    }
                    BitRate bitRate3 = (BitRate) obj;
                    if (bitRate3 != null && (video = aweme.getVideo()) != null && (bitRate2 = video.getBitRate()) != null) {
                        CollectionsKt__MutableCollectionsKt.removeAll((List) bitRate2, (Function1) new ALambdaS924S0100000_40(bitRate3, 70));
                        return aweme;
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ca.unconsumed.FirstUnreadCacheService", "simplifyStruct", "java/lang/Throwable", ProfileManager.VERSION);
                return aweme;
            }
        }
        return aweme;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        IFeedViewHolder currentViewHolderP;
        IFeedViewHolder currentViewHolderP2;
        Aweme aweme;
        JSONObject jSONObjectLIZLLL;
        String taskId;
        String schema;
        String feData;
        String version;
        int popUpMaxProgress;
        FeedItemFragmentVM feedVM;
        QLiveData<Boolean> qLiveData;
        Aweme aweme2;
        String backgroundUrl;
        String extra;
        Aweme aweme3;
        Aweme awemeLJJLIIJ;
        int popUpMinProgress = 0;
        String strOptString = null;
        if (((QuestionCache) aLambdaS565S0200000_40.l0).LJJLIIJ() != null && (awemeLJJLIIJ = ((QuestionCache) aLambdaS565S0200000_40.l0).LJJLIIJ()) != null) {
            QuestionCacheComponent questionCacheComponent = (QuestionCacheComponent) aLambdaS565S0200000_40.l1;
            InsertResult insertResultLJIIJJI = questionCacheComponent.a.feedDataContext().LJIIJJI("question", awemeLJJLIIJ, questionCacheComponent.a.feedDataContext().getCurrentPosition() + 1);
            if (insertResultLJIIJJI != null && insertResultLJIIJJI.getStatusCode() == 1) {
                Lazy lazy = QuestionnaireAILogger.LIZ;
                String eventType = questionCacheComponent.getEventType();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("questionnaire-21 insert error: ");
                sb.append(insertResultLJIIJJI.LIZIZ);
                QuestionnaireAILogger.LIZ(eventType, StringBuilderCache.release(sb), null);
            }
            HashMap<QuestionnaireType, HashSet<QuestionnaireType>> map = C1667170tNQ.LIZ;
            QuestionnaireType type = QuestionnaireType.TYPE_21;
            Intrinsics.checkNotNullParameter(type, "type");
            C1667170tNQ.LIZIZ.add(type);
        }
        if (((QuestionCache) aLambdaS565S0200000_40.l0).LJJLJ() != null && (((currentViewHolderP = ((QuestionCacheComponent) aLambdaS565S0200000_40.l1).a.getCurrentViewHolderP()) != null && (aweme3 = currentViewHolderP.getAweme()) != null && aweme3.getAwemeType() == 68) || ((currentViewHolderP2 = ((QuestionCacheComponent) aLambdaS565S0200000_40.l1).a.getCurrentViewHolderP()) != null && (aweme = currentViewHolderP2.getAweme()) != null && aweme.getAwemeType() == 0))) {
            QuestionnaireInfo questionnaireInfoLJJLJ = ((QuestionCache) aLambdaS565S0200000_40.l0).LJJLJ();
            if (questionnaireInfoLJJLJ != null && (extra = questionnaireInfoLJJLJ.getExtra()) != null) {
                jSONObjectLIZLLL = C1027510cji.LIZLLL(extra);
            } else {
                jSONObjectLIZLLL = null;
            }
            QuestionnaireStruct questionnaireStruct = new QuestionnaireStruct();
            QuestionCache questionCache = (QuestionCache) aLambdaS565S0200000_40.l0;
            QuestionnaireInfo questionnaireInfoLJJLJ2 = questionCache.LJJLJ();
            if (questionnaireInfoLJJLJ2 != null) {
                taskId = questionnaireInfoLJJLJ2.getTaskId();
            } else {
                taskId = null;
            }
            questionnaireStruct.taskId = taskId;
            QuestionnaireInfo questionnaireInfoLJJLJ3 = questionCache.LJJLJ();
            if (questionnaireInfoLJJLJ3 != null) {
                schema = questionnaireInfoLJJLJ3.getSchema();
            } else {
                schema = null;
            }
            questionnaireStruct.schema = schema;
            QuestionnaireInfo questionnaireInfoLJJLJ4 = questionCache.LJJLJ();
            if (questionnaireInfoLJJLJ4 != null) {
                feData = questionnaireInfoLJJLJ4.getFeData();
            } else {
                feData = null;
            }
            questionnaireStruct.feData = feData;
            QuestionnaireInfo questionnaireInfoLJJLJ5 = questionCache.LJJLJ();
            if (questionnaireInfoLJJLJ5 != null) {
                version = questionnaireInfoLJJLJ5.getVersion();
            } else {
                version = null;
            }
            questionnaireStruct.version = version;
            QuestionnaireInfo questionnaireInfoLJJLJ6 = questionCache.LJJLJ();
            if (questionnaireInfoLJJLJ6 != null) {
                popUpMinProgress = questionnaireInfoLJJLJ6.getPopUpMinProgress();
            }
            questionnaireStruct.popUpMinProgress = popUpMinProgress;
            QuestionnaireInfo questionnaireInfoLJJLJ7 = questionCache.LJJLJ();
            if (questionnaireInfoLJJLJ7 != null) {
                popUpMaxProgress = questionnaireInfoLJJLJ7.getPopUpMaxProgress();
            } else {
                popUpMaxProgress = 100;
            }
            questionnaireStruct.popUpMaxProgress = popUpMaxProgress;
            QuestionnaireInfo questionnaireInfoLJJLJ8 = questionCache.LJJLJ();
            if (questionnaireInfoLJJLJ8 != null && (backgroundUrl = questionnaireInfoLJJLJ8.getBackgroundUrl()) != null) {
                strOptString = backgroundUrl;
            } else if (jSONObjectLIZLLL != null) {
                strOptString = jSONObjectLIZLLL.optString("background_url");
            }
            questionnaireStruct.backgroundUrl = strOptString;
            IFeedViewHolder currentViewHolderP3 = ((QuestionCacheComponent) aLambdaS565S0200000_40.l1).a.getCurrentViewHolderP();
            if (currentViewHolderP3 != null && (aweme2 = currentViewHolderP3.getAweme()) != null) {
                aweme2.questionnaire = questionnaireStruct;
                aweme2.update(aweme2);
            }
            IFeedViewHolder currentViewHolderP4 = ((QuestionCacheComponent) aLambdaS565S0200000_40.l1).a.getCurrentViewHolderP();
            if (currentViewHolderP4 != null && (feedVM = currentViewHolderP4.getFeedVM()) != null && (qLiveData = feedVM.b6) != null) {
                qLiveData.postValue(Boolean.TRUE);
            }
        } else {
            Lazy lazy2 = QuestionnaireAILogger.LIZ;
            QuestionnaireAILogger.LIZ(((QuestionCacheComponent) aLambdaS565S0200000_40.l1).getEventType(), "questionnaire-31 insert error", null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS565S0200000_40 aLambdaS565S0200000_40) {
        boolean z;
        Object next;
        C101M c101m;
        InterfaceC1095190eUs interfaceC1095190eUs;
        UniMusicPlaySession uniMusicPlaySession = (UniMusicPlaySession) aLambdaS565S0200000_40.l1;
        AbstractC20284114Ii abstractC20284114Ii = (AbstractC20284114Ii) aLambdaS565S0200000_40.l0;
        uniMusicPlaySession.getClass();
        if ((abstractC20284114Ii instanceof C20284014Ih) && (c101m = uniMusicPlaySession.LIZ.LIZJ) != null && (interfaceC1095190eUs = c101m.LIZ) != null) {
            C20284014Ih c20284014Ih = (C20284014Ih) abstractC20284114Ii;
            c20284014Ih.LJ = interfaceC1095190eUs.LIZ(c20284014Ih.LIZLLL, c20284014Ih.LJFF);
        }
        C20285714Iy c20285714IyLJII = ((UniMusicPlaySession) aLambdaS565S0200000_40.l1).LJII();
        AbstractC20284114Ii source = (AbstractC20284114Ii) aLambdaS565S0200000_40.l0;
        c20285714IyLJII.getClass();
        Intrinsics.checkNotNullParameter(source, "source");
        if (source instanceof C20284014Ih) {
            C20284014Ih c20284014Ih2 = (C20284014Ih) source;
            HashMap<String, String> map = c20284014Ih2.LJII;
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    c20285714IyLJII.LIZ().setCustomHeader(entry.getKey(), entry.getValue());
                }
            }
            String str = c20284014Ih2.LJ;
            if (str != null && str.length() > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handleRemoteSource: ");
                sb.append(c20284014Ih2.LJ);
                C20285214It.LIZJ(StringBuilderCache.release(sb));
                c20285714IyLJII.LIZ().setDirectURL(c20284014Ih2.LJ);
            } else {
                List<String> list = c20284014Ih2.LJFF;
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            String str2 = (String) next;
                            if (str2 != null && str2.length() > 0) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    String str3 = (String) next;
                    if (str3 != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("handleRemoteSource: ");
                        sb2.append(str3);
                        C20285214It.LIZJ(StringBuilderCache.release(sb2));
                        c20285714IyLJII.LIZ().setDirectURL(str3);
                    }
                }
            }
        } else if (source instanceof C20283914Ig) {
            String str4 = ((C20283914Ig) source).LJ;
            if (str4 != null) {
                c20285714IyLJII.LIZ().setLocalURL(str4);
            }
        } else {
            throw new NoWhenBranchMatchedException();
        }
        float f = source.LIZ;
        float f2 = source.LIZIZ;
        float f3 = source.LIZJ;
        if (f == Float.MIN_VALUE) {
            z = true;
        } else {
            z = false;
        }
        if (!z && f2 != Float.MIN_VALUE) {
            c20285714IyLJII.LIZ().setIntOption(329, 1);
            c20285714IyLJII.LIZ().setIntOption(343, 1);
            Float fLIZ = c20285714IyLJII.LIZ.LIZ();
            if (fLIZ != null) {
                c20285714IyLJII.LIZ().setFloatOption(344, fLIZ.floatValue());
            }
            c20285714IyLJII.LIZ().setFloatOption(345, f);
            c20285714IyLJII.LIZ().setFloatOption(346, f2);
            if (f3 != Float.MIN_VALUE) {
                c20285714IyLJII.LIZ().setFloatOption(344, f3);
            }
            c20285714IyLJII.LIZ().setIntOption(347, 1);
        } else {
            c20285714IyLJII.LIZ().setIntOption(329, 0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS565S0200000_40(ECVideoPlayer eCVideoPlayer, InterfaceC20268814Cl interfaceC20268814Cl, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCVideoPlayer;
        this.l0 = interfaceC20268814Cl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS565S0200000_40(MAShareComponent mAShareComponent, ICommandService iCommandService, int i) {
        super(0);
        this.$t = i;
        this.l1 = mAShareComponent;
        this.l0 = iCommandService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS565S0200000_40(TTAsyncSimPlayer tTAsyncSimPlayer, InterfaceC20106313f0 interfaceC20106313f0, int i) {
        super(0);
        this.$t = i;
        this.l1 = tTAsyncSimPlayer;
        this.l0 = interfaceC20106313f0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS565S0200000_40(PublishProgressPresenter publishProgressPresenter, IFeedDataContext iFeedDataContext, int i) {
        super(0);
        this.$t = i;
        this.l1 = publishProgressPresenter;
        this.l0 = iFeedDataContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS565S0200000_40(TTAsyncSimPlayer tTAsyncSimPlayer, C13ZS c13zs, int i) {
        super(0);
        this.$t = i;
        this.l1 = tTAsyncSimPlayer;
        this.l0 = c13zs;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS565S0200000_40(UniMusicPlaySession uniMusicPlaySession, AbstractC20284114Ii abstractC20284114Ii, int i) {
        super(0);
        this.$t = i;
        this.l1 = uniMusicPlaySession;
        this.l0 = abstractC20284114Ii;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS565S0200000_40(TTAsyncSimPlayer tTAsyncSimPlayer, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l1 = tTAsyncSimPlayer;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS565S0200000_40(FeedScene feedScene, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedScene;
        this.l0 = aweme;
    }
}

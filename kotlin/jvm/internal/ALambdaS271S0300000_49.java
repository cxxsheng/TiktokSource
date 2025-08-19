package kotlin.jvm.internal;

import X.C0GW1;
import X.C0K4G;
import X.C0P9F;
import X.C0V3H;
import X.C1339120kqJ;
import X.C1408840mel;
import X.C1621630sBy;
import X.C1897070zME;
import X.C1897410zMm;
import X.C1897620zN7;
import X.C1897800zNP;
import X.C1897930zNc;
import X.C1898010zNk;
import X.C1898050zNo;
import X.C1898060zNp;
import X.C1EHX;
import X.C1EMJ;
import X.C1EMK;
import X.C1ETU;
import X.C1ETV;
import X.C1ETW;
import X.C20675715oe;
import X.C2277491DyS;
import X.C2278441Dzz;
import X.C2282871EHa;
import X.C2282891EHc;
import X.C2282901EHd;
import X.C2282911EHe;
import X.C2286031ETe;
import X.C2295431EmI;
import X.C2295481EmN;
import X.C308510BwM;
import X.C682140QiX;
import X.C730500SeL;
import X.InterfaceC1662260tFV;
import X.InterfaceC1903307Qu;
import X.InterfaceC20180213qv;
import X.InterfaceC20524015Cp;
import X.InterfaceC2278411Dzw;
import X.InterfaceC383470Ety;
import X.InterfaceC688630Qt0;
import X.SurfaceHolderCallbackC2276301DwX;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Transformations;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.als.LogicComponent;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.feature.FeatureDSLComponentBuilder;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.als.ui.group.UIGroupLogicComponent;
import com.bytedance.android.format.live.message.LiveMsgType;
import com.bytedance.android.format.live.rips.interaction.edit.musicpanel.FormatLiveMusicChooseDialog;
import com.bytedance.android.format.live.rips.interaction.edit.musicpanel.FormatLiveMusicPanelUI;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveMessageServiceLogic;
import com.bytedance.android.format.live.strategy.FormatV2SwitchStreamStrategy;
import com.bytedance.android.format.model.SingleSong;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo;
import com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo;
import com.bytedance.android.live.liveinteract.revenue.fight.view.TeamFightPKProgressLayout;
import com.bytedance.android.live.room.share.jsbridge.ShareLiveMethod;
import com.bytedance.android.livehostapi.business.depend.share.LiveWebShareParams;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkmicTeamfightBonusInfo;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.protection.widgets.TeenRoundRectEditText;
import com.ss.android.ugc.aweme.compliance.protection.widgets.TeenRoundRectEditText$init$3$2$2;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.notmaintenance.staggered.nearby.ui.PoiStreetFeedActivity;
import com.ss.android.ugc.aweme.notmaintenance.staggered.nearby.viewmodel.PoiStreetFeedsState;
import com.ss.android.ugc.aweme.orientation.RecordIconsRotateAnimComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.upload.ChapterUploadComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterDetailContainerUIComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterDetailEditUIComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterDetailProgressUIComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterGenerateActionUIComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterListUIComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterDetailProcessUIComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterPlayerContainerScene;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterPlayerContainerUIComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterPlayerScene;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterPlayerUIComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterProcessUIComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.root.ChapterDetailRootComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.root.ChapterParentScene;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.root.NoviceGuideUIComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.ActivityCallbackRegisterLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.RecordLogicCallbackComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.videopublishcover.SingleVideoPublishCoverComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.videopublishcover.SlidesCoverComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.music.PublishMusicComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.ImagesPublishRootScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.SingleVideoPublishRootScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.SlidesPublishRootScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.SolidImagesPublishRootScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.SolidSingleVideoPublishRootScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.SolidSlidesPublishRootScene;
import com.ss.android.ugc.aweme.shortvideo.ui.singlecreation.SCRecordPageAbilityDelegate;
import com.ss.android.ugc.aweme.shortvideo.ui.singlecreation.SCRecordRootScene;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotComponent;
import com.ss.android.ugc.gamora.recorder.toolbar.root.RecordToolbarRootComponent;
import com.ss.ugc.android.cachalot.common.async.core.AsyncCacheExtension;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS304S0300000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KProperty1;
import kotlin.text.StringsKt___StringsKt;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class ALambdaS271S0300000_49 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS271S0300000_49(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, C1897930zNc c1897930zNc, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = c1897930zNc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS271S0300000_49(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, ChapterPlayerScene chapterPlayerScene, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = chapterPlayerScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS271S0300000_49(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, ImagesPublishRootScene imagesPublishRootScene, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = imagesPublishRootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS271S0300000_49(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, SolidSingleVideoPublishRootScene solidSingleVideoPublishRootScene, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = solidSingleVideoPublishRootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS271S0300000_49(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, SolidSlidesPublishRootScene solidSlidesPublishRootScene, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = solidSlidesPublishRootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS271S0300000_49(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, SCRecordRootScene sCRecordRootScene, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = sCRecordRootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS271S0300000_49(C1ETU c1etu, C2286031ETe c2286031ETe, C1ETW c1etw, int i) {
        super(1);
        this.$t = i;
        this.l2 = c1etu;
        this.l0 = c2286031ETe;
        this.l1 = c1etw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS271S0300000_49(FormatLiveMusicChooseDialog formatLiveMusicChooseDialog, FragmentManager fragmentManager, FormatLiveMusicPanelUI formatLiveMusicPanelUI, int i) {
        super(1);
        this.$t = i;
        this.l0 = formatLiveMusicChooseDialog;
        this.l1 = fragmentManager;
        this.l2 = formatLiveMusicPanelUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS271S0300000_49(FormatV2SwitchStreamStrategy formatV2SwitchStreamStrategy, FormatLiveMessageServiceLogic formatLiveMessageServiceLogic, InterfaceC1662260tFV interfaceC1662260tFV, int i) {
        super(1);
        this.$t = i;
        this.l2 = formatV2SwitchStreamStrategy;
        this.l0 = formatLiveMessageServiceLogic;
        this.l1 = interfaceC1662260tFV;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS271S0300000_49(TeamFightPKProgressLayout teamFightPKProgressLayout, ILinkmicTeamfightBonusInfo iLinkmicTeamfightBonusInfo, ILinkMicTeamFightInfo iLinkMicTeamFightInfo, int i) {
        super(1);
        this.$t = i;
        this.l2 = teamFightPKProgressLayout;
        this.l0 = iLinkmicTeamfightBonusInfo;
        this.l1 = iLinkMicTeamFightInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS271S0300000_49(ShareLiveMethod shareLiveMethod, LiveWebShareParams liveWebShareParams, C20675715oe c20675715oe, int i) {
        super(1);
        this.$t = i;
        this.l2 = shareLiveMethod;
        this.l0 = liveWebShareParams;
        this.l1 = c20675715oe;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS271S0300000_49(Aweme aweme, Ref.IntRef intRef, PoiStreetFeedActivity poiStreetFeedActivity, int i) {
        super(1);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = intRef;
        this.l2 = poiStreetFeedActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS271S0300000_49(RecordIconsRotateAnimComponent recordIconsRotateAnimComponent, C682140QiX c682140QiX, RecordToolbarRootComponent recordToolbarRootComponent, int i) {
        super(1);
        this.$t = i;
        this.l2 = recordIconsRotateAnimComponent;
        this.l0 = c682140QiX;
        this.l1 = recordToolbarRootComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS271S0300000_49(RecordIconsRotateAnimComponent recordIconsRotateAnimComponent, RecordToolbarRootComponent recordToolbarRootComponent, RecordDockBarSlotComponent recordDockBarSlotComponent, int i) {
        super(1);
        this.$t = i;
        this.l2 = recordIconsRotateAnimComponent;
        this.l1 = recordToolbarRootComponent;
        this.l0 = recordDockBarSlotComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS271S0300000_49(AsyncCacheExtension asyncCacheExtension, AsyncCacheExtension<T> asyncCacheExtension2, Integer num, Integer num2) {
        super(1);
        this.$t = num2;
        this.l2 = asyncCacheExtension;
        this.l1 = asyncCacheExtension2;
        this.l0 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS271S0300000_49(Function2 function2, Function2<? super C0GW1, ? super ObjectContainer, ? extends LOGIC_COMPONENT> function22, C0GW1 c0gw1, FeatureDSLComponentBuilder featureDSLComponentBuilder) {
        super(1);
        this.$t = featureDSLComponentBuilder;
        this.l1 = function2;
        this.l0 = function22;
        this.l2 = c0gw1;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj);
            case 48:
                return invoke$48(this, obj);
            case 49:
                return invoke$49(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C1898010zNk c1898010zNk = new C1898010zNk((C1897930zNc) aLambdaS271S0300000_49.l1, it);
        ((AlsComponentBuilder) aLambdaS271S0300000_49.l2).getClass();
        c1898010zNk.afterInit$als_release(jUptimeMillis);
        return c1898010zNk;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C1897620zN7 c1897620zN7 = new C1897620zN7((C1897930zNc) aLambdaS271S0300000_49.l1, it);
        ((AlsComponentBuilder) aLambdaS271S0300000_49.l2).getClass();
        c1897620zN7.afterInit$als_release(jUptimeMillis);
        return c1897620zN7;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C1897410zMm c1897410zMm = new C1897410zMm((C1897930zNc) aLambdaS271S0300000_49.l1, it);
        ((AlsComponentBuilder) aLambdaS271S0300000_49.l2).getClass();
        c1897410zMm.afterInit$als_release(jUptimeMillis);
        return c1897410zMm;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C1897070zME c1897070zME = new C1897070zME((C1897930zNc) aLambdaS271S0300000_49.l1, it);
        ((AlsComponentBuilder) aLambdaS271S0300000_49.l2).getClass();
        c1897070zME.afterInit$als_release(jUptimeMillis);
        return c1897070zME;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C1898050zNo c1898050zNo = new C1898050zNo((C1897930zNc) aLambdaS271S0300000_49.l1, it);
        ((AlsComponentBuilder) aLambdaS271S0300000_49.l2).getClass();
        c1898050zNo.afterInit$als_release(jUptimeMillis);
        return c1898050zNo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C1898060zNp c1898060zNp = new C1898060zNp((C1897930zNc) aLambdaS271S0300000_49.l1, it);
        ((AlsComponentBuilder) aLambdaS271S0300000_49.l2).getClass();
        c1898060zNp.afterInit$als_release(jUptimeMillis);
        return c1898060zNp;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ChapterUploadComponent chapterUploadComponent = new ChapterUploadComponent((C1897930zNc) aLambdaS271S0300000_49.l1, it);
        ((AlsComponentBuilder) aLambdaS271S0300000_49.l2).getClass();
        chapterUploadComponent.afterInit$als_release(jUptimeMillis);
        return chapterUploadComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ChapterDetailProgressUIComponent chapterDetailProgressUIComponent = new ChapterDetailProgressUIComponent((C1897800zNP) aLambdaS271S0300000_49.l1, it);
        ((AlsComponentBuilder) aLambdaS271S0300000_49.l2).getClass();
        chapterDetailProgressUIComponent.afterInit$als_release(jUptimeMillis);
        return chapterDetailProgressUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ChapterListUIComponent chapterListUIComponent = new ChapterListUIComponent((C1897800zNP) aLambdaS271S0300000_49.l1, it);
        ((AlsComponentBuilder) aLambdaS271S0300000_49.l2).getClass();
        chapterListUIComponent.afterInit$als_release(jUptimeMillis);
        return chapterListUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ChapterGenerateActionUIComponent chapterGenerateActionUIComponent = new ChapterGenerateActionUIComponent((C1897800zNP) aLambdaS271S0300000_49.l1, it);
        ((AlsComponentBuilder) aLambdaS271S0300000_49.l2).getClass();
        chapterGenerateActionUIComponent.afterInit$als_release(jUptimeMillis);
        return chapterGenerateActionUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ChapterPlayerUIComponent chapterPlayerUIComponent = new ChapterPlayerUIComponent((ChapterPlayerContainerScene) aLambdaS271S0300000_49.l1, it);
        ((AlsComponentBuilder) aLambdaS271S0300000_49.l2).getClass();
        chapterPlayerUIComponent.afterInit$als_release(jUptimeMillis);
        return chapterPlayerUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ChapterProcessUIComponent chapterProcessUIComponent = new ChapterProcessUIComponent((ChapterPlayerContainerScene) aLambdaS271S0300000_49.l1, it);
        ((AlsComponentBuilder) aLambdaS271S0300000_49.l2).getClass();
        chapterProcessUIComponent.afterInit$als_release(jUptimeMillis);
        return chapterProcessUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ChapterDetailProcessUIComponent chapterDetailProcessUIComponent = new ChapterDetailProcessUIComponent((ChapterPlayerScene) aLambdaS271S0300000_49.l1, it);
        ((AlsComponentBuilder) aLambdaS271S0300000_49.l2).getClass();
        chapterDetailProcessUIComponent.afterInit$als_release(jUptimeMillis);
        return chapterDetailProcessUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C1898050zNo c1898050zNo = new C1898050zNo((C730500SeL) aLambdaS271S0300000_49.l1, it);
        ((AlsComponentBuilder) aLambdaS271S0300000_49.l2).getClass();
        c1898050zNo.afterInit$als_release(jUptimeMillis);
        return c1898050zNo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C1898060zNp c1898060zNp = new C1898060zNp((C730500SeL) aLambdaS271S0300000_49.l1, it);
        ((AlsComponentBuilder) aLambdaS271S0300000_49.l2).getClass();
        c1898060zNp.afterInit$als_release(jUptimeMillis);
        return c1898060zNp;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ChapterUploadComponent chapterUploadComponent = new ChapterUploadComponent((C730500SeL) aLambdaS271S0300000_49.l1, it);
        ((AlsComponentBuilder) aLambdaS271S0300000_49.l2).getClass();
        chapterUploadComponent.afterInit$als_release(jUptimeMillis);
        return chapterUploadComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ChapterPlayerContainerUIComponent chapterPlayerContainerUIComponent = new ChapterPlayerContainerUIComponent((C730500SeL) aLambdaS271S0300000_49.l1, it);
        ((AlsComponentBuilder) aLambdaS271S0300000_49.l2).getClass();
        chapterPlayerContainerUIComponent.afterInit$als_release(jUptimeMillis);
        return chapterPlayerContainerUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ChapterDetailContainerUIComponent chapterDetailContainerUIComponent = new ChapterDetailContainerUIComponent((C730500SeL) aLambdaS271S0300000_49.l1, it);
        ((AlsComponentBuilder) aLambdaS271S0300000_49.l2).getClass();
        chapterDetailContainerUIComponent.afterInit$als_release(jUptimeMillis);
        return chapterDetailContainerUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ChapterDetailEditUIComponent chapterDetailEditUIComponent = new ChapterDetailEditUIComponent((C730500SeL) aLambdaS271S0300000_49.l1, it);
        ((AlsComponentBuilder) aLambdaS271S0300000_49.l2).getClass();
        chapterDetailEditUIComponent.afterInit$als_release(jUptimeMillis);
        return chapterDetailEditUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ChapterDetailRootComponent chapterDetailRootComponent = new ChapterDetailRootComponent((ChapterParentScene) aLambdaS271S0300000_49.l1, it);
        ((AlsComponentBuilder) aLambdaS271S0300000_49.l2).getClass();
        chapterDetailRootComponent.afterInit$als_release(jUptimeMillis);
        return chapterDetailRootComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        NoviceGuideUIComponent noviceGuideUIComponent = new NoviceGuideUIComponent((ChapterParentScene) aLambdaS271S0300000_49.l1, it);
        ((AlsComponentBuilder) aLambdaS271S0300000_49.l2).getClass();
        noviceGuideUIComponent.afterInit$als_release(jUptimeMillis);
        return noviceGuideUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C2282911EHe c2282911EHe = new C2282911EHe((ImagesPublishRootScene) aLambdaS271S0300000_49.l1, it);
        ((AlsComponentBuilder) aLambdaS271S0300000_49.l2).getClass();
        c2282911EHe.afterInit$als_release(jUptimeMillis);
        return c2282911EHe;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        PublishMusicComponent publishMusicComponent = new PublishMusicComponent((ImagesPublishRootScene) aLambdaS271S0300000_49.l1, it);
        ((AlsComponentBuilder) aLambdaS271S0300000_49.l2).getClass();
        publishMusicComponent.afterInit$als_release(jUptimeMillis);
        return publishMusicComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        SingleVideoPublishCoverComponent singleVideoPublishCoverComponent = new SingleVideoPublishCoverComponent((SingleVideoPublishRootScene) aLambdaS271S0300000_49.l1, it);
        ((AlsComponentBuilder) aLambdaS271S0300000_49.l2).getClass();
        singleVideoPublishCoverComponent.afterInit$als_release(jUptimeMillis);
        return singleVideoPublishCoverComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C2282911EHe c2282911EHe = new C2282911EHe((SingleVideoPublishRootScene) aLambdaS271S0300000_49.l1, it);
        ((AlsComponentBuilder) aLambdaS271S0300000_49.l2).getClass();
        c2282911EHe.afterInit$als_release(jUptimeMillis);
        return c2282911EHe;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        SlidesCoverComponent slidesCoverComponent = new SlidesCoverComponent((SlidesPublishRootScene) aLambdaS271S0300000_49.l1, it);
        ((AlsComponentBuilder) aLambdaS271S0300000_49.l2).getClass();
        slidesCoverComponent.afterInit$als_release(jUptimeMillis);
        return slidesCoverComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C2282911EHe c2282911EHe = new C2282911EHe((SlidesPublishRootScene) aLambdaS271S0300000_49.l1, it);
        ((AlsComponentBuilder) aLambdaS271S0300000_49.l2).getClass();
        c2282911EHe.afterInit$als_release(jUptimeMillis);
        return c2282911EHe;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        PublishMusicComponent publishMusicComponent = new PublishMusicComponent((SolidImagesPublishRootScene) aLambdaS271S0300000_49.l1, it);
        ((AlsComponentBuilder) aLambdaS271S0300000_49.l2).getClass();
        publishMusicComponent.afterInit$als_release(jUptimeMillis);
        return publishMusicComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        SingleVideoPublishCoverComponent singleVideoPublishCoverComponent = new SingleVideoPublishCoverComponent((SolidSingleVideoPublishRootScene) aLambdaS271S0300000_49.l1, it);
        ((AlsComponentBuilder) aLambdaS271S0300000_49.l2).getClass();
        singleVideoPublishCoverComponent.afterInit$als_release(jUptimeMillis);
        return singleVideoPublishCoverComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        SlidesCoverComponent slidesCoverComponent = new SlidesCoverComponent((SolidSlidesPublishRootScene) aLambdaS271S0300000_49.l1, it);
        ((AlsComponentBuilder) aLambdaS271S0300000_49.l2).getClass();
        slidesCoverComponent.afterInit$als_release(jUptimeMillis);
        return slidesCoverComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        RecordLogicCallbackComponent recordLogicCallbackComponentLLLIIL = ((SCRecordRootScene) aLambdaS271S0300000_49.l1).LLLIIL();
        ((AlsComponentBuilder) aLambdaS271S0300000_49.l2).getClass();
        AlsComponentBuilder.LIZ(recordLogicCallbackComponentLLLIIL, jUptimeMillis);
        return recordLogicCallbackComponentLLLIIL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        InterfaceC20524015Cp it = (InterfaceC20524015Cp) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        final ShareLiveMethod shareLiveMethod = (ShareLiveMethod) aLambdaS271S0300000_49.l2;
        final LiveWebShareParams liveWebShareParams = (LiveWebShareParams) aLambdaS271S0300000_49.l0;
        final C20675715oe c20675715oe = (C20675715oe) aLambdaS271S0300000_49.l1;
        it.LIZJ(new Function2<InterfaceC1903307Qu, C1EMJ<Object>, Unit>() { // from class: com.bytedance.android.live.room.share.jsbridge.ShareLiveMethod$shareDialog$2$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1903307Qu interfaceC1903307Qu, C1EMJ<Object> c1emj) {
                Intrinsics.checkNotNullParameter(interfaceC1903307Qu, "<unused var>");
                Intrinsics.checkNotNullParameter(c1emj, "<unused var>");
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, true, new ALambdaS304S0300000_30(shareLiveMethod, liveWebShareParams, c20675715oe, 12));
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        C1EMK requestRotate = (C1EMK) obj;
        Intrinsics.checkNotNullParameter(requestRotate, "$this$requestRotate");
        requestRotate.LIZLLL = new ALambdaS271S0300000_49((ShareLiveMethod) aLambdaS271S0300000_49.l2, (LiveWebShareParams) aLambdaS271S0300000_49.l0, (C20675715oe) aLambdaS271S0300000_49.l1, 8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        LogicComponent logicComponent = (LogicComponent) ((Function2) aLambdaS271S0300000_49.l1).invoke((C0GW1) aLambdaS271S0300000_49.l0, it);
        ((FeatureDSLComponentBuilder) aLambdaS271S0300000_49.l2).afterInit(logicComponent, jUptimeMillis);
        return logicComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C1EHX c1ehx = (C1EHX) ((Function2) aLambdaS271S0300000_49.l1).invoke((C0GW1) aLambdaS271S0300000_49.l0, it);
        ((FeatureDSLComponentBuilder) aLambdaS271S0300000_49.l2).afterInit(c1ehx, jUptimeMillis);
        return c1ehx;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1ETV.LJ(((C1ETU) aLambdaS271S0300000_49.l2).a, (C2286031ETe) aLambdaS271S0300000_49.l0, (C1ETW) aLambdaS271S0300000_49.l1);
        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f111ae7);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ToolsLogUtil.i(C1339120kqJ.LIZIZ, "RecordIconsRotateAnimApiComponent -> dependent components are ready");
        RecordIconsRotateAnimComponent.z0((RecordIconsRotateAnimComponent) aLambdaS271S0300000_49.l2, (InterfaceC688630Qt0) it, null, (RecordToolbarRootComponent) aLambdaS271S0300000_49.l1, (RecordDockBarSlotComponent) aLambdaS271S0300000_49.l0, 2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ToolsLogUtil.i(C1339120kqJ.LIZIZ, "RecordIconsRotateAnimApiComponent -> dependent components are ready");
        RecordIconsRotateAnimComponent.z0((RecordIconsRotateAnimComponent) aLambdaS271S0300000_49.l2, (InterfaceC688630Qt0) it, (C682140QiX) aLambdaS271S0300000_49.l0, (RecordToolbarRootComponent) aLambdaS271S0300000_49.l1, null, 8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        UISlotComponent uISlotComponent = (UISlotComponent) ((Function2) aLambdaS271S0300000_49.l1).invoke((C0GW1) aLambdaS271S0300000_49.l0, it);
        ((FeatureDSLComponentBuilder) aLambdaS271S0300000_49.l2).afterInit(uISlotComponent, jUptimeMillis);
        return uISlotComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        UIGroupLogicComponent uIGroupLogicComponent = (UIGroupLogicComponent) ((Function2) aLambdaS271S0300000_49.l1).invoke((C0GW1) aLambdaS271S0300000_49.l0, it);
        ((FeatureDSLComponentBuilder) aLambdaS271S0300000_49.l2).afterInit(uIGroupLogicComponent, jUptimeMillis);
        return uIGroupLogicComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        View viewFindViewById = ((SCRecordPageAbilityDelegate) aLambdaS271S0300000_49.l1).a.findViewById(R.id.wx);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        SurfaceHolderCallbackC2276301DwX surfaceHolderCallbackC2276301DwX = new SurfaceHolderCallbackC2276301DwX(it, (FrameLayout) viewFindViewById);
        ((AlsComponentBuilder) aLambdaS271S0300000_49.l2).getClass();
        surfaceHolderCallbackC2276301DwX.afterInit$als_release(jUptimeMillis);
        return surfaceHolderCallbackC2276301DwX;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ActivityCallbackRegisterLogicComponent activityCallbackRegisterLogicComponentLLLIIIIL = ((SCRecordRootScene) aLambdaS271S0300000_49.l1).LLLIIIIL();
        activityCallbackRegisterLogicComponentLLLIIIIL.p = AFLambdaS347S0000000_49.get$arr$(165);
        ((AlsComponentBuilder) aLambdaS271S0300000_49.l2).getClass();
        activityCallbackRegisterLogicComponentLLLIIIIL.afterInit$als_release(jUptimeMillis);
        return activityCallbackRegisterLogicComponentLLLIIIIL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        String aid;
        PoiStreetFeedsState it = (PoiStreetFeedsState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getAwemeList() != null) {
            Iterator<Aweme> it2 = it.getAwemeList().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Aweme next = it2.next();
                Aweme aweme = (Aweme) aLambdaS271S0300000_49.l0;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (TextUtils.equals(aid, next.getAid())) {
                    ((Ref.IntRef) aLambdaS271S0300000_49.l1).element = it.getAwemeList().indexOf(next);
                    break;
                }
            }
            int i = ((Ref.IntRef) aLambdaS271S0300000_49.l1).element;
            if (i >= 0 && i < it.getAwemeList().size()) {
                View view_$_findCachedViewById = ((PoiStreetFeedActivity) aLambdaS271S0300000_49.l2)._$_findCachedViewById(R.id.ox0);
                final Ref.IntRef intRef = (Ref.IntRef) aLambdaS271S0300000_49.l1;
                final FpsRecyclerView fpsRecyclerView = (FpsRecyclerView) view_$_findCachedViewById;
                TimonTransmit.android_view_View_postDelayed(fpsRecyclerView, new Runnable() { // from class: X.0h2S
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (fpsRecyclerView.getLayoutManager() instanceof StaggeredGridLayoutManager) {
                            RecyclerView.LayoutManager layoutManager = fpsRecyclerView.getLayoutManager();
                            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager");
                            ((StaggeredGridLayoutManager) layoutManager).scrollToPositionWithOffset(intRef.element, 0);
                        }
                    }
                }, 200L);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        C2282901EHd c2282901EHd;
        String string;
        String str = (String) obj;
        Pair[] pairArr = (Pair[]) aLambdaS271S0300000_49.l1;
        int length = pairArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            Pair pair = pairArr[i];
            int i3 = i2 + 1;
            TextView textView = (TextView) pair.getFirst();
            C2282901EHd c2282901EHd2 = (C2282901EHd) pair.getSecond();
            c2282901EHd2.LIZIZ.cancel();
            ViewExtensionsKt.makeGone(c2282901EHd2.LIZ);
            Intrinsics.checkNotNull(str);
            Character orNull = StringsKt___StringsKt.getOrNull(str, i2);
            if (orNull != null) {
                string = orNull.toString();
            } else {
                string = null;
            }
            textView.setText(string);
            i++;
            i2 = i3;
        }
        Pair pair2 = (Pair) ArraysKt___ArraysKt.getOrNull((Pair[]) aLambdaS271S0300000_49.l1, str.length());
        if (pair2 != null && (c2282901EHd = (C2282901EHd) pair2.getSecond()) != null) {
            ViewExtensionsKt.LJIIIIZZ(c2282901EHd.LIZ);
            c2282901EHd.LIZIZ.start();
        }
        C2282871EHa<C2282891EHc> c2282871EHa = ((TeenRoundRectEditText) aLambdaS271S0300000_49.l2).c;
        TeenRoundRectEditText$init$3$2$2 property = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.compliance.protection.widgets.TeenRoundRectEditText$init$3$2$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return Boolean.valueOf(((C2282891EHc) obj2).LIZIZ);
            }
        };
        c2282871EHa.getClass();
        Intrinsics.checkNotNullParameter(property, "property");
        Transformations.distinctUntilChanged(Transformations.map(c2282871EHa.LIZ, new ALambdaS933S0100000_49(property, (KProperty1<C0V3H, Object>) 154))).observe((Fragment) aLambdaS271S0300000_49.l0, new C0K4G(new ALambdaS521S0200000_49((Pair[]) aLambdaS271S0300000_49.l1, (Pair<TextView, C2282901EHd>[]) aLambdaS271S0300000_49.l2, (TeenRoundRectEditText) 22)));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$12(kotlin.jvm.internal.ALambdaS271S0300000_49 r9, java.lang.Object r10) {
        /*
            com.ss.android.ugc.aweme.feed.llm.api.LLMWordListResponse r10 = (com.ss.android.ugc.aweme.feed.llm.api.LLMWordListResponse) r10
            if (r10 == 0) goto L80
            java.lang.String r0 = r10.LJJLIIIJLJLI()
            r4 = 1
            if (r0 == 0) goto L1b
            int r0 = r0.length()
            if (r0 == 0) goto L1b
            java.lang.Object r1 = r9.l2
            X.1ETU r1 = (X.C1ETU) r1
            java.lang.String r0 = r10.LJJLIIIJLJLI()
            r1.d = r0
        L1b:
            java.util.List r0 = r10.getWordList()
            java.lang.String r3 = ""
            if (r0 == 0) goto Lb1
            java.lang.Object r6 = r9.l2
            X.1ETU r6 = (X.C1ETU) r6
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r2 = r0.iterator()
        L30:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L4e
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.ugc.aweme.RecWord r0 = (com.ss.ugc.aweme.RecWord) r0
            r6.getClass()
            java.lang.String r0 = r0.text
            if (r0 == 0) goto L30
            int r0 = r0.length()
            if (r0 == 0) goto L30
            r5.add(r1)
            goto L30
        L4e:
            java.lang.Object r8 = r9.l2
            X.1ETU r8 = (X.C1ETU) r8
            java.util.ArrayList r7 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r5, r0)
            r7.<init>(r0)
            java.util.Iterator r6 = r5.iterator()
        L61:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L9e
            java.lang.Object r5 = r6.next()
            com.ss.ugc.aweme.RecWord r5 = (com.ss.ugc.aweme.RecWord) r5
            r8.getClass()
            X.1ETO r2 = new X.1ETO
            java.lang.String r1 = r5.text
            if (r1 != 0) goto L77
            r1 = r3
        L77:
            int r0 = r5.type
            r2.<init>(r1, r0, r4, r5)
            r7.add(r2)
            goto L61
        L80:
            java.lang.Object r0 = r9.l2
            X.1ETU r0 = (X.C1ETU) r0
            X.1ETV r2 = r0.a
            java.lang.Object r1 = r9.l0
            X.1ETe r1 = (X.C2286031ETe) r1
            java.lang.Object r0 = r9.l1
            X.1ETW r0 = (X.C1ETW) r0
            X.C1ETV.LJ(r2, r1, r0)
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r1 = r0.getApplicationContext()
            r0 = 2131827431(0x7f111ae7, float:1.9287774E38)
            com.bytedance.dux.toast.DuxToast.showText(r1, r0)
            goto Le5
        L9e:
            r0 = 3
            kotlin.jvm.internal.AFLambdaS463S0000000_49 r2 = kotlin.jvm.internal.AFLambdaS463S0000000_49.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS463S0000000_49 r2 = (kotlin.jvm.internal.AFLambdaS463S0000000_49) r2
            Y.AComparatorS809S0100000_28 r1 = new Y.AComparatorS809S0100000_28
            r0 = 1
            r1.<init>(r2, r0)
            java.util.List r1 = kotlin.collections.CollectionsKt.sortedWith(r7, r1)
            if (r1 != 0) goto Lb5
        Lb1:
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
        Lb5:
            X.1ETW r2 = new X.1ETW
            java.lang.String r0 = r10.LJJLIIIJLLLLLLLZ()
            if (r0 == 0) goto Lbe
            r3 = r0
        Lbe:
            java.lang.Object r0 = r9.l0
            X.1ETe r0 = (X.C2286031ETe) r0
            int r0 = r0.a
            r2.<init>(r3, r1, r4, r0)
            r2.h = r4
            java.lang.Object r0 = r9.l1
            X.1ETW r0 = (X.C1ETW) r0
            int r0 = r0.a
            java.util.HashSet<java.lang.Integer> r1 = X.C945090aam.LIZIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.remove(r0)
            java.lang.Object r0 = r9.l2
            X.1ETU r0 = (X.C1ETU) r0
            X.1ETV r1 = r0.a
            java.lang.Object r0 = r9.l0
            X.1ETe r0 = (X.C2286031ETe) r0
            X.C1ETV.LJ(r1, r0, r2)
        Le5:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS271S0300000_49.invoke$12(kotlin.jvm.internal.ALambdaS271S0300000_49, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        C2277491DyS c2277491DyS = (C2277491DyS) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("it.currentVolume:");
        sb.append(c2277491DyS.c);
        sb.append(",it.showMusicPanel:");
        sb.append(c2277491DyS.a);
        ALogger.d("FormatLiveMusicChooseDialog", StringBuilderCache.release(sb));
        Float f = c2277491DyS.c;
        if (f != null) {
            ((FormatLiveMusicChooseDialog) aLambdaS271S0300000_49.l0).setCurVolume(Float.valueOf(f.floatValue()));
        }
        List<SingleSong> list = c2277491DyS.d;
        if (list != null) {
            ((FormatLiveMusicChooseDialog) aLambdaS271S0300000_49.l0).setCurSongList(list);
        }
        Boolean bool = c2277491DyS.a;
        if (bool != null) {
            FormatLiveMusicChooseDialog formatLiveMusicChooseDialog = (FormatLiveMusicChooseDialog) aLambdaS271S0300000_49.l0;
            FragmentManager fragmentManager = (FragmentManager) aLambdaS271S0300000_49.l1;
            FormatLiveMusicPanelUI formatLiveMusicPanelUI = (FormatLiveMusicPanelUI) aLambdaS271S0300000_49.l2;
            if (bool.booleanValue()) {
                if (!formatLiveMusicChooseDialog.isShowing() && !formatLiveMusicChooseDialog.isAdded() && fragmentManager != null) {
                    formatLiveMusicChooseDialog.setMusicItemListener(formatLiveMusicPanelUI.getLogic().getMusicItemListener());
                    formatLiveMusicChooseDialog.show(fragmentManager, "FormatLiveMusicChooseDialog");
                    formatLiveMusicPanelUI.mobMusicPanelShow();
                }
            } else if (formatLiveMusicChooseDialog.isShowing() && formatLiveMusicChooseDialog.isAdded()) {
                formatLiveMusicChooseDialog.dismissAllowingStateLoss();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        Integer numValueOf;
        Map map = (Map) obj;
        Intrinsics.checkNotNullParameter(map, "map");
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            int iLLJJJ = ((AsyncCacheExtension) aLambdaS271S0300000_49.l2).LIZIZ.LLJJJ(entry.getKey());
            if (iLLJJJ < ((Integer) aLambdaS271S0300000_49.l1).intValue() || iLLJJJ > ((Integer) aLambdaS271S0300000_49.l0).intValue()) {
                ((AsyncCacheExtension) aLambdaS271S0300000_49.l2).LIZLLL((C2295431EmI) entry.getValue(), true);
                Future<C2295481EmN<RecyclerView.ViewHolder>> future = ((C2295431EmI) entry.getValue()).LJI;
                if (future != null) {
                    ((AsyncCacheExtension) aLambdaS271S0300000_49.l2).LJ.invoke(Integer.valueOf(System.identityHashCode(entry.getKey())), future);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("remove cache - type=");
                RecyclerView.ViewHolder viewHolder = ((C2295431EmI) entry.getValue()).LJFF;
                if (viewHolder != null) {
                    numValueOf = Integer.valueOf(viewHolder.getItemViewType());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(", ");
                sb.append(entry.getValue());
                StringBuilderCache.release(sb);
                it.remove();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        TeamFightTeamInfo teamFightTeamInfoLJIIIIZZ;
        TextView textView = ((TeamFightPKProgressLayout) aLambdaS271S0300000_49.l2).u;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('X');
        sb.append(((ILinkmicTeamfightBonusInfo) aLambdaS271S0300000_49.l0).getCoefficient());
        sb.append(" | ");
        sb.append((Long) obj);
        sb.append('s');
        textView.setText(StringBuilderCache.release(sb));
        UtilityKotlinExtentionsKt.LJIL(((TeamFightPKProgressLayout) aLambdaS271S0300000_49.l2).u);
        int iLJII = C308510BwM.LJII(((TeamFightPKProgressLayout) aLambdaS271S0300000_49.l2).w) + LayoutParamExtensionsKt.LJFF(((TeamFightPKProgressLayout) aLambdaS271S0300000_49.l2).w) + LayoutParamExtensionsKt.LJI(((TeamFightPKProgressLayout) aLambdaS271S0300000_49.l2).w);
        if (((TeamFightPKProgressLayout) aLambdaS271S0300000_49.l2).y.l != C1621630sBy.LIZJ(9.0f) + iLJII) {
            ((TeamFightPKProgressLayout) aLambdaS271S0300000_49.l2).y.LIZIZ(iLJII + C1621630sBy.LIZJ(9.0f));
            ILinkMicTeamFightInfo iLinkMicTeamFightInfo = (ILinkMicTeamFightInfo) aLambdaS271S0300000_49.l1;
            if (iLinkMicTeamFightInfo != null && (teamFightTeamInfoLJIIIIZZ = C308510BwM.LJIIIIZZ(iLinkMicTeamFightInfo)) != null) {
                TeamFightPKProgressLayout teamFightPKProgressLayout = (TeamFightPKProgressLayout) aLambdaS271S0300000_49.l2;
                int score = (int) teamFightTeamInfoLJIIIIZZ.getScore();
                String scoreFuzzy = teamFightTeamInfoLJIIIIZZ.getScoreFuzzy();
                if (scoreFuzzy == null) {
                    scoreFuzzy = "";
                }
                teamFightPKProgressLayout.LJIIIIZZ(score, scoreFuzzy, teamFightTeamInfoLJIIIIZZ.getBonusScore());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        TeamFightTeamInfo teamFightTeamInfoLIZ;
        TextView textView = ((TeamFightPKProgressLayout) aLambdaS271S0300000_49.l2).v;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('X');
        sb.append(((ILinkmicTeamfightBonusInfo) aLambdaS271S0300000_49.l0).getCoefficient());
        sb.append(" | ");
        sb.append((Long) obj);
        sb.append('s');
        textView.setText(StringBuilderCache.release(sb));
        UtilityKotlinExtentionsKt.LJIL(((TeamFightPKProgressLayout) aLambdaS271S0300000_49.l2).v);
        int iLJII = C308510BwM.LJII(((TeamFightPKProgressLayout) aLambdaS271S0300000_49.l2).x) + LayoutParamExtensionsKt.LJFF(((TeamFightPKProgressLayout) aLambdaS271S0300000_49.l2).x) + LayoutParamExtensionsKt.LJI(((TeamFightPKProgressLayout) aLambdaS271S0300000_49.l2).x);
        if (((TeamFightPKProgressLayout) aLambdaS271S0300000_49.l2).y.f5957m != C1621630sBy.LIZJ(9.0f) + iLJII) {
            ((TeamFightPKProgressLayout) aLambdaS271S0300000_49.l2).y.LIZJ(iLJII + C1621630sBy.LIZJ(9.0f));
            ILinkMicTeamFightInfo iLinkMicTeamFightInfo = (ILinkMicTeamFightInfo) aLambdaS271S0300000_49.l1;
            if (iLinkMicTeamFightInfo != null && (teamFightTeamInfoLIZ = C308510BwM.LIZ(iLinkMicTeamFightInfo)) != null) {
                TeamFightPKProgressLayout teamFightPKProgressLayout = (TeamFightPKProgressLayout) aLambdaS271S0300000_49.l2;
                int score = (int) teamFightTeamInfoLIZ.getScore();
                String scoreFuzzy = teamFightTeamInfoLIZ.getScoreFuzzy();
                if (scoreFuzzy == null) {
                    scoreFuzzy = "";
                }
                teamFightPKProgressLayout.LJIIIZ(score, scoreFuzzy, teamFightTeamInfoLIZ.getBonusScore());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r4v15, types: [X.1E0U, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6, types: [X.1E0a, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS271S0300000_49 aLambdaS271S0300000_49, Object obj) {
        long currentPosition;
        long duration;
        InterfaceC20180213qv videoInfoProvider;
        InterfaceC20180213qv videoInfoProvider2;
        FormatLiveMessageServiceLogic formatLiveMessageServiceLogic;
        long currentPosition2;
        InterfaceC20180213qv videoInfoProvider3;
        final Integer num = (Integer) obj;
        if (num.intValue() >= 0 && !((FormatV2SwitchStreamStrategy) aLambdaS271S0300000_49.l2).LIZJ.contains(num) && (formatLiveMessageServiceLogic = (FormatLiveMessageServiceLogic) aLambdaS271S0300000_49.l0) != null) {
            Intrinsics.checkNotNull(num);
            int iIntValue = num.intValue();
            InterfaceC1662260tFV interfaceC1662260tFV = (InterfaceC1662260tFV) aLambdaS271S0300000_49.l1;
            if (interfaceC1662260tFV != null && (videoInfoProvider3 = interfaceC1662260tFV.getVideoInfoProvider()) != null) {
                currentPosition2 = videoInfoProvider3.getCurrentPosition();
            } else {
                currentPosition2 = 0;
            }
            final FormatV2SwitchStreamStrategy formatV2SwitchStreamStrategy = (FormatV2SwitchStreamStrategy) aLambdaS271S0300000_49.l2;
            C0P9F c0p9f = new C0P9F() { // from class: X.1E0K
                @Override // X.C0P9F
                public final void onSuccess(long j) {
                    formatV2SwitchStreamStrategy.LIZJ.add(num);
                    FormatUtil.LJIIZILJ("上报直播进度成功");
                }

                @Override // X.C0P9F
                public final void LIZ(int i, long j, String str) {
                    FormatUtil.LJIIZILJ("上报直播进度失败");
                }
            };
            ?? r4 = new Object() { // from class: X.1E0U

                @SerializedName("timestamp_ms")
                public long LIZ;

                @SerializedName("timeline_index")
                public int LIZIZ;

                public final void LIZ(int i) {
                    this.LIZIZ = i;
                }

                public final void LIZIZ(long j) {
                    this.LIZ = j;
                }
            };
            r4.LIZIZ(currentPosition2);
            r4.LIZ(iIntValue);
            C2278441Dzz c2278441Dzz = new C2278441Dzz(LiveMsgType.LiveMsgType_ReportLiveVideoProgressReq.getType(), FormatExtensionKtKt.toJSONString(r4), formatLiveMessageServiceLogic.LJIJI(), null, System.currentTimeMillis());
            InterfaceC2278411Dzw interfaceC2278411DzwLJIIZILJ = formatLiveMessageServiceLogic.LJIIZILJ();
            if (interfaceC2278411DzwLJIIZILJ != null) {
                interfaceC2278411DzwLJIIZILJ.sendMessage(FormatExtensionKtKt.toJSONString(c2278441Dzz), c0p9f);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("send video process message ");
            sb.append(FormatExtensionKtKt.toJSONString(c2278441Dzz));
            ALogger.i("FormatLiveMessageServiceLogic", StringBuilderCache.release(sb));
            TransmitHandler transmitHandler = FormatUtil.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("切片");
            sb2.append(iIntValue);
            sb2.append("开始播放了，进度为");
            sb2.append(currentPosition2);
            FormatUtil.LJIIZILJ(StringBuilderCache.release(sb2));
        }
        if (C1408840mel.LIZ.getValue().booleanValue()) {
            InterfaceC1662260tFV interfaceC1662260tFV2 = (InterfaceC1662260tFV) aLambdaS271S0300000_49.l1;
            if (interfaceC1662260tFV2 != null && (videoInfoProvider2 = interfaceC1662260tFV2.getVideoInfoProvider()) != null) {
                currentPosition = videoInfoProvider2.getCurrentPosition();
            } else {
                currentPosition = 0;
            }
            InterfaceC1662260tFV interfaceC1662260tFV3 = (InterfaceC1662260tFV) aLambdaS271S0300000_49.l1;
            if (interfaceC1662260tFV3 != null && (videoInfoProvider = interfaceC1662260tFV3.getVideoInfoProvider()) != null) {
                duration = videoInfoProvider.getDuration();
            } else {
                duration = 0;
            }
            long j = duration - currentPosition;
            if (currentPosition > 0 && duration > 0 && j <= PageSessionHandleDelay.DEFAULT && !((FormatV2SwitchStreamStrategy) aLambdaS271S0300000_49.l2).LIZLLL) {
                FormatLiveMessageServiceLogic formatLiveMessageServiceLogic2 = (FormatLiveMessageServiceLogic) aLambdaS271S0300000_49.l0;
                if (formatLiveMessageServiceLogic2 != null) {
                    ?? r42 = new Object() { // from class: X.1E0a

                        @SerializedName("remaining_time_ms")
                        public long LIZ;

                        public final void LIZ(long j2) {
                            this.LIZ = j2;
                        }
                    };
                    r42.LIZ(j);
                    C2278441Dzz c2278441Dzz2 = new C2278441Dzz(LiveMsgType.LiveMsgType_OfflineVideoPlayProgress.getType(), FormatExtensionKtKt.toJSONString(r42), formatLiveMessageServiceLogic2.LJIJI(), null, System.currentTimeMillis());
                    InterfaceC2278411Dzw interfaceC2278411DzwLJIIZILJ2 = formatLiveMessageServiceLogic2.LJIIZILJ();
                    if (interfaceC2278411DzwLJIIZILJ2 != null) {
                        interfaceC2278411DzwLJIIZILJ2.sendMessage(FormatExtensionKtKt.toJSONString(c2278441Dzz2), null);
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("send video finish process message ");
                    sb3.append(FormatExtensionKtKt.toJSONString(c2278441Dzz2));
                    ALogger.i("FormatLiveMessageServiceLogic", StringBuilderCache.release(sb3));
                    TransmitHandler transmitHandler2 = FormatUtil.LIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("切片还有");
                    sb4.append(j);
                    sb4.append(" 毫秒就结束播放了");
                    FormatUtil.LJIIZILJ(StringBuilderCache.release(sb4));
                }
                ((FormatV2SwitchStreamStrategy) aLambdaS271S0300000_49.l2).LIZLLL = true;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS271S0300000_49(Pair[] pairArr, Pair<TextView, C2282901EHd>[] pairArr2, TeenRoundRectEditText teenRoundRectEditText, Fragment fragment) {
        super(1);
        this.$t = fragment;
        this.l1 = pairArr;
        this.l2 = pairArr2;
        this.l0 = teenRoundRectEditText;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS271S0300000_49(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, C730500SeL c730500SeL, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = c730500SeL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS271S0300000_49(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, SolidImagesPublishRootScene solidImagesPublishRootScene, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = solidImagesPublishRootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS271S0300000_49(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, SCRecordPageAbilityDelegate sCRecordPageAbilityDelegate, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = sCRecordPageAbilityDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS271S0300000_49(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, SingleVideoPublishRootScene singleVideoPublishRootScene, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = singleVideoPublishRootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS271S0300000_49(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, ChapterPlayerContainerScene chapterPlayerContainerScene, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = chapterPlayerContainerScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS271S0300000_49(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, C1897800zNP c1897800zNP, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = c1897800zNP;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS271S0300000_49(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, ChapterParentScene chapterParentScene, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = chapterParentScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS271S0300000_49(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, SlidesPublishRootScene slidesPublishRootScene, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = slidesPublishRootScene;
    }
}

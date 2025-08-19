package kotlin.jvm.internal;

import X.C0GW1;
import X.C0T5O;
import X.C0TEJ;
import X.C0UOA;
import X.C1386490m4i;
import X.C161B;
import X.C1683206bj;
import X.C1I4R;
import X.C1I5Z;
import X.C20453114tq;
import X.C2305671F6s;
import X.C2370141HjV;
import X.C2377351Hv8;
import X.C2377401HvD;
import X.C2377411HvE;
import X.C2377421HvF;
import X.C2377441HvH;
import X.C2377451HvI;
import X.C2381281I3n;
import X.C2385691IKm;
import X.C407600Frn;
import X.C443301hE;
import X.C745500T6b;
import X.C769730U1g;
import X.C769950U2c;
import X.C950360ajH;
import X.C950860ak5;
import X.C950870ak6;
import X.InterfaceC2370191Hja;
import Y.AConsumerS139S0100000_52;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.android.live.base.model.message.IChannelLinkerLinkedListChangeContent;
import com.bytedance.android.live.base.model.message.ILinkChannelMessage;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.wrds.ChannelRoomLinkSyncData;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBubbleManager;
import com.bytedance.android.livesdk.log.ContextTraceLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.condition.base.ConditionConstant$ConditionType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.salamander.anniex.SLAnnieXMonitor;
import com.bytedance.salamander.anniex.SLEndToEndStage;
import com.bytedance.salamander.anniex.SLEndToEndStatus;
import com.bytedance.salamander.anniex.SLEventType;
import com.bytedance.wave.core.DispatchPath;
import com.bytedance.wave.core.WaveNet;
import com.bytedance.wave.core.WaveNetKt;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.ui.NearbyUgcDetailBottomPresenter;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.goods.GoodsMessageCardHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.goods.GoodsShareCardHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.poi.PoiMessageCardHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.poi.ShareCardResponse;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.jingxuan.JingXuanVideoPublishRoot;
import com.ss.android.ugc.aweme.poi.model.NearbyHotRankPoiStruct;
import com.ss.android.ugc.aweme.poi.model.RankInfoStruct;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.actionbar.ActionBarComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar.BottomBarComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar.CustomBottomBarComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar.group.BottomBarGroupComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.horizontalhashtag.HorizontalHashTagComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.publishprogress.PublishProgressComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.settingslist.v2.SettingsListV2Component;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditorextra.TitleEditorExtraComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.ImagesPublishRootScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.SingleVideoPublishRootScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.SlidesPublishRootScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.SolidImagesPublishRootScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.SolidSingleVideoPublishRootScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.SolidSlidesPublishRootScene;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.xiaomi.push.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes49.dex */
public class ALambdaS274S0300000_52 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS274S0300000_52(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, ImagesPublishRootScene imagesPublishRootScene, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = imagesPublishRootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS274S0300000_52(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, SingleVideoPublishRootScene singleVideoPublishRootScene, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = singleVideoPublishRootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS274S0300000_52(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, SlidesPublishRootScene slidesPublishRootScene, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = slidesPublishRootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS274S0300000_52(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, SolidImagesPublishRootScene solidImagesPublishRootScene, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = solidImagesPublishRootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS274S0300000_52(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, SolidSingleVideoPublishRootScene solidSingleVideoPublishRootScene, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = solidSingleVideoPublishRootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS274S0300000_52(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, SolidSlidesPublishRootScene solidSlidesPublishRootScene, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = solidSlidesPublishRootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS274S0300000_52(C1I5Z c1i5z, IChannelLinkerLinkedListChangeContent iChannelLinkerLinkedListChangeContent, ILinkChannelMessage iLinkChannelMessage, int i) {
        super(1);
        this.$t = i;
        this.l2 = c1i5z;
        this.l0 = iChannelLinkerLinkedListChangeContent;
        this.l1 = iLinkChannelMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS274S0300000_52(SLAnnieXMonitor sLAnnieXMonitor, SLEndToEndStage sLEndToEndStage, SLEndToEndStatus sLEndToEndStatus, int i) {
        super(1);
        this.$t = i;
        this.l2 = sLAnnieXMonitor;
        this.l0 = sLEndToEndStage;
        this.l1 = sLEndToEndStatus;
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
            case 50:
                return invoke$50(this, obj);
            case 51:
                return invoke$51(this, obj);
            case 52:
                return invoke$52(this, obj);
            case 53:
                return invoke$53(this, obj);
            case 54:
                return invoke$54(this, obj);
            case 55:
                return invoke$55(this, obj);
            case 56:
                return invoke$56(this, obj);
            case 57:
                return invoke$57(this, obj);
            case 58:
                return invoke$58(this, obj);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj);
            case 60:
                return invoke$60(this, obj);
            case 61:
                return invoke$61(this, obj);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj);
            case 64:
                return invoke$64(this, obj);
            case 65:
                return invoke$65(this, obj);
            case 66:
                return invoke$66(this, obj);
            case 67:
                return invoke$67(this, obj);
            case 68:
                return invoke$68(this, obj);
            case 69:
                return invoke$69(this, obj);
            case 70:
                return invoke$70(this, obj);
            case 71:
                return invoke$71(this, obj);
            case 72:
                return invoke$72(this, obj);
            case 73:
                return invoke$73(this, obj);
            case 74:
                return invoke$74(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ((C1I5Z) aLambdaS274S0300000_52.l2).LIZ(((IChannelLinkerLinkedListChangeContent) aLambdaS274S0300000_52.l0).getVersion(), ((ILinkChannelMessage) aLambdaS274S0300000_52.l1).getMessageId(), ((ChannelRoomLinkSyncData) obj).getChannelLinkUsers());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ActionBarComponent actionBarComponent = new ActionBarComponent((JingXuanVideoPublishRoot) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        actionBarComponent.afterInit$als_release(jUptimeMillis);
        return actionBarComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        PublishProgressComponent publishProgressComponent = new PublishProgressComponent((JingXuanVideoPublishRoot) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        publishProgressComponent.afterInit$als_release(jUptimeMillis);
        return publishProgressComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        HorizontalHashTagComponent horizontalHashTagComponent = new HorizontalHashTagComponent((JingXuanVideoPublishRoot) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        horizontalHashTagComponent.afterInit$als_release(jUptimeMillis);
        return horizontalHashTagComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        BottomBarComponent bottomBarComponent = new BottomBarComponent((JingXuanVideoPublishRoot) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        bottomBarComponent.afterInit$als_release(jUptimeMillis);
        return bottomBarComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0TEJ c0tej = new C0TEJ((JingXuanVideoPublishRoot) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        c0tej.afterInit$als_release(jUptimeMillis);
        return c0tej;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        TitleEditorExtraComponent titleEditorExtraComponent = new TitleEditorExtraComponent((JingXuanVideoPublishRoot) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        titleEditorExtraComponent.afterInit$als_release(jUptimeMillis);
        return titleEditorExtraComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        BottomBarGroupComponent bottomBarGroupComponent = new BottomBarGroupComponent((JingXuanVideoPublishRoot) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        bottomBarGroupComponent.afterInit$als_release(jUptimeMillis);
        return bottomBarGroupComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ActionBarComponent actionBarComponent = new ActionBarComponent((ImagesPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        actionBarComponent.afterInit$als_release(jUptimeMillis);
        return actionBarComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        HorizontalHashTagComponent horizontalHashTagComponent = new HorizontalHashTagComponent((ImagesPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        horizontalHashTagComponent.afterInit$als_release(jUptimeMillis);
        return horizontalHashTagComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        BottomBarComponent bottomBarComponent = new BottomBarComponent((ImagesPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        bottomBarComponent.afterInit$als_release(jUptimeMillis);
        return bottomBarComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0TEJ c0tej = new C0TEJ((ImagesPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        c0tej.afterInit$als_release(jUptimeMillis);
        return c0tej;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        BottomBarGroupComponent bottomBarGroupComponent = new BottomBarGroupComponent((ImagesPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        bottomBarGroupComponent.afterInit$als_release(jUptimeMillis);
        return bottomBarGroupComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C769950U2c c769950U2c = new C769950U2c((SingleVideoPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        c769950U2c.afterInit$als_release(jUptimeMillis);
        return c769950U2c;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C769730U1g c769730U1g = new C769730U1g(it, (SingleVideoPublishRootScene) aLambdaS274S0300000_52.l1);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        c769730U1g.afterInit$als_release(jUptimeMillis);
        return c769730U1g;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ActionBarComponent actionBarComponent = new ActionBarComponent((SingleVideoPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        actionBarComponent.afterInit$als_release(jUptimeMillis);
        return actionBarComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        TitleEditorComponent titleEditorComponent = new TitleEditorComponent((SingleVideoPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        titleEditorComponent.afterInit$als_release(jUptimeMillis);
        return titleEditorComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        HorizontalHashTagComponent horizontalHashTagComponent = new HorizontalHashTagComponent((SingleVideoPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        horizontalHashTagComponent.afterInit$als_release(jUptimeMillis);
        return horizontalHashTagComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        SettingsListV2Component settingsListV2Component = new SettingsListV2Component((SingleVideoPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        settingsListV2Component.afterInit$als_release(jUptimeMillis);
        return settingsListV2Component;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        SettingsListV2Component settingsListV2Component = new SettingsListV2Component((SingleVideoPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        settingsListV2Component.afterInit$als_release(jUptimeMillis);
        return settingsListV2Component;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        BottomBarComponent bottomBarComponent = new BottomBarComponent((SingleVideoPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        bottomBarComponent.afterInit$als_release(jUptimeMillis);
        return bottomBarComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0TEJ c0tej = new C0TEJ((SingleVideoPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        c0tej.afterInit$als_release(jUptimeMillis);
        return c0tej;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        TitleEditorExtraComponent titleEditorExtraComponent = new TitleEditorExtraComponent((SingleVideoPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        titleEditorExtraComponent.afterInit$als_release(jUptimeMillis);
        return titleEditorExtraComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        BottomBarGroupComponent bottomBarGroupComponent = new BottomBarGroupComponent((SingleVideoPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        bottomBarGroupComponent.afterInit$als_release(jUptimeMillis);
        return bottomBarGroupComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C769730U1g c769730U1g = new C769730U1g(it, (SlidesPublishRootScene) aLambdaS274S0300000_52.l1);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        c769730U1g.afterInit$als_release(jUptimeMillis);
        return c769730U1g;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C769950U2c c769950U2c = new C769950U2c((SlidesPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        c769950U2c.afterInit$als_release(jUptimeMillis);
        return c769950U2c;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ActionBarComponent actionBarComponent = new ActionBarComponent((SlidesPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        actionBarComponent.afterInit$als_release(jUptimeMillis);
        return actionBarComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        TitleEditorComponent titleEditorComponent = new TitleEditorComponent((SlidesPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        titleEditorComponent.afterInit$als_release(jUptimeMillis);
        return titleEditorComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        HorizontalHashTagComponent horizontalHashTagComponent = new HorizontalHashTagComponent((SlidesPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        horizontalHashTagComponent.afterInit$als_release(jUptimeMillis);
        return horizontalHashTagComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        SettingsListV2Component settingsListV2Component = new SettingsListV2Component((SlidesPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        settingsListV2Component.afterInit$als_release(jUptimeMillis);
        return settingsListV2Component;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        SettingsListV2Component settingsListV2Component = new SettingsListV2Component((SlidesPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        settingsListV2Component.afterInit$als_release(jUptimeMillis);
        return settingsListV2Component;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        BottomBarComponent bottomBarComponent = new BottomBarComponent((SlidesPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        bottomBarComponent.afterInit$als_release(jUptimeMillis);
        return bottomBarComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0TEJ c0tej = new C0TEJ((SlidesPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        c0tej.afterInit$als_release(jUptimeMillis);
        return c0tej;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        TitleEditorExtraComponent titleEditorExtraComponent = new TitleEditorExtraComponent((SlidesPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        titleEditorExtraComponent.afterInit$als_release(jUptimeMillis);
        return titleEditorExtraComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        BottomBarGroupComponent bottomBarGroupComponent = new BottomBarGroupComponent((SlidesPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        bottomBarGroupComponent.afterInit$als_release(jUptimeMillis);
        return bottomBarGroupComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C1386490m4i c1386490m4i = new C1386490m4i((SolidImagesPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        c1386490m4i.afterInit$als_release(jUptimeMillis);
        return c1386490m4i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        CustomBottomBarComponent customBottomBarComponent = new CustomBottomBarComponent((SolidImagesPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        customBottomBarComponent.afterInit$als_release(jUptimeMillis);
        return customBottomBarComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        BottomBarComponent bottomBarComponent = new BottomBarComponent((SolidImagesPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        bottomBarComponent.afterInit$als_release(jUptimeMillis);
        return bottomBarComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0TEJ c0tej = new C0TEJ((SolidImagesPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        c0tej.afterInit$als_release(jUptimeMillis);
        return c0tej;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ActionBarComponent actionBarComponent = new ActionBarComponent((SolidImagesPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        actionBarComponent.afterInit$als_release(jUptimeMillis);
        return actionBarComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        HorizontalHashTagComponent horizontalHashTagComponent = new HorizontalHashTagComponent((SolidImagesPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        horizontalHashTagComponent.afterInit$als_release(jUptimeMillis);
        return horizontalHashTagComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        BottomBarGroupComponent bottomBarGroupComponent = new BottomBarGroupComponent((SolidImagesPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        bottomBarGroupComponent.afterInit$als_release(jUptimeMillis);
        return bottomBarGroupComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C769730U1g c769730U1g = new C769730U1g(it, (SolidSingleVideoPublishRootScene) aLambdaS274S0300000_52.l1);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        c769730U1g.afterInit$als_release(jUptimeMillis);
        return c769730U1g;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C769950U2c c769950U2c = new C769950U2c((SolidSingleVideoPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        c769950U2c.afterInit$als_release(jUptimeMillis);
        return c769950U2c;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C1386490m4i c1386490m4i = new C1386490m4i((SolidSingleVideoPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        c1386490m4i.afterInit$als_release(jUptimeMillis);
        return c1386490m4i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        CustomBottomBarComponent customBottomBarComponent = new CustomBottomBarComponent((SolidSingleVideoPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        customBottomBarComponent.afterInit$als_release(jUptimeMillis);
        return customBottomBarComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        BottomBarComponent bottomBarComponent = new BottomBarComponent((SolidSingleVideoPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        bottomBarComponent.afterInit$als_release(jUptimeMillis);
        return bottomBarComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0TEJ c0tej = new C0TEJ((SolidSingleVideoPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        c0tej.afterInit$als_release(jUptimeMillis);
        return c0tej;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ActionBarComponent actionBarComponent = new ActionBarComponent((SolidSingleVideoPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        actionBarComponent.afterInit$als_release(jUptimeMillis);
        return actionBarComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        TitleEditorComponent titleEditorComponent = new TitleEditorComponent((SolidSingleVideoPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        titleEditorComponent.afterInit$als_release(jUptimeMillis);
        return titleEditorComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        TitleEditorExtraComponent titleEditorExtraComponent = new TitleEditorExtraComponent((SolidSingleVideoPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        titleEditorExtraComponent.afterInit$als_release(jUptimeMillis);
        return titleEditorExtraComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        HorizontalHashTagComponent horizontalHashTagComponent = new HorizontalHashTagComponent((SolidSingleVideoPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        horizontalHashTagComponent.afterInit$als_release(jUptimeMillis);
        return horizontalHashTagComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        SettingsListV2Component settingsListV2Component = new SettingsListV2Component((SolidSingleVideoPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        settingsListV2Component.afterInit$als_release(jUptimeMillis);
        return settingsListV2Component;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        BottomBarGroupComponent bottomBarGroupComponent = new BottomBarGroupComponent((SolidSingleVideoPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        bottomBarGroupComponent.afterInit$als_release(jUptimeMillis);
        return bottomBarGroupComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C769730U1g c769730U1g = new C769730U1g(it, (SolidSlidesPublishRootScene) aLambdaS274S0300000_52.l1);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        c769730U1g.afterInit$als_release(jUptimeMillis);
        return c769730U1g;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C769950U2c c769950U2c = new C769950U2c((SolidSlidesPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        c769950U2c.afterInit$als_release(jUptimeMillis);
        return c769950U2c;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C1386490m4i c1386490m4i = new C1386490m4i((SolidSlidesPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        c1386490m4i.afterInit$als_release(jUptimeMillis);
        return c1386490m4i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        CustomBottomBarComponent customBottomBarComponent = new CustomBottomBarComponent((SolidSlidesPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        customBottomBarComponent.afterInit$als_release(jUptimeMillis);
        return customBottomBarComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        BottomBarComponent bottomBarComponent = new BottomBarComponent((SolidSlidesPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        bottomBarComponent.afterInit$als_release(jUptimeMillis);
        return bottomBarComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0TEJ c0tej = new C0TEJ((SolidSlidesPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        c0tej.afterInit$als_release(jUptimeMillis);
        return c0tej;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ActionBarComponent actionBarComponent = new ActionBarComponent((SolidSlidesPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        actionBarComponent.afterInit$als_release(jUptimeMillis);
        return actionBarComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        TitleEditorComponent titleEditorComponent = new TitleEditorComponent((SolidSlidesPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        titleEditorComponent.afterInit$als_release(jUptimeMillis);
        return titleEditorComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        TitleEditorExtraComponent titleEditorExtraComponent = new TitleEditorExtraComponent((SolidSlidesPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        titleEditorExtraComponent.afterInit$als_release(jUptimeMillis);
        return titleEditorExtraComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        HorizontalHashTagComponent horizontalHashTagComponent = new HorizontalHashTagComponent((SolidSlidesPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        horizontalHashTagComponent.afterInit$als_release(jUptimeMillis);
        return horizontalHashTagComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        SettingsListV2Component settingsListV2Component = new SettingsListV2Component((SolidSlidesPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        settingsListV2Component.afterInit$als_release(jUptimeMillis);
        return settingsListV2Component;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        BottomBarGroupComponent bottomBarGroupComponent = new BottomBarGroupComponent((SolidSlidesPublishRootScene) aLambdaS274S0300000_52.l1, it);
        ((AlsComponentBuilder) aLambdaS274S0300000_52.l2).getClass();
        bottomBarGroupComponent.afterInit$als_release(jUptimeMillis);
        return bottomBarGroupComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ((C1I5Z) aLambdaS274S0300000_52.l2).LIZ(((IChannelLinkerLinkedListChangeContent) aLambdaS274S0300000_52.l0).getVersion(), ((ILinkChannelMessage) aLambdaS274S0300000_52.l1).getMessageId(), ((IChannelLinkerLinkedListChangeContent) aLambdaS274S0300000_52.l0).getChannelLinkmicUserList());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ((Boolean) obj).booleanValue();
        if (!C2377451HvI.LIZIZ()) {
            SLAnnieXMonitor sLAnnieXMonitor = (SLAnnieXMonitor) aLambdaS274S0300000_52.l2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("collectEndToEndInfo: performanceAndE2ESwitch is disabled. session_id:");
            sb.append(((SLAnnieXMonitor) aLambdaS274S0300000_52.l2).LIZ.LJ);
            String strRelease = StringBuilderCache.release(sb);
            sLAnnieXMonitor.getClass();
            SLAnnieXMonitor.LJIIIIZZ(strRelease);
            return null;
        }
        if (!C2377451HvI.LIZ(SLEventType.END_TO_END, ((SLAnnieXMonitor) aLambdaS274S0300000_52.l2).LIZLLL)) {
            SLAnnieXMonitor sLAnnieXMonitor2 = (SLAnnieXMonitor) aLambdaS274S0300000_52.l2;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("collectEndToEndInfo: monitor is disabled. session_id:");
            sb2.append(((SLAnnieXMonitor) aLambdaS274S0300000_52.l2).LIZ.LJ);
            String strRelease2 = StringBuilderCache.release(sb2);
            sLAnnieXMonitor2.getClass();
            SLAnnieXMonitor.LJIIIIZZ(strRelease2);
            return null;
        }
        ((SLAnnieXMonitor) aLambdaS274S0300000_52.l2).LJIIIZ((SLEndToEndStage) aLambdaS274S0300000_52.l0, (SLEndToEndStatus) aLambdaS274S0300000_52.l1, null, null, null);
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        C0T5O it = (C0T5O) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        WaveNode waveNode = WaveNode.this;
        C2381281I3n c2381281I3n = waveNode.LIZ;
        C745500T6b c745500T6b = new C745500T6b(waveNode.LJFF, it, aLambdaS274S0300000_52.l1);
        DispatchPath dispatchPath = (DispatchPath) aLambdaS274S0300000_52.l0;
        c2381281I3n.getClass();
        Intrinsics.checkNotNullParameter(dispatchPath, "dispatchPath");
        WaveNet waveNet = c2381281I3n.LIZJ;
        if (waveNet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("net");
        }
        waveNet.LJI(c745500T6b);
        int i = C1I4R.LIZ[dispatchPath.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 4) {
                    Iterator<WaveNode> it2 = c2381281I3n.LIZIZ.iterator();
                    while (it2.hasNext()) {
                        it2.next().LIZLLL(c745500T6b.LIZJ);
                    }
                }
            } else {
                WaveNet waveNet2 = c2381281I3n.LIZJ;
                if (waveNet2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("net");
                }
                waveNet2.LJIIIIZZ(new ALambdaS936S0100000_52(c745500T6b, 90), true);
            }
        } else {
            WaveNet waveNet3 = c2381281I3n.LIZJ;
            if (waveNet3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("net");
            }
            WaveNetKt.LIZIZ(waveNet3, new ALambdaS936S0100000_52(c745500T6b, 89));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        String extra;
        String rankScheme;
        Context contextP;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RankInfoStruct rankInfo = ((NearbyHotRankPoiStruct) aLambdaS274S0300000_52.l1).getRankInfo();
        if (rankInfo != null && (rankScheme = rankInfo.getRankScheme()) != null && (contextP = ((NearbyUgcDetailBottomPresenter) aLambdaS274S0300000_52.l2).getFeedContext().getContextP()) != null) {
            SmartRouter.buildRoute(contextP, rankScheme).open();
        }
        String enterFrom = ((NearbyUgcDetailBottomPresenter) aLambdaS274S0300000_52.l2).getFeedParam().getEnterFrom();
        Intrinsics.checkNotNullExpressionValue(enterFrom, "getEnterFrom(...)");
        NearbyHotRankPoiStruct nearbyHotRankPoiStructLIZIZ = C161B.LIZIZ((Aweme) aLambdaS274S0300000_52.l0);
        if (nearbyHotRankPoiStructLIZIZ != null) {
            extra = nearbyHotRankPoiStructLIZIZ.getExtra();
        } else {
            extra = null;
        }
        C443301hE.LIZ(enterFrom, "all_checkin_location", extra);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ToolbarBubbleManager.BubbleInfo.State state = (ToolbarBubbleManager.BubbleInfo.State) obj;
        ContextTraceLogger contextTraceLogger = ((ToolbarBubbleManager) aLambdaS274S0300000_52.l2).e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((ToolbarBubbleManager.BubbleInfo) aLambdaS274S0300000_52.l1).LJFF);
        sb.append(' ');
        sb.append(((ToolbarBubbleManager.BubbleInfo) aLambdaS274S0300000_52.l1).LJII.c);
        contextTraceLogger.i(StringBuilderCache.release(sb));
        if (state != null) {
            int i = C2370141HjV.LIZ[state.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ((Ref.BooleanRef) aLambdaS274S0300000_52.l0).element = true;
                        RxBus.LIZJ().LIZ(new C1683206bj(ConditionConstant$ConditionType.SHOW_BUBBLE));
                        Iterator it = ((ArrayList) ((ToolbarBubbleManager) aLambdaS274S0300000_52.l2).c).iterator();
                        while (it.hasNext()) {
                            ((InterfaceC2370191Hja) it.next()).LIZ();
                        }
                    }
                } else {
                    Observable<Long> observableTimer = Observable.timer(10L, TimeUnit.SECONDS);
                    Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
                    Observable observableLJ = RxUtilKt.LJ(observableTimer);
                    PropertyOwner propertyOwner = ((ToolbarBubbleManager.BubbleInfo) aLambdaS274S0300000_52.l1).LJII;
                    final AFLambdaS412S0000000_52 aFLambdaS412S0000000_52 = AFLambdaS412S0000000_52.get$arr$(8);
                    RxUtilKt.LIZIZ(observableLJ.takeUntil(propertyOwner.filter(new Predicate(aFLambdaS412S0000000_52) { // from class: X.1Hjb
                        public final /* synthetic */ Function1 a;

                        {
                            Intrinsics.checkNotNullParameter(aFLambdaS412S0000000_52, "function");
                            this.a = aFLambdaS412S0000000_52;
                        }

                        @Override // io.reactivex.functions.Predicate
                        public final /* synthetic */ boolean test(Object obj2) {
                            return ((Boolean) this.a.invoke(obj2)).booleanValue();
                        }
                    })).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS936S0100000_52((ToolbarBubbleManager.BubbleInfo) aLambdaS274S0300000_52.l1, (ToolbarBubbleManager.BubbleInfo<Object>) 65), 12)), ((ToolbarBubbleManager) aLambdaS274S0300000_52.l2).a);
                }
            } else {
                ((ToolbarBubbleManager) aLambdaS274S0300000_52.l2).b.remove((ToolbarBubbleManager.BubbleInfo) aLambdaS274S0300000_52.l1);
                if (((Ref.BooleanRef) aLambdaS274S0300000_52.l0).element) {
                    Iterator it2 = ((ArrayList) ((ToolbarBubbleManager) aLambdaS274S0300000_52.l2).c).iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC2370191Hja) it2.next()).LIZIZ();
                    }
                }
                ((ToolbarBubbleManager) aLambdaS274S0300000_52.l2).Yk1();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        Integer numLIZIZ;
        Integer numLIZIZ2;
        List<C2385691IKm> listLIZ;
        ShareCardResponse shareCardResponse = (ShareCardResponse) obj;
        C407600Frn c407600FrnLJJLIIIJLJLI = shareCardResponse.LJJLIIIJLJLI();
        if (c407600FrnLJJLIIIJLJLI != null && (numLIZIZ2 = c407600FrnLJJLIIIJLJLI.LIZIZ()) != null && numLIZIZ2.intValue() == 0) {
            C407600Frn c407600FrnLJJLIIIJLJLI2 = shareCardResponse.LJJLIIIJLJLI();
            if (c407600FrnLJJLIIIJLJLI2 != null && (listLIZ = c407600FrnLJJLIIIJLJLI2.LIZ()) != null) {
                List<Message> list = (List) aLambdaS274S0300000_52.l0;
                GoodsMessageCardHandler goodsMessageCardHandler = (GoodsMessageCardHandler) aLambdaS274S0300000_52.l2;
                List list2 = (List) aLambdaS274S0300000_52.l1;
                for (C2385691IKm c2385691IKm : listLIZ) {
                    for (Message message : list) {
                        goodsMessageCardHandler.getClass();
                        if (Intrinsics.areEqual(GoodsMessageCardHandler.LJIILL(message), String.valueOf(c2385691IKm.LIZIZ()))) {
                            list2.add(new C20453114tq(goodsMessageCardHandler, message, c2385691IKm, true, 0L, 56));
                        }
                    }
                }
            }
            ((GoodsMessageCardHandler) aLambdaS274S0300000_52.l2).LJIILJJIL((List) aLambdaS274S0300000_52.l1);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((GoodsMessageCardHandler) aLambdaS274S0300000_52.l2).LIZLLL);
            sb.append(" responsecode ");
            C407600Frn c407600FrnLJJLIIIJLJLI3 = shareCardResponse.LJJLIIIJLJLI();
            if (c407600FrnLJJLIIIJLJLI3 != null) {
                numLIZIZ = c407600FrnLJJLIIIJLJLI3.LIZIZ();
            } else {
                numLIZIZ = null;
            }
            sb.append(numLIZIZ);
            sb.append(' ');
            IMLog.i(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        Integer numLIZIZ;
        Integer numLIZIZ2;
        List<C2385691IKm> listLIZ;
        ShareCardResponse shareCardResponse = (ShareCardResponse) obj;
        C407600Frn c407600FrnLJJLIIIJLJLI = shareCardResponse.LJJLIIIJLJLI();
        if (c407600FrnLJJLIIIJLJLI != null && (numLIZIZ2 = c407600FrnLJJLIIIJLJLI.LIZIZ()) != null && numLIZIZ2.intValue() == 0) {
            C407600Frn c407600FrnLJJLIIIJLJLI2 = shareCardResponse.LJJLIIIJLJLI();
            if (c407600FrnLJJLIIIJLJLI2 != null && (listLIZ = c407600FrnLJJLIIIJLJLI2.LIZ()) != null) {
                List<Message> list = (List) aLambdaS274S0300000_52.l0;
                GoodsShareCardHandler goodsShareCardHandler = (GoodsShareCardHandler) aLambdaS274S0300000_52.l2;
                List list2 = (List) aLambdaS274S0300000_52.l1;
                for (C2385691IKm c2385691IKm : listLIZ) {
                    for (Message message : list) {
                        goodsShareCardHandler.getClass();
                        if (Intrinsics.areEqual(GoodsShareCardHandler.LJIILL(message), String.valueOf(c2385691IKm.LIZIZ()))) {
                            list2.add(new C20453114tq(goodsShareCardHandler, message, c2385691IKm, true, 0L, 56));
                        }
                    }
                }
            }
            ((GoodsShareCardHandler) aLambdaS274S0300000_52.l2).LJIILJJIL((List) aLambdaS274S0300000_52.l1);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((GoodsShareCardHandler) aLambdaS274S0300000_52.l2).LIZLLL);
            sb.append(" responsecode ");
            C407600Frn c407600FrnLJJLIIIJLJLI3 = shareCardResponse.LJJLIIIJLJLI();
            if (c407600FrnLJJLIIIJLJLI3 != null) {
                numLIZIZ = c407600FrnLJJLIIIJLJLI3.LIZIZ();
            } else {
                numLIZIZ = null;
            }
            sb.append(numLIZIZ);
            sb.append(' ');
            IMLog.i(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        Integer numLIZIZ;
        Integer numLIZIZ2;
        List<C2385691IKm> listLIZ;
        ShareCardResponse shareCardResponse = (ShareCardResponse) obj;
        C407600Frn c407600FrnLJJLIIIJLJLI = shareCardResponse.LJJLIIIJLJLI();
        if (c407600FrnLJJLIIIJLJLI != null && (numLIZIZ2 = c407600FrnLJJLIIIJLJLI.LIZIZ()) != null && numLIZIZ2.intValue() == 0) {
            C407600Frn c407600FrnLJJLIIIJLJLI2 = shareCardResponse.LJJLIIIJLJLI();
            if (c407600FrnLJJLIIIJLJLI2 != null && (listLIZ = c407600FrnLJJLIIIJLJLI2.LIZ()) != null) {
                List<Message> list = (List) aLambdaS274S0300000_52.l0;
                PoiMessageCardHandler poiMessageCardHandler = (PoiMessageCardHandler) aLambdaS274S0300000_52.l2;
                List list2 = (List) aLambdaS274S0300000_52.l1;
                for (C2385691IKm c2385691IKm : listLIZ) {
                    for (Message message : list) {
                        poiMessageCardHandler.getClass();
                        if (Intrinsics.areEqual(PoiMessageCardHandler.LJIILL(message), String.valueOf(c2385691IKm.LIZIZ()))) {
                            list2.add(new C20453114tq(poiMessageCardHandler, message, c2385691IKm, true, 0L, 56));
                        }
                    }
                }
            }
            ((PoiMessageCardHandler) aLambdaS274S0300000_52.l2).LJIILJJIL((List) aLambdaS274S0300000_52.l1);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((PoiMessageCardHandler) aLambdaS274S0300000_52.l2).LIZLLL);
            sb.append(" responsecode ");
            C407600Frn c407600FrnLJJLIIIJLJLI3 = shareCardResponse.LJJLIIIJLJLI();
            if (c407600FrnLJJLIIIJLJLI3 != null) {
                numLIZIZ = c407600FrnLJJLIIIJLJLI3.LIZIZ();
            } else {
                numLIZIZ = null;
            }
            sb.append(numLIZIZ);
            sb.append(' ');
            IMLog.i(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS274S0300000_52 aLambdaS274S0300000_52, Object obj) {
        ((Boolean) obj).booleanValue();
        SLAnnieXMonitor sLAnnieXMonitor = (SLAnnieXMonitor) aLambdaS274S0300000_52.l2;
        Map map = (Map) aLambdaS274S0300000_52.l1;
        Function1 function1 = (Function1) aLambdaS274S0300000_52.l0;
        sLAnnieXMonitor.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("errorCode", -1);
        linkedHashMap.put("errorMessage", "failed");
        if (C2305671F6s.LJI.LIZ) {
            C0UOA c0uoa = C2377441HvH.LJIIJJI.LIZ;
            if (c0uoa == null) {
                Intrinsics.throwUninitializedPropertyAccessException("monitor");
                c0uoa = null;
            }
            if (c0uoa.LIZ()) {
                Intrinsics.checkNotNullParameter(map, "<this>");
                if (!map.containsKey("env") && !map.containsKey(BuildConfig.BUILD_TYPE) && !map.containsKey("context")) {
                    linkedHashMap.put("errorCode", -3);
                    linkedHashMap.put("errorMessage", "release、env、context must has at least 1 not be empty");
                    if (function1 != null) {
                        function1.invoke(linkedHashMap);
                        return null;
                    }
                    return null;
                }
                if (sLAnnieXMonitor.LIZIZ.LIZ == null && map.containsKey("env")) {
                    Object arg = map.get("env");
                    Intrinsics.checkNotNull(arg);
                    Intrinsics.checkNotNullParameter(arg, "arg");
                    if (!(arg instanceof String)) {
                        linkedHashMap.put("errorCode", -3);
                        linkedHashMap.put("errorMessage", "env must be string");
                        if (function1 == null) {
                            return null;
                        }
                        function1.invoke(linkedHashMap);
                        return null;
                    }
                    C2377401HvD c2377401HvD = C2377411HvE.LIZ;
                    Object obj2 = map.get("env");
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                    C2377351Hv8 c2377351Hv8LIZ = c2377401HvD.LIZ(obj2, "js_base_env");
                    if (c2377351Hv8LIZ.LIZJ()) {
                        linkedHashMap.put("errorCode", Long.valueOf(c2377351Hv8LIZ.LIZ()));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("env.length must <= ");
                        sb.append(c2377351Hv8LIZ.LIZJ);
                        linkedHashMap.put("errorMessage", StringBuilderCache.release(sb));
                        if (function1 == null) {
                            return null;
                        }
                        function1.invoke(linkedHashMap);
                        return null;
                    }
                    sLAnnieXMonitor.LIZIZ.LIZ = (String) c2377351Hv8LIZ.LIZIZ();
                }
                if (sLAnnieXMonitor.LIZIZ.LIZIZ == null && map.containsKey(BuildConfig.BUILD_TYPE)) {
                    Object arg2 = map.get(BuildConfig.BUILD_TYPE);
                    Intrinsics.checkNotNull(arg2);
                    Intrinsics.checkNotNullParameter(arg2, "arg");
                    if (!(arg2 instanceof String)) {
                        linkedHashMap.put("errorCode", -3);
                        linkedHashMap.put("errorMessage", "release must be string");
                        if (function1 == null) {
                            return null;
                        }
                        function1.invoke(linkedHashMap);
                        return null;
                    }
                    C2377401HvD c2377401HvD2 = C2377411HvE.LIZ;
                    Object obj3 = map.get(BuildConfig.BUILD_TYPE);
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                    C2377351Hv8 c2377351Hv8LIZ2 = c2377401HvD2.LIZ(obj3, "js_base_release");
                    if (c2377351Hv8LIZ2.LIZJ()) {
                        linkedHashMap.put("errorCode", Long.valueOf(c2377351Hv8LIZ2.LIZ()));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("release.length must <= ");
                        sb2.append(c2377351Hv8LIZ2.LIZJ);
                        linkedHashMap.put("errorMessage", StringBuilderCache.release(sb2));
                        if (function1 == null) {
                            return null;
                        }
                        function1.invoke(linkedHashMap);
                        return null;
                    }
                    sLAnnieXMonitor.LIZIZ.LIZIZ = (String) c2377351Hv8LIZ2.LIZIZ();
                }
                if (map.containsKey("context")) {
                    Object obj4 = map.get("context");
                    if (obj4 != null && TypeIntrinsics.isMutableMap(obj4)) {
                        try {
                            C950860ak5 c950860ak5 = C950870ak6.LIZ;
                            Map mapAsMutableMap = TypeIntrinsics.asMutableMap(obj4);
                            c950860ak5.getClass();
                            Map mapLIZ = C950860ak5.LIZ(mapAsMutableMap);
                            Intrinsics.checkNotNull(mapLIZ);
                            ArrayList arrayListLIZLLL = C950360ajH.LIZLLL(mapLIZ);
                            Intrinsics.checkNotNullParameter(arrayListLIZLLL, "<this>");
                            if (arrayListLIZLLL.size() > 20) {
                                linkedHashMap.put("errorCode", -3);
                                linkedHashMap.put("errorMessage", "size of property in context must <= 20");
                                if (function1 == null) {
                                    return null;
                                }
                                function1.invoke(linkedHashMap);
                                return null;
                            }
                            C2377421HvF c2377421HvF = sLAnnieXMonitor.LIZIZ;
                            if (c2377421HvF.LIZJ == null) {
                                c2377421HvF.LIZJ = new LinkedHashMap();
                            }
                            ArrayList arrayListLIZLLL2 = C950360ajH.LIZLLL(mapLIZ);
                            int i = 0;
                            while (true) {
                                Intrinsics.checkNotNullParameter(arrayListLIZLLL2, "<this>");
                                if (i >= arrayListLIZLLL2.size()) {
                                    break;
                                }
                                Object obj5 = arrayListLIZLLL2.get(i);
                                Intrinsics.checkNotNullExpressionValue(obj5, "keys[i]");
                                Object obj6 = ((LinkedHashMap) mapLIZ).get(obj5);
                                C2377401HvD c2377401HvD3 = C2377411HvE.LIZ;
                                C2377351Hv8 c2377351Hv8LIZ3 = c2377401HvD3.LIZ(obj5, "js_base_context_key");
                                if (c2377351Hv8LIZ3.LIZJ()) {
                                    linkedHashMap.put("errorCode", Long.valueOf(c2377351Hv8LIZ3.LIZ()));
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("property with the longest key in the context must <= ");
                                    sb3.append(c2377351Hv8LIZ3.LIZJ);
                                    linkedHashMap.put("errorMessage", StringBuilderCache.release(sb3));
                                    if (function1 == null) {
                                        return null;
                                    }
                                    function1.invoke(linkedHashMap);
                                    return null;
                                }
                                Intrinsics.checkNotNull(obj6);
                                C2377351Hv8 c2377351Hv8LIZ4 = c2377401HvD3.LIZ(obj6, "js_base_context_value");
                                if (c2377351Hv8LIZ4.LIZJ()) {
                                    linkedHashMap.put("errorCode", Long.valueOf(c2377351Hv8LIZ4.LIZ()));
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("property with the longest value in the context must <= ");
                                    sb4.append(c2377351Hv8LIZ4.LIZJ);
                                    linkedHashMap.put("errorMessage", StringBuilderCache.release(sb4));
                                    if (function1 == null) {
                                        return null;
                                    }
                                    function1.invoke(linkedHashMap);
                                    return null;
                                }
                                if (c2377351Hv8LIZ3.LIZIZ() != null && c2377351Hv8LIZ4.LIZIZ() != null) {
                                    Map<String, String> map2 = sLAnnieXMonitor.LIZIZ.LIZJ;
                                    Intrinsics.checkNotNull(map2);
                                    Object objLIZIZ = c2377351Hv8LIZ3.LIZIZ();
                                    Intrinsics.checkNotNull(objLIZIZ);
                                    Object objLIZIZ2 = c2377351Hv8LIZ4.LIZIZ();
                                    Intrinsics.checkNotNull(objLIZIZ2);
                                    C950360ajH.LJ(map2, objLIZIZ, objLIZIZ2);
                                }
                                i++;
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.sal1.ann1.SLAnnieXMonitor", "doCollectJSBaseField", "java/lang/Throwable", ProfileManager.VERSION);
                            linkedHashMap.put("errorCode", -3);
                            linkedHashMap.put("errorMessage", "context must be Map<string, string>");
                            if (function1 == null) {
                                return null;
                            }
                            function1.invoke(linkedHashMap);
                            return null;
                        }
                    } else {
                        linkedHashMap.put("errorCode", -3);
                        linkedHashMap.put("errorMessage", "context must be Map<string, string>");
                        if (function1 == null) {
                            return null;
                        }
                        function1.invoke(linkedHashMap);
                        return null;
                    }
                }
                linkedHashMap.put("errorCode", 1);
                linkedHashMap.put("errorMessage", "Success");
                if (function1 == null) {
                    return null;
                }
                function1.invoke(linkedHashMap);
                return null;
            }
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("collectJSBaseField: monitor is disabled. session_id: ");
        sb5.append(sLAnnieXMonitor.LIZ.LJ);
        SLAnnieXMonitor.LJIIIIZZ(StringBuilderCache.release(sb5));
        linkedHashMap.put("errorMessage", "monitor is disabled");
        if (function1 == null) {
            return null;
        }
        function1.invoke(linkedHashMap);
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS274S0300000_52(SLAnnieXMonitor sLAnnieXMonitor, SLAnnieXMonitor sLAnnieXMonitor2, Map<String, Object> map, Function1<? super Map<String, Object>, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = sLAnnieXMonitor;
        this.l1 = sLAnnieXMonitor2;
        this.l0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS274S0300000_52(WaveNode.StartNodeCallback startNodeCallback, Object obj, DispatchPath dispatchPath, int i) {
        super(1);
        this.$t = i;
        this.l2 = startNodeCallback;
        this.l1 = obj;
        this.l0 = dispatchPath;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS274S0300000_52(GoodsShareCardHandler goodsShareCardHandler, GoodsShareCardHandler goodsShareCardHandler2, List<C20453114tq> list, List<Message> list2) {
        super(1);
        this.$t = list2;
        this.l2 = goodsShareCardHandler;
        this.l1 = goodsShareCardHandler2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS274S0300000_52(GoodsMessageCardHandler goodsMessageCardHandler, GoodsMessageCardHandler goodsMessageCardHandler2, List<C20453114tq> list, List<Message> list2) {
        super(1);
        this.$t = list2;
        this.l2 = goodsMessageCardHandler;
        this.l1 = goodsMessageCardHandler2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS274S0300000_52(ToolbarBubbleManager toolbarBubbleManager, ToolbarBubbleManager<Object> toolbarBubbleManager2, ToolbarBubbleManager.BubbleInfo<Object> bubbleInfo, Ref.BooleanRef booleanRef) {
        super(1);
        this.$t = booleanRef;
        this.l2 = toolbarBubbleManager;
        this.l1 = toolbarBubbleManager2;
        this.l0 = bubbleInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS274S0300000_52(PoiMessageCardHandler poiMessageCardHandler, PoiMessageCardHandler poiMessageCardHandler2, List<C20453114tq> list, List<Message> list2) {
        super(1);
        this.$t = list2;
        this.l2 = poiMessageCardHandler;
        this.l1 = poiMessageCardHandler2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS274S0300000_52(NearbyHotRankPoiStruct nearbyHotRankPoiStruct, NearbyUgcDetailBottomPresenter nearbyUgcDetailBottomPresenter, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = nearbyHotRankPoiStruct;
        this.l2 = nearbyUgcDetailBottomPresenter;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS274S0300000_52(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, JingXuanVideoPublishRoot jingXuanVideoPublishRoot, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = jingXuanVideoPublishRoot;
    }
}

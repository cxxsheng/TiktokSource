package kotlin.jvm.internal;

import X.AbstractC1023460cdB;
import X.C0CXI;
import X.C0FDZ;
import X.C0FEA;
import X.C0FS6;
import X.C0GRD;
import X.C0LOB;
import X.C0LSA;
import X.C0LTY;
import X.C0LUY;
import X.C0LWJ;
import X.C0LXP;
import X.C0M7L;
import X.C0M99;
import X.C0M9C;
import X.C0M9E;
import X.C0MCT;
import X.C0ME2;
import X.C0MF4;
import X.C0MQQ;
import X.C0MU0;
import X.C0MU1;
import X.C0MYF;
import X.C0MYG;
import X.C1013680cNP;
import X.C1053000dOp;
import X.C15NB;
import X.C15NM;
import X.C1709420uTZ;
import X.C1722340uoP;
import X.C1730850v28;
import X.C1736770vBg;
import X.C1742360vKh;
import X.C1754270vdu;
import X.C1892540zEv;
import X.C1AGN;
import X.C1B0L;
import X.C1G59;
import X.C20783916Eo;
import X.C21623119d4;
import X.C2249061Cth;
import X.C3123012w;
import X.C418110GKw;
import X.C546330LOa;
import X.C546400LOh;
import X.C546410LOi;
import X.C547240LRn;
import X.C547250LRo;
import X.C547260LRp;
import X.C551170Lcm;
import X.C551190Lco;
import X.C551240Lct;
import X.C554130LhY;
import X.C555440Ljf;
import X.C559490LqC;
import X.C559630LqQ;
import X.C560910LsU;
import X.C560950LsY;
import X.C561740Ltp;
import X.C561760Ltr;
import X.C562600LvD;
import X.C563150Lw6;
import X.C567520M7n;
import X.C567790M8o;
import X.C567810M8q;
import X.C568080M9r;
import X.C569180MDx;
import X.C573360MTz;
import X.C573430MUg;
import X.C573440MUh;
import X.C573630MVa;
import X.C573750MVm;
import X.C573980MWj;
import X.C581130Mk0;
import X.C581230MkA;
import X.C803602yF;
import X.InterfaceC546960LQl;
import X.InterfaceC549570LaC;
import X.InterfaceC551340Ld3;
import X.InterfaceC568000M9j;
import Y.ACListenerS42S0100000_4;
import Y.ACallableS400S0100000_13;
import Y.AFunctionS446S0100000_13;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.MotionEventCompat;
import cn.ever.cloud.android.entity.Album;
import cn.ever.cloud.android.entity.AlbumAssetRelation;
import cn.ever.cloud.android.entity.Asset;
import cn.ever.cloud.android.services.task.TaskService;
import cn.ever.cloud.android.services.task.entity.TaskItem;
import cn.ever.cloud.android.services.task.entity.TaskState;
import cn.ever.cloud.android.services.upload.UploadTaskItemId;
import cn.ever.cloud.sdk.mapper.MapperKt;
import cn.ever.cloud.utils.LogHelper;
import cn.ever.cloud.utils.MeasureReport;
import cn.ever.cloud.utils.monitor.MonitorKit;
import com.GlobalProxyLancet;
import com.bytedance.android.accessibilityLib_Core.config.base.IBaseConfig;
import com.bytedance.android.accessibilityLib_Core.engine.AccessibilityConfigEngine;
import com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.mediaimport.repository.api.IMediaItem;
import com.bytedance.creativex.mediaimport.repository.api.PublisherResult;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ConversationApplyInfo;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ott.cast.entity.utils.AndroidUtils;
import com.google.gson.JsonObject;
import com.im.platform.PlatformAbility;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.LiveAd;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.album.repo.DefaultMediaCursorProviderObserver;
import com.ss.android.ugc.aweme.album.repo.PublisherRes;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.context.RefreshStatus;
import com.ss.android.ugc.aweme.covode.CovodeMonitor;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailUIConfig;
import com.ss.android.ugc.aweme.detail.ui.DetailFeedVideoViewHolder;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.following.reminder.bean.FollowBellPushListResp;
import com.ss.android.ugc.aweme.following.reminder.setting.FollowVideoUpdateSettingCacheManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AIDoubleTagState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AvatarIdentityState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.MentionState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NameState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NoticeState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TimeState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changepicture.storygrouppfp.PFPMessageTipsState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.loadmore.LoadMoreState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.commentpage.CommentPageContentState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.outshare.BackFlowState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo.LivePhotoLabelState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo.MessageTipsState;
import com.ss.android.ugc.aweme.im.business.desktopfriendpage.IMWidgetManager;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.group.impl.common.picker.GroupMemberContactPickerHelper;
import com.ss.android.ugc.aweme.im.picker.data.repository.SegmentRepository;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABMangoOutShareSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.dspmusic.MusicCoverCellState;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.dspmusic.MusicDetailInfoCellState;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.dspmusic.MusicInvaildCellState;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.dspmusic.MusicPlayStatusState;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.textpushguide.TextPushGuideState;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupChainsContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.MergeMsgPrepareRes;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RefContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RichTextInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareFansCouponContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.feed.vh.IMSharedAlbumFeedViewHolder;
import com.ss.android.ugc.aweme.im.sdk.utils.ImResUtilKt;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.metrics.StayTimeEvent;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplayinner.FeedDirectPlayInnerBottomNavigationComponent;
import com.ss.android.ugc.aweme.mix.model.MixCollectedUserStruct;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.profile.experiment.PreloadPostLocateExp;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.tab.locateaweme.PostLocatePreLoadKevaUtil;
import com.ss.android.ugc.aweme.search.abtest.experiment.DetailDataMonitor;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes6.dex */
public class AFLambdaS367S0000000_13 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(215);
    public final int $t;

    public static AFLambdaS367S0000000_13 get$arr$(int i) {
        AFLambdaS367S0000000_13 aFLambdaS367S0000000_13 = (AFLambdaS367S0000000_13) arr$.get(i);
        if (aFLambdaS367S0000000_13 != null) {
            return aFLambdaS367S0000000_13;
        }
        arr$.compareAndSet(i, null, new AFLambdaS367S0000000_13(i));
        return (AFLambdaS367S0000000_13) arr$.get(i);
    }

    public static final Object invoke$214(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        return obj;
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
            case 75:
                return invoke$75(this, obj);
            case 76:
                return invoke$76(this, obj);
            case 77:
                return invoke$77(this, obj);
            case 78:
                return invoke$78(this, obj);
            case 79:
                return invoke$79(this, obj);
            case 80:
                return invoke$80(this, obj);
            case 81:
                return invoke$81(this, obj);
            case 82:
                return invoke$82(this, obj);
            case 83:
                return invoke$83(this, obj);
            case 84:
                return invoke$84(this, obj);
            case 85:
                return invoke$85(this, obj);
            case 86:
                return invoke$86(this, obj);
            case 87:
                return invoke$87(this, obj);
            case 88:
                return invoke$88(this, obj);
            case 89:
                return invoke$89(this, obj);
            case 90:
                return invoke$90(this, obj);
            case 91:
                return invoke$91(this, obj);
            case 92:
                return invoke$92(this, obj);
            case 93:
                return invoke$93(this, obj);
            case 94:
                return invoke$94(this, obj);
            case 95:
                return invoke$95(this, obj);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj);
            case 97:
                return invoke$97(this, obj);
            case 98:
                return invoke$98(this, obj);
            case 99:
                return invoke$99(this, obj);
            case 100:
                return invoke$100(this, obj);
            case 101:
                return invoke$101(this, obj);
            case 102:
                return invoke$102(this, obj);
            case 103:
                return invoke$103(this, obj);
            case 104:
                return invoke$104(this, obj);
            case 105:
                return invoke$105(this, obj);
            case 106:
                return invoke$106(this, obj);
            case 107:
                return invoke$107(this, obj);
            case 108:
                return invoke$108(this, obj);
            case 109:
                return invoke$109(this, obj);
            case 110:
                return invoke$110(this, obj);
            case 111:
                return invoke$111(this, obj);
            case 112:
                return invoke$112(this, obj);
            case 113:
                return invoke$113(this, obj);
            case 114:
                return invoke$114(this, obj);
            case 115:
                return invoke$115(this, obj);
            case 116:
                return invoke$116(this, obj);
            case 117:
                return invoke$117(this, obj);
            case 118:
                return invoke$118(this, obj);
            case 119:
                return invoke$119(this, obj);
            case 120:
                return invoke$120(this, obj);
            case BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this, obj);
            case 122:
                return invoke$122(this, obj);
            case 123:
                return invoke$123(this, obj);
            case 124:
                return invoke$124(this, obj);
            case 125:
                return invoke$125(this, obj);
            case 126:
                return invoke$126(this, obj);
            case NitaOptAB.OPEN_ALL /* 127 */:
                return invoke$127(this, obj);
            case 128:
                return invoke$128(this, obj);
            case 129:
                return invoke$129(this, obj);
            case 130:
                return invoke$130(this, obj);
            case 131:
                return invoke$131(this, obj);
            case 132:
                return invoke$132(this, obj);
            case 133:
                return invoke$133(this, obj);
            case 134:
                return invoke$134(this, obj);
            case 135:
                return invoke$135(this, obj);
            case 136:
                return invoke$136(this, obj);
            case 137:
                return invoke$137(this, obj);
            case 138:
                return invoke$138(this, obj);
            case 139:
                return invoke$139(this, obj);
            case 140:
                return invoke$140(this, obj);
            case 141:
                return invoke$141(this, obj);
            case 142:
                return invoke$142(this, obj);
            case 143:
                return invoke$143(this, obj);
            case 144:
                return invoke$144(this, obj);
            case 145:
                return invoke$145(this, obj);
            case 146:
                return invoke$146(this, obj);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                return invoke$147(this, obj);
            case 148:
                return invoke$148(this, obj);
            case 149:
                return invoke$149(this, obj);
            case 150:
                return invoke$150(this, obj);
            case 151:
                return invoke$151(this, obj);
            case 152:
                return invoke$152(this, obj);
            case 153:
                return invoke$153(this, obj);
            case 154:
                return invoke$154(this, obj);
            case 155:
                return invoke$155(this, obj);
            case 156:
                return invoke$156(this, obj);
            case 157:
                return invoke$157(this, obj);
            case 158:
                return invoke$158(this, obj);
            case 159:
                return invoke$159(this, obj);
            case BalanceExecutionNormalLow.ID /* 160 */:
                return invoke$160(this, obj);
            case 161:
                return invoke$161(this, obj);
            case 162:
                return invoke$162(this, obj);
            case 163:
                return invoke$163(this, obj);
            case 164:
                return invoke$164(this, obj);
            case 165:
                return invoke$165(this, obj);
            case 166:
                return invoke$166(this, obj);
            case 167:
                return invoke$167(this, obj);
            case 168:
                return invoke$168(this, obj);
            case 169:
                return invoke$169(this, obj);
            case 170:
                return invoke$170(this, obj);
            case 171:
                return invoke$171(this, obj);
            case 172:
                return invoke$172(this, obj);
            case 173:
                return invoke$173(this, obj);
            case 174:
                return invoke$174(this, obj);
            case 175:
                return invoke$175(this, obj);
            case 176:
                return invoke$176(this, obj);
            case 177:
                return invoke$177(this, obj);
            case 178:
                return invoke$178(this, obj);
            case 179:
                return invoke$179(this, obj);
            case 180:
                return invoke$180(this, obj);
            case 181:
                return invoke$181(this, obj);
            case 182:
                return invoke$182(this, obj);
            case 183:
                return invoke$183(this, obj);
            case 184:
                return invoke$184(this, obj);
            case 185:
                return invoke$185(this, obj);
            case 186:
                return invoke$186(this, obj);
            case 187:
                return invoke$187(this, obj);
            case 188:
                return invoke$188(this, obj);
            case 189:
                return invoke$189(this, obj);
            case com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE /* 190 */:
                return invoke$190(this, obj);
            case 191:
                return invoke$191(this, obj);
            case 192:
                return invoke$192(this, obj);
            case 193:
                return invoke$193(this, obj);
            case 194:
                return invoke$194(this, obj);
            case 195:
                return invoke$195(this, obj);
            case 196:
                return invoke$196(this, obj);
            case 197:
                return invoke$197(this, obj);
            case 198:
                return invoke$198(this, obj);
            case 199:
                return invoke$199(this, obj);
            case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                return invoke$200(this, obj);
            case 201:
                return invoke$201(this, obj);
            case 202:
                return invoke$202(this, obj);
            case 203:
                return invoke$203(this, obj);
            case 204:
                return invoke$204(this, obj);
            case 205:
                return invoke$205(this, obj);
            case 206:
                return invoke$206(this, obj);
            case 207:
                return invoke$207(this, obj);
            case 208:
                return invoke$208(this, obj);
            case 209:
                return invoke$209(this, obj);
            case 210:
                return invoke$210(this, obj);
            case 211:
                return invoke$211(this, obj);
            case 212:
                return invoke$212(this, obj);
            case 213:
                return invoke$213(this, obj);
            case 214:
                return invoke$214(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS367S0000000_13(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        return (String) obj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        IMUser it = (IMUser) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        return DetailDataMonitor.LIZIZ((Aweme) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        return ((C0LSA) obj).b;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        return new C0M9C();
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        FollowVideoUpdateSettingCacheManager.LIZ = (FollowBellPushListResp) obj;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        FollowVideoUpdateSettingCacheManager.LIZIZ = (FollowBellPushListResp) obj;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        PFPMessageTipsState setState = (PFPMessageTipsState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new PFPMessageTipsState(false, null, null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        PFPMessageTipsState setState = (PFPMessageTipsState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new PFPMessageTipsState(false, null, null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        LoadMoreState setState = (LoadMoreState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        PlatformAbility.LIZIZ.getRelation().LJJLIIIJJIZ("click_remark_notice");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        LivePhotoLabelState setState = (LivePhotoLabelState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new LivePhotoLabelState(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        Album it = (Album) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return MapperKt.toEcAlbum(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        PlatformAbility.LIZIZ.getRelation().LJJLIIIJJIZ("click_remark_notice");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C1736770vBg.LIZ((Message) obj, null, null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        Asset it = (Asset) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return MapperKt.toEcAsset(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        GroupChainsContent groupChainsContent = (GroupChainsContent) obj;
        if (groupChainsContent != null) {
            return groupChainsContent.getChainsId();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        ViewGroup.MarginLayoutParams updateLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(updateLayoutParams, "$this$updateLayoutParams");
        updateLayoutParams.setMarginEnd(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        PopupToast it = (PopupToast) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.hidePopupToast();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        if (((Number) obj).intValue() > 0) {
            C559490LqC.LIZIZ(50L);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        if (((Number) obj).intValue() > 0) {
            C559490LqC.LIZIZ(50L);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C563150Lw6 it = (C563150Lw6) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        IMLog.LIZLLL("ChatWallpaperHelper", "shareCardClick delay show autosync tip error", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        IMLog.LIZLLL("ChatWallpaperHelper", "shareCardClick , but share error", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        IMLog.LIZLLL("ChatWallpaperHelper", "shareMsgClick delay show autosync tip error", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        IMLog.LIZLLL("ChatWallpaperHelper", "shareMsgClick , but share error", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        IMLog.LIZIZ("WallpaperSyncOpenTipDialogFragment", " update sync success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        IMLog.LIZLLL("WallpaperSyncOpenTipDialogFragment", "enable sync error", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        String str = (String) obj;
        if (str != null) {
            return StringsKt__StringNumberConversionsKt.toIntOrNull(str);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        return ((ConversationApplyInfo) obj).apply_id.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        IMMember it = (IMMember) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return "select_all";
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        IMMember it = (IMMember) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return "select_all";
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C0LTY it = (C0LTY) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        SegmentRepository it = (SegmentRepository) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.LJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        SegmentRepository it = (SegmentRepository) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.LJFF);
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        MusicInvaildCellState setState = (MusicInvaildCellState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new MusicInvaildCellState(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        MusicInvaildCellState setState = (MusicInvaildCellState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new MusicInvaildCellState(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        TextPushGuideState setState = (TextPushGuideState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(false, setState.content);
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        return ((ConversationApplyInfo) obj).apply_id.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        MixCollectedUserStruct struct = (MixCollectedUserStruct) obj;
        Intrinsics.checkNotNullParameter(struct, "struct");
        String uid = struct.getUid();
        if (uid == null) {
            return GeckoXAdapter.INVALID_BUCKET_ID;
        }
        return uid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        MixStruct mix = (MixStruct) obj;
        Intrinsics.checkNotNullParameter(mix, "mix");
        String str = mix.mixId;
        if (str == null) {
            return GeckoXAdapter.INVALID_BUCKET_ID;
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C0ME2 event = (C0ME2) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        C0MF4.LIZIZ(event.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C547260LRp it = (C547260LRp) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1013680cNP.LJ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        return (List) pair.getFirst();
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        BaseResponse it = (BaseResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        BaseResponse it = (BaseResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        ImageEditBean it = (ImageEditBean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getOriginalImageInfo().getOriginFilePathBeforeCheck();
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        return Integer.valueOf(((C0LSA) obj).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082b96);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        return (List) pair.getFirst();
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C0GRD it = (C0GRD) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C567810M8q.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        InterfaceC546960LQl it = (InterfaceC546960LQl) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C567790M8o.class;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        InterfaceC546960LQl it = (InterfaceC546960LQl) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(R.string.__res_0x7f118c91);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C0M99 it = (C0M99) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(C0M9E.LIZJ(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        PublisherResult it = (PublisherResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        AlbumAssetRelation it = (AlbumAssetRelation) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(it.getLinkId());
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082b93);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        DetailUIConfig DetailUIConfig = (DetailUIConfig) obj;
        Intrinsics.checkNotNullParameter(DetailUIConfig, "$this$DetailUIConfig");
        DetailUIConfig.LIZ = Boolean.FALSE;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new IMSharedAlbumFeedViewHolder(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        BaseAd it = (BaseAd) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof LiveAd);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C551190Lco dragExitConfig = (C551190Lco) obj;
        Intrinsics.checkNotNullParameter(dragExitConfig, "$this$dragExitConfig");
        dragExitConfig.LIZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String aid = it.getAid();
        if (aid == null) {
            return "NULL";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new DetailFeedVideoViewHolder(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C0LUY it = (C0LUY) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTag();
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        InterfaceC551340Ld3 it = (InterfaceC551340Ld3) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        InterfaceC551340Ld3 it = (InterfaceC551340Ld3) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        Intrinsics.checkNotNullParameter((DmtStatusView) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (TaskItem) it.getFirst();
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C0LWJ build = (C0LWJ) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        DetailUIConfig DetailUIConfig = (DetailUIConfig) obj;
        Intrinsics.checkNotNullParameter(DetailUIConfig, "$this$DetailUIConfig");
        Boolean bool = Boolean.FALSE;
        DetailUIConfig.LIZIZ = bool;
        DetailUIConfig.LIZJ = bool;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C551190Lco dragExitConfig = (C551190Lco) obj;
        Intrinsics.checkNotNullParameter(dragExitConfig, "$this$dragExitConfig");
        dragExitConfig.LIZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        final InterfaceC549570LaC context = (InterfaceC549570LaC) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        return new AnalysisStayTimeFragmentComponent.IEvent() { // from class: X.0Li4
            @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
            public final void onTimeStart() {
            }

            @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
            public final void onTimeStop() {
            }

            @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
            public final void sendEvent(long j) {
                Aweme awemeLJIJJ = context.Iw().LJIJJ();
                if (awemeLJIJJ == null) {
                    return;
                }
                C551150Lck config = context.getConfig();
                config.getClass();
                Object obj2 = config.LJ.get("enter_panel_action");
                if (obj2 == null) {
                    obj2 = "";
                }
                StayTimeEvent stayTimeEvent = new StayTimeEvent();
                stayTimeEvent.LIZJ = "recommend_page";
                stayTimeEvent.LJJJJZ = String.valueOf(j);
                stayTimeEvent.LIZLLL = (String) obj2;
                stayTimeEvent.LJJJJIZL(awemeLJIJJ);
                String fromGroupId = context.LJJIL().getFromGroupId();
                C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                stayTimeEvent.LJ("from_item_id", fromGroupId, c8398039t);
                stayTimeEvent.LJ("stay_from", "feed", c8398039t);
                stayTimeEvent.LJ("process_id", context.LJJIL().getProcessId(), c8398039t);
                stayTimeEvent.LJ("previous_page", context.Iw().LJJI(), c8398039t);
                stayTimeEvent.LJ("author_id", C16EO.LIZJ(awemeLJIJJ), c8398039t);
                stayTimeEvent.LJ("log_pb", C1972707hK.LIZ.LIZIZ(awemeLJIJJ.getRequestId()), c8398039t);
                stayTimeEvent.post();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C0LWJ build = (C0LWJ) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C0LWJ build = (C0LWJ) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C0LWJ build = (C0LWJ) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZ = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new ReentrantLock();
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        Throwable th = (Throwable) obj;
        IMModuleTag iMModuleTag = IMModuleTag.IM_TO_PIGEON;
        Intrinsics.checkNotNull(th);
        IMLog2.LIZLLL(iMModuleTag, "IMSettingPigeonDialogController_handleModifyImToPigeonSwitch error", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        AIDoubleTagState setState = (AIDoubleTagState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(false, setState.text);
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        AvatarIdentityState setState = (AvatarIdentityState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        NameState setState = (NameState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.name, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        NameState setState = (NameState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.name, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        NameState setState = (NameState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.name, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Object parent = it.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        MeasureReport it = (MeasureReport) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MonitorKit.INSTANCE.albumService("getAlbums", Long.valueOf(it.getDurationMs()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        CommentPageContentState setState = (CommentPageContentState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new CommentPageContentState(null, null, null, null, null, null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        MessageTipsState setState = (MessageTipsState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new MessageTipsState(null, 12.0f, null, false, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C573430MUg data = (C573430MUg) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        return new C573440MUh(data.LIZ, (ShareFansCouponContent) data.LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C573980MWj data = (C573980MWj) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        return new C1730850v28((EmojiContent) data.LIZIZ, data.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C0MYG photoData = (C0MYG) obj;
        Intrinsics.checkNotNullParameter(photoData, "photoData");
        return new C0MYF(photoData.LIZ, (ShareAwemeContent) photoData.LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C573360MTz data = (C573360MTz) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        return new C0MU0(data.LIZ, (SystemContent) data.LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        TextContent textContentTransform2TextContent;
        C573630MVa data = (C573630MVa) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        Message message = data.LIZ;
        RefContent refContent = (RefContent) data.LIZIZ;
        if (refContent != null) {
            textContentTransform2TextContent = refContent.transform2TextContent();
        } else {
            textContentTransform2TextContent = null;
        }
        return new C573750MVm(message, textContentTransform2TextContent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C0MU1 data = (C0MU1) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        return new C0MU0(data.LIZ, (SystemContent) data.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        Message it = (Message) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Object contentObj = it.getContentObj();
        if (contentObj == null) {
            contentObj = C1754270vdu.LIZIZ().LJLIL(it, true);
        }
        if (!(contentObj instanceof GroupChainsContent)) {
            contentObj = null;
        }
        return (GroupChainsContent) contentObj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        GroupChainsContent groupChainsContent = (GroupChainsContent) obj;
        boolean z = false;
        if (groupChainsContent != null && groupChainsContent.getSource() != 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.getBackground() instanceof C1722340uoP);
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        Cursor cursor = (Cursor) obj;
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        MediaModel.Companion.getClass();
        return C0M7L.LIZJ(cursor);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$133(kotlin.jvm.internal.AFLambdaS367S0000000_13 r0, java.lang.Object r1) {
        /*
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r0 = r1.booleanValue()
            if (r0 == 0) goto L1e
            X.0M7H r0 = X.C0M7H.LIZ
            r0.getClass()
            java.util.List<X.0M9j> r0 = X.C0M7H.LIZIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L1e
            r0 = 100
        L19:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L1e:
            r0 = 0
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS367S0000000_13.invoke$133(kotlin.jvm.internal.AFLambdaS367S0000000_13, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        MergeMsgPrepareRes it = (MergeMsgPrepareRes) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new Pair(it, C1742360vKh.LIZ(ShareMergeContent.class, it.getVerifiedContent()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        String str = (String) obj;
        if (str != null) {
            return Boolean.valueOf(str.equals(ProfileManager.VERSION));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C0MQQ setState = (C0MQQ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0MQQ.LIZ(setState, "", null, false, null, 30);
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        MusicCoverCellState setState = (MusicCoverCellState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(false, setState.preLoadPicData, setState.coverModel);
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        MusicDetailInfoCellState setState = (MusicDetailInfoCellState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(false, setState.musicName, setState.musicDesc, setState.contentClickListener, setState.reportAttachCallback);
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        MusicPlayStatusState setState = (MusicPlayStatusState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(false, setState.playState, setState.pauseClickListener, setState.resumeClickListener, setState.playClickListener);
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        C559630LqQ.LJI(th, false, false, 14);
        IMLog.e(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        Bitmap it = (Bitmap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.isRecycled());
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C568080M9r viewModelConfigure = (C568080M9r) obj;
        Intrinsics.checkNotNullParameter(viewModelConfigure, "viewModelConfigure");
        viewModelConfigure.LIZ = AFLambdaS426S0000000_13.get$arr$(44);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        DetailUIConfig DetailUIConfig = (DetailUIConfig) obj;
        Intrinsics.checkNotNullParameter(DetailUIConfig, "$this$DetailUIConfig");
        Boolean bool = Boolean.FALSE;
        DetailUIConfig.LIZIZ = bool;
        DetailUIConfig.LIZJ = bool;
        DetailUIConfig.LIZ = bool;
        DetailUIConfig.LJI = bool;
        DetailUIConfig.LJII = bool;
        DetailUIConfig.LJIIIIZZ = bool;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C551170Lcm style = (C551170Lcm) obj;
        Intrinsics.checkNotNullParameter(style, "$this$style");
        C546330LOa c546330LOa = new C546330LOa(new FeedDirectPlayInnerBottomNavigationComponent());
        style.getClass();
        style.LJ = c546330LOa;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        RefreshStatus status = (RefreshStatus) obj;
        Intrinsics.checkNotNullParameter(status, "status");
        if (status == RefreshStatus.Refreshing) {
            C803602yF.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        Bitmap it = (Bitmap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.isRecycled());
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        Throwable th = (Throwable) obj;
        if (th != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fromHtmlWithImg : ");
            sb.append(th.getMessage());
            PandaLog.LIZIZ("PandaHtml", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C551190Lco dragExitConfig = (C551190Lco) obj;
        Intrinsics.checkNotNullParameter(dragExitConfig, "$this$dragExitConfig");
        dragExitConfig.LIZ = true;
        dragExitConfig.LIZIZ = false;
        dragExitConfig.LIZJ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C546400LOh ability = (C546400LOh) obj;
        Intrinsics.checkNotNullParameter(ability, "$this$ability");
        ability.LIZ(get$arr$(183));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        InterfaceC549570LaC context = (InterfaceC549570LaC) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        AbstractC1023460cdB abstractC1023460cdB = C562600LvD.LIZ;
        C20783916Eo c20783916Eo = new C20783916Eo(abstractC1023460cdB, context.LJJIL());
        if (C562600LvD.LIZ == abstractC1023460cdB) {
            C562600LvD.LIZ = null;
        }
        return c20783916Eo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C2249061Cth.LIZLLL();
        C2249061Cth.LJFF.LJIIIZ(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RelationLog.i("qr_log", "btnBackHolder");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        View itemView = (View) obj;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ady);
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", "failed");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", -1);
        creativeMobEvent.appendParam("error_code", 2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", -1);
        creativeMobEvent.appendParam("error_code", 2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        MeasureReport it = (MeasureReport) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MonitorKit.INSTANCE.assetService("fetchAssets", Long.valueOf(it.getDurationMs()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        return TuplesKt.to(pair.getFirst(), TuplesKt.to(pair.getSecond(), Unit.INSTANCE));
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C547240LRn setState = (C547240LRn) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C547240LRn(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C547250LRo setState = (C547250LRo) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C547250LRo(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C0MCT setState = (C0MCT) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C0MCT(0, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", "start");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", -1);
        creativeMobEvent.appendParam("error_code", 2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        DetailUIConfig DetailUIConfig = (DetailUIConfig) obj;
        Intrinsics.checkNotNullParameter(DetailUIConfig, "$this$DetailUIConfig");
        Boolean bool = Boolean.FALSE;
        DetailUIConfig.LIZ = bool;
        DetailUIConfig.LIZIZ = bool;
        DetailUIConfig.LIZJ = bool;
        DetailUIConfig.LJII = bool;
        DetailUIConfig.LJIIIIZZ = bool;
        DetailUIConfig.LJIILIIL = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((NLETrackSlot) obj).LJJLIIIJILLIZJL().getResource().LJ());
        sb.append(' ');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((NLETrackSlot) obj).LJJLIIIJILLIZJL().getResource().LJ());
        sb.append(' ');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        View itemView = (View) obj;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nc5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("event_type", "next");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        JsonObject concatLynxData = (JsonObject) obj;
        Intrinsics.checkNotNullParameter(concatLynxData, "$this$concatLynxData");
        concatLynxData.addProperty("bulletLoadStart", Long.valueOf(System.currentTimeMillis()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        JsonObject concatLynxData = (JsonObject) obj;
        Intrinsics.checkNotNullParameter(concatLynxData, "$this$concatLynxData");
        concatLynxData.addProperty("bulletReloadTemplateStart", Long.valueOf(System.currentTimeMillis()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        DetailUIConfig DetailUIConfig = (DetailUIConfig) obj;
        Intrinsics.checkNotNullParameter(DetailUIConfig, "$this$DetailUIConfig");
        DetailUIConfig.LIZIZ = Boolean.TRUE;
        DetailUIConfig.LIZJ = Boolean.FALSE;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        Rect rect = (Rect) obj;
        Intrinsics.checkNotNullParameter(rect, "rect");
        int[] screenSize = ScreenUtils.getScreenSize();
        rect.set(0, 0, screenSize[0], screenSize[1]);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("cost", System.currentTimeMillis() - DefaultMediaCursorProviderObserver.LJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("cost", System.currentTimeMillis() - DefaultMediaCursorProviderObserver.LIZJ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$44(kotlin.jvm.internal.AFLambdaS367S0000000_13 r0, java.lang.Object r1) {
        /*
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r0 = r1.booleanValue()
            if (r0 == 0) goto L1e
            X.0M7s r0 = X.C567570M7s.LIZ
            r0.getClass()
            java.util.List<com.ss.android.ugc.aweme.album.model.MyMediaModel> r0 = X.C567570M7s.LIZIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L1e
            r0 = 100
        L19:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L1e:
            r0 = 0
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS367S0000000_13.invoke$44(kotlin.jvm.internal.AFLambdaS367S0000000_13, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C546410LOi components = (C546410LOi) obj;
        Intrinsics.checkNotNullParameter(components, "$this$components");
        components.LIZ(new C554130LhY());
        components.LIZ(new C21623119d4());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C546400LOh ability = (C546400LOh) obj;
        Intrinsics.checkNotNullParameter(ability, "$this$ability");
        ability.LIZ(get$arr$(47));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        IHomeBottomTabAbility bottomTabAbility;
        RefreshStatus status = (RefreshStatus) obj;
        Intrinsics.checkNotNullParameter(status, "status");
        if (status == RefreshStatus.Refreshing && (bottomTabAbility = EzHomePage.getBottomTabAbility()) != null) {
            bottomTabAbility.p40("HOME", false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        boolean z = true;
        if (iIntValue != 1 && iIntValue != 2 && iIntValue != 3) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        Throwable t2 = (Throwable) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        CovodeMonitor.ReportType reportType = CovodeMonitor.ReportType.ERROR;
        CovodeMonitor.ReportEvent reportEvent = CovodeMonitor.ReportEvent.JAVA_UPDATE_FAILED;
        AndroidUtils.LIZ.getClass();
        CovodeMonitor.LIZ(reportType, reportEvent, AndroidUtils.LIZ(t2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", "start");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", "success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        DetailUIConfig DetailUIConfig = (DetailUIConfig) obj;
        Intrinsics.checkNotNullParameter(DetailUIConfig, "$this$DetailUIConfig");
        Boolean bool = Boolean.FALSE;
        DetailUIConfig.LIZIZ = bool;
        DetailUIConfig.LIZJ = bool;
        DetailUIConfig.LJIIJ = " ";
        DetailUIConfig.setEnablePullUp2Leave(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C546410LOi components = (C546410LOi) obj;
        Intrinsics.checkNotNullParameter(components, "$this$components");
        components.LIZ(new C0LOB() { // from class: X.0Lbz
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C0LOB
            public final void LJIIZILJ() {
                TextView titleView;
                FeedParam feedParamLJJIL = LJIILL().LJJIL();
                HashMap<String, String> extra = feedParamLJJIL.extra;
                Intrinsics.checkNotNullExpressionValue(extra, "extra");
                extra.put("from_group_if_ad", LJIILL().getConfig().LIZ("from_group_if_ad"));
                HashMap<String, String> extra2 = feedParamLJJIL.extra;
                Intrinsics.checkNotNullExpressionValue(extra2, "extra");
                extra2.put("recommend_rank", LJIILL().getConfig().LIZ("recommend_rank"));
                HashMap<String, String> extra3 = feedParamLJJIL.extra;
                Intrinsics.checkNotNullExpressionValue(extra3, "extra");
                extra3.put("enter_panel_action", LJIILL().getConfig().LIZ("enter_panel_action"));
                HashMap<String, String> extra4 = feedParamLJJIL.extra;
                Intrinsics.checkNotNullExpressionValue(extra4, "extra");
                extra4.put("key_word", LJIILL().getConfig().LIZ("key_word"));
                HashMap<String, String> extra5 = feedParamLJJIL.extra;
                Intrinsics.checkNotNullExpressionValue(extra5, "extra");
                extra5.put("key_word_num", LJIILL().getConfig().LIZ("key_word_num"));
                C0LP4 c0lp4LJFF = LJIILL().kV().LJJIII().LJFF();
                if (c0lp4LJFF != null && (titleView = c0lp4LJFF.getTitleView()) != null) {
                    titleView.setTextSize(2, 17.0f);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C546400LOh ability = (C546400LOh) obj;
        Intrinsics.checkNotNullParameter(ability, "$this$ability");
        ability.LIZ(get$arr$(73));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C1709420uTZ setState = (C1709420uTZ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1709420uTZ.LIZ(setState, false, false, false, false, false, false, 62);
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C1709420uTZ setState = (C1709420uTZ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1709420uTZ.LIZ(setState, false, false, false, false, false, false, 62);
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C1709420uTZ setState = (C1709420uTZ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1709420uTZ.LIZ(setState, false, false, false, false, false, false, 39);
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        MentionState setState = (MentionState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new MentionState(C0FEA.LIZ(R.string.__res_0x7f114ae9), 11.0f, null, true, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        NoticeState setState = (NoticeState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(null, setState.isWallpaperSet, setState.belowInfo, setState.msg, setState.content, setState.smartAssistantTipsData, setState.groupNoticeData, setState.noticeViewMaxWidth);
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        TimeState setState = (TimeState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.text, setState.contentDescription, setState.unreadTipsInfoVisible, setState.hasWallpaper, false, setState.layoutMarginBottom);
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        TimeState setState = (TimeState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.text, setState.contentDescription, setState.unreadTipsInfoVisible, setState.hasWallpaper, true, setState.layoutMarginBottom);
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        PFPMessageTipsState setState = (PFPMessageTipsState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(false, setState.tipsPrefixText, setState.tipsSuffixText, setState.textColor);
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        UrlModel displayAvatar;
        IMMember iMMember = (IMMember) obj;
        if (iMMember != null) {
            displayAvatar = iMMember.getDisplayAvatar();
        } else {
            displayAvatar = null;
        }
        ImFrescoHelper.LJJIJIL(displayAvatar, Bitmap.Config.RGB_565, C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache(), false, false, "MsgPicPreload-avatar");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        Observable<Schema> observableJust;
        String url2 = (String) obj;
        Intrinsics.checkNotNullParameter(url2, "url2");
        if (StringUtilKt.isNotNullOrEmpty(url2)) {
            observableJust = CommonNetApiUtil.LJ(url2);
        } else {
            observableJust = Observable.just(null);
        }
        return observableJust.map(new AFunctionS446S0100000_13(new ALambdaS64S1000000_13(url2, 11), 20));
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        String strName;
        IBaseConfig iBaseConfig = (IBaseConfig) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AccessibilityConfigEngine >>> configName = ");
        if (iBaseConfig != null) {
            strName = iBaseConfig.name();
        } else {
            strName = null;
        }
        sb.append(strName);
        AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb));
        if (iBaseConfig != null) {
            AccessibilityConfigEngine.LIZJ(iBaseConfig);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        return Boolean.valueOf(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 3, 5, 6}).contains(Integer.valueOf(((RichTextInfo) obj).getInfoType())));
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        List list = (List) obj;
        Intrinsics.checkNotNullParameter(list, "list");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowStatusChange, change list = ");
        sb.append(list);
        C0FS6.LJFF(StringBuilderCache.release(sb));
        C560910LsU c560910LsU = C560950LsY.LIZ;
        if (!list.isEmpty()) {
            ImTask.callInBackground("ConversationLabelManager_updateConversationRelationLabelByIMUserListForUC", new ACallableS400S0100000_13(list, 17));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        Observable<Schema> observableJust;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (StringExtKt.isNotNullOrEmpty(it)) {
            observableJust = CommonNetApiUtil.LJ(it);
        } else {
            observableJust = Observable.just(null);
        }
        return observableJust.map(new AFunctionS446S0100000_13(new ALambdaS64S1000000_13(it, 14), 32));
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C15NB data = (C15NB) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        String strLIZ = C15NM.LIZ(data);
        if (strLIZ.length() > 0 && 1 != 0) {
            C555440Ljf c555440Ljf = new C555440Ljf(null);
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LJIJJ = true;
            frescoLoadParams.LJJIJIL = true;
            c555440Ljf.LIZ("cause_SteakImpl.preLoad");
            FrescoLoadParams frescoLoadParams2 = c555440Ljf.LIZ;
            frescoLoadParams2.LIZLLL = strLIZ;
            ImFrescoHelper.loadFresco(frescoLoadParams2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        DetailUIConfig DetailUIConfig = (DetailUIConfig) obj;
        Intrinsics.checkNotNullParameter(DetailUIConfig, "$this$DetailUIConfig");
        Boolean bool = Boolean.FALSE;
        DetailUIConfig.LIZ = bool;
        DetailUIConfig.LIZIZ = bool;
        DetailUIConfig.LIZJ = bool;
        DetailUIConfig.setShowTitle(bool);
        DetailUIConfig.LJI = Boolean.TRUE;
        DetailUIConfig.LJII = bool;
        DetailUIConfig.LJIIIIZZ = bool;
        DetailUIConfig.setEnablePullUp2Leave(bool);
        DetailUIConfig.setEnableAutoPlay(bool);
        DetailUIConfig.setDisableCoinPendant(true);
        DetailUIConfig.setShowCameraIcon(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        IMediaItem iMediaItem;
        InterfaceC568000M9j it = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((it instanceof IMediaItem) && (iMediaItem = (IMediaItem) it) != null) {
            return new C567520M7n(C0M9E.LIZIZ(iMediaItem), C0M9E.LIZIZ(iMediaItem));
        }
        return new C567520M7n(it.getPath(), it.getPath());
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C569180MDx event = (C569180MDx) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<T> it = event.LIZ.iterator();
        while (it.hasNext()) {
            ChanFeedVideoStruct chanFeedVideoStruct = ((Aweme) it.next()).chanFeedVideo;
            if (chanFeedVideoStruct != null) {
                chanFeedVideoStruct.source = "unconsumed_data";
            }
        }
        C1B0L.LIZ.clear();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C546410LOi components = (C546410LOi) obj;
        Intrinsics.checkNotNullParameter(components, "$this$components");
        if (C3123012w.LIZ) {
            components.LIZ(new C561740Ltp());
        }
        if (PostLocatePreLoadKevaUtil.LIZ() && PreloadPostLocateExp.LIZ()) {
            components.LIZ(new C561760Ltr());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("click create aigc, load tool plugin failed, ");
        sb.append(C0LXP.LIZ(it));
        RelationLog.i("qr_log", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        TaskItem it = (TaskItem) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy(it.id, it.kind, it.itemKey, it.providerKey, it.groupId, it.groupKey, it.params, it.cost, TaskState.Deleted, it.reason, it.error, it.dependencies);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        DetailUIConfig DetailUIConfig = (DetailUIConfig) obj;
        Intrinsics.checkNotNullParameter(DetailUIConfig, "$this$DetailUIConfig");
        Boolean bool = Boolean.FALSE;
        DetailUIConfig.LIZIZ = bool;
        DetailUIConfig.setShowCameraIcon(false);
        DetailUIConfig.setEnablePullUp2Leave(Boolean.TRUE);
        DetailUIConfig.LIZJ = bool;
        DetailUIConfig.LJIIJ = " ";
        DetailUIConfig.LJI = bool;
        DetailUIConfig.LJIIIIZZ = bool;
        DetailUIConfig.LJIILIIL = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        PublisherRes it = (PublisherRes) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int i = it.LIZIZ;
        PublisherRes.Status status = it.LIZJ;
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMediasGroupByFolderObservable distinct ");
        sb.append(i);
        C1G59.LJIILJJIL(c418110GKw, "MediaRepoManager", StringBuilderCache.release(sb));
        return TuplesKt.to(Integer.valueOf(i), status);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C551170Lcm style = (C551170Lcm) obj;
        Intrinsics.checkNotNullParameter(style, "$this$style");
        C551240Lct c551240Lct = C551240Lct.a;
        style.getClass();
        Intrinsics.checkNotNullParameter(c551240Lct, "<set-?>");
        style.LJFF = c551240Lct;
        style.LIZ(get$arr$(45));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        int i;
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue != 1 && iIntValue != 2) {
            i = iIntValue;
        } else {
            i = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentEmbedLoadMoreState: collapseNext ");
        sb.append(iIntValue);
        sb.append(" -> ");
        sb.append(i);
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        IMediaItem iMediaItem;
        InterfaceC568000M9j it = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((it instanceof IMediaItem) && (iMediaItem = (IMediaItem) it) != null) {
            return new C567520M7n(C0M9E.LIZIZ(iMediaItem), C0M9E.LIZIZ(iMediaItem));
        }
        return new C567520M7n(it.getPath(), it.getPath());
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        IMediaItem iMediaItem;
        InterfaceC568000M9j it = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((it instanceof IMediaItem) && (iMediaItem = (IMediaItem) it) != null) {
            return new C567520M7n(C0M9E.LIZIZ(iMediaItem), C0M9E.LIZIZ(iMediaItem));
        }
        return new C567520M7n(it.getPath(), it.getPath());
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        TaskItem it = (TaskItem) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Long groupId = it.getGroupId();
        if (groupId != null) {
            long jLongValue = groupId.longValue();
            return TuplesKt.to(Long.valueOf(jLongValue), TuplesKt.to(Long.valueOf(jLongValue), it.getProviderKey()));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        TaskItem taskItem = (TaskItem) obj;
        Intrinsics.checkNotNullParameter(taskItem, "taskItem");
        if (taskItem.getState().ableToRetry()) {
            return taskItem.copy(taskItem.id, taskItem.kind, taskItem.itemKey, taskItem.providerKey, taskItem.groupId, taskItem.groupKey, taskItem.params, taskItem.cost, TaskState.Waiting, null, null, taskItem.dependencies);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        return Boolean.valueOf(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 3, 5, 6}).contains(Integer.valueOf(((RichTextInfo) obj).getInfoType())));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        NoticeState setState = (NoticeState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new C581130Mk0(new C581230MkA((CharSequence) "", 2, (SystemContent.Key[]) null, (int[]) (0 == true ? 1 : 0), 28)), setState.isWallpaperSet, setState.belowInfo, setState.msg, setState.content, setState.smartAssistantTipsData, setState.groupNoticeData, setState.noticeViewMaxWidth);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        UploadTaskItemId uploadTaskItemId;
        TaskItem it = (TaskItem) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Object obj2 = it.getParams().getInner().get(UploadTaskItemId.class);
        Long lValueOf = null;
        if (obj2 == null || (uploadTaskItemId = (UploadTaskItemId) obj2) == null || (lValueOf = Long.valueOf(uploadTaskItemId.getInner())) == null) {
            LogHelper logHelper = LogHelper.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Found item has no param UploadTaskItemId,");
            sb.append(" make sure UploadTaskItemId has been put into params, and task kind is correct! ");
            sb.append(it);
            logHelper.e("UploadService", StringBuilderCache.release(sb));
        }
        return lValueOf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        BackFlowState setState = (BackFlowState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        int color = ImResUtilKt.getColor(R.color.BGPrimary);
        int color2 = ImResUtilKt.getColor(R.color.BGInput);
        return setState.copy(setState.noticeText, setState.icon, setState.title, setState.btnText, Integer.valueOf(ImResUtilKt.getColor(R.color.__res_0x7f060f4e)), Integer.valueOf(R.drawable.im_bg_notice_msg_wallpaper), Integer.valueOf(color), setState.btnTextColor, Integer.valueOf(color2), setState.joinClick, setState.attachCallback);
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        int color;
        BackFlowState setState = (BackFlowState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        if (TiktokSkinHelper.isNightMode()) {
            color = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0FFFFFFF");
        } else {
            color = ImResUtilKt.getColor(R.color.__res_0x7f060040);
        }
        int color2 = ImResUtilKt.getColor(R.color.__res_0x7f060056);
        return setState.copy(setState.noticeText, setState.icon, setState.title, setState.btnText, Integer.valueOf(ImResUtilKt.getColor(R.color.__res_0x7f060198)), 0, Integer.valueOf(color), setState.btnTextColor, Integer.valueOf(color2), setState.joinClick, setState.attachCallback);
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        Boolean boolValueOf;
        IMUser iMUser = (IMUser) obj;
        IMWidgetManager iMWidgetManager = IMWidgetManager.LIZ;
        if (IMWidgetManager.LIZLLL().LJIIJJI(iMUser)) {
            iMWidgetManager.LIZIZ("user_update");
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onUserUpdate:isBlocked=");
            Integer numValueOf = null;
            if (iMUser != null) {
                boolValueOf = Boolean.valueOf(iMUser.isBlocked());
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            sb.append(", followStatus=");
            if (iMUser != null) {
                numValueOf = Integer.valueOf(iMUser.getFollowStatus());
            }
            sb.append(numValueOf);
            IMLog.i(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        Integer numValueOf;
        IMMember imMember = (IMMember) obj;
        Intrinsics.checkNotNullParameter(imMember, "imMember");
        Member member = imMember.getMember();
        if (member != null) {
            numValueOf = Integer.valueOf(member.getRole());
        } else {
            numValueOf = null;
        }
        int value = GroupRole.OWNER.getValue();
        if (numValueOf != null && numValueOf.intValue() == value) {
            return GroupMemberContactPickerHelper.HeadRoleEnum.OWNER.getHeadId();
        }
        int value2 = GroupRole.MANAGER.getValue();
        if (numValueOf != null && numValueOf.intValue() == value2) {
            return GroupMemberContactPickerHelper.HeadRoleEnum.MANAGER.getHeadId();
        }
        return GroupMemberContactPickerHelper.HeadRoleEnum.ORDINARY.getHeadId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = C0FDZ.LIZ(392);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        C555440Ljf c555440Ljf = new C555440Ljf(imageView);
        c555440Ljf.LIZ.LIZLLL = ((C0CXI) ABMangoOutShareSetting.LIZIZ.getValue()).LIZ();
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        float f = 20;
        builderNewBuilder.LJFF = new C1892540zEv(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), 0.0f, 0.0f);
        CircleOptions circleOptionsBuild = builderNewBuilder.build();
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJJ = circleOptionsBuild;
        ImFrescoHelper.loadFresco(frescoLoadParams);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C1AGN bindEmpty = (C1AGN) obj;
        Intrinsics.checkNotNullParameter(bindEmpty, "$this$bindEmpty");
        View view = bindEmpty.getView(R.id.f83);
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.dux.vacant.DuxVacantView");
        DuxVacantView duxVacantView = (DuxVacantView) view;
        Context context = duxVacantView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        duxVacantView.setStatusImage(ThemeHelperKt.getLightDrawable(context, R.drawable.__res_0x7f08347f));
        duxVacantView.getTitleView().setText("暂无活动");
        duxVacantView.getTitleView().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxVacantView.getContext(), R.color.__res_0x7f0601ae));
        TextView titleView = duxVacantView.getTitleView();
        Intrinsics.checkNotNullParameter(titleView, "<this>");
        titleView.setTextSize(1, 15.0f);
        duxVacantView.setAlignment(DuxVacantView.Alignment.CENTER);
        ViewExtensionsKt.makeGone(duxVacantView.getBtnView());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        TaskItem taskItem = (TaskItem) obj;
        Intrinsics.checkNotNullParameter(taskItem, "taskItem");
        if (taskItem.getState() != TaskState.Waiting) {
            LogHelper logHelper = LogHelper.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(taskItem);
            sb.append(" Is there any bugs? Current state is not waiting, and repo mark taskItem as running");
            logHelper.e("TaskService", StringBuilderCache.release(sb));
        }
        return taskItem.copy(taskItem.id, taskItem.kind, taskItem.itemKey, taskItem.providerKey, taskItem.groupId, taskItem.groupKey, taskItem.params, taskItem.cost, TaskState.Running, null, null, taskItem.dependencies);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0060 A[PHI: r0
      0x0060: PHI (r0v10 com.ss.android.ugc.aweme.base.model.UrlModel) = (r0v6 com.ss.android.ugc.aweme.base.model.UrlModel), (r0v15 com.ss.android.ugc.aweme.base.model.UrlModel) binds: [B:31:0x005e, B:16:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$71(kotlin.jvm.internal.AFLambdaS367S0000000_13 r7, java.lang.Object r8) {
        /*
            com.ss.android.ugc.aweme.feed.model.Aweme r8 = (com.ss.android.ugc.aweme.feed.model.Aweme) r8
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r5 = 0
            r6 = 1
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r8.lvideoBrief
            if (r0 == 0) goto L35
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r0.albumInfo
            if (r0 == 0) goto L35
            java.util.List<com.ss.ugc.aweme.LVideoCoverStruct> r0 = r0.coverList
            if (r0 == 0) goto L35
            java.util.Iterator r4 = r0.iterator()
        L1a:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L74
            java.lang.Object r3 = r4.next()
            r0 = r3
            com.ss.ugc.aweme.LVideoCoverStruct r0 = (com.ss.ugc.aweme.LVideoCoverStruct) r0
            long r1 = r0.style
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 != 0) goto L1a
        L2d:
            com.ss.ugc.aweme.LVideoCoverStruct r3 = (com.ss.ugc.aweme.LVideoCoverStruct) r3
            if (r3 == 0) goto L35
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r3.cover
            if (r0 != 0) goto L60
        L35:
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r8.lvideoBrief
            if (r0 == 0) goto L71
            com.ss.ugc.aweme.EpisodeInfoStructNew r0 = r0.episodeInfo
            if (r0 == 0) goto L71
            java.util.List<com.ss.ugc.aweme.LVideoCoverStruct> r0 = r0.coverList
            if (r0 == 0) goto L71
            java.util.Iterator r4 = r0.iterator()
        L45:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L72
            java.lang.Object r3 = r4.next()
            r0 = r3
            com.ss.ugc.aweme.LVideoCoverStruct r0 = (com.ss.ugc.aweme.LVideoCoverStruct) r0
            long r1 = r0.style
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 != 0) goto L45
        L58:
            com.ss.ugc.aweme.LVideoCoverStruct r3 = (com.ss.ugc.aweme.LVideoCoverStruct) r3
            if (r3 == 0) goto L71
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r3.cover
            if (r0 == 0) goto L71
        L60:
            X.08hE r5 = new X.08hE
            java.lang.String r1 = r0.getUri()
            if (r1 != 0) goto L6a
            java.lang.String r1 = ""
        L6a:
            java.util.List r0 = r0.getUrlList()
            r5.<init>(r1, r0)
        L71:
            return r5
        L72:
            r3 = r5
            goto L58
        L74:
            r3 = r5
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS367S0000000_13.invoke$71(kotlin.jvm.internal.AFLambdaS367S0000000_13, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        TaskItem taskItem = (TaskItem) obj;
        Intrinsics.checkNotNullParameter(taskItem, "taskItem");
        int i = TaskService.WhenMappings.$EnumSwitchMapping$1[taskItem.getState().ordinal()];
        if (i != 1 && i != 2) {
            return taskItem.copy(taskItem.id, taskItem.kind, taskItem.itemKey, taskItem.providerKey, taskItem.groupId, taskItem.groupKey, taskItem.params, taskItem.cost, TaskState.Succeeded, null, null, taskItem.dependencies);
        }
        LogHelper logHelper = LogHelper.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("We cannot change taskItem state to success, because taskItem state is ");
        sb.append(taskItem.getState());
        logHelper.e("TaskService", StringBuilderCache.release(sb));
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C2Feed c2Feed = (C2Feed) obj;
        Intrinsics.checkNotNullParameter(c2Feed, "c2Feed");
        Context context = c2Feed.c.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DuxVacantView duxVacantView = new DuxVacantView(context, null, null, 14);
        TextView descView = duxVacantView.getDescView();
        descView.setText("没有更多内容了");
        descView.setPadding(0, 0, 0, 0);
        descView.setTextSize(2, 14.0f);
        ViewGroup.LayoutParams layoutParams = descView.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(descView, marginLayoutParams);
            ViewExtensionsKt.makeGone(duxVacantView.getTitleView());
            ViewExtensionsKt.makeGone(duxVacantView.getBtnView());
            ViewExtensionsKt.makeGone(duxVacantView.getSolutionEntranceView());
            duxVacantView.disableAutoFitImageSize();
            duxVacantView.setStatusImageSize(DuxVacantView.StatusImageSize.STANDARD);
            duxVacantView.setStatusImage(ContextCompat.getDrawable(duxVacantView.getRootView().getContext(), R.drawable.__res_0x7f083473));
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2, 48);
            layoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxVacantView, layoutParams2);
            return duxVacantView;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C2Feed c2Feed = (C2Feed) obj;
        Intrinsics.checkNotNullParameter(c2Feed, "c2Feed");
        Context context = c2Feed.c.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DuxVacantView duxVacantView = new DuxVacantView(context, null, null, 14);
        TextView descView = duxVacantView.getDescView();
        descView.setText("请检查网络连接后重试");
        descView.setPadding(0, 0, 0, 0);
        descView.setTextSize(2, 14.0f);
        ViewGroup.LayoutParams layoutParams = descView.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(descView, marginLayoutParams);
            DuxButton btnView = duxVacantView.getBtnView();
            btnView.setText("重试");
            ViewGroup.LayoutParams layoutParams2 = btnView.getLayoutParams();
            if (layoutParams2 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                marginLayoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 165, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(btnView, marginLayoutParams2);
                ViewExtensionsKt.makeGone(duxVacantView.getTitleView());
                ViewExtensionsKt.makeGone(duxVacantView.getSolutionEntranceView());
                ViewExtensionsKt.makeGone(duxVacantView.getStatusImageView());
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2, 48);
                layoutParams3.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxVacantView, layoutParams3);
                duxVacantView.setOnGuideBtnClickListener(new ACListenerS42S0100000_4(c2Feed, 77));
                return duxVacantView;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C2Feed c2Feed = (C2Feed) obj;
        Intrinsics.checkNotNullParameter(c2Feed, "c2Feed");
        Context context = c2Feed.c.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DuxVacantView duxVacantView = new DuxVacantView(context, null, null, 14);
        TextView descView = duxVacantView.getDescView();
        descView.setText("没有更多内容了");
        descView.setPadding(0, 0, 0, 0);
        descView.setTextSize(2, 14.0f);
        ViewGroup.LayoutParams layoutParams = descView.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(descView, marginLayoutParams);
            ViewExtensionsKt.makeGone(duxVacantView.getTitleView());
            ViewExtensionsKt.makeGone(duxVacantView.getBtnView());
            ViewExtensionsKt.makeGone(duxVacantView.getSolutionEntranceView());
            duxVacantView.disableAutoFitImageSize();
            duxVacantView.setStatusImageSize(DuxVacantView.StatusImageSize.STANDARD);
            duxVacantView.setStatusImage(ContextCompat.getDrawable(duxVacantView.getRootView().getContext(), R.drawable.__res_0x7f083473));
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2, 48);
            layoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxVacantView, layoutParams2);
            return duxVacantView;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C2Feed c2Feed = (C2Feed) obj;
        Intrinsics.checkNotNullParameter(c2Feed, "c2Feed");
        Context context = c2Feed.c.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DuxVacantView duxVacantView = new DuxVacantView(context, null, null, 14);
        TextView descView = duxVacantView.getDescView();
        descView.setText("请检查网络连接后重试");
        descView.setPadding(0, 0, 0, 0);
        descView.setTextSize(2, 14.0f);
        ViewGroup.LayoutParams layoutParams = descView.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(descView, marginLayoutParams);
            DuxButton btnView = duxVacantView.getBtnView();
            btnView.setText("重试");
            ViewGroup.LayoutParams layoutParams2 = btnView.getLayoutParams();
            if (layoutParams2 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                marginLayoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 165, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(btnView, marginLayoutParams2);
                ViewExtensionsKt.makeGone(duxVacantView.getTitleView());
                ViewExtensionsKt.makeGone(duxVacantView.getSolutionEntranceView());
                ViewExtensionsKt.makeGone(duxVacantView.getStatusImageView());
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2, 48);
                layoutParams3.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxVacantView, layoutParams3);
                duxVacantView.setOnGuideBtnClickListener(new ACListenerS42S0100000_4(c2Feed, 255));
                return duxVacantView;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C2Feed c2Feed = (C2Feed) obj;
        Intrinsics.checkNotNullParameter(c2Feed, "c2Feed");
        Context context = c2Feed.c.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DuxVacantView duxVacantView = new DuxVacantView(context, null, null, 14);
        TextView descView = duxVacantView.getDescView();
        descView.setText("没有更多内容了");
        descView.setPadding(0, 0, 0, 0);
        descView.setTextSize(2, 14.0f);
        ViewGroup.LayoutParams layoutParams = descView.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(descView, marginLayoutParams);
            ViewExtensionsKt.makeGone(duxVacantView.getTitleView());
            ViewExtensionsKt.makeGone(duxVacantView.getBtnView());
            ViewExtensionsKt.makeGone(duxVacantView.getSolutionEntranceView());
            duxVacantView.disableAutoFitImageSize();
            duxVacantView.setStatusImageSize(DuxVacantView.StatusImageSize.STANDARD);
            duxVacantView.setStatusImage(ContextCompat.getDrawable(duxVacantView.getRootView().getContext(), R.drawable.__res_0x7f083473));
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2, 48);
            layoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxVacantView, layoutParams2);
            return duxVacantView;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS367S0000000_13 aFLambdaS367S0000000_13, Object obj) {
        C2Feed c2Feed = (C2Feed) obj;
        Intrinsics.checkNotNullParameter(c2Feed, "c2Feed");
        Context context = c2Feed.c.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DuxVacantView duxVacantView = new DuxVacantView(context, null, null, 14);
        TextView descView = duxVacantView.getDescView();
        descView.setText("请检查网络连接后重试");
        descView.setPadding(0, 0, 0, 0);
        descView.setTextSize(2, 14.0f);
        ViewGroup.LayoutParams layoutParams = descView.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(descView, marginLayoutParams);
            DuxButton btnView = duxVacantView.getBtnView();
            btnView.setText("重试");
            ViewGroup.LayoutParams layoutParams2 = btnView.getLayoutParams();
            if (layoutParams2 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                marginLayoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 165, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(btnView, marginLayoutParams2);
                ViewExtensionsKt.makeGone(duxVacantView.getTitleView());
                ViewExtensionsKt.makeGone(duxVacantView.getSolutionEntranceView());
                ViewExtensionsKt.makeGone(duxVacantView.getStatusImageView());
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2, 48);
                layoutParams3.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxVacantView, layoutParams3);
                duxVacantView.setOnGuideBtnClickListener(new ACListenerS42S0100000_4(c2Feed, 257));
                return duxVacantView;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }
}

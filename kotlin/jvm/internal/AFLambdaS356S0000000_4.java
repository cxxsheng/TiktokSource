package kotlin.jvm.internal;

import X.AnonymousClass0124;
import X.C03B7;
import X.C03HC;
import X.C087Y;
import X.C08EM;
import X.C092P;
import X.C094Z;
import X.C099G;
import X.C09JC;
import X.C09LM;
import X.C0FF8;
import X.C0FQE;
import X.C1295300jhd;
import X.C14BS;
import X.C1684210tou;
import X.C1695730u7U;
import X.C1975207hj;
import X.C1987207jf;
import X.C19929112rW;
import X.C2038307ru;
import X.C20690415r1;
import X.C21083087q;
import X.C2174808Xf;
import X.C2227308hI;
import X.C2272281Dq3;
import X.C23568095f;
import X.C2398509Lg;
import X.C2398909Lk;
import X.C779860Ubl;
import X.C853520XTn;
import X.C951690alQ;
import Y.ASListenerS1S0100000_4;
import android.app.Dialog;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import cn.everphoto.utils.GsonUtil;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.HttpException;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.portrait.api.PortraitCenterService;
import com.ss.android.portrait.api.PortraitType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.model.WatermarkBaseResponse;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.detail.ui.PoiCollectionVideoDetailViewHolder;
import com.ss.android.ugc.aweme.detail.ui.PoiFlippedRestaurantVideoViewHolder;
import com.ss.android.ugc.aweme.detail.ui.PoiLynxCardVideoViewHolder;
import com.ss.android.ugc.aweme.detail.ui.PoiRankDetailFeedVideoViewHolder;
import com.ss.android.ugc.aweme.detail.ui.PoiRoomBookVideoViewHolder;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draw.ab.FixCommentDialogConflictAb;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.cache.DLiteFeedCacheStateManager;
import com.ss.android.ugc.aweme.feed.feedtypeconfig.LiveFeedTypeConfigKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.model.longvideo.GuideConfig;
import com.ss.android.ugc.aweme.feed.model.longvideo.RevisitGuide;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstractSections;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.VideoScalingParams;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.longervideo.service.LongerVideoProxyService;
import com.ss.android.ugc.aweme.lvideo.filter.ResultType;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.LVTBaseResponse;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.PageState;
import com.ss.android.ugc.aweme.ml.video.chapter.ChapterService;
import com.ss.android.ugc.aweme.ml.video.model.FeedItemListV2;
import com.ss.android.ugc.aweme.ml.video.utils.LVTheaterRevisitHelper;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.projectscreen_api.util.CastExtensionKt;
import com.ss.android.ugc.aweme.projectscreen_impl.exp.CastSettingHelper;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.preset.effectugc.MaterialGetPreciseUserInfoResponse;
import com.ss.android.ugc.aweme.sticker.preset.effectugc.MediaUserInfo;
import com.ss.android.ugc.aweme.teen.commonfeed.pinch.TeenCleanModeControlModule;
import com.ss.android.ugc.aweme.teen.commonfeed.speed.landscape.TeenLandscapeSpeedSelectorPanelModule;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.CoCreatorStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.SeriesContentStruct;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import defpackage.v2;
import io.reactivex.Observable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public class AFLambdaS356S0000000_4 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(668);
    public final int $t;

    public static AFLambdaS356S0000000_4 get$arr$(int i) {
        AFLambdaS356S0000000_4 aFLambdaS356S0000000_4 = (AFLambdaS356S0000000_4) arr$.get(i);
        if (aFLambdaS356S0000000_4 != null) {
            return aFLambdaS356S0000000_4;
        }
        arr$.compareAndSet(i, null, new AFLambdaS356S0000000_4(i));
        return (AFLambdaS356S0000000_4) arr$.get(i);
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
            case 215:
                return invoke$215(this, obj);
            case 216:
                return invoke$216(this, obj);
            case 217:
                return invoke$217(this, obj);
            case 218:
                return invoke$218(this, obj);
            case 219:
                return invoke$219(this, obj);
            case 220:
                return invoke$220(this, obj);
            case 221:
                return invoke$221(this, obj);
            case 222:
                return invoke$222(this, obj);
            case 223:
                return invoke$223(this, obj);
            case 224:
                return invoke$224(this, obj);
            case 225:
                return invoke$225(this, obj);
            case 226:
                return invoke$226(this, obj);
            case 227:
                return invoke$227(this, obj);
            case 228:
                return invoke$228(this, obj);
            case 229:
                return invoke$229(this, obj);
            case 230:
                return invoke$230(this, obj);
            case 231:
                return invoke$231(this, obj);
            case 232:
                return invoke$232(this, obj);
            case 233:
                return invoke$233(this, obj);
            case 234:
                return invoke$234(this, obj);
            case 235:
                return invoke$235(this, obj);
            case 236:
                return invoke$236(this, obj);
            case 237:
                return invoke$237(this, obj);
            case 238:
                return invoke$238(this, obj);
            case 239:
                return invoke$239(this, obj);
            case ReportExperiment.MASK_REPORT /* 240 */:
                return invoke$240(this, obj);
            case 241:
                return invoke$241(this, obj);
            case 242:
                return invoke$242(this, obj);
            case 243:
                return invoke$243(this, obj);
            case 244:
                return invoke$244(this, obj);
            case 245:
                return invoke$245(this, obj);
            case 246:
                return invoke$246(this, obj);
            case 247:
                return invoke$247(this, obj);
            case 248:
                return invoke$248(this, obj);
            case 249:
                return invoke$249(this, obj);
            case 250:
                return invoke$250(this, obj);
            case 251:
                return invoke$251(this, obj);
            case 252:
                return invoke$252(this, obj);
            case 253:
                return invoke$253(this, obj);
            case 254:
                return invoke$254(this, obj);
            case 255:
                return invoke$255(this, obj);
            case 256:
                return invoke$256(this, obj);
            case 257:
                return invoke$257(this, obj);
            case 258:
                return invoke$258(this, obj);
            case 259:
                return invoke$259(this, obj);
            case 260:
                return invoke$260(this, obj);
            case 261:
                return invoke$261(this, obj);
            case 262:
                return invoke$262(this, obj);
            case 263:
                return invoke$263(this, obj);
            case 264:
                return invoke$264(this, obj);
            case 265:
                return invoke$265(this, obj);
            case 266:
                return invoke$266(this, obj);
            case 267:
                return invoke$267(this, obj);
            case 268:
                return invoke$268(this, obj);
            case 269:
                return invoke$269(this, obj);
            case 270:
                return invoke$270(this, obj);
            case 271:
                return invoke$271(this, obj);
            case 272:
                return invoke$272(this, obj);
            case 273:
                return invoke$273(this, obj);
            case 274:
                return invoke$274(this, obj);
            case 275:
                return invoke$275(this, obj);
            case 276:
                return invoke$276(this, obj);
            case 277:
                return invoke$277(this, obj);
            case 278:
                return invoke$278(this, obj);
            case 279:
                return invoke$279(this, obj);
            case 280:
                return invoke$280(this, obj);
            case 281:
                return invoke$281(this, obj);
            case 282:
                return invoke$282(this, obj);
            case 283:
                return invoke$283(this, obj);
            case 284:
                return invoke$284(this, obj);
            case 285:
                return invoke$285(this, obj);
            case 286:
                return invoke$286(this, obj);
            case 287:
                return invoke$287(this, obj);
            case 288:
                return invoke$288(this, obj);
            case 289:
                return invoke$289(this, obj);
            case 290:
                return invoke$290(this, obj);
            case 291:
                return invoke$291(this, obj);
            case 292:
                return invoke$292(this, obj);
            case 293:
                return invoke$293(this, obj);
            case 294:
                return invoke$294(this, obj);
            case 295:
                return invoke$295(this, obj);
            case 296:
                return invoke$296(this, obj);
            case 297:
                return invoke$297(this, obj);
            case 298:
                return invoke$298(this, obj);
            case 299:
                return invoke$299(this, obj);
            case 300:
                return invoke$300(this, obj);
            case 301:
                return invoke$301(this, obj);
            case 302:
                return invoke$302(this, obj);
            case 303:
                return invoke$303(this, obj);
            case 304:
                return invoke$304(this, obj);
            case 305:
                return invoke$305(this, obj);
            case 306:
                return invoke$306(this, obj);
            case 307:
                return invoke$307(this, obj);
            case 308:
                return invoke$308(this, obj);
            case 309:
                return invoke$309(this, obj);
            case 310:
                return invoke$310(this, obj);
            case 311:
                return invoke$311(this, obj);
            case 312:
                return invoke$312(this, obj);
            case 313:
                return invoke$313(this, obj);
            case 314:
                return invoke$314(this, obj);
            case 315:
                return invoke$315(this, obj);
            case 316:
                return invoke$316(this, obj);
            case 317:
                return invoke$317(this, obj);
            case 318:
                return invoke$318(this, obj);
            case 319:
                return invoke$319(this, obj);
            case 320:
                return invoke$320(this, obj);
            case 321:
                return invoke$321(this, obj);
            case 322:
                return invoke$322(this, obj);
            case 323:
                return invoke$323(this, obj);
            case 324:
                return invoke$324(this, obj);
            case 325:
                return invoke$325(this, obj);
            case 326:
                return invoke$326(this, obj);
            case 327:
                return invoke$327(this, obj);
            case 328:
                return invoke$328(this, obj);
            case 329:
                return invoke$329(this, obj);
            case 330:
                return invoke$330(this, obj);
            case 331:
                return invoke$331(this, obj);
            case 332:
                return invoke$332(this, obj);
            case 333:
                return invoke$333(this, obj);
            case 334:
                return invoke$334(this, obj);
            case 335:
                return invoke$335(this, obj);
            case 336:
                return invoke$336(this, obj);
            case 337:
                return invoke$337(this, obj);
            case 338:
                return invoke$338(this, obj);
            case 339:
                return invoke$339(this, obj);
            case 340:
                return invoke$340(this, obj);
            case 341:
                return invoke$341(this, obj);
            case 342:
                return invoke$342(this, obj);
            case 343:
                return invoke$343(this, obj);
            case 344:
                return invoke$344(this, obj);
            case 345:
                return invoke$345(this, obj);
            case 346:
                return invoke$346(this, obj);
            case 347:
                return invoke$347(this, obj);
            case 348:
                return invoke$348(this, obj);
            case 349:
                return invoke$349(this, obj);
            case 350:
                return invoke$350(this, obj);
            case 351:
                return invoke$351(this, obj);
            case 352:
                return invoke$352(this, obj);
            case 353:
                return invoke$353(this, obj);
            case 354:
                return invoke$354(this, obj);
            case 355:
                return invoke$355(this, obj);
            case 356:
                return invoke$356(this, obj);
            case 357:
                return invoke$357(this, obj);
            case 358:
                return invoke$358(this, obj);
            case 359:
                return invoke$359(this, obj);
            case 360:
                return invoke$360(this, obj);
            case 361:
                return invoke$361(this, obj);
            case 362:
                return invoke$362(this, obj);
            case 363:
                return invoke$363(this, obj);
            case 364:
                return invoke$364(this, obj);
            case 365:
                return invoke$365(this, obj);
            case 366:
                return invoke$366(this, obj);
            case 367:
                return invoke$367(this, obj);
            case 368:
                return invoke$368(this, obj);
            case 369:
                return invoke$369(this, obj);
            case 370:
                return invoke$370(this, obj);
            case 371:
                return invoke$371(this, obj);
            case 372:
                return invoke$372(this, obj);
            case 373:
                return invoke$373(this, obj);
            case 374:
                return invoke$374(this, obj);
            case 375:
                return invoke$375(this, obj);
            case 376:
                return invoke$376(this, obj);
            case 377:
                return invoke$377(this, obj);
            case 378:
                return invoke$378(this, obj);
            case 379:
                return invoke$379(this, obj);
            case 380:
                return invoke$380(this, obj);
            case 381:
                return invoke$381(this, obj);
            case 382:
                return invoke$382(this, obj);
            case 383:
                return invoke$383(this, obj);
            case 384:
                return invoke$384(this, obj);
            case 385:
                return invoke$385(this, obj);
            case 386:
                return invoke$386(this, obj);
            case 387:
                return invoke$387(this, obj);
            case 388:
                return invoke$388(this, obj);
            case 389:
                return invoke$389(this, obj);
            case 390:
                return invoke$390(this, obj);
            case 391:
                return invoke$391(this, obj);
            case 392:
                return invoke$392(this, obj);
            case 393:
                return invoke$393(this, obj);
            case 394:
                return invoke$394(this, obj);
            case 395:
                return invoke$395(this, obj);
            case 396:
                return invoke$396(this, obj);
            case 397:
                return invoke$397(this, obj);
            case 398:
                return invoke$398(this, obj);
            case 399:
                return invoke$399(this, obj);
            case 400:
                return invoke$400(this, obj);
            case 401:
                return invoke$401(this, obj);
            case 402:
                return invoke$402(this, obj);
            case 403:
                return invoke$403(this, obj);
            case 404:
                return invoke$404(this, obj);
            case 405:
                return invoke$405(this, obj);
            case 406:
                return invoke$406(this, obj);
            case 407:
                return invoke$407(this, obj);
            case 408:
                return invoke$408(this, obj);
            case 409:
                return invoke$409(this, obj);
            case 410:
                return invoke$410(this, obj);
            case 411:
                return invoke$411(this, obj);
            case 412:
                return invoke$412(this, obj);
            case 413:
                return invoke$413(this, obj);
            case 414:
                return invoke$414(this, obj);
            case 415:
                return invoke$415(this, obj);
            case 416:
                return invoke$416(this, obj);
            case 417:
                return invoke$417(this, obj);
            case 418:
                return invoke$418(this, obj);
            case 419:
                return invoke$419(this, obj);
            case 420:
                return invoke$420(this, obj);
            case 421:
                return invoke$421(this, obj);
            case 422:
                return invoke$422(this, obj);
            case 423:
                return invoke$423(this, obj);
            case 424:
                return invoke$424(this, obj);
            case 425:
                return invoke$425(this, obj);
            case 426:
                return invoke$426(this, obj);
            case 427:
                return invoke$427(this, obj);
            case 428:
                return invoke$428(this, obj);
            case 429:
                return invoke$429(this, obj);
            case 430:
                return invoke$430(this, obj);
            case 431:
                return invoke$431(this, obj);
            case 432:
                return invoke$432(this, obj);
            case 433:
                return invoke$433(this, obj);
            case 434:
                return invoke$434(this, obj);
            case 435:
                return invoke$435(this, obj);
            case 436:
                return invoke$436(this, obj);
            case 437:
                return invoke$437(this, obj);
            case 438:
                return invoke$438(this, obj);
            case 439:
                return invoke$439(this, obj);
            case 440:
                return invoke$440(this, obj);
            case 441:
                return invoke$441(this, obj);
            case 442:
                return invoke$442(this, obj);
            case 443:
                return invoke$443(this, obj);
            case 444:
                return invoke$444(this, obj);
            case 445:
                return invoke$445(this, obj);
            case 446:
                return invoke$446(this, obj);
            case 447:
                return invoke$447(this, obj);
            case 448:
                return invoke$448(this, obj);
            case 449:
                return invoke$449(this, obj);
            case 450:
                return invoke$450(this, obj);
            case 451:
                return invoke$451(this, obj);
            case 452:
                return invoke$452(this, obj);
            case 453:
                return invoke$453(this, obj);
            case 454:
                return invoke$454(this, obj);
            case 455:
                return invoke$455(this, obj);
            case 456:
                return invoke$456(this, obj);
            case 457:
                return invoke$457(this, obj);
            case 458:
                return invoke$458(this, obj);
            case 459:
                return invoke$459(this, obj);
            case 460:
                return invoke$460(this, obj);
            case 461:
                return invoke$461(this, obj);
            case 462:
                return invoke$462(this, obj);
            case 463:
                return invoke$463(this, obj);
            case 464:
                return invoke$464(this, obj);
            case 465:
                return invoke$465(this, obj);
            case 466:
                return invoke$466(this, obj);
            case 467:
                return invoke$467(this, obj);
            case 468:
                return invoke$468(this, obj);
            case 469:
                return invoke$469(this, obj);
            case 470:
                return invoke$470(this, obj);
            case 471:
                return invoke$471(this, obj);
            case 472:
                return invoke$472(this, obj);
            case 473:
                return invoke$473(this, obj);
            case 474:
                return invoke$474(this, obj);
            case 475:
                return invoke$475(this, obj);
            case 476:
                return invoke$476(this, obj);
            case 477:
                return invoke$477(this, obj);
            case 478:
                return invoke$478(this, obj);
            case 479:
                return invoke$479(this, obj);
            case 480:
                return invoke$480(this, obj);
            case 481:
                return invoke$481(this, obj);
            case 482:
                return invoke$482(this, obj);
            case 483:
                return invoke$483(this, obj);
            case 484:
                return invoke$484(this, obj);
            case 485:
                return invoke$485(this, obj);
            case 486:
                return invoke$486(this, obj);
            case 487:
                return invoke$487(this, obj);
            case 488:
                return invoke$488(this, obj);
            case 489:
                return invoke$489(this, obj);
            case 490:
                return invoke$490(this, obj);
            case 491:
                return invoke$491(this, obj);
            case 492:
                return invoke$492(this, obj);
            case 493:
                return invoke$493(this, obj);
            case 494:
                return invoke$494(this, obj);
            case 495:
                return invoke$495(this, obj);
            case 496:
                return invoke$496(this, obj);
            case 497:
                return invoke$497(this, obj);
            case 498:
                return invoke$498(this, obj);
            case 499:
                return invoke$499(this, obj);
            case LivePhotoEditExperiments.DEFAULT /* 500 */:
                return invoke$500(this, obj);
            case 501:
                return invoke$501(this, obj);
            case 502:
                return invoke$502(this, obj);
            case 503:
                return invoke$503(this, obj);
            case com.vivo.push.BuildConfig.VERSION_CODE /* 504 */:
                return invoke$504(this, obj);
            case 505:
                return invoke$505(this, obj);
            case 506:
                return invoke$506(this, obj);
            case 507:
                return invoke$507(this, obj);
            case 508:
                return invoke$508(this, obj);
            case 509:
                return invoke$509(this, obj);
            case MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR /* 510 */:
                return invoke$510(this, obj);
            case MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME /* 511 */:
                return invoke$511(this, obj);
            case 512:
                return invoke$512(this, obj);
            case MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID /* 513 */:
                return invoke$513(this, obj);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE /* 514 */:
                return invoke$514(this, obj);
            case 515:
                return invoke$515(this, obj);
            case 516:
                return invoke$516(this, obj);
            case 517:
                return invoke$517(this, obj);
            case 518:
                return invoke$518(this, obj);
            case 519:
                return invoke$519(this, obj);
            case 520:
                return invoke$520(this, obj);
            case 521:
                return invoke$521(this, obj);
            case 522:
                return invoke$522(this, obj);
            case 523:
                return invoke$523(this, obj);
            case 524:
                return invoke$524(this, obj);
            case 525:
                return invoke$525(this, obj);
            case 526:
                return invoke$526(this, obj);
            case 527:
                return invoke$527(this, obj);
            case 528:
                return invoke$528(this, obj);
            case 529:
                return invoke$529(this, obj);
            case 530:
                return invoke$530(this, obj);
            case 531:
                return invoke$531(this, obj);
            case 532:
                return invoke$532(this, obj);
            case 533:
                return invoke$533(this, obj);
            case 534:
                return invoke$534(this, obj);
            case 535:
                return invoke$535(this, obj);
            case 536:
                return invoke$536(this, obj);
            case 537:
                return invoke$537(this, obj);
            case 538:
                return invoke$538(this, obj);
            case 539:
                return invoke$539(this, obj);
            case 540:
                return invoke$540(this, obj);
            case 541:
                return invoke$541(this, obj);
            case 542:
                return invoke$542(this, obj);
            case 543:
                return invoke$543(this, obj);
            case 544:
                return invoke$544(this, obj);
            case 545:
                return invoke$545(this, obj);
            case 546:
                return invoke$546(this, obj);
            case 547:
                return invoke$547(this, obj);
            case 548:
                return invoke$548(this, obj);
            case 549:
                return invoke$549(this, obj);
            case 550:
                return invoke$550(this, obj);
            case 551:
                return invoke$551(this, obj);
            case 552:
                return invoke$552(this, obj);
            case 553:
                return invoke$553(this, obj);
            case 554:
                return invoke$554(this, obj);
            case 555:
                return invoke$555(this, obj);
            case 556:
                return invoke$556(this, obj);
            case 557:
                return invoke$557(this, obj);
            case 558:
                return invoke$558(this, obj);
            case 559:
                return invoke$559(this, obj);
            case 560:
                return invoke$560(this, obj);
            case 561:
                return invoke$561(this, obj);
            case 562:
                return invoke$562(this, obj);
            case 563:
                return invoke$563(this, obj);
            case 564:
                return invoke$564(this, obj);
            case 565:
                return invoke$565(this, obj);
            case 566:
                return invoke$566(this, obj);
            case 567:
                return invoke$567(this, obj);
            case 568:
                return invoke$568(this, obj);
            case 569:
                return invoke$569(this, obj);
            case 570:
                return invoke$570(this, obj);
            case 571:
                return invoke$571(this, obj);
            case 572:
                return invoke$572(this, obj);
            case 573:
                return invoke$573(this, obj);
            case 574:
                return invoke$574(this, obj);
            case 575:
                return invoke$575(this, obj);
            case 576:
                return invoke$576(this, obj);
            case 577:
                return invoke$577(this, obj);
            case 578:
                return invoke$578(this, obj);
            case 579:
                return invoke$579(this, obj);
            case 580:
                return invoke$580(this, obj);
            case 581:
                return invoke$581(this, obj);
            case 582:
                return invoke$582(this, obj);
            case 583:
                return invoke$583(this, obj);
            case 584:
                return invoke$584(this, obj);
            case 585:
                return invoke$585(this, obj);
            case 586:
                return invoke$586(this, obj);
            case 587:
                return invoke$587(this, obj);
            case 588:
                return invoke$588(this, obj);
            case 589:
                return invoke$589(this, obj);
            case 590:
                return invoke$590(this, obj);
            case 591:
                return invoke$591(this, obj);
            case 592:
                return invoke$592(this, obj);
            case 593:
                return invoke$593(this, obj);
            case 594:
                return invoke$594(this, obj);
            case 595:
                return invoke$595(this, obj);
            case 596:
                return invoke$596(this, obj);
            case 597:
                return invoke$597(this, obj);
            case 598:
                return invoke$598(this, obj);
            case 599:
                return invoke$599(this, obj);
            case 600:
                return invoke$600(this, obj);
            case 601:
                return invoke$601(this, obj);
            case 602:
                return invoke$602(this, obj);
            case 603:
                return invoke$603(this, obj);
            case 604:
                return invoke$604(this, obj);
            case 605:
                return invoke$605(this, obj);
            case 606:
                return invoke$606(this, obj);
            case 607:
                return invoke$607(this, obj);
            case 608:
                return invoke$608(this, obj);
            case 609:
                return invoke$609(this, obj);
            case 610:
                return invoke$610(this, obj);
            case 611:
                return invoke$611(this, obj);
            case 612:
                return invoke$612(this, obj);
            case 613:
                return invoke$613(this, obj);
            case 614:
                return invoke$614(this, obj);
            case 615:
                return invoke$615(this, obj);
            case 616:
                return invoke$616(this, obj);
            case 617:
                return invoke$617(this, obj);
            case 618:
                return invoke$618(this, obj);
            case 619:
                return invoke$619(this, obj);
            case 620:
                return invoke$620(this, obj);
            case 621:
                return invoke$621(this, obj);
            case 622:
                return invoke$622(this, obj);
            case 623:
                return invoke$623(this, obj);
            case 624:
                return invoke$624(this, obj);
            case 625:
                return invoke$625(this, obj);
            case 626:
                return invoke$626(this, obj);
            case 627:
                return invoke$627(this, obj);
            case 628:
                return invoke$628(this, obj);
            case 629:
                return invoke$629(this, obj);
            case 630:
                return invoke$630(this, obj);
            case 631:
                return invoke$631(this, obj);
            case 632:
                return invoke$632(this, obj);
            case 633:
                return invoke$633(this, obj);
            case 634:
                return invoke$634(this, obj);
            case 635:
                return invoke$635(this, obj);
            case 636:
                return invoke$636(this, obj);
            case 637:
                return invoke$637(this, obj);
            case 638:
                return invoke$638(this, obj);
            case 639:
                return invoke$639(this, obj);
            case 640:
                return invoke$640(this, obj);
            case 641:
                return invoke$641(this, obj);
            case 642:
                return invoke$642(this, obj);
            case 643:
                return invoke$643(this, obj);
            case 644:
                return invoke$644(this, obj);
            case 645:
                return invoke$645(this, obj);
            case 646:
                return invoke$646(this, obj);
            case 647:
                return invoke$647(this, obj);
            case 648:
                return invoke$648(this, obj);
            case 649:
                return invoke$649(this, obj);
            case 650:
                return invoke$650(this, obj);
            case 651:
                return invoke$651(this, obj);
            case 652:
                return invoke$652(this, obj);
            case 653:
                return invoke$653(this, obj);
            case 654:
                return invoke$654(this, obj);
            case 655:
                return invoke$655(this, obj);
            case 656:
                return invoke$656(this, obj);
            case 657:
                return invoke$657(this, obj);
            case 658:
                return invoke$658(this, obj);
            case 659:
                return invoke$659(this, obj);
            case 660:
                return invoke$660(this, obj);
            case 661:
                return invoke$661(this, obj);
            case 662:
                return invoke$662(this, obj);
            case 663:
                return invoke$663(this, obj);
            case 664:
                return invoke$664(this, obj);
            case 665:
                return invoke$665(this, obj);
            case 666:
                return invoke$666(this, obj);
            case 667:
                return invoke$667(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS356S0000000_4(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ((Number) obj).floatValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        return String.valueOf((Long) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ((Number) obj).floatValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ((Number) obj).floatValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ((Number) obj).intValue();
        return Constants.ACCEPT_TIME_SEPARATOR_SP;
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ((Number) obj).floatValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Object[] it = (Object[]) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ((Number) obj).floatValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$445(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$448(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        return Boolean.valueOf(obj instanceof PoiUgcFeedItem);
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$455(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$456(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$458(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$459(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$460(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$461(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$462(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$463(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$464(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$493(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$494(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$495(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$496(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$497(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$498(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$499(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$514(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$515(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$519(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        return Boolean.valueOf(obj instanceof PoiUgcFeedItem);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$520(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        return Boolean.valueOf(obj instanceof C2174808Xf);
    }

    public static /* bridge */ /* synthetic */ Object invoke$522(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$524(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$525(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$526(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$527(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$528(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$529(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$550(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ((Number) obj).floatValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$551(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ((Number) obj).floatValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$552(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ((Number) obj).floatValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$553(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$554(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ((Number) obj).floatValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$555(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ((Number) obj).floatValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$556(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ((Number) obj).floatValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$557(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ((Number) obj).floatValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$558(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ((Number) obj).floatValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$559(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ((Number) obj).floatValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$565(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$566(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$567(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$568(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$575(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$576(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$577(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$578(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$582(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ((Number) obj).floatValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$590(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$596(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$602(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$603(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$608(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$613(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$619(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$620(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$621(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$622(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$623(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$624(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$625(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$626(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$627(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$628(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$629(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$631(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$632(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$633(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$634(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$635(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$636(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$637(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$638(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$639(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$640(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$641(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$642(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$643(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$644(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$645(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$647(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ((Number) obj).floatValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$648(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$649(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$650(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$651(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$652(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$653(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$654(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$656(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$657(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$663(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        LinkedList it = (LinkedList) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        return String.valueOf((Long) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        return String.valueOf((Long) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        if (obj == null) {
            return "0";
        }
        return ProfileManager.VERSION;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ((Number) obj).intValue();
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) throws JSONException {
        ((JSONObject) obj).put("type", "onPagePaused_null");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        LinkedList it = (LinkedList) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt___CollectionsKt.toList(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) throws JSONException {
        ((JSONObject) obj).put("type", "onPagePaused_resumedPage");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) throws JSONException {
        ((JSONObject) obj).put("type", "onPageResumed_Not_Null");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ALog.i("DesktopWidgetAction", "delete red dot data success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ALog.i("DesktopWidgetAction", "delete red dot data fail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Intrinsics.checkNotNullParameter((Map) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Dialog it = (Dialog) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Constants.ACCEPT_TIME_SEPARATOR_SP;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) throws JSONException {
        ((JSONObject) obj).put("code", 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) throws JSONException {
        ((JSONObject) obj).put("code", 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) throws JSONException {
        ((JSONObject) obj).put("code", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) throws JSONException {
        ((JSONObject) obj).put("code", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) throws JSONException {
        ((JSONObject) obj).put("code", 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Intrinsics.checkNotNullParameter((Map) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        return String.valueOf(((Number) obj).intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Throwable th = (Throwable) obj;
        if (th != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Constants.ACCEPT_TIME_SEPARATOR_SP;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Intrinsics.checkNotNullParameter((Map) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CrashlyticsWrapper.log(4, "NearbyC2Bridge", ((Throwable) obj).getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Intrinsics.checkNotNullParameter((Map) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Intrinsics.checkNotNullParameter((Map) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        TextView textView = (TextView) obj;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setTextSize(1, 16.0f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Throwable th = (Throwable) obj;
        if (th != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Intrinsics.checkNotNullParameter((Map) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        User it = (User) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String nickname = it.getNickname();
        if (nickname == null) {
            return "";
        }
        return nickname;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        User it = (User) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String nickname = it.getNickname();
        if (nickname == null) {
            return "";
        }
        return nickname;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Intrinsics.checkNotNullParameter((Map) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Throwable th = (Throwable) obj;
        if (th != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        User it = (User) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String nickname = it.getNickname();
        if (nickname == null) {
            return "";
        }
        return nickname;
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Intrinsics.checkNotNullParameter((Map) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        TextView textView = (TextView) obj;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setTextSize(1, 16.0f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        WatermarkBaseResponse it = (WatermarkBaseResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Fragment it = (Fragment) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
        return C03HC.LIZ().LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            return aid;
        }
        return "null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            return aid;
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        User it = (User) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String nickname = it.getNickname();
        if (nickname == null) {
            return "";
        }
        return nickname;
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Intrinsics.checkNotNullParameter((Map) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new PoiCollectionVideoDetailViewHolder(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new PoiFlippedRestaurantVideoViewHolder(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new PoiLynxCardVideoViewHolder(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new PoiRankDetailFeedVideoViewHolder(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new PoiRoomBookVideoViewHolder(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Throwable th = (Throwable) obj;
        if (th != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        TextView it = (TextView) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Float.valueOf(it.getTextSize());
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Intrinsics.checkNotNullParameter((Map) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        DuxTextView it = (DuxTextView) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Float.valueOf(it.getTextSize());
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        TextView it = (TextView) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Float.valueOf(it.getTextSize());
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        DuxTextView it = (DuxTextView) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Float.valueOf(it.getTextSize());
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Intrinsics.checkNotNullParameter((Map) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Intrinsics.checkNotNullParameter((Map) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Intrinsics.checkNotNullParameter((Map) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Intrinsics.checkNotNullParameter((Map) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26FFFFFF"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Intrinsics.checkNotNullParameter((Map) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            DLiteFeedCacheStateManager dLiteFeedCacheStateManager = DLiteFeedCacheStateManager.LIZ;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String aid = it.getAid();
        if (aid == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        ViewExtensionsKt.makeGone(imageView);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        String aid = ((Aweme) obj).getAid();
        if (aid == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Intrinsics.checkNotNullParameter((Map) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        String str = ((SeriesContentStruct) obj).name;
        if (str == null) {
            return "";
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return LiveFeedTypeConfigKt.LIZLLL.invoke(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Intrinsics.checkNotNullParameter((Map) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        TextView activeTitleAttrs = (TextView) obj;
        Intrinsics.checkNotNullParameter(activeTitleAttrs, "$this$activeTitleAttrs");
        activeTitleAttrs.setText("");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Aweme aweme = (Aweme) obj;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String authorUid = aweme.getAuthorUid();
        if (authorUid == null) {
            return "";
        }
        return authorUid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Aweme aweme = (Aweme) obj;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String aid = aweme.getAid();
        if (aid == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Intrinsics.checkNotNullParameter((Map) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Intrinsics.checkNotNullParameter((Map) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        return String.valueOf(((Number) obj).longValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Intrinsics.checkNotNullParameter((Map) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        VideoScalingParams getOnShowHeightChangeListener = (VideoScalingParams) obj;
        Intrinsics.checkNotNullParameter(getOnShowHeightChangeListener, "$this$getOnShowHeightChangeListener");
        getOnShowHeightChangeListener.LJI = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        return String.valueOf(((Number) obj).longValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        return String.valueOf(((Number) obj).longValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        return String.valueOf(((Number) obj).longValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        return String.valueOf(((Number) obj).longValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Constants.ACCEPT_TIME_SEPARATOR_SP;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        IMLog.i(((Throwable) obj).toString());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        QModel it = (QModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Exception exc;
        Throwable th = (Throwable) obj;
        if ((th instanceof Exception) && (exc = (Exception) th) != null) {
            CrashlyticsWrapper.catchException(exc);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Exception exc;
        Throwable th = (Throwable) obj;
        if ((th instanceof Exception) && (exc = (Exception) th) != null) {
            CrashlyticsWrapper.catchException(exc);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Throwable th = (Throwable) obj;
        if (th != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ALog.e("EpisodeSwitchPresenter", String.valueOf((Throwable) obj));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            return "0";
        }
        return ProfileManager.VERSION;
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Constants.ACCEPT_TIME_SEPARATOR_SP;
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ViewGroup.LayoutParams it = (ViewGroup.LayoutParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.height = -1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ViewGroup.LayoutParams it = (ViewGroup.LayoutParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.height = -1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ViewGroup.LayoutParams it = (ViewGroup.LayoutParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.width = -1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        VideoScalingParams getOnShowHeightChangeListener = (VideoScalingParams) obj;
        Intrinsics.checkNotNullParameter(getOnShowHeightChangeListener, "$this$getOnShowHeightChangeListener");
        getOnShowHeightChangeListener.LJI = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Throwable th = (Throwable) obj;
        if (th != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        C09JC setState = (C09JC) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C09JC.LIZ(setState, PageState.Empty, null, null, 6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        C09JC setState = (C09JC) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C09JC.LIZ(setState, PageState.Error, null, null, 6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        C09JC setState = (C09JC) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C09JC.LIZ(setState, PageState.Refresh, null, null, 6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Throwable th = (Throwable) obj;
        if (th != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        JatoXL.bindBigCore(((Number) obj).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$444(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        JatoXL.bindLittleCore(((Number) obj).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$457(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ALog.e("GeneralNoticeContentUILogic", String.valueOf((Throwable) obj));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$467(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ViewGroup it = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setAlpha(0.0f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$468(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ViewGroup it = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setAlpha(1.0f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$469(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ViewGroup it = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setAlpha(1.0f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ALogger.d("OpenPlatformPerformancePanel", ((Throwable) obj).toString());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$470(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        C09JC setState = (C09JC) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C09JC.LIZ(setState, PageState.Error, null, null, 6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$476(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        C20690415r1 it = (C20690415r1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return 2900000;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getSecond();
    }

    public static /* bridge */ /* synthetic */ Object invoke$487(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        C20690415r1 it = (C20690415r1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$492(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        C20690415r1 it = (C20690415r1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$516(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$517(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$535(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Aweme aweme = (Aweme) obj;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String authorUid = aweme.getAuthorUid();
        if (authorUid == null) {
            return "";
        }
        return authorUid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$536(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Aweme aweme = (Aweme) obj;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String aid = aweme.getAid();
        if (aid == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$537(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            return aid;
        }
        return "null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$538(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        String aid = ((Aweme) obj).getAid();
        if (aid == null) {
            return "null";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$539(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        String aid = ((Aweme) obj).getAid();
        if (aid == null) {
            return "null";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$540(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String aid = it.getAid();
        if (aid == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$541(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String aid = it.getAid();
        if (aid == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$542(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String aid = it.getAid();
        if (aid == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$545(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        boolean z;
        if (((User) obj) == null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$546(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        User it = (User) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String uid = it.getUid();
        if (uid == null) {
            return "";
        }
        return uid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$547(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        User it = (User) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String uid = it.getUid();
        if (uid == null) {
            return "";
        }
        return uid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$548(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        User it = (User) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String nickname = it.getNickname();
        if (nickname == null) {
            return "";
        }
        return nickname;
    }

    public static /* bridge */ /* synthetic */ Object invoke$549(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        return Boolean.valueOf(!Intrinsics.areEqual((String) obj, "cid"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$563(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Constants.ACCEPT_TIME_SEPARATOR_SP;
    }

    public static /* bridge */ /* synthetic */ Object invoke$564(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Constants.ACCEPT_TIME_SEPARATOR_SP;
    }

    public static /* bridge */ /* synthetic */ Object invoke$569(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Constants.ACCEPT_TIME_SEPARATOR_SP;
    }

    public static /* bridge */ /* synthetic */ Object invoke$571(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$572(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$573(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$574(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$580(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$581(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$585(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String aid = it.getAid();
        if (aid == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$609(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Constants.ACCEPT_TIME_SEPARATOR_SP;
    }

    public static /* bridge */ /* synthetic */ Object invoke$610(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Constants.ACCEPT_TIME_SEPARATOR_SP;
    }

    public static /* bridge */ /* synthetic */ Object invoke$611(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$612(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$614(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$615(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$616(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$617(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$646(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Function0 it = (Function0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$655(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$664(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        return String.valueOf(((Number) obj).intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$665(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CharSequence it = (CharSequence) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$666(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CharSequence it = (CharSequence) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$667(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CharSequence it = (CharSequence) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Intrinsics.checkNotNullParameter((HashMap) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Boolean enable = (Boolean) obj;
        Intrinsics.checkNotNullParameter(enable, "enable");
        return Boolean.valueOf(!enable.booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Map linkedHashMap;
        Map map = (Map) obj;
        if (map == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(map)) == null) {
            linkedHashMap = new LinkedHashMap();
        }
        linkedHashMap.put("load_from_cache", Boolean.TRUE);
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("quitRecordPageEvent error:");
        sb.append(th);
        ALog.d("PublishGuideWidget", StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        final ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        MainThreadExecutor.INSTANCE.execute(new Runnable() { // from class: X.04rM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new View.OnClickListener() { // from class: X.04rL
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1270404rL.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1270404rL viewOnClickListenerC1270404rL, View view) {
                        DuxPopupNotice duxPopupNotice;
                        viewOnClickListenerC1270404rL.getClass();
                        C1109240erX.LIZ.getClass();
                        WeakReference<DuxPopupNotice> weakReference = C1109240erX.LJ;
                        String simpleName = null;
                        if (weakReference != null && (duxPopupNotice = weakReference.get()) != null) {
                            duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1270404rL.toString());
                                sb.append(',');
                                if (view != null) {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.und1.UGUndertakeBizShower$showFeedBottomBanner$duxPopupNotice$1$3$1$1", "com_bytedance_android_ug_legacy_undertake_frame_UGUndertakeBizShower$showFeedBottomBanner$duxPopupNotice$1$3$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.getTag(), ResUtilKt.getString(R.string.__res_0x7f11299c)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        WeakReference it = (WeakReference) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DialogFragment dialogFragment = (DialogFragment) it.get();
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        DuxButton duxButton = (DuxButton) obj;
        Intrinsics.checkNotNullParameter(duxButton, "<this>");
        duxButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxButton.getContext(), R.color.__res_0x7f060156));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setTranslationY(0.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        DuxButton duxButton = (DuxButton) obj;
        Intrinsics.checkNotNullParameter(duxButton, "<this>");
        duxButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxButton.getContext(), R.color.__res_0x7f0601f4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        return TuplesKt.to(Boolean.valueOf(zBooleanValue), Boolean.valueOf(zBooleanValue));
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) throws JSONException {
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.put("report_method", ProfileManager.VERSION);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), "网络异常，请重试").show();
        AdALogHelper.LIZIZ("MangoReportTask", "reportMangoTask onError");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIJJLI().log("StoryRepository", " load inner failed");
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        List<MyMediaModel> list;
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C099G c099g = (C099G) CollectionsKt___CollectionsKt.firstOrNull(it);
        if (c099g == null || (list = c099g.LIZIZ) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Set it = (Set) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.contains("images"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Set it = (Set) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.contains("images"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Set it = (Set) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.contains("images"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f113387).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" initUserCenter result=");
        sb.append((Boolean) obj);
        ALog.i("EmojiGifPresenter", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" initUserCenter err msg=");
        sb.append(((Throwable) obj).getMessage());
        ALog.i("EmojiGifPresenter", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Set it = (Set) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.contains("images"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CheckableImageView it = (CheckableImageView) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Float.valueOf(it.getResources().getDimension(R.dimen.__res_0x7f070a01));
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CheckableImageView it = (CheckableImageView) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Float.valueOf(it.getResources().getDimension(R.dimen.__res_0x7f070a01));
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), R.string.network_unavailable);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.booleanValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$243(kotlin.jvm.internal.AFLambdaS356S0000000_4 r3, java.lang.Object r4) {
        /*
            java.lang.String r4 = (java.lang.String) r4
            if (r4 == 0) goto L15
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L15
            r3 = 2
            r2 = 0
            java.lang.String r0 = "/draft/"
            r1 = 0
            boolean r0 = kotlin.text.StringsKt.contains$default(r4, r0, r1, r3, r2)
            if (r0 == 0) goto L16
        L15:
            r1 = 1
        L16:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS356S0000000_4.invoke$243(kotlin.jvm.internal.AFLambdaS356S0000000_4, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f11570b).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f11570b).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f11570b).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            UIUtils.displayToast(AppMonitor.INSTANCE.getCurrentActivity(), "跳转失败");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            UIUtils.displayToast(AppMonitor.INSTANCE.getCurrentActivity(), "跳转失败");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f11570b).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            UIUtils.displayToast(AppMonitor.INSTANCE.getCurrentActivity(), "跳转失败");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            UIUtils.displayToast(AppMonitor.INSTANCE.getCurrentActivity(), "跳转失败");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f112bdd).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fail: ");
        sb.append(((Throwable) obj).getMessage());
        IMLog.i(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIJJLI().log("StoryFeedRepository", "preloadNearby");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CoCreatorStruct coCreatorStruct = (CoCreatorStruct) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(coCreatorStruct.uid);
        sb.append('_');
        sb.append(coCreatorStruct.roleId);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(it);
        boolean z = false;
        if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.isHardAd()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        RemoteImageView remoteImageView = (RemoteImageView) obj;
        FrescoHelper.bindDrawableResource(remoteImageView, R.drawable.__res_0x7f081425);
        C094Z.LIZIZ(remoteImageView, 20, 20, 1.0f, 1.1f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CoCreatorStruct it = (CoCreatorStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(it.uid);
        sb.append('_');
        sb.append(it.roleId);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CoCreatorStruct coCreatorStruct = (CoCreatorStruct) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(coCreatorStruct.uid);
        sb.append('_');
        sb.append(coCreatorStruct.roleId);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showCountDownRemind ");
        sb.append(((Throwable) obj).getMessage());
        C779860Ubl.LIZIZ("IncomeEntrance", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("backgroundDisposable subscribe ");
        sb.append((Throwable) obj);
        ALog.i("gold_entrance", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request data failed ");
        sb.append(((Throwable) obj).getMessage());
        ALog.i("BigRedPacket", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "pair");
        return String.valueOf(((Message) pair.getSecond()).getMsgId());
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("incentive card request ");
        sb.append((Throwable) obj);
        IMLog.i(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("comment requestUpdateMessage ");
        sb.append((Throwable) obj);
        IMLog.i(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestUrgeReplyCard failed, message: ");
        sb.append(((Throwable) obj).getMessage());
        IMLog.i("SingleSendUserActionServiceLogic", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        boolean z;
        Message it = (Message) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getMsgType() == 152) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchWidgetData ");
        sb.append(((Throwable) obj).getMessage());
        IMLog.e("WidgetEditListViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("wallpaper update error = ");
        sb.append((Throwable) obj);
        IMLog.e("ChatWallpaperHelper", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("share wechat onclick error:");
        sb.append(((Throwable) obj).getMessage());
        IMLog.e("IncentiveShareView", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("share qq onclick error:");
        sb.append(((Throwable) obj).getMessage());
        IMLog.e("IncentiveShareView", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("share weibo onclick error:");
        sb.append(((Throwable) obj).getMessage());
        IMLog.e("IncentiveShareView", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("share copy onclick error:");
        sb.append(((Throwable) obj).getMessage());
        IMLog.e("IncentiveShareView", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the error is ");
        sb.append((Throwable) obj);
        IMLog.LIZJ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        String str = (String) obj;
        boolean z = false;
        if (str != null && str.length() > 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            IMUserRepository.LIZ.getClass();
            return IMUserRepository.LJJJ(iMUser);
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            IMUserRepository.LIZ.getClass();
            return IMUserRepository.LJJJ(iMUser);
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the error is ");
        sb.append((Throwable) obj);
        IMLog.LIZJ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("query error ");
        sb.append((Throwable) obj);
        IMLog.i(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("query error ");
        sb.append((Throwable) obj);
        IMLog.i(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        QModel it = (QModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(AppContextManager.INSTANCE.getApplicationContext(), R.color.__res_0x7f060097));
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CoCreatorStruct coCreatorStruct = (CoCreatorStruct) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(coCreatorStruct.uid);
        sb.append('_');
        sb.append(coCreatorStruct.roleId);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        LongerVideoProxyService.landscapeService().LJFF().LJIILL(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Throwable error = (Throwable) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request episode error.");
        sb.append(error);
        ALog.e("EpisodeAutoPlayPresenter", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Throwable error = (Throwable) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request episode error.");
        sb.append(error);
        ALog.e("EpisodeAutoPlayPresenter", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        FrameLayout customTail = (FrameLayout) obj;
        Intrinsics.checkNotNullParameter(customTail, "$this$customTail");
        View.inflate(customTail.getContext(), R.layout.__res_0x7f0d2308, customTail);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        QUIManager it = (QUIManager) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1684210tou.LJFF(String.valueOf(System.identityHashCode(it)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        CoCreatorStruct it = (CoCreatorStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(it.uid);
        sb.append('_');
        sb.append(it.roleId);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        C2398909Lk setState = (C2398909Lk) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C2398909Lk.LIZ(setState, null, null, new C2398509Lg(ResultType.REFRESH, CollectionsKt__CollectionsJVMKt.listOf(C09LM.LIZ)), 3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        LVTBaseResponse it = (LVTBaseResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ProfileServiceImpl.LIZ().refreshUserProfile(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            UIUtils.displayToast(AppMonitor.INSTANCE.getCurrentActivity(), "跳转失败");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            UIUtils.displayToast(AppMonitor.INSTANCE.getCurrentActivity(), "跳转失败");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$440(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            UIUtils.displayToast(AppMonitor.INSTANCE.getCurrentActivity(), "跳转失败");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            UIUtils.displayToast(AppMonitor.INSTANCE.getCurrentActivity(), "跳转失败");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$450(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            UIUtils.displayToast(AppMonitor.INSTANCE.getCurrentActivity(), "跳转失败");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$465(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVideoSnapShot error, e = ");
        sb.append((Throwable) obj);
        CrashlyticsWrapper.log("OSeekbarLog", String.valueOf(StringBuilderCache.release(sb)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$466(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVideoSnapShot error, e = ");
        sb.append((Throwable) obj);
        CrashlyticsWrapper.log("OSeekbarLog", String.valueOf(StringBuilderCache.release(sb)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$471(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        RecyclerView recyclerView = (RecyclerView) obj;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        recyclerView.addOnScrollListener(new ASListenerS1S0100000_4(new Ref.IntRef(), 3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$472(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        boolean z;
        C20690415r1 it = (C20690415r1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ == null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$473(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        boolean z;
        C20690415r1 it = (C20690415r1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ == null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$474(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        boolean z;
        C20690415r1 it = (C20690415r1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ == null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$475(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        boolean z;
        C20690415r1 it = (C20690415r1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ == null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$477(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        C20690415r1 it = (C20690415r1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.LIZ;
        boolean z = false;
        if (aweme != null && aweme.getAwemeType() == 34) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$478(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        C20690415r1 it = (C20690415r1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.LIZ;
        boolean z = false;
        if (aweme != null && aweme.isMeteor()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$479(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        C20690415r1 it = (C20690415r1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(C2272281Dq3.LIZIZ.LIZLLL(it.LIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$480(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        boolean z;
        C20690415r1 it = (C20690415r1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (C1975207hj.LIZ(it.LIZ) && !CommonAdDataBaseUtils.LJJJJL(it.LIZ)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$481(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        boolean z;
        C20690415r1 it = (C20690415r1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (C1975207hj.LIZ(it.LIZ) && !CommonAdDataBaseUtils.LJJJJL(it.LIZ)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$483(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        C20690415r1 it = (C20690415r1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.LIZ;
        boolean z = false;
        if (aweme != null && !aweme.isCanPlay()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$484(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        C20690415r1 it = (C20690415r1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.LIZ;
        boolean z = false;
        if (aweme != null && aweme.isMeteor()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$485(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        C20690415r1 it = (C20690415r1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(C2272281Dq3.LIZIZ.LJI(it.LIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$486(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        C20690415r1 it = (C20690415r1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(C14BS.LIZIZ.LJII().LLLIILIL(AppMonitor.INSTANCE.getCurrentActivity()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$488(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        VideoControl videoControl;
        C20690415r1 it = (C20690415r1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.LIZ;
        boolean z = false;
        if (aweme != null && (videoControl = aweme.getVideoControl()) != null && videoControl.isAllowDuet) {
            z = true;
        }
        return Boolean.valueOf(!z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$489(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        VideoControl videoControl;
        C20690415r1 it = (C20690415r1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.LIZ;
        boolean z = false;
        if (aweme != null && (videoControl = aweme.getVideoControl()) != null && videoControl.timerStatus == 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$490(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        AwemeStatus status;
        C20690415r1 it = (C20690415r1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.LIZ;
        boolean z = false;
        if (aweme != null && (status = aweme.getStatus()) != null && status.isDelete()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$491(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        C20690415r1 it = (C20690415r1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(C14BS.LIZIZ.LJII().LLLIILIL(AppMonitor.INSTANCE.getCurrentActivity()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$500(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DmtToast.makeNeutralToast(it, R.string.__res_0x7f1115aa).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$501(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ComplianceServiceProvider.businessService().showExitGuestModeDialog(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$502(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DmtToast.makeNeutralToast(it, R.string.__res_0x7f1115ad).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$503(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DmtToast.makeNeutralToast(it, R.string.__res_0x7f1115ad).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$504(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DmtToast.makeNeutralToast(it, R.string.__res_0x7f1115b5).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$505(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DmtToast.makeNeutralToast(it, R.string.__res_0x7f1115ba).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$506(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DmtToast.makeNeutralToast(it, R.string.__res_0x7f1115aa).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$507(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ComplianceServiceProvider.businessService().showExitGuestModeDialog(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$508(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DmtToast.makeNeutralToast(it, R.string.__res_0x7f1115ad).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$509(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DmtToast.makeNeutralToast(it, R.string.__res_0x7f1115ad).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$510(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DmtToast.makeNeutralToast(it, R.string.__res_0x7f1115b5).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$511(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DmtToast.makeNeutralToast(it, R.string.__res_0x7f1115ba).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$512(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("insertRecentlyWatchingSeriesToFirst getPlayletInfo error: ");
        sb.append((Throwable) obj);
        ALog.e("PlayletCinemaServiceImpl", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$513(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("timer error: ");
        sb.append((Throwable) obj);
        ALog.e("PlayletAppWidgetGuideService", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$518(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ALog.e("localLifePreloadJSB", "LocalLifePreloadResourceFailed!", it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$521(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("不给谁看，权限面板，请求不可见列表失败");
        sb.append(((Throwable) obj).getMessage());
        CrashlyticsWrapper.log("DontShareLog", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$532(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        UIUtils.displayToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.network_unavailable);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$543(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        DmtToast.makeNeutralToast(AppMonitor.INSTANCE.getCurrentActivity(), "操作失败，请前往通用设置里重新打开设置").show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$544(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        DmtToast.makeNeutralToast(AppMonitor.INSTANCE.getCurrentActivity(), "操作失败，请前往通用设置里重新打开设置").show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$560(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        VideoAbstractSections it = (VideoAbstractSections) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(it.getTitle());
        sb.append(it.getContentText());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$561(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        VideoAbstractSections it = (VideoAbstractSections) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(it.getTitle());
        sb.append(it.getContentText());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$562(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", "ai_chat");
        creativeMobEvent.appendParam("enter_from", "ai_chat");
        creativeMobEvent.builder();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$570(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it, "null")) {
            return GeckoXAdapter.INVALID_BUCKET_ID;
        }
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$579(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            return Unit.INSTANCE;
        }
        throw new RuntimeException("friend table sync failed");
    }

    public static /* bridge */ /* synthetic */ Object invoke$586(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("click confirmBtn error:");
        sb.append(((Throwable) obj).getMessage());
        ALog.i("WidgetIncentiveDialog", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$587(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("click longConfirmBtn error:");
        sb.append(((Throwable) obj).getMessage());
        ALog.i("WidgetIncentiveDialog", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$588(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("click closeBtn error:");
        sb.append(((Throwable) obj).getMessage());
        ALog.i("WidgetIncentiveDialog", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$589(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("click cancelBtn error:");
        sb.append(((Throwable) obj).getMessage());
        ALog.i("WidgetIncentiveDialog", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$591(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ViewGroup.MarginLayoutParams configMarginLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(configMarginLayoutParams, "$this$configMarginLayoutParams");
        configMarginLayoutParams.leftMargin = C853520XTn.LIZJ() + UnitUtils.dp2px(4);
        configMarginLayoutParams.topMargin = UnitUtils.dp2px(12);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$592(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ViewGroup.MarginLayoutParams configMarginLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(configMarginLayoutParams, "$this$configMarginLayoutParams");
        configMarginLayoutParams.leftMargin = UnitUtils.dp2px(6);
        configMarginLayoutParams.topMargin = C853520XTn.LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$593(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        View findByViewTree = (View) obj;
        Intrinsics.checkNotNullParameter(findByViewTree, "$this$findByViewTree");
        Object tag = findByViewTree.getTag(R.id.z6o);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$594(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        List list = (List) obj;
        Intrinsics.checkNotNullParameter(list, "<this>");
        list.add(new TeenLandscapeSpeedSelectorPanelModule());
        list.add(new TeenCleanModeControlModule());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$595(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        C03B7 trackModel = (C03B7) obj;
        Intrinsics.checkNotNullParameter(trackModel, "$this$trackModel");
        trackModel.LIZJ("landscape", "enter_method", false, "default");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$597(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        int i;
        ViewGroup.MarginLayoutParams configMarginLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(configMarginLayoutParams, "$this$configMarginLayoutParams");
        if (C1295300jhd.LIZ()) {
            i = 14;
        } else {
            i = 8;
        }
        int iDp2px = UnitUtils.dp2px(i);
        configMarginLayoutParams.setMarginStart(iDp2px);
        configMarginLayoutParams.setMarginEnd(iDp2px);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$598(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ViewGroup.LayoutParams configLayoutParams = (ViewGroup.LayoutParams) obj;
        Intrinsics.checkNotNullParameter(configLayoutParams, "$this$configLayoutParams");
        configLayoutParams.height = UnitUtils.dp2px(44) + C853520XTn.LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$599(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ViewGroup.LayoutParams configLayoutParams = (ViewGroup.LayoutParams) obj;
        Intrinsics.checkNotNullParameter(configLayoutParams, "$this$configLayoutParams");
        configLayoutParams.height = UnitUtils.dp2px(28);
        configLayoutParams.width = UnitUtils.dp2px(66);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadSettingPanelContainerCard cost=");
        sb.append((Long) obj);
        ALogger.i("MultiLinkSettingPanelReuseManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$600(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPreCacheData error, ");
        sb.append(((Throwable) obj).getMessage());
        CrashlyticsWrapper.log(3, "TeenRecommendPreCacheManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$601(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRefreshData error, ");
        sb.append(((Throwable) obj).getMessage());
        CrashlyticsWrapper.log(3, "TeenRecommendPreCacheManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$604(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        C03B7 trackModel = (C03B7) obj;
        Intrinsics.checkNotNullParameter(trackModel, "$this$trackModel");
        trackModel.LIZJ("slide_recom_author_video", "enter_method", false, "default");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$605(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        C03B7 trackModel = (C03B7) obj;
        Intrinsics.checkNotNullParameter(trackModel, "$this$trackModel");
        trackModel.LIZJ("click_author_in_video_card", "enter_method", false, "default");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$606(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        C03B7 trackModel = (C03B7) obj;
        Intrinsics.checkNotNullParameter(trackModel, "$this$trackModel");
        trackModel.LIZJ(UGCMonitor.TYPE_VIDEO, "token_type", false, "default");
        trackModel.LIZJ("click_video_card_favourite_button", "enter_method", false, "default");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$607(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[downloadEffectsSync] download: ");
        sb.append((Map) obj);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$618(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getHotLaunchOb subscribe e:");
        sb.append((Throwable) obj);
        C779860Ubl.LIZIZ("DyliteGoldWechatTaskServiceImpl", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$630(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryShowPendantGuide failed, msg=");
        sb.append(it);
        ALog.i("PendantGuideManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$658(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("polling err=");
        sb.append((Throwable) obj);
        C779860Ubl.LIZIZ("DyliteVideoTaskProgressReporter", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$659(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleCapsuleWithInterrupt error: ");
        sb.append(((Throwable) obj).getMessage());
        ALog.e("NormalizedPendantAdapter", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getLastBg failed ");
        sb.append(((Throwable) obj).getMessage());
        ALogger.i("[VideoTalk]ToolbarVideoThemeBehavior", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$660(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handlePreCapsule error: ");
        sb.append(((Throwable) obj).getMessage());
        ALog.e("NormalizedPendantAdapter", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$661(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handlePreCapsule error: ");
        sb.append(((Throwable) obj).getMessage());
        ALog.e("NormalizedPendantAdapter", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$662(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryFetchPendantData error: ");
        sb.append(((Throwable) obj).getMessage());
        C779860Ubl.LIZIZ("PlayletIncentiveComponent", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Throwable error = (Throwable) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("syncPersonalKaraokeTabList ;; failCallback ;; error == ");
        sb.append(error);
        ALogger.i("SoloKtvOrderSongViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getLastBg failed ");
        sb.append(((Throwable) obj).getMessage());
        ALogger.i("[VoiceChat]ToolbarAudioThemeBehavior", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082ae9);
        String str = AnonymousClass0124.LIZ;
        String str2 = AnonymousClass0124.LIZ;
        Intrinsics.checkNotNullExpressionValue(str2, "<get-value>(...)");
        if (str2.length() > 0) {
            DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFE2C55"));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) throws JSONException {
        int iCode;
        String message;
        Throwable th = (Throwable) obj;
        if (th instanceof HttpException) {
            iCode = ((HttpException) th).code();
        } else {
            iCode = 0;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("error_code", iCode);
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        jSONObject.put(PushMessageHelper.ERROR_MESSAGE, message);
        jSONObject.put("error_from", "Ad_Detail_Reward");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("reward_comment_pop_show_failed", jSONObject, "com.ss.android.ugc.aweme.ad.feed.detailfeed.utils.CommentManager", "com.ss.android.ugc.aweme.ad.feed.detailfeed.utils.CommentManager$popupCommentIfNeed$2", "invoke", "(Ljava/lang/Throwable;)V", "0");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$183(kotlin.jvm.internal.AFLambdaS356S0000000_4 r2, java.lang.Object r3) {
        /*
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = (com.ss.android.ugc.aweme.feed.model.Aweme) r3
            java.lang.String r2 = ""
            if (r3 == 0) goto L2a
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = r3.getMixInfo()
            if (r0 == 0) goto L23
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = r3.getMixInfo()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r1 = r0.mixType
            r0 = 1
            if (r1 != r0) goto L23
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = r3.getMixInfo()
            if (r0 == 0) goto L2a
            java.lang.String r0 = r0.mixId
            if (r0 == 0) goto L2a
            return r0
        L23:
            java.lang.String r0 = r3.getAid()
            if (r0 == 0) goto L2a
            return r0
        L2a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS356S0000000_4.invoke$183(kotlin.jvm.internal.AFLambdaS356S0000000_4, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ApiException apiException;
        Throwable th = (Throwable) obj;
        if ((th instanceof ApiServerException) && (apiException = (ApiException) th) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showGreetingDialog: request familiar/greet fail, errorCode=");
            sb.append(apiException.getErrorCode());
            ALog.i("FamiliarGreetingManager", StringBuilderCache.release(sb));
        }
        DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), "提醒失败，请重试").show();
        EnsureManager.ensureNotReachHere(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        C2038307ru c2038307ru;
        Fragment fragment = (Fragment) obj;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ViewModelProvider viewModelProviderLIZIZ = C951690alQ.LIZIZ(fragment.getActivity(), null, true);
        if (viewModelProviderLIZIZ != null && (c2038307ru = (C2038307ru) viewModelProviderLIZIZ.get(C2038307ru.class)) != null) {
            return c2038307ru.b;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Switch basic error\n");
        sb.append(ExceptionsKt__ExceptionsKt.stackTraceToString(th));
        CrashlyticsWrapper.log(4, "GuestModeUtils", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$234(kotlin.jvm.internal.AFLambdaS356S0000000_4 r2, java.lang.Object r3) {
        /*
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = (com.ss.android.ugc.aweme.feed.model.Aweme) r3
            java.lang.String r2 = ""
            if (r3 == 0) goto L2a
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = r3.getMixInfo()
            if (r0 == 0) goto L23
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = r3.getMixInfo()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r1 = r0.mixType
            r0 = 1
            if (r1 != r0) goto L23
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = r3.getMixInfo()
            if (r0 == 0) goto L2a
            java.lang.String r0 = r0.mixId
            if (r0 == 0) goto L2a
            return r0
        L23:
            java.lang.String r0 = r3.getAid()
            if (r0 == 0) goto L2a
            return r0
        L2a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS356S0000000_4.invoke$234(kotlin.jvm.internal.AFLambdaS356S0000000_4, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        int i;
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() == 0) {
                i = R.id.pmm;
            } else if (num.intValue() == 1) {
                i = R.id.pml;
            } else {
                num.intValue();
                i = R.id.pmn;
            }
        } else {
            i = R.id.pmn;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        VideoUrlModel playAddr;
        List<String> urlList;
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Video video = it.getVideo();
        if (video != null && (playAddr = video.getPlayAddr()) != null && (urlList = playAddr.getUrlList()) != null) {
            return (String) CollectionsKt___CollectionsKt.lastOrNull((List) urlList);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PortraitCenterService.LJIIJ.getClass();
        PortraitCenterService portraitCenterServiceLIZ = C19929112rW.LIZ();
        portraitCenterServiceLIZ.getClass();
        return Float.valueOf(portraitCenterServiceLIZ.LJII("default", "active_decrease_rank", 0.0f, PortraitType.USER, null));
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        RemoteImageView remoteImageView = (RemoteImageView) obj;
        FrescoHelper.bindDrawableResource(remoteImageView, R.drawable.__res_0x7f08146c);
        if (remoteImageView != null) {
            ViewGroup.LayoutParams layoutParams = remoteImageView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = DimensUtilKt.getDp(20);
                layoutParams.height = DimensUtilKt.getDp(20);
            }
            if (remoteImageView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView, layoutParams);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("请求接口失败, ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        IMLog.e("FormatGetRoomStateLogic", StringBuilderCache.release(sb));
        if (th != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        IMUser user = (IMUser) obj;
        Intrinsics.checkNotNullParameter(user, "user");
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = user.getUid();
        c0ff8.LIZ.LIZIZ = user.getSecUid();
        c0ff8.LIZ.LJ = "JoinGroupHelper-parseCheckMsg";
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
        IMUser iMUserLJJ = IMUserRepository.LJJ(c0ff8.LIZ);
        if (iMUserLJJ != null) {
            String displayName = iMUserLJJ.getDisplayName();
            if (displayName != null) {
                return displayName;
            }
        } else {
            String displayName2 = user.getDisplayName();
            if (displayName2 != null) {
                return displayName2;
            }
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        String uid;
        IMUser it = (IMUser) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = true;
        if (!Intrinsics.areEqual(it.getUid(), C0FQE.LIZ()) && (uid = it.getUid()) != null && uid.length() != 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ChapterService.Companion companion = ChapterService.Companion;
        if (!companion.get().LJIIJ(((Float) obj).floatValue() / 100.0f)) {
            companion.get().LIZJ("drag_bar");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        RevisitGuide revisitGuideLIZ;
        GuideConfig guideConfig = (GuideConfig) obj;
        Lazy lazy = LVTheaterRevisitHelper.LIZ;
        if (guideConfig != null) {
            revisitGuideLIZ = guideConfig.LIZ();
        } else {
            revisitGuideLIZ = null;
        }
        if (LVTheaterRevisitHelper.LIZ(revisitGuideLIZ)) {
            Intrinsics.checkNotNull(revisitGuideLIZ);
            Lighten.load(C2227308hI.LIZ(revisitGuideLIZ.LIZ())).loadBitmap();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$431(kotlin.jvm.internal.AFLambdaS356S0000000_4 r0, java.lang.Object r1) {
        /*
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            boolean r0 = r1 instanceof org.json.JSONObject
            if (r0 == 0) goto L24
            X.09Hh r0 = X.C2388209Hh.LIZ
            org.json.JSONObject r1 = (org.json.JSONObject) r1
            r0.getClass()
            java.lang.String r0 = "item_type"
            int r1 = X.C2388209Hh.LIZLLL(r1, r0)
            com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntBannerItemType r0 = com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntBannerItemType.LIVE
            int r0 = r0.getValue()
            if (r1 == r0) goto L24
            r0 = 0
        L1f:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L24:
            r0 = 1
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS356S0000000_4.invoke$431(kotlin.jvm.internal.AFLambdaS356S0000000_4, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        boolean z;
        AlbumInfoStruct albumInfoStruct;
        List<Aweme> items = ((FeedItemListV2) obj).getItems();
        if (items != null) {
            for (Aweme aweme : items) {
                Video video = aweme.getVideo();
                if (video != null) {
                    LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
                    if (lVideoBriefStruct != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null) {
                        z = albumInfoStruct.isDrm;
                    } else {
                        z = false;
                    }
                    video.setEnableIntertrustDrm(z);
                }
                C092P.LIZIZ(aweme, C1695730u7U.LJIJJLI(aweme));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("group(");
        sb.append(it.getFirst());
        sb.append(")=");
        sb.append(it.getSecond());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$482(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Aweme aweme;
        C20690415r1 it = (C20690415r1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme2 = it.LIZ;
        boolean z = true;
        if ((aweme2 == null || aweme2.isCanPlay()) && ((aweme = it.LIZ) == null || aweme.getTakeDownReason() != 6)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$523(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("不给谁看，权限面板，请求不可见列表失败");
        sb.append(th.getMessage());
        C23568095f.LIZ("DSPermissionVM", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("不给谁看，权限面板，请求不可见列表失败");
        sb2.append(th.getMessage());
        CrashlyticsWrapper.log("DontShareLog", StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$533(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        UIUtils.displayToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.network_unavailable);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("codeMark failed, ");
        sb.append(((Throwable) obj).getMessage());
        RelationLog.i("qr_log", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$534(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) throws Throwable {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadForCreateAigc, error, ");
        sb.append(it.getMessage());
        RelationLog.i("qr_log", StringBuilderCache.release(sb));
        throw it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportVipRechargeStrategy failed: ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        ALogger.d("VipRepository", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        C08EM c08em = (C08EM) obj;
        if (c08em.LIZ() != 0 && c08em.LIZ() != 1300001) {
            if (c08em.LIZ() == 1300400 && StringExtKt.isNotNullOrEmpty(c08em.LIZIZ())) {
                DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), c08em.LIZIZ()).show();
            } else {
                DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), "网络异常，请重试").show();
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportMangoTask callback ");
        sb.append(c08em.LIZ());
        AdALogHelper.LIZIZ("MangoReportTask", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) throws JSONException {
        C087Y c087y = (C087Y) obj;
        if (c087y != null && c087y.LIZIZ() == 0 && c087y.LIZ() != null) {
            if (((Boolean) FixCommentDialogConflictAb.LIZ.getValue()).booleanValue()) {
                AdALogHelper.LJIIIIZZ("RewardedAdCommentServiceImpl", "send inspire modal is ready event");
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("income_data", GsonProtectorUtils.toJson(new Gson(), c087y.LIZ()));
                EventCenter.enqueueEvent(new Event("inspire_modal_is_ready", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
            } else {
                GoldBoosterDowngradeImpl.LIZ().showLynxPopup(AppMonitor.INSTANCE.getCurrentActivity(), GsonProtectorUtils.toJson(new Gson(), c087y.LIZ()));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        long jLongValue = ((Number) obj).longValue();
        if (jLongValue < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            return String.valueOf(jLongValue);
        }
        if (jLongValue < 100000000) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C21083087q.LIZ(jLongValue / 10000.0d, 1));
            sb.append((char) 19975);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C21083087q.LIZ(jLongValue / 1.0E8d, 1));
        sb2.append((char) 20159);
        return StringBuilderCache.release(sb2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            C1987207jf c1987207jf = (C1987207jf) it.getSecond();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c1987207jf.LIZ);
            sb.append('|');
            sb.append(c1987207jf.LIZIZ);
            sb.append('|');
            sb.append((int) (c1987207jf.LIZJ / 1000));
            sb.append('|');
            sb.append(((Number) it.getFirst()).intValue());
            sb.append('|');
            sb.append(c1987207jf.LJ);
            return StringBuilderCache.release(sb);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.h.ReportNewUserBehavior$getReportInfo$sb$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            return "";
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        SmartCircleImageView iconAttrs = (SmartCircleImageView) obj;
        Intrinsics.checkNotNullParameter(iconAttrs, "$this$iconAttrs");
        float f = 24;
        iconAttrs.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        iconAttrs.getLayoutParams().width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        ViewGroup.LayoutParams layoutParams = iconAttrs.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            float f2 = 18;
            marginLayoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            marginLayoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$403(kotlin.jvm.internal.AFLambdaS356S0000000_4 r6, java.lang.Object r7) {
        /*
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r7 = (com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem) r7
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeCacheHelper.LIZ
            boolean r0 = r7.getStartPlay()
            if (r0 != 0) goto L5b
            int r0 = r7.modelType()
            if (r0 != 0) goto L5b
            kotlin.Lazy r6 = com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeCacheHelper.LIZJ
            java.lang.Object r0 = r6.getValue()
            X.09Af r0 = (X.C2369809Af) r0
            boolean r0 = r0.LIZJ()
            if (r0 == 0) goto L55
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.getAweme()
            if (r0 == 0) goto L55
            com.ss.android.ugc.aweme.feed.model.AwemeStatistics r5 = r0.getStatistics()
            if (r5 == 0) goto L55
            long r3 = r5.getDiggCount()
            java.lang.Object r0 = r6.getValue()
            X.09Af r0 = (X.C2369809Af) r0
            int r0 = r0.LIZIZ()
            long r1 = (long) r0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto L5b
            long r3 = r5.getCommentCount()
            java.lang.Object r0 = r6.getValue()
            X.09Af r0 = (X.C2369809Af) r0
            int r0 = r0.LIZ()
            long r1 = (long) r0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto L5b
        L55:
            r0 = 1
        L56:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L5b:
            r0 = 0
            goto L56
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS356S0000000_4.invoke$403(kotlin.jvm.internal.AFLambdaS356S0000000_4, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$430(kotlin.jvm.internal.AFLambdaS356S0000000_4 r4, java.lang.Object r5) {
        /*
            java.lang.String r0 = "value"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            boolean r0 = r5 instanceof org.json.JSONObject
            r4 = 0
            if (r0 == 0) goto L36
            X.09Hh r0 = X.C2388209Hh.LIZ
            org.json.JSONObject r5 = (org.json.JSONObject) r5
            r0.getClass()
            java.lang.String r3 = "item_type"
            r2 = 1
            if (r5 == 0) goto L3b
            com.ss.android.ugc.aweme.live.ILiveOuterService r0 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL()
            if (r0 == 0) goto L3b
            r0.LJZL()
            X.0aUj r0 = X.C941340aUj.LIZ
            if (r0 == 0) goto L3b
            boolean r0 = r0.isLivePlayingData(r5)
            if (r0 != r2) goto L3b
            int r1 = X.C2388209Hh.LIZLLL(r5, r3)
            com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntBannerItemType r0 = com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntBannerItemType.LIVE
            int r0 = r0.getValue()
            if (r1 != r0) goto L3b
        L35:
            r4 = 1
        L36:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            return r0
        L3b:
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.ss.android.ugc.aweme.live.ILiveOuterService r0 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL()
            if (r0 == 0) goto L36
            r0.LJZL()
            X.0aUj r0 = X.C941340aUj.LIZ
            if (r0 == 0) goto L36
            boolean r0 = r0.isLiveReplayData(r5)
            if (r0 != r2) goto L36
            int r1 = X.C2388209Hh.LIZLLL(r5, r3)
            com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntBannerItemType r0 = com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntBannerItemType.LIVE
            int r0 = r0.getValue()
            if (r1 != r0) goto L36
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS356S0000000_4.invoke$430(kotlin.jvm.internal.AFLambdaS356S0000000_4, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$531(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        List<String> listLIZIZ;
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject((String) obj).optJSONArray("cast_screen_black_info");
            if (jSONArrayOptJSONArray != null && (listLIZIZ = CastExtensionKt.LIZIZ(jSONArrayOptJSONArray)) != null && !listLIZIZ.isEmpty()) {
                for (String str : listLIZIZ) {
                    JSONObject jSONObject = new JSONObject(str);
                    String strOptString = jSONObject.optString("item_id");
                    boolean z = !jSONObject.optBoolean("is_in_black", false);
                    if (strOptString != null) {
                        List<String> list = CastSettingHelper.LIZJ;
                        if (((ArrayList) list).contains(str)) {
                            ((ArrayList) list).remove(str);
                        }
                        CastSettingHelper.LIZIZ.put(strOptString, Boolean.valueOf(z));
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro20.exp1.CastSettingHelper$fetchCastEnable$disposable$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$530(kotlin.jvm.internal.AFLambdaS356S0000000_4 r6, java.lang.Object r7) throws org.json.JSONException {
        /*
            X.07tj r7 = (X.C2049607tj) r7
            com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService$Companion r0 = com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService.LIZ
            com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService r0 = r0.getInstance()
            boolean r0 = r0.LIZ()
            if (r0 != 0) goto L71
            int r0 = r7.LIZ
            r2 = 1
            r6 = 0
            if (r0 != r2) goto L77
            com.bytedance.ott.sourceui.api.CastSourceUIManager r7 = com.bytedance.ott.sourceui.api.CastSourceUIManager.INSTANCE
            com.bytedance.ott.cast.entity.play.PlayInfo r0 = r7.getCastingPlayInfo()
            r3 = 0
            if (r0 == 0) goto L74
            long r0 = r0.getDuration()
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
            long r1 = r5.longValue()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto L74
            long r1 = r5.longValue()
        L32:
            X.16bT<java.lang.Float> r0 = X.C2264881De7.LJ
            if (r0 == 0) goto L3e
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            if (r0 != 0) goto L42
        L3e:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
        L42:
            float r5 = r0.floatValue()
            r0 = 100
            float r0 = (float) r0
            float r5 = r5 / r0
            float r0 = (float) r1
            float r5 = r5 * r0
            com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceImpl r2 = r7.getCastSourceImpl()
            if (r2 == 0) goto L56
            long r0 = (long) r5
            r2.seekTo(r0, r6)
        L56:
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.Float r1 = java.lang.Float.valueOf(r5)
            java.lang.String r0 = "new_position"
            r2.put(r0, r1)
            long r1 = r2.optLong(r0, r3)
            com.bytedance.ott.sourceui.api.interfaces.ICastSourcePlayControlListener r0 = r7.getHostPlayControlListener()
            if (r0 == 0) goto L71
            r0.onSeekFromHost(r1)
        L71:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L74:
            r1 = 1
            goto L32
        L77:
            if (r0 != 0) goto L71
            X.16bT<java.lang.Integer> r1 = X.C2264881De7.LJI
            if (r1 == 0) goto L71
            java.lang.Object r0 = r1.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto La5
            int r0 = r0.intValue()
            if (r0 != r2) goto La5
            com.bytedance.ott.sourceui.api.CastSourceUIManager r1 = com.bytedance.ott.sourceui.api.CastSourceUIManager.INSTANCE
            com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceImpl r0 = r1.getCastSourceImpl()
            if (r0 == 0) goto L96
            r0.pause()
        L96:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            com.bytedance.ott.sourceui.api.interfaces.ICastSourcePlayControlListener r0 = r1.getHostPlayControlListener()
            if (r0 == 0) goto L71
            r0.onPauseClickFromHost()
            goto L71
        La5:
            java.lang.Object r0 = r1.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L71
            int r1 = r0.intValue()
            r0 = 2
            if (r1 != r0) goto L71
            com.bytedance.ott.sourceui.api.CastSourceUIManager r1 = com.bytedance.ott.sourceui.api.CastSourceUIManager.INSTANCE
            com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceImpl r0 = r1.getCastSourceImpl()
            if (r0 == 0) goto Lbf
            r0.resume()
        Lbf:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            com.bytedance.ott.sourceui.api.interfaces.ICastSourcePlayControlListener r0 = r1.getHostPlayControlListener()
            if (r0 == 0) goto L71
            r0.onPlayClickFromHost()
            goto L71
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS356S0000000_4.invoke$530(kotlin.jvm.internal.AFLambdaS356S0000000_4, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$583(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        MaterialGetPreciseUserInfoResponse it = (MaterialGetPreciseUserInfoResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getStatusCode() == 0 && it.getData() != null) {
            try {
                return Observable.just((MediaUserInfo) GsonUtil.LIZ().fromJson(it.getData(), MediaUserInfo.class));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.preset.eff21.EffectUGCDownloader$requestSingleUserInfoByUid$1$requestObservable$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get single user info failed!-");
                sb.append(it.getMessage());
                return Observable.error(new ApiException(-7777, new Throwable(StringBuilderCache.release(sb))));
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(it.getStatusCode());
        sb2.append('-');
        sb2.append(it.getMessage());
        return Observable.error(new ApiException(-7777, new Throwable(StringBuilderCache.release(sb2))));
    }

    public static /* bridge */ /* synthetic */ Object invoke$584(AFLambdaS356S0000000_4 aFLambdaS356S0000000_4, Object obj) {
        MaterialGetPreciseUserInfoResponse it = (MaterialGetPreciseUserInfoResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getStatusCode() == 0 && it.getData() != null) {
            try {
                return Observable.just((MediaUserInfo) GsonUtil.LIZ().fromJson(it.getData(), MediaUserInfo.class));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.preset.eff21.EffectUGCDownloader$requestUserAvatarUrl$2$requestObservable$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get user avatar url failed!-");
                sb.append(it.getMessage());
                return Observable.error(new ApiException(-6060, new Throwable(StringBuilderCache.release(sb))));
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(it.getStatusCode());
        sb2.append('-');
        sb2.append(it.getMessage());
        return Observable.error(new ApiException(-6060, new Throwable(StringBuilderCache.release(sb2))));
    }
}

package com.ss.android.ugc.aweme.shortvideo.mob;

import X.C0GHI;
import X.C0JYD;
import X.C0RLA;
import X.C0SLO;
import X.C0T4C;
import X.C0TDB;
import X.C0TMS;
import X.C0TXK;
import X.C1BKR;
import X.C1G59;
import X.C2268221DjV;
import X.C418540GMn;
import X.C744890T3s;
import X.C745360T5n;
import X.C745370T5o;
import X.C748930TJg;
import X.InterfaceC744940T3x;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.hangout.ab.HangoutNotesLandingStyleAB;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ixigua.utility.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene;
import com.ss.android.ugc.aweme.property.OpenNewBrush;
import com.ss.android.ugc.aweme.services.publish.anchor.AnchorBusinessIDKt;
import com.ss.android.ugc.aweme.services.publish.anchor.VegaAnchorDeleteReason;
import com.ss.android.ugc.aweme.services.video.IVegaCacheManager;
import com.ss.android.ugc.aweme.setting.LvPublishSingleSongShootWayEnabled;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.beauty.EditBeautifySegmentInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.MemoriesMobModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCMobData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel;
import com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishMobConfig;
import com.ss.android.ugc.aweme.shortvideo.scheduledpublish.ScheduledPublishHelper;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.MentionStruct;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.TextInteractionStickerStruct;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.creative.AISearchCoverModel;
import com.ss.ugc.aweme.creative.CoverImgModel;
import com.ss.ugc.aweme.creative.CreationModel;
import com.ss.ugc.aweme.creative.NewCoverMobParams;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.live.LiveModel;
import com.ss.ugc.aweme.poi.PoiTaskModel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS113S1000000_18;
import kotlin.jvm.internal.ALambdaS12S3100000_18;
import kotlin.jvm.internal.ALambdaS143S1100000_18;
import kotlin.jvm.internal.ALambdaS42S2000000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS62S0010000_18;
import kotlin.jvm.internal.ALambdaS67S0001000_18;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class PublishMob {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1009:0x1cb4  */
    /* JADX WARN: Removed duplicated region for block: B:1013:0x1cd2  */
    /* JADX WARN: Removed duplicated region for block: B:1016:0x1cea  */
    /* JADX WARN: Removed duplicated region for block: B:1019:0x1cf7  */
    /* JADX WARN: Removed duplicated region for block: B:1022:0x1d0b  */
    /* JADX WARN: Removed duplicated region for block: B:1028:0x1d40  */
    /* JADX WARN: Removed duplicated region for block: B:1031:0x1d61  */
    /* JADX WARN: Removed duplicated region for block: B:1037:0x1d85  */
    /* JADX WARN: Removed duplicated region for block: B:1050:0x1db9  */
    /* JADX WARN: Removed duplicated region for block: B:1067:0x1e00  */
    /* JADX WARN: Removed duplicated region for block: B:1070:0x1e15  */
    /* JADX WARN: Removed duplicated region for block: B:1075:0x1e6a  */
    /* JADX WARN: Removed duplicated region for block: B:1084:0x1e94  */
    /* JADX WARN: Removed duplicated region for block: B:1087:0x1eb6  */
    /* JADX WARN: Removed duplicated region for block: B:1092:0x1ecd  */
    /* JADX WARN: Removed duplicated region for block: B:1095:0x1ee6  */
    /* JADX WARN: Removed duplicated region for block: B:1096:0x1ee9  */
    /* JADX WARN: Removed duplicated region for block: B:1125:0x1f54  */
    /* JADX WARN: Removed duplicated region for block: B:1128:0x1f7e  */
    /* JADX WARN: Removed duplicated region for block: B:1129:0x1f82  */
    /* JADX WARN: Removed duplicated region for block: B:1130:0x1f85  */
    /* JADX WARN: Removed duplicated region for block: B:1134:0x1faf  */
    /* JADX WARN: Removed duplicated region for block: B:1135:0x1fb2  */
    /* JADX WARN: Removed duplicated region for block: B:1136:0x1fb6  */
    /* JADX WARN: Removed duplicated region for block: B:1138:0x1fc9  */
    /* JADX WARN: Removed duplicated region for block: B:1139:0x1fcc  */
    /* JADX WARN: Removed duplicated region for block: B:1140:0x1fd0  */
    /* JADX WARN: Removed duplicated region for block: B:1141:0x1fd3  */
    /* JADX WARN: Removed duplicated region for block: B:1142:0x1fd6  */
    /* JADX WARN: Removed duplicated region for block: B:1143:0x1fda  */
    /* JADX WARN: Removed duplicated region for block: B:1144:0x1fde  */
    /* JADX WARN: Removed duplicated region for block: B:1145:0x1fe2  */
    /* JADX WARN: Removed duplicated region for block: B:1147:0x1fe9  */
    /* JADX WARN: Removed duplicated region for block: B:1158:0x200f  */
    /* JADX WARN: Removed duplicated region for block: B:1163:0x2025  */
    /* JADX WARN: Removed duplicated region for block: B:1168:0x203b  */
    /* JADX WARN: Removed duplicated region for block: B:1170:0x2041  */
    /* JADX WARN: Removed duplicated region for block: B:1172:0x2047  */
    /* JADX WARN: Removed duplicated region for block: B:1174:0x204d  */
    /* JADX WARN: Removed duplicated region for block: B:1175:0x2050  */
    /* JADX WARN: Removed duplicated region for block: B:1185:0x2079  */
    /* JADX WARN: Removed duplicated region for block: B:1186:0x207c  */
    /* JADX WARN: Removed duplicated region for block: B:1187:0x2085  */
    /* JADX WARN: Removed duplicated region for block: B:1188:0x2088  */
    /* JADX WARN: Removed duplicated region for block: B:1189:0x2091  */
    /* JADX WARN: Removed duplicated region for block: B:1191:0x2098  */
    /* JADX WARN: Removed duplicated region for block: B:1192:0x20a5  */
    /* JADX WARN: Removed duplicated region for block: B:1193:0x20a8  */
    /* JADX WARN: Removed duplicated region for block: B:1195:0x20b7  */
    /* JADX WARN: Removed duplicated region for block: B:1200:0x20d9 A[Catch: all -> 0x211b, TryCatch #2 {all -> 0x211b, blocks: (B:1198:0x20c0, B:1200:0x20d9, B:1202:0x20e6, B:1204:0x20ec, B:1206:0x20f2), top: B:1942:0x20c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:1219:0x2132  */
    /* JADX WARN: Removed duplicated region for block: B:1224:0x213e  */
    /* JADX WARN: Removed duplicated region for block: B:1236:0x2191  */
    /* JADX WARN: Removed duplicated region for block: B:1241:0x21ae  */
    /* JADX WARN: Removed duplicated region for block: B:1248:0x21c7  */
    /* JADX WARN: Removed duplicated region for block: B:1253:0x21e2  */
    /* JADX WARN: Removed duplicated region for block: B:1256:0x21f3  */
    /* JADX WARN: Removed duplicated region for block: B:1259:0x2202  */
    /* JADX WARN: Removed duplicated region for block: B:1266:0x223b  */
    /* JADX WARN: Removed duplicated region for block: B:1271:0x229a  */
    /* JADX WARN: Removed duplicated region for block: B:1274:0x22ad  */
    /* JADX WARN: Removed duplicated region for block: B:1282:0x22eb  */
    /* JADX WARN: Removed duplicated region for block: B:1290:0x2324  */
    /* JADX WARN: Removed duplicated region for block: B:1295:0x2333  */
    /* JADX WARN: Removed duplicated region for block: B:1296:0x2337  */
    /* JADX WARN: Removed duplicated region for block: B:1302:0x2352  */
    /* JADX WARN: Removed duplicated region for block: B:1306:0x235c  */
    /* JADX WARN: Removed duplicated region for block: B:1311:0x236d  */
    /* JADX WARN: Removed duplicated region for block: B:1314:0x239e  */
    /* JADX WARN: Removed duplicated region for block: B:1317:0x23b9  */
    /* JADX WARN: Removed duplicated region for block: B:1320:0x23cb  */
    /* JADX WARN: Removed duplicated region for block: B:1323:0x23e8  */
    /* JADX WARN: Removed duplicated region for block: B:1326:0x23f7  */
    /* JADX WARN: Removed duplicated region for block: B:1329:0x2406  */
    /* JADX WARN: Removed duplicated region for block: B:1333:0x240e  */
    /* JADX WARN: Removed duplicated region for block: B:1342:0x2463 A[PHI: r3
      0x2463: PHI (r3v696 java.lang.String) = (r3v695 java.lang.String), (r3v716 java.lang.String) binds: [B:1335:0x244f, B:1341:0x2461] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1345:0x246e  */
    /* JADX WARN: Removed duplicated region for block: B:1352:0x2493  */
    /* JADX WARN: Removed duplicated region for block: B:1360:0x24b6  */
    /* JADX WARN: Removed duplicated region for block: B:1373:0x24ed  */
    /* JADX WARN: Removed duplicated region for block: B:1376:0x2505  */
    /* JADX WARN: Removed duplicated region for block: B:1379:0x2516  */
    /* JADX WARN: Removed duplicated region for block: B:1384:0x2535  */
    /* JADX WARN: Removed duplicated region for block: B:1389:0x2552  */
    /* JADX WARN: Removed duplicated region for block: B:1392:0x2570  */
    /* JADX WARN: Removed duplicated region for block: B:1397:0x25df  */
    /* JADX WARN: Removed duplicated region for block: B:1400:0x25f0  */
    /* JADX WARN: Removed duplicated region for block: B:1402:0x25f8  */
    /* JADX WARN: Removed duplicated region for block: B:1413:0x2627  */
    /* JADX WARN: Removed duplicated region for block: B:1418:0x2647  */
    /* JADX WARN: Removed duplicated region for block: B:1424:0x2668  */
    /* JADX WARN: Removed duplicated region for block: B:1428:0x26c6  */
    /* JADX WARN: Removed duplicated region for block: B:1434:0x271d  */
    /* JADX WARN: Removed duplicated region for block: B:1441:0x2737  */
    /* JADX WARN: Removed duplicated region for block: B:1482:0x27ff  */
    /* JADX WARN: Removed duplicated region for block: B:1489:0x2827  */
    /* JADX WARN: Removed duplicated region for block: B:1492:0x2851  */
    /* JADX WARN: Removed duplicated region for block: B:1498:0x287b  */
    /* JADX WARN: Removed duplicated region for block: B:1501:0x28c5  */
    /* JADX WARN: Removed duplicated region for block: B:1503:0x28cc  */
    /* JADX WARN: Removed duplicated region for block: B:1508:0x28eb  */
    /* JADX WARN: Removed duplicated region for block: B:1517:0x292e A[LOOP:13: B:1515:0x2928->B:1517:0x292e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:1519:0x294b  */
    /* JADX WARN: Removed duplicated region for block: B:1521:0x2956  */
    /* JADX WARN: Removed duplicated region for block: B:1523:0x295d  */
    /* JADX WARN: Removed duplicated region for block: B:1530:0x2973  */
    /* JADX WARN: Removed duplicated region for block: B:1532:0x297a  */
    /* JADX WARN: Removed duplicated region for block: B:1533:0x298b  */
    /* JADX WARN: Removed duplicated region for block: B:1534:0x298e  */
    /* JADX WARN: Removed duplicated region for block: B:1535:0x2999  */
    /* JADX WARN: Removed duplicated region for block: B:1542:0x29b4  */
    /* JADX WARN: Removed duplicated region for block: B:1543:0x29b7  */
    /* JADX WARN: Removed duplicated region for block: B:1544:0x29ba  */
    /* JADX WARN: Removed duplicated region for block: B:1545:0x29bd  */
    /* JADX WARN: Removed duplicated region for block: B:1546:0x29c0  */
    /* JADX WARN: Removed duplicated region for block: B:1547:0x29c3  */
    /* JADX WARN: Removed duplicated region for block: B:1548:0x29c6  */
    /* JADX WARN: Removed duplicated region for block: B:1551:0x29d3  */
    /* JADX WARN: Removed duplicated region for block: B:1565:0x2a0f  */
    /* JADX WARN: Removed duplicated region for block: B:1578:0x2a56  */
    /* JADX WARN: Removed duplicated region for block: B:1581:0x2a6b  */
    /* JADX WARN: Removed duplicated region for block: B:1589:0x2aad  */
    /* JADX WARN: Removed duplicated region for block: B:1592:0x2aba  */
    /* JADX WARN: Removed duplicated region for block: B:1595:0x2acb  */
    /* JADX WARN: Removed duplicated region for block: B:1608:0x2b09  */
    /* JADX WARN: Removed duplicated region for block: B:1611:0x2b3b  */
    /* JADX WARN: Removed duplicated region for block: B:1614:0x2b4f  */
    /* JADX WARN: Removed duplicated region for block: B:1620:0x2b89  */
    /* JADX WARN: Removed duplicated region for block: B:1623:0x2bb1  */
    /* JADX WARN: Removed duplicated region for block: B:1635:0x2c1c  */
    /* JADX WARN: Removed duplicated region for block: B:1640:0x2c7b  */
    /* JADX WARN: Removed duplicated region for block: B:1649:0x2ca7  */
    /* JADX WARN: Removed duplicated region for block: B:1652:0x2cc1  */
    /* JADX WARN: Removed duplicated region for block: B:1657:0x2cf5  */
    /* JADX WARN: Removed duplicated region for block: B:1662:0x2d08  */
    /* JADX WARN: Removed duplicated region for block: B:1665:0x2d19  */
    /* JADX WARN: Removed duplicated region for block: B:1668:0x2d38  */
    /* JADX WARN: Removed duplicated region for block: B:1673:0x2da7  */
    /* JADX WARN: Removed duplicated region for block: B:1676:0x2dbc  */
    /* JADX WARN: Removed duplicated region for block: B:1682:0x2dce  */
    /* JADX WARN: Removed duplicated region for block: B:1686:0x2ddd  */
    /* JADX WARN: Removed duplicated region for block: B:1693:0x2df9  */
    /* JADX WARN: Removed duplicated region for block: B:1696:0x2e2b  */
    /* JADX WARN: Removed duplicated region for block: B:1699:0x2e40  */
    /* JADX WARN: Removed duplicated region for block: B:1702:0x2e5b  */
    /* JADX WARN: Removed duplicated region for block: B:1705:0x2e82  */
    /* JADX WARN: Removed duplicated region for block: B:1708:0x2e8b  */
    /* JADX WARN: Removed duplicated region for block: B:1711:0x2eae  */
    /* JADX WARN: Removed duplicated region for block: B:1712:0x2eb0  */
    /* JADX WARN: Removed duplicated region for block: B:1713:0x2eb2  */
    /* JADX WARN: Removed duplicated region for block: B:1714:0x2eb5  */
    /* JADX WARN: Removed duplicated region for block: B:1715:0x2ec0  */
    /* JADX WARN: Removed duplicated region for block: B:1717:0x2ec8  */
    /* JADX WARN: Removed duplicated region for block: B:1718:0x2ecb  */
    /* JADX WARN: Removed duplicated region for block: B:1719:0x2ece  */
    /* JADX WARN: Removed duplicated region for block: B:1720:0x2ed1  */
    /* JADX WARN: Removed duplicated region for block: B:1721:0x2ed4  */
    /* JADX WARN: Removed duplicated region for block: B:1722:0x2ed7  */
    /* JADX WARN: Removed duplicated region for block: B:1723:0x2eda  */
    /* JADX WARN: Removed duplicated region for block: B:1724:0x2edd  */
    /* JADX WARN: Removed duplicated region for block: B:1725:0x2ee0  */
    /* JADX WARN: Removed duplicated region for block: B:1730:0x2eed  */
    /* JADX WARN: Removed duplicated region for block: B:1736:0x2f12  */
    /* JADX WARN: Removed duplicated region for block: B:1740:0x2f43  */
    /* JADX WARN: Removed duplicated region for block: B:1743:0x2f65  */
    /* JADX WARN: Removed duplicated region for block: B:1748:0x2f88  */
    /* JADX WARN: Removed duplicated region for block: B:1757:0x2fa9  */
    /* JADX WARN: Removed duplicated region for block: B:1765:0x2fd4 A[LOOP:15: B:1763:0x2fce->B:1765:0x2fd4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:1768:0x2ff2  */
    /* JADX WARN: Removed duplicated region for block: B:1779:0x3018 A[LOOP:16: B:1777:0x3012->B:1779:0x3018, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:1783:0x3046 A[LOOP:17: B:1781:0x3040->B:1783:0x3046, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:1786:0x306a  */
    /* JADX WARN: Removed duplicated region for block: B:1791:0x3080 A[LOOP:18: B:1789:0x307a->B:1791:0x3080, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:1794:0x309e  */
    /* JADX WARN: Removed duplicated region for block: B:1806:0x30d1  */
    /* JADX WARN: Removed duplicated region for block: B:1811:0x30e0  */
    /* JADX WARN: Removed duplicated region for block: B:1816:0x30f3  */
    /* JADX WARN: Removed duplicated region for block: B:1825:0x3113 A[LOOP:19: B:1823:0x310d->B:1825:0x3113, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:1831:0x3147 A[LOOP:20: B:1829:0x3141->B:1831:0x3147, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:1835:0x3175 A[LOOP:21: B:1833:0x316f->B:1835:0x3175, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:1838:0x31a9  */
    /* JADX WARN: Removed duplicated region for block: B:1845:0x31c2  */
    /* JADX WARN: Removed duplicated region for block: B:1848:0x31d1  */
    /* JADX WARN: Removed duplicated region for block: B:1853:0x31ed  */
    /* JADX WARN: Removed duplicated region for block: B:1859:0x3220  */
    /* JADX WARN: Removed duplicated region for block: B:1862:0x3237  */
    /* JADX WARN: Removed duplicated region for block: B:1866:0x3256  */
    /* JADX WARN: Removed duplicated region for block: B:1869:0x326c  */
    /* JADX WARN: Removed duplicated region for block: B:1872:0x327c  */
    /* JADX WARN: Removed duplicated region for block: B:1880:0x32be  */
    /* JADX WARN: Removed duplicated region for block: B:1883:0x32e4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:1887:0x32f3  */
    /* JADX WARN: Removed duplicated region for block: B:1894:0x332b  */
    /* JADX WARN: Removed duplicated region for block: B:1896:0x3331  */
    /* JADX WARN: Removed duplicated region for block: B:1910:0x3368  */
    /* JADX WARN: Removed duplicated region for block: B:1915:0x3390  */
    /* JADX WARN: Removed duplicated region for block: B:1932:0x340e  */
    /* JADX WARN: Removed duplicated region for block: B:1934:0x3416  */
    /* JADX WARN: Removed duplicated region for block: B:1935:0x341a  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0b71  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0d2b  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0d47  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0d54  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x0da8  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x0db1  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0de6 A[PHI: r2
      0x0de6: PHI (r2v219 com.ss.android.ugc.aweme.shortvideo.AVMusic) = (r2v218 com.ss.android.ugc.aweme.shortvideo.AVMusic), (r2v754 com.ss.android.ugc.aweme.shortvideo.AVMusic) binds: [B:424:0x0dde, B:426:0x0de4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:430:0x0df9  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x0e0d  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x0e26  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0e40  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x0ec1  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x0f2e  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x0f40  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x0f78  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x0f91  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x0f9b  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x0fdd  */
    /* JADX WARN: Removed duplicated region for block: B:479:0x0fee  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x0fff  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x1010  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x1022  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x103c  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x104a  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x107a  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x109a  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x10e3  */
    /* JADX WARN: Removed duplicated region for block: B:525:0x1109  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x111f  */
    /* JADX WARN: Removed duplicated region for block: B:532:0x1128  */
    /* JADX WARN: Removed duplicated region for block: B:535:0x113f  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x1143  */
    /* JADX WARN: Removed duplicated region for block: B:537:0x1147  */
    /* JADX WARN: Removed duplicated region for block: B:538:0x114f  */
    /* JADX WARN: Removed duplicated region for block: B:539:0x1152  */
    /* JADX WARN: Removed duplicated region for block: B:540:0x1156  */
    /* JADX WARN: Removed duplicated region for block: B:548:0x117c  */
    /* JADX WARN: Removed duplicated region for block: B:559:0x11ae  */
    /* JADX WARN: Removed duplicated region for block: B:562:0x11cd  */
    /* JADX WARN: Removed duplicated region for block: B:565:0x11e3  */
    /* JADX WARN: Removed duplicated region for block: B:568:0x11f9  */
    /* JADX WARN: Removed duplicated region for block: B:571:0x120a  */
    /* JADX WARN: Removed duplicated region for block: B:574:0x1222  */
    /* JADX WARN: Removed duplicated region for block: B:577:0x1243  */
    /* JADX WARN: Removed duplicated region for block: B:580:0x1256  */
    /* JADX WARN: Removed duplicated region for block: B:583:0x1268  */
    /* JADX WARN: Removed duplicated region for block: B:586:0x12a2  */
    /* JADX WARN: Removed duplicated region for block: B:589:0x12be  */
    /* JADX WARN: Removed duplicated region for block: B:597:0x12f9  */
    /* JADX WARN: Removed duplicated region for block: B:600:0x1315  */
    /* JADX WARN: Removed duplicated region for block: B:603:0x1330  */
    /* JADX WARN: Removed duplicated region for block: B:618:0x1375  */
    /* JADX WARN: Removed duplicated region for block: B:620:0x137e  */
    /* JADX WARN: Removed duplicated region for block: B:624:0x13a3  */
    /* JADX WARN: Removed duplicated region for block: B:640:0x13f8  */
    /* JADX WARN: Removed duplicated region for block: B:643:0x140b  */
    /* JADX WARN: Removed duplicated region for block: B:656:0x1476  */
    /* JADX WARN: Removed duplicated region for block: B:659:0x1489  */
    /* JADX WARN: Removed duplicated region for block: B:662:0x149b  */
    /* JADX WARN: Removed duplicated region for block: B:665:0x14a9  */
    /* JADX WARN: Removed duplicated region for block: B:674:0x14ce  */
    /* JADX WARN: Removed duplicated region for block: B:678:0x14db  */
    /* JADX WARN: Removed duplicated region for block: B:681:0x14e5  */
    /* JADX WARN: Removed duplicated region for block: B:687:0x14fc  */
    /* JADX WARN: Removed duplicated region for block: B:690:0x1506  */
    /* JADX WARN: Removed duplicated region for block: B:696:0x151d  */
    /* JADX WARN: Removed duplicated region for block: B:699:0x1527  */
    /* JADX WARN: Removed duplicated region for block: B:710:0x1571  */
    /* JADX WARN: Removed duplicated region for block: B:713:0x1582  */
    /* JADX WARN: Removed duplicated region for block: B:716:0x15a5  */
    /* JADX WARN: Removed duplicated region for block: B:719:0x15e8  */
    /* JADX WARN: Removed duplicated region for block: B:728:0x1635  */
    /* JADX WARN: Removed duplicated region for block: B:738:0x1657 A[PHI: r4
      0x1657: PHI (r4v310 boolean) = (r4v41 boolean), (r4v41 boolean), (r4v311 boolean) binds: [B:1155:0x2008, B:1151:0x1ff6, B:737:0x1655] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:741:0x1665  */
    /* JADX WARN: Removed duplicated region for block: B:744:0x1672  */
    /* JADX WARN: Removed duplicated region for block: B:751:0x168c  */
    /* JADX WARN: Removed duplicated region for block: B:758:0x16a6  */
    /* JADX WARN: Removed duplicated region for block: B:765:0x16c6  */
    /* JADX WARN: Removed duplicated region for block: B:768:0x16df  */
    /* JADX WARN: Removed duplicated region for block: B:771:0x16f0  */
    /* JADX WARN: Removed duplicated region for block: B:774:0x1710  */
    /* JADX WARN: Removed duplicated region for block: B:779:0x1728  */
    /* JADX WARN: Removed duplicated region for block: B:782:0x1735  */
    /* JADX WARN: Removed duplicated region for block: B:785:0x174f  */
    /* JADX WARN: Removed duplicated region for block: B:788:0x1765  */
    /* JADX WARN: Removed duplicated region for block: B:791:0x1781  */
    /* JADX WARN: Removed duplicated region for block: B:796:0x179e  */
    /* JADX WARN: Removed duplicated region for block: B:799:0x17ab  */
    /* JADX WARN: Removed duplicated region for block: B:802:0x17c5  */
    /* JADX WARN: Removed duplicated region for block: B:805:0x17db  */
    /* JADX WARN: Removed duplicated region for block: B:808:0x17f5  */
    /* JADX WARN: Removed duplicated region for block: B:813:0x1812  */
    /* JADX WARN: Removed duplicated region for block: B:816:0x1823  */
    /* JADX WARN: Removed duplicated region for block: B:819:0x1830  */
    /* JADX WARN: Removed duplicated region for block: B:823:0x183c  */
    /* JADX WARN: Removed duplicated region for block: B:826:0x184b  */
    /* JADX WARN: Removed duplicated region for block: B:830:0x1857  */
    /* JADX WARN: Removed duplicated region for block: B:833:0x1866  */
    /* JADX WARN: Removed duplicated region for block: B:837:0x1872  */
    /* JADX WARN: Removed duplicated region for block: B:840:0x1881  */
    /* JADX WARN: Removed duplicated region for block: B:846:0x189f  */
    /* JADX WARN: Removed duplicated region for block: B:851:0x18b8  */
    /* JADX WARN: Removed duplicated region for block: B:856:0x18d1  */
    /* JADX WARN: Removed duplicated region for block: B:861:0x18ea  */
    /* JADX WARN: Removed duplicated region for block: B:865:0x18f9  */
    /* JADX WARN: Removed duplicated region for block: B:871:0x1917  */
    /* JADX WARN: Removed duplicated region for block: B:875:0x1926  */
    /* JADX WARN: Removed duplicated region for block: B:895:0x197a  */
    /* JADX WARN: Removed duplicated region for block: B:898:0x198a  */
    /* JADX WARN: Removed duplicated region for block: B:909:0x19c2  */
    /* JADX WARN: Removed duplicated region for block: B:913:0x19ce  */
    /* JADX WARN: Removed duplicated region for block: B:917:0x1a1b  */
    /* JADX WARN: Removed duplicated region for block: B:920:0x1a49  */
    /* JADX WARN: Removed duplicated region for block: B:931:0x1a8c  */
    /* JADX WARN: Removed duplicated region for block: B:944:0x1ac6  */
    /* JADX WARN: Removed duplicated region for block: B:952:0x1b21  */
    /* JADX WARN: Removed duplicated region for block: B:955:0x1b49  */
    /* JADX WARN: Removed duplicated region for block: B:960:0x1b83  */
    /* JADX WARN: Removed duplicated region for block: B:997:0x1c61  */
    /* JADX WARN: Type inference failed for: r2v849, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v316 */
    /* JADX WARN: Type inference failed for: r5v325 */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJJIJ(android.content.Context r40, X.InterfaceC744940T3x r41, java.lang.String r42, boolean r43, kotlin.jvm.functions.Function1<? super com.ss.android.ugc.aweme.app.event.EventMapBuilder, kotlin.Unit> r44) {
        /*
            Method dump skipped, instructions count: 13347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.mob.PublishMob.LJJIJ(android.content.Context, X.0T3x, java.lang.String, boolean, kotlin.jvm.functions.Function1):void");
    }

    @JvmStatic
    public static final int LJIILL() {
        return Keva.getRepo("launch_to_shoot").getInt("launch_to_shoot_length", 0);
    }

    public static String LJIILJJIL(InterfaceC744940T3x interfaceC744940T3x) {
        LiveModel liveModelAo = interfaceC744940T3x.Ao();
        if (liveModelAo != null) {
            int publishChannel = liveModelAo.getPublishChannel();
            if (publishChannel != 1) {
                if (publishChannel == 2) {
                    return "0";
                }
                return null;
            }
            return ProfileManager.VERSION;
        }
        return null;
    }

    @JvmStatic
    public static final void LJJIIJZLJL(InterfaceC744940T3x delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        CreativeMonitorExperiment.LJII("ic_publish", new ALambdaS902S0100000_18(delegate, 140));
    }

    @JvmStatic
    public static final long LJJIJIIJIL(BaseShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        CommerceModel commerceModel = shortVideoContext.getCommerceModel();
        if (commerceModel != null) {
            return commerceModel.getStarAtlasOrderId();
        }
        return 0L;
    }

    public static int LJIILIIL(BaseShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        if (C2268221DjV.LIZ().LJIIZILJ().LJJ(shortVideoContext)) {
            return 2;
        }
        if (C2268221DjV.LIZ().LJIIZILJ().LJIJJ(shortVideoContext)) {
            return 5;
        }
        EditPermissionModel editPermissionModel = shortVideoContext.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
        return C748930TJg.LJ(new C745360T5n(AwemePermissionDependScene.PUBLISH_MOB, C0TDB.LJIILIIL(shortVideoContext).LIZ), editPermissionModel);
    }

    @JvmStatic
    public static final void LJIJJLI(InfiniAudioModel audioData) {
        Intrinsics.checkNotNullParameter(audioData, "audioData");
        String musicId = audioData.getMusicId();
        if (!TextUtils.isEmpty(musicId) && Intrinsics.areEqual("edit_page_recommend", audioData.getMusicModel().getSelectedFrom()) && 1 == audioData.getMusicModel().getComFrom()) {
            CreativeMonitorExperiment.LJII("jarvis_item_click", new ALambdaS143S1100000_18(musicId, audioData, 21));
        }
    }

    public static String LJIIZILJ(InterfaceC744940T3x interfaceC744940T3x) {
        String passthoughEffectId;
        CreationModel creationModel;
        String passthoughOriginalEffectId;
        String passthoughEffectId2;
        CreationModel creationModel2 = interfaceC744940T3x.getEditReportModel().getCreationModel();
        String passthoughOriginalEffectId2 = null;
        if (creationModel2 != null && (passthoughEffectId = creationModel2.getPassthoughEffectId()) != null && !StringsKt__StringsKt.isBlank(passthoughEffectId) && (creationModel = interfaceC744940T3x.getEditReportModel().getCreationModel()) != null && (passthoughOriginalEffectId = creationModel.getPassthoughOriginalEffectId()) != null && !StringsKt__StringsKt.isBlank(passthoughOriginalEffectId)) {
            CreationModel creationModel3 = interfaceC744940T3x.getEditReportModel().getCreationModel();
            if (creationModel3 != null) {
                passthoughEffectId2 = creationModel3.getPassthoughEffectId();
            } else {
                passthoughEffectId2 = null;
            }
            CreationModel creationModel4 = interfaceC744940T3x.getEditReportModel().getCreationModel();
            if (creationModel4 != null) {
                passthoughOriginalEffectId2 = creationModel4.getPassthoughOriginalEffectId();
            }
            if (Intrinsics.areEqual(passthoughEffectId2, passthoughOriginalEffectId2)) {
                return ProfileManager.VERSION;
            }
            return "0";
        }
        return interfaceC744940T3x.Yq();
    }

    @JvmStatic
    public static final int LJIJ(String str) {
        List listEmptyList;
        List listEmptyList2;
        if (str == null || (listEmptyList = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        String str2 = C744890T3s.LIZIZ;
        if (str2 != null) {
            Intrinsics.checkNotNull(str2);
            listEmptyList2 = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        } else {
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        if (listEmptyList.isEmpty() || listEmptyList2.isEmpty()) {
            return 0;
        }
        List listPlus = CollectionsKt___CollectionsKt.plus((Collection) listEmptyList, (Iterable) listEmptyList2);
        int size = listPlus.size();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listPlus.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(it.next());
        }
        if (size == linkedHashSet.size()) {
            return 0;
        }
        return 1;
    }

    public static int LJIJI(InterfaceC744940T3x mModel) {
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        if ((!mModel.isFromNotes() && !mModel.isFromNotesWithoutSkip()) || !HangoutNotesLandingStyleAB.INSTANCE.getEnable() || !C1BKR.LIZIZ.LJIIJJI()) {
            return 0;
        }
        EditPermissionModel editPermissionModel = mModel.getEditPermissionModel();
        C745370T5o consumerInfo = C0TDB.LJIILIIL(mModel.Ri());
        Intrinsics.checkNotNullParameter(editPermissionModel, "<this>");
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        if (C0TDB.LIZJ(editPermissionModel, AwemePermissionDependScene.PERMISSION_TYPE_JUDGE, consumerInfo) != 0 || mModel.getPublishModel().isFromShortCutPublish() || AccountProxyService.userService().getCurUser().isSecret()) {
            return 0;
        }
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.CharSequence] */
    @JvmStatic
    public static final void LJIJJ(VideoPublishEditModel model) {
        ?? r0;
        Intrinsics.checkNotNullParameter(model, "model");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String str = "";
        if (TextUtils.isEmpty(model.musicId)) {
            r0 = "";
        } else {
            r0 = model.musicId;
        }
        objectRef.element = r0;
        if (TextUtils.isEmpty(r0)) {
            AVMusic aVMusic = model.music;
            T t2 = str;
            if (aVMusic != null) {
                String musicId = aVMusic.getMusicId();
                t2 = str;
                if (musicId != null) {
                    t2 = musicId;
                }
            }
            objectRef.element = t2;
        }
        if (!TextUtils.isEmpty((CharSequence) objectRef.element) && Intrinsics.areEqual("edit_page_recommend", model.getEditMusicModel().getSelectedFrom()) && 1 == model.getEditMusicModel().getComFrom()) {
            CreativeMonitorExperiment.LJII("jarvis_item_click", new ALambdaS491S0200000_18(objectRef, (Ref.ObjectRef<String>) model, (VideoPublishEditModel) 45));
        }
    }

    @JvmStatic
    public static final void LJJIII(VideoPublishEditModel mModel) {
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            UtilityKotlinExtentionsKt.forEach(new JSONArray(C0RLA.LIZ(mModel.getAllSegment())), new ALambdaS902S0100000_18(linkedHashMap, (Map<String, String>) 138));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.mob.pub5", "matfriinrecef", "org/json/JSONException", ProfileManager.VERSION);
            C1G59.LJI(C0GHI.LIZIZ, e.getMessage());
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            LJIL((String) entry.getKey(), AtMethod.RELATION, (String) entry.getValue(), mModel.isDuet(), mModel.getEditReportModel().getShootWay());
        }
    }

    @JvmStatic
    public static final void LJJIIJ(InterfaceC744940T3x dataProvider) {
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            UtilityKotlinExtentionsKt.forEach(new JSONArray(C0RLA.LIZ(dataProvider.kq())), new ALambdaS902S0100000_18(linkedHashMap, (Map<String, String>) 139));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.mob.pub5", "matfriinrecef", "org/json/JSONException", ProfileManager.VERSION);
            C1G59.LJI(C0GHI.LIZIZ, e.getMessage());
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            LJIL((String) entry.getKey(), AtMethod.RELATION, (String) entry.getValue(), dataProvider.LJJIIJ(), dataProvider.getEditReportModel().getShootWay());
        }
    }

    @JvmStatic
    public static final void LJJ(VideoPublishEditModel mModel) {
        boolean z;
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        List<InteractStickerStruct> listLJIIJJI = C0TMS.LJIIJJI(mModel.getMainBusinessContext(), 8, InteractTrackPage.TRACK_PAGE_EDIT);
        if (listLJIIJJI != null && !listLJIIJJI.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            Iterator<InteractStickerStruct> it = listLJIIJJI.iterator();
            while (it.hasNext()) {
                MentionStruct mentionInfo = it.next().getMentionInfo();
                if (mentionInfo != null) {
                    LJIL(mentionInfo.getUserId(), AtMethod.STICKER, String.valueOf(mentionInfo.getFollowStatus()), mModel.isDuet(), null);
                }
            }
        }
        List<InteractStickerStruct> listLJIIJJI2 = C0TMS.LJIIJJI(mModel.getMainBusinessContext(), 13, InteractTrackPage.TRACK_PAGE_EDIT);
        if (listLJIIJJI2 != null) {
            Iterator<T> it2 = listLJIIJJI2.iterator();
            while (it2.hasNext()) {
                List<TextInteractionStickerStruct> textInteraction = ((InteractStickerStruct) it2.next()).getTextInteraction();
                if (textInteraction != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : textInteraction) {
                        if (((TextInteractionStickerStruct) obj).type == 1) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        MentionStruct mentionStruct = ((TextInteractionStickerStruct) it3.next()).mentionInfo;
                        if (mentionStruct != null) {
                            LJIL(mentionStruct.getUserId(), AtMethod.STICKER, String.valueOf(mentionStruct.getFollowStatus()), mModel.isDuet(), null);
                        }
                    }
                }
            }
        }
    }

    @JvmStatic
    public static final void LJJI(InterfaceC744940T3x dataProvider) {
        boolean z;
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        List<InteractStickerStruct> listLJIIJJI = C0TMS.LJIIJJI(dataProvider.mo15if(), 8, InteractTrackPage.TRACK_PAGE_EDIT);
        if (listLJIIJJI != null && !listLJIIJJI.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            Iterator<InteractStickerStruct> it = listLJIIJJI.iterator();
            while (it.hasNext()) {
                MentionStruct mentionInfo = it.next().getMentionInfo();
                if (mentionInfo != null) {
                    LJIL(mentionInfo.getUserId(), AtMethod.STICKER, String.valueOf(mentionInfo.getFollowStatus()), dataProvider.LJJIIJ(), null);
                }
            }
        }
        List<InteractStickerStruct> listLJIIJJI2 = C0TMS.LJIIJJI(dataProvider.mo15if(), 13, InteractTrackPage.TRACK_PAGE_EDIT);
        if (listLJIIJJI2 != null) {
            Iterator<T> it2 = listLJIIJJI2.iterator();
            while (it2.hasNext()) {
                List<TextInteractionStickerStruct> textInteraction = ((InteractStickerStruct) it2.next()).getTextInteraction();
                if (textInteraction != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : textInteraction) {
                        if (((TextInteractionStickerStruct) obj).type == 1) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        MentionStruct mentionStruct = ((TextInteractionStickerStruct) it3.next()).mentionInfo;
                        if (mentionStruct != null) {
                            LJIL(mentionStruct.getUserId(), AtMethod.STICKER, String.valueOf(mentionStruct.getFollowStatus()), dataProvider.LJJIIJ(), null);
                        }
                    }
                }
            }
        }
    }

    public static void LIZ(EventMapBuilder eventMapBuilder, InterfaceC744940T3x interfaceC744940T3x) {
        if (interfaceC744940T3x instanceof InfiniCreationDataProvider) {
            InfiniCreationDataProvider infiniCreationDataProvider = (InfiniCreationDataProvider) interfaceC744940T3x;
            if (CreationReviewerExtKt.g(infiniCreationDataProvider.LIZ) && infiniCreationDataProvider.LIZ.getPublishModel().isCoverImageEdited()) {
                eventMapBuilder.appendParam("recommend_index", ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) infiniCreationDataProvider.LIZ.getEditorData().getPackData())).getCoverModel().getRecommendCoverIndex());
            }
        }
    }

    public static void LIZLLL(EventMapBuilder eventMapBuilder, InterfaceC744940T3x interfaceC744940T3x) {
        long jLongValue;
        String str;
        String strValueOf;
        Long publicTime = interfaceC744940T3x.getPublishModel().getPublicTime();
        if (publicTime != null) {
            jLongValue = publicTime.longValue();
        } else {
            jLongValue = 0;
        }
        boolean zLIZ = ScheduledPublishHelper.LIZ(interfaceC744940T3x.Ri());
        if (zLIZ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilder.appendParam("is_scheduled", str);
        if (zLIZ) {
            strValueOf = String.valueOf(jLongValue / 1000);
        } else {
            strValueOf = "";
        }
        eventMapBuilder.appendParam("scheduled_time", strValueOf);
    }

    public static void LJIIIIZZ(EventMapBuilder eventMapBuilder, RedPacketInfo redPacketInfo) {
        String str;
        if (redPacketInfo != null) {
            if (redPacketInfo.isMicroGameSwitchOn()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            eventMapBuilder.appendParam("is_mg_redpacket", str);
            eventMapBuilder.appendParam("redpacket_id", redPacketInfo.getRedPacketId());
            eventMapBuilder.appendParam("redpacket_coupon_id", redPacketInfo.getCouponId());
            eventMapBuilder.appendParam("redpacket_number", redPacketInfo.getRedPacketNum());
        }
    }

    public static String LJIIL(PublishModel mModel, NewCoverMobParams newCoverMobParams) {
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        if (StringExtKt.isNotNullOrEmpty(newCoverMobParams.getCoverTabName())) {
            return newCoverMobParams.getCoverTabName();
        }
        String coverToolsInfo = mModel.getCoverToolsInfo();
        if (StringExtKt.isNotNullOrEmpty(coverToolsInfo)) {
            Intrinsics.checkNotNull(coverToolsInfo);
            return new JSONObject(coverToolsInfo).optString("cover_tab_name");
        }
        return null;
    }

    public static void LJJIIZI(InterfaceC744940T3x interfaceC744940T3x, String str) {
        String strLJIIJJI;
        if (interfaceC744940T3x.Mo()) {
            strLJIIJJI = "";
        } else {
            strLJIIJJI = interfaceC744940T3x.LJIIJJI();
        }
        String strBn = interfaceC744940T3x.bn();
        if (strBn != null) {
            CreativeMonitorExperiment.LJII("prop_publish", new ALambdaS12S3100000_18(strBn, strLJIIJJI, interfaceC744940T3x, str, 2));
        }
    }

    public static void LIZJ(EventMapBuilder eventMapBuilder, InterfaceC744940T3x interfaceC744940T3x) {
        boolean z;
        AISearchCoverModel aiSearchCoverModel;
        String shootWay = interfaceC744940T3x.getEditReportModel().getShootWay();
        if (shootWay != null && shootWay.equals("lv_sync")) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolIsHoldCapcutCover = interfaceC744940T3x.getEditReportModel().isHoldCapcutCover();
        Boolean bool = Boolean.TRUE;
        boolean zAreEqual = Intrinsics.areEqual(boolIsHoldCapcutCover, bool);
        if (z && zAreEqual) {
            eventMapBuilder.appendParam("original_cover_from", "capcut");
            return;
        }
        if (interfaceC744940T3x instanceof InfiniCreationDataProvider) {
            InfiniCreationDataProvider infiniCreationDataProvider = (InfiniCreationDataProvider) interfaceC744940T3x;
            CoverImgModel coverImgModel = infiniCreationDataProvider.LIZ.getPublishModel().getCoverImgModel();
            if (coverImgModel != null && (aiSearchCoverModel = coverImgModel.getAiSearchCoverModel()) != null && Intrinsics.areEqual(aiSearchCoverModel.getHasAllResources(), bool)) {
                eventMapBuilder.appendParam("original_cover_from", "AI_search");
            } else if (infiniCreationDataProvider.LIZ.getPublishModel().isCoverImageEdited()) {
                eventMapBuilder.appendParam("original_cover_from", "original_cover_editor");
            }
        }
    }

    public static void LJ(EventMapBuilder eventMapBuilder, InterfaceC744940T3x interfaceC744940T3x) {
        JSONObject jSONObjectOptJSONObject;
        try {
            String strVj = interfaceC744940T3x.vj();
            if (strVj != null && !StringsKt__StringsKt.isBlank(strVj) && (jSONObjectOptJSONObject = new JSONObject(strVj).optJSONObject("data")) != null && Intrinsics.areEqual(jSONObjectOptJSONObject.optString("product"), "lv")) {
                String strOptString = jSONObjectOptJSONObject.optString("stickerId");
                Intrinsics.checkNotNull(strOptString);
                if ((!StringsKt__StringsKt.isBlank(strOptString)) && strOptString != null) {
                    eventMapBuilder.appendParam("videocut_template_id", strOptString);
                }
                String strOptString2 = jSONObjectOptJSONObject.optString("capabilityName");
                Intrinsics.checkNotNull(strOptString2);
                if ((true ^ StringsKt__StringsKt.isBlank(strOptString2)) && strOptString2 != null) {
                    eventMapBuilder.appendParam("capabilityName", strOptString2);
                }
                LJIILLIIL(eventMapBuilder, jSONObjectOptJSONObject);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.mob.pub5", "addVideoCutAnchorInfo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJII(com.ss.android.ugc.aweme.app.event.EventMapBuilder r6, com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel r7) {
        /*
            java.lang.String r5 = "1"
            r4 = 0
            if (r7 == 0) goto L4c
            java.lang.String r0 = r7.getAppUrl()
            if (r0 == 0) goto L46
            android.net.Uri r1 = android.net.Uri.parse(r0)     // Catch: java.lang.Throwable -> L2a
            java.lang.String r0 = "_is_from_game_publisher"
            java.lang.String r0 = r1.getQueryParameter(r0)     // Catch: java.lang.Throwable -> L2a
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)     // Catch: java.lang.Throwable -> L2a
            if (r0 == 0) goto L25
            java.lang.String r0 = "game_id"
            java.lang.String r1 = r1.getQueryParameter(r0)     // Catch: java.lang.Throwable -> L2a
        L21:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L2a
            goto L3b
        L25:
            java.lang.String r1 = r7.getAppId()     // Catch: java.lang.Throwable -> L2a
            goto L21
        L2a:
            r3 = move-exception
            java.lang.String r2 = "java/lang/Throwable"
            java.lang.String r1 = "c.s.a.u.aw.sho.mob.pub5"
            java.lang.String r0 = "apmicgap"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r5)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r3)
            kotlin.Result.m1866constructorimpl(r1)
        L3b:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L42
            r1 = r4
        L42:
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L4e
        L46:
            java.lang.String r1 = r7.getAppId()
            if (r1 != 0) goto L4e
        L4c:
            java.lang.String r1 = ""
        L4e:
            java.lang.String r0 = "mp_id"
            r6.appendParam(r0, r1)
            java.lang.String r1 = "_param_for_special"
            java.lang.String r0 = "micro_game"
            r6.appendParam(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.mob.PublishMob.LJII(com.ss.android.ugc.aweme.app.event.EventMapBuilder, com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel):void");
    }

    public static void LJIIJJI(EventMapBuilder eventMapBuilder, InterfaceC744940T3x mModel) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        eventMapBuilder.appendParam("filter_list", mModel.ar());
        eventMapBuilder.appendParam("filter_id_list", mModel.np());
        eventMapBuilder.appendParam("edit_page_filter_list", mModel.zk());
        eventMapBuilder.appendParam("edit_page_filter_id_list", mModel.lp());
        eventMapBuilder.appendParam("shoot_page_filter_list", mModel.kk());
        eventMapBuilder.appendParam("shoot_page_filter_id_list", mModel.Zr());
    }

    @JvmStatic
    public static final void LJJIFFI(VideoPublishEditModel model, List list) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (list != null && !list.isEmpty()) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                TextExtraStruct textExtraStruct = (TextExtraStruct) obj;
                if (textExtraStruct != null && textExtraStruct.getType() == 0) {
                    if (Intrinsics.areEqual(model.getEditReportModel().getShootWay(), "aweme_avatar")) {
                        LJIL(textExtraStruct.getUserId(), AtMethod.TEXT, "2", false, null);
                    } else {
                        LJIL(textExtraStruct.getUserId(), AtMethod.TEXT, String.valueOf(textExtraStruct.getUserFollowStatus()), model.isDuet(), null);
                    }
                }
                i = i2;
            }
        }
    }

    @JvmStatic
    public static final void LJJII(List<? extends TextExtraStruct> list, InterfaceC744940T3x dataProvider) {
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        if (list != null && !list.isEmpty()) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                TextExtraStruct textExtraStruct = (TextExtraStruct) obj;
                if (textExtraStruct != null && textExtraStruct.getType() == 0) {
                    if (Intrinsics.areEqual(dataProvider.getEditReportModel().getShootWay(), "aweme_avatar")) {
                        LJIL(textExtraStruct.getUserId(), AtMethod.TEXT, "2", false, null);
                    } else {
                        LJIL(textExtraStruct.getUserId(), AtMethod.TEXT, String.valueOf(textExtraStruct.getUserFollowStatus()), dataProvider.LJJIIJ(), null);
                    }
                }
                i = i2;
            }
        }
    }

    @JvmStatic
    public static final void LJJIIZ(EventMapBuilder eventMapBuilder, CommerceModel model) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        Intrinsics.checkNotNullParameter(model, "model");
        PoiTaskModel poiPublishTask = model.getPoiPublishTask();
        if (poiPublishTask == null) {
            return;
        }
        eventMapBuilder.appendParam("life_task_type", poiPublishTask.getTaskType());
        eventMapBuilder.appendParam("life_task_id", poiPublishTask.getTaskId());
        String taskExtra = poiPublishTask.getTaskExtra();
        if (taskExtra == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(taskExtra);
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                eventMapBuilder.appendParam(next, jSONObject.optString(next));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.mob.pub5", "mpoita", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJIILLIIL(EventMapBuilder eventMapBuilder, JSONObject jSONObject) {
        if (LvPublishSingleSongShootWayEnabled.getValue() && Intrinsics.areEqual(eventMapBuilder.getValue("shoot_way"), "lv_sync")) {
            try {
                String strOptString = jSONObject.optString("deeplinkAddition");
                if (strOptString != null && !StringsKt__StringsKt.isBlank(strOptString)) {
                    JSONObject jSONObject2 = new JSONObject(strOptString);
                    String strOptString2 = jSONObject2.optString("aweme_enter_from");
                    Intrinsics.checkNotNull(strOptString2);
                    if (AnchorBusinessIDKt.enterFromIsMusicDetailOrTrendsPage(strOptString2)) {
                        eventMapBuilder.appendParam("shoot_way", "single_song");
                        String strOptString3 = jSONObject2.optString("aweme_trends_id");
                        Intrinsics.checkNotNull(strOptString3);
                        if ((!StringsKt__StringsKt.isBlank(strOptString3)) && strOptString3 != null) {
                            eventMapBuilder.appendParam("trends_id", strOptString3);
                        }
                        String strOptString4 = jSONObject2.optString("aweme_trends_shoot_enter_method");
                        Intrinsics.checkNotNull(strOptString4);
                        if ((!StringsKt__StringsKt.isBlank(strOptString4)) && strOptString4 != null) {
                            eventMapBuilder.appendParam("shoot_enter_method", strOptString4);
                        }
                    }
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.mob.pub5", "handleLvPublishSingleSongShootWay", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public static void LJJIJIIJI(PublishMobConfig publishMobConfig, EventMapBuilder eventMapBuilder) {
        if (publishMobConfig == null) {
            return;
        }
        Integer friendLabel = publishMobConfig.getFriendLabel();
        if (friendLabel != null) {
            eventMapBuilder.appendParam("friend_label", friendLabel.intValue());
        }
        String tagName = publishMobConfig.getTagName();
        if (tagName != null) {
            eventMapBuilder.appendParam("tag_name", tagName);
        }
        Integer musicRecType = publishMobConfig.getMusicRecType();
        if (musicRecType != null) {
            eventMapBuilder.appendParam("music_rec_type", musicRecType.intValue());
        }
        Integer hitCaptionLimit = publishMobConfig.getHitCaptionLimit();
        if (hitCaptionLimit != null) {
            eventMapBuilder.appendParam("hit_caption_limit", hitCaptionLimit.intValue());
        }
        String addLabel = publishMobConfig.getAddLabel();
        if (addLabel != null) {
            eventMapBuilder.appendParam("add_label", addLabel);
        }
        Integer hasGroupBuy = publishMobConfig.getHasGroupBuy();
        if (hasGroupBuy != null) {
            eventMapBuilder.appendParam("has_group_buy", hasGroupBuy.intValue());
        }
        HashMap<String, String> poiPublishMobParams = publishMobConfig.getPoiPublishMobParams();
        if (poiPublishMobParams != null) {
            eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) poiPublishMobParams);
        }
        String enterMusicUsageConfimation = publishMobConfig.getEnterMusicUsageConfimation();
        if (enterMusicUsageConfimation != null) {
            eventMapBuilder.appendParam("enter_music_usage_confimation", enterMusicUsageConfimation);
        }
        String strIsLongTitle = publishMobConfig.isLongTitle();
        if (strIsLongTitle != null) {
            eventMapBuilder.appendParam("is_long_title", strIsLongTitle);
        }
        String publishMethod = publishMobConfig.getPublishMethod();
        if (publishMethod != null) {
            eventMapBuilder.appendParam("publish_method", publishMethod);
        }
        Integer numIsKeyboardPullUp = publishMobConfig.isKeyboardPullUp();
        if (numIsKeyboardPullUp != null) {
            eventMapBuilder.appendParam("is_keyboard_pull_up", numIsKeyboardPullUp.intValue());
        }
    }

    public static void LIZIZ(EventMapBuilder eventMapBuilder, InterfaceC744940T3x interfaceC744940T3x) {
        String id;
        String str;
        boolean z;
        Object objCreateFailure;
        String str2;
        IVegaCacheManager.VegaAnchorInfo second;
        String str3;
        ShareContext shareContext;
        Anchor anchor = interfaceC744940T3x.getCommerceModel().getAnchor();
        Object obj = null;
        if (anchor != null) {
            id = anchor.getId();
        } else {
            id = null;
        }
        HashMap<String, List<String>> map = C0TXK.LIZ;
        boolean z2 = false;
        if (id != null && CollectionsKt__CollectionsKt.arrayListOf("aw7c4z4ej0o3efzd", "awbojmysanphc8b0", "awtevpmmurz2w6kh").contains(id)) {
            return;
        }
        MainBusinessContext mainBusinessContextMo15if = interfaceC744940T3x.mo15if();
        if (mainBusinessContextMo15if != null && (shareContext = mainBusinessContextMo15if.getShareContext()) != null) {
            str = shareContext.mClientKey;
        } else {
            str = null;
        }
        String strNq = interfaceC744940T3x.Nq();
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (str == null || !CollectionsKt__CollectionsKt.arrayListOf("aw7c4z4ej0o3efzd", "awbojmysanphc8b0", "awtevpmmurz2w6kh").contains(str) || (str2 = str) == null) {
                return;
            }
        } else if (strNq != null && CollectionsKt__CollectionsKt.arrayListOf("lv", "retouch", "dreamina").contains(strNq)) {
            HashMap<String, List<String>> map2 = C0TXK.LIZ;
            String str4 = "";
            if (strNq == null) {
                strNq = "";
            }
            List<String> list = map2.get(strNq);
            if (list != null && (str3 = (String) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null) {
                str4 = str3;
            }
            try {
                String strVj = interfaceC744940T3x.vj();
                if (strVj == null || StringsKt__StringsKt.isBlank(strVj) || (second = C0JYD.LIZIZ.getVegaAnchorCacheInfo(str, strVj).getSecond()) == null || (objCreateFailure = second.getId()) == null) {
                    objCreateFailure = str4;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.mob.pub5", "addImageAnchorDeleteType", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            str2 = (String) obj;
            if (str2 == null) {
                str2 = str4;
            }
        } else {
            return;
        }
        if (!StringsKt__StringsKt.isBlank(str2)) {
            String str5 = interfaceC744940T3x.getEditReportModel().getVegaAnchorTrackInfo().get(str2);
            if (str5 == null || StringsKt__StringsKt.isBlank(str5)) {
                z2 = true;
            }
            String value = "passive";
            if (!z2) {
                try {
                    value = VegaAnchorDeleteReason.valueOf(str5).getValue();
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.mob.pub5", "addImageAnchorDeleteType", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
            }
            eventMapBuilder.appendParam("image_anchor_delete_type", value);
        }
    }

    public static void LJIIIZ(EventMapBuilder eventMapBuilder, InterfaceC744940T3x model) {
        String memoriesScene;
        String aigcPropFrom;
        int i;
        Effect effect;
        AIGCMobData aigcMobData;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(model, "model");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = Intrinsics.areEqual(eventMapBuilder.getValue("is_edit_auto"), ProfileManager.VERSION);
        Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        booleanRef2.element = Intrinsics.areEqual(eventMapBuilder.getValue("is_edit_manual"), ProfileManager.VERSION);
        eventMapBuilder.appendParam("is_shoot_music", LJIIJ(booleanRef, booleanRef2, new ALambdaS849S0100000_18(model, 111)));
        eventMapBuilder.appendParam("is_shoot_live_photo", LJIIJ(booleanRef, booleanRef2, new ALambdaS849S0100000_18(model, 113)));
        eventMapBuilder.appendParam("is_shoot_count_down", LJIIJ(booleanRef, booleanRef2, new ALambdaS849S0100000_18(model, 114)));
        eventMapBuilder.appendParam("is_shoot_beautify", LJIIJ(booleanRef, booleanRef2, new ALambdaS849S0100000_18(model, 115)));
        eventMapBuilder.appendParam("is_shoot_filter", LJIIJ(booleanRef, booleanRef2, new ALambdaS849S0100000_18(model, 116)));
        eventMapBuilder.appendParam("is_shoot_change_speed", LJIIJ(booleanRef, booleanRef2, new ALambdaS849S0100000_18(model, 117)));
        eventMapBuilder.appendParam("is_shoot_prop", LJIIJ(booleanRef, booleanRef2, new ALambdaS849S0100000_18(model, 118)));
        eventMapBuilder.appendParam("is_post_cover_edit", LJIIJ(booleanRef, booleanRef2, new ALambdaS849S0100000_18(model, 119)));
        eventMapBuilder.appendParam("is_post_cover_template", LJIIJ(booleanRef, booleanRef2, new ALambdaS849S0100000_18(model, 120)));
        eventMapBuilder.appendParam("is_post_text_template", LJIIJ(booleanRef, booleanRef2, new ALambdaS849S0100000_18(model, 106)));
        eventMapBuilder.appendParam("is_album_ai_upload", LJIIJ(booleanRef, booleanRef2, new ALambdaS849S0100000_18(model, 107)));
        MemoriesMobModel memoriesMobModel = model.getEditReportModel().getMemoriesMobModel();
        String strLJIIJ = null;
        if (memoriesMobModel != null) {
            memoriesScene = memoriesMobModel.getMemoriesScene();
        } else {
            memoriesScene = null;
        }
        eventMapBuilder.appendParam("is_today_in_past", LJIIJ(booleanRef, booleanRef2, new ALambdaS113S1000000_18(memoriesScene, 3)));
        eventMapBuilder.appendParam("is_past_memory", LJIIJ(booleanRef, booleanRef2, new ALambdaS113S1000000_18(memoriesScene, 4)));
        eventMapBuilder.appendParam("is_creation_anniversary", LJIIJ(booleanRef, booleanRef2, new ALambdaS113S1000000_18(memoriesScene, 5)));
        eventMapBuilder.appendParam("is_text_mode", LJIIJ(booleanRef, booleanRef2, new ALambdaS849S0100000_18(model, 108)));
        eventMapBuilder.appendParam("is_inspiration_tab_prop", LJIIJ(booleanRef, booleanRef2, new ALambdaS849S0100000_18(model, 109)));
        eventMapBuilder.appendParam("is_inspiration_tab_mv", LJIIJ(booleanRef, booleanRef2, new ALambdaS849S0100000_18(model, 110)));
        EditPageSlideEffectMobModel editPageSlideEffectMobModelRl = model.rl();
        if (editPageSlideEffectMobModelRl != null && (aigcMobData = editPageSlideEffectMobModelRl.getAigcMobData()) != null) {
            aigcPropFrom = aigcMobData.getAigcPropFrom();
        } else {
            aigcPropFrom = null;
        }
        EditPageSlideEffectMobModel editPageSlideEffectMobModelRl2 = model.rl();
        if (editPageSlideEffectMobModelRl2 != null && (effect = editPageSlideEffectMobModelRl2.getEffect()) != null) {
            strLJIIJ = C418540GMn.LJIIJ(effect);
        }
        eventMapBuilder.appendParam("is_inspiration_tab_aigc", LJIIJ(booleanRef, booleanRef2, new ALambdaS42S2000000_18(aigcPropFrom, strLJIIJ, 0)));
        eventMapBuilder.appendParam("is_inspiration_tab_aiportrait", LJIIJ(booleanRef, booleanRef2, new ALambdaS42S2000000_18(aigcPropFrom, strLJIIJ, 1)));
        eventMapBuilder.appendParam("is_inspiration_tab_pic_template", LJIIJ(booleanRef, booleanRef2, new ALambdaS849S0100000_18(model, 112)));
        if (!booleanRef.element && !booleanRef2.element) {
            i = 0;
        } else {
            i = 1;
        }
        eventMapBuilder.appendParam("is_tool_used", i);
        eventMapBuilder.appendParam("is_tool_auto_used", booleanRef.element ? 1 : 0);
        eventMapBuilder.appendParam("is_tool_manual_used", booleanRef2.element ? 1 : 0);
    }

    public static void LJFF(EventMapBuilder eventMapBuilder, InterfaceC744940T3x model) {
        boolean z;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(model, "model");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        eventMapBuilder.appendParam("is_edit_music", LJI(booleanRef, booleanRef2, new ALambdaS67S0001000_18(model.Ip(), 2)));
        eventMapBuilder.appendParam(C0SLO.LIZ(model.Vq()));
        int i = 1;
        if (model.Vq().isAdvancedEdit() || Intrinsics.areEqual(model.Vq().isAdvancedEditNew(), Boolean.TRUE)) {
            booleanRef2.element = true;
        }
        C0T4C.LIZ(eventMapBuilder, model);
        eventMapBuilder.appendParam("is_edit_beats", LJI(booleanRef, booleanRef2, new ALambdaS849S0100000_18(model, 100)));
        eventMapBuilder.appendParam("is_edit_trim", LJI(booleanRef, booleanRef2, new ALambdaS848S0100000_17(model, 186)));
        eventMapBuilder.appendParam("is_edit_crop", LJI(booleanRef, booleanRef2, new ALambdaS849S0100000_18(model, 101)));
        eventMapBuilder.appendParam("is_edit_pinch", LJI(booleanRef, booleanRef2, new ALambdaS849S0100000_18(model, 102)));
        eventMapBuilder.appendParam("is_edit_auto_caption", LJI(booleanRef, booleanRef2, new ALambdaS849S0100000_18(model, 103)));
        eventMapBuilder.appendParam("subtitle_template_id", model.Xk());
        eventMapBuilder.appendParam("subtitle_cnt", model.hf());
        eventMapBuilder.appendParam("original_status", model.sn());
        eventMapBuilder.appendParam("music_status", model.Dq());
        eventMapBuilder.appendParam("subtitle_track", model.Yl());
        eventMapBuilder.appendParam("is_edit_edit_text", LJI(booleanRef, booleanRef2, new ALambdaS849S0100000_18(model, 104)));
        eventMapBuilder.appendParam("is_edit_text_reading", LJI(booleanRef, booleanRef2, new ALambdaS849S0100000_18(model, 105)));
        eventMapBuilder.appendParam("is_edit_sticker", LJI(booleanRef, booleanRef2, new ALambdaS113S1000000_18(model.ds(), 2)));
        eventMapBuilder.appendParam("is_edit_prop", LJI(booleanRef, booleanRef2, new ALambdaS849S0100000_18(model, 88)));
        eventMapBuilder.appendParam("is_edit_image_template", LJI(booleanRef, booleanRef2, new ALambdaS849S0100000_18(model, 89)));
        eventMapBuilder.appendParam("is_edit_edit_mv", LJI(booleanRef, booleanRef2, new ALambdaS849S0100000_18(model, 90)));
        eventMapBuilder.appendParam("is_edit_filter", LJI(booleanRef, booleanRef2, new ALambdaS849S0100000_18(model, 91)));
        EditBeautifySegmentInfo editBeautifySegmentInfoXr = model.Xr();
        if (editBeautifySegmentInfoXr != null && editBeautifySegmentInfoXr.isUseEditBeautify()) {
            z = true;
        } else {
            z = false;
        }
        eventMapBuilder.appendParam("is_edit_beauty", LJI(booleanRef, booleanRef2, new ALambdaS62S0010000_18(z, 2)));
        eventMapBuilder.appendParam("is_edit_flash_mob", LJI(booleanRef, booleanRef2, new ALambdaS849S0100000_18(model, 92)));
        eventMapBuilder.appendParam("is_edit_edit_tag", LJI(booleanRef, booleanRef2, new ALambdaS849S0100000_18(model, 93)));
        eventMapBuilder.appendParam("is_edit_video_enhance", LJI(booleanRef, booleanRef2, new ALambdaS849S0100000_18(model, 94)));
        eventMapBuilder.appendParam("is_edit_quality_improve", LJI(booleanRef, booleanRef2, new ALambdaS849S0100000_18(model, 95)));
        eventMapBuilder.appendParam("is_edit_voice_change", LJI(booleanRef, booleanRef2, new ALambdaS849S0100000_18(model, 96)));
        if (OpenNewBrush.LIZ()) {
            eventMapBuilder.appendParam("is_edit_brush", LJI(booleanRef, booleanRef2, new ALambdaS849S0100000_18(model, 97)));
        } else {
            eventMapBuilder.appendParam("is_edit_brush", LJI(booleanRef, booleanRef2, new ALambdaS848S0100000_17(model, 185)));
        }
        eventMapBuilder.appendParam("is_edit_ai_expand", LJI(booleanRef, booleanRef2, new ALambdaS849S0100000_18(model, 98)));
        eventMapBuilder.appendParam("is_edit_text_to_image", LJI(booleanRef, booleanRef2, new ALambdaS849S0100000_18(model, 99)));
        if (!booleanRef2.element || booleanRef.element) {
            i = 0;
        }
        eventMapBuilder.appendParam("is_edit_manual", i);
        eventMapBuilder.appendParam("is_edit_auto", booleanRef.element ? 1 : 0);
        eventMapBuilder.appendParam("sound_effect_cnt", model.ms());
        eventMapBuilder.appendParam("audio_cnt", model.hq());
    }

    public static final int LJI(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Function0<Integer> function0) {
        int iIntValue = function0.invoke().intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                booleanRef.element = true;
                booleanRef2.element = true;
            }
            return iIntValue;
        }
        booleanRef2.element = true;
        return iIntValue;
    }

    public static final int LJIIJ(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Function0<Integer> function0) {
        int iIntValue = function0.invoke().intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                booleanRef.element = true;
            }
            return iIntValue;
        }
        booleanRef2.element = true;
        return iIntValue;
    }

    public static void LJIL(final String str, final AtMethod atMethod, final String str2, final boolean z, final String str3) {
        if (Intrinsics.areEqual(C2268221DjV.LIZ().getAccountService().getCurrentUserID(), str)) {
            return;
        }
        CreativeMonitorExperiment.LJII("video_at_when_publish", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.mob.PublishMob$mobAtFriends$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("to_user_id", str);
                creativeMobEvent.appendParam("at_method", atMethod.getMethod());
                creativeMobEvent.appendParam("relation_tag", str2);
                if (z) {
                    creativeMobEvent.appendParam("is_duet", 1);
                }
                String str4 = str3;
                if (str4 != null) {
                    creativeMobEvent.appendParam("shoot_way", str4);
                }
                return Unit.INSTANCE;
            }
        });
    }
}

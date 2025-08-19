package com.ss.android.ugc.aweme.ml.video.channel.service.monitor;

import X.C1259950imc;
import X.C14PD;
import X.C1687080ttX;
import X.C1B6H;
import X.C1DEO;
import X.C1DEZ;
import X.C202455143m;
import X.C21331418Td;
import X.C2202971B3s;
import X.C466420IAr;
import X.C945490abQ;
import X.C997103oM;
import X.InterfaceC942300aWH;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelNewArchExp;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting;
import com.ss.android.ugc.aweme.ml.video.channel.mob.business.FirstScreenCoverDisplayManager;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.BaseCacheRepository;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.CacheRepository;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.PreloadRepository;
import com.ss.android.ugc.aweme.ml.video.channel.repository.cache.MLVideoChannelCacheManager;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class PageMonitor {
    public static long LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static long LJ;
    public static long LJFF;
    public static long LJI;
    public static long LJII;
    public static long LJIIIIZZ;
    public static long LJIIIZ;
    public static long LJIIJ;
    public static long LJIIJJI;
    public static long LJIIL;
    public static long LJIILIIL;
    public static long LJIILJJIL;
    public static long LJIILL;
    public static long LJIILLIIL;
    public static long LJIIZILJ;
    public static long LJIJ;
    public static long LJIJI;
    public static long LJIJJ;
    public static boolean LJJI;
    public static boolean LJJIFFI;
    public static boolean LJJII;
    public static int LJJIII;
    public static boolean LJJIIJ;
    public static long LJJIJL;
    public static long LJJIJLIJ;
    public static long LJJIL;
    public static long LJJIZ;
    public static long LJJJ;
    public static long LJJJI;
    public static long LJJJIL;
    public static long LJJJJ;
    public static long LJJJJI;
    public static boolean LJJJJZI;
    public static boolean LJJJLIIL;
    public static boolean LJJJLL;
    public static boolean LJJL;
    public static boolean LJJLI;
    public static long LJJLIIIIJ;
    public static long LJJLIIIJ;
    public static long LJJLIIIJILLIZJL;
    public static long LJJLIIIJJI;
    public static long LJJLIIIJJIZ;
    public static long LJJLIIIJL;
    public static int LJJLIIIJLLLLLLLZ;
    public static int LJJLIIJ;
    public static boolean LJJLIL;
    public static boolean LJJLJ;
    public static volatile boolean LJJZ;
    public static volatile boolean LJJZZI;
    public static boolean LJLIIIL;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(443));
    public static int LJIJJLI = -1;
    public static int LJIL = -1;
    public static int LJJ = -1;
    public static String LJJIIJZLJL = "";
    public static int LJJIIZ = -1;
    public static int LJJIIZI = -1;
    public static int LJJIJ = -1;
    public static int LJJIJIIJI = -1;
    public static int LJJIJIIJIL = -1;
    public static int LJJIJIL = -1;
    public static long LJJJJIZL = -1;
    public static long LJJJJJ = -1;
    public static long LJJJJJL = -1;
    public static long LJJJJL = -1;
    public static long LJJJJLI = -1;
    public static long LJJJJLL = -1;
    public static long LJJJJZ = -1;
    public static int LJJJLZIJ = -1;
    public static int LJJJZ = -1;
    public static long LJJLIIIJLJLI = -1;
    public static int LJJLJLI = -1;
    public static int LJJLL = -1;
    public static final Lazy LJJZZIII = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(487));
    public static final Lazy LJL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(442));
    public static long LJLI = -1;
    public static int LJLIIL = -1;
    public static int LJLIL = -1;
    public static long LJLILLLLZI = -1;
    public static long LJLJI = -1;
    public static long LJLJJI = -1;
    public static long LJLJJL = -1;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes15.dex */
    public static final class ShowEventType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ShowEventType[] $VALUES;
        public static final ShowEventType NEW_ARCH_PLAY;
        public static final ShowEventType NEW_ARCH_SHOW;
        public static final ShowEventType OLD_ARCH_PLAY;
        public static final ShowEventType OLD_ARCH_SHOW;
        public final int value;

        public static EnumEntries<ShowEventType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static ShowEventType[] values() {
            return (ShowEventType[]) $VALUES.clone();
        }

        static {
            ShowEventType showEventType = new ShowEventType("OLD_ARCH_SHOW", 0, 0);
            OLD_ARCH_SHOW = showEventType;
            ShowEventType showEventType2 = new ShowEventType("OLD_ARCH_PLAY", 1, 1);
            OLD_ARCH_PLAY = showEventType2;
            ShowEventType showEventType3 = new ShowEventType("NEW_ARCH_SHOW", 2, 2);
            NEW_ARCH_SHOW = showEventType3;
            ShowEventType showEventType4 = new ShowEventType("NEW_ARCH_PLAY", 3, 3);
            NEW_ARCH_PLAY = showEventType4;
            ShowEventType[] showEventTypeArr = {showEventType, showEventType2, showEventType3, showEventType4};
            $VALUES = showEventTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(showEventTypeArr);
        }

        public static ShowEventType valueOf(String str) {
            return (ShowEventType) Enum.valueOf(ShowEventType.class, str);
        }

        public ShowEventType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public static boolean LJ() {
        return ((Boolean) LJJZZIII.getValue()).booleanValue();
    }

    public static void LJI() {
        boolean z = true;
        LJJII = true;
        LJJIIZ = 0;
        if (FirstScreenCoverDisplayManager.LIZIZ()) {
            FirstScreenCoverDisplayManager.LJ = new C1B6H(z);
            if (!FirstScreenCoverDisplayManager.LIZLLL && FirstScreenCoverDisplayManager.LIZIZ()) {
                FirstScreenCoverDisplayManager.LIZLLL = true;
                FirstScreenCoverDisplayManager.LIZJ.post(C14PD.a);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [T, kotlin.Unit] */
    public static void LIZJ() {
        int i;
        C997103oM.LIZ.getClass();
        if (C1259950imc.LJIIJJI()) {
            i = 1;
        } else {
            i = ((Keva) LIZ.getValue()).getInt("count", 0);
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (i <= 10) {
            ((Keva) LIZ.getValue()).storeInt("count", i + 1);
        }
    }

    public static void LJII(C2Model c2Model) {
        int i;
        if (c2Model instanceof MLChannelPlayableCardModel) {
            i = 1;
        } else if (!(c2Model instanceof C1687080ttX) && !(c2Model instanceof C945490abQ)) {
            i = 2;
        } else {
            i = 3;
        }
        LJIJJLI = i;
    }

    public static void LIZ(List list) {
        ChanFeedVideoStruct chanFeedVideoStruct;
        String str;
        String str2;
        ChanFeedVideoStruct chanFeedVideoStruct2;
        if (LJI == 0) {
            LJI = System.currentTimeMillis();
        }
        if (list == null || !MLChannelNewArchExp.LIZ()) {
            return;
        }
        String str3 = "";
        if (LJII == 0) {
            Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull(list);
            if (aweme == null || (chanFeedVideoStruct2 = aweme.chanFeedVideo) == null || (str2 = chanFeedVideoStruct2.source) == null) {
                str2 = "";
            }
            if (str2.length() > 0 && Intrinsics.areEqual(str2, "client_cache")) {
                LJII = System.currentTimeMillis();
            }
        }
        if (LJIIIIZZ == 0) {
            Aweme aweme2 = (Aweme) CollectionsKt___CollectionsKt.firstOrNull(list);
            if (aweme2 != null && (chanFeedVideoStruct = aweme2.chanFeedVideo) != null && (str = chanFeedVideoStruct.source) != null) {
                str3 = str;
            }
            if (str3.length() > 0 && !Intrinsics.areEqual(str3, "client_cache")) {
                LJIIIIZZ = System.currentTimeMillis();
            }
        }
    }

    public static void LJIIIZ(boolean z) {
        String strLJFF;
        if (!z) {
            return;
        }
        LJJLI = true;
        if (LJJL) {
            return;
        }
        int i = LJJJZ;
        int tabEnterMethod = -1;
        if (i != 3 && i != 4) {
            LJJJJLL = System.currentTimeMillis();
            C1DEZ c1dezLIZJ = C1DEO.LIZIZ.LIZJ();
            if (c1dezLIZJ != null) {
                strLJFF = c1dezLIZJ.LJFF();
            } else {
                strLJFF = null;
            }
            if (Intrinsics.areEqual(strLJFF, "homepage_mediumvideo")) {
                tabEnterMethod = 3;
            } else {
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null) {
                    tabEnterMethod = topTabAbility.getTabEnterMethod();
                }
            }
            LJJJLZIJ = tabEnterMethod;
            MLVideoChannelCacheManager.LIZ.getClass();
            long j = MLVideoChannelCacheManager.LIZIZ().getLong("last_page_leave_key", -1L);
            if (j != -1) {
                LJJJJZ = LJJJJLL - j;
                return;
            }
            return;
        }
        LJJJZ = -1;
    }

    public static void LIZIZ(C2Model c2Model) {
        String str;
        boolean z;
        InterfaceC942300aWH interfaceC942300aWH;
        Aweme aweme;
        ChanFeedVideoStruct chanFeedVideoStruct;
        LJJJJZI = true;
        if (LJJII) {
            if (LJ()) {
                if (!(c2Model instanceof InterfaceC942300aWH) || (interfaceC942300aWH = (InterfaceC942300aWH) c2Model) == null || (aweme = interfaceC942300aWH.getAweme()) == null || (chanFeedVideoStruct = aweme.chanFeedVideo) == null || (str = chanFeedVideoStruct.source) == null) {
                    str = "";
                }
                if (str.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && Intrinsics.areEqual(str, "client_cache")) {
                    if (LJIILL != 0) {
                        return;
                    }
                    LJIILL = System.currentTimeMillis();
                    LIZJ();
                    return;
                }
                if (str.length() > 0 && !Intrinsics.areEqual(str, "client_cache")) {
                    if (LJIILL == 0) {
                        LJIILL = System.currentTimeMillis();
                        LIZJ();
                    }
                    if (LJIJJ != 0) {
                        return;
                    }
                    LJIJJ = System.currentTimeMillis();
                    LJII(c2Model);
                    LIZLLL(ShowEventType.OLD_ARCH_SHOW);
                    return;
                }
                return;
            }
            if (LJIILL != 0) {
                return;
            }
            LJIILL = System.currentTimeMillis();
            LIZJ();
            LJII(c2Model);
            LIZLLL(ShowEventType.OLD_ARCH_SHOW);
            return;
        }
        if (LJIILL != 0) {
            return;
        }
        LJIILL = System.currentTimeMillis();
        LIZJ();
        LJII(c2Model);
        LIZLLL(ShowEventType.OLD_ARCH_SHOW);
    }

    public static void LIZLLL(ShowEventType showEventType) {
        if (LJJIFFI) {
            return;
        }
        if (!LJJIIJ && !LJJII) {
            LJFF(1);
        }
        if (showEventType != ShowEventType.OLD_ARCH_SHOW && showEventType != ShowEventType.OLD_ARCH_PLAY) {
            if ((showEventType == ShowEventType.NEW_ARCH_SHOW || showEventType == ShowEventType.NEW_ARCH_PLAY) && LIZIZ != 0 && LIZLLL != 0 && LJ != 0 && LJFF != 0) {
                if (LJJII) {
                    if (LJ()) {
                        if (LJIJ != 0) {
                            if (LJJ == 1 && LJIILJJIL == 0) {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        if (LJIILLIIL == 0) {
                            return;
                        }
                        if (LJIL == 1 && LJIILIIL == 0) {
                            return;
                        }
                    }
                } else {
                    if (LJIJ == 0) {
                        return;
                    }
                    if (LJJ == 1 && LJIILJJIL == 0) {
                        return;
                    }
                }
                LJFF(0);
                return;
            }
            return;
        }
        if (LIZIZ == 0 || LIZLLL == 0 || LJ == 0 || LJFF == 0 || LJI == 0 || LJIILL == 0) {
            return;
        }
        if (LJJII && LJ() && LJIJJ == 0) {
            return;
        }
        if (LJIJJLI == 1 && LJIIL == 0) {
            return;
        }
        LJFF(0);
    }

    public static void LJIIJJI(boolean z) {
        int i;
        int tabEnterMethod;
        if (LJJLI && !LJJL && (i = LJJJZ) != 3 && i != 4) {
            MLVideoChannelCacheManager.LIZ.getClass();
            MLVideoChannelCacheManager.LIZIZ().storeLong("last_page_leave_key", System.currentTimeMillis());
            if (LJJJJLL != -1) {
                if (z) {
                    tabEnterMethod = 5;
                } else {
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    if (topTabAbility != null) {
                        tabEnterMethod = topTabAbility.getTabEnterMethod();
                    } else {
                        tabEnterMethod = -1;
                    }
                }
                float fCurrentTimeMillis = System.currentTimeMillis() - LJJJJLL;
                int i2 = LJJJLZIJ;
                float f = LJJJJZ;
                boolean z2 = LJJII;
                boolean z3 = LJJJJZI;
                boolean z4 = LJJJLIIL;
                boolean z5 = LJJJLL;
                float f2 = LJIILL - LIZIZ;
                float f3 = LJIIL - LJI;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("stay_duration", Float.valueOf(fCurrentTimeMillis));
                eventMapBuilderNewBuilder.appendParam("first_enter_type", i2);
                eventMapBuilderNewBuilder.appendParam("first_leave_type", tabEnterMethod);
                eventMapBuilderNewBuilder.appendParam("return_channel_duration", Float.valueOf(f));
                eventMapBuilderNewBuilder.appendParam("has_cache", z2 ? 1 : 0);
                eventMapBuilderNewBuilder.appendParam("has_show_content", z3 ? 1 : 0);
                eventMapBuilderNewBuilder.appendParam("has_request_finished", z4 ? 1 : 0);
                eventMapBuilderNewBuilder.appendParam("has_played", z5 ? 1 : 0);
                eventMapBuilderNewBuilder.appendParam("land_to_show_duration", Float.valueOf(f2));
                eventMapBuilderNewBuilder.appendParam("land_to_play_duration", Float.valueOf(f3));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("mediumvideo_user_behavior", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.framework.ChannelPerfEventKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.framework.ChannelPerfEventKt", "sendPageUserBehaviorEvent", "(FIIFIIIIFF)V", ProfileManager.VERSION);
                LJJJLZIJ = -1;
                LJJJZ = -1;
                LJJJJLL = -1L;
                LJJL = true;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v149, types: [T, kotlin.Unit] */
    public static void LJFF(int i) {
        long j;
        int i2;
        int i3;
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        long jLongValue4;
        long jLongValue5;
        long jLongValue6;
        long jLongValue7;
        long jLongValue8;
        int i4;
        int i5;
        if (LJJIFFI) {
            return;
        }
        IAwemeJingxuanService.LIZ.getClass();
        Map<String, Long> mapLJ = C2202971B3s.LIZ().LJ();
        Object obj = PreloadRepository.LIZ;
        obj.getClass();
        PreloadRepository preloadRepository = PreloadRepository.LIZ;
        C1259950imc c1259950imc = C997103oM.LIZ;
        long j2 = c1259950imc.LJJIFFI;
        long j3 = LJIIL;
        long j4 = LIZIZ;
        long j5 = j3 - j4;
        long j6 = LJFF - LJ;
        if (LJJIIJ) {
            j = 0;
        } else {
            j = 1;
        }
        long j7 = LJIILL;
        long j8 = j7 - LIZLLL;
        long j9 = LJI;
        long j10 = j3 - j9;
        long j11 = LJII;
        long j12 = j11 - j4;
        long j13 = LJIIIIZZ;
        long j14 = j13 - j4;
        long j15 = LJIIJ;
        long j16 = j15 - j4;
        long j17 = LJIIJJI;
        long j18 = j17 - j4;
        long j19 = LJIILIIL;
        long j20 = j19 - j15;
        long j21 = LJIILJJIL;
        long j22 = j21 - j17;
        long j23 = j7 - j9;
        long j24 = LJIILLIIL;
        long j25 = j24 - j11;
        long j26 = LJIJ;
        long j27 = j26 - j13;
        long j28 = j7 - j4;
        long j29 = j24 - j4;
        long j30 = j26 - j4;
        long j31 = j19 - j4;
        long j32 = j21 - j4;
        long j33 = LJJIL - j4;
        long j34 = LJJJ - j4;
        int i6 = LJJIII;
        String provider = LJJIIJZLJL;
        boolean z = LJJII;
        boolean z2 = c1259950imc.LJJIIJ.get();
        if (LJJII) {
            if (LJ()) {
                i2 = 0;
            } else {
                i2 = 1;
            }
        } else {
            i2 = -1;
        }
        int i7 = LJJIIZ;
        int i8 = LJJIIZI;
        int i9 = LJJIJIIJI;
        int i10 = LJJIJIIJIL;
        int i11 = LJJIJIL;
        long j35 = LJJIJL;
        long j36 = LJJIZ;
        long j37 = LJJJI;
        long j38 = LJJJIL - j2;
        long j39 = LJIIZILJ - j2;
        long j40 = LJJJJ;
        long j41 = j40 - j2;
        long j42 = LJIJI - j2;
        long j43 = LJJJJI - j40;
        long j44 = 0 - j2;
        long j45 = LIZJ - j2;
        long j46 = LJJJJIZL;
        long j47 = LJJJJJ;
        long j48 = LJJJJJL;
        long j49 = LJJJJL;
        long j50 = LJJJJLI;
        long j51 = LJLILLLLZI;
        long j52 = LJLJI;
        long j53 = LJLJJI;
        long j54 = LJLJJL;
        int i12 = LJIJJLI;
        int i13 = LJIL;
        int i14 = LJJ;
        long j55 = LJJIJLIJ;
        int i15 = LJJJLZIJ;
        boolean z3 = LJJLJ;
        int i16 = LJJLJLI;
        if (MLChannelNewArchExp.LIZ()) {
            Lazy lazy = CacheRepository.LIZ;
            CacheRepository.LIZ().getClass();
            i3 = BaseCacheRepository.LJ().getInt("last_cache_repeated", -1);
            if (i3 != -1) {
                BaseCacheRepository.LJ().storeInt("last_cache_repeated", -1);
            }
        } else {
            MLVideoChannelCacheManager.LIZ.getClass();
            i3 = MLVideoChannelCacheManager.LIZIZ().getInt("last_cache_repeated", -1);
            if (i3 != -1) {
                MLVideoChannelCacheManager.LIZIZ().storeInt("last_cache_repeated", -1);
            }
        }
        if (!MLChannelNewArchExp.LIZ()) {
            obj = MLVideoChannelCacheManager.LIZ;
        }
        obj.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show_no_did_datas_net_case: ");
        sb.append(-1);
        sb.append(", noDidPreloadDataInScreen:");
        sb.append(LJJZZI);
        sb.append(", firstFeedDataUsed: ");
        sb.append(LJJZ);
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        long j56 = LJJLIIIJ - LJJLIIIIJ;
        long j57 = LJJLIIIJJI - LJJLIIIJILLIZJL;
        PreloadRepository preloadRepository2 = PreloadRepository.LIZ;
        long j58 = LJJLIIIJL - LJJLIIIJJIZ;
        Long l = mapLJ.get("new_user_ui_init");
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = -1;
        }
        Long l2 = mapLJ.get("new_user_privacy_dialog");
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        } else {
            jLongValue2 = -1;
        }
        Long l3 = mapLJ.get("new_user_privacy_accept");
        if (l3 != null) {
            jLongValue3 = l3.longValue();
        } else {
            jLongValue3 = -1;
        }
        Long l4 = mapLJ.get("new_user_privacy_retain");
        if (l4 != null) {
            jLongValue4 = l4.longValue();
        } else {
            jLongValue4 = -1;
        }
        Long l5 = mapLJ.get("new_user_privacy_basic_mode");
        if (l5 != null) {
            jLongValue5 = l5.longValue();
        } else {
            jLongValue5 = -1;
        }
        Long l6 = mapLJ.get("new_user_logsdk_init");
        if (l6 != null) {
            jLongValue6 = l6.longValue();
        } else {
            jLongValue6 = -1;
        }
        long j59 = C466420IAr.LIZ().LIZ.LIZIZ - c1259950imc.LJIIIIZZ;
        Long l7 = mapLJ.get("new_user_device_register_finish");
        if (l7 != null) {
            jLongValue7 = l7.longValue();
        } else {
            jLongValue7 = -1;
        }
        Long l8 = mapLJ.get("new_user_activate_finish");
        if (l8 != null) {
            jLongValue8 = l8.longValue();
        } else {
            jLongValue8 = -1;
        }
        long j60 = LJLI;
        long j61 = LJIJ - c1259950imc.LJIIIIZZ;
        int i17 = LJLIL;
        int i18 = LJLIIL;
        boolean z4 = LJLIIIL;
        Intrinsics.checkNotNullParameter(provider, "provider");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("load_time", j5);
        eventMapBuilderNewBuilder.appendParam("net_duration", j6);
        eventMapBuilderNewBuilder.appendParam("request_response_is_valid", j);
        eventMapBuilderNewBuilder.appendParam("render_begin_for_cache", j12);
        eventMapBuilderNewBuilder.appendParam("render_begin_for_sort", j14);
        eventMapBuilderNewBuilder.appendParam("play_begin_for_cache", j16);
        eventMapBuilderNewBuilder.appendParam("play_begin_for_sort", j18);
        eventMapBuilderNewBuilder.appendParam("cache_load_begin", j33);
        eventMapBuilderNewBuilder.appendParam("net_begin", j34);
        eventMapBuilderNewBuilder.appendParam("render_duration", j23);
        eventMapBuilderNewBuilder.appendParam("render_duration_for_cache", j25);
        eventMapBuilderNewBuilder.appendParam("render_duration_for_sort", j27);
        eventMapBuilderNewBuilder.appendParam("ui_duration", j8);
        eventMapBuilderNewBuilder.appendParam("play_duration", j10);
        eventMapBuilderNewBuilder.appendParam("feed_count", i6);
        eventMapBuilderNewBuilder.appendParam("provider", provider);
        eventMapBuilderNewBuilder.appendParam("is_feed_cache", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("load_result", i);
        eventMapBuilderNewBuilder.appendParam("is_show_splash", Boolean.valueOf(z2));
        if (PageLayoutSetting.LIZ()) {
            i4 = 1;
        } else {
            i4 = 2;
        }
        eventMapBuilderNewBuilder.appendParam("column", i4);
        eventMapBuilderNewBuilder.appendParam("landing_to_card_show_duration", j28);
        eventMapBuilderNewBuilder.appendParam("landing_to_card_show_duration_for_cache", j29);
        eventMapBuilderNewBuilder.appendParam("landing_to_card_show_duration_for_sort", j30);
        eventMapBuilderNewBuilder.appendParam("play_duration_for_cache", j20);
        eventMapBuilderNewBuilder.appendParam("play_duration_for_sort", j22);
        eventMapBuilderNewBuilder.appendParam("landing_to_play_duration_for_cache", j31);
        eventMapBuilderNewBuilder.appendParam("landing_to_play_duration_for_sort", j32);
        eventMapBuilderNewBuilder.appendParam("cache_strategy", i2);
        eventMapBuilderNewBuilder.appendParam("cache_source", i7);
        eventMapBuilderNewBuilder.appendParam("cache_error_code", i8);
        eventMapBuilderNewBuilder.appendParam("cache_used_gap", i9);
        eventMapBuilderNewBuilder.appendParam("cache_expiration", i10);
        eventMapBuilderNewBuilder.appendParam("cache_count", i11);
        eventMapBuilderNewBuilder.appendParam("read_duration", j35);
        eventMapBuilderNewBuilder.appendParam("wait_cache_duration", j36);
        eventMapBuilderNewBuilder.appendParam("wait_net_duration", j37);
        eventMapBuilderNewBuilder.appendParam("launch_to_cache_load_start_duration", j38);
        eventMapBuilderNewBuilder.appendParam("launch_to_cache_data_render_duration", j39);
        eventMapBuilderNewBuilder.appendParam("launch_to_request_duration", j41);
        eventMapBuilderNewBuilder.appendParam("launch_to_request_data_render_duration", j42);
        eventMapBuilderNewBuilder.appendParam("request_to_response_duration", j43);
        eventMapBuilderNewBuilder.appendParam("launch_req_task_duration", j44);
        eventMapBuilderNewBuilder.appendParam("launch_req_appLog_duration", j44);
        eventMapBuilderNewBuilder.appendParam("launch_req_did_duration", j44);
        eventMapBuilderNewBuilder.appendParam("write_duration", j55);
        eventMapBuilderNewBuilder.appendParam("enter_type", i15);
        eventMapBuilderNewBuilder.appendParam("page_visible", z3 ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("outflow_cache_last_write_time", i16);
        eventMapBuilderNewBuilder.appendParam("cache_repeated", i3);
        eventMapBuilderNewBuilder.appendParam("last_cache_success_time", -1);
        eventMapBuilderNewBuilder.appendParam("show_no_did_datas_net_case", -1);
        eventMapBuilderNewBuilder.appendParam("timing_to_app_start", j45);
        eventMapBuilderNewBuilder.appendParam("net_to_request_start_uptime", j46);
        eventMapBuilderNewBuilder.appendParam("net_response_chain_uptime", j47);
        eventMapBuilderNewBuilder.appendParam("net_to_request_end_uptime", j48);
        eventMapBuilderNewBuilder.appendParam("net_execute_call_start_uptime", j49);
        eventMapBuilderNewBuilder.appendParam("net_execute_call_end_uptime", j50);
        eventMapBuilderNewBuilder.appendParam("first_card_array_readtime", j51);
        eventMapBuilderNewBuilder.appendParam("first_card_url_readtime", j52);
        eventMapBuilderNewBuilder.appendParam("first_card_data_readtime", j53);
        eventMapBuilderNewBuilder.appendParam("first_request_params_duration", j54);
        eventMapBuilderNewBuilder.appendParam("first_card_type", i12);
        eventMapBuilderNewBuilder.appendParam("first_card_type_for_cache", i13);
        eventMapBuilderNewBuilder.appendParam("first_card_type_for_sort", i14);
        eventMapBuilderNewBuilder.appendParam("first_playable_card", -1);
        eventMapBuilderNewBuilder.appendParam("banner_cost_ms", j56);
        eventMapBuilderNewBuilder.appendParam("cache_wait_banner_ms", j57);
        eventMapBuilderNewBuilder.appendParam("is_new_user", 0);
        eventMapBuilderNewBuilder.appendParam("gap_between_cache_and_first_data", j58);
        eventMapBuilderNewBuilder.appendParam("new_user_ui_init", jLongValue);
        eventMapBuilderNewBuilder.appendParam("new_user_privacy_dialog", jLongValue2);
        eventMapBuilderNewBuilder.appendParam("new_user_privacy_accept", jLongValue3);
        eventMapBuilderNewBuilder.appendParam("new_user_privacy_retain", jLongValue4);
        eventMapBuilderNewBuilder.appendParam("new_user_privacy_basic_mode", jLongValue5);
        eventMapBuilderNewBuilder.appendParam("new_user_logsdk_init", jLongValue6);
        eventMapBuilderNewBuilder.appendParam("new_user_request_device_register", j59);
        eventMapBuilderNewBuilder.appendParam("new_user_device_register_finish", jLongValue7);
        eventMapBuilderNewBuilder.appendParam("new_user_activate_finish", jLongValue8);
        eventMapBuilderNewBuilder.appendParam("new_user_send_first_request", j60);
        eventMapBuilderNewBuilder.appendParam("new_user_render_duration", j61);
        eventMapBuilderNewBuilder.appendParam("new_user_accept_till_render", -1L);
        int i19 = 0;
        eventMapBuilderNewBuilder.appendParam("launch_type", 0);
        eventMapBuilderNewBuilder.appendParam("first_refresh_preload_used_type", i17);
        eventMapBuilderNewBuilder.appendParam("first_refresh_preload_type", i18);
        eventMapBuilderNewBuilder.appendParam("first_refresh_preload", Boolean.valueOf(z4));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_mediumvideo_perf_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.framework.ChannelPerfEventKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.framework.ChannelPerfEventKt", "sendPagePerfEvent", "(JJJJJJJJJJJJJJJJJJJJJILjava/lang/String;ZIZIIIIIIJJJJJJJJJJJJIIIIIIJJJJJJJJJJIIIIJJIJJJJJJJJJJJJJJJIIIZ)V", ProfileManager.VERSION);
        C202455143m c202455143m = C202455143m.LIZIZ;
        long j62 = LIZIZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, "homepage_pad_medium_video");
        if (LJJII) {
            i5 = 256;
        } else {
            i5 = LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP;
        }
        jSONObject.put("mode", i5 | 269484032);
        if (!LJJII) {
            jSONObject.put("data_load_cost", LJFF - LJ);
        } else {
            jSONObject.put("cache_data_load_cost", LJJIJL);
        }
        jSONObject.put("first_render_cost", LJIIL - LIZIZ);
        jSONObject.put("data_show_cost", LJIILL - LJI);
        if (LJJIIJ || LJJIIZI <= 0) {
            i19 = 1;
        }
        jSONObject.put("data_count", i19);
        c202455143m.LIZ(j62, jSONObject);
        LJJIFFI = true;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public static void LJIIIIZZ(SsResponse response, String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(response, "response");
        C21331418Td.LIZIZ(title);
        RetrofitMetrics retrofitMetrics = response.getRetrofitMetrics();
        if (retrofitMetrics != null) {
            long j = retrofitMetrics.executeCallStartTime;
            if (j != 0) {
                long j2 = retrofitMetrics.executeCallEndTime;
                if (j2 != 0) {
                    long j3 = C997103oM.LIZ.LJJIFFI;
                    LJJJJIZL = retrofitMetrics.toRequestStartTime - j3;
                    LJJJJJ = retrofitMetrics.responseChainTime - j3;
                    LJJJJJL = retrofitMetrics.toRequestEndTime - j3;
                    LJJJJL = j - j3;
                    LJJJJLI = j2 - j3;
                }
            }
        }
    }

    public static void LJIIJ(Aweme aweme, ShowEventType showEventType) {
        String str;
        boolean z;
        ChanFeedVideoStruct chanFeedVideoStruct;
        if (LJJII) {
            if (LJ()) {
                if (aweme == null || (chanFeedVideoStruct = aweme.chanFeedVideo) == null || (str = chanFeedVideoStruct.source) == null) {
                    str = "";
                }
                if (str.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && Intrinsics.areEqual(str, "client_cache")) {
                    LJIILIIL = System.currentTimeMillis();
                    return;
                }
                if (str.length() <= 0 || Intrinsics.areEqual(str, "client_cache") || LJIIL != 0) {
                    return;
                }
                LJJJLL = true;
                long jCurrentTimeMillis = System.currentTimeMillis();
                LJIIL = jCurrentTimeMillis;
                LJIILJJIL = jCurrentTimeMillis;
                LIZLLL(showEventType);
                return;
            }
            if (LJIIL != 0) {
                return;
            }
            LJJJLL = true;
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            LJIIL = jCurrentTimeMillis2;
            LJIILIIL = jCurrentTimeMillis2;
            LIZLLL(showEventType);
            return;
        }
        if (LJIIL != 0) {
            return;
        }
        LJJJLL = true;
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        LJIIL = jCurrentTimeMillis3;
        LJIILJJIL = jCurrentTimeMillis3;
        LIZLLL(showEventType);
    }
}

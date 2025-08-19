package com.ss.android.ugc.aweme.pad_impl.channel.long_video;

import X.C0IIG;
import X.C1021100cZN;
import X.C109X;
import X.C10AX;
import X.C10JT;
import X.C1268960j19;
import X.C14IH;
import X.C192432109z;
import X.C19244610An;
import X.C19244910Aq;
import X.C19248710Cc;
import X.C19248810Cd;
import X.C19249110Cg;
import X.C1B7H;
import X.InterfaceC1700550uFG;
import X.InterfaceC2202871B3i;
import X.InterfaceC2289991EdW;
import android.content.Context;
import android.graphics.Point;
import android.util.TypedValue;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.utils.DCPadHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService;
import com.ss.android.ugc.aweme.ml.video.channel.api.MLVideoChannelType;
import com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.pad_impl.business.common.custom_view.recycle.NewSpannedGridLayoutManager;
import com.ss.android.ugc.aweme.pad_impl.business.common.custom_view.recycle.SpannedGridLayoutManager;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.section.GridNormalSection;
import com.ss.android.ugc.aweme.pad_impl.channel.common.config.PadChannelCardDataType;
import com.ss.android.ugc.aweme.pad_impl.channel.long_video.experiment.PadLongVideoTabExperiment;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public final class PadLongVideoTabServiceImpl implements IPadLongVideoTabService {
    public static volatile PadLongVideoTabServiceImpl LIZLLL;
    public final HashMap<String, Integer> LIZ = new HashMap<>();
    public int LIZIZ = 7;
    public final HashMap<String, Integer> LIZJ = new HashMap<>();

    public static PadLongVideoTabServiceImpl LJJI() {
        if (LIZLLL == null) {
            synchronized (PadLongVideoTabServiceImpl.class) {
                if (LIZLLL == null) {
                    LIZLLL = new PadLongVideoTabServiceImpl();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final void LJIIJJI() {
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final int LJIJJ() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final boolean LJ() {
        return C10AX.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final List<Aweme> LJIIZILJ() {
        Boolean bool = C10AX.LIZ;
        return C10AX.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final boolean LJII() {
        if (PadLongVideoTabExperiment.LIZ() && C0IIG.LIZ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final String LJIILLIIL() {
        if (PadLongVideoTabExperiment.LIZ()) {
            return "homepage_mediumvideo_feed";
        }
        return "homepage_mediumvideo";
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final boolean LJIIIZ() {
        if (((Boolean) PadLongVideoTabExperiment.LIZLLL.getValue()).booleanValue() && C0IIG.LIZ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final boolean LJIJI() {
        if (((Boolean) PadLongVideoTabExperiment.LIZJ.getValue()).booleanValue() && C0IIG.LIZ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final String LJJ() {
        String tabID = LJIILLIIL();
        Intrinsics.checkNotNullParameter(tabID, "tabID");
        String str = C1021100cZN.LIZ.get(tabID);
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final void LJIILJJIL(int i) {
        this.LIZIZ = i;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final void LJIJJLI(C14IH dataHelper) {
        Intrinsics.checkNotNullParameter(dataHelper, "dataHelper");
        C10JT.LIZ = dataHelper;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final boolean LJIIJ(Context context) {
        if (context == null) {
            return false;
        }
        return C10JT.LIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final void LJIILL(int i) {
        if (!PadLongVideoTabExperiment.LIZ) {
            PadLongVideoTabExperiment.LIZIZ = i;
            PadLongVideoTabExperiment.LIZ = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final int LJFF(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Integer num = this.LIZ.get(type);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.10JS] */
    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final RecyclerView.LayoutManager LJIJ(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C10JT.LIZ(context)) {
            return new NewSpannedGridLayoutManager(context, new InterfaceC2289991EdW(context) { // from class: X.10JS
                public final Context LIZ;

                @Override // X.InterfaceC2289991EdW
                public final int LJFF() {
                    Lazy lazy = DCPadHelper.LIZ;
                    return DCPadHelper.LIZ(this.LIZ);
                }

                @Override // X.InterfaceC2289991EdW
                public final int LIZIZ() {
                    return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }

                @Override // X.InterfaceC2289991EdW
                public final int LIZJ() {
                    return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }

                @Override // X.InterfaceC2289991EdW
                public final int LJ() {
                    Lazy lazy = DCPadHelper.LIZ;
                    int iLIZ = DCPadHelper.LIZ(this.LIZ);
                    DuxWindowAdaptManager.INSTANCE.getClass();
                    return MathKt__MathJVMKt.roundToInt((((DuxWindowAdaptManager.LJI(null).LIZJ - ((iLIZ + 1) * MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))) / iLIZ) * 3.0f) / 4) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + UnitUtils.sp2px(40.0d);
                }

                {
                    Intrinsics.checkNotNullParameter(context, "context");
                    this.LIZ = context;
                }

                @Override // X.InterfaceC2289991EdW
                public final int LIZ(int i) {
                    C10JU c10ju;
                    if (IPadUIService.LIZ.getInstance().LJ().LIZJ() != 1 || i != 0 || (c10ju = C10JT.LIZ) == null || !c10ju.LIZ(i)) {
                        return 1;
                    }
                    return 2;
                }

                @Override // X.InterfaceC2289991EdW
                public final int LIZLLL(int i) {
                    C10JU c10ju;
                    if (i != 0 || (c10ju = C10JT.LIZ) == null || !c10ju.LIZ(i)) {
                        return 1;
                    }
                    if (IPadUIService.LIZ.getInstance().LJ().LIZJ() == 1) {
                        return 3;
                    }
                    return 2;
                }
            });
        }
        return new GridLayoutManager(context, DCPadHelper.LIZ(context));
    }

    public static C19248710Cc LJJIFFI(int i) {
        C19248710Cc c19248710Cc;
        int i2;
        if (i < BreakPointClass.LJ.LIZ) {
            c19248710Cc = C19248710Cc.LJ;
        } else if (i < BreakPointClass.LJFF.LIZ) {
            c19248710Cc = C19248710Cc.LJFF;
        } else if (i < BreakPointClass.LJII.LIZ) {
            c19248710Cc = C19248710Cc.LJI;
        } else if (i < BreakPointClass.LJIIJ.LIZ) {
            c19248710Cc = C19248710Cc.LJII;
        } else if (i < BreakPointClass.LJIIJJI.LIZ) {
            c19248710Cc = C19248710Cc.LJIIIIZZ;
        } else {
            c19248710Cc = C19248710Cc.LJIIIZ;
        }
        if (C10AX.LIZ()) {
            i2 = c19248710Cc.LIZ;
        } else {
            i2 = c19248710Cc.LIZ - 1;
        }
        int i3 = c19248710Cc.LIZIZ;
        Point middlePos = c19248710Cc.LIZJ;
        int i4 = c19248710Cc.LIZLLL;
        Intrinsics.checkNotNullParameter(middlePos, "middlePos");
        return new C19248710Cc(i2, i3, i4, middlePos);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final void LIZ(int i, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ.put(type, Integer.valueOf(i));
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final void LJIL(List list, boolean z) {
        String curUserId;
        if (!Intrinsics.areEqual(C10AX.LIZ, Boolean.valueOf(z))) {
            C10AX.LIZ = Boolean.valueOf(z);
            C10AX.LIZIZ = list;
            Keva keva = C10AX.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("is_history_module_exist_");
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            if (iAccountUserServiceUserService != null) {
                curUserId = iAccountUserServiceUserService.getCurUserId();
            } else {
                curUserId = null;
            }
            sb.append(curUserId);
            keva.storeBoolean(StringBuilderCache.release(sb), z);
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final InterfaceC2202871B3i LIZIZ(int i, String type) {
        int i2;
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, MLVideoChannelType.PAD_HISTORY_SECOND_PAGE.getValue())) {
            C19248810Cd c19248810Cd = C19248810Cd.LJ;
            C192432109z c192432109z = C192432109z.LIZJ;
            if (i < BreakPointClass.LJ.LIZ) {
                i2 = 0;
            } else if (i < BreakPointClass.LJFF.LIZ) {
                i2 = 1;
            } else if (i < BreakPointClass.LJII.LIZ) {
                i2 = 2;
            } else if (i < BreakPointClass.LJIIJ.LIZ) {
                i2 = 3;
            } else if (i < BreakPointClass.LJIIJJI.LIZ) {
                i2 = 4;
            } else {
                i2 = 5;
            }
            int i3 = c19248810Cd.LIZ;
            int i4 = c19248810Cd.LIZIZ;
            Point middlePos = c19248810Cd.LIZJ;
            Intrinsics.checkNotNullParameter(middlePos, "middlePos");
            return new C19248810Cd(i3, i4, i2, middlePos);
        }
        return LJJIFFI(i);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final RecyclerView.LayoutManager LJIIL(Context context, C1B7H spanLookup, C19249110Cg breakGridInfo) {
        LifecycleOwner lifecycleOwner;
        Intrinsics.checkNotNullParameter(spanLookup, "spanLookup");
        Intrinsics.checkNotNullParameter(breakGridInfo, "breakGridInfo");
        final SpannedGridLayoutManager spannedGridLayoutManager = new SpannedGridLayoutManager(context, spanLookup, breakGridInfo);
        Object obj = spannedGridLayoutManager.a;
        if ((obj instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) obj) != null) {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            BreakPointConfig breakPointConfig = new BreakPointConfig(lifecycleOwner);
            OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.1EdZ
                @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                public final void onChange(BreakPointUpdate windowSizeWithPageSize) {
                    Intrinsics.checkNotNullParameter(windowSizeWithPageSize, "windowSizeWithPageSize");
                    SpannedGridLayoutManager<Object> spannedGridLayoutManager2 = spannedGridLayoutManager;
                    BreakPointClass windowSizeClass = windowSizeWithPageSize.getHorizontalBreakPoint();
                    spannedGridLayoutManager2.getClass();
                    Intrinsics.checkNotNullParameter(windowSizeClass, "windowSizeClass");
                    if (!Intrinsics.areEqual(windowSizeClass, spannedGridLayoutManager2.c.LIZ)) {
                        spannedGridLayoutManager2.f11484m = null;
                        spannedGridLayoutManager2.l = null;
                        spannedGridLayoutManager2.n = null;
                        spannedGridLayoutManager2.g = 0;
                        spannedGridLayoutManager2.i = 0;
                        spannedGridLayoutManager2.h = 0;
                        spannedGridLayoutManager2.j = 0;
                        spannedGridLayoutManager2.e = 0;
                        spannedGridLayoutManager2.k = false;
                        C19249110Cg<Object> c19249110Cg = spannedGridLayoutManager2.c;
                        c19249110Cg.getClass();
                        c19249110Cg.LIZ = windowSizeClass;
                        Function1<? super C19249110Cg<?>, Unit> function1 = spannedGridLayoutManager2.d;
                        if (function1 != null) {
                            function1.invoke(spannedGridLayoutManager2.c);
                        }
                    }
                }
            };
            duxWindowAdaptManager.getClass();
            DuxWindowAdaptManager.LIZ(breakPointConfig, onBreakPointChangeListener);
        }
        return spannedGridLayoutManager;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final InterfaceC1700550uFG LIZJ(Context context, Function2<Object, ? super Integer, Unit> onItemBindAction, Function2<Object, ? super Integer, Unit> onItemClickAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onItemBindAction, "onItemBindAction");
        Intrinsics.checkNotNullParameter(onItemClickAction, "onItemClickAction");
        C19244610An c19244610An = new C19244610An(context, null);
        GridNormalSection gridNormalSection = c19244610An.LIZIZ;
        gridNormalSection.v1 = onItemBindAction;
        gridNormalSection.E = false;
        gridNormalSection.y1 = onItemClickAction;
        c19244610An.LIZIZ.V = new ViewGroup.LayoutParams(-1, -1);
        C19244610An.LIZIZ(c19244610An);
        c19244610An.LIZ(Boolean.TRUE);
        Map<Integer, Integer> dataTypeMap = MapsKt__MapsJVMKt.mapOf(new Pair(Integer.valueOf(Aweme.class.hashCode()), Integer.valueOf(PadChannelCardDataType.AWEME.getValue())));
        Intrinsics.checkNotNullParameter(dataTypeMap, "dataTypeMap");
        c19244610An.LIZIZ.W = dataTypeMap;
        C19244910Aq section = C10AX.LIZLLL;
        Intrinsics.checkNotNullParameter(section, "section");
        c19244610An.LIZIZ.U = section;
        AFLambdaS396S0000000_38 getter = AFLambdaS396S0000000_38.get$arr$(314);
        Intrinsics.checkNotNullParameter(getter, "getter");
        c19244610An.LIZIZ.T = getter;
        AFLambdaS396S0000000_38 getter2 = AFLambdaS396S0000000_38.get$arr$(315);
        Intrinsics.checkNotNullParameter(getter2, "getter");
        GridNormalSection gridNormalSection2 = c19244610An.LIZIZ;
        gridNormalSection2.S = getter2;
        return gridNormalSection2;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final InterfaceC1700550uFG LIZLLL(Context context, Function2<Object, ? super Integer, Unit> onItemBindAction, Function2<Object, ? super Integer, Unit> onItemClickAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onItemBindAction, "onItemBindAction");
        Intrinsics.checkNotNullParameter(onItemClickAction, "onItemClickAction");
        C19244610An c19244610An = new C19244610An(context, null);
        GridNormalSection gridNormalSection = c19244610An.LIZIZ;
        gridNormalSection.E = false;
        gridNormalSection.v1 = onItemBindAction;
        gridNormalSection.x1 = onItemClickAction;
        gridNormalSection.f11488O = false;
        gridNormalSection.setColorMode(2);
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#B2000000");
        c19244610An.LIZIZ.Q = Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        GridNormalSection gridNormalSection2 = c19244610An.LIZIZ;
        gridNormalSection2.H0 = 3;
        gridNormalSection2.L0 = 1;
        c19244610An.LIZIZ.V = new ViewGroup.LayoutParams(-1, -1);
        C19244610An.LIZIZ(c19244610An);
        c19244610An.LIZ(Boolean.FALSE);
        Map<Integer, Integer> dataTypeMap = MapsKt__MapsJVMKt.mapOf(new Pair(Integer.valueOf(User.class.hashCode()), Integer.valueOf(PadChannelCardDataType.USER.getValue())));
        Intrinsics.checkNotNullParameter(dataTypeMap, "dataTypeMap");
        c19244610An.LIZIZ.W = dataTypeMap;
        C19244910Aq section = C10AX.LIZIZ();
        Intrinsics.checkNotNullParameter(section, "section");
        c19244610An.LIZIZ.U = section;
        AFLambdaS396S0000000_38 getter = AFLambdaS396S0000000_38.get$arr$(318);
        Intrinsics.checkNotNullParameter(getter, "getter");
        GridNormalSection gridNormalSection3 = c19244610An.LIZIZ;
        gridNormalSection3.S = getter;
        return gridNormalSection3;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final void LJIIIIZZ(Context context, String tabId, String refreshType, Map params) {
        String str;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        if (Intrinsics.areEqual(tabId, "homepage_mediumvideo") || Intrinsics.areEqual(tabId, "homepage_mediumvideo_feed")) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) params);
            eventMapBuilderNewBuilder.appendParam("enter_from", tabId);
            if (context != null) {
                IMLVideoChannelService.LIZ.getClass();
                if (C1268960j19.LIZ().LJJIIZI(context)) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                eventMapBuilderNewBuilder.appendParam("is_cache", str);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("refresh_homepage_mediumvideo", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.channel.long_video.mob.PadMLVideoTabMobHelper", "com.ss.android.ugc.aweme.pad_impl.channel.long_video.mob.PadMLVideoTabMobHelper", "onRefreshMob", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Landroid/content/Context;)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final <T> void LJIILIIL(float f, ArrayList<T> dataList, boolean z, String channelType) {
        int iIntValue;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(channelType, "channelType");
        if (this.LIZJ.get(channelType) == null) {
            this.LIZJ.put(channelType, 0);
        }
        Integer num = this.LIZJ.get(channelType);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (z) {
            iIntValue = 0;
        }
        C19248710Cc c19248710CcLJJIFFI = LJJIFFI((int) f);
        Point point = c19248710CcLJJIFFI.LIZJ;
        int i3 = c19248710CcLJJIFFI.LIZIZ;
        if (i3 == dataList.size()) {
            if (iIntValue % 2 == 0) {
                i = point.x;
            } else {
                i = point.y;
            }
            if (i != i3 && i < i3 && i != (i2 = i3 - 1)) {
                T t2 = dataList.get(i);
                dataList.set(i, dataList.get(i2));
                dataList.set(i2, t2);
            }
            this.LIZJ.put(channelType, Integer.valueOf(iIntValue + 1));
            return;
        }
        C109X.LIZIZ(FunctoolsKt.LIZIZ(this), "wrong loop Size!!,data error");
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video.IPadLongVideoTabService
    public final InterfaceC1700550uFG LJI(Context context, Function2<Object, ? super Integer, Unit> onItemBindAction, Function2<Object, ? super Integer, Unit> onItemClickAction, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onItemBindAction, "onItemBindAction");
        Intrinsics.checkNotNullParameter(onItemClickAction, "onItemClickAction");
        C19244610An c19244610An = new C19244610An(context, null);
        GridNormalSection gridNormalSection = c19244610An.LIZIZ;
        gridNormalSection.E = false;
        gridNormalSection.v1 = onItemBindAction;
        gridNormalSection.x1 = onItemClickAction;
        AFLambdaS396S0000000_38 getter = AFLambdaS396S0000000_38.get$arr$(316);
        Intrinsics.checkNotNullParameter(getter, "getter");
        c19244610An.LIZIZ.T = getter;
        c19244610An.LIZIZ.V = new ViewGroup.LayoutParams(-1, -1);
        C19244610An.LIZIZ(c19244610An);
        c19244610An.LIZ(Boolean.TRUE);
        Map<Integer, Integer> dataTypeMap = MapsKt__MapsJVMKt.mapOf(new Pair(Integer.valueOf(User.class.hashCode()), Integer.valueOf(PadChannelCardDataType.USER.getValue())));
        Intrinsics.checkNotNullParameter(dataTypeMap, "dataTypeMap");
        c19244610An.LIZIZ.W = dataTypeMap;
        C19244910Aq section = C10AX.LIZIZ();
        Intrinsics.checkNotNullParameter(section, "section");
        c19244610An.LIZIZ.U = section;
        AFLambdaS396S0000000_38 getter2 = AFLambdaS396S0000000_38.get$arr$(317);
        Intrinsics.checkNotNullParameter(getter2, "getter");
        GridNormalSection gridNormalSection2 = c19244610An.LIZIZ;
        gridNormalSection2.S = getter2;
        return gridNormalSection2;
    }
}

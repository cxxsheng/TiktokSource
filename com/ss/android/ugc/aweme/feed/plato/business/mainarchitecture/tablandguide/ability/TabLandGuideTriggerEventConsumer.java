package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.ability;

import X.C19518411Hv;
import X.C20191213sh;
import X.C20191413sj;
import X.C20191513sk;
import X.C20191713sm;
import X.C20192613sv;
import X.C782140UfR;
import X.C788130Up6;
import X.InterfaceC1146810fq8;
import X.InterfaceC20191313si;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.MobEventParamsKey;
import com.ss.android.ugc.aweme.homepage.land.IHomePageTabsChangeService;
import com.ss.android.ugc.aweme.homepage.land.router.HomePageTouteBundleKey;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS67S1300000_40;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes36.dex */
public final class TabLandGuideTriggerEventConsumer {
    public final WeakReference<InterfaceC20191313si> LIZ;
    public final WeakReference<Fragment> LIZIZ;
    public final String LIZJ;
    public final C20191413sj LIZLLL;
    public IHomePageTabsChangeService LJ;
    public final Lazy LJFF;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LandType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LandType[] $VALUES;
        public static final LandType Schema;
        public static final LandType TabId;

        public static EnumEntries<LandType> getEntries() {
            return $ENTRIES;
        }

        public static LandType[] values() {
            return (LandType[]) $VALUES.clone();
        }

        static {
            LandType landType = new LandType("TabId", 0);
            TabId = landType;
            LandType landType2 = new LandType("Schema", 1);
            Schema = landType2;
            LandType[] landTypeArr = {landType, landType2};
            $VALUES = landTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(landTypeArr);
        }

        public static LandType valueOf(String str) {
            return (LandType) Enum.valueOf(LandType.class, str);
        }

        public LandType(String str, int i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0189  */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void consumeTabLandGuideEvent(com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideTriggerEventType r12) {
        /*
            Method dump skipped, instructions count: 616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.ability.TabLandGuideTriggerEventConsumer.consumeTabLandGuideEvent(com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideTriggerEventType):void");
    }

    public final void LIZJ(String str, boolean z) {
        if (z) {
            ALog.i(this.LIZJ, str);
        }
    }

    public TabLandGuideTriggerEventConsumer(WeakReference<InterfaceC20191313si> weakReference, WeakReference<Fragment> fragmentRef) {
        Intrinsics.checkNotNullParameter(fragmentRef, "fragmentRef");
        this.LIZ = weakReference;
        this.LIZIZ = fragmentRef;
        this.LIZJ = "TabLandGuideEventConsumer";
        new AtomicBoolean(true);
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 180));
        EventBusWrapper.register(this);
        this.LIZLLL = new C20191413sj();
    }

    public final void LIZ(String str, String str2, Function1<? super Boolean, Unit> action) {
        Fragment fragment;
        FragmentActivity activity;
        String str3;
        LandType landType;
        FragmentActivity activity2;
        String awemeId;
        String strIs0;
        InterfaceC20191313si interfaceC20191313si;
        InterfaceC20191313si interfaceC20191313si2;
        Intrinsics.checkNotNullParameter(action, "action");
        Fragment fragment2 = this.LIZIZ.get();
        if (fragment2 != null && fragment2.getActivity() != null) {
            if (str == null) {
                LIZJ("when land but tabid is unsupport", true);
                action.invoke(Boolean.FALSE);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("when land tabid is ");
            sb.append(str);
            sb.append(", schema = ");
            sb.append(str2);
            LIZJ(StringBuilderCache.release(sb), true);
            Fragment fragment3 = this.LIZIZ.get();
            if (fragment3 != null && fragment3.getActivity() != null && (fragment = this.LIZIZ.get()) != null && (activity = fragment.getActivity()) != null) {
                C788130Up6.LIZ.getClass();
                InterfaceC1146810fq8 interfaceC1146810fq8 = (InterfaceC1146810fq8) C788130Up6.LJFF(InterfaceC1146810fq8.class, activity);
                if (interfaceC1146810fq8 != null) {
                    Bundle bundle = new Bundle();
                    HomePageTouteBundleKey homePageTouteBundleKey = HomePageTouteBundleKey.TabId;
                    bundle.putString(interfaceC1146810fq8.ba0(homePageTouteBundleKey), str);
                    if (Intrinsics.areEqual(str, "homepage_mall") && str2 != null && str2.length() != 0) {
                        bundle.putString(interfaceC1146810fq8.ba0(HomePageTouteBundleKey.Url), str2);
                    }
                    if (Intrinsics.areEqual(str, "homepage_nearby") && str2 != null && str2.length() != 0) {
                        bundle.putString(interfaceC1146810fq8.ba0(HomePageTouteBundleKey.Url), str2);
                    }
                    if (Intrinsics.areEqual(str, "homepage_groupon") && str2 != null && str2.length() != 0) {
                        bundle.putString(interfaceC1146810fq8.ba0(HomePageTouteBundleKey.Url), str2);
                    }
                    if (Intrinsics.areEqual(str, "homepage_familiar") && str2 != null && str2.length() != 0) {
                        bundle.putString(interfaceC1146810fq8.ba0(HomePageTouteBundleKey.Url), str2);
                    }
                    bundle.putString("enter_from", "homepage_hot");
                    MobEventParamsKey mobEventParamsKey = MobEventParamsKey.EnterMethod;
                    bundle.putString("enter_method", mobEventParamsKey.getValue());
                    if (Intrinsics.areEqual(str, "homepage_follow")) {
                        Fragment fragment4 = this.LIZIZ.get();
                        if (fragment4 != null && (activity2 = fragment4.getActivity()) != null) {
                            C782140UfR.LIZ(activity2).c.LIZJ = mobEventParamsKey.getValue();
                            C20192613sv c20192613svLIZ = C782140UfR.LIZ(activity2);
                            C20191513sk c20191513sk = new C20191513sk();
                            WeakReference<InterfaceC20191313si> weakReference = this.LIZ;
                            if (weakReference != null && (interfaceC20191313si2 = weakReference.get()) != null) {
                                awemeId = interfaceC20191313si2.getAwemeId();
                            } else {
                                awemeId = null;
                            }
                            c20191513sk.LIZ = awemeId;
                            WeakReference<InterfaceC20191313si> weakReference2 = this.LIZ;
                            if (weakReference2 != null && (interfaceC20191313si = weakReference2.get()) != null) {
                                strIs0 = interfaceC20191313si.Is0();
                            } else {
                                strIs0 = null;
                            }
                            c20191513sk.LIZIZ = strIs0;
                            c20191513sk.LIZJ = true;
                            c20192613svLIZ.getClass();
                            c20192613svLIZ.d = c20191513sk;
                        }
                    } else if (Intrinsics.areEqual(str, "homepage_hangout")) {
                        C19518411Hv c19518411Hv = C20191713sm.LIZLLL;
                        if (c19518411Hv != null) {
                            str3 = c19518411Hv.LIZIZ;
                        } else {
                            str3 = null;
                        }
                        bundle.putString("from_group_id", str3);
                    }
                    if (str2 != null && str2.length() != 0) {
                        if (Intrinsics.areEqual(str, "homepage_mall") && str2 != null && str2.length() != 0) {
                            landType = LandType.Schema;
                        } else if (Intrinsics.areEqual(str, "homepage_nearby") && str2 != null && str2.length() != 0) {
                            landType = LandType.Schema;
                        } else if (Intrinsics.areEqual(str, "homepage_groupon") && str2 != null && str2.length() != 0) {
                            landType = LandType.Schema;
                        } else if (Intrinsics.areEqual(str, "homepage_familiar") && str2 != null && str2.length() != 0) {
                            landType = LandType.Schema;
                        } else {
                            landType = LandType.TabId;
                        }
                    } else {
                        landType = LandType.TabId;
                    }
                    int i = C20191213sh.LIZ[landType.ordinal()];
                    if (i != 1) {
                        if (i == 2) {
                            bundle.remove(interfaceC1146810fq8.ba0(homePageTouteBundleKey));
                            String string = bundle.getString("route_cid");
                            if (string == null || string.length() == 0) {
                                bundle.putString("route_cid", "TabLandGuideTriggerEventConsumer_landToSchema");
                            }
                            LIZIZ(str, bundle, activity, interfaceC1146810fq8, action);
                            return;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    LIZIZ(str, bundle, activity, interfaceC1146810fq8, action);
                    return;
                }
                return;
            }
            return;
        }
        action.invoke(Boolean.FALSE);
    }

    public final void LIZIZ(String str, Bundle bundle, FragmentActivity fragmentActivity, InterfaceC1146810fq8 interfaceC1146810fq8, Function1<? super Boolean, Unit> function1) {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        String string = bundle.getString("route_cid");
        if (string == null || string.length() == 0) {
            bundle.putString("route_cid", "TabLandGuideTriggerEventConsumer_landToTabId");
        }
        interfaceC1146810fq8.PR(bundle, fragmentActivity, new ALambdaS67S1300000_40(booleanRef, (Ref.BooleanRef) this, (TabLandGuideTriggerEventConsumer) str, (String) function1, (Function1<? super Boolean, Unit>) 2));
    }
}

package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode;

import X.C098S;
import X.C1671180tTt;
import X.C1671190tTu;
import X.C2248551Css;
import X.C409790FvK;
import X.C787702vg;
import X.InterfaceC1659530tB6;
import android.content.Context;
import android.os.Build;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.apt.sharedpref.HomeSpManager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor;
import com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeService;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.aweme.main.MainTabPreferences;
import com.ss.android.ugc.aweme.singlecreation.SingleCreationIgnoreTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.aweme.utils.permission.PermissionUtils;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

@SingleCreationIgnoreTag
/* loaded from: classes28.dex */
public final class CleanModeServiceImpl implements ICleanModeService, ICleanModeExecutor, IBaseListFragmentComponentFactory {
    public static volatile CleanModeServiceImpl b;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(590));

    public static CleanModeServiceImpl LJJIIZ() {
        if (b == null) {
            synchronized (CleanModeServiceImpl.class) {
                if (b == null) {
                    b = new CleanModeServiceImpl();
                }
            }
        }
        return b;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    public static ICleanModeExecutor LJJIIJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICleanModeExecutor.class, false);
        if (serviceFromMap != null) {
            return (ICleanModeExecutor) serviceFromMap;
        }
        return LJJIIZ();
    }

    public static ICleanModeService LJJIIJZLJL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICleanModeService.class, false);
        if (serviceFromMap != null) {
            return (ICleanModeService) serviceFromMap;
        }
        return LJJIIZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeService
    public final void markXiaomiPushPermissionGranted() {
        if (Build.VERSION.SDK_INT >= 33 && StringsKt__StringsJVMKt.equals(Build.BRAND, "xiaomi", true)) {
            ((Keva) this.a.getValue()).storeBoolean("clean_mode_xiaomi_permission", true);
        }
    }

    public static C1671180tTt LJJIJIIJIL(FragmentActivity fragmentActivity) {
        return (C1671180tTt) ViewModelProviders.of(fragmentActivity).get(C1671180tTt.class);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new CleanModeComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeService
    public final boolean isActivityCleanModeOn(FragmentActivity fragmentActivity) {
        CleanModeCommand lastCommand;
        if (fragmentActivity == null || (lastCommand = getLastCommand(fragmentActivity)) == null) {
            return false;
        }
        return lastCommand.LIZ;
    }

    public static C1671180tTt LJJIJIIJI(Fragment fragment) {
        if (!fragment.isAdded()) {
            return null;
        }
        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return (C1671180tTt) ViewModelProviders.of(fragmentActivityRequireActivity).get(C1671180tTt.class);
    }

    public static String LJJIJIL(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -1177589712) {
            if (iHashCode != 746206569) {
                if (iHashCode == 998835423 && str.equals("general_search")) {
                    return "android_custom_search_page";
                }
            } else {
                if (!str.equals("trending_page")) {
                    return str;
                }
                return "android_custom_search_page";
            }
        } else if (str.equals("compilation_play")) {
            return "android_custom_search_page";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor
    public final CleanModeCommand getLastCommand(FragmentActivity fragmentActivity) {
        C1671180tTt c1671180tTtLJJIJIIJIL;
        if (fragmentActivity == null || (c1671180tTtLJJIJIIJIL = LJJIJIIJIL(fragmentActivity)) == null) {
            return null;
        }
        return (CleanModeCommand) CollectionsKt___CollectionsKt.lastOrNull((List) c1671180tTtLJJIJIIJIL.b);
    }

    @Override // com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeService
    public final void checkXiaomiPushPermission(Context context) {
        if (context != null && Build.VERSION.SDK_INT >= 33 && StringsKt__StringsJVMKt.equals(Build.BRAND, "xiaomi", true) && !((Keva) this.a.getValue()).getBoolean("clean_mode_xiaomi_permission", false) && PermissionUtils.LIZIZ(context) != 0 && !ComplianceServiceProvider.businessService().isGuestMode() && PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            MainTabPreferences mainTabPreferences = (MainTabPreferences) HomeSpManager.getSP(context, MainTabPreferences.class);
            if (mainTabPreferences != null) {
                mainTabPreferences.setReadPhoneStateRequested(false);
            }
            EventBusWrapper.post(new C1671190tTu(null));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor
    public final CleanModeCommand getLastCommand(Fragment fragment, String str) {
        C1671180tTt c1671180tTtLJJIIZI;
        if (fragment == null || str == null || (c1671180tTtLJJIIZI = LJJIIZI(fragment, str)) == null) {
            return null;
        }
        return (CleanModeCommand) CollectionsKt___CollectionsKt.lastOrNull((List) c1671180tTtLJJIIZI.b);
    }

    @Override // com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor
    public final void observeNonHolderClean(FragmentActivity fragmentActivity, Observer<CleanModeCommand> observer) {
        C1671180tTt c1671180tTtLJJIJIIJIL;
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (fragmentActivity != null && (c1671180tTtLJJIJIIJIL = LJJIJIIJIL(fragmentActivity)) != null) {
            c1671180tTtLJJIJIIJIL.Yk1(fragmentActivity, observer);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor
    public final void removeNonHolderCleanObserver(FragmentActivity fragmentActivity, Observer<CleanModeCommand> observer) {
        C1671180tTt c1671180tTtLJJIJIIJIL;
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (fragmentActivity != null && (c1671180tTtLJJIJIIJIL = LJJIJIIJIL(fragmentActivity)) != null) {
            c1671180tTtLJJIJIIJIL.Zk1(observer);
        }
    }

    public static C1671180tTt LJJIJ(FragmentActivity fragmentActivity, String str) {
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of(fragmentActivity);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cms-");
        sb.append(fragmentActivity.getClass().getName());
        sb.append('-');
        sb.append(LJJIJIL(str));
        return (C1671180tTt) viewModelProviderOf.get(StringBuilderCache.release(sb), C1671180tTt.class);
    }

    public static C1671180tTt LJJIIZI(Fragment fragment, String str) {
        if (!fragment.isAdded()) {
            return null;
        }
        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of(fragmentActivityRequireActivity);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cms-");
        sb.append(fragmentActivityRequireActivity.getClass().getName());
        sb.append('-');
        sb.append(LJJIJIL(str));
        return (C1671180tTt) viewModelProviderOf.get(StringBuilderCache.release(sb), C1671180tTt.class);
    }

    @Override // com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeService
    public final boolean isCleanModeOn(Fragment fragment, String str) {
        List mutableList;
        List<Integer> list;
        boolean z = false;
        if (fragment == null || str == null) {
            return false;
        }
        CleanModeCommand lastCommand = getLastCommand(fragment, str);
        Boolean boolValueOf = null;
        if (lastCommand != null && (list = lastCommand.LJIIIIZZ) != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            if (mutableList != null) {
                mutableList.remove(Integer.valueOf(R.id.igb));
            }
        } else {
            mutableList = null;
        }
        if (C2248551Css.LIZIZ.LJIILL()) {
            if (mutableList != null) {
                mutableList.remove(Integer.valueOf(R.id.iff));
                mutableList.remove(Integer.valueOf(R.id.duo));
                mutableList.remove(Integer.valueOf(R.id.eop));
                mutableList.remove(Integer.valueOf(R.id.dd9));
                boolValueOf = Boolean.valueOf(!mutableList.isEmpty());
            }
        } else if (mutableList != null) {
            mutableList.remove(Integer.valueOf(R.id.y9_));
            mutableList.remove(Integer.valueOf(R.id.duo));
            mutableList.remove(Integer.valueOf(R.id.eop));
            mutableList.remove(Integer.valueOf(R.id.dd9));
            boolValueOf = Boolean.valueOf(!mutableList.isEmpty());
        }
        if (C098S.LIZIZ(boolValueOf)) {
            return false;
        }
        CleanModeCommand lastCommand2 = getLastCommand(fragment, str);
        if (lastCommand2 != null) {
            z = lastCommand2.LIZ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isCleanModeOn called: ");
        sb.append(z);
        ALog.i("CleanModeImpl", StringBuilderCache.release(sb));
        return z;
    }

    @Override // com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor
    public final void observeHolderAlpha(Fragment fragment, String str, Observer<C409790FvK> observer) {
        C1671180tTt c1671180tTtLJJIIZI;
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (fragment != null && str != null && (c1671180tTtLJJIIZI = LJJIIZI(fragment, str)) != null) {
            c1671180tTtLJJIIZI.e.removeObserver(observer);
            c1671180tTtLJJIIZI.e.observe(fragment, observer);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor
    public final void observeHolderClean(FragmentActivity fragmentActivity, String str, Observer<CleanModeCommand> observer) {
        C1671180tTt c1671180tTtLJJIJ;
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (fragmentActivity != null && str != null && (c1671180tTtLJJIJ = LJJIJ(fragmentActivity, str)) != null) {
            c1671180tTtLJJIJ.Yk1(fragmentActivity, observer);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor
    public final void removeHolderAlphaObserver(Fragment fragment, String str, Observer<C409790FvK> observer) {
        C1671180tTt c1671180tTtLJJIIZI;
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (fragment != null && str != null && (c1671180tTtLJJIIZI = LJJIIZI(fragment, str)) != null) {
            c1671180tTtLJJIIZI.e.removeObserver(observer);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor
    public final void removeHolderCleanObserver(Fragment fragment, String str, Observer<CleanModeCommand> observer) {
        C1671180tTt c1671180tTtLJJIIZI;
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (fragment != null && str != null && (c1671180tTtLJJIIZI = LJJIIZI(fragment, str)) != null) {
            c1671180tTtLJJIIZI.Zk1(observer);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor
    public final CleanModeCommand getLatestCommandByRequest(Fragment fragment, String str, String str2) {
        C1671180tTt c1671180tTtLJJIIZI;
        CleanModeCommand cleanModeCommand = null;
        if (fragment == null || str == null || (c1671180tTtLJJIIZI = LJJIIZI(fragment, str)) == null || str2 == null) {
            return null;
        }
        LinkedList<CleanModeCommand> linkedList = c1671180tTtLJJIIZI.b;
        ListIterator<CleanModeCommand> listIterator = linkedList.listIterator(linkedList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                break;
            }
            CleanModeCommand cleanModeCommandPrevious = listIterator.previous();
            if (Intrinsics.areEqual(cleanModeCommandPrevious.LIZIZ, str2)) {
                cleanModeCommand = cleanModeCommandPrevious;
                break;
            }
        }
        return cleanModeCommand;
    }

    @Override // com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor
    public final void observeNonHolderClean(Fragment fragment, String str, Observer<CleanModeCommand> observer) {
        C1671180tTt c1671180tTtLJJIJIIJI;
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (fragment != null && str != null && (c1671180tTtLJJIJIIJI = LJJIJIIJI(fragment)) != null) {
            FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            c1671180tTtLJJIJIIJI.Yk1(fragmentActivityRequireActivity, observer);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeService
    public final void toggleCleanMode(Fragment fragment, String str, CleanModeCommand command) {
        Intrinsics.checkNotNullParameter(command, "command");
        if (fragment == null || str == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CleanModeCommand arrived: ");
        sb.append(command);
        sb.append(", eventType: ");
        sb.append(str);
        ALog.i("CleanModeImpl", StringBuilderCache.release(sb));
        C1671180tTt c1671180tTtLJJIIZI = LJJIIZI(fragment, str);
        if (c1671180tTtLJJIIZI != null) {
            c1671180tTtLJJIIZI.al1(command, str, true);
        }
        C1671180tTt c1671180tTtLJJIJIIJI = LJJIJIIJI(fragment);
        if (c1671180tTtLJJIJIIJI != null) {
            c1671180tTtLJJIJIIJI.al1(command, str, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeService
    public final void toggleCleanModeInVH(Fragment fragment, String str, CleanModeCommand command) {
        Intrinsics.checkNotNullParameter(command, "command");
        if (fragment == null || str == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("toggleCleanModeInVH CleanModeCommand arrived: ");
        sb.append(command);
        sb.append(", eventType: ");
        sb.append(str);
        ALog.i("CleanModeImpl", StringBuilderCache.release(sb));
        C1671180tTt c1671180tTtLJJIIZI = LJJIIZI(fragment, str);
        if (c1671180tTtLJJIIZI != null) {
            c1671180tTtLJJIIZI.al1(command, str, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor
    public final void observeHolderClean(Fragment fragment, String str, Observer<CleanModeCommand> observer) {
        C1671180tTt c1671180tTtLJJIIZI;
        Fragment fragment2;
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (fragment != null && str != null && (c1671180tTtLJJIIZI = LJJIIZI(fragment, str)) != null) {
            c1671180tTtLJJIIZI.Zk1(observer);
            try {
                LifecycleOwner viewLifecycleOwner = fragment.getViewLifecycleOwner();
                Result.m1866constructorimpl(viewLifecycleOwner);
                fragment2 = viewLifecycleOwner;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.con6.cle5.CleanModeViewModel", "observeCleanModeCommand", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                fragment2 = objCreateFailure;
            }
            if (!Result.m1872isFailureimpl(fragment2)) {
                fragment = fragment2;
            }
            Intrinsics.checkNotNullExpressionValue(fragment, "getOrDefault(...)");
            Fragment fragment3 = fragment;
            if (((Boolean) CleanModeObserverCrashFix.LIZ.getValue()).booleanValue()) {
                c1671180tTtLJJIIZI.d.LIZ(fragment3, observer);
            } else {
                c1671180tTtLJJIIZI.c.observe(fragment3, observer);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeService
    public final void toggleCleanMode(FragmentActivity fragmentActivity, String str, CleanModeCommand command) {
        Intrinsics.checkNotNullParameter(command, "command");
        if (fragmentActivity == null || str == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CleanModeCommand arrived: ");
        sb.append(command);
        sb.append(", eventType: ");
        sb.append(str);
        ALog.i("CleanModeImpl", StringBuilderCache.release(sb));
        C1671180tTt c1671180tTtLJJIJ = LJJIJ(fragmentActivity, str);
        if (c1671180tTtLJJIJ != null) {
            c1671180tTtLJJIJ.al1(command, str, true);
        }
        C1671180tTt c1671180tTtLJJIJIIJIL = LJJIJIIJIL(fragmentActivity);
        if (c1671180tTtLJJIJIIJIL != null) {
            c1671180tTtLJJIJIIJIL.al1(command, str, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeService
    public final void toggleHolderAlpha(Fragment fragment, String eventType, float f, boolean z) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        C1671180tTt c1671180tTtLJJIIZI = LJJIIZI(fragment, eventType);
        if (c1671180tTtLJJIIZI != null) {
            c1671180tTtLJJIIZI.e.setValue(new C409790FvK(f, z));
        }
    }
}

package com.ss.android.ugc.aweme.homepage.dialog_monitor.manager;

import X.InterfaceC855980XbF;
import X.RunnableC856050XbM;
import Y.AObserverS250S0100000_20;
import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.DialogMonitorHelper;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.ab.DialogMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.ab.DialogMonitorOccasionDurationExp;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorOccasionManager;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DialogMonitorOccasionManager {
    public static volatile DialogMonitorOccasion LIZJ;
    public static String LIZLLL;
    public static String LJ;
    public static String LJFF;
    public static boolean LJI;
    public static boolean LJII;
    public static WeakReference<Activity> LJIIIIZZ;
    public static final DialogMonitorOccasionManager LIZ = new DialogMonitorOccasionManager();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(441));
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(443));
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(442));

    public static final class DialogMonitorOccasion {
        public final Type LIZ;
        public final long LIZIZ;
        public final String LIZJ;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DialogMonitorOccasion)) {
                return false;
            }
            DialogMonitorOccasion dialogMonitorOccasion = (DialogMonitorOccasion) obj;
            return this.LIZ == dialogMonitorOccasion.LIZ && this.LIZIZ == dialogMonitorOccasion.LIZIZ && Intrinsics.areEqual(this.LIZJ, dialogMonitorOccasion.LIZJ);
        }

        public final int hashCode() {
            int iHashCode = this.LIZ.hashCode() * 31;
            long j = this.LIZIZ;
            int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
            String str = this.LIZJ;
            return i + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DialogMonitorOccasion(type=");
            sb.append(this.LIZ);
            sb.append(", timeStamp=");
            sb.append(this.LIZIZ);
            sb.append(", eventType=");
            sb.append(this.LIZJ);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class Type {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ Type[] $VALUES;
            public static final Type COLD_BOOT;
            public static final Type ENTER_PAGE;
            public static final Type HOT_BOOT;
            public static final Type NO_NEED_REPORT;
            public static final Type OTHER;
            public static final Type PUBLISH;
            public static final Type WARM_BOOT;
            public final String value;

            public static EnumEntries<Type> getEntries() {
                return $ENTRIES;
            }

            public final String getValue() {
                return this.value;
            }

            public static Type[] values() {
                return (Type[]) $VALUES.clone();
            }

            static {
                Type type = new Type("NO_NEED_REPORT", 0, GeckoXAdapter.INVALID_BUCKET_ID);
                NO_NEED_REPORT = type;
                Type type2 = new Type("COLD_BOOT", 1, ProfileManager.VERSION);
                COLD_BOOT = type2;
                Type type3 = new Type("HOT_BOOT", 2, "2");
                HOT_BOOT = type3;
                Type type4 = new Type("WARM_BOOT", 3, "3");
                WARM_BOOT = type4;
                Type type5 = new Type("PUBLISH", 4, "4");
                PUBLISH = type5;
                Type type6 = new Type("ENTER_PAGE", 5, "5");
                ENTER_PAGE = type6;
                Type type7 = new Type("OTHER", 6, "6");
                OTHER = type7;
                Type[] typeArr = {type, type2, type3, type4, type5, type6, type7};
                $VALUES = typeArr;
                $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
            }

            public static Type valueOf(String str) {
                return (Type) Enum.valueOf(Type.class, str);
            }

            public Type(String str, int i, String str2) {
                this.value = str2;
            }
        }

        public DialogMonitorOccasion(Type type, String str, int i) {
            long jElapsedRealtime;
            if ((i & 2) != 0) {
                jElapsedRealtime = SystemClock.elapsedRealtime();
            } else {
                jElapsedRealtime = 0;
            }
            str = (i & 4) != 0 ? null : str;
            Intrinsics.checkNotNullParameter(type, "type");
            this.LIZ = type;
            this.LIZIZ = jElapsedRealtime;
            this.LIZJ = str;
        }
    }

    public static DialogMonitorOccasion LIZ() {
        DialogMonitorHelper.INSTANCE.getClass();
        if (!((Boolean) DialogMonitorExp.LIZ.getValue()).booleanValue()) {
            return (DialogMonitorOccasion) LIZIZ.getValue();
        }
        long jLongValue = ((Number) DialogMonitorOccasionDurationExp.LIZ.getValue()).longValue() * 1000;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        DialogMonitorOccasion dialogMonitorOccasion = LIZJ;
        if (dialogMonitorOccasion != null && jElapsedRealtime <= dialogMonitorOccasion.LIZIZ + jLongValue) {
            return dialogMonitorOccasion;
        }
        return (DialogMonitorOccasion) LIZIZ.getValue();
    }

    public static void LIZLLL(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        LJ(new DialogMonitorOccasion(DialogMonitorOccasion.Type.ENTER_PAGE, eventType, 2));
    }

    public static void LIZIZ(Activity activity) {
        final FragmentActivity fragmentActivity;
        if (activity instanceof IMainActivity) {
            WeakReference<Activity> weakReference = LJIIIIZZ;
            Activity activity2 = null;
            if (weakReference != null) {
                activity2 = weakReference.get();
            }
            if (!Intrinsics.areEqual(activity, activity2) && (activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0XbO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String strRQ;
                        DialogMonitorOccasionManager dialogMonitorOccasionManager = DialogMonitorOccasionManager.LIZ;
                        DialogMonitorOccasionManager.LJIIIIZZ = new WeakReference<>(fragmentActivity);
                        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                        if (bottomTabAbility != null) {
                            strRQ = bottomTabAbility.rQ();
                        } else {
                            strRQ = null;
                        }
                        DialogMonitorOccasionManager.LJ = strRQ;
                        DialogMonitorOccasionManager.LIZLLL = strRQ;
                        C565630M0g c565630M0g = AbstractC21647719h2.w;
                        FragmentActivity fragmentActivity2 = fragmentActivity;
                        c565630M0g.getClass();
                        AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivity2);
                        DialogMonitorOccasionManager.LJFF = abstractC21647719h2LIZ.getCurrentPagerName();
                        FragmentActivity fragmentActivity3 = fragmentActivity;
                        abstractC21647719h2LIZ.Dl1(fragmentActivity3, new Observer() { // from class: X.0XbN
                            @Override // androidx.lifecycle.Observer
                            public final void onChanged(Object obj) {
                                ((Number) obj).intValue();
                                DialogMonitorOccasionManager.LIZ.getClass();
                                ThreadUtils.runOnUiThread(new RunnableC856050XbM(false));
                            }
                        });
                        abstractC21647719h2LIZ.ul1(fragmentActivity3, new AObserverS250S0100000_20(abstractC21647719h2LIZ, 25));
                        C1BQH c1bqhLIZ = C0M1D.LIZ(fragmentActivity);
                        if (c1bqhLIZ != null) {
                            c1bqhLIZ.x7(new InterfaceC2209471BSs() { // from class: X.0XbR
                                public final void LIZ(String str, String str2, boolean z, boolean z2) {
                                    DialogMonitorOccasionManager.LIZ.getClass();
                                    ThreadUtils.runOnUiThread(new RunnableC856050XbM(false));
                                }

                                @Override // X.InterfaceC2209471BSs
                                public final void LJJLJLI(String str, String str2, boolean z, boolean z2, Bundle bundle) {
                                    LIZ(str, str2, z, z2);
                                }
                            });
                        }
                        C854460XXd c854460XXd = C854460XXd.LIZIZ;
                        c854460XXd.LJII(fragmentActivity, new com.ss.android.ugc.aweme.compat.nullable.Observer() { // from class: X.0XbP
                            @Override // androidx.lifecycle.Observer
                            public final void onChanged(Object obj) {
                                if (((Boolean) obj).booleanValue()) {
                                    DialogMonitorOccasionManager.LIZ.getClass();
                                    ThreadUtils.runOnUiThread(new RunnableC856050XbM(false));
                                }
                            }
                        });
                        c854460XXd.LJIIJ(fragmentActivity, new com.ss.android.ugc.aweme.compat.nullable.Observer() { // from class: X.0XbQ
                            @Override // androidx.lifecycle.Observer
                            public final void onChanged(Object obj) {
                                if (((Boolean) obj).booleanValue()) {
                                    DialogMonitorOccasionManager.LIZ.getClass();
                                    ThreadUtils.runOnUiThread(new RunnableC856050XbM(false));
                                }
                            }
                        });
                    }
                });
            }
        }
    }

    public static void LIZJ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity instanceof IMainActivity) {
            ThreadUtils.runOnUiThread(new RunnableC856050XbM(true));
            return;
        }
        String simpleName = activity.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        LIZLLL(simpleName);
    }

    public static void LJ(DialogMonitorOccasion dialogMonitorOccasion) {
        LIZJ = dialogMonitorOccasion;
        String str = dialogMonitorOccasion.LIZJ;
        if (str != null) {
            LIZLLL = str;
        }
        Iterator it = ((List) LJIIIZ.getValue()).iterator();
        while (it.hasNext()) {
            ((InterfaceC855980XbF) it.next()).LIZ(dialogMonitorOccasion);
        }
    }
}

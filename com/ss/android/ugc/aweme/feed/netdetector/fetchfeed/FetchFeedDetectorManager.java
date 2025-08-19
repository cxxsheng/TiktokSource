package com.ss.android.ugc.aweme.feed.netdetector.fetchfeed;

import X.C011M;
import X.C0UDL;
import X.C1017550cTe;
import X.C1017570cTg;
import X.C1155400g3z;
import X.C1234120i6x;
import X.C980360bVf;
import X.InterfaceC1017540cTd;
import X.RunnableC1234070i6s;
import android.app.Activity;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.netdetector.base.AbsRequestDetectInterceptor;
import com.ss.android.ugc.aweme.nonetopt.FeedNetworkStateManager;
import com.ss.android.ugc.aweme.ui.ToastOpt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.network.observer.NetworkState;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS500S0200000_27;
import kotlin.jvm.internal.ALambdaS938S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class FetchFeedDetectorManager implements InterfaceC1017540cTd {
    public static final /* synthetic */ int LJII = 0;
    public C0UDL LIZIZ;
    public NetworkState LIZJ;
    public HashMap<String, HashMap<String, Object>> LIZLLL;
    public C980360bVf LJ;
    public final List<C0UDL> LIZ = new ArrayList();
    public final FeedNullNetNotifyUIHelper LJFF = new FeedNullNetNotifyUIHelper();
    public final List<Function1<Boolean, Unit>> LJI = new ArrayList();

    public static final class FeedNullNetNotifyUIHelper {
        public static final /* synthetic */ int LIZJ = 0;
        public final AtomicLong LIZ = new AtomicLong(-1);
        public final AtomicBoolean LIZIZ = new AtomicBoolean(false);

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* loaded from: classes17.dex */
        public static final class ActionType {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ ActionType[] $VALUES;
            public static final ActionType SHOW_BAR;
            public static final ActionType SHOW_NO_NET_SCREEN;
            public static final ActionType SHOW_TOAST;

            public static EnumEntries<ActionType> getEntries() {
                return $ENTRIES;
            }

            public static ActionType[] values() {
                return (ActionType[]) $VALUES.clone();
            }

            static {
                ActionType actionType = new ActionType("SHOW_TOAST", 0);
                SHOW_TOAST = actionType;
                ActionType actionType2 = new ActionType("SHOW_BAR", 1);
                SHOW_BAR = actionType2;
                ActionType actionType3 = new ActionType("SHOW_NO_NET_SCREEN", 2);
                SHOW_NO_NET_SCREEN = actionType3;
                ActionType[] actionTypeArr = {actionType, actionType2, actionType3};
                $VALUES = actionTypeArr;
                $ENTRIES = EnumEntriesKt.enumEntries(actionTypeArr);
            }

            public static ActionType valueOf(String str) {
                return (ActionType) Enum.valueOf(ActionType.class, str);
            }

            public ActionType(String str, int i) {
            }
        }

        public final void LIZIZ(final List<Function1<Boolean, Unit>> showTopNoticeBarUnits) {
            Intrinsics.checkNotNullParameter(showTopNoticeBarUnits, "showTopNoticeBarUnits");
            try {
                this.LIZIZ.set(false);
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.01Tx
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Iterator<T> it = showTopNoticeBarUnits.iterator();
                        while (it.hasNext()) {
                            ((Function1) it.next()).invoke(Boolean.FALSE);
                        }
                    }
                });
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.net5.fet2.fet24", "relaluis", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }

        public final boolean LIZ(boolean z) {
            boolean z2;
            Boolean boolValueOf;
            boolean z3 = true;
            boolean zIsNetworkAvailable = NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext()) & true;
            if (z && System.currentTimeMillis() - this.LIZ.get() < 60000) {
                z2 = false;
            } else {
                z2 = true;
            }
            boolean z4 = z2 & zIsNetworkAvailable;
            if (!((Boolean) FeedSceneDetector.LIZ.getValue()).booleanValue()) {
                boolValueOf = Boolean.TRUE;
            } else {
                if (!NoNetDetectHelper.LIZJ.get() && !NoNetDetectHelper.LJ.get() && !NoNetDetectHelper.LJFF.get()) {
                    z3 = false;
                }
                boolValueOf = Boolean.valueOf(z3);
            }
            Intrinsics.checkNotNullExpressionValue(boolValueOf, "isInFeed(...)");
            return z4 & boolValueOf.booleanValue();
        }

        public final boolean LIZJ(NetworkState networkState, HashMap<String, HashMap<String, Object>> map) {
            if (!LIZ(true)) {
                return false;
            }
            if ((!C1234120i6x.LIZ() && !C1234120i6x.LIZIZ()) || this.LIZIZ.get()) {
                return false;
            }
            Activity topActivity = ActivityStack.getTopActivity();
            if (topActivity != null) {
                String localClassName = topActivity.getLocalClassName();
                Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
                if (StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "DyPayRooterActivity", false, 2, (Object) null)) {
                    return false;
                }
            }
            this.LIZ.set(System.currentTimeMillis());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateShowTime ");
            sb.append(this.LIZ.get());
            StringBuilderCache.release(sb);
            ThreadUtils.runOnUiThread(new Runnable() { // from class: com.ss.android.ugc.aweme.feed.netdetector.fetchfeed.FetchFeedDetectorManager$FeedNullNetNotifyUIHelper$tryToShowToast$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    if (((Boolean) NetWorkToastAb.LIZ.getValue()).booleanValue()) {
                        int i = ToastOpt.LIZ;
                        ToastOpt.LIZIZ(R.string.__res_0x7f11b515, AppMonitor.INSTANCE.getCurrentActivity());
                    } else {
                        int i2 = ToastOpt.LIZ;
                        ToastOpt.LJFF(applicationContext, R.string.__res_0x7f11b515, true, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, null, new ALambdaS938S0100000_1(applicationContext, 10));
                    }
                }
            });
            C1017570cTg.LIZ(ActionType.SHOW_TOAST, networkState, map);
            return true;
        }
    }

    @Override // X.InterfaceC1017540cTd
    public final synchronized void LIZ() {
        LIZJ();
    }

    public final synchronized void LJ() {
        Integer numValueOf;
        if (this.LJ != null) {
            return;
        }
        if (this.LIZJ == null) {
            return;
        }
        C0UDL c0udl = this.LIZIZ;
        if (c0udl != null) {
            numValueOf = Integer.valueOf(c0udl.hashCode());
        } else {
            numValueOf = null;
        }
        C980360bVf c980360bVf = new C980360bVf();
        int i = C011M.LIZIZ;
        c980360bVf.LIZIZ(C011M.LIZ, new ALambdaS500S0200000_27(this, numValueOf, 21));
        this.LJ = c980360bVf;
    }

    public final synchronized void LIZLLL() {
        Unit unit;
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.net5.fet2.fet6", "trsnotiffetfenonet1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (!this.LJFF.LIZ(true)) {
            return;
        }
        if (!C1234120i6x.LIZ() && !C1234120i6x.LIZIZ()) {
            return;
        }
        NetworkState networkState = this.LIZJ;
        if (networkState != null) {
            networkState.toString();
            int i = C1017550cTe.LIZ[networkState.ordinal()];
            if (i != 1 && i != 2) {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (this.LJFF.LIZJ(this.LIZJ, this.LIZLLL)) {
                    LJ();
                }
            } else {
                this.LJFF.LIZJ(this.LIZJ, this.LIZLLL);
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        Result.m1866constructorimpl(unit);
    }

    public final synchronized void LIZJ() {
        ((ArrayList) this.LIZ).size();
        try {
            this.LJFF.LIZIZ(this.LJI);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.net5.fet2.fet6", "rel", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        try {
            this.LIZIZ = null;
            this.LIZLLL = null;
            this.LIZJ = null;
            FeedNetworkStateManager.LIZ.getClass();
            if (C1155400g3z.LIZ()) {
                ThreadUtils.runOnUiThread(new RunnableC1234070i6s(null));
            }
            C980360bVf c980360bVf = this.LJ;
            if (c980360bVf != null) {
                c980360bVf.LIZ();
            }
            this.LJ = null;
            Iterator it = ((ArrayList) this.LIZ).iterator();
            while (it.hasNext()) {
                ((C0UDL) it.next()).destroy();
            }
            ((ArrayList) this.LIZ).clear();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.net5.fet2.fet6", "rel", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
    }

    @Override // X.InterfaceC1017540cTd
    public final synchronized void LIZIZ(AbsRequestDetectInterceptor requestDetectInterceptor, NetworkState networkState, HashMap detailMap) {
        Intrinsics.checkNotNullParameter(requestDetectInterceptor, "requestDetectInterceptor");
        Intrinsics.checkNotNullParameter(networkState, "networkState");
        Intrinsics.checkNotNullParameter(detailMap, "detailMap");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("netDetectCallBack. detectNetworkState:");
        sb.append(networkState);
        sb.append('.');
        StringBuilderCache.release(sb);
        if (Intrinsics.areEqual(this.LIZIZ, requestDetectInterceptor) && this.LIZJ == null) {
            this.LIZJ = networkState;
            FeedNetworkStateManager.LIZ.getClass();
            if (C1155400g3z.LIZ()) {
                ThreadUtils.runOnUiThread(new RunnableC1234070i6s(networkState));
            }
            this.LIZLLL = detailMap;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("netDetectCallBack. record detectNetworkState:");
            sb2.append(this.LIZJ);
            sb2.append('.');
            StringBuilderCache.release(sb2);
            if (C1234120i6x.LIZIZ() || C1234120i6x.LIZ()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("netDetectCallBack. isInFirstOrLastFeed , show notify now. detectNetworkState:");
                sb3.append(this.LIZJ);
                sb3.append('.');
                StringBuilderCache.release(sb3);
                LIZLLL();
            }
        }
    }
}

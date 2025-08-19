package com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.paneltask;

import X.C0FUU;
import X.C389800F9z;
import X.C395010FUa;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.toast.PopupToast;
import com.im.infra.utils.IMExtKt;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class CommonSubscribePanelTask {
    public final String LIZ;
    public final C0FUU LIZIZ;
    public Status LIZJ;
    public PopupToast LIZLLL;
    public final Lazy LJ;
    public Disposable LJFF;
    public WeakReference<FragmentActivity> LJI;
    public C395010FUa LJII;
    public final Lazy LJIIIIZZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Status {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Status[] $VALUES;
        public static final Status CANCELED;
        public static final Status IDLE;
        public static final Status RUNNING;
        public final int value;

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }

        static {
            Status status = new Status("IDLE", 0, 0);
            IDLE = status;
            Status status2 = new Status("RUNNING", 1, 10);
            RUNNING = status2;
            Status status3 = new Status("CANCELED", 2, 20);
            CANCELED = status3;
            Status[] statusArr = {status, status2, status3};
            $VALUES = statusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(statusArr);
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public Status(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public final boolean LIZIZ() {
        if (this.LIZJ == Status.CANCELED) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ() {
        C395010FUa c395010FUa;
        if (!LIZIZ() || (c395010FUa = this.LJII) == null || !c395010FUa.LIZLLL) {
            return false;
        }
        return true;
    }

    public final void LJ(Function1<? super C395010FUa, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        ((List) this.LJ.getValue()).add(block);
    }

    public final void LIZ(Integer num, String str) {
        CommonSubscribePanelTask commonSubscribePanelTask = CommonSubscribePanelTaskManager.LIZ;
        CommonSubscribePanelTaskManager.LIZ(this.LIZ, new C395010FUa(num, str, Integer.valueOf(hashCode()), false, null, 24));
    }

    public final void LJFF(int i, String str) {
        if (LIZIZ()) {
            return;
        }
        PopupToast popupToast = this.LIZLLL;
        if (popupToast != null) {
            popupToast.dismiss();
        }
        this.LIZLLL = null;
        LIZ(Integer.valueOf(i), str);
    }

    public CommonSubscribePanelTask(String popId, C0FUU panelConfig) {
        Intrinsics.checkNotNullParameter(popId, "popId");
        Intrinsics.checkNotNullParameter(panelConfig, "panelConfig");
        this.LIZ = popId;
        this.LIZIZ = panelConfig;
        this.LIZJ = Status.IDLE;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(168));
        this.LJIIIIZZ = IMExtKt.LJIIIZ(new ALambdaS839S0100000_8(this, 137));
    }

    public static void LIZLLL(int i, int i2, String str, C0FUU c0fuu) {
        long jLongValue;
        Long l = c0fuu.LJFF;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        C389800F9z.LIZIZ(i, SystemClock.elapsedRealtime() - jLongValue, i2, str, c0fuu.LIZ, c0fuu.LIZIZ);
    }
}

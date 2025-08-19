package com.bytedance.android.xr.xrsdk_api.base.notification;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class NotificationWidget {
    public static final /* synthetic */ int f = 0;
    public final String a;
    public Function1<? super Boolean, Unit> b;
    public Function0<Boolean> c;
    public Function0<Boolean> d;
    public long e;

    public abstract View LIZJ();

    public abstract int LJ();

    public abstract boolean LJFF();

    public abstract void LJI();

    public abstract boolean LJII();

    public abstract void LJIIIIZZ();

    public abstract void LJIIIZ();

    public abstract void onShow();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class NotificationBlockPolicy {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ NotificationBlockPolicy[] $VALUES;
        public static final NotificationBlockPolicy POLICY_SKIP;
        public static final NotificationBlockPolicy POLICY_WAIT;
        public int value;

        public static EnumEntries<NotificationBlockPolicy> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static NotificationBlockPolicy[] values() {
            return (NotificationBlockPolicy[]) $VALUES.clone();
        }

        static {
            NotificationBlockPolicy notificationBlockPolicy = new NotificationBlockPolicy("POLICY_WAIT", 0, 0);
            POLICY_WAIT = notificationBlockPolicy;
            NotificationBlockPolicy notificationBlockPolicy2 = new NotificationBlockPolicy("POLICY_SKIP", 1, 1);
            POLICY_SKIP = notificationBlockPolicy2;
            NotificationBlockPolicy[] notificationBlockPolicyArr = {notificationBlockPolicy, notificationBlockPolicy2};
            $VALUES = notificationBlockPolicyArr;
            $ENTRIES = EnumEntriesKt.enumEntries(notificationBlockPolicyArr);
        }

        public final void setValue(int i) {
            this.value = i;
        }

        public static NotificationBlockPolicy valueOf(String str) {
            return (NotificationBlockPolicy) Enum.valueOf(NotificationBlockPolicy.class, str);
        }

        public NotificationBlockPolicy(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class NotificationDisPlayPriority {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ NotificationDisPlayPriority[] $VALUES;
        public static final NotificationDisPlayPriority PRIORITY_FIRST;
        public static final NotificationDisPlayPriority PRIORITY_FIVETH;
        public static final NotificationDisPlayPriority PRIORITY_FOURTH;
        public static final NotificationDisPlayPriority PRIORITY_LAST;
        public static final NotificationDisPlayPriority PRIORITY_SECOND;
        public static final NotificationDisPlayPriority PRIORITY_THIRD;
        public int value;

        public static EnumEntries<NotificationDisPlayPriority> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static NotificationDisPlayPriority[] values() {
            return (NotificationDisPlayPriority[]) $VALUES.clone();
        }

        static {
            NotificationDisPlayPriority notificationDisPlayPriority = new NotificationDisPlayPriority("PRIORITY_LAST", 0, 0);
            PRIORITY_LAST = notificationDisPlayPriority;
            NotificationDisPlayPriority notificationDisPlayPriority2 = new NotificationDisPlayPriority("PRIORITY_FIVETH", 1, 1);
            PRIORITY_FIVETH = notificationDisPlayPriority2;
            NotificationDisPlayPriority notificationDisPlayPriority3 = new NotificationDisPlayPriority("PRIORITY_FOURTH", 2, 2);
            PRIORITY_FOURTH = notificationDisPlayPriority3;
            NotificationDisPlayPriority notificationDisPlayPriority4 = new NotificationDisPlayPriority("PRIORITY_THIRD", 3, 3);
            PRIORITY_THIRD = notificationDisPlayPriority4;
            NotificationDisPlayPriority notificationDisPlayPriority5 = new NotificationDisPlayPriority("PRIORITY_SECOND", 4, 4);
            PRIORITY_SECOND = notificationDisPlayPriority5;
            NotificationDisPlayPriority notificationDisPlayPriority6 = new NotificationDisPlayPriority("PRIORITY_FIRST", 5, 5);
            PRIORITY_FIRST = notificationDisPlayPriority6;
            NotificationDisPlayPriority[] notificationDisPlayPriorityArr = {notificationDisPlayPriority, notificationDisPlayPriority2, notificationDisPlayPriority3, notificationDisPlayPriority4, notificationDisPlayPriority5, notificationDisPlayPriority6};
            $VALUES = notificationDisPlayPriorityArr;
            $ENTRIES = EnumEntriesKt.enumEntries(notificationDisPlayPriorityArr);
        }

        public final void setValue(int i) {
            this.value = i;
        }

        public static NotificationDisPlayPriority valueOf(String str) {
            return (NotificationDisPlayPriority) Enum.valueOf(NotificationDisPlayPriority.class, str);
        }

        public NotificationDisPlayPriority(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public long LIZLLL() {
        return this.e;
    }

    public final boolean isShowing() {
        Function0<Boolean> function0 = this.c;
        if (function0 != null) {
            return function0.invoke().booleanValue();
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NotificationWidget{");
        sb.append(this.a);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void LJIIJ(long j) {
        this.e = j;
    }

    public NotificationWidget(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        this.a = token;
        this.e = 5000L;
    }

    public final void LIZIZ(boolean z) {
        Function1<? super Boolean, Unit> function1 = this.b;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z));
        }
    }
}

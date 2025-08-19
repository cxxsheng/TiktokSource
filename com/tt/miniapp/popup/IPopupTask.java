package com.tt.miniapp.popup;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public interface IPopupTask extends Comparable<IPopupTask> {
    public static final Const Const = Const.$$INSTANCE;

    void bindServiceListener(OnPopupTaskDismissListener onPopupTaskDismissListener);

    int compareTo(IPopupTask iPopupTask);

    boolean getFirstShow();

    int getPriority();

    long getTimestamp();

    boolean isShowing();

    void onHide();

    void onShow();

    void setFirstShow(boolean z);

    void setTimestamp(long j);

    public static final class Const {
        public static final /* synthetic */ Const $$INSTANCE = new Const();
        public static final int PRIORITY_ANTI;
        public static final int PRIORITY_LIVE;
        public static final int PRIORITY_LIVE_EXIT;
        public static int PRIORITY_LOW;
        public static final int PRIORITY_MENU;
        public static final int PRIORITY_REENTER;
        public static final int PRIORITY_TOP;

        public final int getPRIORITY_ANTI() {
            return PRIORITY_ANTI;
        }

        public final int getPRIORITY_LIVE() {
            return PRIORITY_LIVE;
        }

        public final int getPRIORITY_LIVE_EXIT() {
            return PRIORITY_LIVE_EXIT;
        }

        public final int getPRIORITY_MENU() {
            return PRIORITY_MENU;
        }

        public final int getPRIORITY_REENTER() {
            return PRIORITY_REENTER;
        }

        public final int getPRIORITY_TOP() {
            return PRIORITY_TOP;
        }

        static {
            int i = PRIORITY_LOW;
            int i2 = i + 1;
            PRIORITY_MENU = i;
            int i3 = i2 + 1;
            PRIORITY_LIVE = i2;
            int i4 = i3 + 1;
            PRIORITY_ANTI = i3;
            int i5 = i4 + 1;
            PRIORITY_REENTER = i4;
            int i6 = i5 + 1;
            PRIORITY_LIVE_EXIT = i5;
            PRIORITY_LOW = i6 + 1;
            PRIORITY_TOP = i6;
        }
    }

    public static final class DefaultImpls {
        public static int compareTo(IPopupTask iPopupTask, IPopupTask other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (iPopupTask.getPriority() != other.getPriority()) {
                return other.getPriority() - iPopupTask.getPriority();
            }
            return (int) (iPopupTask.getTimestamp() - other.getTimestamp());
        }
    }
}

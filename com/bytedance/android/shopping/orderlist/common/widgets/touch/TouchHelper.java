package com.bytedance.android.shopping.orderlist.common.widgets.touch;

import X.C0E2J;
import X.C0E2L;
import X.C0E2O;
import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import kotlin.Lazy;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class TouchHelper {
    public final Context LIZ;
    public C0E2J LIZIZ;
    public C0E2O LIZJ;
    public TouchIntent LIZLLL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TouchIntent {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TouchIntent[] $VALUES;
        public static final TouchIntent DOWN_STATE;
        public static final TouchIntent H_MOVING_LEFT;
        public static final TouchIntent H_MOVING_RIGHT;
        public static final TouchIntent NONE;
        public static final TouchIntent V_MOVING_DOWN;
        public static final TouchIntent V_MOVING_UP;

        public static EnumEntries<TouchIntent> getEntries() {
            return $ENTRIES;
        }

        public static TouchIntent[] values() {
            return (TouchIntent[]) $VALUES.clone();
        }

        static {
            TouchIntent touchIntent = new TouchIntent("NONE", 0);
            NONE = touchIntent;
            TouchIntent touchIntent2 = new TouchIntent("DOWN_STATE", 1);
            DOWN_STATE = touchIntent2;
            TouchIntent touchIntent3 = new TouchIntent("H_MOVING_LEFT", 2);
            H_MOVING_LEFT = touchIntent3;
            TouchIntent touchIntent4 = new TouchIntent("H_MOVING_RIGHT", 3);
            H_MOVING_RIGHT = touchIntent4;
            TouchIntent touchIntent5 = new TouchIntent("V_MOVING_DOWN", 4);
            V_MOVING_DOWN = touchIntent5;
            TouchIntent touchIntent6 = new TouchIntent("V_MOVING_UP", 5);
            V_MOVING_UP = touchIntent6;
            TouchIntent[] touchIntentArr = {touchIntent, touchIntent2, touchIntent3, touchIntent4, touchIntent5, touchIntent6};
            $VALUES = touchIntentArr;
            $ENTRIES = EnumEntriesKt.enumEntries(touchIntentArr);
        }

        public static TouchIntent valueOf(String str) {
            return (TouchIntent) Enum.valueOf(TouchIntent.class, str);
        }

        public TouchIntent(String str, int i) {
        }
    }

    public TouchHelper(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = new C0E2J(context);
        this.LIZJ = new C0E2O();
        this.LIZLLL = TouchIntent.NONE;
    }

    public final void LIZ(MotionEvent event, C0E2L c0e2l) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 0) {
            this.LIZIZ = new C0E2J(this.LIZ);
            this.LIZJ = new C0E2O();
            this.LIZLLL = TouchIntent.NONE;
        }
        if (event.getAction() == 0) {
            C0E2J c0e2j = this.LIZIZ;
            c0e2j.getClass();
            c0e2j.LIZIZ = event.getRawX();
            c0e2j.LIZJ = event.getRawY();
            C0E2O c0e2o = this.LIZJ;
            c0e2o.getClass();
            c0e2o.LIZJ = event.getRawX();
            c0e2o.LIZLLL = event.getRawY();
        } else if (event.getAction() == 2) {
            C0E2J c0e2j2 = this.LIZIZ;
            c0e2j2.getClass();
            c0e2j2.LIZLLL = event.getRawX();
            c0e2j2.LJ = event.getRawY();
            C0E2O c0e2o2 = this.LIZJ;
            c0e2o2.getClass();
            c0e2o2.LIZ = c0e2o2.LIZJ;
            c0e2o2.LIZIZ = c0e2o2.LIZLLL;
            c0e2o2.LIZJ = event.getRawX();
            c0e2o2.LIZLLL = event.getRawY();
        }
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        return;
                    }
                } else {
                    TouchIntent touchIntent = this.LIZLLL;
                    TouchIntent touchIntent2 = TouchIntent.DOWN_STATE;
                    if (touchIntent == touchIntent2) {
                        Lazy lazy = OrderCommonLog.LIZ;
                        OrderCommonLog.LIZ("TouchHelper", new ALambdaS838S0100000_7(this, 809));
                        if (this.LIZIZ.LIZ()) {
                            C0E2J c0e2j3 = this.LIZIZ;
                            if (c0e2j3.LIZ() && c0e2j3.LIZLLL < c0e2j3.LIZIZ) {
                                this.LIZLLL = TouchIntent.H_MOVING_LEFT;
                                if (c0e2l == null) {
                                    return;
                                }
                                c0e2l.LIZLLL(this.LIZIZ, this.LIZJ);
                                return;
                            }
                            this.LIZLLL = TouchIntent.H_MOVING_RIGHT;
                            if (c0e2l == null) {
                                return;
                            }
                            c0e2l.LJI(this.LIZIZ, this.LIZJ);
                            return;
                        }
                        if (this.LIZIZ.LIZIZ()) {
                            C0E2J c0e2j4 = this.LIZIZ;
                            if (c0e2j4.LIZIZ() && c0e2j4.LJ > c0e2j4.LIZJ) {
                                this.LIZLLL = TouchIntent.V_MOVING_DOWN;
                                if (c0e2l == null) {
                                    return;
                                }
                                c0e2l.LIZ(this.LIZIZ, this.LIZJ);
                                return;
                            }
                            this.LIZLLL = TouchIntent.V_MOVING_UP;
                            if (c0e2l == null) {
                                return;
                            }
                            c0e2l.LJ(this.LIZIZ, this.LIZJ);
                            return;
                        }
                        this.LIZLLL = touchIntent2;
                        if (c0e2l == null) {
                            return;
                        }
                        c0e2l.LJFF();
                        return;
                    }
                    TouchIntent touchIntent3 = TouchIntent.H_MOVING_LEFT;
                    if (touchIntent != touchIntent3 && touchIntent != TouchIntent.H_MOVING_RIGHT) {
                        TouchIntent touchIntent4 = TouchIntent.V_MOVING_DOWN;
                        if (touchIntent != touchIntent4 && touchIntent != TouchIntent.V_MOVING_UP) {
                            return;
                        }
                        C0E2O c0e2o3 = this.LIZJ;
                        if (c0e2o3.LIZLLL > c0e2o3.LIZIZ) {
                            this.LIZLLL = touchIntent4;
                            if (c0e2l == null) {
                                return;
                            }
                            c0e2l.LIZ(this.LIZIZ, c0e2o3);
                            return;
                        }
                        this.LIZLLL = TouchIntent.V_MOVING_UP;
                        if (c0e2l == null) {
                            return;
                        }
                        c0e2l.LJ(this.LIZIZ, c0e2o3);
                        return;
                    }
                    C0E2O c0e2o4 = this.LIZJ;
                    if (c0e2o4.LIZJ < c0e2o4.LIZ) {
                        this.LIZLLL = touchIntent3;
                        if (c0e2l == null) {
                            return;
                        }
                        c0e2l.LIZLLL(this.LIZIZ, c0e2o4);
                        return;
                    }
                    this.LIZLLL = TouchIntent.H_MOVING_RIGHT;
                    if (c0e2l == null) {
                        return;
                    }
                    c0e2l.LJI(this.LIZIZ, c0e2o4);
                    return;
                }
            }
            TouchIntent touchIntent5 = this.LIZLLL;
            if (touchIntent5 == TouchIntent.DOWN_STATE) {
                this.LIZLLL = TouchIntent.NONE;
                if (event.getAction() == 1) {
                    if (c0e2l == null) {
                        return;
                    }
                    c0e2l.onClick();
                    return;
                } else {
                    if (c0e2l == null) {
                        return;
                    }
                    c0e2l.onCancel();
                    return;
                }
            }
            if (touchIntent5 != TouchIntent.H_MOVING_LEFT && touchIntent5 != TouchIntent.H_MOVING_RIGHT) {
                if (touchIntent5 != TouchIntent.V_MOVING_UP && touchIntent5 != TouchIntent.V_MOVING_DOWN) {
                    return;
                }
                this.LIZLLL = TouchIntent.NONE;
                if (c0e2l == null) {
                    return;
                }
                c0e2l.LIZIZ(this.LIZIZ, this.LIZJ);
                return;
            }
            this.LIZLLL = TouchIntent.NONE;
            if (c0e2l == null) {
                return;
            }
            c0e2l.LIZJ(this.LIZIZ, this.LIZJ);
            return;
        }
        this.LIZLLL = TouchIntent.DOWN_STATE;
        if (c0e2l == null) {
            return;
        }
        c0e2l.LJFF();
    }
}

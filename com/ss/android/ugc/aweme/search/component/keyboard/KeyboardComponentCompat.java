package com.ss.android.ugc.aweme.search.component.keyboard;

import X.C1163320gGl;
import X.HandlerC1170160gRn;
import android.graphics.Rect;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.view.ViewTreeObserver;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.common.live_data.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchKeyboardSizeChangeAdaptSettings;
import com.ss.android.ugc.aweme.search.component.keyboard.KeyboardComponentCompat;
import com.ss.android.ugc.aweme.search.component.keyboard.KeyboardState;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class KeyboardComponentCompat {
    public final KeyboardCompatImpl LIZ;

    public static final class KeyboardCompatImpl implements ViewTreeObserver.OnGlobalLayoutListener {
        public final FragmentActivity a;
        public boolean b;
        public boolean c;
        public boolean d;
        public final NextLiveData<Integer> e;
        public final NextLiveData<Integer> f;
        public final NextLiveData<Integer> g;
        public final NextLiveData<C1163320gGl> h;
        public final NextLiveData<KeyboardState> i;
        public final Lazy j;
        public final int k;
        public final float l;

        /* renamed from: m, reason: collision with root package name */
        public final Rect f12080m;
        public int n;
        public int o;
        public boolean p;
        public final HandlerC1170160gRn q;
        public final int r;
        public final int s;

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            boolean z;
            int i;
            if (!this.b && !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_hasWindowFocus(this.a)) {
                return;
            }
            this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.a.getWindow()).getRootView().getHeight();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.a.getWindow()), this.f12080m);
            boolean z2 = true;
            if (this.f12080m.bottom < this.n * this.l) {
                z = true;
            } else {
                z = false;
            }
            this.p = z;
            if (((Boolean) SearchKeyboardSizeChangeAdaptSettings.LIZ.getValue()).booleanValue() && (i = this.a.getResources().getConfiguration().orientation) != this.o) {
                QmiHandler.removeMessages2(this.q, this.s);
                if (this.c) {
                    if (this.p) {
                        this.o = i;
                    } else {
                        LIZ(this.k, i);
                    }
                } else {
                    this.o = i;
                    z2 = this.p;
                }
            } else {
                z2 = this.p;
            }
            LIZIZ(z2);
        }

        public final void LIZJ(int i) {
            Message messageObtainMessage = obtainMessage(this.r);
            Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
            messageObtainMessage.arg1 = i;
            QmiHandler.removeMessages2(this.q, this.r);
            sendMessageDelayed(messageObtainMessage, 0L);
        }

        public KeyboardCompatImpl(FragmentActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.a = activity;
            this.e = new NextLiveData<>();
            this.f = new NextLiveData<>();
            this.g = new NextLiveData<>();
            this.h = new NextLiveData<>();
            this.i = new NextLiveData<>();
            this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(550));
            this.k = 5;
            this.l = 0.83f;
            this.f12080m = new Rect();
            this.o = activity.getResources().getConfiguration().orientation;
            final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0gRn
                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        LJI(message);
                    } finally {
                        StackCarrier.restore();
                    }
                }

                public final void LJI(Message msg) {
                    int i;
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    int i2 = msg.what;
                    KeyboardComponentCompat.KeyboardCompatImpl keyboardCompatImpl = this.r;
                    if (i2 == keyboardCompatImpl.r) {
                        if (Build.VERSION.SDK_INT >= 30 && keyboardCompatImpl.d && (i = msg.arg1) > 0) {
                            keyboardCompatImpl.LIZJ(i - 1);
                            return;
                        }
                        keyboardCompatImpl.d = false;
                        if (keyboardCompatImpl.c) {
                            KeyboardState value = keyboardCompatImpl.i.getValue();
                            KeyboardState keyboardState = KeyboardState.SHOW;
                            if (value != keyboardState) {
                                this.r.i.setValue(keyboardState);
                            }
                            this.r.b = true;
                        } else {
                            KeyboardState value2 = keyboardCompatImpl.i.getValue();
                            KeyboardState keyboardState2 = KeyboardState.HIDE;
                            if (value2 != keyboardState2) {
                                this.r.i.setValue(keyboardState2);
                            }
                        }
                        KeyboardComponentCompat.KeyboardCompatImpl keyboardCompatImpl2 = this.r;
                        WindowInsetsCompat rootWindowInsets = ViewCompat.getRootWindowInsets(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(keyboardCompatImpl2.a.getWindow()));
                        if (rootWindowInsets != null && rootWindowInsets.isVisible(WindowInsetsCompat.Type.ime())) {
                            keyboardCompatImpl2.b = true;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("keyboardState: ");
                        sb.append(this.r.i.getValue());
                        String msg2 = StringBuilderCache.release(sb);
                        Intrinsics.checkNotNullParameter(msg2, "msg");
                        C1181120gjT.LIZ("search_keyboard", msg2);
                        return;
                    }
                    if (i2 == keyboardCompatImpl.s) {
                        int i3 = msg.arg1;
                        if (i3 > 0) {
                            keyboardCompatImpl.LIZ(i3 - 1, msg.arg2);
                            return;
                        }
                        boolean z = keyboardCompatImpl.p;
                        if (z != keyboardCompatImpl.c) {
                            keyboardCompatImpl.o = msg.arg2;
                            keyboardCompatImpl.LIZIZ(z);
                        }
                    }
                }
            };
            QmiHandler.setName2(transmitHandler, "KeyboardComponentCompat$KeyboardCompatImpl_<init>");
            this.q = (HandlerC1170160gRn) transmitHandler;
            this.r = 1;
            this.s = 2;
        }

        public final void LIZIZ(boolean z) {
            if (z) {
                int i = this.f12080m.bottom;
                Integer value = this.e.getValue();
                if (value == null || i != value.intValue()) {
                    this.e.setValue(Integer.valueOf(i));
                }
                int i2 = this.n - i;
                Integer value2 = this.g.getValue();
                if (value2 == null || i2 != value2.intValue()) {
                    this.g.setValue(Integer.valueOf(i2));
                }
                if (!this.c) {
                    this.c = true;
                    LIZJ(this.k);
                    return;
                }
                return;
            }
            if (!this.c) {
                return;
            }
            this.c = false;
            LIZJ(this.k);
        }

        public final void LIZ(int i, int i2) {
            Message messageObtainMessage = obtainMessage(this.s);
            Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
            messageObtainMessage.arg1 = i;
            messageObtainMessage.arg2 = i2;
            QmiHandler.removeMessages2(this.q, this.s);
            sendMessageDelayed(messageObtainMessage, 30L);
        }
    }

    public KeyboardComponentCompat(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = new KeyboardCompatImpl(activity);
    }
}

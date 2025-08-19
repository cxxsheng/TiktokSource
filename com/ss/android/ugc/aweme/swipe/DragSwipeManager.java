package com.ss.android.ugc.aweme.swipe;

import X.C1212030hXK;
import X.C1227650hwW;
import X.C1227850hwq;
import X.C1I11;
import X.C788130Up6;
import X.InterfaceC1227810hwm;
import X.InterfaceC1296500jjZ;
import X.InterfaceC1297170jke;
import android.R;
import android.app.Activity;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.HpBugFixRePostCreateErrorExp;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.swipe.DragSwipeManager;
import com.ss.android.ugc.aweme.swipe.ISwipeBackListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class DragSwipeManager implements InterfaceC1296500jjZ {
    public final FragmentActivity LIZ;
    public final DragSwipeType LIZIZ;
    public final String LIZJ;
    public final Lazy LIZLLL;
    public boolean LJ;
    public C1I11 LJFF;
    public ISwipeBackListener.SwipeState LJI;
    public String LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;

    @Override // X.InterfaceC1296500jjZ
    public final void onBackPressed() {
    }

    @Override // X.InterfaceC1296500jjZ
    public final void onDestroy() {
    }

    @Override // X.InterfaceC1296500jjZ
    public final ISwipeBackListener.SwipeState LIZ() {
        return this.LJI;
    }

    @Override // X.InterfaceC1296500jjZ
    public final void LIZLLL() {
        LJ().Ud1(!this.LJ);
    }

    public final InterfaceC1227810hwm LJ() {
        return (InterfaceC1227810hwm) this.LIZLLL.getValue();
    }

    @Override // X.InterfaceC1296500jjZ
    public final void LIZJ() {
        ViewGroup viewGroup;
        int resourceId;
        TypedArray typedArrayObtainStyledAttributes;
        if (((Boolean) HpBugFixRePostCreateErrorExp.LIZ.getValue()).booleanValue()) {
            if (this.LJIIIIZZ) {
                return;
            } else {
                this.LJIIIIZZ = true;
            }
        }
        Window window = this.LIZ.getWindow();
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        if (window != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewGroup) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                Resources.Theme theme = this.LIZ.getTheme();
                if (theme != null && (typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(new int[]{R.attr.windowBackground})) != null) {
                    resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
                    typedArrayObtainStyledAttributes.recycle();
                } else {
                    resourceId = 0;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackgroundResource(resourceId);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                viewGroup.addView(LJ().oD0(this.LIZ, this.LIZJ, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt), 0, new ViewGroup.LayoutParams(-1, -1));
            }
        }
    }

    @Override // X.InterfaceC1296500jjZ
    public final void onCreate() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        ColorDrawable colorDrawable = new ColorDrawable(0);
        this.LIZ.getWindow().setBackgroundDrawable(colorDrawable);
        Window window = this.LIZ.getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setBackground(colorDrawable);
        }
        LJ().lD(new ISwipeBackListener() { // from class: X.0hwj
            @Override // com.ss.android.ugc.aweme.swipe.ISwipeBackListener
            public final void LIZJ(float f) {
            }

            @Override // com.ss.android.ugc.aweme.swipe.ISwipeBackListener
            public final boolean LIZIZ(MotionEvent ev) {
                Intrinsics.checkNotNullParameter(ev, "ev");
                return false;
            }

            @Override // com.ss.android.ugc.aweme.swipe.ISwipeBackListener
            public final void LIZ(ISwipeBackListener.SwipeState state) {
                Intrinsics.checkNotNullParameter(state, "state");
                this.LIZ.LJI = state;
                C1AS4 c1as4 = C1AS4.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSwipeStateChange: ");
                sb.append(state);
                c1as4.LIZLLL("DragSwipeManager", StringBuilderCache.release(sb));
            }
        });
        if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice() || IPadCommonServiceDelegate.INSTANCE.isPad()) {
            FragmentActivity fragmentActivity = this.LIZ;
            C1227850hwq c1227850hwq = new C1227850hwq((View) null);
            c1227850hwq.LIZIZ = 3;
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            InterfaceC1297170jke interfaceC1297170jke = new InterfaceC1297170jke() { // from class: X.0hwo
                @Override // X.InterfaceC1297170jke
                public final void onChange(C1I11 windowSizeUpdate) {
                    Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                    DragSwipeManager dragSwipeManager = this.LIZ;
                    if (dragSwipeManager.LJFF != null) {
                        dragSwipeManager.LJ = true;
                    }
                    dragSwipeManager.LJFF = windowSizeUpdate;
                }
            };
            duxWindowAdaptManager.getClass();
            final Observer observerLJ = DuxWindowAdaptManager.LJ(c1227850hwq, true, interfaceC1297170jke);
            fragmentActivity.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0MEh
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    DuxWindowAdaptManager duxWindowAdaptManager2 = DuxWindowAdaptManager.INSTANCE;
                    Observer<C1I11> observer = observerLJ;
                    duxWindowAdaptManager2.getClass();
                    DuxWindowAdaptManager.LJIJJ(observer);
                }
            });
        }
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        InterfaceC1227810hwm interfaceC1227810hwmLJ = LJ();
        FragmentActivity fragmentActivity2 = this.LIZ;
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC1227810hwm.class, interfaceC1227810hwmLJ, fragmentActivity2);
        Activity activityLIZ = C1212030hXK.LIZ(this.LIZ);
        if (activityLIZ != null) {
            String simpleName = activityLIZ.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            this.LJII = simpleName;
            new WeakReference(activityLIZ);
        }
    }

    @Override // X.InterfaceC1296500jjZ
    public final void onWindowFocusChanged(boolean z) {
        if (this.LJIIIZ && z) {
            this.LJIIIZ = false;
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0hwn
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DragSwipeManager.LJFF(this.a.LIZ);
                }
            });
        }
    }

    @Override // X.InterfaceC1296500jjZ
    public final void LIZIZ(QuitType quitType) {
        Intrinsics.checkNotNullParameter(quitType, "quitType");
        String str = this.LJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ.getClass().getSimpleName());
        sb.append('_');
        sb.append(this.LIZJ);
        C1227650hwW.LIZ(str, StringBuilderCache.release(sb), this.LIZIZ, quitType, LJ().getTouchPair());
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(android.app.Activity r12) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.swipe.DragSwipeManager.LJFF(android.app.Activity):void");
    }

    public DragSwipeManager(FragmentActivity activity, DragSwipeType dragSwipeType, String enterFrom) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(dragSwipeType, "dragSwipeType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = activity;
        this.LIZIZ = dragSwipeType;
        this.LIZJ = enterFrom;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS857S0100000_26(this, 1170));
        this.LJI = ISwipeBackListener.SwipeState.IDLE;
        this.LJII = "";
        this.LJIIIZ = true;
    }
}

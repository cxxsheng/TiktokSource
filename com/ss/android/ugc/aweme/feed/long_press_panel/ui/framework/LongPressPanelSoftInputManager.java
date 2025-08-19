package com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework;

import X.C0CX6;
import X.C1091630eP8;
import X.C514020Jz3;
import X.InterfaceC840870Wry;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.util.KeyboardUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelContext;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelViewModel;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.MaxHeightRelativeLayout;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelSoftInputManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class LongPressPanelSoftInputManager {
    public static final int LJI = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final LongPressPanelContext LIZ;
    public final MaxHeightRelativeLayout LIZIZ;
    public final View LIZJ;
    public final LinearLayout LIZLLL;
    public int LJ;
    public final C1091630eP8 LJFF;

    /* renamed from: com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelSoftInputManager$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<C0CX6, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, LongPressPanelSoftInputManager.class, "onInputParamsChange", "onInputParamsChange(Lcom/ss/android/ugc/aweme/feed/long_press_panel/model/LongPressPanelInputParams;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C0CX6 c0cx6) {
            invoke2(c0cx6);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C0CX6 p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            LongPressPanelSoftInputManager longPressPanelSoftInputManager = (LongPressPanelSoftInputManager) this.receiver;
            if (longPressPanelSoftInputManager.LJ == 0) {
                longPressPanelSoftInputManager.LJ = longPressPanelSoftInputManager.LIZIZ.getMeasuredHeight();
            }
            p0.getClass();
        }
    }

    public final void LIZ(int i) {
        if (this.LIZLLL.getLayoutParams().height != i) {
            this.LIZLLL.getLayoutParams().height = i;
        }
        if (this.LIZIZ.getLayoutParams().height != i) {
            this.LIZIZ.getLayoutParams().height = i;
            this.LIZIZ.setMaxHeight(i);
            this.LIZIZ.requestLayout();
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0eP8] */
    public LongPressPanelSoftInputManager(LongPressPanelContext panelContext) {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<C0CX6> mutableLiveData2;
        Intrinsics.checkNotNullParameter(panelContext, "panelContext");
        this.LIZ = panelContext;
        View view = panelContext.LIZ;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.long_press_panel.ui.MaxHeightRelativeLayout");
        MaxHeightRelativeLayout maxHeightRelativeLayout = (MaxHeightRelativeLayout) view;
        this.LIZIZ = maxHeightRelativeLayout;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(maxHeightRelativeLayout, R.id.p3b);
        this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(maxHeightRelativeLayout, R.id.p3n);
        this.LIZLLL = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(maxHeightRelativeLayout, R.id.p3m);
        this.LJFF = new InterfaceC840870Wry() { // from class: X.0eP8
            @Override // X.InterfaceC840870Wry
            public final void LIZ(int i) {
                boolean z;
                MutableLiveData<Boolean> mutableLiveData3;
                if (i > LongPressPanelSoftInputManager.LJI) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.LIZ.LIZLLL.getVisibility() != 0) {
                    return;
                }
                if (z) {
                    LongPressPanelSoftInputManager longPressPanelSoftInputManager = this.LIZ;
                    longPressPanelSoftInputManager.getClass();
                    longPressPanelSoftInputManager.LIZ(0);
                } else {
                    this.LIZ.getClass();
                    LongPressPanelSoftInputManager longPressPanelSoftInputManager2 = this.LIZ;
                    longPressPanelSoftInputManager2.getClass();
                    longPressPanelSoftInputManager2.LIZ(0);
                }
                LongPressPanelViewModel longPressPanelViewModelLIZLLL = this.LIZ.LIZ.LIZLLL();
                if (longPressPanelViewModelLIZLLL != null && (mutableLiveData3 = longPressPanelViewModelLIZLLL.q) != null) {
                    mutableLiveData3.setValue(Boolean.valueOf(z));
                }
            }
        };
        KeyboardUtil keyboardUtil = KeyboardUtil.INSTANCE;
        Window window = panelContext.LJI;
        C1091630eP8 c1091630eP8 = this.LJFF;
        keyboardUtil.getClass();
        KeyboardUtil.LIZJ(window, c1091630eP8);
        LongPressPanelViewModel longPressPanelViewModelLIZLLL = panelContext.LIZLLL();
        if (longPressPanelViewModelLIZLLL != null && (mutableLiveData2 = longPressPanelViewModelLIZLLL.p) != null) {
            mutableLiveData2.observe(panelContext.LIZJ(), new C514020Jz3(new AnonymousClass1(this)));
        }
        LongPressPanelViewModel longPressPanelViewModelLIZLLL2 = panelContext.LIZLLL();
        if (longPressPanelViewModelLIZLLL2 != null && (mutableLiveData = longPressPanelViewModelLIZLLL2.d) != null) {
            mutableLiveData.observe(panelContext.LIZJ(), new C514020Jz3(new ALambdaS908S0100000_24(this, 462)));
        }
    }
}

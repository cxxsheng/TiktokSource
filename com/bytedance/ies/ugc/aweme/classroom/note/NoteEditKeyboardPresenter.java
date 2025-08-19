package com.bytedance.ies.ugc.aweme.classroom.note;

import X.AbstractC374180Eez;
import X.C0FTA;
import X.C0X00;
import X.C277590Ana;
import X.C398400Fcx;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.EditText;
import androidx.activity.OnBackPressedCallback;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.NoteEditPageState;
import com.bytedance.ies.ugc.aweme.classroom.ui.view.stikcy.MaxHeightScrollView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.ALambdaS945S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes54.dex */
public final class NoteEditKeyboardPresenter extends NoteEditBasePresenter implements ViewTreeObserver.OnWindowFocusChangeListener, LifecycleEventObserver {
    public C0X00 A;

    /* renamed from: t, reason: collision with root package name */
    public MaxHeightScrollView f7637t;
    public EditText u;
    public Integer z;
    public boolean r = true;
    public boolean s = true;
    public final int v = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final int w = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 42, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final int x = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public Pair<Integer, Integer> y = new Pair<>(0, 0);
    public final C0FTA B = new OnBackPressedCallback() { // from class: X.0FTA
        @Override // androidx.activity.OnBackPressedCallback
        public final void handleOnBackPressed() {
            setEnabled(false);
            this.LIZ.y0();
            try {
                C0XNK.LJII.LJIILIIL("onBackPressed", false, null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.note.NoteEditKeyboardPresenter$backPressedCallback$1", "com_bytedance_ies_ugc_aweme_classroom_note_NoteEditKeyboardPresenter$backPressedCallback$1_com_bytedance_android_replay_business_viewinfo_ViewActionLancet_handleOnBackPressed", "java/lang/Exception", ProfileManager.VERSION);
            }
        }

        {
            super(false);
        }
    };

    public final void z0() {
        NoteContainerDialogFragment noteContainerDialogFragment;
        Fragment fragment = QPresenterKt.getFragment(this);
        Fragment parentFragment = null;
        if (fragment != null) {
            parentFragment = fragment.getParentFragment();
        }
        if ((parentFragment instanceof NoteContainerDialogFragment) && (noteContainerDialogFragment = (NoteContainerDialogFragment) parentFragment) != null) {
            noteContainerDialogFragment.doOnEnterAnimationEnd(new ALambdaS533S0200000_8(noteContainerDialogFragment, this, 13));
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.utils.quickutil.BasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        C0X00 c0x00 = this.A;
        if (c0x00 != null) {
            c0x00.LIZ();
        }
        c0().getLifecycle().removeObserver(this);
        Integer num = this.z;
        if (num != null) {
            int iIntValue = num.intValue();
            Window windowV0 = v0();
            if (windowV0 != null) {
                windowV0.setSoftInputMode(iIntValue);
            }
            this.z = null;
        }
        super.onUnBind();
    }

    public final void y0() {
        C0X00 c0x00;
        EditText editText = this.u;
        if ((editText != null && editText.isFocused()) || ((c0x00 = this.A) != null && c0x00.LJFF)) {
            C398400Fcx.LIZ(this.u);
            x0().ll1(false);
            setEnabled(false);
        }
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        if (z) {
            if (this.s) {
                z0();
                this.s = false;
                return;
            }
            return;
        }
        y0();
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.note.NoteEditBasePresenter, X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        FragmentActivity activity;
        super.s0(qModel);
        this.u = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.sba);
        this.f7637t = (MaxHeightScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.fnr);
        FragmentActivity activity2 = QPresenterKt.getActivity(this);
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(QPresenterKt.getActivity(this).getWindow());
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
        C0X00 c0x00 = new C0X00(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, activity2);
        this.A = c0x00;
        c0x00.LIZLLL.add(new ALambdaS945S0100000_8(this, 15));
        c0().getLifecycle().addObserver(this);
        Fragment fragment = getQContext().getFragment();
        if (fragment != null && (activity = fragment.getActivity()) != null && !activity.isFinishing() && !activity.isDestroyed()) {
            activity.getOnBackPressedDispatcher().addCallback(c0(), this.B);
        }
        Window windowV0 = v0();
        if (windowV0 != null) {
            this.z = Integer.valueOf(windowV0.getAttributes().softInputMode);
            windowV0.setSoftInputMode(52);
        }
        AbstractC374180Eez.dl1(x0(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.note.NoteEditKeyboardPresenter$initComponent$3$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((NoteEditPageState) obj).getShowingDialog();
            }
        }, true, true, null, new NoteEditKeyboardPresenter$initComponent$3$2(this, null), 56);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = C277590Ana.LIZ[event.ordinal()];
        if (i != 2) {
            if (i == 3) {
                ViewTreeObserver viewTreeObserver = getView().getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnWindowFocusChangeListener(this);
                }
                y0();
                return;
            }
            return;
        }
        if (getView().hasWindowFocus() && this.r) {
            z0();
        }
        this.r = false;
        ViewTreeObserver viewTreeObserver2 = getView().getViewTreeObserver();
        if (viewTreeObserver2 != null) {
            viewTreeObserver2.removeOnWindowFocusChangeListener(this);
        }
        ViewTreeObserver viewTreeObserver3 = getView().getViewTreeObserver();
        if (viewTreeObserver3 == null) {
            return;
        }
        viewTreeObserver3.addOnWindowFocusChangeListener(this);
    }
}

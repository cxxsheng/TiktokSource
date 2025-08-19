package com.ss.android.ugc.gamora.editor.v2.sticker.timeedit;

import X.C040V;
import X.C0GR3;
import X.C0R63;
import X.C0R66;
import X.C0S1H;
import X.C0SWV;
import X.C0XNL;
import X.C1ANQ;
import X.C1ANT;
import X.C1ANU;
import X.C2182341AMj;
import X.C732880SiB;
import X.C735230Sly;
import X.InterfaceC732900SiD;
import X.InterfaceC735390SmE;
import X.InterfaceC740980SvF;
import X.RunnableC740340SuD;
import Y.ACListenerS41S0100000_3;
import Y.ACListenerS82S0100000_46;
import Y.AObjectS155S0100000_17;
import Y.AObjectS182S0100000_46;
import android.content.Context;
import android.os.Handler;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.util.Pair;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.ToolFixStickerTimeEditCrash;
import com.ss.android.ugc.aweme.shortvideo.cut.CutMultiVideoViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView;
import com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditViewModel;
import com.ss.android.ugc.aweme.shortvideo.widget.VideoCoverDataSource;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.style.StyleImageView;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import defpackage.v2;
import java.util.Arrays;
import java.util.FormatFlagsConversionMismatchException;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes42.dex */
public final class TimeEditLayoutV2 extends FrameLayout {
    public C1ANQ a;
    public InterfaceC735390SmE b;
    public FragmentActivity c;
    public LifecycleOwner d;
    public CutMultiVideoViewModel e;
    public InterfaceC732900SiD f;
    public boolean g;
    public final Lazy h;
    public StyleImageView i;
    public View j;
    public StyleImageView k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public StyleTextView f13951m;
    public VideoEditView n;
    public String o;
    public boolean p;
    public boolean q;
    public boolean r;
    public C0SWV<?> s;

    /* renamed from: t, reason: collision with root package name */
    public final RunnableC740340SuD f13952t;

    public final String getConstHint() {
        return this.o;
    }

    private final C0GR3 getOnKeyDownListener() {
        return (C0GR3) this.h.getValue();
    }

    public final VideoEditView getVideoEditView() {
        VideoEditView videoEditView = this.n;
        if (videoEditView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditVideoEditView");
            return null;
        }
        return videoEditView;
    }

    private final int getLayoutHeight() {
        int height;
        View view = this.j;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditContentLayout");
            view = null;
        }
        if (view.getHeight() == 0) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            height = (int) UIUtils.dip2Px(context, 208.0f);
        } else {
            View view3 = this.j;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditContentLayout");
            } else {
                view2 = view3;
            }
            height = view2.getHeight();
        }
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        return height + ((int) UIUtils.dip2Px(context2, 16.0f));
    }

    public final void LIZLLL() {
        if (!this.r) {
            return;
        }
        LJ();
        InterfaceC732900SiD interfaceC732900SiD = this.f;
        String strLIZ = null;
        if (interfaceC732900SiD == null) {
            Intrinsics.throwUninitializedPropertyAccessException("veEditor");
            interfaceC732900SiD = null;
        }
        InterfaceC735390SmE interfaceC735390SmE = this.b;
        if (interfaceC735390SmE != null) {
            strLIZ = interfaceC735390SmE.LIZ();
        }
        LJII(0, interfaceC732900SiD.LJJLIIIJ(strLIZ));
    }

    public final void LIZ() {
        InterfaceC740980SvF interfaceC740980SvFLIZIZ;
        this.r = false;
        Handler handler = getHandler();
        if (handler != null) {
            QmiHandler.removeCallbacks2(handler, this.f13952t);
        }
        this.a.LJIIJJI();
        View view = this.j;
        VideoEditView videoEditView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditContentLayout");
            view = null;
        }
        int layoutHeight = getLayoutHeight();
        View view2 = this.j;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditContentLayout");
            view2 = null;
        }
        C040V.LIZIZ(view, false, layoutHeight, view2, new ALambdaS877S0100000_46(this, 1009));
        StyleImageView styleImageView = this.k;
        if (styleImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditPlayBtn");
            styleImageView = null;
        }
        styleImageView.setEnabled(false);
        VideoEditView videoEditView2 = this.n;
        if (videoEditView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditVideoEditView");
            videoEditView2 = null;
        }
        videoEditView2.setEnabled(false);
        VideoEditView videoEditView3 = this.n;
        if (videoEditView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditVideoEditView");
        } else {
            videoEditView = videoEditView3;
        }
        videoEditView.getClass();
        this.p = false;
        InterfaceC735390SmE interfaceC735390SmE = this.b;
        if (interfaceC735390SmE != null && (interfaceC740980SvFLIZIZ = interfaceC735390SmE.LIZIZ()) != null) {
            interfaceC740980SvFLIZIZ.LJJIJIIJIL(getOnKeyDownListener());
        }
    }

    public final void LIZJ() {
        if (!this.r) {
            return;
        }
        this.a.LJIIJ();
        VideoEditView videoEditView = this.n;
        String strLIZ = null;
        if (videoEditView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditVideoEditView");
            videoEditView = null;
        }
        Pair<Long, Long> playBoundary = videoEditView.getPlayBoundary();
        Intrinsics.checkNotNullExpressionValue(playBoundary, "getPlayBoundary(...)");
        Long l = playBoundary.first;
        Intrinsics.checkNotNull(l);
        int iMax = Math.max((int) l.longValue(), 0);
        Long l2 = playBoundary.second;
        Intrinsics.checkNotNull(l2);
        int iLongValue = (int) l2.longValue();
        InterfaceC732900SiD interfaceC732900SiD = this.f;
        if (interfaceC732900SiD == null) {
            Intrinsics.throwUninitializedPropertyAccessException("veEditor");
            interfaceC732900SiD = null;
        }
        InterfaceC735390SmE interfaceC735390SmE = this.b;
        if (interfaceC735390SmE != null) {
            strLIZ = interfaceC735390SmE.LIZ();
        }
        LJII(iMax, Math.min(iLongValue, interfaceC732900SiD.LJJLIIIJ(strLIZ)));
    }

    public final void LJ() {
        this.p = false;
        LJI();
        this.a.LJIILL();
        StyleImageView styleImageView = this.k;
        VideoEditView videoEditView = null;
        if (styleImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditPlayBtn");
            styleImageView = null;
        }
        FragmentActivity fragmentActivity = this.c;
        if (fragmentActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity = null;
        }
        styleImageView.setImageDrawable(fragmentActivity.getResources().getDrawable(R.drawable.__res_0x7f085c9b));
        if (getHandler() != null) {
            QmiHandler.removeCallbacks2(getHandler(), this.f13952t);
        }
        C0SWV<?> c0swv = this.s;
        if (c0swv != null) {
            c0swv.setAlpha(true);
        }
        VideoEditView videoEditView2 = this.n;
        if (videoEditView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditVideoEditView");
        } else {
            videoEditView = videoEditView2;
        }
        videoEditView.LJIL(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJI() {
        boolean z;
        String string;
        StyleTextView styleTextView = null;
        if (this.o != null) {
            StyleTextView styleTextView2 = this.f13951m;
            if (styleTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditSelectedDuration");
            } else {
                styleTextView = styleTextView2;
            }
            styleTextView.setText(this.o);
            return;
        }
        if (this.p) {
            StyleTextView styleTextView3 = this.f13951m;
            if (styleTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditSelectedDuration");
            } else {
                styleTextView = styleTextView3;
            }
            styleTextView.setText(getContext().getString(R.string.__res_0x7f1187c3));
            return;
        }
        VideoEditView videoEditView = this.n;
        if (videoEditView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditVideoEditView");
            videoEditView = null;
        }
        float selectedTime = videoEditView.getSelectedTime();
        float f = 1000.0f * selectedTime * 0.99f;
        VideoEditView videoEditView2 = this.n;
        if (videoEditView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditVideoEditView");
            videoEditView2 = null;
        }
        if (f < videoEditView2.getMinVideoLength()) {
            z = true;
        } else {
            z = false;
        }
        String str = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(selectedTime)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        try {
            string = getContext().getString(R.string.__res_0x7f114e5c, str);
        } catch (FormatFlagsConversionMismatchException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.tim8.tim28", "usel1titit", "java/util/FormatFlagsConversionMismatchException", ProfileManager.VERSION);
            string = getContext().getResources().getString(R.string.__res_0x7f114e5b, str);
        }
        Intrinsics.checkNotNull(string);
        if (z) {
            SpannableString spannableString = new SpannableString(string);
            C040V.LIZ(spannableString, StringsKt__StringsKt.indexOf$default((CharSequence) string, str, 0, false, 6, (Object) null), StringsKt__StringsKt.indexOf$default((CharSequence) string, str, 0, false, 6, (Object) null) + str.length(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061ab4));
            string = spannableString;
        }
        StyleTextView styleTextView4 = this.f13951m;
        if (styleTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditSelectedDuration");
        } else {
            styleTextView = styleTextView4;
        }
        styleTextView.setText(string);
    }

    public final void setConstHint(String str) {
        this.o = str;
    }

    public final void setMvThemeVideoType(boolean z) {
        this.g = z;
    }

    public final void setPlaying(boolean z) {
        this.p = z;
    }

    public final void setOriginVideoPlayProgress(long j) {
        CutMultiVideoViewModel cutMultiVideoViewModel = this.e;
        if (cutMultiVideoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiVideoViewModel");
            cutMultiVideoViewModel = null;
        }
        cutMultiVideoViewModel.c.setValue(Long.valueOf(j));
    }

    public final void setVideoDuration(int i) {
        CutMultiVideoViewModel cutMultiVideoViewModel = this.e;
        VideoEditView videoEditView = null;
        if (cutMultiVideoViewModel != null) {
            cutMultiVideoViewModel.f12377m = i;
        }
        VideoEditView videoEditView2 = this.n;
        if (videoEditView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditVideoEditView");
        } else {
            videoEditView = videoEditView2;
        }
        videoEditView.LJIILLIIL(i);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.tim8.tim28", "com_ss_android_ugc_gamora_editor_v2_sticker_timeedit_TimeEditLayoutV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setTimeEditingView(C0SWV<?> c0swv) {
        String strLIZ;
        String strLIZ2;
        if (c0swv == this.s) {
            return;
        }
        this.s = c0swv;
        if (c0swv != null) {
            int iLJFF = c0swv.LJFF();
            InterfaceC732900SiD interfaceC732900SiD = this.f;
            VideoEditView videoEditView = null;
            if (interfaceC732900SiD == null) {
                Intrinsics.throwUninitializedPropertyAccessException("veEditor");
                interfaceC732900SiD = null;
            }
            InterfaceC735390SmE interfaceC735390SmE = this.b;
            if (interfaceC735390SmE != null) {
                strLIZ = interfaceC735390SmE.LIZ();
            } else {
                strLIZ = null;
            }
            int iLJJLIIIJ = interfaceC732900SiD.LJJLIIIJ(strLIZ);
            InterfaceC732900SiD interfaceC732900SiD2 = this.f;
            if (interfaceC732900SiD2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("veEditor");
                interfaceC732900SiD2 = null;
            }
            InterfaceC735390SmE interfaceC735390SmE2 = this.b;
            if (interfaceC735390SmE2 != null) {
                strLIZ2 = interfaceC735390SmE2.LIZ();
            } else {
                strLIZ2 = null;
            }
            int iMin = Math.min(c0swv.LIZIZ(interfaceC732900SiD2.LJLLILLLL(strLIZ2)), iLJJLIIIJ);
            if (iMin == iLJJLIIIJ - 1) {
                iMin = iLJJLIIIJ;
            }
            VideoEditView videoEditView2 = this.n;
            if (videoEditView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditVideoEditView");
            } else {
                videoEditView = videoEditView2;
            }
            videoEditView.LJJIIZ(iLJFF, iMin, false);
            this.a.LJIIIZ(c0swv);
            getVideoEditView().getClass();
            LJI();
        }
    }

    public final void LJII(int i, int i2) {
        if (this.s == null) {
            return;
        }
        LJI();
        this.a.LIZLLL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.0SuD] */
    public TimeEditLayoutV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new C1ANT();
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 1010));
        View.inflate(context, R.layout.__res_0x7f0d0fde, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y2k);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.i = (StyleImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y2l);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y2n);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.k = (StyleImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y2o);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y2p);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f13951m = (StyleTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y2r);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.n = (VideoEditView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        StyleImageView styleImageView = this.i;
        StyleImageView styleImageView2 = null;
        if (styleImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditCancel");
            styleImageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(styleImageView, new ACListenerS41S0100000_3(this, 437));
        View view = this.l;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditSave");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS41S0100000_3(this, 438));
        StyleImageView styleImageView3 = this.k;
        if (styleImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditPlayBtn");
        } else {
            styleImageView2 = styleImageView3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(styleImageView2, new ACListenerS82S0100000_46(this, 47));
        this.f13952t = new Runnable() { // from class: X.0SuD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strLIZ;
                String strLIZ2;
                InterfaceC732900SiD interfaceC732900SiD = this.a.f;
                CutMultiVideoViewModel cutMultiVideoViewModel = null;
                if (interfaceC732900SiD == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("veEditor");
                    interfaceC732900SiD = null;
                }
                InterfaceC735390SmE interfaceC735390SmE = this.a.b;
                if (interfaceC735390SmE != null) {
                    strLIZ = interfaceC735390SmE.LIZ();
                } else {
                    strLIZ = null;
                }
                long jLJLLL = interfaceC732900SiD.LJLLL(strLIZ);
                InterfaceC732900SiD interfaceC732900SiD2 = this.a.f;
                if (interfaceC732900SiD2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("veEditor");
                    interfaceC732900SiD2 = null;
                }
                int i = (int) jLJLLL;
                InterfaceC735390SmE interfaceC735390SmE2 = this.a.b;
                if (interfaceC735390SmE2 != null) {
                    strLIZ2 = interfaceC735390SmE2.LIZ();
                } else {
                    strLIZ2 = null;
                }
                long jLJJII = interfaceC732900SiD2.LJJII(i, strLIZ2);
                CutMultiVideoViewModel cutMultiVideoViewModel2 = this.a.e;
                if (cutMultiVideoViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("multiVideoViewModel");
                } else {
                    cutMultiVideoViewModel = cutMultiVideoViewModel2;
                }
                cutMultiVideoViewModel.c.setValue(Long.valueOf(jLJJII));
                Handler handler = this.a.getHandler();
                if (handler != null) {
                    handler.postDelayed(this, 30L);
                }
            }
        };
    }

    public final void LJFF(FragmentActivity activity, C732880SiB timeEditingListener, C735230Sly dependencies) {
        LifecycleOwner lifecycleOwnerLIZLLL;
        String str;
        InterfaceC740980SvF interfaceC740980SvFLIZIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(timeEditingListener, "timeEditingListener");
        Intrinsics.checkNotNullParameter(dependencies, "dependencies");
        this.a = timeEditingListener;
        this.b = dependencies;
        this.f = dependencies.LIZJ();
        C1ANU c1anu = new C1ANU(this.g, 3);
        if (((Boolean) ToolFixStickerTimeEditCrash.LIZ.getValue()).booleanValue()) {
            lifecycleOwnerLIZLLL = C0R66.LIZLLL(this, activity);
        } else {
            lifecycleOwnerLIZLLL = activity;
        }
        InterfaceC732900SiD interfaceC732900SiD = this.f;
        VideoEditView videoEditView = null;
        if (interfaceC732900SiD == null) {
            Intrinsics.throwUninitializedPropertyAccessException("veEditor");
            interfaceC732900SiD = null;
        }
        String[] strArrLJIIJ = interfaceC732900SiD.LJIIJ(dependencies.LIZ());
        if (strArrLJIIJ == null || (str = (String) ArraysKt___ArraysKt.firstOrNull(strArrLJIIJ)) == null) {
            str = "";
        }
        LIZIZ(activity, lifecycleOwnerLIZLLL, dependencies, str, null, null, c1anu);
        this.r = true;
        this.a.LJI();
        setVisibility(0);
        View view = this.j;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditContentLayout");
            view = null;
        }
        int layoutHeight = getLayoutHeight();
        View view2 = this.j;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditContentLayout");
            view2 = null;
        }
        C040V.LIZIZ(view, true, layoutHeight, view2, new ALambdaS877S0100000_46(this, 1011));
        StyleImageView styleImageView = this.k;
        if (styleImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditPlayBtn");
            styleImageView = null;
        }
        styleImageView.setImageDrawable(getResources().getDrawable(R.drawable.__res_0x7f085c9b));
        StyleImageView styleImageView2 = this.k;
        if (styleImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditPlayBtn");
            styleImageView2 = null;
        }
        styleImageView2.setEnabled(true);
        VideoEditView videoEditView2 = this.n;
        if (videoEditView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditVideoEditView");
            videoEditView2 = null;
        }
        videoEditView2.setEnabled(true);
        VideoEditView videoEditView3 = this.n;
        if (videoEditView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditVideoEditView");
        } else {
            videoEditView = videoEditView3;
        }
        videoEditView.LJIL(true);
        InterfaceC735390SmE interfaceC735390SmE = this.b;
        if (interfaceC735390SmE != null && (interfaceC740980SvFLIZIZ = interfaceC735390SmE.LIZIZ()) != null) {
            interfaceC740980SvFLIZIZ.LJL(getOnKeyDownListener());
        }
    }

    public final void LIZIZ(FragmentActivity activity, LifecycleOwner lifecycleOwner, C735230Sly dependencies, String videoPath, List list, VideoCoverDataSource videoCoverDataSource, C1ANU enterTypeConfig) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(dependencies, "dependencies");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(enterTypeConfig, "enterTypeConfig");
        if (this.q) {
            return;
        }
        this.q = true;
        this.c = activity;
        this.d = lifecycleOwner;
        LifecycleOwner lifecycleOwner2 = null;
        this.e = (CutMultiVideoViewModel) C0R63.LIZ(this, activity, null).get(CutMultiVideoViewModel.class);
        InterfaceC732900SiD interfaceC732900SiDLIZJ = dependencies.LIZJ();
        this.f = interfaceC732900SiDLIZJ;
        if (interfaceC732900SiDLIZJ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("veEditor");
            interfaceC732900SiDLIZJ = null;
        }
        int iLJJLIIIJ = interfaceC732900SiDLIZJ.LJJLIIIJ(dependencies.LIZ());
        VideoEditView videoEditView = this.n;
        if (videoEditView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditVideoEditView");
            videoEditView = null;
        }
        videoEditView.setCanEdit(false);
        VideoEditView videoEditView2 = this.n;
        if (videoEditView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditVideoEditView");
            videoEditView2 = null;
        }
        videoEditView2.setMinVideoLength(1000L);
        VideoEditView videoEditView3 = this.n;
        if (videoEditView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditVideoEditView");
            videoEditView3 = null;
        }
        videoEditView3.setMaxVideoLength(iLJJLIIIJ);
        CutMultiVideoViewModel cutMultiVideoViewModel = this.e;
        if (cutMultiVideoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiVideoViewModel");
            cutMultiVideoViewModel = null;
        }
        cutMultiVideoViewModel.l = enterTypeConfig.LIZ;
        CutMultiVideoViewModel cutMultiVideoViewModel2 = this.e;
        if (cutMultiVideoViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiVideoViewModel");
            cutMultiVideoViewModel2 = null;
        }
        cutMultiVideoViewModel2.f12377m = iLJJLIIIJ;
        C0S1H c0s1hLIZLLL = dependencies.LIZLLL();
        if (c0s1hLIZLLL != null) {
            VideoEditView videoEditView4 = this.n;
            if (videoEditView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditVideoEditView");
                videoEditView4 = null;
            }
            videoEditView4.setVeEditor(c0s1hLIZLLL);
        }
        if (list != null && (!list.isEmpty())) {
            if (enterTypeConfig.LIZIZ) {
                VideoEditView videoEditView5 = this.n;
                if (videoEditView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditVideoEditView");
                    videoEditView5 = null;
                }
                FragmentActivity fragmentActivity = this.c;
                if (fragmentActivity == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                    fragmentActivity = null;
                }
                CutMultiVideoViewModel cutMultiVideoViewModel3 = this.e;
                if (cutMultiVideoViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("multiVideoViewModel");
                    cutMultiVideoViewModel3 = null;
                }
                C2182341AMj.LIZ(videoEditView5, fragmentActivity, cutMultiVideoViewModel3, videoCoverDataSource);
            } else {
                VideoEditView videoEditView6 = this.n;
                if (videoEditView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditVideoEditView");
                    videoEditView6 = null;
                }
                FragmentActivity fragmentActivity2 = this.c;
                if (fragmentActivity2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                    fragmentActivity2 = null;
                }
                CutMultiVideoViewModel cutMultiVideoViewModel4 = this.e;
                if (cutMultiVideoViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("multiVideoViewModel");
                    cutMultiVideoViewModel4 = null;
                }
                videoEditView6.M = videoCoverDataSource;
                videoEditView6.N = false;
                videoEditView6.LJJIJLIJ(fragmentActivity2, cutMultiVideoViewModel4, list);
                VideoEditView videoEditView7 = this.n;
                if (videoEditView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditVideoEditView");
                    videoEditView7 = null;
                }
                videoEditView7.setMvThemeVideoType(enterTypeConfig.LIZJ);
            }
        } else {
            VideoEditView videoEditView8 = this.n;
            if (videoEditView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditVideoEditView");
                videoEditView8 = null;
            }
            FragmentActivity fragmentActivity3 = this.c;
            if (fragmentActivity3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                fragmentActivity3 = null;
            }
            CutMultiVideoViewModel cutMultiVideoViewModel5 = this.e;
            if (cutMultiVideoViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("multiVideoViewModel");
                cutMultiVideoViewModel5 = null;
            }
            videoEditView8.LJJIZ(fragmentActivity3, cutMultiVideoViewModel5, videoPath);
            VideoEditView videoEditView9 = this.n;
            if (videoEditView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditVideoEditView");
                videoEditView9 = null;
            }
            videoEditView9.setMvThemeVideoType(enterTypeConfig.LIZJ);
        }
        VideoEditView videoEditView10 = this.n;
        if (videoEditView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditVideoEditView");
            videoEditView10 = null;
        }
        videoEditView10.setEnableBoundaryText(true);
        VideoEditView videoEditView11 = this.n;
        if (videoEditView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditVideoEditView");
            videoEditView11 = null;
        }
        videoEditView11.setPointerType(2);
        VideoEditView videoEditView12 = this.n;
        if (videoEditView12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerSdkTimeEditVideoEditView");
            videoEditView12 = null;
        }
        VideoEditViewModel videoEditViewModel = videoEditView12.getVideoEditViewModel();
        Intrinsics.checkNotNullExpressionValue(videoEditViewModel, "getVideoEditViewModel(...)");
        MutableLiveData<Boolean> mutableLiveData = videoEditViewModel.b;
        LifecycleOwner lifecycleOwner3 = this.d;
        if (lifecycleOwner3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
            lifecycleOwner3 = null;
        }
        mutableLiveData.observe(lifecycleOwner3, new AObjectS182S0100000_46(this, 228));
        MutableLiveData<Void> mutableLiveData2 = videoEditViewModel.e;
        LifecycleOwner lifecycleOwner4 = this.d;
        if (lifecycleOwner4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
            lifecycleOwner4 = null;
        }
        mutableLiveData2.observe(lifecycleOwner4, new AObjectS155S0100000_17(this, 196));
        MutableLiveData<Void> mutableLiveData3 = videoEditViewModel.j;
        LifecycleOwner lifecycleOwner5 = this.d;
        if (lifecycleOwner5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
            lifecycleOwner5 = null;
        }
        mutableLiveData3.observe(lifecycleOwner5, new AObjectS155S0100000_17(this, 197));
        MutableLiveData<Void> mutableLiveData4 = videoEditViewModel.h;
        LifecycleOwner lifecycleOwner6 = this.d;
        if (lifecycleOwner6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
            lifecycleOwner6 = null;
        }
        mutableLiveData4.observe(lifecycleOwner6, new AObjectS182S0100000_46(this, 229));
        MutableLiveData<Void> mutableLiveData5 = videoEditViewModel.i;
        LifecycleOwner lifecycleOwner7 = this.d;
        if (lifecycleOwner7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
            lifecycleOwner7 = null;
        }
        mutableLiveData5.observe(lifecycleOwner7, new AObjectS182S0100000_46(this, 230));
        MutableLiveData<Void> mutableLiveData6 = videoEditViewModel.f;
        LifecycleOwner lifecycleOwner8 = this.d;
        if (lifecycleOwner8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
            lifecycleOwner8 = null;
        }
        mutableLiveData6.observe(lifecycleOwner8, new AObjectS182S0100000_46(this, 231));
        MutableLiveData<Void> mutableLiveData7 = videoEditViewModel.g;
        LifecycleOwner lifecycleOwner9 = this.d;
        if (lifecycleOwner9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
            lifecycleOwner9 = null;
        }
        mutableLiveData7.observe(lifecycleOwner9, new AObjectS182S0100000_46(this, 232));
        MutableLiveData<Long> mutableLiveData8 = videoEditViewModel.d;
        LifecycleOwner lifecycleOwner10 = this.d;
        if (lifecycleOwner10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
        } else {
            lifecycleOwner2 = lifecycleOwner10;
        }
        mutableLiveData8.observe(lifecycleOwner2, new AObjectS182S0100000_46(this, 233));
    }
}

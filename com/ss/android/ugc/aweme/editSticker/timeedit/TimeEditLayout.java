package com.ss.android.ugc.aweme.editSticker.timeedit;

import X.AbstractC2181831AKk;
import X.C040V;
import X.C0GR3;
import X.C0GX3;
import X.C0R63;
import X.C0S1H;
import X.C0SWV;
import X.C0XNL;
import X.C1ANP;
import X.C1ANQ;
import X.C1ANT;
import X.C1ANU;
import X.C2182341AMj;
import Y.ACListenerS41S0100000_3;
import Y.AObjectS182S0100000_46;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Handler;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.util.Pair;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.cut.CutMultiVideoViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView;
import com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditViewModel;
import com.ss.android.ugc.aweme.shortvideo.widget.VideoCoverDataSource;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.style.StyleImageView;
import defpackage.v2;
import java.util.Arrays;
import java.util.FormatFlagsConversionMismatchException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes42.dex */
public final class TimeEditLayout extends FrameLayout {
    public Map<Integer, View> a;
    public C1ANQ b;
    public FragmentActivity c;
    public CutMultiVideoViewModel d;
    public C0S1H e;
    public boolean f;
    public final Lazy g;
    public final Lazy h;
    public boolean i;
    public int j;
    public int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9683m;
    public C0SWV<?> n;
    public final C1ANP o;

    private final C0GR3 getOnKeyDownListener() {
        return (C0GR3) this.g.getValue();
    }

    public final VideoEditView getVideoEditView() {
        return (VideoEditView) this.h.getValue();
    }

    private final int getLayoutHeight() {
        int height;
        if (LIZ(R.id.y2l).getHeight() == 0) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            height = (int) UIUtils.dip2Px(context, 208.0f);
        } else {
            height = LIZ(R.id.y2l).getHeight();
        }
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        return height + ((int) UIUtils.dip2Px(context2, 16.0f));
    }

    public final void LIZIZ() {
        C0GX3 c0gx3;
        this.f9683m = false;
        QmiHandler.removeCallbacks2(getHandler(), this.o);
        this.b.LJIIJJI();
        C040V.LIZIZ(LIZ(R.id.y2l), false, getLayoutHeight(), LIZ(R.id.y2l), new ALambdaS877S0100000_46(this, 397));
        LIZ(R.id.y2n).setEnabled(false);
        ((VideoEditView) LIZ(R.id.y2r)).setEnabled(false);
        LIZ(R.id.y2r).getClass();
        this.i = false;
        KeyEventDispatcher.Component component = this.c;
        if (component == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            component = null;
        }
        if ((component instanceof C0GX3) && (c0gx3 = (C0GX3) component) != null) {
            c0gx3.LJJIJIIJIL(getOnKeyDownListener());
        }
    }

    public final void LIZLLL() {
        if (!this.f9683m) {
            return;
        }
        this.b.LJIIJ();
        Pair<Long, Long> playBoundary = ((AbstractC2181831AKk) LIZ(R.id.y2r)).getPlayBoundary();
        Intrinsics.checkNotNullExpressionValue(playBoundary, "getPlayBoundary(...)");
        this.k = 30;
        Long l = playBoundary.first;
        Intrinsics.checkNotNull(l);
        int iMax = Math.max(((int) l.longValue()) - this.k, 0);
        Long l2 = playBoundary.second;
        Intrinsics.checkNotNull(l2);
        int iLongValue = ((int) l2.longValue()) + this.j;
        C0S1H c0s1h = this.e;
        if (c0s1h == null) {
            Intrinsics.throwUninitializedPropertyAccessException("veEditor");
            c0s1h = null;
        }
        LJIIIIZZ(iMax, Math.min(iLongValue, c0s1h.getDuration()));
    }

    public final void LJ() {
        this.i = false;
        LJII();
        this.b.LJIILL();
        StyleImageView styleImageView = (StyleImageView) LIZ(R.id.y2n);
        FragmentActivity fragmentActivity = this.c;
        if (fragmentActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity = null;
        }
        styleImageView.setImageDrawable(fragmentActivity.getResources().getDrawable(R.drawable.__res_0x7f085c9b));
        if (getHandler() != null) {
            QmiHandler.removeCallbacks2(getHandler(), this.o);
        }
        C0SWV<?> c0swv = this.n;
        if (c0swv != null) {
            c0swv.setAlpha(true);
        }
        ((VideoEditView) LIZ(R.id.y2r)).LJIL(true);
    }

    public final void LJFF() {
        this.i = true;
        LJII();
        this.b.onVideoPlay();
        StyleImageView styleImageView = (StyleImageView) LIZ(R.id.y2n);
        FragmentActivity fragmentActivity = this.c;
        if (fragmentActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity = null;
        }
        styleImageView.setImageDrawable(fragmentActivity.getResources().getDrawable(R.drawable.__res_0x7f085c9a));
        getHandler().post(this.o);
        ((VideoEditView) LIZ(R.id.y2r)).LJIL(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.text.SpannableString] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.String] */
    public final void LJII() {
        boolean z;
        String string;
        if (this.i) {
            ((TextView) LIZ(R.id.y2p)).setText(getContext().getString(R.string.__res_0x7f1187c3));
            return;
        }
        float selectedTime = ((AbstractC2181831AKk) LIZ(R.id.y2r)).getSelectedTime();
        ?? string2 = 0;
        if (1000.0f * selectedTime * 0.99f < ((VideoEditView) LIZ(R.id.y2r)).getMinVideoLength()) {
            z = true;
        } else {
            z = false;
        }
        String str = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(selectedTime)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        try {
            string2 = getContext().getString(R.string.__res_0x7f114e5c, str);
            string = string2;
        } catch (FormatFlagsConversionMismatchException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tim8.tim25", "usel1titit", "java/util/FormatFlagsConversionMismatchException", ProfileManager.VERSION);
            Resources resources = getContext().getResources();
            Object[] objArr = new Object[1];
            objArr[string2] = str;
            string = resources.getString(R.string.__res_0x7f114e5b, objArr);
        }
        Intrinsics.checkNotNull(string);
        String str2 = string;
        if (z) {
            ?? spannableString = new SpannableString(string);
            C040V.LIZ(spannableString, StringsKt__StringsKt.indexOf$default((CharSequence) string, str, 0, false, 6, (Object) null), StringsKt__StringsKt.indexOf$default((CharSequence) string, str, 0, false, 6, (Object) null) + str.length(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061ab4));
            str2 = spannableString;
        }
        ((TextView) LIZ(R.id.y2p)).setText(str2);
    }

    public final void setMvThemeVideoType(boolean z) {
        this.f = z;
    }

    public final void setPlaying(boolean z) {
        this.i = z;
    }

    public final void setOriginVideoPlayProgress(long j) {
        CutMultiVideoViewModel cutMultiVideoViewModel = this.d;
        if (cutMultiVideoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiVideoViewModel");
            cutMultiVideoViewModel = null;
        }
        cutMultiVideoViewModel.c.setValue(Long.valueOf(j));
    }

    public final void setVideoDuration(int i) {
        CutMultiVideoViewModel cutMultiVideoViewModel = this.d;
        if (cutMultiVideoViewModel != null) {
            cutMultiVideoViewModel.f12377m = i;
        }
        ((VideoEditView) LIZ(R.id.y2r)).LJIILLIIL(i);
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tim8.tim25", "com_ss_android_ugc_aweme_editSticker_timeedit_TimeEditLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setTimeEditingView(C0SWV<?> c0swv) {
        if (c0swv == this.n) {
            return;
        }
        this.n = c0swv;
        if (c0swv != null) {
            int iLJFF = c0swv.LJFF();
            if (iLJFF > 0) {
                iLJFF += this.k;
            }
            C0S1H c0s1h = this.e;
            C0S1H c0s1h2 = null;
            if (c0s1h == null) {
                Intrinsics.throwUninitializedPropertyAccessException("veEditor");
                c0s1h = null;
            }
            int iLIZIZ = c0swv.LIZIZ(c0s1h.LJJJJI());
            C0S1H c0s1h3 = this.e;
            if (c0s1h3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("veEditor");
                c0s1h3 = null;
            }
            if (iLIZIZ == c0s1h3.getDuration() - 1) {
                C0S1H c0s1h4 = this.e;
                if (c0s1h4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("veEditor");
                    c0s1h4 = null;
                }
                iLIZIZ = c0s1h4.getDuration();
            }
            C0S1H c0s1h5 = this.e;
            if (c0s1h5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("veEditor");
            } else {
                c0s1h2 = c0s1h5;
            }
            if (iLIZIZ < c0s1h2.getDuration()) {
                iLIZIZ -= this.j;
            }
            ((VideoEditView) LIZ(R.id.y2r)).LJJIIZ(iLJFF, iLIZIZ, true);
            this.b.LJIIIZ(c0swv);
            getVideoEditView().getClass();
            LJII();
        }
    }

    public final void LJIIIIZZ(int i, int i2) {
        if (this.n == null) {
            return;
        }
        LJII();
        this.b.LIZLLL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.1ANP] */
    public TimeEditLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.b = new C1ANT();
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 398));
        View.inflate(context, R.layout.__res_0x7f0d0fde, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.y2k), new ACListenerS41S0100000_3(this, 316));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.y2o), new ACListenerS41S0100000_3(this, 317));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.y2n), new ACListenerS41S0100000_3(this, 318));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 400));
        this.o = new Runnable() { // from class: X.1ANP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0S1H c0s1h = this.a.e;
                CutMultiVideoViewModel cutMultiVideoViewModel = null;
                if (c0s1h == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("veEditor");
                    c0s1h = null;
                }
                long curPosition = c0s1h.getCurPosition();
                C0S1H c0s1h2 = this.a.e;
                if (c0s1h2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("veEditor");
                    c0s1h2 = null;
                }
                long jLJJJJLI = c0s1h2.LJJJJLI((int) curPosition);
                CutMultiVideoViewModel cutMultiVideoViewModel2 = this.a.d;
                if (cutMultiVideoViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("multiVideoViewModel");
                } else {
                    cutMultiVideoViewModel = cutMultiVideoViewModel2;
                }
                cutMultiVideoViewModel.c.setValue(Long.valueOf(jLJJJJLI));
                Handler handler = this.a.getHandler();
                if (handler != null) {
                    handler.postDelayed(this, 30L);
                }
            }
        };
    }

    public final void LJI(FragmentActivity activity, C1ANQ timeEditingListener, C0S1H veEditor) {
        String str;
        C0GX3 c0gx3;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(timeEditingListener, "timeEditingListener");
        Intrinsics.checkNotNullParameter(veEditor, "veEditor");
        this.b = timeEditingListener;
        C1ANU c1anu = new C1ANU(this.f, 3);
        String[] videoPaths = veEditor.getVideoPaths();
        if (videoPaths == null || (str = (String) ArraysKt___ArraysKt.firstOrNull(videoPaths)) == null) {
            str = "";
        }
        LIZJ(activity, veEditor, str, null, null, null, null, c1anu);
        this.f9683m = true;
        this.b.LJI();
        setVisibility(0);
        C040V.LIZIZ(LIZ(R.id.y2l), true, getLayoutHeight(), LIZ(R.id.y2l), new ALambdaS877S0100000_46(this, 399));
        ((StyleImageView) LIZ(R.id.y2n)).setImageDrawable(getResources().getDrawable(R.drawable.__res_0x7f085c9b));
        LIZ(R.id.y2n).setEnabled(true);
        ((VideoEditView) LIZ(R.id.y2r)).setEnabled(true);
        ((VideoEditView) LIZ(R.id.y2r)).LJIL(true);
        KeyEventDispatcher.Component component = this.c;
        if (component == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            component = null;
        }
        if ((component instanceof C0GX3) && (c0gx3 = (C0GX3) component) != null) {
            c0gx3.LJL(getOnKeyDownListener());
        }
    }

    public final void LIZJ(FragmentActivity activity, C0S1H veEditor, String videoPath, MutableLiveData<Bitmap> mutableLiveData, MutableLiveData<Boolean> mutableLiveData2, List<? extends MediaModel> list, VideoCoverDataSource videoCoverDataSource, C1ANU enterTypeConfig) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(veEditor, "veEditor");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(enterTypeConfig, "enterTypeConfig");
        if (this.l) {
            return;
        }
        this.l = true;
        this.c = activity;
        FragmentActivity fragmentActivity = null;
        this.d = (CutMultiVideoViewModel) C0R63.LIZ(this, activity, null).get(CutMultiVideoViewModel.class);
        this.e = veEditor;
        int duration = veEditor.getDuration();
        ((AbstractC2181831AKk) LIZ(R.id.y2r)).setCanEdit(false);
        ((AbstractC2181831AKk) LIZ(R.id.y2r)).setMinVideoLength(1000L);
        ((AbstractC2181831AKk) LIZ(R.id.y2r)).setMaxVideoLength(duration);
        CutMultiVideoViewModel cutMultiVideoViewModel = this.d;
        if (cutMultiVideoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiVideoViewModel");
            cutMultiVideoViewModel = null;
        }
        cutMultiVideoViewModel.l = enterTypeConfig.LIZ;
        CutMultiVideoViewModel cutMultiVideoViewModel2 = this.d;
        if (cutMultiVideoViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiVideoViewModel");
            cutMultiVideoViewModel2 = null;
        }
        cutMultiVideoViewModel2.f12377m = duration;
        ((VideoEditView) LIZ(R.id.y2r)).setVeEditor(veEditor);
        if (mutableLiveData2 != null) {
            ((VideoEditView) LIZ(R.id.y2r)).setFirstFrameVisibleLiveData(mutableLiveData2);
        }
        if (mutableLiveData != null) {
            ((VideoEditView) LIZ(R.id.y2r)).setFirstFrameBitmapLiveData(mutableLiveData);
        }
        if (list != null && (!list.isEmpty())) {
            if (enterTypeConfig.LIZIZ) {
                VideoEditView videoEditView = (VideoEditView) LIZ(R.id.y2r);
                FragmentActivity fragmentActivity2 = this.c;
                if (fragmentActivity2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                    fragmentActivity2 = null;
                }
                CutMultiVideoViewModel cutMultiVideoViewModel3 = this.d;
                if (cutMultiVideoViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("multiVideoViewModel");
                    cutMultiVideoViewModel3 = null;
                }
                C2182341AMj.LIZ(videoEditView, fragmentActivity2, cutMultiVideoViewModel3, videoCoverDataSource);
            } else {
                VideoEditView videoEditView2 = (VideoEditView) LIZ(R.id.y2r);
                FragmentActivity fragmentActivity3 = this.c;
                if (fragmentActivity3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                    fragmentActivity3 = null;
                }
                CutMultiVideoViewModel cutMultiVideoViewModel4 = this.d;
                if (cutMultiVideoViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("multiVideoViewModel");
                    cutMultiVideoViewModel4 = null;
                }
                videoEditView2.M = videoCoverDataSource;
                videoEditView2.N = false;
                videoEditView2.LJJIJLIJ(fragmentActivity3, cutMultiVideoViewModel4, list);
                ((VideoEditView) LIZ(R.id.y2r)).setMvThemeVideoType(enterTypeConfig.LIZJ);
            }
        } else {
            VideoEditView videoEditView3 = (VideoEditView) LIZ(R.id.y2r);
            FragmentActivity fragmentActivity4 = this.c;
            if (fragmentActivity4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                fragmentActivity4 = null;
            }
            CutMultiVideoViewModel cutMultiVideoViewModel5 = this.d;
            if (cutMultiVideoViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("multiVideoViewModel");
                cutMultiVideoViewModel5 = null;
            }
            videoEditView3.LJJIZ(fragmentActivity4, cutMultiVideoViewModel5, videoPath);
            ((VideoEditView) LIZ(R.id.y2r)).setMvThemeVideoType(enterTypeConfig.LIZJ);
        }
        ((VideoEditView) LIZ(R.id.y2r)).setEnableBoundaryText(true);
        ((VideoEditView) LIZ(R.id.y2r)).setPointerType(2);
        VideoEditViewModel videoEditViewModel = ((VideoEditView) LIZ(R.id.y2r)).getVideoEditViewModel();
        Intrinsics.checkNotNullExpressionValue(videoEditViewModel, "getVideoEditViewModel(...)");
        MutableLiveData<Boolean> mutableLiveData3 = videoEditViewModel.b;
        FragmentActivity fragmentActivity5 = this.c;
        if (fragmentActivity5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity5 = null;
        }
        mutableLiveData3.observe(fragmentActivity5, new AObjectS182S0100000_46(this, 112));
        MutableLiveData<Void> mutableLiveData4 = videoEditViewModel.e;
        FragmentActivity fragmentActivity6 = this.c;
        if (fragmentActivity6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity6 = null;
        }
        mutableLiveData4.observe(fragmentActivity6, new AObjectS182S0100000_46(this, 113));
        MutableLiveData<Void> mutableLiveData5 = videoEditViewModel.j;
        FragmentActivity fragmentActivity7 = this.c;
        if (fragmentActivity7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity7 = null;
        }
        mutableLiveData5.observe(fragmentActivity7, new AObjectS182S0100000_46(this, 114));
        MutableLiveData<Void> mutableLiveData6 = videoEditViewModel.h;
        FragmentActivity fragmentActivity8 = this.c;
        if (fragmentActivity8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity8 = null;
        }
        mutableLiveData6.observe(fragmentActivity8, new AObjectS182S0100000_46(this, 115));
        MutableLiveData<Void> mutableLiveData7 = videoEditViewModel.i;
        FragmentActivity fragmentActivity9 = this.c;
        if (fragmentActivity9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity9 = null;
        }
        mutableLiveData7.observe(fragmentActivity9, new AObjectS182S0100000_46(this, 116));
        MutableLiveData<Void> mutableLiveData8 = videoEditViewModel.f;
        FragmentActivity fragmentActivity10 = this.c;
        if (fragmentActivity10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity10 = null;
        }
        mutableLiveData8.observe(fragmentActivity10, new AObjectS182S0100000_46(this, 117));
        MutableLiveData<Void> mutableLiveData9 = videoEditViewModel.g;
        FragmentActivity fragmentActivity11 = this.c;
        if (fragmentActivity11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity11 = null;
        }
        mutableLiveData9.observe(fragmentActivity11, new AObjectS182S0100000_46(this, 118));
        MutableLiveData<Long> mutableLiveData10 = videoEditViewModel.d;
        FragmentActivity fragmentActivity12 = this.c;
        if (fragmentActivity12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
        } else {
            fragmentActivity = fragmentActivity12;
        }
        mutableLiveData10.observe(fragmentActivity, new AObjectS182S0100000_46(this, 119));
    }
}

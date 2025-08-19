package com.ss.android.ugc.aweme.base.module.continueplay;

import X.C0G0D;
import X.C0YWY;
import X.C1693360u3f;
import X.C812680Vnb;
import X.C850710XIs;
import X.C884870Ygk;
import android.os.Handler;
import android.os.Message;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.dsp.settings.MusicSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoPlayerProgressbar;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt__RangesKt;

/* loaded from: classes15.dex */
public final class SearchContinueBubbleHelper implements WeakHandler.IHandler {
    public SearchMixFeed a;
    public Aweme b;
    public String c;
    public long d;
    public ItemMobParam e;
    public C0YWY f;
    public VideoPlayerProgressbar g;
    public LinearLayout h;
    public LinearLayout i;
    public DuxTextView j;
    public DuxImageView k;
    public Function0<? extends View> l;

    /* renamed from: m, reason: collision with root package name */
    public Function0<? extends View> f8620m;
    public Function0<? extends ViewGroup> n;
    public Function0<? extends ViewGroup> o;
    public C884870Ygk p;
    public boolean q;
    public final int r;
    public final Lazy s;

    public final void LIZLLL() {
        LinearLayout linearLayout = this.i;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            LinearLayout linearLayout2 = this.i;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
            QmiHandler.removeMessages2((Handler) this.s.getValue(), 0);
            LIZJ(false);
        }
    }

    public final void LJFF() {
        LinearLayout linearLayout = this.i;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        LIZJ(true);
        QmiHandler.removeMessages2((Handler) this.s.getValue(), 0);
        Message message = new Message();
        message.what = 0;
        ((Handler) this.s.getValue()).sendMessageDelayed(message, PageSessionHandleDelay.DEFAULT);
    }

    public final void LJI() {
        long jLIZLLL;
        String aid;
        long j = this.d;
        if (this.q) {
            jLIZLLL = C1693360u3f.LIZLLL(this.b, this.c, "resumePlay");
        } else {
            jLIZLLL = 0;
        }
        this.d = jLIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateContinueTime start: ");
        sb.append(j);
        sb.append(" after: ");
        sb.append(this.d);
        sb.append(" aweId: ");
        Aweme aweme = this.b;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        StringBuilderCache.release(sb);
    }

    public final void LJ() {
        Video video;
        Integer numValueOf;
        final Float fValueOf;
        boolean z;
        String str;
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        long j = this.d;
        Aweme aweme = this.b;
        LinearLayout.LayoutParams layoutParams3 = null;
        if (aweme != null && (video = aweme.getVideo()) != null && (numValueOf = Integer.valueOf(video.getDuration())) != null && (fValueOf = Float.valueOf(j / numValueOf.intValue())) != null && fValueOf.floatValue() >= 0.0f && fValueOf.floatValue() <= 1.0f) {
            if (RangesKt__RangesKt.rangeTo(0.23f, 0.77f).contains(fValueOf)) {
                VideoPlayerProgressbar videoPlayerProgressbar = this.g;
                if (videoPlayerProgressbar != null) {
                    if (ViewCompat.isLaidOut(videoPlayerProgressbar) && !videoPlayerProgressbar.isLayoutRequested()) {
                        LIZ((int) (C850710XIs.LIZLLL(videoPlayerProgressbar.getWidth()) * fValueOf.floatValue()));
                        return;
                    } else {
                        videoPlayerProgressbar.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0XqG
                            @Override // android.view.View.OnLayoutChangeListener
                            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                                view.removeOnLayoutChangeListener(this);
                                this.LIZ((int) (C850710XIs.LIZLLL(view.getWidth()) * fValueOf.floatValue()));
                            }
                        });
                        return;
                    }
                }
                return;
            }
            if (fValueOf.floatValue() < 0.23f) {
                z = true;
            } else {
                z = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("adjustMarginForBothSides ");
            if (z) {
                str = "onLeft";
            } else {
                str = "onRight";
            }
            sb.append(str);
            StringBuilderCache.release(sb);
            LinearLayout linearLayout = this.i;
            if (linearLayout != null) {
                ViewGroup.LayoutParams layoutParams4 = linearLayout.getLayoutParams();
                if ((layoutParams4 instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams4) != null) {
                    if (z) {
                        layoutParams2.gravity = 8388611;
                        layoutParams2.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    } else {
                        layoutParams2.gravity = 8388613;
                        layoutParams2.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                } else {
                    layoutParams2 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams2);
            }
            DuxImageView duxImageView = this.k;
            if (duxImageView != null) {
                ViewGroup.LayoutParams layoutParams5 = duxImageView.getLayoutParams();
                if ((layoutParams5 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams5) != null) {
                    if (z) {
                        layoutParams.gravity = 8388611;
                        layoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    } else {
                        layoutParams.gravity = 8388613;
                        layoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                    layoutParams3 = layoutParams;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams3);
            }
            LJFF();
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message != null && message.what == 0) {
            LinearLayout linearLayout = this.i;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            LIZJ(false);
        }
    }

    public SearchContinueBubbleHelper(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.q = true;
        this.r = MusicSettings.LIZIZ().LIZ();
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 27));
    }

    public final void LIZ(int i) {
        LinearLayout linearLayout = this.i;
        int measuredWidth = 0;
        if (linearLayout != null && C812680Vnb.LIZ(Integer.valueOf(linearLayout.getWidth()), 0)) {
            LinearLayout linearLayout2 = this.i;
            if (linearLayout2 != null) {
                measuredWidth = linearLayout2.getWidth();
            }
            LIZIZ(this, i, measuredWidth);
            return;
        }
        LinearLayout linearLayout3 = this.i;
        if (linearLayout3 != null) {
            linearLayout3.measure(0, 0);
        }
        LinearLayout linearLayout4 = this.i;
        if (linearLayout4 != null) {
            measuredWidth = linearLayout4.getMeasuredWidth();
        }
        LIZIZ(this, i, measuredWidth);
    }

    public final void LIZJ(boolean z) {
        ViewGroup viewGroupInvoke;
        Video video;
        Function0<? extends View> function0;
        View viewInvoke;
        ViewGroup viewGroupInvoke2;
        View viewInvoke2;
        if (z) {
            Function0<? extends View> function02 = this.l;
            if (function02 != null && (viewInvoke2 = function02.invoke()) != null) {
                viewInvoke2.setVisibility(8);
            }
            Function0<? extends ViewGroup> function03 = this.n;
            if (function03 != null && (viewGroupInvoke2 = function03.invoke()) != null) {
                viewGroupInvoke2.setVisibility(8);
                return;
            }
            return;
        }
        Aweme aweme = this.b;
        if (aweme != null && (video = aweme.getVideo()) != null && C812680Vnb.LIZ(Integer.valueOf(video.getDuration()), Integer.valueOf(this.r * 1000)) && (function0 = this.l) != null && (viewInvoke = function0.invoke()) != null) {
            viewInvoke.setVisibility(0);
        }
        Function0<? extends ViewGroup> function04 = this.n;
        if (function04 == null || (viewGroupInvoke = function04.invoke()) == null) {
            return;
        }
        viewGroupInvoke.setVisibility(0);
    }

    public static final void LIZIZ(SearchContinueBubbleHelper searchContinueBubbleHelper, int i, int i2) {
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        LinearLayout linearLayout = searchContinueBubbleHelper.i;
        LinearLayout.LayoutParams layoutParams3 = null;
        if (linearLayout != null) {
            ViewGroup.LayoutParams layoutParams4 = linearLayout.getLayoutParams();
            if ((layoutParams4 instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams4) != null) {
                layoutParams2.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i - C0G0D.LJI(Integer.valueOf(C850710XIs.LIZLLL(i2) / 2)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                layoutParams2.gravity = 8388611;
            } else {
                layoutParams2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams2);
        }
        DuxImageView duxImageView = searchContinueBubbleHelper.k;
        if (duxImageView != null) {
            ViewGroup.LayoutParams layoutParams5 = duxImageView.getLayoutParams();
            if ((layoutParams5 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams5) != null) {
                layoutParams.gravity = 1;
                layoutParams3 = layoutParams;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams3);
        }
        searchContinueBubbleHelper.LJFF();
    }
}

package com.ss.android.ugc.aweme.base.module.keysegment;

import X.C0G0D;
import X.C0YWY;
import X.C1181120gjT;
import X.C812680Vnb;
import X.C850710XIs;
import X.C871930Y2i;
import X.InterfaceC1992507kW;
import android.os.Handler;
import android.os.Message;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.settings.MusicSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.model.search.VideoKeySegment;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoPlayerProgressbar;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt__RangesKt;

/* loaded from: classes15.dex */
public final class SearchKeySegmentBubbleHelper implements WeakHandler.IHandler {
    public final FragmentActivity a;
    public Aweme b;
    public ItemMobParam c;
    public C0YWY d;
    public VideoPlayerProgressbar e;
    public LinearLayout f;
    public LinearLayout g;
    public DuxTextView h;
    public DuxImageView i;
    public Function0<? extends View> j;
    public Function0<? extends ViewGroup> k;
    public Function0<? extends ViewGroup> l;

    /* renamed from: m, reason: collision with root package name */
    public Function0<Unit> f8624m;
    public boolean n;
    public final int o;
    public final Lazy p;

    public final void LJIIJJI() {
        LinearLayout linearLayout = this.g;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        LIZLLL(true);
        LJII();
    }

    public final VideoKeySegment LIZJ() {
        SearchExtraStruct searchExtraStruct;
        Aweme aweme = this.b;
        if (aweme != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null) {
            return searchExtraStruct.getVideoKeySegment();
        }
        return null;
    }

    public final void LJI() {
        FrameLayout.LayoutParams layoutParams;
        LinearLayout linearLayout = this.f;
        if (linearLayout != null) {
            FrameLayout.LayoutParams layoutParams2 = null;
            ViewGroup.LayoutParams layoutParams3 = linearLayout.getLayoutParams();
            if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams3) != null) {
                layoutParams.bottomMargin = 0;
                layoutParams2 = layoutParams;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams2);
        }
    }

    public final void LJIIL() {
        LinearLayout linearLayout = this.g;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        DuxTextView duxTextView = this.h;
        if (duxTextView != null) {
            duxTextView.setText(this.a.getString(R.string.__res_0x7f1179f0));
        }
        LJII();
        LIZLLL(true);
    }

    public final void LJII() {
        long j;
        Integer displayStyle;
        QmiHandler.removeMessages2((Handler) this.p.getValue(), 0);
        Message message = new Message();
        message.what = 0;
        Handler handler = (Handler) this.p.getValue();
        VideoKeySegment videoKeySegmentLIZJ = LIZJ();
        if (videoKeySegmentLIZJ != null && (displayStyle = videoKeySegmentLIZJ.getDisplayStyle()) != null && displayStyle.intValue() == 1) {
            j = 5000;
        } else {
            j = 2000;
        }
        handler.sendMessageDelayed(message, j);
    }

    public final void LJIIIIZZ() {
        Integer displayStyle;
        Long startTime;
        VideoKeySegment videoKeySegmentLIZJ = LIZJ();
        if (videoKeySegmentLIZJ != null && (displayStyle = videoKeySegmentLIZJ.getDisplayStyle()) != null && displayStyle.intValue() == 1 && (startTime = videoKeySegmentLIZJ.getStartTime()) != null) {
            long jLongValue = startTime.longValue();
            C0YWY c0ywy = this.d;
            if (c0ywy != null) {
                c0ywy.LJIIIIZZ = (int) jLongValue;
            }
        }
    }

    public final void LJ() {
        if (SearchIterationCodeSettings.LIZIZ("fix_paid_play_btn_visible")) {
            C1181120gjT.LIZLLL("KeySegmentBubbleHelper", "[hideSeekBubbleImmdiately] fixPaidPlayBtnVisibleDisable ");
            LinearLayout linearLayout = this.g;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            QmiHandler.removeMessages2((Handler) this.p.getValue(), 0);
            LIZLLL(false);
            return;
        }
        if (LIZJ() == null) {
            return;
        }
        LinearLayout linearLayout2 = this.g;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        QmiHandler.removeMessages2((Handler) this.p.getValue(), 0);
        LIZLLL(false);
    }

    public final void LJIIJ() {
        Long startTime;
        Integer numValueOf;
        final Float fValueOf;
        boolean z;
        String str;
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        Video video;
        VideoKeySegment videoKeySegmentLIZJ = LIZJ();
        LinearLayout.LayoutParams layoutParams3 = null;
        if (videoKeySegmentLIZJ != null) {
            startTime = videoKeySegmentLIZJ.getStartTime();
        } else {
            startTime = null;
        }
        Aweme aweme = this.b;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            numValueOf = Integer.valueOf(video.getDuration());
        } else {
            numValueOf = null;
        }
        if (startTime != null && numValueOf != null && (fValueOf = Float.valueOf(startTime.longValue() / numValueOf.intValue())) != null && fValueOf.floatValue() >= 0.0f && fValueOf.floatValue() <= 1.0f) {
            if (RangesKt__RangesKt.rangeTo(0.23f, 0.77f).contains(fValueOf)) {
                VideoPlayerProgressbar videoPlayerProgressbar = this.e;
                if (videoPlayerProgressbar != null) {
                    if (ViewCompat.isLaidOut(videoPlayerProgressbar) && !videoPlayerProgressbar.isLayoutRequested()) {
                        LIZ((int) (C850710XIs.LIZLLL(videoPlayerProgressbar.getWidth()) * fValueOf.floatValue()));
                        return;
                    } else {
                        videoPlayerProgressbar.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0XqH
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
            LinearLayout linearLayout = this.g;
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
            DuxImageView duxImageView = this.i;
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
            LJIIJJI();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL() {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.module.keysegment.SearchKeySegmentBubbleHelper.LJIILIIL():void");
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message != null && message.what == 0) {
            LinearLayout linearLayout = this.g;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            LIZLLL(false);
        }
    }

    public SearchKeySegmentBubbleHelper(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.o = MusicSettings.LIZIZ().LIZ();
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 33));
    }

    public final void LIZ(int i) {
        LinearLayout linearLayout = this.g;
        int measuredWidth = 0;
        if (linearLayout != null && C812680Vnb.LIZ(Integer.valueOf(linearLayout.getWidth()), 0)) {
            LinearLayout linearLayout2 = this.g;
            if (linearLayout2 != null) {
                measuredWidth = linearLayout2.getWidth();
            }
            LIZIZ(this, i, measuredWidth);
            return;
        }
        LinearLayout linearLayout3 = this.g;
        if (linearLayout3 != null) {
            linearLayout3.measure(0, 0);
        }
        LinearLayout linearLayout4 = this.g;
        if (linearLayout4 != null) {
            measuredWidth = linearLayout4.getMeasuredWidth();
        }
        LIZIZ(this, i, measuredWidth);
    }

    public final void LJIIIZ(C871930Y2i status) {
        Integer displayStyle;
        Long startTime;
        Intrinsics.checkNotNullParameter(status, "status");
        VideoKeySegment videoKeySegmentLIZJ = LIZJ();
        if (videoKeySegmentLIZJ != null && (displayStyle = videoKeySegmentLIZJ.getDisplayStyle()) != null && displayStyle.intValue() == 1 && (startTime = videoKeySegmentLIZJ.getStartTime()) != null) {
            status.LIZIZ = startTime.longValue();
        }
    }

    public final void LIZLLL(boolean z) {
        ViewGroup viewGroupInvoke;
        Video video;
        Function0<? extends View> function0;
        View viewInvoke;
        ViewGroup viewGroupInvoke2;
        View viewInvoke2;
        if (z) {
            Function0<? extends View> function02 = this.j;
            if (function02 != null && (viewInvoke2 = function02.invoke()) != null) {
                viewInvoke2.setVisibility(8);
            }
            Function0<? extends ViewGroup> function03 = this.k;
            if (function03 != null && (viewGroupInvoke2 = function03.invoke()) != null) {
                viewGroupInvoke2.setVisibility(8);
                return;
            }
            return;
        }
        Aweme aweme = this.b;
        if (aweme != null && (video = aweme.getVideo()) != null && C812680Vnb.LIZ(Integer.valueOf(video.getDuration()), Integer.valueOf(this.o * 1000)) && (function0 = this.j) != null && (viewInvoke = function0.invoke()) != null) {
            viewInvoke.setVisibility(0);
        }
        Function0<? extends ViewGroup> function04 = this.k;
        if (function04 == null || (viewGroupInvoke = function04.invoke()) == null) {
            return;
        }
        viewGroupInvoke.setVisibility(0);
    }

    public final void LJFF(boolean z) {
        String str;
        String str2;
        String str3;
        String str4;
        String aid;
        Integer numValueOf;
        String aid2;
        String str5;
        String str6;
        Integer displayStyle;
        if (z) {
            str = "progress_button_show";
        } else {
            str = "progress_button_click";
        }
        VideoKeySegment videoKeySegmentLIZJ = LIZJ();
        if (videoKeySegmentLIZJ != null && (displayStyle = videoKeySegmentLIZJ.getDisplayStyle()) != null && displayStyle.intValue() == 1) {
            str2 = "from_start_play";
        } else {
            str2 = "jump_to_key_part";
        }
        SearchVideoKeySegmentMobEvent searchVideoKeySegmentMobEvent = new SearchVideoKeySegmentMobEvent(str);
        ItemMobParam itemMobParam = this.c;
        String str7 = null;
        if (itemMobParam != null) {
            str3 = itemMobParam.LJIIL;
        } else {
            str3 = null;
        }
        searchVideoKeySegmentMobEvent.LJIL(str3);
        ItemMobParam itemMobParam2 = this.c;
        if (itemMobParam2 != null) {
            str4 = itemMobParam2.LJFF;
        } else {
            str4 = null;
        }
        searchVideoKeySegmentMobEvent.searchKeyword(str4);
        Aweme aweme = this.b;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        searchVideoKeySegmentMobEvent.LJJ(aid);
        ItemMobParam itemMobParam3 = this.c;
        if (itemMobParam3 != null) {
            numValueOf = Integer.valueOf(itemMobParam3.LJIIZILJ);
        } else {
            numValueOf = null;
        }
        searchVideoKeySegmentMobEvent.rank(numValueOf);
        Aweme aweme2 = this.b;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        } else {
            aid2 = null;
        }
        searchVideoKeySegmentMobEvent.groupId(aid2);
        ItemMobParam itemMobParam4 = this.c;
        if (itemMobParam4 != null) {
            str5 = itemMobParam4.LJIILJJIL;
        } else {
            str5 = null;
        }
        searchVideoKeySegmentMobEvent.appendCustomParams("request_id", str5);
        ItemMobParam itemMobParam5 = this.c;
        if (itemMobParam5 != null) {
            str6 = itemMobParam5.LJII;
        } else {
            str6 = null;
        }
        searchVideoKeySegmentMobEvent.enterFrom(str6);
        SearchVideoKeySegmentMobEvent searchVideoKeySegmentMobEvent2 = searchVideoKeySegmentMobEvent;
        ItemMobParam itemMobParam6 = this.c;
        if (itemMobParam6 != null) {
            str7 = itemMobParam6.LJIILJJIL;
        }
        searchVideoKeySegmentMobEvent2.imprId(str7);
        searchVideoKeySegmentMobEvent2.getClass();
        searchVideoKeySegmentMobEvent2.LJ("button_type", str2, InterfaceC1992507kW.LIZ);
        searchVideoKeySegmentMobEvent2.post();
    }

    public static final void LIZIZ(SearchKeySegmentBubbleHelper searchKeySegmentBubbleHelper, int i, int i2) {
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        LinearLayout linearLayout = searchKeySegmentBubbleHelper.g;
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
        DuxImageView duxImageView = searchKeySegmentBubbleHelper.i;
        if (duxImageView != null) {
            ViewGroup.LayoutParams layoutParams5 = duxImageView.getLayoutParams();
            if ((layoutParams5 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams5) != null) {
                layoutParams.gravity = 1;
                layoutParams3 = layoutParams;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams3);
        }
        searchKeySegmentBubbleHelper.LJIIJJI();
    }
}

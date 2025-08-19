package com.bytedance.dux.popupNotice;

import O.O;
import X.C1111104Gc;
import X.C1EI9;
import X.CountDownTimerC1325370kU8;
import X.InterfaceC21314718Ms;
import X.InterfaceC2285111EPq;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.CountDownTimer;
import android.os.DeadObjectException;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.common.DuxConfig;
import com.bytedance.dux.common.PadAdaptScene;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.snackbar_control.NoticeGlobalInterceptorImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS426S0000000_13;
import kotlin.jvm.internal.AFLambdaS451S0000000_38;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes46.dex */
public final class DuxPopupNotice {
    public static final Companion Companion = new Companion(0);
    public static final float LJIIIIZZ = TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    public static final int LJIIIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final INoticeGlobalInterceptor LJIIJ;
    public static WeakReference<DuxPopupNotice> LJIIJJI;
    public static final Function2<Context, BreakPointUpdate, Integer> LJIIL;
    public static final Function2<Context, BreakPointUpdate, Integer> LJIILIIL;
    public static final Lambda LJIILJJIL;
    public final Builder LIZ;
    public final PopupWindow LIZIZ;
    public final View LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public boolean LJFF;
    public CountDownTimerC1325370kU8 LJI;
    public final Observer<BreakPointUpdate> LJII;

    public static CountDownTimer com_bytedance_dux_popupNotice_DuxPopupNotice$Timer_fork_by_transmit_start(CountDownTimerC1325370kU8 countDownTimerC1325370kU8) {
        if (countDownTimerC1325370kU8 != null) {
            CallbackContextCarrier.captureAndSet(countDownTimerC1325370kU8);
        }
        return countDownTimerC1325370kU8.start();
    }

    public static final class Builder {
        public final Activity LIZ;
        public final NoticeExtra LIZIZ;
        public Drawable LIZJ;
        public Drawable LIZLLL;
        public Function1<? super ImageView, Unit> LJ;
        public Function1<? super TextView, Unit> LJFF;
        public String LJI;
        public Function1<? super TextView, Unit> LJII;
        public Function1<? super DuxPopupNotice, Unit> LJIIIIZZ;
        public Drawable LJIIIZ;
        public Function1<? super ImageView, Unit> LJIIJ;
        public String LJIIJJI;
        public Function1<? super DuxButton, Unit> LJIIL;
        public Function1<? super DuxPopupNotice, Unit> LJIILIIL;
        public View LJIILJJIL;
        public View LJIILL;
        public int LJIILLIIL;
        public int LJIIZILJ;
        public int LJIJ;
        public InterfaceC2285111EPq LJIJI;
        public InterfaceC21314718Ms LJIJJ;
        public int LJIJJLI;
        public int LJIL;
        public boolean LJJ;
        public final Integer LJJI;
        public boolean LJJIFFI;
        public boolean LJJII;
        public boolean LJJIII;
        public boolean LJJIIJ;
        public DuxPopupNotice LJJIIJZLJL;
        public final Function0<Unit> LJJIIZ;
        public long duration;
        public boolean enableAutoDismiss;
        public boolean isOutsideTouchable;
        public CharSequence leftTitle;
        public View leftView;
        public Function1<? super DuxPopupNotice, Unit> popViewClickAction;
        public boolean useButtonStyleAtEnd;

        public final Function1<View, Unit> getBackgroundAttrs() {
            return null;
        }

        public final boolean isMultiSplitScreenOpen() {
            return false;
        }

        public final void setFixBreakPointChange(boolean z) {
        }

        public final View getAnchorView() {
            return this.LJIILJJIL;
        }

        public final Integer getAnimationStyle() {
            return this.LJJI;
        }

        public final boolean getAutoSwitchDayNight() {
            return this.LJJII;
        }

        public final Drawable getBackground() {
            return this.LIZJ;
        }

        public final InterfaceC2285111EPq getCallback() {
            return this.LJIJI;
        }

        public final boolean getCloseLastNotice() {
            return this.LJJIII;
        }

        public final Activity getContext$dux_release() {
            return this.LIZ;
        }

        public final long getDuration() {
            return this.duration;
        }

        public final boolean getEnableAutoDismiss() {
            return this.enableAutoDismiss;
        }

        public final NoticeExtra getExtra() {
            return this.LIZIZ;
        }

        public final int getGravity() {
            return this.LJIILLIIL;
        }

        public final int getHeight() {
            return this.LJIL;
        }

        public final InterfaceC21314718Ms getHideCallback() {
            return this.LJIJJ;
        }

        public final Function1<DuxPopupNotice, Unit> getLeftAction() {
            return this.LJIIIIZZ;
        }

        public final Drawable getLeftIcon() {
            return this.LIZLLL;
        }

        public final Function1<ImageView, Unit> getLeftIconAttrs() {
            return this.LJ;
        }

        public final String getLeftSubTitle() {
            return this.LJI;
        }

        public final Function1<TextView, Unit> getLeftSubTitleAttrs() {
            return this.LJII;
        }

        public final Function1<TextView, Unit> getLeftTextAttrs() {
            return this.LJFF;
        }

        public final CharSequence getLeftTitle() {
            return this.leftTitle;
        }

        public final View getLeftView() {
            return this.leftView;
        }

        public final boolean getLimitLargeFontScale() {
            return this.LJJIIJ;
        }

        public final View getParentView() {
            return this.LJIILL;
        }

        public final Function1<DuxPopupNotice, Unit> getPopViewClickAction() {
            return this.popViewClickAction;
        }

        public final DuxPopupNotice getPopupNoticeDelegate() {
            return this.LJJIIJZLJL;
        }

        public final Function1<DuxPopupNotice, Unit> getRightAction() {
            return this.LJIILIIL;
        }

        public final Drawable getRightIcon() {
            return this.LJIIIZ;
        }

        public final Function1<ImageView, Unit> getRightIconAttrs() {
            return this.LJIIJ;
        }

        public final Function1<DuxButton, Unit> getRightTextAttrs() {
            return this.LJIIL;
        }

        public final String getRightTitle() {
            return this.LJIIJJI;
        }

        public final boolean getUseButtonStyleAtEnd() {
            return this.useButtonStyleAtEnd;
        }

        public final int getWidth() {
            return this.LJIJJLI;
        }

        public final int getXOffset() {
            return this.LJIIZILJ;
        }

        public final int getYOffset() {
            return this.LJIJ;
        }

        public final boolean isFocusable() {
            return this.LJJ;
        }

        public final boolean isOutsideTouchable() {
            return this.isOutsideTouchable;
        }

        public final DuxPopupNotice build() {
            if (this.LJIILJJIL == null && this.LJJIFFI) {
                this.LJJIIZ.invoke();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("build: anchorView is null, using defaultAnchorView=");
                sb.append(this.LJIILJJIL);
                C1EI9.LIZ("DuxPopupNotice", StringBuilderCache.release(sb));
            }
            DuxPopupNotice duxPopupNotice = new DuxPopupNotice(this);
            this.LJJIIJZLJL = duxPopupNotice;
            return duxPopupNotice;
        }

        public final void setAnchorView(View view) {
            this.LJIILJJIL = view;
        }

        public final void setAutoSwitchDayNight(boolean z) {
            this.LJJII = z;
        }

        public final void setBackground(Drawable drawable) {
            this.LIZJ = drawable;
        }

        public final void setCallback(InterfaceC2285111EPq interfaceC2285111EPq) {
            this.LJIJI = interfaceC2285111EPq;
        }

        public final void setCloseLastNotice(boolean z) {
            this.LJJIII = z;
        }

        public final void setDuration(long j) {
            this.duration = j;
        }

        public final void setEnableAutoDismiss(boolean z) {
            this.enableAutoDismiss = z;
        }

        public final void setFocusable(boolean z) {
            this.LJJ = z;
        }

        public final void setGravity(int i) {
            this.LJIILLIIL = i;
        }

        public final void setHeight(int i) {
            this.LJIL = i;
        }

        public final void setHideCallback(InterfaceC21314718Ms interfaceC21314718Ms) {
            this.LJIJJ = interfaceC21314718Ms;
        }

        public final void setLeftAction(Function1<? super DuxPopupNotice, Unit> function1) {
            this.LJIIIIZZ = function1;
        }

        public final void setLeftIcon(Drawable drawable) {
            this.LIZLLL = drawable;
        }

        public final void setLeftIconAttrs(Function1<? super ImageView, Unit> function1) {
            this.LJ = function1;
        }

        public final void setLeftSubTitle(String str) {
            this.LJI = str;
        }

        public final void setLeftSubTitleAttrs(Function1<? super TextView, Unit> function1) {
            this.LJII = function1;
        }

        public final void setLeftTextAttrs(Function1<? super TextView, Unit> function1) {
            this.LJFF = function1;
        }

        public final void setLeftTitle(CharSequence charSequence) {
            this.leftTitle = charSequence;
        }

        public final void setLeftView(View view) {
            this.leftView = view;
        }

        public final void setLimitLargeFontScale(boolean z) {
            this.LJJIIJ = z;
        }

        public final void setOutsideTouchable(boolean z) {
            this.isOutsideTouchable = z;
        }

        public final void setPopViewClickAction(Function1<? super DuxPopupNotice, Unit> function1) {
            this.popViewClickAction = function1;
        }

        public final void setRightAction(Function1<? super DuxPopupNotice, Unit> function1) {
            this.LJIILIIL = function1;
        }

        public final void setRightIcon(Drawable drawable) {
            this.LJIIIZ = drawable;
        }

        public final void setRightIconAttrs(Function1<? super ImageView, Unit> function1) {
            this.LJIIJ = function1;
        }

        public final void setRightTextAttrs(Function1<? super DuxButton, Unit> function1) {
            this.LJIIL = function1;
        }

        public final void setRightTitle(String str) {
            this.LJIIJJI = str;
        }

        public final void setUseButtonStyleAtEnd(boolean z) {
            this.useButtonStyleAtEnd = z;
        }

        public final void setUseDefaultAnchorView(boolean z) {
            this.LJJIFFI = z;
        }

        public final void setWidth(int i) {
            this.LJIJJLI = i;
        }

        public final void setXOffset(int i) {
            this.LJIIZILJ = i;
        }

        public final void setYOffset(int i) {
            this.LJIJ = i;
        }

        public final void setParentView(View view) {
            this.LJIILL = view;
            this.LJJIFFI = false;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(Activity context) {
            this(context, null);
            Intrinsics.checkNotNullParameter(context, "context");
        }

        public final Builder setLeftIcon(int i) {
            Drawable drawable = ContextCompat.getDrawable(this.LIZ, i);
            if (drawable != null) {
                this.LIZLLL = drawable;
            }
            return this;
        }

        public final Builder setRightIcon(int i) {
            Drawable drawable = ContextCompat.getDrawable(this.LIZ, i);
            if (drawable != null) {
                this.LJIIIZ = drawable;
            }
            return this;
        }

        public final Builder setRightTitle(int i) {
            this.LJIIJJI = this.LIZ.getString(i);
            return this;
        }

        public Builder(Activity context, NoticeExtra noticeExtra) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.LIZ = context;
            this.LIZIZ = noticeExtra;
            this.LJIILLIIL = 81;
            this.LJIJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            this.duration = 5000L;
            this.LJIJJLI = Math.min(DuxUnitExtensionKt.LIZJ(context) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 556, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            this.LJIL = -2;
            this.enableAutoDismiss = true;
            this.LJJI = Integer.valueOf(R.style.__res_0x7f1204cf);
            this.LJJIFFI = true;
            this.LJJIIZ = new ALambdaS851S0100000_20(this, 63);
        }

        public final Builder setParentView(int i, int i2, int i3, View parentView) {
            Intrinsics.checkNotNullParameter(parentView, "parentView");
            setParentView(parentView);
            this.LJIIZILJ = i;
            this.LJIJ = i2;
            this.LJIILLIIL = i3;
            return this;
        }
    }

    public final Builder builder() {
        return this.LIZ;
    }

    public final Object originImpl() {
        return this.LIZIZ;
    }

    public final View originView() {
        return this.LIZJ;
    }

    /* loaded from: classes42.dex */
    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }

        public static void LIZ() {
            DuxPopupNotice duxPopupNotice;
            WeakReference<DuxPopupNotice> weakReference = DuxPopupNotice.LJIIJJI;
            if (weakReference != null && (duxPopupNotice = weakReference.get()) != null && duxPopupNotice.isShowing()) {
                duxPopupNotice.hide(HideReason.HIDE_AUTO);
            }
        }
    }

    public final void hide() {
        hide(HideReason.HIDE_MANUAL);
    }

    public final boolean isShowing() {
        return this.LIZIZ.isShowing();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes14.dex */
    public static final class HideReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ HideReason[] $VALUES;
        public static final HideReason HIDE_AUTO;
        public static final HideReason HIDE_CONFLICT;
        public static final HideReason HIDE_MANUAL;

        public static EnumEntries<HideReason> getEntries() {
            return $ENTRIES;
        }

        public static HideReason[] values() {
            return (HideReason[]) $VALUES.clone();
        }

        static {
            HideReason hideReason = new HideReason("HIDE_AUTO", 0);
            HIDE_AUTO = hideReason;
            HideReason hideReason2 = new HideReason("HIDE_MANUAL", 1);
            HIDE_MANUAL = hideReason2;
            HideReason hideReason3 = new HideReason("HIDE_CONFLICT", 2);
            HIDE_CONFLICT = hideReason3;
            HideReason[] hideReasonArr = {hideReason, hideReason2, hideReason3};
            $VALUES = hideReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(hideReasonArr);
        }

        public static HideReason valueOf(String str) {
            return (HideReason) Enum.valueOf(HideReason.class, str);
        }

        public HideReason(String str, int i) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [kotlin.jvm.functions.Function2<android.content.Context, com.bytedance.dux.window.bean.BreakPointUpdate, java.lang.Integer>, kotlin.jvm.internal.AFLambdaS451S0000000_38] */
    static {
        INoticeGlobalInterceptor iNoticeGlobalInterceptorLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INoticeGlobalInterceptor.class, false);
        if (serviceFromMap != null) {
            iNoticeGlobalInterceptorLIZIZ = (INoticeGlobalInterceptor) serviceFromMap;
        } else {
            iNoticeGlobalInterceptorLIZIZ = NoticeGlobalInterceptorImpl.LIZIZ();
        }
        LJIIJ = iNoticeGlobalInterceptorLIZIZ;
        AFLambdaS426S0000000_13 aFLambdaS426S0000000_13 = AFLambdaS426S0000000_13.get$arr$(2);
        LJIIL = aFLambdaS426S0000000_13;
        AFLambdaS451S0000000_38 aFLambdaS451S0000000_38 = AFLambdaS451S0000000_38.get$arr$(0);
        LJIILIIL = aFLambdaS451S0000000_38;
        boolean z = DuxConfig.LIZ;
        if (DuxConfig.LIZIZ(PadAdaptScene.BOTTOM_NOTICE)) {
            aFLambdaS426S0000000_13 = aFLambdaS451S0000000_38;
        }
        LJIILJJIL = aFLambdaS426S0000000_13;
    }

    public final void limitLargeFontScaleIfNeed() {
        if (!this.LIZ.getLimitLargeFontScale()) {
            return;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZJ, R.id.tv_left);
        if (textView != null) {
            C1111104Gc.LIZJ(textView, 15.0f);
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZJ, R.id._2kk_res_0x7f0ab9b5);
        if (textView2 != null) {
            C1111104Gc.LIZJ(textView2, 13.0f);
        }
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZJ, R.id.tv_right);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZJ, R.id.nf__res_0x7f0a5a76);
        if (this.LIZ.getUseButtonStyleAtEnd()) {
            Intrinsics.checkNotNull(textView3);
            C1111104Gc.LIZJ(textView3, 13.0f);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            C1111104Gc.LIZ(16, 16, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            return;
        }
        Intrinsics.checkNotNull(textView3);
        C1111104Gc.LIZJ(textView3, 15.0f);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        C1111104Gc.LIZ(12, 12, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [X.0kU8] */
    public final DuxPopupNotice show() {
        View viewFindViewById;
        int i;
        int xOffset;
        WeakReference<DuxPopupNotice> weakReference;
        DuxPopupNotice duxPopupNotice;
        INoticeGlobalInterceptor iNoticeGlobalInterceptor = LJIIJ;
        if ((iNoticeGlobalInterceptor != null && iNoticeGlobalInterceptor.LIZ(this)) || isShowing() || this.LIZ.getDuration() <= 0) {
            return this;
        }
        if (this.LIZ.getCloseLastNotice() && (weakReference = LJIIJJI) != null && (duxPopupNotice = weakReference.get()) != null && duxPopupNotice.isShowing()) {
            duxPopupNotice.hide(HideReason.HIDE_CONFLICT);
        }
        InterfaceC2285111EPq callback = this.LIZ.getCallback();
        if (callback != null) {
            callback.LIZ(this);
        }
        if (this.LIZ.getDuration() != Long.MAX_VALUE && this.LIZ.getEnableAutoDismiss()) {
            CountDownTimerC1325370kU8 countDownTimerC1325370kU8 = this.LJI;
            if (countDownTimerC1325370kU8 != null) {
                countDownTimerC1325370kU8.cancel();
            }
            final long duration = this.LIZ.getDuration();
            final long jComputeCountdownInterval = computeCountdownInterval(this.LIZ.getDuration());
            ?? r11 = new CountDownTimer(duration, jComputeCountdownInterval) { // from class: X.0kU8
                public AsyncContext _async_context;

                @Override // android.os.CountDownTimer
                public final void onTick(long j) {
                }

                @Override // android.os.CountDownTimer
                public final void onFinish() {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        this.LIZ.hide(DuxPopupNotice.HideReason.HIDE_AUTO);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }
            };
            this.LJI = r11;
            com_bytedance_dux_popupNotice_DuxPopupNotice$Timer_fork_by_transmit_start(r11);
        }
        try {
            View anchorView = this.LIZ.getAnchorView();
            if (anchorView != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("using anchor=");
                sb.append(anchorView);
                C1EI9.LIZ("DuxPopupNotice", StringBuilderCache.release(sb));
                if (this.LIZ.isMultiSplitScreenOpen()) {
                    int width = this.LIZ.getWidth();
                    DuxWindowAdaptManager.INSTANCE.getClass();
                    i = (-(width - DuxWindowAdaptManager.LJI(null).LIZJ)) / 2;
                    xOffset = this.LIZ.getXOffset();
                } else {
                    i = (-(this.LIZ.getWidth() - anchorView.getWidth())) / 2;
                    xOffset = this.LIZ.getXOffset();
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(this.LIZIZ, anchorView, i + xOffset, (-Math.abs(this.LIZ.getYOffset())) - this.LJ, 81);
            } else {
                View parentView = this.LIZ.getParentView();
                if (parentView != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("using anchor=");
                    sb2.append(parentView);
                    C1EI9.LIZ("DuxPopupNotice", StringBuilderCache.release(sb2));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this.LIZIZ, parentView, this.LIZ.getGravity(), this.LIZ.getXOffset(), this.LIZ.getYOffset());
                } else {
                    Activity context$dux_release = this.LIZ.getContext$dux_release();
                    if ((context$dux_release instanceof Activity) && context$dux_release != null && (viewFindViewById = context$dux_release.findViewById(android.R.id.content)) != null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("using anchor=");
                        sb3.append(viewFindViewById);
                        C1EI9.LIZ("DuxPopupNotice", StringBuilderCache.release(sb3));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this.LIZIZ, viewFindViewById, this.LIZ.getGravity(), this.LIZ.getXOffset(), this.LIZ.getYOffset());
                    } else {
                        C1EI9.LIZIZ("DuxPopupNotice", "both anchorView and parentView are null", null);
                    }
                }
            }
            if (isShowing()) {
                LJIIJJI = new WeakReference<>(this);
            }
        } catch (DeadObjectException e) {
            CatcherTrace.reportThrowable(e, "c.b.du.pop9.dux7", "s", "android/os/DeadObjectException", ProfileManager.VERSION);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Try DeadObjectException occur, ");
            sb4.append(e.getMessage());
            ToolsExtKt.LIZ(StringBuilderCache.release(sb4));
            ToolsExtKt.LIZ("DuxPopupNotice, showAsDropDown exception occur, try showAtLocation");
            if (DuxConfig.LIZ()) {
                throw e;
            }
        } catch (RuntimeException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.du.pop9.dux7", "s", "java/lang/RuntimeException", ProfileManager.VERSION);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("Try runtimeException occur, ");
            sb5.append(e2.getMessage());
            ToolsExtKt.LIZ(StringBuilderCache.release(sb5));
            ToolsExtKt.LIZ("DuxPopupNotice, showAsDropDown exception occur, try showAtLocation");
            if (DuxConfig.LIZ()) {
                throw e2;
            }
        }
        this.LIZJ.announceForAccessibility(this.LIZLLL);
        InterfaceC2285111EPq callback2 = this.LIZ.getCallback();
        if (callback2 != null) {
            callback2.LIZLLL(this);
        }
        return this;
    }

    public final long computeCountdownInterval(long j) {
        if (j / 10 == 0) {
            return 1L;
        }
        return (long) Math.pow(10.0d, ((int) Math.log10(j)) - 1);
    }

    public final void hide(HideReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!isShowing()) {
            return;
        }
        this.LJFF = true;
        InterfaceC2285111EPq callback = this.LIZ.getCallback();
        if (callback != null) {
            callback.LIZIZ(this);
        }
        InterfaceC21314718Ms hideCallback = this.LIZ.getHideCallback();
        if (hideCallback != null) {
            hideCallback.LIZIZ(this, reason);
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(this.LIZIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.du.pop9.dux7", "hi", "java/lang/Exception", ProfileManager.VERSION);
            C1EI9.LIZIZ("DuxPopupNotice", O.C("hide: ", e.getMessage()), e);
        }
        CountDownTimerC1325370kU8 countDownTimerC1325370kU8 = this.LJI;
        if (countDownTimerC1325370kU8 != null) {
            countDownTimerC1325370kU8.cancel();
        }
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        DuxWindowAdaptManager.LJIJ(this.LJII);
        InterfaceC2285111EPq callback2 = this.LIZ.getCallback();
        if (callback2 != null) {
            callback2.LIZJ(this);
        }
        InterfaceC21314718Ms hideCallback2 = this.LIZ.getHideCallback();
        if (hideCallback2 != null) {
            hideCallback2.LIZ(this, reason);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00f5, code lost:
    
        r9 = r8.getLayoutParams();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00fb, code lost:
    
        if ((r9 instanceof android.view.ViewGroup.MarginLayoutParams) == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00fd, code lost:
    
        r9 = (android.view.ViewGroup.MarginLayoutParams) r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ff, code lost:
    
        if (r9 == null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0101, code lost:
    
        r9.setMarginStart(kotlin.math.MathKt__MathJVMKt.roundToInt(android.util.TypedValue.applyDimension(1, 8, com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        r3 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0116, code lost:
    
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r8, r3);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public DuxPopupNotice(com.bytedance.dux.popupNotice.DuxPopupNotice.Builder r11) {
        /*
            Method dump skipped, instructions count: 1098
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.dux.popupNotice.DuxPopupNotice.<init>(com.bytedance.dux.popupNotice.DuxPopupNotice$Builder):void");
    }
}

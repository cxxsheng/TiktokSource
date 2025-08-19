package com.bytedance.dux.vacant;

import X.C0XNL;
import X.C845720Wzn;
import X.ViewOnLayoutChangeListenerC845700Wzl;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.api.DuxComponent;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.largefont.DuxLargeFontHelper;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DuxVacantView extends ConstraintLayout {
    public static final DuxComponent k = DuxComponent.VACANT_VIEW;
    public final boolean a;
    public final ConstraintLayout b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final DuxButton f;
    public final TextView g;
    public boolean h;
    public boolean i;
    public final Lazy j;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DuxVacantView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, null, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void disableAutoFitImageSize() {
        this.i = false;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class StatusImageSize {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ StatusImageSize[] $VALUES;
        public static final StatusImageSize LARGE;
        public static final StatusImageSize SMALL;
        public static final StatusImageSize STANDARD;
        public final int height;
        public final int width;

        public static EnumEntries<StatusImageSize> getEntries() {
            return $ENTRIES;
        }

        public final int getHeight() {
            return this.height;
        }

        public final int getWidth() {
            return this.width;
        }

        public static StatusImageSize[] values() {
            return (StatusImageSize[]) $VALUES.clone();
        }

        static {
            StatusImageSize statusImageSize = new StatusImageSize("LARGE", 0, ReportExperiment.MASK_REPORT, BalanceExecutionNormalLow.ID);
            LARGE = statusImageSize;
            StatusImageSize statusImageSize2 = new StatusImageSize("SMALL", 1, 192, 128);
            SMALL = statusImageSize2;
            StatusImageSize statusImageSize3 = new StatusImageSize("STANDARD", 2, 80, 80);
            STANDARD = statusImageSize3;
            StatusImageSize[] statusImageSizeArr = {statusImageSize, statusImageSize2, statusImageSize3};
            $VALUES = statusImageSizeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(statusImageSizeArr);
        }

        public static StatusImageSize valueOf(String str) {
            return (StatusImageSize) Enum.valueOf(StatusImageSize.class, str);
        }

        public StatusImageSize(String str, int i, int i2, int i3) {
            this.width = i2;
            this.height = i3;
        }
    }

    public final DuxButton getBtnView() {
        return this.f;
    }

    public final TextView getDescView() {
        return this.e;
    }

    public final TextView getSolutionEntranceView() {
        return this.g;
    }

    public final ImageView getStatusImageView() {
        return this.c;
    }

    public final TextView getTitleView() {
        return this.d;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Alignment {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Alignment[] $VALUES;
        public static final Alignment BOTTOM;
        public static final Alignment CENTER;
        public static final Alignment TOP;

        public static EnumEntries<Alignment> getEntries() {
            return $ENTRIES;
        }

        public static Alignment[] values() {
            return (Alignment[]) $VALUES.clone();
        }

        static {
            Alignment alignment = new Alignment("TOP", 0);
            TOP = alignment;
            Alignment alignment2 = new Alignment("CENTER", 1);
            CENTER = alignment2;
            Alignment alignment3 = new Alignment("BOTTOM", 2);
            BOTTOM = alignment3;
            Alignment[] alignmentArr = {alignment, alignment2, alignment3};
            $VALUES = alignmentArr;
            $ENTRIES = EnumEntriesKt.enumEntries(alignmentArr);
        }

        public static Alignment valueOf(String str) {
            return (Alignment) Enum.valueOf(Alignment.class, str);
        }

        public Alignment(String str, int i) {
        }
    }

    private final ViewOnLayoutChangeListenerC845700Wzl getLegacyLayoutChangeListener() {
        return (ViewOnLayoutChangeListenerC845700Wzl) this.j.getValue();
    }

    public final int getScreenHeight() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return DuxUnitExtensionKt.LIZIZ(context);
    }

    private final void setAdaptLargeFontInternal(boolean z) {
        Lazy lazy = DuxLargeFontHelper.LIZ;
        this.h = DuxLargeFontHelper.LIZ(k, Boolean.valueOf(z));
    }

    public final void setDesc(String desc) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.e.setText(desc);
    }

    public final void setOnGuideBtnClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f, listener);
    }

    public final void setOnSolutionTextClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.g, listener);
    }

    public final void setStatusImage(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        this.c.setImageDrawable(drawable);
    }

    public final void setTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.d.setText(title);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.du.vacant.DuxVacantView", "com_bytedance_dux_vacant_DuxVacantView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setAlignment(Alignment alignment) {
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        int i = C845720Wzn.LIZ[alignment.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ConstraintSet constraintSet = new ConstraintSet();
                    constraintSet.clone(this);
                    constraintSet.connect(this.b.getId(), 4, 0, 4);
                    constraintSet.connect(this.b.getId(), 3, 0, 3);
                    constraintSet.applyTo(this);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            ConstraintSet constraintSet2 = new ConstraintSet();
            constraintSet2.clone(this);
            constraintSet2.clear(this.b.getId(), 4);
            constraintSet2.connect(this.b.getId(), 3, 0, 3);
            constraintSet2.applyTo(this);
            return;
        }
        ConstraintSet constraintSet3 = new ConstraintSet();
        constraintSet3.clone(this);
        constraintSet3.clear(this.b.getId(), 3);
        constraintSet3.connect(this.b.getId(), 4, 0, 4);
        constraintSet3.applyTo(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x035f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setStatusImageSize(com.bytedance.dux.vacant.DuxVacantView.StatusImageSize r14) {
        /*
            Method dump skipped, instructions count: 908
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.dux.vacant.DuxVacantView.setStatusImageSize(com.bytedance.dux.vacant.DuxVacantView$StatusImageSize):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DuxVacantView(Context context, AttributeSet attributeSet, Boolean bool, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        bool = (i & 4) != 0 ? null : bool;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet);
        this.a = false;
        Lazy lazy = DuxLargeFontHelper.LIZ;
        this.h = DuxLargeFontHelper.LIZ(k, bool);
        StatusImageSize statusImageSize = StatusImageSize.LARGE;
        this.i = true;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 64));
        ViewGroup.inflate(context, R.layout.__res_0x7f0d0c43, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04010c, R.attr.__res_0x7f04085e});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            setAdaptLargeFontInternal(typedArrayObtainStyledAttributes.getBoolean(0, false));
        }
        this.a = typedArrayObtainStyledAttributes.getBoolean(1, false);
        typedArrayObtainStyledAttributes.recycle();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-1, -1));
        if (getId() == -1) {
            setId(ViewGroup.generateViewId());
            SceneContextHookUtil.setViewInvokePoint(this, "com.bytedance.dux.vacant.DuxVacantView.<init>()");
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nlg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_desc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ci6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = (DuxButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2_m_res_0x7f0abe4a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._01__res_0x7f0aafea);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        ConstraintLayout constraintLayout = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.b = constraintLayout;
        if (!this.h) {
            constraintLayout.addOnLayoutChangeListener(getLegacyLayoutChangeListener());
        }
    }
}

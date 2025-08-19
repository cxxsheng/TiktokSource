package com.ss.android.ugc.aweme.privacy.permissions.mate.ui;

import X.AbstractC2256011DBs;
import X.C0XNL;
import X.C2255961DBn;
import X.C2255971DBo;
import X.C2255981DBp;
import X.C2256041DBv;
import X.InterfaceC19378810kx;
import X.InterfaceC2255891DBg;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MatePublishPermissionItemView extends FrameLayout implements InterfaceC2255891DBg {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public C2255961DBn h;

    @Override // X.InterfaceC2255891DBg
    public View getTargetView() {
        return this;
    }

    private final DuxCheckBox getCheckBox() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxCheckBox) value;
    }

    private final IgnoreTouchFrameLayout getFlCheckBoxContainer() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IgnoreTouchFrameLayout) value;
    }

    private final ImageView getIvEnd() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    private final View getIvSubtitleArrow() {
        return (View) this.d.getValue();
    }

    private final View getLlSubtitle() {
        return (View) this.b.getValue();
    }

    private final TextView getTvSubtitle() {
        return (TextView) this.c.getValue();
    }

    private final TextView getTvTitle() {
        return (TextView) this.a.getValue();
    }

    @Override // X.InterfaceC2255891DBg
    public final void refresh() {
        boolean z;
        C2255961DBn c2255961DBn = this.h;
        if (c2255961DBn != null) {
            this.h = c2255961DBn;
            AbstractC2256011DBs abstractC2256011DBs = c2255961DBn.LJFF;
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.m_m_res_0x7f0a58f2);
            ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.m_n_res_0x7f0a58f3);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._38__res_0x7f0ac3eb);
            if (abstractC2256011DBs instanceof C2255981DBp) {
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(((C2255981DBp) abstractC2256011DBs).LIZ);
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                lightenImageRequestBuilderLoad.intoImageView(imageView);
                lightenImageRequestBuilderLoad.display();
            } else if (abstractC2256011DBs instanceof C2255971DBo) {
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                }
                C2255971DBo c2255971DBo = (C2255971DBo) abstractC2256011DBs;
                if (c2255971DBo.LIZIZ != 0 && c2255971DBo.LIZ != 0) {
                    InterfaceC19378810kx relationUtils = RelationService.INSTANCE.getRelationUtils();
                    int i = c2255971DBo.LIZ;
                    int i2 = c2255971DBo.LIZIZ;
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    imageView2.setImageDrawable(relationUtils.LIZIZ(i, i2, context));
                } else {
                    int i3 = c2255971DBo.LIZ;
                    if (i3 != 0) {
                        imageView2.setImageResource(i3);
                    }
                }
                int i4 = c2255971DBo.LIZJ;
                if (i4 != 0) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(i4);
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
            TextView tvTitle = getTvTitle();
            if (tvTitle != null) {
                tvTitle.setText(c2255961DBn.LIZ);
            }
            String str = c2255961DBn.LIZIZ;
            if (str == null) {
                str = "";
            }
            TextView tvSubtitle = getTvSubtitle();
            if (tvSubtitle != null) {
                tvSubtitle.setText(str);
            }
            View ivSubtitleArrow = getIvSubtitleArrow();
            boolean z2 = true;
            if (ivSubtitleArrow != null) {
                if (str.length() > 0 && c2255961DBn.LIZJ) {
                    z = true;
                } else {
                    z = false;
                }
                ViewExtentionKt.LIZIZ(ivSubtitleArrow, z);
            }
            View llSubtitle = getLlSubtitle();
            if (llSubtitle != null) {
                if (str.length() <= 0) {
                    z2 = false;
                }
                ViewExtentionKt.LIZIZ(llSubtitle, z2);
            }
            if (c2255961DBn.LIZLLL instanceof C2256041DBv) {
                ImageView ivEnd = getIvEnd();
                if (ivEnd != null) {
                    ivEnd.setVisibility(8);
                }
                IgnoreTouchFrameLayout flCheckBoxContainer = getFlCheckBoxContainer();
                if (flCheckBoxContainer != null) {
                    flCheckBoxContainer.setVisibility(0);
                }
                getCheckBox().setChecked(c2255961DBn.LJ);
                return;
            }
            ImageView ivEnd2 = getIvEnd();
            if (ivEnd2 != null) {
                ivEnd2.setVisibility(0);
            }
            IgnoreTouchFrameLayout flCheckBoxContainer2 = getFlCheckBoxContainer();
            if (flCheckBoxContainer2 != null) {
                flCheckBoxContainer2.setVisibility(8);
            }
            getCheckBox().setChecked(false);
        }
    }

    public final void setData(C2255961DBn data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.h = data;
    }

    @Override // X.InterfaceC2255891DBg
    public void setOnClickListener(Function1<? super View, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        ViewExtensionFunctionsKt.onDebounceClick(500L, this, new ALambdaS885S0100000_1(block, (Function1<? super Boolean, Unit>) 247));
    }

    @Override // X.InterfaceC2255891DBg
    public void setSubtitleClickListener(Function1<? super View, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        View llSubtitle = getLlSubtitle();
        if (llSubtitle != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, llSubtitle, new ALambdaS885S0100000_1(block, (Function1<? super Boolean, Unit>) 248));
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pri.per9.mat1.ui.MatePublishPermissionItemView", "com_ss_android_ugc_aweme_privacy_permissions_mate_ui_MatePublishPermissionItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MatePublishPermissionItemView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 447));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 445));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 446));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 444));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 443));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 441));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 442));
        View.inflate(context, R.layout.__res_0x7f0d29f3, this);
        getFlCheckBoxContainer().setIgnoreTouch(true);
        getCheckBox().setSize(1);
    }
}

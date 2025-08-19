package com.ss.android.ugc.aweme.homepage.popview.dialog.center;

import X.AbstractC2243161CkB;
import X.C1C2T;
import X.C2238621Ccr;
import X.C2243261CkL;
import X.C299240BhP;
import X.InterfaceC2243381CkX;
import X.InterfaceC857550Xdm;
import Y.ACListenerS17S0300000_16;
import Y.ACListenerS29S0200000_16;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.dialog.base.AbstractDialog;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.ss.android.ugc.aweme.api.popview.DynamicPopViewIconStyle;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.homepage.popview.dialog.center.CenterPopViewBuilder;
import com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes44.dex */
public abstract class CenterPopViewBuilder extends AbstractC2243161CkB {
    public static final int LJIJJLI = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int LJIL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int LJJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 180, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));

    public abstract void LJIIL(DuxAlertDialogBuilder duxAlertDialogBuilder);

    public final Drawable LJIILIIL() {
        float f;
        int i = C2243261CkL.LIZ[this.LIZLLL.ordinal()];
        if (i != 3) {
            if (i != 4) {
                f = 0.0f;
            } else {
                f = LJIJJLI / 2;
            }
        } else {
            f = LJIL;
        }
        return C299240BhP.LIZLLL(0, 219551779, null, null, Float.valueOf(f), null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, android.app.Dialog, com.bytedance.dux.dialog.base.AbstractDialog] */
    public final InterfaceC2243381CkX LJIIJJI(Context context) {
        int i;
        final LightenImageRequestBuilder lightenImageRequestBuilderLJIIIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        duxAlertDialogBuilder.title(this.LIZ);
        duxAlertDialogBuilder.message(this.LJ);
        duxAlertDialogBuilder.horizontalButton();
        if (this.LJFF) {
            duxAlertDialogBuilder.positiveButton(this.LJI, AFLambdaS417S0000000_4.get$arr$(61));
            int i2 = this.LJII;
            if (i2 > 0) {
                duxAlertDialogBuilder.LJJIJIIJI = new C1C2T(i2 * 1000, new ALambdaS573S0200000_48(objectRef, (Ref.ObjectRef<DuxAlertDialog>) this, (CenterPopViewBuilder) 21), 22);
            }
        }
        if (this.LJIIJ) {
            duxAlertDialogBuilder.negativeButton(this.LJIIJJI, AFLambdaS417S0000000_4.get$arr$(62));
        }
        int i3 = C2243261CkL.LIZ[this.LIZLLL.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                i = 0;
            } else {
                i = 1;
            }
            if (this.LIZLLL != DynamicPopViewIconStyle.NO_ICON && (lightenImageRequestBuilderLJIIIZ = LJIIIZ()) != null) {
                duxAlertDialogBuilder.LJIILL(new InterfaceC857550Xdm() { // from class: X.1CkI
                    @Override // X.InterfaceC857550Xdm
                    public final void loadTopImg(final ImageView imageView) {
                        CircleOptions circleOptionsBuild;
                        Intrinsics.checkNotNullParameter(imageView, "imageView");
                        imageView.setVisibility(0);
                        LightenImageRequestBuilder lightenImageRequestBuilder = lightenImageRequestBuilderLJIIIZ;
                        lightenImageRequestBuilder.intoImageView(imageView);
                        int i4 = C2243261CkL.LIZ[this.LIZLLL.ordinal()];
                        if (i4 != 3) {
                            if (i4 != 4) {
                                circleOptionsBuild = null;
                            } else {
                                CircleOptions.Builder builder = new CircleOptions.Builder();
                                builder.cornersRadius(CenterPopViewBuilder.LJIJJLI / 2);
                                circleOptionsBuild = builder.build();
                            }
                        } else {
                            CircleOptions.Builder builder2 = new CircleOptions.Builder();
                            builder2.cornersRadius(CenterPopViewBuilder.LJIL);
                            circleOptionsBuild = builder2.build();
                        }
                        lightenImageRequestBuilder.circle(circleOptionsBuild);
                        lightenImageRequestBuilder.LJIIZILJ = this.LJIILIIL();
                        lightenImageRequestBuilder.actualImageScaleType(ScaleType.FIT_CENTER);
                        lightenImageRequestBuilder.callerId("dynamic_pop_view");
                        final CenterPopViewBuilder centerPopViewBuilder = this;
                        lightenImageRequestBuilder.display(new DummyImageDisplayListener() { // from class: X.1CkH
                            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                            }

                            @Override // com.bytedance.lighten.core.listener.DummyImageDisplayListener, com.bytedance.lighten.core.listener.ImageDisplayListener
                            public final void onStart(Uri uri, View view) {
                                super.onStart(uri, view);
                                CenterPopViewBuilder centerPopViewBuilder2 = centerPopViewBuilder;
                                ImageView imageView2 = imageView;
                                int i5 = C2243261CkL.LIZ[centerPopViewBuilder2.LIZLLL.ordinal()];
                                if (i5 != 3 && i5 != 4) {
                                    if (i5 == 5) {
                                        int i6 = CenterPopViewBuilder.LJJ;
                                        UtilsKt.LJII(i6, i6 / 2, imageView2);
                                        return;
                                    }
                                    return;
                                }
                                int i7 = CenterPopViewBuilder.LJIJJLI;
                                UtilsKt.LJII(i7, i7, imageView2);
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                            public final void onFailed(Uri uri, View view, Throwable th) {
                                Function0<Unit> function0 = centerPopViewBuilder.LJIJJ;
                                if (function0 != null) {
                                    function0.invoke();
                                }
                                imageView.setImageDrawable(centerPopViewBuilder.LJIILIIL());
                            }
                        });
                    }
                }, i);
                if (this.LIZLLL == DynamicPopViewIconStyle.BANNER_STYLE) {
                    duxAlertDialogBuilder.LJJIZ = Float.valueOf(1.3333334f);
                    duxAlertDialogBuilder.LJIJ = true;
                }
            }
        }
        duxAlertDialogBuilder.cancelable(true);
        LJIIL(duxAlertDialogBuilder);
        duxAlertDialogBuilder.LJ = new ALambdaS879S0100000_48(this, 161);
        ?? Build = duxAlertDialogBuilder.build();
        objectRef.element = Build;
        C2238621Ccr c2238621Ccr = new C2238621Ccr(Build);
        final DuxAlertDialog duxAlertDialog = (DuxAlertDialog) objectRef.element;
        if (this.LJFF) {
            DuxButton positiveButton = duxAlertDialog.getPositiveButton();
            if (positiveButton != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(positiveButton, new ACListenerS17S0300000_16(c2238621Ccr, duxAlertDialog, this, 11));
            }
        } else {
            DuxButton positiveButton2 = duxAlertDialog.getPositiveButton();
            if (positiveButton2 != null) {
                positiveButton2.setVisibility(8);
            }
        }
        if (this.LJIIJ) {
            DuxButton negativeButton = duxAlertDialog.getNegativeButton();
            if (negativeButton != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(negativeButton, new ACListenerS17S0300000_16(c2238621Ccr, duxAlertDialog, this, 12));
            }
            if (this.LJIIL > 0) {
                c2238621Ccr.SQ(new DialogInterface.OnShowListener() { // from class: com.ss.android.ugc.aweme.homepage.popview.dialog.center.CenterPopViewBuilder$configDialogButton$3
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        DuxButton negativeButton2 = duxAlertDialog.getNegativeButton();
                        if (negativeButton2 != null) {
                            negativeButton2.LJ(new C1C2T(r5.LJIIL * 1000, new ALambdaS573S0200000_48(duxAlertDialog, this, 22), 22));
                        }
                    }
                });
            }
        } else {
            DuxButton negativeButton2 = duxAlertDialog.getNegativeButton();
            if (negativeButton2 != null) {
                negativeButton2.setVisibility(8);
            }
        }
        AbstractDialog abstractDialog = (AbstractDialog) objectRef.element;
        int i4 = C2243261CkL.LIZIZ[this.LJIILLIIL.ordinal()];
        if (i4 != 1) {
            if (i4 != 2) {
                if (i4 == 3) {
                    AbstractDialog.setCloseIconEnabled$default(abstractDialog, false, null, 2, null);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                abstractDialog.setCloseIconEnabled(true, new ACListenerS29S0200000_16(this, c2238621Ccr, 50));
                AbstractDialog.applyCloseIconStyle$default(abstractDialog, AbstractDialog.CloseIconStyle.DARK, null, null, 6, null);
            }
        } else {
            abstractDialog.setCloseIconEnabled(true, new ACListenerS29S0200000_16(this, c2238621Ccr, 49));
            AbstractDialog.applyCloseIconStyle$default(abstractDialog, AbstractDialog.CloseIconStyle.LIGHT, null, null, 6, null);
        }
        ((Dialog) objectRef.element).setCanceledOnTouchOutside(this.LJIJ);
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener((Dialog) objectRef.element, new DialogInterface.OnCancelListener() { // from class: X.0QaS
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.a.LJIIJ(PopViewCloseType.CLICK_OUTSIDE_CLOSE);
            }
        });
        return c2238621Ccr;
    }
}

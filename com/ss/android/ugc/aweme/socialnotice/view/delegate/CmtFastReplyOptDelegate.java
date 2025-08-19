package com.ss.android.ugc.aweme.socialnotice.view.delegate;

import X.C1065250dia;
import X.C1095804Af;
import X.C1317804yz;
import X.C1317904z0;
import X.C2227308hI;
import Y.AContinuationS672S0100000_24;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.view.delegate.CmtFastReplyOptDelegate;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CmtFastReplyOptDelegate {
    public static Drawable LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(630));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(628));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(627));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(629));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(631));

    public static int LIZIZ() {
        return ((Number) LIZLLL.getValue()).intValue();
    }

    static {
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.0dl9
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "CmtFastReplyOptDelegate";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                Drawable drawable = CmtFastReplyOptDelegate.LIZ;
                CmtFastReplyOptDelegate.LIZ = null;
            }
        });
    }

    @JvmStatic
    public static final void LIZLLL(AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2) {
        if (appCompatTextView != null && appCompatTextView2 != null) {
            int iIntValue = ((Number) LJ.getValue()).intValue();
            int iDp2px = UnitUtils.dp2px(4.0d);
            C1065250dia.LIZ(appCompatTextView, iDp2px, iDp2px, iDp2px, iDp2px);
            C1065250dia.LIZLLL(iIntValue, appCompatTextView2);
        }
    }

    @JvmStatic
    public static final void LIZJ(AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2) {
        if (appCompatTextView != null && appCompatTextView2 != null) {
            Lazy lazy = LJFF;
            if (((Number) lazy.getValue()).intValue() > 0) {
                appCompatTextView.setPadding(UnitUtils.dp2px(7.0d), 0, UnitUtils.dp2px(9.0d), 0);
            } else {
                appCompatTextView.setPadding(UnitUtils.dp2px(3.0d), 0, UnitUtils.dp2px(10.0d), 0);
            }
            appCompatTextView.setGravity(17);
            appCompatTextView2.setGravity(17);
            ViewGroup.LayoutParams layoutParams = appCompatTextView.getLayoutParams();
            Lazy lazy2 = LIZJ;
            layoutParams.height = ((Number) lazy2.getValue()).intValue();
            appCompatTextView2.getLayoutParams().height = ((Number) lazy2.getValue()).intValue();
            double d = 6.0d;
            if (((Number) lazy.getValue()).intValue() > 0) {
                appCompatTextView2.setPadding(UnitUtils.dp2px(6.0d), 0, UnitUtils.dp2px(8.0d), 0);
            } else {
                appCompatTextView2.setPadding(UnitUtils.dp2px(8.0d), 0, UnitUtils.dp2px(10.0d), 0);
            }
            ViewGroup.LayoutParams layoutParams2 = appCompatTextView2.getLayoutParams();
            if (layoutParams2 != null && (layoutParams2 instanceof ConstraintLayout.LayoutParams)) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams.leftMargin = UnitUtils.dp2px(8.0d);
                marginLayoutParams.setMarginStart(UnitUtils.dp2px(8.0d));
            }
            if (((Number) lazy.getValue()).intValue() <= 0) {
                d = 12.0d;
            }
            C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(appCompatTextView);
            c1317904z0LIZ.LIZJ.setCornerRadius(UnitUtils.dp2px(d));
            c1317904z0LIZ.LIZ(R.color.__res_0x7f06001d);
            c1317904z0LIZ.LIZJ();
            C1317904z0 c1317904z0LIZ2 = C1317804yz.LIZ(appCompatTextView2);
            c1317904z0LIZ2.LIZJ.setCornerRadius(UnitUtils.dp2px(d));
            c1317904z0LIZ2.LIZ(R.color.__res_0x7f06001d);
            c1317904z0LIZ2.LIZJ();
        }
    }

    @JvmStatic
    public static final void LIZ(final AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, User user) {
        LIZLLL(appCompatTextView, appCompatTextView2);
        if (appCompatTextView != null && appCompatTextView2 != null) {
            Drawable drawable = LIZ;
            UrlModel avatarThumb = null;
            if (drawable == null) {
                C1095804Af c1095804Af = new C1095804Af(LIZIZ() / 2, null);
                c1095804Af.setBounds(0, 0, LIZIZ(), LIZIZ());
                appCompatTextView.setCompoundDrawables(c1095804Af, null, null, null);
                if (user != null) {
                    avatarThumb = user.getAvatarThumb();
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(avatarThumb));
                lightenImageRequestBuilderLoad.resize(UnitUtils.dp2px(30.0d), UnitUtils.dp2px(30.0d));
                lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0dlA
                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onFailed(Throwable th) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCompleted(final Bitmap bitmap) {
                        if (bitmap == null) {
                            new Throwable();
                        }
                        float fLIZIZ = CmtFastReplyOptDelegate.LIZIZ();
                        Intrinsics.checkNotNull(bitmap);
                        final float width = fLIZIZ / bitmap.getWidth();
                        Task.call(new Callable() { // from class: X.04B4
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                Matrix matrix = new Matrix();
                                float f = width;
                                matrix.postScale(f, f);
                                Bitmap bitmap2 = bitmap;
                                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap2, 0, 0, bitmap2.getWidth(), bitmap.getWidth(), matrix, true);
                            }
                        }, Task.BACKGROUND_EXECUTOR).onSuccess(new AContinuationS672S0100000_24(appCompatTextView, 8), Task.UI_THREAD_EXECUTOR);
                    }
                });
            } else {
                appCompatTextView.setCompoundDrawables(drawable, null, null, null);
            }
            appCompatTextView.setGravity(17);
            appCompatTextView2.setGravity(17);
            appCompatTextView.setText(appCompatTextView.getContext().getResources().getString(R.string.__res_0x7f110b19));
            LIZJ(appCompatTextView, appCompatTextView2);
        }
    }
}

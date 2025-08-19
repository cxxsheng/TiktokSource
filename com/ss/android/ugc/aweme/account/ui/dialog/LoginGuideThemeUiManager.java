package com.ss.android.ugc.aweme.account.ui.dialog;

import X.C0VJ7;
import X.C1258404pP;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.View;
import android.widget.TextView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.ui.button.BackButton;
import com.ss.android.ugc.aweme.account.ui.button.CloseButton;
import com.ss.android.ugc.aweme.account.ui.theme.LoginShowThemeHelperV2;
import com.ss.android.ugc.aweme.account.ui.theme.LoginThemeResHelper;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class LoginGuideThemeUiManager {
    public static final LoginGuideThemeUiManager LIZ = new LoginGuideThemeUiManager();

    public static void LIZ(TextView textView, TextView textView2, final DuxAccountActionButton duxAccountActionButton, final C0VJ7 c0vj7) {
        String str;
        if (textView != null && LoaderUtil.INSTANCE.isNotNullOrEmpty(c0vj7.LIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            CharSequence text = textView.getText();
            Intrinsics.checkNotNull(text, "null cannot be cast to non-null type kotlin.String");
            sb.append((String) text);
            sb.append(' ');
            sb.append(c0vj7.LIZ);
            String strRelease = StringBuilderCache.release(sb);
            if (strRelease.length() < 15) {
                textView.setText(strRelease);
            }
        }
        if (duxAccountActionButton != null && LoaderUtil.INSTANCE.isNotNullOrEmpty(c0vj7.LIZIZ)) {
            TimonTransmit.android_view_View_post(duxAccountActionButton, new Runnable() { // from class: X.0BjU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    StringBuilder sb2 = StringBuilderCache.get();
                    CharSequence text2 = duxAccountActionButton.getText();
                    Intrinsics.checkNotNull(text2, "null cannot be cast to non-null type kotlin.String");
                    sb2.append((String) text2);
                    sb2.append(' ');
                    sb2.append(c0vj7.LIZIZ);
                    String strRelease2 = StringBuilderCache.release(sb2);
                    if (duxAccountActionButton.getPaint().measureText(strRelease2) < duxAccountActionButton.getMeasuredWidth() - UnitUtils.dp2px(24.0d)) {
                        duxAccountActionButton.LJ(strRelease2, strRelease2, null);
                    }
                }
            });
        }
        if (textView2 != null) {
            if (LoaderUtil.INSTANCE.isNotNullOrEmpty(c0vj7.LIZJ) && (((str = c0vj7.LIZJ) == null || str.length() < 5) && duxAccountActionButton != null && ViewExtensionsKt.isVisibile(duxAccountActionButton))) {
                textView2.setVisibility(0);
                textView2.setText(c0vj7.LIZJ);
                String str2 = c0vj7.LIZLLL;
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                textView2.setTextColor(C1258404pP.LIZIZ(str2, "#FE2C55"));
                Drawable background = textView2.getBackground();
                Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                GradientDrawable gradientDrawable = (GradientDrawable) background;
                String str4 = c0vj7.LJ;
                if (str4 != null) {
                    str3 = str4;
                }
                gradientDrawable.setColor(C1258404pP.LIZIZ(str3, "#FFEAEE"));
                return;
            }
            textView2.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x01fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(android.view.View r34, com.bytedance.lighten.loader.SmartImageView r35, com.bytedance.lighten.loader.SmartImageView r36, com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView r37, android.widget.TextView r38, android.widget.TextView r39, com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton r40, android.os.Bundle r41) {
        /*
            Method dump skipped, instructions count: 513
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.ui.dialog.LoginGuideThemeUiManager.LIZLLL(android.view.View, com.bytedance.lighten.loader.SmartImageView, com.bytedance.lighten.loader.SmartImageView, com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView, android.widget.TextView, android.widget.TextView, com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton, android.os.Bundle):void");
    }

    public static void LJ(LoginGuideThemeUiManager loginGuideThemeUiManager, SmartImageView view, final String url, final String imgType, int i, double d, boolean z, AccountHeaderView accountHeaderView, int i2) {
        float f;
        final AccountHeaderView accountHeaderView2 = accountHeaderView;
        if ((i2 & 8) != 0) {
            i = -1;
        }
        if ((i2 & 16) != 0) {
            d = 16.0d;
        }
        if ((i2 & 32) != 0) {
            z = false;
        }
        if ((i2 & 64) != 0) {
            accountHeaderView2 = null;
        }
        loginGuideThemeUiManager.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(imgType, "imgType");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        int iDp2px = UnitUtils.dp2px(d);
        GenericDraweeHierarchy hierarchy = view.getHierarchy();
        float f2 = iDp2px;
        float f3 = 0.0f;
        if (z) {
            f = f2;
            f3 = f2;
        } else {
            f = 0.0f;
        }
        hierarchy.setRoundingParams(RoundingParams.fromCornersRadii(f2, f2, f, f3));
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(url);
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_XY);
        lightenImageRequestBuilderLoad.into(view);
        lightenImageRequestBuilderLoad.callerId("LoginGuideThemeUiManager");
        lightenImageRequestBuilderLoad.placeholder(i);
        lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0VJ0
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view2, Throwable th) {
                String message;
                C0VHP.LJIIJJI(1, System.currentTimeMillis() - jCurrentTimeMillis, url, imgType);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadImg() failed, uri: ");
                sb.append(uri);
                sb.append(", throw: ");
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
                sb.append(message);
                AccountLog.LIZJ("LoginGuideThemeUiManager", StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view2, ImageInfo imageInfo, Animatable animatable) {
                String strLJI;
                String strLJI2;
                C0VJ3 c0vj3LIZJ;
                String strLJI3;
                C0VJ3 c0vj3LIZJ2;
                C0VJ3 c0vj3LIZJ3;
                C0VHP.LJIIJJI(0, System.currentTimeMillis() - jCurrentTimeMillis, url, imgType);
                AccountHeaderView accountHeaderView3 = accountHeaderView2;
                if (accountHeaderView3 != null) {
                    CloseButton closeView = accountHeaderView3.getCloseView();
                    C0VJ5 c0vj5 = LoginShowThemeHelperV2.LIZLLL;
                    String str = "#ff000000";
                    if (c0vj5 == null || (c0vj3LIZJ3 = c0vj5.LIZJ()) == null || (strLJI = c0vj3LIZJ3.LJI()) == null) {
                        strLJI = "#ff000000";
                    }
                    if (closeView != null) {
                        closeView.setButtonColor(C1258404pP.LIZIZ(strLJI, "#ff000000"));
                    }
                    BackButton backView = accountHeaderView3.getBackView();
                    C0VJ5 c0vj52 = LoginShowThemeHelperV2.LIZLLL;
                    if (c0vj52 == null || (c0vj3LIZJ2 = c0vj52.LIZJ()) == null || (strLJI2 = c0vj3LIZJ2.LJI()) == null) {
                        strLJI2 = "#ff000000";
                    }
                    if (backView != null) {
                        backView.setLineColor(C1258404pP.LIZIZ(LoginThemeResHelper.LIZ(strLJI2), "#ff000000"));
                        backView.invalidate();
                    }
                    DuxTextView helpButton = accountHeaderView3.getHelpButton();
                    C0VJ5 c0vj53 = LoginShowThemeHelperV2.LIZLLL;
                    if (c0vj53 != null && (c0vj3LIZJ = c0vj53.LIZJ()) != null && (strLJI3 = c0vj3LIZJ.LJI()) != null) {
                        str = strLJI3;
                    }
                    if (helpButton != null) {
                        helpButton.setTextColor(C1258404pP.LIZIZ(LoginThemeResHelper.LIZIZ(str), "#161823"));
                    }
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0195  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.view.View r32, com.bytedance.lighten.loader.SmartImageView r33, com.bytedance.lighten.loader.SmartImageView r34, com.ss.android.ugc.aweme.account.ui.button.CloseButton r35, android.widget.TextView r36, android.widget.TextView r37, com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton r38, android.os.Bundle r39, boolean r40, com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView r41) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.ui.dialog.LoginGuideThemeUiManager.LIZIZ(android.view.View, com.bytedance.lighten.loader.SmartImageView, com.bytedance.lighten.loader.SmartImageView, com.ss.android.ugc.aweme.account.ui.button.CloseButton, android.widget.TextView, android.widget.TextView, com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton, android.os.Bundle, boolean, com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView):void");
    }
}

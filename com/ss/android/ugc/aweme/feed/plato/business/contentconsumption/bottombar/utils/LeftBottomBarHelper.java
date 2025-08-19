package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.utils;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LeftBottomBarHelper {
    public static final float LIZ = LargeFontModeService.LIZ().getCurrentFontScale();
    public static final ILargeFontModeService LIZIZ;

    static {
        new LinkedHashSet();
        LIZIZ = LargeFontModeService.LIZ();
    }

    @JvmStatic
    public static final String LIZLLL(TextView textView) {
        if (textView != null) {
            if (textView.getPaint().measureText(textView.getText().toString()) > textView.getWidth()) {
                return "0";
            }
            return ProfileManager.VERSION;
        }
        return "2";
    }

    @JvmStatic
    public static final void LIZJ(AsyncQuery query, int i, int i2) {
        float currentFontScale;
        Intrinsics.checkNotNullParameter(query, "query");
        ILargeFontModeService iLargeFontModeService = LIZIZ;
        if (iLargeFontModeService.isLargeFontMode()) {
            currentFontScale = i2 * iLargeFontModeService.getCurrentFontScale();
        } else {
            currentFontScale = i2;
        }
        query.LJIIJ(i).LJJIJ(DuxUnitExtensionKt.dp2px(currentFontScale), 0);
    }

    @JvmStatic
    public static final void LIZ(AsyncQuery query, int i, final Integer num, final Integer num2, final int i2, final Integer num3) {
        final Integer num4 = null;
        Intrinsics.checkNotNullParameter(query, "query");
        query.LJIL(i, new Function1<ImageView, Unit>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.utils.LeftBottomBarHelper$setIcon$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ImageView imageView) {
                FrameLayout.LayoutParams layoutParams;
                int iDp2px;
                int iDp2px2;
                int marginEnd;
                int marginStart;
                int iDp2px3;
                int iDp2px4;
                ImageView it = imageView;
                Intrinsics.checkNotNullParameter(it, "it");
                it.setVisibility(0);
                it.setImageResource(i2);
                if (it.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                    ViewGroup.LayoutParams layoutParams2 = it.getLayoutParams();
                    FrameLayout.LayoutParams layoutParams3 = null;
                    if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                        Integer num5 = num;
                        Integer num6 = num2;
                        Integer num7 = num3;
                        Integer num8 = num4;
                        Integer num9 = num4;
                        Integer num10 = num4;
                        if (num5 != null) {
                            iDp2px = DuxUnitExtensionKt.dp2px(num5.intValue());
                        } else {
                            iDp2px = layoutParams.width;
                        }
                        float f = LeftBottomBarHelper.LIZ;
                        layoutParams.width = (int) (iDp2px * f);
                        if (num6 != null) {
                            iDp2px2 = DuxUnitExtensionKt.dp2px(num6.intValue());
                        } else {
                            iDp2px2 = layoutParams.height;
                        }
                        layoutParams.height = (int) (iDp2px2 * f);
                        if (num7 != null) {
                            marginEnd = DuxUnitExtensionKt.dp2px(num7.intValue());
                        } else {
                            marginEnd = layoutParams.getMarginEnd();
                        }
                        layoutParams.setMarginEnd(marginEnd);
                        if (num8 != null) {
                            marginStart = DuxUnitExtensionKt.dp2px(num8.intValue());
                        } else {
                            marginStart = layoutParams.getMarginStart();
                        }
                        layoutParams.setMarginStart(marginStart);
                        if (num9 != null) {
                            iDp2px3 = DuxUnitExtensionKt.dp2px(num9.intValue());
                        } else {
                            iDp2px3 = layoutParams.bottomMargin;
                        }
                        layoutParams.bottomMargin = iDp2px3;
                        if (num10 != null) {
                            iDp2px4 = DuxUnitExtensionKt.dp2px(num10.intValue());
                        } else {
                            iDp2px4 = layoutParams.topMargin;
                        }
                        layoutParams.topMargin = iDp2px4;
                        layoutParams3 = layoutParams;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(it, layoutParams3);
                }
                return Unit.INSTANCE;
            }
        });
    }

    @JvmStatic
    public static final void LIZIZ(AsyncQuery query, int i, final String text, final Context context, final int i2, final int i3) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(context, "context");
        query.LJIL(i, new Function1<TextView, Unit>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.utils.LeftBottomBarHelper$setText$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
                TextView it = textView;
                Intrinsics.checkNotNullParameter(it, "it");
                it.setVisibility(0);
                it.setTextSize(i2 * LeftBottomBarHelper.LIZ);
                it.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i3));
                it.setText(text);
                return Unit.INSTANCE;
            }
        });
    }
}

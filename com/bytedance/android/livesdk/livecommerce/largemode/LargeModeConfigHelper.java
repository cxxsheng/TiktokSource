package com.bytedance.android.livesdk.livecommerce.largemode;

import X.C0DU9;
import X.C1879040yt9;
import X.C291470BNu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.largemode.model.ComponentLargeModeConfig;
import com.bytedance.android.livesdk.livecommerce.largemode.model.LayoutLargeModeConfig;
import com.bytedance.android.livesdk.livecommerce.largemode.model.LayoutSizeLargeModeConfig;
import com.bytedance.android.livesdk.livecommerce.largemode.model.TextLargeModeConfig;
import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardModuleName;
import com.bytedance.android.livesdk.livecommerce.promotion.card.UIConfigFactory;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import kotlin.jvm.internal.ALambdaS29S0001000_14;
import kotlin.jvm.internal.ALambdaS6S0000001_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class LargeModeConfigHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static Integer LIZJ(LayoutSizeLargeModeConfig layoutSizeLargeModeConfig) {
        String type;
        if (layoutSizeLargeModeConfig != null) {
            type = layoutSizeLargeModeConfig.getType();
        } else {
            type = null;
        }
        if (Intrinsics.areEqual(type, "offset")) {
            Float fValueOf = Float.valueOf(layoutSizeLargeModeConfig.getValue());
            if (fValueOf.floatValue() >= 0.0f) {
                return Integer.valueOf(UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(fValueOf.floatValue())));
            }
        } else {
            Intrinsics.areEqual(type, "percentage");
        }
        return null;
    }

    public static void LIZ(View view, ComponentLargeModeConfig componentLargeModeConfig) {
        int paddingLeft;
        int paddingTop;
        int paddingRight;
        int paddingBottom;
        int iLIZ;
        int iLIZJ;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iLIZIZ;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        TextView textView;
        Intrinsics.checkNotNullParameter(componentLargeModeConfig, "<this>");
        if (view != null) {
            TextLargeModeConfig textConfig = componentLargeModeConfig.getTextConfig();
            int iLIZJ2 = 0;
            if (textConfig != null && (view instanceof TextView) && (textView = (TextView) view) != null) {
                if (textConfig.getFontSize() != null) {
                    Float fValueOf = Float.valueOf(r0.intValue());
                    if (fValueOf.floatValue() > 0.0f) {
                        textView.setTextSize(1, fValueOf.floatValue());
                    }
                }
                Integer fontWeight = textConfig.getFontWeight();
                if (fontWeight != null && fontWeight.intValue() > 0) {
                    C1879040yt9.LIZIZ(fontWeight.intValue(), textView);
                }
                Float lineSpacingExtra = textConfig.getLineSpacingExtra();
                if (lineSpacingExtra != null && lineSpacingExtra.floatValue() > 0.0f) {
                    textView.setLineSpacing(UtilityKotlinExtentionsKt.LIZIZ(Float.valueOf(lineSpacingExtra.floatValue())), 1.0f);
                }
            }
            LayoutLargeModeConfig layoutConfig = componentLargeModeConfig.getLayoutConfig();
            if (layoutConfig != null) {
                Integer numLIZJ = LIZJ(layoutConfig.getWidthConfig());
                Integer numLIZJ2 = LIZJ(layoutConfig.getHeightConfig());
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (numLIZJ != null) {
                    layoutParams.width = numLIZJ.intValue();
                }
                if (numLIZJ2 != null) {
                    layoutParams.height = numLIZJ2.intValue();
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                if (layoutConfig.getLeftPadding() != null || layoutConfig.getRightPadding() != null || layoutConfig.getTopPadding() != null || layoutConfig.getBottomPadding() != null) {
                    Integer leftPadding = layoutConfig.getLeftPadding();
                    if (leftPadding != null) {
                        paddingLeft = UtilityKotlinExtentionsKt.LIZJ(leftPadding);
                    } else {
                        paddingLeft = view.getPaddingLeft();
                    }
                    Integer topPadding = layoutConfig.getTopPadding();
                    if (topPadding != null) {
                        paddingTop = UtilityKotlinExtentionsKt.LIZJ(topPadding);
                    } else {
                        paddingTop = view.getPaddingTop();
                    }
                    Integer rightPadding = layoutConfig.getRightPadding();
                    if (rightPadding != null) {
                        paddingRight = UtilityKotlinExtentionsKt.LIZJ(rightPadding);
                    } else {
                        paddingRight = view.getPaddingRight();
                    }
                    Integer bottomPadding = layoutConfig.getBottomPadding();
                    if (bottomPadding != null) {
                        paddingBottom = UtilityKotlinExtentionsKt.LIZJ(bottomPadding);
                    } else {
                        paddingBottom = view.getPaddingBottom();
                    }
                    view.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
                }
                if (layoutConfig.getLeftMargin() != null || layoutConfig.getRightMargin() != null || layoutConfig.getTopMargin() != null || layoutConfig.getBottomMargin() != null) {
                    Integer leftMargin = layoutConfig.getLeftMargin();
                    if (leftMargin != null) {
                        iLIZ = UtilityKotlinExtentionsKt.LIZJ(leftMargin);
                    } else {
                        iLIZ = C291470BNu.LIZ(view);
                    }
                    Integer topMargin = layoutConfig.getTopMargin();
                    if (topMargin != null) {
                        iLIZJ = UtilityKotlinExtentionsKt.LIZJ(topMargin);
                    } else {
                        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                            iLIZJ = marginLayoutParams.topMargin;
                        } else {
                            iLIZJ = 0;
                        }
                    }
                    Integer rightPadding2 = layoutConfig.getRightPadding();
                    if (rightPadding2 != null) {
                        iLIZIZ = UtilityKotlinExtentionsKt.LIZJ(rightPadding2);
                    } else {
                        iLIZIZ = C291470BNu.LIZIZ(view);
                    }
                    Integer bottomMargin = layoutConfig.getBottomMargin();
                    if (bottomMargin != null) {
                        iLIZJ2 = UtilityKotlinExtentionsKt.LIZJ(bottomMargin);
                    } else {
                        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                        if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                            iLIZJ2 = marginLayoutParams2.bottomMargin;
                        }
                    }
                    C0DU9.LJ(view, false, iLIZ, iLIZJ, iLIZIZ, iLIZJ2);
                }
            }
        }
    }

    public static void LIZIZ(ComponentLargeModeConfig componentLargeModeConfig, UIConfigFactory factory, PromotionCardModuleName moduleName) {
        Float drawableScale;
        Integer radius;
        Intrinsics.checkNotNullParameter(componentLargeModeConfig, "<this>");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        LayoutLargeModeConfig layoutConfig = componentLargeModeConfig.getLayoutConfig();
        if (layoutConfig != null) {
            factory.module(moduleName, new ALambdaS898S0100000_14(layoutConfig, 62));
        }
        TextLargeModeConfig textConfig = componentLargeModeConfig.getTextConfig();
        if (textConfig != null) {
            factory.module(moduleName, new ALambdaS898S0100000_14(textConfig, 64));
        }
        LayoutLargeModeConfig layoutConfig2 = componentLargeModeConfig.getLayoutConfig();
        if (layoutConfig2 != null && (radius = layoutConfig2.getRadius()) != null && radius.intValue() >= 0) {
            factory.module(moduleName, new ALambdaS29S0001000_14(radius.intValue(), 2));
        }
        LayoutLargeModeConfig layoutConfig3 = componentLargeModeConfig.getLayoutConfig();
        if (layoutConfig3 != null && (drawableScale = layoutConfig3.getDrawableScale()) != null) {
            float fFloatValue = drawableScale.floatValue();
            if (fFloatValue > 0.0f && fFloatValue != 1.0f) {
                factory.module(moduleName, new ALambdaS6S0000001_14(drawableScale.floatValue(), 1));
            }
        }
    }
}

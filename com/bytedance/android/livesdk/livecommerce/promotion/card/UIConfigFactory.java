package com.bytedance.android.livesdk.livecommerce.promotion.card;

import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionUIConfig;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class UIConfigFactory {
    public final HashMap<PromotionCardModuleName, IPromotionUIConfig.Style> LIZ;

    public final Map<PromotionCardModuleName, IPromotionUIConfig.Style> build() {
        return this.LIZ;
    }

    public UIConfigFactory() {
        this(null);
    }

    public static final class StyleFactory {
        public final UIConfigFactory LIZ;
        public final PromotionCardModuleName LIZIZ;
        public IPromotionUIConfig.Layout LIZJ;
        public int LIZLLL;
        public IPromotionUIConfig.Design LJ;

        public static final class DesignFactory {
            public final StyleFactory LIZ;
            public String LIZIZ;
            public float[] LIZJ;
            public float LIZLLL;
            public boolean LJ;
            public int LJFF;
            public String LJI;
            public float LJII;
            public float LJIIIIZZ;

            public final DesignFactory bgColor(String str) {
                this.LIZIZ = str;
                return this;
            }

            public final DesignFactory fontColor(String str) {
                this.LJI = str;
                return this;
            }

            public final DesignFactory fontSize(float f) {
                this.LIZLLL = f;
                return this;
            }

            public final DesignFactory fontWeight(int i) {
                this.LJFF = i;
                return this;
            }

            public final DesignFactory radius(float[] fArr) {
                this.LIZJ = fArr;
                return this;
            }

            public DesignFactory(StyleFactory styleFactory, IPromotionUIConfig.Design design) {
                String bgColor;
                float[] radius;
                float fontSize;
                int fontWeight;
                Intrinsics.checkNotNullParameter(styleFactory, "styleFactory");
                this.LIZ = styleFactory;
                this.LJ = true;
                this.LJIIIIZZ = 1.0f;
                if (design != null) {
                    bgColor = design.getBgColor();
                } else {
                    bgColor = null;
                }
                this.LIZIZ = bgColor;
                if (design != null) {
                    radius = design.getRadius();
                } else {
                    radius = null;
                }
                this.LIZJ = radius;
                if (design != null) {
                    fontSize = design.getFontSize();
                } else {
                    fontSize = 0.0f;
                }
                this.LIZLLL = fontSize;
                this.LJ = design != null ? design.getFontUseSp() : true;
                if (design != null) {
                    fontWeight = design.getFontWeight();
                } else {
                    fontWeight = 0;
                }
                this.LJFF = fontWeight;
                this.LJI = design != null ? design.getFontColor() : null;
                this.LJII = design != null ? design.getLineSpacingExtra() : 0.0f;
                this.LJIIIIZZ = design != null ? design.getDrawableScale() : 1.0f;
            }
        }

        public static final class LayoutFactory {
            public final StyleFactory LIZ;
            public int LIZIZ;
            public int LIZJ;
            public Integer LIZLLL;
            public Integer LJ;
            public Integer LJFF;
            public Integer LJI;
            public Integer LJII;
            public Integer LJIIIIZZ;
            public Integer LJIIIZ;
            public Integer LJIIJ;
            public final PromotionCardModuleName LJIIJJI;
            public final PromotionCardModuleName LJIIL;
            public final PromotionCardModuleName LJIILIIL;
            public final PromotionCardModuleName LJIILJJIL;
            public final PromotionCardModuleName LJIILL;
            public final PromotionCardModuleName LJIILLIIL;
            public final PromotionCardModuleName LJIIZILJ;
            public final PromotionCardModuleName LJIJ;

            public final LayoutFactory height(int i) {
                this.LIZJ = i;
                return this;
            }

            public final LayoutFactory marginBottom(Integer num) {
                this.LJIIIZ = num;
                return this;
            }

            public final LayoutFactory marginLeft(Integer num) {
                this.LJIIJ = num;
                return this;
            }

            public final LayoutFactory marginRight(Integer num) {
                this.LJIIIIZZ = num;
                return this;
            }

            public final LayoutFactory marginTop(Integer num) {
                this.LJII = num;
                return this;
            }

            public final LayoutFactory paddingBottom(Integer num) {
                this.LJFF = num;
                return this;
            }

            public final LayoutFactory paddingLeft(Integer num) {
                this.LJI = num;
                return this;
            }

            public final LayoutFactory paddingRight(Integer num) {
                this.LJ = num;
                return this;
            }

            public final LayoutFactory paddingTop(Integer num) {
                this.LIZLLL = num;
                return this;
            }

            public final LayoutFactory width(int i) {
                this.LIZIZ = i;
                return this;
            }

            public LayoutFactory(StyleFactory styleFactory, IPromotionUIConfig.Layout layout) {
                int width;
                Integer paddingTop;
                Integer paddingRight;
                Integer paddingBottom;
                Integer paddingLeft;
                Integer marginTop;
                Integer marginRight;
                Integer marginBottom;
                Integer marginLeft;
                PromotionCardModuleName leftToLeft;
                PromotionCardModuleName leftToRight;
                PromotionCardModuleName rightToLeft;
                PromotionCardModuleName rightToRight;
                PromotionCardModuleName topToTop;
                PromotionCardModuleName topToBottom;
                PromotionCardModuleName bottomToTop;
                Intrinsics.checkNotNullParameter(styleFactory, "styleFactory");
                this.LIZ = styleFactory;
                if (layout != null) {
                    width = layout.getWidth();
                } else {
                    width = 0;
                }
                this.LIZIZ = width;
                this.LIZJ = layout != null ? layout.getHeight() : 0;
                if (layout != null) {
                    paddingTop = layout.getPaddingTop();
                } else {
                    paddingTop = null;
                }
                this.LIZLLL = paddingTop;
                if (layout != null) {
                    paddingRight = layout.getPaddingRight();
                } else {
                    paddingRight = null;
                }
                this.LJ = paddingRight;
                if (layout != null) {
                    paddingBottom = layout.getPaddingBottom();
                } else {
                    paddingBottom = null;
                }
                this.LJFF = paddingBottom;
                if (layout != null) {
                    paddingLeft = layout.getPaddingLeft();
                } else {
                    paddingLeft = null;
                }
                this.LJI = paddingLeft;
                if (layout != null) {
                    marginTop = layout.getMarginTop();
                } else {
                    marginTop = null;
                }
                this.LJII = marginTop;
                if (layout != null) {
                    marginRight = layout.getMarginRight();
                } else {
                    marginRight = null;
                }
                this.LJIIIIZZ = marginRight;
                if (layout != null) {
                    marginBottom = layout.getMarginBottom();
                } else {
                    marginBottom = null;
                }
                this.LJIIIZ = marginBottom;
                if (layout != null) {
                    marginLeft = layout.getMarginLeft();
                } else {
                    marginLeft = null;
                }
                this.LJIIJ = marginLeft;
                if (layout != null) {
                    leftToLeft = layout.getLeftToLeft();
                } else {
                    leftToLeft = null;
                }
                this.LJIIJJI = leftToLeft;
                if (layout != null) {
                    leftToRight = layout.getLeftToRight();
                } else {
                    leftToRight = null;
                }
                this.LJIIL = leftToRight;
                if (layout != null) {
                    rightToLeft = layout.getRightToLeft();
                } else {
                    rightToLeft = null;
                }
                this.LJIILIIL = rightToLeft;
                if (layout != null) {
                    rightToRight = layout.getRightToRight();
                } else {
                    rightToRight = null;
                }
                this.LJIILJJIL = rightToRight;
                if (layout != null) {
                    topToTop = layout.getTopToTop();
                } else {
                    topToTop = null;
                }
                this.LJIILL = topToTop;
                if (layout != null) {
                    topToBottom = layout.getTopToBottom();
                } else {
                    topToBottom = null;
                }
                this.LJIILLIIL = topToBottom;
                if (layout != null) {
                    bottomToTop = layout.getBottomToTop();
                } else {
                    bottomToTop = null;
                }
                this.LJIIZILJ = bottomToTop;
                this.LJIJ = layout != null ? layout.getBottomToBottom() : null;
            }
        }

        public final StyleFactory visibility(int i) {
            this.LIZLLL = i;
            return this;
        }

        public final StyleFactory design(Function1<? super DesignFactory, Unit> factory) {
            Intrinsics.checkNotNullParameter(factory, "factory");
            DesignFactory designFactory = new DesignFactory(this, this.LJ);
            factory.invoke(designFactory);
            designFactory.LIZ.LJ = new IPromotionUIConfig.Design(designFactory.LIZIZ, designFactory.LIZJ, designFactory.LIZLLL, designFactory.LJ, designFactory.LJFF, designFactory.LJI, designFactory.LJII, designFactory.LJIIIIZZ);
            return designFactory.LIZ;
        }

        public final StyleFactory layout(Function1<? super LayoutFactory, Unit> factory) {
            Intrinsics.checkNotNullParameter(factory, "factory");
            LayoutFactory layoutFactory = new LayoutFactory(this, this.LIZJ);
            factory.invoke(layoutFactory);
            layoutFactory.LIZ.LIZJ = new IPromotionUIConfig.Layout(layoutFactory.LIZIZ, layoutFactory.LIZJ, layoutFactory.LIZLLL, layoutFactory.LJ, layoutFactory.LJFF, layoutFactory.LJI, layoutFactory.LJII, layoutFactory.LJIIIIZZ, layoutFactory.LJIIIZ, layoutFactory.LJIIJ, layoutFactory.LJIIJJI, layoutFactory.LJIIL, layoutFactory.LJIILIIL, layoutFactory.LJIILJJIL, layoutFactory.LJIILL, layoutFactory.LJIILLIIL, layoutFactory.LJIIZILJ, layoutFactory.LJIJ);
            return layoutFactory.LIZ;
        }

        public StyleFactory(UIConfigFactory configFactory, PromotionCardModuleName module, IPromotionUIConfig.Style style) {
            IPromotionUIConfig.Layout layout;
            Intrinsics.checkNotNullParameter(configFactory, "configFactory");
            Intrinsics.checkNotNullParameter(module, "module");
            this.LIZ = configFactory;
            this.LIZIZ = module;
            this.LIZLLL = -1;
            if (style != null) {
                layout = style.getLayout();
            } else {
                layout = null;
            }
            this.LIZJ = layout;
            this.LIZLLL = style != null ? style.getVisibility() : -1;
            this.LJ = style != null ? style.getDesign() : null;
        }
    }

    public UIConfigFactory(Map<PromotionCardModuleName, IPromotionUIConfig.Style> map) {
        HashMap<PromotionCardModuleName, IPromotionUIConfig.Style> map2 = new HashMap<>();
        this.LIZ = map2;
        if (map != null) {
            map2.putAll(map);
        }
    }

    public final UIConfigFactory module(PromotionCardModuleName module, Function1<? super StyleFactory, Unit> factory) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(factory, "factory");
        StyleFactory styleFactory = new StyleFactory(this, module, this.LIZ.get(module));
        factory.invoke(styleFactory);
        UIConfigFactory uIConfigFactory = styleFactory.LIZ;
        uIConfigFactory.LIZ.put(styleFactory.LIZIZ, new IPromotionUIConfig.Style(styleFactory.LJ, styleFactory.LIZLLL, styleFactory.LIZJ));
        return styleFactory.LIZ;
    }
}

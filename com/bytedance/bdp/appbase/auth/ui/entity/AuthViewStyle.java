package com.bytedance.bdp.appbase.auth.ui.entity;

import android.graphics.Rect;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.UIUtils;

/* loaded from: classes30.dex */
public class AuthViewStyle {
    public Color color;
    public CornerRadius cornerRadius;
    public Layout layout;

    public static class CornerRadius {
        public float appLogoCornerRadius;
        public float appLogoCornerRadiusRatio;
        public float avatarCornerRadiusRatio;
        public float buttonCornerRadius;

        public boolean isRatioOval(float f) {
            return f == 0.5f;
        }

        public static class Builder {
            public float LIZ;
            public float LIZIZ;
            public float LIZJ;
            public float LIZLLL;

            public CornerRadius build() {
                return new CornerRadius(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL);
            }

            public Builder setAppLogoCornerRadius(float f) {
                this.LIZ = f;
                return this;
            }

            public Builder setAppLogoCornerRadiusRatio(float f) {
                this.LIZIZ = f;
                return this;
            }

            public Builder setAvatarCornerRadiusRatio(float f) {
                this.LIZJ = f;
                return this;
            }

            public Builder setButtonCornerRadius(float f) {
                this.LIZLLL = f;
                return this;
            }
        }

        public CornerRadius(float f, float f2, float f3, float f4) {
            this.appLogoCornerRadius = f;
            this.avatarCornerRadiusRatio = f3;
            this.buttonCornerRadius = f4;
            this.appLogoCornerRadiusRatio = f2;
        }
    }

    public static class Color {
        public final int[] LIZ;
        public int negativeBackgroundColor;
        public int negativeCheckBoxColor;
        public int negativeTextColor;
        public int positiveBackgroundColor;
        public int positiveColor;
        public int positiveTextColor;
        public int requiredCheckBoxColor;
        public int transparentColor;

        public static class Builder {
            public int LIZ = -1;
            public int LIZIZ = -1;
            public int LIZJ = -1;
            public int LIZLLL = -1;
            public int LJ = -1;
            public int LJFF = -1;
            public int LJI = -1;
            public int LJII = -1;
            public int[] LJIIIIZZ;

            public Builder setBlackColorArray(int[] iArr) {
                this.LJIIIIZZ = iArr;
                return this;
            }

            public Builder setNegativeBackgroundColor(int i) {
                this.LIZLLL = i;
                return this;
            }

            public Builder setNegativeCheckBoxColor(int i) {
                this.LJI = i;
                return this;
            }

            public Builder setNegativeTextColor(int i) {
                this.LIZJ = i;
                return this;
            }

            public Builder setPositiveBackgroundColor(int i) {
                this.LIZIZ = i;
                return this;
            }

            public Builder setPositiveColor(int i) {
                this.LJ = i;
                return this;
            }

            public Builder setPositiveTextColor(int i) {
                this.LIZ = i;
                return this;
            }

            public Builder setRequiredCheckBoxColor(int i) {
                this.LJFF = i;
                return this;
            }

            public Builder setTransparentColor(int i) {
                this.LJII = i;
                return this;
            }

            public Color build(BdpAppContext bdpAppContext) {
                DefaultValueConfig defaultValueConfig = ((AuthorizationService) bdpAppContext.getService(AuthorizationService.class)).getAuthorizeUIManager().getDefaultValueConfig();
                if (this.LIZ == -1) {
                    this.LIZ = defaultValueConfig.positiveTextColor;
                }
                if (this.LIZIZ == -1) {
                    this.LIZIZ = defaultValueConfig.positiveBackgroundColor;
                }
                if (this.LIZJ == -1) {
                    this.LIZJ = defaultValueConfig.negativeTextColor;
                }
                if (this.LIZLLL == -1) {
                    this.LIZLLL = defaultValueConfig.negativeBackgroundColor;
                }
                if (this.LJ == -1) {
                    this.LJ = defaultValueConfig.positiveColor;
                }
                if (this.LJFF == -1) {
                    this.LJFF = defaultValueConfig.requiredCheckBoxColor;
                }
                if (this.LJI == -1) {
                    this.LJI = defaultValueConfig.negativeCheckBoxColor;
                }
                if (this.LJII == -1) {
                    this.LJII = defaultValueConfig.transparentColor;
                }
                if (this.LJIIIIZZ == null) {
                    this.LJIIIIZZ = new int[]{UIUtils.parseColor("#FF000000", "#FF000000"), UIUtils.parseColor("#CD000000", "#CD000000"), UIUtils.parseColor("#9A000000", "#9A000000"), UIUtils.parseColor("#68000000", "#68000000"), UIUtils.parseColor("#34000000", "#34000000"), UIUtils.parseColor("#0c000000", "#0c000000"), UIUtils.parseColor("#14000000", "#14000000"), UIUtils.parseColor("#0A000000", "#0A000000")};
                }
                return new Color(this.LIZJ, this.LIZLLL, this.LIZ, this.LIZIZ, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ);
            }
        }

        public int getBlackColor(int i) {
            if (i < 1) {
                i = 1;
            }
            int[] iArr = this.LIZ;
            if (i > iArr.length) {
                i = iArr.length;
            }
            return iArr[i - 1];
        }

        public Color(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int[] iArr) {
            this.negativeTextColor = i;
            this.negativeBackgroundColor = i2;
            this.positiveTextColor = i3;
            this.positiveBackgroundColor = i4;
            this.positiveColor = i5;
            this.requiredCheckBoxColor = i6;
            this.negativeCheckBoxColor = i7;
            this.transparentColor = i8;
            this.LIZ = iArr;
        }
    }

    public static class Layout {
        public int bottomLayoutVisibility;
        public Rect contentPadding;
        public int thirdPartAuthorityVisibility;

        public static class Builder {
            public int LIZ;
            public Rect LIZIZ;
            public int LIZJ;

            public Builder setBottomLayoutVisibility(int i) {
                this.LIZ = i;
                return this;
            }

            public Builder setContentPadding(Rect rect) {
                this.LIZIZ = rect;
                return this;
            }

            public Builder setThirdPartAuthorityVisibility(int i) {
                this.LIZJ = i;
                return this;
            }

            public Layout build(BdpAppContext bdpAppContext) {
                if (this.LIZIZ == null) {
                    this.LIZIZ = ((AuthorizationService) bdpAppContext.getService(AuthorizationService.class)).getAuthorizeUIManager().getDefaultValueConfig().contentPadding;
                }
                return new Layout(this.LIZJ, this.LIZIZ, this.LIZ);
            }
        }

        public Layout(int i, Rect rect, int i2) {
            this.thirdPartAuthorityVisibility = i;
            this.contentPadding = rect;
            this.bottomLayoutVisibility = i2;
        }
    }

    public AuthViewStyle(Color color, CornerRadius cornerRadius, Layout layout) {
        this.color = color;
        this.cornerRadius = cornerRadius;
        this.layout = layout;
    }
}

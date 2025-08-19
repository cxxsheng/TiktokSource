package com.bytedance.bdp.serviceapi.defaults.ui.model;

import android.graphics.Typeface;
import com.bytedance.bdp.bdpbase.util.IllegalColorException;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.UiConstants;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes46.dex */
public class PickerStyleConfig {
    public final int cancelColor;
    public final int cancelSize;
    public final String cancelText;
    public final int confirmColor;
    public final int confirmSize;
    public final String confirmText;
    public final boolean divider;
    public final int dividerColor;
    public final String title;
    public final int titleColor;
    public final int titleSize;
    public final Typeface titleType;
    public final float topBorderRadius;
    public final int topHeight;

    public int getCancelColor() {
        return this.cancelColor;
    }

    public int getCancelSize() {
        return this.cancelSize;
    }

    public String getCancelText() {
        return this.cancelText;
    }

    public int getConfirmColor() {
        return this.confirmColor;
    }

    public int getConfirmSize() {
        return this.confirmSize;
    }

    public String getConfirmText() {
        return this.confirmText;
    }

    public int getDividerColor() {
        return this.dividerColor;
    }

    public String getTitle() {
        return this.title;
    }

    public int getTitleColor() {
        return this.titleColor;
    }

    public int getTitleSize() {
        return this.titleSize;
    }

    public Typeface getTitleType() {
        return this.titleType;
    }

    public float getTopBorderRadius() {
        return this.topBorderRadius;
    }

    public int getTopHeight() {
        return this.topHeight;
    }

    public boolean hasDivider() {
        return this.divider;
    }

    public static class Builder {
        public float topBorderRadius;
        public int confirmColor = -13987625;
        public int cancelColor = -13987625;
        public int dividerColor = -1513240;
        public int titleColor = -15329245;
        public String title = "";
        public Typeface titleType = UiConstants.DEFAULT_TITLE_TYPEFACE;
        public int titleSize = 17;
        public int cancelSize = 17;
        public int confirmSize = 17;
        public boolean divider = true;
        public int topHeight = 40;
        public String confirmText = "确定";
        public String cancelText = "取消";

        public PickerStyleConfig build() {
            return new PickerStyleConfig(this);
        }

        public Builder setDevider(boolean z) {
            this.divider = z;
            return this;
        }

        public Builder setCancelSize(int i) {
            this.cancelSize = Math.max(i, 0);
            return this;
        }

        public Builder setCancelText(String str) {
            if (str != null) {
                this.cancelText = str;
            }
            return this;
        }

        public Builder setConfirmSize(int i) {
            this.confirmSize = Math.max(i, 0);
            return this;
        }

        public Builder setConfirmText(String str) {
            if (str != null) {
                this.confirmText = str;
            }
            return this;
        }

        public Builder setTitle(String str) {
            if (str != null) {
                this.title = str;
            }
            return this;
        }

        public Builder setTitleSize(int i) {
            if (i != 0) {
                this.titleSize = i;
            }
            return this;
        }

        public Builder setTitleType(Typeface typeface) {
            if (typeface != null) {
                this.titleType = typeface;
            }
            return this;
        }

        public Builder setTopBorderRadius(float f) {
            this.topBorderRadius = Math.max(f, 0.0f);
            return this;
        }

        public Builder setTopHeight(int i) {
            this.topHeight = Math.max(i, 0);
            return this;
        }

        public Builder setCancelColor(String str) {
            if (str == null) {
                return this;
            }
            try {
                this.cancelColor = UIUtils.parseColor(str);
                return this;
            } catch (IllegalColorException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ser2.def.ui.mo.pic6", "secan1col", "com/bytedance/bdp/bdpbase/util/IllegalColorException", ProfileManager.VERSION);
                this.cancelColor = -13987625;
                return this;
            }
        }

        public Builder setConfirmColor(String str) {
            if (str == null) {
                return this;
            }
            try {
                this.confirmColor = UIUtils.parseColor(str);
                return this;
            } catch (IllegalColorException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ser2.def.ui.mo.pic6", "secon13col", "com/bytedance/bdp/bdpbase/util/IllegalColorException", ProfileManager.VERSION);
                this.confirmColor = -13987625;
                return this;
            }
        }

        public Builder setDeviderColor(String str) {
            if (str == null) {
                return this;
            }
            try {
                this.dividerColor = UIUtils.parseColor(str);
                return this;
            } catch (IllegalColorException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ser2.def.ui.mo.pic6", "sedev8col", "com/bytedance/bdp/bdpbase/util/IllegalColorException", ProfileManager.VERSION);
                this.dividerColor = -1513240;
                return this;
            }
        }

        public Builder setTitleColor(String str) {
            if (str == null) {
                return this;
            }
            try {
                this.titleColor = UIUtils.parseColor(str);
                return this;
            } catch (IllegalColorException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ser2.def.ui.mo.pic6", "setitcol", "com/bytedance/bdp/bdpbase/util/IllegalColorException", ProfileManager.VERSION);
                this.titleColor = -15329245;
                return this;
            }
        }
    }

    public PickerStyleConfig(Builder builder) {
        this.title = builder.title;
        this.confirmColor = builder.confirmColor;
        this.cancelColor = builder.cancelColor;
        this.divider = builder.divider;
        this.dividerColor = builder.dividerColor;
        this.topBorderRadius = builder.topBorderRadius;
        this.titleColor = builder.titleColor;
        this.titleSize = builder.titleSize;
        this.confirmSize = builder.confirmSize;
        this.cancelSize = builder.cancelSize;
        this.titleType = builder.titleType;
        this.topHeight = builder.topHeight;
        this.confirmText = builder.confirmText;
        this.cancelText = builder.cancelText;
    }
}

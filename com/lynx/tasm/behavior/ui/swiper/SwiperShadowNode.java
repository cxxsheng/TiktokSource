package com.lynx.tasm.behavior.ui.swiper;

import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.shadow.AlignContext;
import com.lynx.tasm.behavior.shadow.AlignParam;
import com.lynx.tasm.behavior.shadow.CustomLayoutShadowNode;
import com.lynx.tasm.behavior.shadow.CustomMeasureFunc;
import com.lynx.tasm.behavior.shadow.MeasureContext;
import com.lynx.tasm.behavior.shadow.MeasureMode;
import com.lynx.tasm.behavior.shadow.MeasureParam;
import com.lynx.tasm.behavior.shadow.MeasureResult;
import com.lynx.tasm.behavior.shadow.NativeLayoutNodeRef;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.utils.UnitUtils;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;

/* loaded from: classes46.dex */
public class SwiperShadowNode extends CustomLayoutShadowNode implements CustomMeasureFunc {
    public boolean mIsVertical;
    public int mPreviousMargin = -1;
    public int mNextMargin = -1;
    public int mPageMargin = -1;
    public float mXScale = 1.0f;
    public float mYScale = 1.0f;
    public String mMode = LiveAudienceAvatarConfig.DEFAULT;

    @Override // com.lynx.tasm.behavior.shadow.LayoutNode
    public void attachNativePtr(long j) {
        if (this.mCustomLayout) {
            setCustomMeasureFunc(this);
        }
        super.attachNativePtr(j);
    }

    @LynxProp(name = "mode")
    public void setMode(String str) {
        this.mMode = str;
        if (this.mCustomLayout) {
            markDirty();
        }
    }

    @LynxProp(defaultBoolean = false, name = "vertical")
    public void setVertical(boolean z) {
        this.mIsVertical = z;
        if (this.mCustomLayout) {
            markDirty();
        }
    }

    @LynxProp(name = "max-x-scale")
    public void setMaxXScale(double d) {
        if (d >= 0.0d) {
            this.mXScale = (float) d;
        }
        if (this.mCustomLayout) {
            markDirty();
        }
    }

    @LynxProp(name = "max-y-scale")
    public void setMaxYScale(double d) {
        if (d >= 0.0d) {
            this.mYScale = (float) d;
        }
        if (this.mCustomLayout) {
            markDirty();
        }
    }

    @LynxProp(name = "next-margin")
    public void setNextMargin(Dynamic dynamic) {
        if (dynamic.getType() != ReadableType.String) {
            return;
        }
        String strAsString = dynamic.asString();
        if (strAsString.endsWith("px") || strAsString.endsWith("rpx")) {
            int pxWithDisplayMetrics = (int) UnitUtils.toPxWithDisplayMetrics(strAsString, 0.0f, -1.0f, this.mContext.getScreenMetrics());
            if (pxWithDisplayMetrics < 0) {
                pxWithDisplayMetrics = -1;
            }
            this.mNextMargin = pxWithDisplayMetrics;
        }
        if (this.mCustomLayout) {
            markDirty();
        }
    }

    @LynxProp(name = "page-margin")
    public void setPageMargin(Dynamic dynamic) {
        if (dynamic.getType() == ReadableType.String) {
            String strAsString = dynamic.asString();
            if (strAsString.endsWith("px") || strAsString.endsWith("rpx")) {
                int pxWithDisplayMetrics = (int) UnitUtils.toPxWithDisplayMetrics(strAsString, 0.0f, 0.0f, this.mContext.getScreenMetrics());
                if (pxWithDisplayMetrics <= 0) {
                    pxWithDisplayMetrics = 0;
                }
                this.mPageMargin = pxWithDisplayMetrics;
            }
            if (this.mCustomLayout) {
                markDirty();
            }
        }
    }

    @LynxProp(name = "previous-margin")
    public void setPreviousMargin(Dynamic dynamic) {
        if (dynamic.getType() != ReadableType.String) {
            return;
        }
        String strAsString = dynamic.asString();
        if (strAsString.endsWith("px") || strAsString.endsWith("rpx")) {
            int pxWithDisplayMetrics = (int) UnitUtils.toPxWithDisplayMetrics(strAsString, 0.0f, -1.0f, this.mContext.getScreenMetrics());
            if (pxWithDisplayMetrics < 0) {
                pxWithDisplayMetrics = -1;
            }
            this.mPreviousMargin = pxWithDisplayMetrics;
        }
        if (this.mCustomLayout) {
            markDirty();
        }
    }

    @Override // com.lynx.tasm.behavior.shadow.CustomMeasureFunc
    public void align(AlignParam alignParam, AlignContext alignContext) {
        for (int i = 0; i < getChildCount(); i++) {
            ShadowNode childAt = getChildAt(i);
            if (childAt instanceof NativeLayoutNodeRef) {
                ((NativeLayoutNodeRef) childAt).alignNativeNode(alignContext, new AlignParam());
            }
        }
    }

    @Override // com.lynx.tasm.behavior.shadow.CustomMeasureFunc
    public MeasureResult measure(MeasureParam measureParam, MeasureContext measureContext) {
        float f;
        float f2;
        float f3;
        float f4;
        MeasureParam measureParam2 = null;
        for (int i = 0; i < getChildCount(); i++) {
            ShadowNode childAt = getChildAt(i);
            if (childAt instanceof NativeLayoutNodeRef) {
                NativeLayoutNodeRef nativeLayoutNodeRef = (NativeLayoutNodeRef) childAt;
                if (measureParam2 != null) {
                    nativeLayoutNodeRef.measureNativeNode(measureContext, measureParam2);
                } else {
                    measureParam2 = new MeasureParam();
                    float f5 = 0.0f;
                    if (!this.mMode.equals("coverflow") && !this.mMode.equals("flat-coverflow")) {
                        if (this.mMode.equals("carousel")) {
                            if (this.mIsVertical) {
                                f3 = (float) (measureParam.mHeight * 0.8d);
                                f4 = measureParam.mWidth;
                            } else {
                                f3 = measureParam.mHeight;
                                f4 = (float) (measureParam.mWidth * 0.8d);
                            }
                            measureParam2.updateConstraints(f4, measureParam.mWidthMode, f3, measureParam.mHeightMode);
                        } else if (this.mMode.equals("carry")) {
                            float f6 = this.mPreviousMargin + this.mNextMargin + (this.mPageMargin * 2);
                            float f7 = measureParam.mWidth;
                            boolean z = this.mIsVertical;
                            if (z) {
                                f2 = 0.0f;
                            } else {
                                f2 = f6;
                            }
                            float f8 = (f7 - f2) * this.mXScale;
                            MeasureMode measureMode = measureParam.mWidthMode;
                            float f9 = measureParam.mHeight;
                            if (z) {
                                f5 = f6;
                            }
                            measureParam2.updateConstraints(f8, measureMode, (f9 - f5) * this.mYScale, measureParam.mHeightMode);
                        } else {
                            measureParam2.updateConstraints(measureParam.mWidth, measureParam.mWidthMode, measureParam.mHeight, measureParam.mHeightMode);
                        }
                    } else {
                        float f10 = this.mPreviousMargin + this.mNextMargin + (this.mPageMargin * 2);
                        float f11 = measureParam.mWidth;
                        boolean z2 = this.mIsVertical;
                        if (z2) {
                            f = 0.0f;
                        } else {
                            f = f10;
                        }
                        float f12 = f11 - f;
                        MeasureMode measureMode2 = measureParam.mWidthMode;
                        float f13 = measureParam.mHeight;
                        if (z2) {
                            f5 = f10;
                        }
                        measureParam2.updateConstraints(f12, measureMode2, f13 - f5, measureParam.mHeightMode);
                    }
                    nativeLayoutNodeRef.measureNativeNode(measureContext, measureParam2);
                }
            }
        }
        return new MeasureResult(measureParam.mWidth, measureParam.mHeight);
    }
}

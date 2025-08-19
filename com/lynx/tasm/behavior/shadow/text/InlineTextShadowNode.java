package com.lynx.tasm.behavior.shadow.text;

import android.graphics.Typeface;
import android.text.TextUtils;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxPropGroup;
import com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode;
import com.lynx.tasm.behavior.shadow.text.TextShadowNode;
import com.lynx.tasm.behavior.ui.utils.LynxBackground;
import com.lynx.tasm.fontface.FontFaceManager;
import com.lynx.tasm.utils.DeviceUtils;
import java.util.List;

/* loaded from: classes46.dex */
public class InlineTextShadowNode extends BaseTextShadowNode {
    public LynxBackground mBackground;
    public int mBackgroundColor;
    public boolean mIsSetBackGroundImage;

    @Override // com.lynx.tasm.behavior.shadow.ShadowNode
    public boolean isVirtual() {
        return true;
    }

    @Override // com.lynx.tasm.behavior.shadow.ShadowNode
    @LynxProp(name = "vertical-align")
    public void setVerticalAlign(ReadableArray readableArray) {
        setVerticalAlignOnShadowNode(readableArray);
    }

    @LynxProp(defaultInt = 0, name = "background-color")
    public void setBackgroundColor(int i) {
        if (this.mBackgroundColor != i) {
            this.mBackgroundColor = i;
            markDirty();
        }
    }

    @LynxProp(name = "background-position")
    public void setBackgroundPosition(ReadableArray readableArray) {
        this.mBackground.setLayerPosition(readableArray);
        markDirty();
    }

    @LynxProp(name = "background-repeat")
    public void setBackgroundRepeat(ReadableArray readableArray) {
        this.mBackground.setLayerRepeat(readableArray);
        markDirty();
    }

    @LynxProp(name = "background-size")
    public void setBackgroundSize(ReadableArray readableArray) {
        this.mBackground.setLayerSize(readableArray);
        markDirty();
    }

    @Override // com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode, com.lynx.tasm.behavior.shadow.ShadowNode
    public void setContext(LynxContext lynxContext) {
        super.setContext(lynxContext);
        this.mBackground = new LynxBackground(lynxContext);
    }

    @LynxProp(name = "background-image")
    public void setBackgroundImage(ReadableArray readableArray) {
        markDirty();
        if (readableArray == null) {
            this.mIsSetBackGroundImage = false;
        } else {
            this.mBackground.setLayerImage(readableArray, null);
            this.mIsSetBackGroundImage = true;
        }
    }

    @Override // com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode
    public void setTextAlign(int i) {
        super.setTextAlign(i);
        if (isTextRefactorEnabled()) {
            LLog.e("InlineTextShadowNode", "inline-text will no longer support text-align in future, set on root text instead");
        }
    }

    @LynxPropGroup(names = {"border-radius", "border-top-left-radius", "border-top-right-radius", "border-bottom-right-radius", "border-bottom-left-radius"})
    public void setBorderRadius(int i, ReadableArray readableArray) {
        this.mBackground.setBorderRadius(i, readableArray);
        markDirty();
    }

    @Override // com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode
    public void buildStyledSpan(int i, int i2, List<BaseTextShadowNode.SetSpanOperation> list) {
        super.buildStyledSpan(i, i2, list);
        if (needGenerateEventTargetSpan()) {
            list.add(new BaseTextShadowNode.SetSpanOperation(i, i2, toEventTargetSpan()));
        }
        if (this.mBackgroundColor != 0) {
            list.add(new BaseTextShadowNode.SetSpanOperation(i, i2, new BackgroundColorSpan(this.mBackgroundColor)));
        }
        if (this.mIsSetBackGroundImage) {
            list.add(new BaseTextShadowNode.SetSpanOperation(i, i2, new LynxTextBackgroundSpan(i, i2, this.mBackground)));
        }
        if (getTextAttributes().mFontSize != 1.0E21f) {
            list.add(new BaseTextShadowNode.SetSpanOperation(i, i2, new AbsoluteSizeSpan(Math.round(getTextAttributes().mFontSize))));
        }
        if (!TextUtils.isEmpty(getTextAttributes().mFontFamily)) {
            String str = getTextAttributes().mFontFamily;
            int typefaceStyle = getTypefaceStyle();
            Typeface typeface = TypefaceCache.getTypeface(getContext(), str, typefaceStyle);
            if (typeface == null) {
                FontFaceManager.getInstance().getTypeface(getContext(), str, typefaceStyle, new TextShadowNode.WeakTypefaceListener(this));
                typeface = DeviceUtils.getDefaultTypeface();
            }
            list.add(new BaseTextShadowNode.SetSpanOperation(i, i2, new FontFamilySpan(typeface)));
        }
    }
}

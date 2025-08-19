package com.lynx.tasm.behavior.ui.text;

import android.content.Context;
import android.graphics.RectF;
import android.text.Layout;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.event.EventTarget;
import com.lynx.tasm.behavior.shadow.text.TextUpdateBundle;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.behavior.ui.accessibility.CustomAccessibilityDelegateCompat;
import com.lynx.tasm.behavior.ui.utils.LynxUIHelper;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.gesture.GestureArenaMember;
import com.lynx.tasm.gesture.detector.GestureDetector;
import com.lynx.tasm.gesture.handler.BaseGestureHandler;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes46.dex */
public class UIText extends UIGroup<AndroidText> implements IUIText, GestureArenaMember {
    public Map<Integer, BaseGestureHandler> mGestureHandlers;

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public boolean canConsumeGesture(float f, float f2) {
        return true;
    }

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public int getMemberScrollX() {
        return 0;
    }

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public int getMemberScrollY() {
        return 0;
    }

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public boolean isAtBorder(boolean z) {
        return false;
    }

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public void onGestureScrollBy(float f, float f2) {
    }

    public void setColor(int i) {
    }

    public void setColor(Dynamic dynamic) {
    }

    public void setTextGradient(ReadableArray readableArray) {
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onPropsUpdated() {
        super.onPropsUpdated();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.gesture.GestureArenaMember
    public Map<Integer, BaseGestureHandler> getGestureHandlers() {
        return super.getGestureHandlers();
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        ((AndroidText) this.mView).release();
    }

    public CharSequence getOriginText() {
        T t2 = this.mView;
        if (t2 == 0) {
            return "";
        }
        return ((AndroidText) t2).getOriginText();
    }

    @Override // com.lynx.tasm.behavior.ui.text.IUIText
    public Layout getTextLayout() {
        T t2 = this.mView;
        if (t2 == 0) {
            return null;
        }
        return ((AndroidText) t2).getTextLayout();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public void initAccessibilityDelegate() {
        super.initAccessibilityDelegate();
        T t2 = this.mView;
        if (t2 != 0) {
            ViewCompat.setAccessibilityDelegate(t2, new CustomAccessibilityDelegateCompat(this));
        }
    }

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public void onInvalidate() {
        if (!isEnableNewGesture()) {
            return;
        }
        ViewCompat.postInvalidateOnAnimation(this.mView);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public CharSequence getAccessibilityLabel() {
        CharSequence accessibilityLabel = super.getAccessibilityLabel();
        if (!TextUtils.isEmpty(accessibilityLabel)) {
            return accessibilityLabel;
        }
        return ((AndroidText) this.mView).getText();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutUpdated() {
        super.onLayoutUpdated();
        int i = this.mPaddingLeft + this.mBorderLeftWidth;
        int i2 = this.mPaddingRight + this.mBorderRightWidth;
        this.mView.setPadding(i, this.mPaddingTop + this.mBorderTopWidth, i2, this.mPaddingBottom + this.mBorderBottomWidth);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onNodeReady() {
        super.onNodeReady();
        T t2 = this.mView;
        if (((AndroidText) t2).mTextUpdateBundle != null) {
            UITextUtils.HandleInlineViewTruncated(((AndroidText) t2).mTextUpdateBundle, this);
        }
    }

    public UIText(Context context) {
        super((LynxContext) context);
    }

    @LynxProp(defaultBoolean = false, name = "custom-context-menu")
    public void setCustomContextMenu(boolean z) {
        ((AndroidText) this.mView).setCustomContextMenu(z);
    }

    @LynxProp(defaultBoolean = false, name = "custom-text-selection")
    public void setCustomTextSelection(boolean z) {
        ((AndroidText) this.mView).setCustomTextSelection(z);
    }

    @LynxProp(defaultBoolean = false, name = "text-selection")
    public void setEnableTextSelection(boolean z) {
        ((AndroidText) this.mView).setEnableTextSelection(z);
    }

    @LynxProp(defaultInt = 0, name = "selection-background-color")
    public void setSelectionBackgroundColor(int i) {
        ((AndroidText) this.mView).updateSelectionBackgroundColor(i);
    }

    @LynxProp(defaultInt = 0, name = "selection-handle-color")
    public void setSelectionHandleColor(int i) {
        ((AndroidText) this.mView).updateSelectionHandleColor(i);
    }

    @LynxProp(defaultInt = 0, name = "selection-handle-size")
    public void setSelectionHandleSize(int i) {
        ((AndroidText) this.mView).updateSelectionHandleSize(i);
    }

    public void setTextGradient(String str) {
        LLog.e("UIText", "setTextGradient(String) is deprecated");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public AndroidText createView(Context context) {
        return new AndroidText(context);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setConsumeHoverEvent(boolean z) {
        super.setConsumeHoverEvent(z);
        T t2 = this.mView;
        if (t2 != 0) {
            ((AndroidView) t2).setConsumeHoverEvent(this.mConsumeHoverEvent);
        }
    }

    public UIText(LynxContext lynxContext) {
        super(lynxContext);
        this.mAccessibilityElementStatus = 1;
        if (this.mContext.isTextOverflowEnabled()) {
            this.mOverflow = 3;
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void copyPropFromOldUiInUpdateFlatten(LynxBaseUI lynxBaseUI) {
        super.copyPropFromOldUiInUpdateFlatten(lynxBaseUI);
        if (!(lynxBaseUI instanceof FlattenUIText)) {
            return;
        }
        updateExtraData(((FlattenUIText) lynxBaseUI).getTextBundle());
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    @LynxProp(name = "accessibility-label")
    public void setAccessibilityLabel(Dynamic dynamic) {
        super.setAccessibilityLabel(dynamic);
        T t2 = this.mView;
        if (t2 != 0) {
            t2.setFocusable(true);
            this.mView.setContentDescription(getAccessibilityLabel());
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setGestureDetectors(Map<Integer, GestureDetector> map) {
        super.setGestureDetectors(map);
        if (map != null && !map.isEmpty()) {
            ((AndroidView) this.mView).setGestureManager(getGestureArenaManager());
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void updateExtraData(Object obj) {
        if (obj instanceof TextUpdateBundle) {
            ((AndroidText) this.mView).setTextBundle((TextUpdateBundle) obj);
            Map<String, EventsListener> map = this.mEvents;
            if (map != null) {
                ((AndroidText) this.mView).setBindSelectionChange(map.containsKey("selectionchange"), getSign());
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.event.EventTarget
    public EventTarget hitTest(float f, float f2) {
        return hitTest(f, f2, false);
    }

    @LynxUIMethod
    public void getSelectedText(ReadableMap readableMap, Callback callback) {
        T t2 = this.mView;
        if (t2 != 0) {
            String selectedText = ((AndroidText) t2).getSelectedText();
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            javaOnlyMap.put("selectedText", selectedText);
            callback.invoke(0, javaOnlyMap);
            return;
        }
        callback.invoke(6);
    }

    private JavaOnlyMap getHandleMap(ArrayList<Float> arrayList, RectF rectF) {
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        float f = getLynxContext().getScreenMetrics().density;
        javaOnlyMap.putDouble("x", (((rectF.left + getPaddingLeft()) + getBorderLeftWidth()) + arrayList.get(0).floatValue()) / f);
        javaOnlyMap.putDouble("y", (((rectF.top + getPaddingTop()) + getBorderTopWidth()) + arrayList.get(1).floatValue()) / f);
        javaOnlyMap.putDouble("radius", arrayList.get(2).floatValue() / f);
        return javaOnlyMap;
    }

    @LynxUIMethod
    public void getTextBoundingRect(ReadableMap readableMap, Callback callback) {
        try {
            int i = readableMap.getInt("start");
            int i2 = readableMap.getInt("end");
            if (i <= i2 && i >= 0 && i2 >= 0) {
                T t2 = this.mView;
                if (t2 != 0) {
                    ArrayList<RectF> textBoundingBoxes = ((AndroidText) t2).getTextBoundingBoxes(i, i2);
                    if (textBoundingBoxes.size() > 0) {
                        callback.invoke(0, getTextBoundingRectFromBoxes(textBoundingBoxes, readableMap, LynxUIHelper.getRelativePositionInfo(this, readableMap)));
                        return;
                    }
                }
                callback.invoke(1, "Can not find text bounding rect.");
                return;
            }
            callback.invoke(4, "parameter is invalid");
        } catch (Exception e) {
            callback.invoke(1, e.getMessage());
        }
    }

    private JavaOnlyMap getMapFromRect(RectF rectF, RectF rectF2) {
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        float f = getLynxContext().getScreenMetrics().density;
        javaOnlyMap.putDouble("left", (((rectF.left + getPaddingLeft()) + getBorderLeftWidth()) + rectF2.left) / f);
        javaOnlyMap.putDouble("top", (((rectF.top + getPaddingTop()) + getBorderTopWidth()) + rectF2.top) / f);
        javaOnlyMap.putDouble("right", (((rectF.left + getPaddingLeft()) + getBorderLeftWidth()) + rectF2.right) / f);
        javaOnlyMap.putDouble("bottom", (((rectF.top + getPaddingTop()) + getBorderTopWidth()) + rectF2.bottom) / f);
        javaOnlyMap.putDouble("width", rectF2.width() / f);
        javaOnlyMap.putDouble("height", rectF2.height() / f);
        return javaOnlyMap;
    }

    @LynxUIMethod
    public void setTextSelection(ReadableMap readableMap, Callback callback) {
        int i;
        boolean z;
        boolean z2;
        try {
            double d = getLynxContext().getScreenMetrics().density;
            double d2 = ((readableMap.getDouble("startX") * d) - getPaddingLeft()) - getBorderLeftWidth();
            double d3 = ((readableMap.getDouble("startY") * d) - getPaddingTop()) - getBorderTopWidth();
            double d4 = ((readableMap.getDouble("endX") * d) - getPaddingLeft()) - getBorderLeftWidth();
            double d5 = ((readableMap.getDouble("endY") * d) - getPaddingTop()) - getBorderTopWidth();
            if (readableMap.hasKey("showStartHandle") && !readableMap.getBoolean("showStartHandle")) {
                z = false;
            } else {
                z = true;
            }
            if (readableMap.hasKey("showEndHandle") && !readableMap.getBoolean("showEndHandle")) {
                z2 = false;
            } else {
                z2 = true;
            }
            T t2 = this.mView;
            if (t2 != 0) {
                ArrayList<RectF> textSelection = ((AndroidText) t2).setTextSelection((float) d2, (float) d3, (float) d4, (float) d5, z, z2);
                if (textSelection.size() == 0) {
                    callback.invoke(0);
                    return;
                }
                RectF relativePositionInfo = LynxUIHelper.getRelativePositionInfo(this, readableMap);
                JavaOnlyMap textBoundingRectFromBoxes = getTextBoundingRectFromBoxes(textSelection, readableMap, relativePositionInfo);
                ArrayList<Float>[] handlesInfo = ((AndroidText) this.mView).getHandlesInfo();
                JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
                for (ArrayList<Float> arrayList : handlesInfo) {
                    javaOnlyArray.add(getHandleMap(arrayList, relativePositionInfo));
                }
                textBoundingRectFromBoxes.putArray("handles", javaOnlyArray);
                i = 2;
                try {
                    Object[] objArr = new Object[2];
                    objArr[0] = 0;
                    objArr[1] = textBoundingRectFromBoxes;
                    callback.invoke(objArr);
                    return;
                } catch (Exception e) {
                    e = e;
                    Object[] objArr2 = new Object[i];
                    objArr2[0] = 1;
                    objArr2[1] = e.getMessage();
                    callback.invoke(objArr2);
                    return;
                }
            }
            callback.invoke(6);
        } catch (Exception e2) {
            e = e2;
            i = 2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.event.EventTarget
    public EventTarget hitTest(float f, float f2, boolean z) {
        T t2 = this.mView;
        if (t2 == 0) {
            return this;
        }
        return UITextUtils.hitTest(this, f - (this.mPaddingLeft + this.mBorderLeftWidth), f2 - (this.mPaddingTop + this.mBorderTopWidth), this, ((AndroidText) t2).mTextLayout, UITextUtils.getSpanned((AndroidText) t2), ((AndroidText) getView()).mTextTranslateOffset, z);
    }

    private JavaOnlyMap getTextBoundingRectFromBoxes(ArrayList<RectF> arrayList, ReadableMap readableMap, RectF rectF) {
        RectF rectF2 = new RectF(arrayList.get(0));
        for (int i = 1; i < arrayList.size(); i++) {
            rectF2.union(arrayList.get(i));
        }
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.putMap("boundingRect", getMapFromRect(rectF, rectF2));
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            javaOnlyArray.add(getMapFromRect(rectF, arrayList.get(i2)));
        }
        javaOnlyMap.putArray("boxes", javaOnlyArray);
        return javaOnlyMap;
    }
}

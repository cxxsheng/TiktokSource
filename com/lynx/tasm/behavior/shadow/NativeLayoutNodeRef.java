package com.lynx.tasm.behavior.shadow;

import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.event.EventTarget;
import com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode;
import com.lynx.tasm.behavior.shadow.text.EventTargetSpan;
import com.lynx.tasm.behavior.shadow.text.NativeLayoutNodeSpan;
import com.lynx.tasm.event.EventsListener;
import java.util.List;
import java.util.Map;

/* loaded from: classes46.dex */
public class NativeLayoutNodeRef extends ShadowNode {
    public String mIdSelector;
    public int mSpanEnd;
    public int mSpanOriginEnd;
    public int mSpanOriginStart;
    public int mSpanStart;

    @Override // com.lynx.tasm.behavior.shadow.ShadowNode
    public boolean needGenerateEventTargetSpan() {
        return true;
    }

    @Override // com.lynx.tasm.behavior.shadow.ShadowNode
    public boolean supportInlineView() {
        return true;
    }

    public String getIdSelector() {
        return this.mIdSelector;
    }

    public int getSpanEnd() {
        return this.mSpanEnd;
    }

    public int getSpanStart() {
        return this.mSpanStart;
    }

    public void resetNativeNodeIndex() {
        this.mSpanStart = this.mSpanOriginStart;
        this.mSpanEnd = this.mSpanOriginEnd;
    }

    @Override // com.lynx.tasm.behavior.shadow.ShadowNode
    public EventTargetSpan toEventTargetSpan() {
        return new InlineViewEventSpan(getSignature(), this.mEvents, this.mIgnoreFocus, this.mEnableTouchPseudoPropagation, this.mEventThrough, this.mDataset);
    }

    @Override // com.lynx.tasm.behavior.shadow.ShadowNode
    public void setContext(LynxContext lynxContext) {
        super.setContext(lynxContext);
    }

    @LynxProp(name = "idSelector")
    public void setIdSelector(String str) {
        this.mIdSelector = str;
    }

    @Override // com.lynx.tasm.behavior.shadow.ShadowNode
    @LynxProp(name = "vertical-align")
    public void setVerticalAlign(ReadableArray readableArray) {
        setVerticalAlignOnShadowNode(readableArray);
    }

    public void updateNativeNodeIndex(int i) {
        this.mSpanStart += i;
        this.mSpanEnd += i;
    }

    public void alignNativeNode(AlignContext alignContext, AlignParam alignParam) {
        if (isDestroyed()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("alignNativeNode for null, tag: ");
            sb.append(getTagName());
            reportNullError(StringBuilderCache.release(sb));
            return;
        }
        this.layoutNodeManager.alignNativeNode(getSignature(), alignParam.getTopOffset(), alignParam.getLeftOffset());
    }

    public MeasureResult measureNativeNodeWithBaseline(MeasureContext measureContext, MeasureParam measureParam) {
        if (isDestroyed()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("measureNativeNode for null, tag: ");
            sb.append(getTagName());
            reportNullError(StringBuilderCache.release(sb));
            return new MeasureResult(0.0f, 0.0f);
        }
        int[] iArrMeasureNativeNodeReturnWithBaseline = this.layoutNodeManager.measureNativeNodeReturnWithBaseline(getSignature(), measureParam.mWidth, measureParam.mWidthMode.intValue(), measureParam.mHeight, measureParam.mHeightMode.intValue(), measureContext.mFinalMeasure);
        return new MeasureResult(iArrMeasureNativeNodeReturnWithBaseline[0], iArrMeasureNativeNodeReturnWithBaseline[1], iArrMeasureNativeNodeReturnWithBaseline[2]);
    }

    public MeasureResult measureNativeNode(MeasureContext measureContext, MeasureParam measureParam) {
        if (isDestroyed()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("measureNativeNode for null, tag: ");
            sb.append(getTagName());
            reportNullError(StringBuilderCache.release(sb));
            return new MeasureResult(0.0f, 0.0f);
        }
        if (getShadowStyle() != null && getShadowStyle().verticalAlign == 1) {
            int[] iArrMeasureNativeNodeReturnWithBaseline = this.layoutNodeManager.measureNativeNodeReturnWithBaseline(getSignature(), measureParam.mWidth, measureParam.mWidthMode.intValue(), measureParam.mHeight, measureParam.mHeightMode.intValue(), measureContext.mFinalMeasure);
            return new MeasureResult(iArrMeasureNativeNodeReturnWithBaseline[0], iArrMeasureNativeNodeReturnWithBaseline[1], iArrMeasureNativeNodeReturnWithBaseline[2]);
        }
        long jMeasureNativeNode = this.layoutNodeManager.measureNativeNode(getSignature(), measureParam.mWidth, measureParam.mWidthMode.intValue(), measureParam.mHeight, measureParam.mHeightMode.intValue(), measureContext.mFinalMeasure);
        return new MeasureResult(MeasureOutput.getWidth(jMeasureNativeNode), MeasureOutput.getHeight(jMeasureNativeNode));
    }

    public NativeLayoutNodeSpan generateStyleSpan(int i, int i2, List<BaseTextShadowNode.SetSpanOperation> list) {
        this.mSpanOriginStart = i;
        this.mSpanStart = i;
        this.mSpanOriginEnd = i2;
        this.mSpanEnd = i2;
        NativeLayoutNodeSpan nativeLayoutNodeSpan = new NativeLayoutNodeSpan();
        if (getShadowStyle() != null) {
            nativeLayoutNodeSpan.setVerticalAlign(getShadowStyle().verticalAlign, getShadowStyle().verticalAlignLength);
        }
        list.add(new BaseTextShadowNode.SetSpanOperation(i, i2, nativeLayoutNodeSpan));
        if (needGenerateEventTargetSpan()) {
            list.add(new BaseTextShadowNode.SetSpanOperation(i, i2, toEventTargetSpan()));
        }
        return nativeLayoutNodeSpan;
    }

    public static class InlineViewEventSpan extends EventTargetSpan {
        public InlineViewEventSpan(int i, Map<String, EventsListener> map, EventTarget.EnableStatus enableStatus, boolean z, EventTarget.EnableStatus enableStatus2, ReadableMap readableMap) {
            super(i, map, enableStatus, z, enableStatus2, readableMap);
        }
    }
}

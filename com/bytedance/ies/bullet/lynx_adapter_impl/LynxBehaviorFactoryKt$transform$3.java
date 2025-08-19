package com.bytedance.ies.bullet.lynx_adapter_impl;

import X.AbstractC1533550ptu;
import X.C1804380wwj;
import X.InterfaceC1516830pSw;
import android.content.Context;
import android.graphics.Rect;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxUIWrapper;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMapKeySetIterator;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.shadow.text.TextUpdateBundle;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.event.LynxCustomEvent;
import com.lynx.tasm.event.LynxDetailEvent;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LynxBehaviorFactoryKt$transform$3 extends LynxUI<Object> {
    public final /* synthetic */ LynxUIWrapper a;
    public final /* synthetic */ LynxContext b;

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void onLayoutUpdated() {
        super.onLayoutUpdated();
        LynxUIWrapper lynxUIWrapper = this.a;
        if (lynxUIWrapper != null) {
            lynxUIWrapper.onLayoutUpdated();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void initialize() {
        super.initialize();
        LynxUIWrapper lynxUIWrapper = this.a;
        if (lynxUIWrapper != null) {
            lynxUIWrapper.initialize();
        }
        LynxUIWrapper lynxUIWrapper2 = this.a;
        if (lynxUIWrapper2 != null) {
            T mView = this.mView;
            Intrinsics.checkExpressionValueIsNotNull(mView, "mView");
            lynxUIWrapper2.setMInnerView(mView);
        }
        LynxUIWrapper lynxUIWrapper3 = this.a;
        if (lynxUIWrapper3 != null) {
            lynxUIWrapper3.setSign(getSign());
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final Object createView(Context context) {
        LynxUIWrapper lynxUIWrapper = this.a;
        if (lynxUIWrapper != null) {
            return lynxUIWrapper.createView(context);
        }
        return null;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void updateExtraData(Object obj) {
        super.updateExtraData(obj);
        if (obj instanceof TextUpdateBundle) {
            LynxUIWrapper lynxUIWrapper = this.a;
            if (lynxUIWrapper != null) {
                TextUpdateBundle textUpdateBundle = (TextUpdateBundle) obj;
                textUpdateBundle.hasImages();
                textUpdateBundle.getTextLayout();
                lynxUIWrapper.updateExtraData(new Object() { // from class: X.0quP
                });
                return;
            }
            return;
        }
        LynxUIWrapper lynxUIWrapper2 = this.a;
        if (lynxUIWrapper2 == null) {
            return;
        }
        lynxUIWrapper2.updateExtraData(obj);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void afterPropsUpdated(StylesDiffMap stylesDiffMap) {
        InterfaceC1516830pSw mPropSetter;
        super.afterPropsUpdated(stylesDiffMap);
        LynxUIWrapper lynxUIWrapper = this.a;
        if (lynxUIWrapper != null && (mPropSetter = lynxUIWrapper.getMPropSetter()) != null) {
            if (stylesDiffMap == null) {
                Intrinsics.throwNpe();
            }
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = stylesDiffMap.mBackingMap.keySetIterator();
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String key = readableMapKeySetIteratorKeySetIterator.nextKey();
                Intrinsics.checkExpressionValueIsNotNull(key, "key");
                Object obj = null;
                if (stylesDiffMap.hasKey(key)) {
                    Object obj2 = stylesDiffMap.mBackingMap;
                    if (!(obj2 instanceof JavaOnlyMap)) {
                        obj2 = null;
                    }
                    HashMap map = (HashMap) obj2;
                    if (map != null) {
                        obj = map.get(key);
                    }
                }
                mPropSetter.setProperty(key, obj);
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final Object createView(Context context, Object obj) {
        LynxUIWrapper lynxUIWrapper = this.a;
        if (lynxUIWrapper != null) {
            return lynxUIWrapper.createView(context, obj);
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxBehaviorFactoryKt$transform$3(LynxUIWrapper<Object> lynxUIWrapper, LynxContext lynxContext, LynxContext lynxContext2) {
        super(lynxContext2);
        this.a = lynxUIWrapper;
        this.b = lynxContext;
        ((AbstractC1533550ptu) lynxUIWrapper).LJ.LIZ = new C1804380wwj() { // from class: X.0wwi
            public final EventEmitter LIZ;

            {
                LynxContext lynxContext3 = this.LIZIZ.b;
                if (lynxContext3 == null) {
                    Intrinsics.throwNpe();
                }
                this.LIZ = lynxContext3.getEventEmitter();
            }

            @Override // X.C1804380wwj
            public final void LIZ(C301140BkT c301140BkT) {
                LynxCustomEvent lynxCustomEvent;
                if (c301140BkT instanceof C1804390wwk) {
                    int sign = this.LIZIZ.getSign();
                    String str = c301140BkT.LIZ;
                    Map linkedHashMap = c301140BkT.LIZIZ;
                    if (linkedHashMap == null) {
                        linkedHashMap = new LinkedHashMap();
                    }
                    lynxCustomEvent = new LynxDetailEvent(sign, str, linkedHashMap);
                    lynxCustomEvent.eventParams().putAll(null);
                } else {
                    int sign2 = this.LIZIZ.getSign();
                    String str2 = c301140BkT.LIZ;
                    Map linkedHashMap2 = c301140BkT.LIZIZ;
                    if (linkedHashMap2 == null) {
                        linkedHashMap2 = new LinkedHashMap();
                    }
                    lynxCustomEvent = new LynxCustomEvent(sign2, str2, linkedHashMap2);
                }
                this.LIZ.sendCustomEvent(lynxCustomEvent);
            }
        };
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void updateLayout(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect) {
        super.updateLayout(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect);
        LynxUIWrapper lynxUIWrapper = this.a;
        if (lynxUIWrapper != null) {
            lynxUIWrapper.updateLayout(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void updateLayoutInfo(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect) {
        super.updateLayoutInfo(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect);
        LynxUIWrapper lynxUIWrapper = this.a;
        if (lynxUIWrapper != null) {
            lynxUIWrapper.updateLayoutInfo(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect);
        }
    }
}

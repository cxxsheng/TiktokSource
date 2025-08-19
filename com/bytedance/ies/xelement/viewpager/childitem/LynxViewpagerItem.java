package com.bytedance.ies.xelement.viewpager.childitem;

import X.C1904870zYo;
import X.C1904880zYp;
import X.InterfaceC1904890zYq;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.viewpager.childitem.LynxViewpagerItem;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.IDrawChildHook;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxDetailEvent;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class LynxViewpagerItem extends UIGroup<C1904870zYo> {
    public static final C1904880zYp Companion = new Object() { // from class: X.0zYp
    };
    public boolean mEnableIsAttached;
    public InterfaceC1904890zYq mPropChaneListener;
    public String tag;

    public final String getTag$x_element_fold_view_release() {
        return String.valueOf(this.tag);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0zYo] */
    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public C1904870zYo createView(final Context context) {
        return new AndroidView(context, this) { // from class: X.0zYo
            public final LynxViewpagerItem a;

            @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.xe.vie4.childitem.LynxViewPagerItemView", "com_bytedance_ies_xelement_viewpager_childitem_LynxViewPagerItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            {
                Intrinsics.checkNotNullParameter(this, "viewpagerItem");
                new LinkedHashMap();
                this.a = this;
            }

            @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.View
            public final void onMeasure(int i, int i2) {
                int width;
                View view;
                super.onMeasure(i, i2);
                if (getMeasuredWidth() == 0) {
                    Object parent = getParent();
                    if ((parent instanceof C1ASX) && (view = (View) parent) != null) {
                        width = view.getMeasuredWidth();
                    } else {
                        width = this.a.getWidth();
                    }
                    setMeasuredDimension(width, View.MeasureSpec.getSize(i2));
                    IDrawChildHook iDrawChildHook = this.mDrawChildHook;
                    if (iDrawChildHook != null) {
                        iDrawChildHook.performMeasureChildrenUI();
                    }
                }
            }
        };
    }

    public final void setPropChaneListener$x_element_fold_view_release(InterfaceC1904890zYq mPropChaneListener) {
        Intrinsics.checkNotNullParameter(mPropChaneListener, "mPropChaneListener");
        this.mPropChaneListener = mPropChaneListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxViewpagerItem(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, EventsListener> map) {
        super.setEvents(map);
        if (map != null) {
            this.mEnableIsAttached = map.containsKey("attach");
        }
    }

    @LynxProp(name = "tag")
    public final void setTag(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.tag = tag;
        InterfaceC1904890zYq interfaceC1904890zYq = this.mPropChaneListener;
        if (interfaceC1904890zYq != null) {
            interfaceC1904890zYq.LIZ(tag);
        }
    }

    public final void sendIsAttachedEvent$x_element_fold_view_release(boolean z, int i) {
        if (!this.mEnableIsAttached) {
            return;
        }
        EventEmitter eventEmitter = getLynxContext().getEventEmitter();
        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "attach");
        lynxDetailEvent.addDetail("attach", Boolean.valueOf(z));
        lynxDetailEvent.addDetail("tag", getTag$x_element_fold_view_release());
        lynxDetailEvent.addDetail("index", Integer.valueOf(i));
        eventEmitter.sendCustomEvent(lynxDetailEvent);
    }
}

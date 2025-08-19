package com.bytedance.android.shopping.anchorv4.voavhs.base.elements;

import X.C0CSB;
import X.C0CTL;
import X.C0XNL;
import X.C337460D4r;
import X.InterfaceC319430CXi;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.base.Background;
import com.bytedance.android.shopping.anchorv4.dto.base.Radius;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement;
import com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class TextWithOneIconElementView extends FrameLayout implements ActionHubAccessor, C0CTL {
    public static final C0CSB j = new Object() { // from class: X.0CSB
    };
    public InterfaceC319430CXi a;
    public String b;
    public TextWithOneIconElement c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public View g;
    public final Lazy h;
    public String i;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextWithOneIconElementView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, null, 28);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final InterfaceC319430CXi actionHub() {
        return this.a;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final Object descriptionVO() {
        return this.c;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final void dispatchPossibleShow() {
        ActionHubAccessor.DefaultImpls.LIZIZ(this);
    }

    public final TextWithOneIconElement getDescriptionVO() {
        return this.c;
    }

    public final View getIconView() {
        return this.g;
    }

    private final LinearLayout getLinearWrapBox() {
        return (LinearLayout) this.h.getValue();
    }

    private final C337460D4r getRadiusHelper() {
        return (C337460D4r) this.d.getValue();
    }

    private final Map<String, TextWithOneIconElement> getStatusMap() {
        return (Map) this.e.getValue();
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final Action associatedAction() {
        TextWithOneIconElement textWithOneIconElement = this.c;
        if (textWithOneIconElement != null) {
            return textWithOneIconElement.getAction();
        }
        return null;
    }

    public final TextElementView getTextElementView() {
        return (TextElementView) this.f.getValue();
    }

    @Override // X.C0CTL
    public String getViewTag() {
        TextWithOneIconElement textWithOneIconElement = this.c;
        if (textWithOneIconElement != null) {
            return textWithOneIconElement.getTag();
        }
        return null;
    }

    public final void setDescriptionVO(TextWithOneIconElement textWithOneIconElement) {
        this.c = textWithOneIconElement;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final String getOnLimitClickBindKey(Action action) {
        return ActionHubAccessor.DefaultImpls.LIZJ(action);
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public void setActionHub(InterfaceC319430CXi hub) {
        Intrinsics.checkNotNullParameter(hub, "hub");
        this.a = hub;
    }

    private final void setRadius(TextWithOneIconElement textWithOneIconElement) {
        Radius radius;
        C337460D4r radiusHelper = getRadiusHelper();
        Background background = textWithOneIconElement.getBackground();
        if (background != null) {
            radius = background.getRadius();
        } else {
            radius = null;
        }
        radiusHelper.LJFF(radius);
    }

    public final void LIZIZ(String status) {
        TextWithOneIconElement textWithOneIconElementFindStatus;
        Intrinsics.checkNotNullParameter(status, "status");
        TextWithOneIconElement textWithOneIconElement = this.c;
        if (textWithOneIconElement != null && (textWithOneIconElementFindStatus = textWithOneIconElement.findStatus(status)) != null) {
            LIZ(this, textWithOneIconElementFindStatus, null, false, null, 14);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        getRadiusHelper().LJ(canvas);
        super.draw(canvas);
        getRadiusHelper().LIZLLL(canvas);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.ba.ele.TextWithOneIconElementView", "com_bytedance_android_shopping_anchorv4_voavhs_base_elements_TextWithOneIconElementView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        getRadiusHelper().LIZJ(i, i2);
    }

    public /* synthetic */ TextWithOneIconElementView(Context context, AttributeSet attributeSet, String str, int i) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0, null, (i & 16) != 0 ? null : str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextWithOneIconElementView(final Context context, AttributeSet attributeSet, int i, InterfaceC319430CXi interfaceC319430CXi, String str) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = interfaceC319430CXi;
        this.b = str;
        this.d = LazyKt__LazyJVMKt.lazy(new Function0<C337460D4r>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView$radiusHelper$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C337460D4r invoke() {
                return new C337460D4r(this.this$0);
            }
        });
        this.e = LazyKt__LazyJVMKt.lazy((TextWithOneIconElementView$statusMap$2) new Function0<Map<String, TextWithOneIconElement>>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView$statusMap$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, TextWithOneIconElement> invoke() {
                return new LinkedHashMap();
            }
        });
        this.f = LazyKt__LazyJVMKt.lazy(new Function0<TextElementView>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView$textElementView$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ TextElementView invoke() {
                return new TextElementView(context, null, this.b, 14);
            }
        });
        this.h = LazyKt__LazyJVMKt.lazy(new Function0<LinearLayout>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView$linearWrapBox$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ LinearLayout invoke() {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setGravity(17);
                return linearLayout;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView r11, com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement r12, java.lang.String r13, boolean r14, java.lang.String r15, int r16) {
        /*
            Method dump skipped, instructions count: 634
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView.LIZ(com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView, com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement, java.lang.String, boolean, java.lang.String, int):void");
    }
}

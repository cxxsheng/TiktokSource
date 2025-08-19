package com.bytedance.android.shopping.anchorv4.voavhs.processflow;

import X.C04WG;
import X.C0XNL;
import X.C357840Dtj;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.extensions.ImageExtensionsKt;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.drawee.view.SimpleDraweeView;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4PathEffectFlowLayout extends ConstraintLayout {
    public final List<View> a;
    public final Paint b;
    public final int c;
    public final int d;
    public final int e;
    public final Path f;
    public List<TextWithOneIconElement> g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnchorV4PathEffectFlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.pro169.AnchorV4PathEffectFlowLayout", "com_bytedance_android_shopping_anchorv4_voavhs_processflow_AnchorV4PathEffectFlowLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Iterator it = ((ArrayList) this.a).iterator();
        float f = 0.0f;
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            View view = (View) next;
            Rect rect = new Rect();
            view.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view, rect);
            if (i2 == 0) {
                i = rect.right;
            } else {
                this.b.setColor(C04WG.LIZ(0, "#16182333"));
                float f2 = this.e;
                float f3 = rect.left - f2;
                float fExactCenterY = rect.exactCenterY();
                Paint paint = this.b;
                canvas.drawLine(f3 - this.d, fExactCenterY, f + f2, fExactCenterY, paint);
                this.f.reset();
                this.f.moveTo(f3 - this.d, fExactCenterY - (this.c / 2.0f));
                this.f.lineTo(f3 - this.d, (this.c / 2.0f) + fExactCenterY);
                this.f.lineTo(f3, fExactCenterY);
                this.f.close();
                canvas.drawPath(this.f, paint);
                i = rect.right;
            }
            f = i;
            i2 = i3;
        }
    }

    public final void D1(List<TextWithOneIconElement> list) {
        boolean z;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        ((ArrayList) this.a).clear();
        this.g = list;
        View view = null;
        if (list != null) {
            for (TextWithOneIconElement textWithOneIconElement : list) {
                SimpleDraweeView simpleDraweeView = new SimpleDraweeView(getContext());
                ImageExtensionsKt.LIZLLL(simpleDraweeView, textWithOneIconElement.getIcon(), null);
                simpleDraweeView.setId(ViewCompat.generateViewId());
                SceneContextHookUtil.setViewInvokePoint(simpleDraweeView, "com.bytedance.android.shopping.anchorv4.voavhs.processflow.AnchorV4PathEffectFlowLayout.bind()");
                ((ArrayList) this.a).add(simpleDraweeView);
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                TextElementView textElementView = new TextElementView(context, null, null, 30);
                textElementView.LJIJJ(textWithOneIconElement.getContent());
                textElementView.setId(ViewCompat.generateViewId());
                SceneContextHookUtil.setViewInvokePoint(textElementView, "com.bytedance.android.shopping.anchorv4.voavhs.processflow.AnchorV4PathEffectFlowLayout.bind()");
                textElementView.setGravity(17);
                addView(simpleDraweeView);
                ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
                layoutParams.startToStart = simpleDraweeView.getId();
                layoutParams.endToEnd = simpleDraweeView.getId();
                layoutParams.topToBottom = simpleDraweeView.getId();
                layoutParams.bottomToBottom = 0;
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = C357840Dtj.LIZIZ(Integer.valueOf(textWithOneIconElement.getSpace()));
                layoutParams.verticalBias = 0.0f;
                addView(textElementView, layoutParams);
            }
        }
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(this);
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.a).iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            View view2 = (View) next;
            if (i == getChildCount() - 1) {
                z = true;
            } else {
                z = false;
            }
            if (view != null) {
                constraintSet.connect(view2.getId(), 1, view.getId(), 2);
                if (z) {
                    constraintSet.connect(view2.getId(), 2, 0, 2);
                }
            } else {
                constraintSet.connect(view2.getId(), 1, 0, 1);
            }
            arrayList.add(Integer.valueOf(view2.getId()));
            view = view2;
            i = i2;
        }
        if (arrayList.size() >= 2) {
            constraintSet.createHorizontalChain(0, 1, 0, 2, CollectionsKt___CollectionsKt.toIntArray(arrayList), null, 1);
            constraintSet.applyTo(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorV4PathEffectFlowLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList();
        Paint paint = new Paint();
        this.b = paint;
        DashPathEffect dashPathEffect = new DashPathEffect(new float[]{DimensUtilKt.dp2Px(context, 2.0f), DimensUtilKt.dp2Px(context, 2.0f)}, 1.0f);
        this.c = DimensUtilKt.dp2Px(context, 5.0f);
        this.d = DimensUtilKt.dp2Px(context, 4.0f);
        this.e = DimensUtilKt.dp2Px(context, 8.0f);
        this.f = new Path();
        paint.setStrokeWidth(DimensUtilKt.dp2Px(context, 1.0f));
        paint.setAntiAlias(true);
        paint.setPathEffect(dashPathEffect);
        setClipChildren(false);
        setClipToPadding(false);
        setWillNotDraw(false);
    }

    public /* synthetic */ AnchorV4PathEffectFlowLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }
}

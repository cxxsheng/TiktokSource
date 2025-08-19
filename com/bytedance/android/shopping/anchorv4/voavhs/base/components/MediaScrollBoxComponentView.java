package com.bytedance.android.shopping.anchorv4.voavhs.base.components;

import X.C0CYF;
import X.C0XNL;
import X.C357840Dtj;
import X.InterfaceC319430CXi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.SharedUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.base.ShowEvent;
import com.bytedance.android.shopping.anchorv4.dto.components.MediaScrollBoxComponent;
import com.bytedance.android.shopping.anchorv4.dto.elements.MediaBoxElement;
import com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.MediaBoxElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.extensions.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class MediaScrollBoxComponentView extends FrameLayout implements ActionHubAccessor, C0CYF {
    public static final /* synthetic */ int e = 0;
    public InterfaceC319430CXi a;
    public boolean b;
    public HorizontalScrollView c;
    public MediaScrollBoxComponent d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MediaScrollBoxComponentView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final Action associatedAction() {
        return null;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final InterfaceC319430CXi actionHub() {
        return this.a;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final Object descriptionVO() {
        return this.d;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final void dispatchPossibleShow() {
        ActionHubAccessor.DefaultImpls.LIZIZ(this);
    }

    public final HorizontalScrollView getHorizontalScrollView() {
        return this.c;
    }

    @Override // X.C0CYF
    public final List<ShowEvent> showEvent() {
        MediaScrollBoxComponent mediaScrollBoxComponent = this.d;
        if (mediaScrollBoxComponent != null) {
            return mediaScrollBoxComponent.getShowEvent();
        }
        return null;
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

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.sh.anc1.vo.ba.com7.MediaScrollBoxComponentView", "com_bytedance_android_shopping_anchorv4_voavhs_base_components_MediaScrollBoxComponentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(MediaScrollBoxComponent mediaScrollBoxComponent, boolean z) {
        List medias;
        this.d = mediaScrollBoxComponent;
        this.b = z;
        if (mediaScrollBoxComponent != null && (medias = mediaScrollBoxComponent.getMedias()) != null && (!medias.isEmpty())) {
            float fLIZIZ = (SharedUtils.SCREEN_WIDTH_WITH_PADDING_40 - (C357840Dtj.LIZIZ(Integer.valueOf(mediaScrollBoxComponent.getSpace())) * (((int) (1 / mediaScrollBoxComponent.getEdgePercent())) - 1))) * mediaScrollBoxComponent.getEdgePercent();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
            if (mediaScrollBoxComponent.getScrollable()) {
                int space = mediaScrollBoxComponent.getSpace();
                int alignStrategy = mediaScrollBoxComponent.getAlignStrategy();
                HorizontalScrollView horizontalScrollView = new HorizontalScrollView(getContext());
                horizontalScrollView.setHorizontalScrollBarEnabled(false);
                horizontalScrollView.setHorizontalFadingEdgeEnabled(false);
                horizontalScrollView.addView(LIZIZ(space, (int) fLIZIZ, alignStrategy, medias));
                this.c = horizontalScrollView;
                addView(horizontalScrollView);
            } else {
                addView(LIZIZ(mediaScrollBoxComponent.getSpace(), (int) fLIZIZ, mediaScrollBoxComponent.getAlignStrategy(), medias));
            }
            ActionHubAccessor.DefaultImpls.LIZ(this, this, mediaScrollBoxComponent.getAction());
            return;
        }
        setVisibility(8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MediaScrollBoxComponentView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.a = null;
    }

    public final LinearLayout LIZIZ(int i, int i2, int i3, List list) {
        LinearLayout.LayoutParams layoutParams;
        LinearLayout linearLayout = new LinearLayout(getContext());
        int i4 = 0;
        linearLayout.setOrientation(0);
        ExtensionsKt.LIZ(linearLayout, i3);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Context context = linearLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            MediaBoxElementView mediaBoxElementView = new MediaBoxElementView(context, null, 14);
            MediaBoxElementView.LIZIZ(mediaBoxElementView, (MediaBoxElement) obj, null, this.b, 2);
            arrayList.add(mediaBoxElementView);
            if (i2 <= 0) {
                layoutParams = new LinearLayout.LayoutParams(-2, -2);
            } else {
                layoutParams = new LinearLayout.LayoutParams(i2, i2);
            }
            if (i4 > 0) {
                layoutParams.leftMargin = C357840Dtj.LIZIZ(Integer.valueOf(i));
            }
            linearLayout.addView(mediaBoxElementView, layoutParams);
            i4 = i5;
        }
        return linearLayout;
    }
}

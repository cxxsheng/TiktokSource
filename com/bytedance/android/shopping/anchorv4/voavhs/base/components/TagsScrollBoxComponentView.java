package com.bytedance.android.shopping.anchorv4.voavhs.base.components;

import X.C0CSB;
import X.C0CUQ;
import X.C0CYF;
import X.C0XNL;
import X.C357840Dtj;
import X.InterfaceC319430CXi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.base.ShowEvent;
import com.bytedance.android.shopping.anchorv4.dto.components.TagsScrollBoxComponent;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement;
import com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.extensions.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes53.dex */
public final class TagsScrollBoxComponentView extends FrameLayout implements ActionHubAccessor, C0CYF {
    public InterfaceC319430CXi a;
    public C0CUQ b;
    public ViewGroup c;
    public boolean d;
    public List<String> e;
    public String f;
    public TagsScrollBoxComponent g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TagsScrollBoxComponentView(Context context, AttributeSet attributeSet) {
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
        return this.g;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final void dispatchPossibleShow() {
        ActionHubAccessor.DefaultImpls.LIZIZ(this);
    }

    public final ViewGroup getOverflowContainer() {
        return this.c;
    }

    public final boolean getShouldBanClipChildren() {
        return this.d;
    }

    public final List<String> getShowExtraElement() {
        return this.e;
    }

    public final C0CUQ getSkuSpecText() {
        return this.b;
    }

    @Override // X.C0CYF
    public final List<ShowEvent> showEvent() {
        TagsScrollBoxComponent tagsScrollBoxComponent = this.g;
        if (tagsScrollBoxComponent != null) {
            return tagsScrollBoxComponent.getShowEvent();
        }
        return null;
    }

    public final void setOverflowContainer(ViewGroup viewGroup) {
        this.c = viewGroup;
    }

    public final void setShouldBanClipChildren(boolean z) {
        this.d = z;
    }

    public final void setShowExtraElement(List<String> list) {
        this.e = list;
    }

    public final void setSkuSpecText(C0CUQ c0cuq) {
        this.b = c0cuq;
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
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.ba.com7.TagsScrollBoxComponentView", "com_bytedance_android_shopping_anchorv4_voavhs_base_components_TagsScrollBoxComponentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int iIntValue;
        ViewGroup viewGroup;
        int space;
        super.onMeasure(i, i2);
        C0CUQ c0cuq = this.b;
        if (c0cuq != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ExtensionsKt.LIZLLL(this, "spec", arrayList);
            if (arrayList.isEmpty()) {
                ExtensionsKt.LIZLLL(this, "image_spec", arrayList);
            }
            ExtensionsKt.LIZLLL(this, "spec_sum", arrayList2);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((View) it.next()).measure(View.MeasureSpec.makeMeasureSpec(0, 0), i2);
            }
            Ref.IntRef intRef = new Ref.IntRef();
            View view = (View) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList2);
            if (view != null) {
                view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), i2);
                iIntValue = Integer.valueOf(UIUtils.px2dip(getContext(), view.getMeasuredWidth())).intValue();
            } else {
                iIntValue = 0;
            }
            intRef.element = iIntValue;
            int iPx2dip = ((UIUtils.px2dip(getContext(), UIUtils.getScreenWidth(getContext())) - 40) - 12) - c0cuq.LIZ();
            Iterator it2 = arrayList.iterator();
            boolean z = false;
            int i3 = 0;
            while (it2.hasNext()) {
                View view2 = (View) it2.next();
                if (z) {
                    arrayList3.add(view2);
                } else {
                    int iPx2dip2 = UIUtils.px2dip(getContext(), view2.getMeasuredWidth());
                    TagsScrollBoxComponent tagsScrollBoxComponent = this.g;
                    if (tagsScrollBoxComponent != null) {
                        space = tagsScrollBoxComponent.getSpace();
                    } else {
                        space = 0;
                    }
                    i3 += iPx2dip2 + space;
                    if (iPx2dip - i3 < intRef.element) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
            super.onMeasure(i, i2);
            this.b = null;
            if (z) {
                View view3 = (View) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList2);
                ViewGroup viewGroup2 = this.c;
                if (viewGroup2 != null && view3 != null) {
                    ViewParent parent = view3.getParent();
                    if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view3);
                    }
                    view3.setBackgroundResource(R.drawable.__res_0x7f085a4d);
                    viewGroup2.addView(view3, new ViewGroup.LayoutParams(-2, getMeasuredHeight()));
                }
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    ((View) it3.next()).setVisibility(8);
                }
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TagsScrollBoxComponentView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.a = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final LinearLayout LIZJ(int i, int i2, List list) {
        List<String> list2;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        ExtensionsKt.LIZ(linearLayout, i2);
        int i3 = 0;
        for (Object obj : list) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            TextWithOneIconElement textWithOneIconElement = (TextWithOneIconElement) obj;
            if (textWithOneIconElement.getShowFirstScreen() || ((list2 = this.e) != null && CollectionsKt___CollectionsKt.contains(list2, textWithOneIconElement.getElementId()))) {
                C0CSB c0csb = TextWithOneIconElementView.j;
                Context context = linearLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                c0csb.getClass();
                TextWithOneIconElementView textWithOneIconElementView = new TextWithOneIconElementView(context, null, null == true ? 1 : 0, 30);
                TextWithOneIconElementView.LIZ(textWithOneIconElementView, textWithOneIconElement, null, false, this.f, 6);
                if (this.b != null) {
                    textWithOneIconElementView.setMinimumWidth(C357840Dtj.LIZIZ(28));
                    textWithOneIconElementView.setMinimumHeight(C357840Dtj.LIZIZ(28));
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
                if (i3 > 0) {
                    marginLayoutParams.leftMargin = C357840Dtj.LIZIZ(Integer.valueOf(i));
                }
                linearLayout.setGravity(16);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textWithOneIconElementView, marginLayoutParams);
                textWithOneIconElementView.setClipChildren(!this.d);
                textWithOneIconElementView.setClipToPadding(!this.d);
                linearLayout.addView(textWithOneIconElementView);
            }
            i3 = i4;
        }
        return linearLayout;
    }

    public final void LIZ(TagsScrollBoxComponent tagsScrollBoxComponent, List list, boolean z, String str) {
        List buttonList;
        this.e = list;
        this.g = tagsScrollBoxComponent;
        this.d = z;
        this.f = str;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        if (tagsScrollBoxComponent != null && (buttonList = tagsScrollBoxComponent.getButtonList()) != null && (!buttonList.isEmpty())) {
            ExtensionsKt.LJIIIZ(this, tagsScrollBoxComponent.getBackground());
            if (tagsScrollBoxComponent.getScrollable()) {
                int space = tagsScrollBoxComponent.getSpace();
                int alignStrategy = tagsScrollBoxComponent.getAlignStrategy();
                HorizontalScrollView horizontalScrollView = new HorizontalScrollView(getContext());
                horizontalScrollView.setHorizontalFadingEdgeEnabled(false);
                horizontalScrollView.setHorizontalScrollBarEnabled(false);
                horizontalScrollView.addView(LIZJ(space, alignStrategy, buttonList));
                addView(horizontalScrollView);
            } else {
                LinearLayout linearLayoutLIZJ = LIZJ(tagsScrollBoxComponent.getSpace(), tagsScrollBoxComponent.getAlignStrategy(), buttonList);
                linearLayoutLIZJ.setClipChildren(false);
                addView(linearLayoutLIZJ);
            }
            ActionHubAccessor.DefaultImpls.LIZ(this, this, tagsScrollBoxComponent.getAction());
            return;
        }
        setVisibility(8);
    }
}

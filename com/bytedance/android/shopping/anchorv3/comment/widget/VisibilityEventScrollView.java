package com.bytedance.android.shopping.anchorv3.comment.widget;

import X.C0XNL;
import X.C15Q7;
import X.C15UM;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.comment.CommentViewModel;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class VisibilityEventScrollView extends HorizontalScrollView {
    public CommentViewModel a;
    public C15Q7 b;

    @Override // android.widget.HorizontalScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com4.w.VisibilityEventScrollView", "com_bytedance_android_shopping_anchorv3_comment_widget_VisibilityEventScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VisibilityEventScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        List<View> children;
        TextView textView;
        CommentViewModel commentViewModel;
        Set<String> set;
        String tagName;
        List<StatTagItem> list;
        StatTagItem statTagItem;
        List<StatTagItem> list2;
        StatTagItem statTagItem2;
        Set<String> set2;
        super.onScrollChanged(i, i2, i3, i4);
        View view = (View) CollectionsKt___CollectionsKt.firstOrNull((List) ViewKt.getChildren(this));
        if (view != null && (children = ViewKt.getChildren(view)) != null) {
            int i5 = 0;
            for (Object obj : children) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                View view2 = (View) obj;
                Long lValueOf = null;
                if ((view2 instanceof TextView) && (textView = (TextView) view2) != null && textView.getLocalVisibleRect(new Rect()) && (commentViewModel = this.a) != null && (set = commentViewModel.r) != null && !set.contains(textView.getText().toString())) {
                    CommentViewModel commentViewModel2 = this.a;
                    if (commentViewModel2 != null && (set2 = commentViewModel2.r) != null) {
                        set2.add(textView.getText().toString());
                    }
                    C15UM c15um = C15UM.LIZ;
                    C15Q7 c15q7 = this.b;
                    if (c15q7 != null && (list2 = c15q7.LIZLLL) != null && (statTagItem2 = (StatTagItem) CollectionsKt___CollectionsKt.getOrNull(list2, i5)) != null) {
                        tagName = statTagItem2.getTagName();
                    } else {
                        tagName = null;
                    }
                    C15Q7 c15q72 = this.b;
                    if (c15q72 != null && (list = c15q72.LIZLLL) != null && (statTagItem = (StatTagItem) CollectionsKt___CollectionsKt.getOrNull(list, i5)) != null) {
                        lValueOf = Long.valueOf(statTagItem.getCount());
                    }
                    Integer numValueOf = Integer.valueOf(i6);
                    Context context = getContext();
                    c15um.getClass();
                    C15UM.LJ("show_comment_tab", tagName, lValueOf, numValueOf, context, null);
                }
                i5 = i6;
            }
        }
    }
}

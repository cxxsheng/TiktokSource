package com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.report;

import X.C1729010uzA;
import X.C1729040uzD;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.im.fps.ActionType;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS19S0202000_34;
import kotlin.jvm.internal.ALambdaS38S2000000_8;
import kotlin.jvm.internal.ALambdaS8S2201000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ChatLinearLayoutTrackManager extends ChatLinearLayoutManager {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatLinearLayoutTrackManager(Context context, String str) {
        super(context, str);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void addView(View view, int i) {
        Object tag;
        String str;
        Object tag2;
        String str2 = null;
        if (view != null) {
            tag = view.getTag(R.id.k5t);
        } else {
            tag = null;
        }
        if (tag instanceof String) {
            str = (String) tag;
        } else {
            str = null;
        }
        if (view != null) {
            tag2 = view.getTag(R.id.k5s);
        } else {
            tag2 = null;
        }
        if (tag2 instanceof String) {
            str2 = (String) tag2;
        }
        List<Long> list = ImDropMonitor.LIZ;
        ImDropMonitor.LJFF(ActionType.ADD_VIEW_HOLDER, new ALambdaS8S2201000_34(str, str2, this, view, i, 0), new ALambdaS38S2000000_8(str, str2, 0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void removeAndRecycleViewAt(int i, RecyclerView.Recycler recycler) {
        Object tag;
        String str;
        Object tag2;
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        View childAt = getChildAt(i);
        String str2 = null;
        if (childAt != null) {
            tag = childAt.getTag(R.id.k5t);
        } else {
            tag = null;
        }
        if (tag instanceof String) {
            str = (String) tag;
        } else {
            str = null;
        }
        if (childAt != null) {
            tag2 = childAt.getTag(R.id.k5s);
        } else {
            tag2 = null;
        }
        if (tag2 instanceof String) {
            str2 = (String) tag2;
        }
        List<Long> list = ImDropMonitor.LIZ;
        ImDropMonitor.LJFF(ActionType.REMOVE_VIEW_HOLDER, new ALambdaS8S2201000_34(str, str2, this, i, recycler, 1), new ALambdaS38S2000000_8(str, str2, 3));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager, com.alibaba.android.vlayout.LayoutManagerHelper
    public final void measureChildWithMargins(final View child, final int i, final int i2) {
        final String str;
        Intrinsics.checkNotNullParameter(child, "child");
        Object tag = child.getTag(R.id.k5t);
        final String str2 = null;
        if (tag instanceof String) {
            str = (String) tag;
        } else {
            str = null;
        }
        Object tag2 = child.getTag(R.id.k5s);
        if (tag2 instanceof String) {
            str2 = (String) tag2;
        }
        List<Long> list = ImDropMonitor.LIZ;
        ImDropMonitor.LJFF(ActionType.MEASURE_VIEW_HOLDER, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.report.ChatLinearLayoutTrackManager.measureChildWithMargins.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                String str3 = str;
                String str4 = "";
                if (str3 == null) {
                    str3 = "";
                }
                String str5 = str2;
                if (str5 != null) {
                    str4 = str5;
                }
                C1729010uzA.LIZIZ(new C1729040uzD("measure_item", str3, str4), new ALambdaS19S0202000_34(this, child, i, i2, 0));
                return Unit.INSTANCE;
            }
        }, new ALambdaS38S2000000_8(str, str2, 2));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void layoutDecoratedWithMargins(final View child, final int i, final int i2, final int i3, final int i4) {
        final String str;
        Intrinsics.checkNotNullParameter(child, "child");
        Object tag = child.getTag(R.id.k5t);
        final String str2 = null;
        if (tag instanceof String) {
            str = (String) tag;
        } else {
            str = null;
        }
        Object tag2 = child.getTag(R.id.k5s);
        if (tag2 instanceof String) {
            str2 = (String) tag2;
        }
        List<Long> list = ImDropMonitor.LIZ;
        ImDropMonitor.LJFF(ActionType.LAYOUT_VIEW_HOLDER, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.report.ChatLinearLayoutTrackManager.layoutDecoratedWithMargins.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                String str3 = str;
                String str4 = "";
                if (str3 == null) {
                    str3 = "";
                }
                String str5 = str2;
                if (str5 != null) {
                    str4 = str5;
                }
                C1729040uzD c1729040uzD = new C1729040uzD("layout_item", str3, str4);
                final ChatLinearLayoutTrackManager chatLinearLayoutTrackManager = this;
                final View view = child;
                final int i5 = i;
                final int i6 = i2;
                final int i7 = i3;
                final int i8 = i4;
                C1729010uzA.LIZIZ(c1729040uzD, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.report.ChatLinearLayoutTrackManager.layoutDecoratedWithMargins.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        ChatLinearLayoutTrackManager.super.layoutDecoratedWithMargins(view, i5, i6, i7, i8);
                        return Unit.INSTANCE;
                    }
                });
                return Unit.INSTANCE;
            }
        }, new ALambdaS38S2000000_8(str, str2, 1));
    }
}

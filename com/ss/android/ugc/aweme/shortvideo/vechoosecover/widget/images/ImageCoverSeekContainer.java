package com.ss.android.ugc.aweme.shortvideo.vechoosecover.widget.images;

import X.C0XNL;
import X.C1370705Hy;
import X.InterfaceC1370605Hx;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ImageCoverSeekContainer extends FrameLayout {
    public final RecyclerView a;
    public final View b;

    private final C1370705Hy getAdapter() {
        RecyclerView.Adapter adapter = this.a.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.vechoosecover.widget.images.ImageCoverSeekContainer.ImageCoverAdapter");
        return (C1370705Hy) adapter;
    }

    public final void setOnCoverItemClickListener(InterfaceC1370605Hx clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        C1370705Hy adapter = getAdapter();
        adapter.getClass();
        adapter.c = clickListener;
    }

    public final void setCoverThumbData(List<String> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C1370705Hy adapter = getAdapter();
        adapter.getClass();
        adapter.b = new ArrayList(data);
        adapter.notifyDataSetChanged();
    }

    public final void setCurrentIndex(int i) {
        C1370705Hy adapter = getAdapter();
        int i2 = adapter.a;
        adapter.a = i;
        adapter.notifyItemChanged(i2);
        adapter.notifyItemChanged(adapter.a);
    }

    public final void setFirstFrameThumbData(List<String> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C1370705Hy adapter = getAdapter();
        adapter.getClass();
        adapter.b = new ArrayList(data);
        adapter.notifyDataSetChanged();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.vec1.w.ima23.ImageCoverSeekContainer", "com_ss_android_ugc_aweme_shortvideo_vechoosecover_widget_images_ImageCoverSeekContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(int i, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        C1370705Hy adapter = getAdapter();
        adapter.getClass();
        if (i >= 0 && i <= ((ArrayList) adapter.b).size() && !Intrinsics.areEqual(((ArrayList) adapter.b).get(i), path)) {
            ((ArrayList) adapter.b).set(i, path);
            adapter.notifyItemChanged(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageCoverSeekContainer(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        RecyclerView recyclerView = new RecyclerView(context, attributeSet);
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        recyclerView.setId(R.id.djy);
        SceneContextHookUtil.setViewInvokePoint(recyclerView, "com.ss.android.ugc.aweme.shortvideo.vechoosecover.widget.images.ImageCoverSeekContainer.<init>()");
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05RG
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int iDip2Px = (int) UIUtils.dip2Px(context, 9.0f);
                int iDip2Px2 = (int) UIUtils.dip2Px(context, 4.0f);
                outRect.set(iDip2Px2, iDip2Px, iDip2Px2, iDip2Px);
            }
        });
        recyclerView.setAdapter(new C1370705Hy());
        this.a = recyclerView;
        View view = new View(context, attributeSet);
        this.b = view;
        addView(view, new FrameLayout.LayoutParams(-1, -1));
        addView(recyclerView, new FrameLayout.LayoutParams(-1, -1));
    }
}

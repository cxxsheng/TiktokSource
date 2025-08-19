package com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs;

import X.C0TIR;
import X.C0TIS;
import X.C0XNL;
import X.C766330Tv2;
import X.InterfaceC766370Tv6;
import X.InterfaceC766390Tv8;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.ItemTouchHelper;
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

/* loaded from: classes11.dex */
public final class ImageThumbnailContainer extends FrameLayout {
    public final C766330Tv2 a;
    public final RecyclerView b;
    public final ItemTouchHelper c;

    public final ItemTouchHelper getTouchHelper() {
        return this.c;
    }

    private final C766330Tv2 getAdapter() {
        RecyclerView.Adapter adapter = this.b.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.ImageThumbnailContainer.ImageThumbnailAdapter");
        return (C766330Tv2) adapter;
    }

    public final void setCoverIndicator(int i) {
        C766330Tv2 adapter = getAdapter();
        int i2 = adapter.b;
        adapter.b = i;
        adapter.notifyItemChanged(i);
        adapter.notifyItemChanged(i2);
    }

    public final void setOnCoverChooseListener(View.OnClickListener coverChooseListener) {
        Intrinsics.checkNotNullParameter(coverChooseListener, "coverChooseListener");
        C766330Tv2 adapter = getAdapter();
        adapter.getClass();
        adapter.e = coverChooseListener;
    }

    public final void setOnCoverUpdateListener(C0TIS coverUpdateListener) {
        Intrinsics.checkNotNullParameter(coverUpdateListener, "coverUpdateListener");
        C766330Tv2 adapter = getAdapter();
        adapter.getClass();
        adapter.d = coverUpdateListener;
    }

    public final void setOnItemClickListener(C0TIR clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        C766330Tv2 adapter = getAdapter();
        adapter.getClass();
        adapter.c = clickListener;
    }

    public final void setOnItemSwapListener(InterfaceC766390Tv8 swapListener) {
        Intrinsics.checkNotNullParameter(swapListener, "swapListener");
        getAdapter().getClass();
    }

    public final void setOnViewHolderEventListener(InterfaceC766370Tv6 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C766330Tv2 adapter = getAdapter();
        adapter.getClass();
        adapter.f = listener;
    }

    public final void setThumbnailData(List<String> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C766330Tv2 adapter = getAdapter();
        adapter.getClass();
        adapter.a = new ArrayList(data);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.ima23.thu1.ImageThumbnailContainer", "com_ss_android_ugc_aweme_shortvideo_ui_images_thumbs_ImageThumbnailContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(int i, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        C766330Tv2 adapter = getAdapter();
        adapter.getClass();
        if (i >= 0 && i <= ((ArrayList) adapter.a).size()) {
            ((ArrayList) adapter.a).set(i, path);
            adapter.notifyItemChanged(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageThumbnailContainer(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        C766330Tv2 c766330Tv2 = new C766330Tv2();
        this.a = c766330Tv2;
        RecyclerView recyclerView = new RecyclerView(context, attributeSet);
        recyclerView.setId(R.id.liq);
        SceneContextHookUtil.setViewInvokePoint(recyclerView, "com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.ImageThumbnailContainer.<init>()");
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Th
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                if (childAdapterPosition == -1) {
                    return;
                }
                int iDip2Px = (int) UIUtils.dip2Px(context, 4.0f);
                int iDip2Px2 = (int) UIUtils.dip2Px(context, 0.0f);
                int iDip2Px3 = (int) UIUtils.dip2Px(context, 16.0f);
                if (childAdapterPosition == 0) {
                    outRect.set(0, iDip2Px2, iDip2Px, iDip2Px3);
                } else {
                    outRect.set(iDip2Px, iDip2Px2, iDip2Px, iDip2Px3);
                }
            }
        });
        recyclerView.setAdapter(c766330Tv2);
        this.b = recyclerView;
        this.c = new ItemTouchHelper(new ItemTouchHelper.Callback() { // from class: X.0Tv3
            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final void onSwiped(RecyclerView.ViewHolder viewHolder, int i) {
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final int getMovementFlags(RecyclerView recyclerView2, RecyclerView.ViewHolder viewHolder) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                return ItemTouchHelper.Callback.makeMovementFlags(12, 0);
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int i) {
                C766330Tv2 c766330Tv22 = this.LIZJ.a;
                if (viewHolder == null) {
                    return;
                }
                c766330Tv22.getClass();
                c766330Tv22.g = Integer.valueOf(viewHolder.getAdapterPosition());
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final void clearView(RecyclerView recyclerView2, RecyclerView.ViewHolder viewHolder) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                int adapterPosition = viewHolder.getAdapterPosition();
                RecyclerView.Adapter adapter = recyclerView2.getAdapter();
                if (adapter != null) {
                    adapter.notifyItemChanged(adapterPosition);
                }
                C766330Tv2 c766330Tv22 = this.LIZJ.a;
                c766330Tv22.getClass();
                Integer num = c766330Tv22.g;
                if (num != null) {
                    num.intValue();
                    c766330Tv22.g = null;
                    viewHolder.getAdapterPosition();
                }
                super.clearView(recyclerView2, viewHolder);
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final boolean onMove(RecyclerView recyclerView2, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder target) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                Intrinsics.checkNotNullParameter(target, "target");
                C766330Tv2 c766330Tv22 = this.LIZJ.a;
                c766330Tv22.getClass();
                int adapterPosition = viewHolder.getAdapterPosition();
                int adapterPosition2 = target.getAdapterPosition();
                int i = c766330Tv22.b;
                if (adapterPosition == i) {
                    c766330Tv22.b = adapterPosition2;
                    C0TIS c0tis = c766330Tv22.d;
                    if (c0tis != null) {
                        c0tis.onUpdate(adapterPosition2);
                    }
                } else if (adapterPosition2 == i) {
                    c766330Tv22.b = adapterPosition;
                    C0TIS c0tis2 = c766330Tv22.d;
                    if (c0tis2 != null) {
                        c0tis2.onUpdate(adapterPosition);
                    }
                }
                ((ArrayList) c766330Tv22.a).add(adapterPosition2, ((ArrayList) c766330Tv22.a).remove(adapterPosition));
                if (adapterPosition == 0) {
                    ((C748420THh) viewHolder).a.setVisibility(8);
                    ((C748420THh) target).a.setVisibility(0);
                }
                if (adapterPosition2 == 0) {
                    ((C748420THh) viewHolder).a.setVisibility(8);
                    ((C748420THh) target).a.setVisibility(8);
                }
                c766330Tv22.notifyItemMoved(adapterPosition, adapterPosition2);
                return true;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final void onChildDraw(Canvas c, RecyclerView recyclerView2, RecyclerView.ViewHolder viewHolder, float f, float f2, int i, boolean z) {
                Intrinsics.checkNotNullParameter(c, "c");
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                float fDip2Px = UIUtils.dip2Px(context, 8.0f);
                if (z) {
                    viewHolder.itemView.setScaleX(1.2f);
                    viewHolder.itemView.setScaleY(1.2f);
                } else {
                    viewHolder.itemView.setScaleX(1.0f);
                    viewHolder.itemView.setScaleY(1.0f);
                }
                if (f2 <= fDip2Px) {
                    fDip2Px = -fDip2Px;
                    if (f2 >= fDip2Px) {
                        fDip2Px = f2;
                    }
                }
                super.onChildDraw(c, recyclerView2, viewHolder, f, fDip2Px, i, z);
            }
        });
        addView(recyclerView, new FrameLayout.LayoutParams(-1, -1, 16));
    }
}

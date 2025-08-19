package com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs;

import X.C0TI1;
import X.C0TJN;
import X.C0TJO;
import X.C0U3X;
import X.C0U3Y;
import X.C0XNL;
import X.C752010TVc;
import X.C770300U3l;
import X.InterfaceC766370Tv6;
import X.InterfaceC770260U3h;
import X.InterfaceC770280U3j;
import X.InterfaceC770290U3k;
import android.animation.Animator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.ImagesThumbnailRecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public final class ImagePublishThumbnailContainer extends FrameLayout {
    public int a;
    public boolean b;
    public final C0U3Y c;
    public FrameLayout d;
    public InterfaceC770260U3h e;
    public View f;
    public FrameLayout g;
    public final LinearLayout h;
    public final ImagesThumbnailRecyclerView i;
    public int[] j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12622m;
    public Boolean n;
    public boolean o;
    public int p;
    public InterfaceC770290U3k q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public PublishThumbImagesGuidePopupWindow f12623t;
    public InterfaceC770280U3j u;
    public Animator v;
    public boolean w;
    public final ItemTouchHelper x;
    public final C770300U3l y;

    public final boolean getAddButtonListLast() {
        return this.b;
    }

    public final boolean getCanShowThumbGuidePopupWindow() {
        return this.s;
    }

    public final int getThumbnailItemSize() {
        return this.a;
    }

    public final ItemTouchHelper getTouchHelper() {
        return this.x;
    }

    public final void LIZ() {
        TimonTransmit.android_view_View_post(this.h, new Runnable() { // from class: X.0U3a
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int thumbnailItemSize;
                Integer numValueOf;
                ViewGroup.LayoutParams layoutParams;
                int itemCount = this.a.getAdapter().getItemCount() * this.a.getThumbnailItemSize();
                int measuredWidth = (this.a.h.getMeasuredWidth() - this.a.h.getPaddingLeft()) - this.a.h.getPaddingRight();
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.skz);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
                    thumbnailItemSize = layoutParams.width;
                } else {
                    thumbnailItemSize = this.a.getThumbnailItemSize();
                }
                if (Intrinsics.areEqual(this.a.n, Boolean.TRUE) || this.a.getAddButtonListLast() || this.a.o) {
                    thumbnailItemSize = 0;
                }
                ImagesThumbnailRecyclerView imagesThumbnailRecyclerView = this.a.i;
                Intrinsics.checkNotNull(imagesThumbnailRecyclerView);
                ViewGroup.LayoutParams layoutParams2 = imagesThumbnailRecyclerView.getLayoutParams();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("refreshUI ---> width = ");
                sb.append(itemCount);
                sb.append(" screenWidth - buttonWidth = ");
                int i = measuredWidth - thumbnailItemSize;
                sb.append(i);
                sb.append(" childCount = ");
                ImagesThumbnailRecyclerView imagesThumbnailRecyclerView2 = this.a.i;
                if (imagesThumbnailRecyclerView2 != null) {
                    numValueOf = Integer.valueOf(imagesThumbnailRecyclerView2.getChildCount());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                StringBuilderCache.release(sb);
                if (itemCount >= i) {
                    layoutParams2.width = i;
                } else {
                    layoutParams2.width = -2;
                }
                ImagesThumbnailRecyclerView imagesThumbnailRecyclerView3 = this.a.i;
                if (imagesThumbnailRecyclerView3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imagesThumbnailRecyclerView3, layoutParams2);
                }
            }
        });
    }

    public final C0U3Y getAdapter() {
        ImagesThumbnailRecyclerView imagesThumbnailRecyclerView = this.i;
        Intrinsics.checkNotNull(imagesThumbnailRecyclerView);
        RecyclerView.Adapter adapter = imagesThumbnailRecyclerView.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.ImagePublishThumbnailContainer.ImageThumbnailAdapter");
        return (C0U3Y) adapter;
    }

    public final void LIZIZ() {
        boolean z;
        Boolean bool;
        if (this.b) {
            ImagesThumbnailRecyclerView imagesThumbnailRecyclerView = this.i;
            if (imagesThumbnailRecyclerView != null) {
                UIUtils uIUtils = UIUtils.INSTANCE;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                int iDp2px = uIUtils.dp2px(context, 16.0d);
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                imagesThumbnailRecyclerView.setPadding(iDp2px, 0, uIUtils.dp2px(context2, 16.0d), 0);
            }
            ImagesThumbnailRecyclerView imagesThumbnailRecyclerView2 = this.i;
            if (imagesThumbnailRecyclerView2 != null) {
                imagesThumbnailRecyclerView2.setClipToPadding(false);
            }
        }
        if (!this.b) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.skz);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().width = this.a;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().height = this.a;
        }
        C0U3Y c0u3y = this.c;
        if (this.b && ((bool = this.n) == null || !bool.booleanValue())) {
            z = true;
        } else {
            z = false;
        }
        c0u3y.h = z;
        setVisibility(0);
        ImagesThumbnailRecyclerView imagesThumbnailRecyclerView3 = this.i;
        if (imagesThumbnailRecyclerView3 != null) {
            imagesThumbnailRecyclerView3.setVisibility(0);
        }
    }

    public final void setAddButtonListLast(boolean z) {
        this.b = z;
    }

    public final void setCanRemoveAllImages(boolean z) {
        this.r = z;
    }

    public final void setCanShowThumbGuidePopupWindow(boolean z) {
        this.s = z;
    }

    public final void setDeleteView(FrameLayout frameLayout) {
        this.g = frameLayout;
    }

    public final void setDisableAddImages(Boolean bool) {
        this.n = bool;
    }

    public final void setOnDragStartListener(InterfaceC770280U3j interfaceC770280U3j) {
        this.u = interfaceC770280U3j;
    }

    public final void setSkipEdit(boolean z) {
        this.w = z;
    }

    public final void setThumbnailItemSize(int i) {
        this.a = i;
    }

    public final void setLocation(int[] location) {
        Intrinsics.checkNotNullParameter(location, "location");
        this.j = location;
    }

    public final void setMinItemCount(int i) {
        if (i <= 0) {
            return;
        }
        this.p = i;
    }

    public final void setOnImageItemDeletedListener(InterfaceC770290U3k onImageEditingItemDeletedListener) {
        Intrinsics.checkNotNullParameter(onImageEditingItemDeletedListener, "onImageEditingItemDeletedListener");
        this.q = onImageEditingItemDeletedListener;
    }

    public final void setCoverIndicator(int i) {
        C0U3Y adapter = getAdapter();
        adapter.getClass();
        adapter.notifyItemChanged(0);
    }

    public final void setOnAddImageListener(View.OnClickListener addImageListener) {
        Intrinsics.checkNotNullParameter(addImageListener, "addImageListener");
        C0U3Y adapter = getAdapter();
        adapter.getClass();
        adapter.f = addImageListener;
    }

    public final void setOnCoverChooseListener(View.OnClickListener coverChooseListener) {
        Intrinsics.checkNotNullParameter(coverChooseListener, "coverChooseListener");
        C0U3Y adapter = getAdapter();
        adapter.getClass();
        adapter.d = coverChooseListener;
    }

    public final void setOnCoverUpdateListener(C0TI1 coverUpdateListener) {
        Intrinsics.checkNotNullParameter(coverUpdateListener, "coverUpdateListener");
        C0U3Y adapter = getAdapter();
        adapter.getClass();
        adapter.getClass();
    }

    public final void setOnItemClickListener(C0TJN clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        C0U3Y adapter = getAdapter();
        adapter.getClass();
        adapter.b = clickListener;
    }

    public final void setOnItemSwapListener(C0TJO swapListener) {
        Intrinsics.checkNotNullParameter(swapListener, "swapListener");
        C0U3Y adapter = getAdapter();
        adapter.getClass();
        adapter.c = swapListener;
    }

    public final void setOnViewHolderEventListener(InterfaceC766370Tv6 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0U3Y adapter = getAdapter();
        adapter.getClass();
        adapter.e = listener;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.ima23.thu1.ImagePublishThumbnailContainer", "com_ss_android_ugc_aweme_shortvideo_ui_images_thumbs_ImagePublishThumbnailContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setThumbnailData(List<C752010TVc> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C0U3Y adapter = getAdapter();
        adapter.getClass();
        adapter.a = new ArrayList(data);
        adapter.notifyDataSetChanged();
        if (this.k) {
            if (!this.b) {
                ImagesThumbnailRecyclerView imagesThumbnailRecyclerView = this.i;
                if (imagesThumbnailRecyclerView != null) {
                    imagesThumbnailRecyclerView.setHorizontalFadingEdgeEnabled(true);
                }
                ImagesThumbnailRecyclerView imagesThumbnailRecyclerView2 = this.i;
                if (imagesThumbnailRecyclerView2 != null) {
                    imagesThumbnailRecyclerView2.setFadingEdgeLength((int) UIUtils.dip2Px(31.0f));
                }
            }
            LIZ();
        }
    }

    public final void LIZJ(int i, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        C0U3Y adapter = getAdapter();
        adapter.getClass();
        if (i >= 0 && i < ((ArrayList) adapter.a).size()) {
            ((C752010TVc) ((ArrayList) adapter.a).get(i)).LIZ = path;
            adapter.notifyItemChanged(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagePublishThumbnailContainer(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = UIUtils.INSTANCE.dp2px(context, 72.0d);
        C0U3Y c0u3y = new C0U3Y(this);
        this.c = c0u3y;
        this.j = new int[2];
        new Rect();
        this.p = 2;
        this.x = new ItemTouchHelper(new C0U3X(context, this));
        View viewInflate = FrameLayout.inflate(context, R.layout.__res_0x7f0d0337, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.lh7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.h = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ImagesThumbnailRecyclerView imagesThumbnailRecyclerView = (ImagesThumbnailRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.lit);
        this.i = imagesThumbnailRecyclerView;
        if (imagesThumbnailRecyclerView != null) {
            imagesThumbnailRecyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0U3n
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    int itemCount;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    if (childAdapterPosition == -1) {
                        return;
                    }
                    RecyclerView.Adapter adapter = parent.getAdapter();
                    if (adapter != null) {
                        itemCount = adapter.getItemCount();
                    } else {
                        itemCount = 0;
                    }
                    int iDip2Px = (int) UIUtils.dip2Px(context, 4.0f);
                    int iDip2Px2 = (int) UIUtils.dip2Px(context, 0.0f);
                    if (childAdapterPosition == 0) {
                        outRect.set(0, iDip2Px2, iDip2Px, 0);
                        return;
                    }
                    if (childAdapterPosition == itemCount - 1) {
                        if (this.getAddButtonListLast()) {
                            outRect.set(iDip2Px, iDip2Px2, 0, 0);
                            return;
                        } else {
                            outRect.set(iDip2Px, iDip2Px2, iDip2Px, 0);
                            return;
                        }
                    }
                    outRect.set(iDip2Px, iDip2Px2, iDip2Px, 0);
                }
            });
            imagesThumbnailRecyclerView.setAdapter(c0u3y);
            imagesThumbnailRecyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        }
        if (!this.b) {
            SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.skz);
            smartImageView.getLayoutParams().width = this.a;
            smartImageView.getLayoutParams().height = this.a;
            smartImageView.setBackgroundResource(R.drawable.__res_0x7f0817d4);
            smartImageView.setImageResource(R.drawable.__res_0x7f0806f1);
            smartImageView.setScaleType(ImageView.ScaleType.CENTER);
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            builderNewBuilder.cornersRadius(UIUtils.dip2Px(context, 8.0f));
            smartImageView.setCircleOptions(builderNewBuilder.build());
        }
        this.y = new C770300U3l(this);
    }
}

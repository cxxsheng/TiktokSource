package com.lynx.tasm.behavior.ui.list;

import X.C0XNL;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.event.EventTarget;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.view.ComponentView;
import com.lynx.tasm.behavior.ui.view.UIComponent;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class ListStickyManager extends RecyclerView.OnScrollListener implements View.OnAttachStateChangeListener {
    public ContainerView mListContainer;
    public int mStickyOffset;
    public UIList mUIList;
    public boolean mOldStickCategory = true;
    public int mStickyTopPosition = -1;
    public int mStickyBottomPosition = -1;
    public StickyItemInfo mStickTopInfo = new StickyItemInfo();
    public StickyItemInfo mStickBottomInfo = new StickyItemInfo();

    public static class StickyItemInfo {
        public UIComponent mComponent;
        public int mPosition = -1;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
    }

    public ViewGroup getContainer() {
        return this.mListContainer;
    }

    public UIComponent getStickyBottomComponent() {
        return this.mStickBottomInfo.mComponent;
    }

    public UIComponent getStickyTopComponent() {
        return this.mStickTopInfo.mComponent;
    }

    public void offsetStickyItemIfNeed() {
        offsetStickyTopItemIfNeed();
        offsetStickyBottomInNeed();
    }

    public void flushStickyComponent() {
        flushStickyComponent(this.mStickBottomInfo);
        flushStickyComponent(this.mStickTopInfo);
    }

    public void resetStickyView() {
        forceRestoreToHolder(this.mStickTopInfo, true, true);
        forceRestoreToHolder(this.mStickBottomInfo, false, true);
    }

    public void clear() {
        StickyItemInfo stickyItemInfo = this.mStickTopInfo;
        if (stickyItemInfo.mPosition != -1) {
            cleanOldStickyItem(stickyItemInfo);
        }
        StickyItemInfo stickyItemInfo2 = this.mStickBottomInfo;
        if (stickyItemInfo2.mPosition != -1) {
            cleanOldStickyItem(stickyItemInfo2);
        }
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v20, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.View] */
    private void offsetStickyBottomInNeed() {
        int sectionHeaderForPosition;
        if (this.mStickBottomInfo.mPosition == -1 || (sectionHeaderForPosition = this.mUIList.getAdapter().getSectionHeaderForPosition(this.mStickBottomInfo.mPosition - 1)) == -1) {
            return;
        }
        if (!this.mOldStickCategory && !this.mUIList.getAdapter().isStickyBottomItem(sectionHeaderForPosition)) {
            return;
        }
        RecyclerView recyclerView = this.mUIList.getRecyclerView();
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(sectionHeaderForPosition);
        int iMax = 0;
        if (viewHolderFindViewHolderForAdapterPosition != null) {
            iMax = Math.max(0, viewHolderFindViewHolderForAdapterPosition.itemView.getBottom() - this.mStickBottomInfo.mComponent.getView().getTop());
        }
        this.mStickBottomInfo.mComponent.getView().setTranslationY(iMax);
        if (this.mStickBottomInfo.mComponent.getView().getTop() + iMax > recyclerView.getHeight()) {
            cleanOldStickyItem(this.mStickBottomInfo);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v28, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.view.View] */
    private void offsetStickyTopItemIfNeed() {
        RecyclerView recyclerView;
        int nextStickySectionHeaderForPosition;
        if (this.mStickTopInfo.mPosition != -1 && (recyclerView = (RecyclerView) this.mUIList.getView()) != null && recyclerView.getChildCount() > 1) {
            int iMin = 0;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, 0);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, recyclerView.getChildCount() - 1);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 != null) {
                RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                RecyclerView.ViewHolder childViewHolder2 = recyclerView.getChildViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2);
                if (childViewHolder != null && childViewHolder2 != null) {
                    int adapterPosition = childViewHolder.getAdapterPosition();
                    int adapterPosition2 = childViewHolder2.getAdapterPosition();
                    if (adapterPosition >= 0 && adapterPosition2 >= 0 && (nextStickySectionHeaderForPosition = this.mUIList.getAdapter().getNextStickySectionHeaderForPosition(this.mStickTopInfo.mPosition + 1)) >= adapterPosition && nextStickySectionHeaderForPosition <= adapterPosition2) {
                        if (!this.mOldStickCategory && !this.mUIList.getAdapter().isStickyTopItem(nextStickySectionHeaderForPosition)) {
                            return;
                        }
                        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.mUIList.getRecyclerView().findViewHolderForAdapterPosition(nextStickySectionHeaderForPosition);
                        if (viewHolderFindViewHolderForAdapterPosition != null) {
                            iMin = Math.min(0, viewHolderFindViewHolderForAdapterPosition.itemView.getTop() - this.mStickTopInfo.mComponent.getView().getBottom());
                        }
                        this.mStickTopInfo.mComponent.getView().setTranslationY(iMin);
                        if (this.mStickTopInfo.mComponent.getView().getBottom() + iMin < 0) {
                            cleanOldStickyItem(this.mStickTopInfo);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void flushStickyComponentAfterScrolling() {
        if (this.mOldStickCategory) {
            return;
        }
        UIListAdapter adapter = this.mUIList.getAdapter();
        int i = this.mStickBottomInfo.mPosition;
        if (i != -1) {
            if (adapter.isStickyBottomItem(i)) {
                flushStickyComponent(this.mStickBottomInfo);
            } else {
                forceRestoreToHolder(this.mStickBottomInfo, false, false);
                updateSticky((RecyclerView) this.mUIList.getView(), 0);
            }
        }
        int i2 = this.mStickTopInfo.mPosition;
        if (i2 != -1) {
            if (adapter.isStickyTopItem(i2)) {
                RecyclerView recyclerView = (RecyclerView) this.mUIList.getView();
                int adapterPosition = UserPublishActiveness.INVALID_VALUE;
                int adapterPosition2 = Integer.MIN_VALUE;
                for (int i3 = 0; i3 < recyclerView.getChildCount(); i3++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i3);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() <= this.mStickyOffset && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom() > this.mStickyOffset) {
                        adapterPosition = recyclerView.getChildViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).getAdapterPosition();
                    }
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() < recyclerView.getHeight() - this.mStickyOffset && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom() >= recyclerView.getHeight() - this.mStickyOffset) {
                        adapterPosition2 = recyclerView.getChildViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).getAdapterPosition();
                    }
                }
                int stickySectionHeaderForPosition = adapter.getStickySectionHeaderForPosition(adapterPosition);
                adapter.getStickySectionFooterForPosition(adapterPosition2);
                StickyItemInfo stickyItemInfo = this.mStickTopInfo;
                if (stickySectionHeaderForPosition != stickyItemInfo.mPosition) {
                    forceRestoreToHolder(stickyItemInfo, true, false);
                    updateSticky((RecyclerView) this.mUIList.getView(), 0);
                    return;
                }
                return;
            }
            forceRestoreToHolder(this.mStickTopInfo, true, false);
        }
    }

    public void setStickyOffset(int i) {
        this.mStickyOffset = i;
    }

    public void setUseOldStickCategory(boolean z) {
        this.mOldStickCategory = z;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        if (this.mListContainer.indexOfChild(view) >= 0) {
            return;
        }
        this.mListContainer.addRecyclerView(view);
    }

    public static ViewGroup removeViewFromParent(View view) {
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
        }
        return (ViewGroup) parent;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View] */
    private void resetComponentViewTranslationY(StickyItemInfo stickyItemInfo) {
        UIComponent uIComponent;
        if (stickyItemInfo != null && (uIComponent = stickyItemInfo.mComponent) != null && uIComponent.getView() != 0) {
            stickyItemInfo.mComponent.getView().setTranslationY(0.0f);
        }
    }

    /* loaded from: classes14.dex */
    public class ContainerView extends FrameLayout {
        public boolean com_lynx_tasm_behavior_ui_list_ListStickyManager$ContainerView__onTouchEvent$___twin___(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return com_lynx_tasm_behavior_ui_list_ListStickyManager$ContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
        }

        public void addRecyclerView(View view) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup == null) {
                LLog.e("ListStickyManager", "addRecyclerView failed, parent is null.");
                return;
            }
            int iIndexOfChild = viewGroup.indexOfChild(view);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(viewGroup, iIndexOfChild);
            addView(view, new FrameLayout.LayoutParams(-1, -1));
            viewGroup.addView(this, iIndexOfChild);
        }

        public ContainerView(Context context) {
            super(context);
        }

        public static boolean com_lynx_tasm_behavior_ui_list_ListStickyManager$ContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ContainerView containerView, MotionEvent motionEvent) {
            Boolean boolValueOf = Boolean.valueOf(containerView.com_lynx_tasm_behavior_ui_list_ListStickyManager$ContainerView__onTouchEvent$___twin___(motionEvent));
            if (boolValueOf != null) {
                boolean zBooleanValue = boolValueOf.booleanValue();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        v2.LIZJ(zBooleanValue, motionEvent, containerView);
                    }
                } catch (Exception unused) {
                }
                return zBooleanValue;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        public void onLayout(boolean z, int i, int i2, int i3, int i4) {
            try {
                super.onLayout(z, i, i2, i3, i4);
            } catch (NullPointerException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            ListStickyManager.this.offsetStickyItemIfNeed();
        }

        @Override // android.view.ViewGroup
        public void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
            if (view instanceof ComponentView) {
                view.measure(view.getMeasuredWidth(), view.getMeasuredHeight());
            } else {
                super.measureChildWithMargins(view, i, i2, i3, i4);
            }
        }
    }

    public ListStickyManager(UIList uIList) {
        this.mUIList = uIList;
        this.mListContainer = new ContainerView(uIList.getLynxContext());
        uIList.getRecyclerView().addOnScrollListener(this);
        uIList.getRecyclerView().addOnAttachStateChangeListener(this);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [android.view.View] */
    private void cleanOldStickyItem(StickyItemInfo stickyItemInfo) {
        if (UIList.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cleanOldStickyItem position ");
            sb.append(stickyItemInfo.mPosition);
            LLog.d("UIList", StringBuilderCache.release(sb));
        }
        resetComponentViewTranslationY(stickyItemInfo);
        ListViewHolder listViewHolder = (ListViewHolder) this.mUIList.getRecyclerView().findViewHolderForAdapterPosition(stickyItemInfo.mPosition);
        removeViewFromParent(stickyItemInfo.mComponent.getView());
        if (listViewHolder != null) {
            listViewHolder.setUIComponent(stickyItemInfo.mComponent);
            stickyItemInfo.mPosition = -1;
            stickyItemInfo.mComponent = null;
        } else if (this.mUIList.getAdapter().mNewArch) {
            this.mUIList.recycleChild(stickyItemInfo.mComponent);
        } else {
            this.mUIList.removeChild((LynxUI) stickyItemInfo.mComponent);
        }
    }

    private void flushStickyComponent(StickyItemInfo stickyItemInfo) {
        if (stickyItemInfo.mPosition != -1 && this.mUIList.getAdapter() != null && stickyItemInfo.mPosition < this.mUIList.getAdapter().getItemCount()) {
            if (this.mUIList.getAdapter().mNewArch) {
                if (this.mUIList.isAsyncThreadStrategy()) {
                    UIList uIList = this.mUIList;
                    uIList.obtainChildAsync(stickyItemInfo.mPosition, uIList.getAdapter().generateOperationId());
                    return;
                } else {
                    UIList uIList2 = this.mUIList;
                    uIList2.obtainChild(stickyItemInfo.mPosition, uIList2.getAdapter().generateOperationId(), this.mUIList.getAdapter().getReuseNotificationEnabled());
                    return;
                }
            }
            UIList uIList3 = this.mUIList;
            uIList3.updateChild(stickyItemInfo.mComponent, stickyItemInfo.mPosition, uIList3.getAdapter().generateOperationId());
        }
    }

    private void updateTopAndBottomStickyPosition(RecyclerView recyclerView) {
        int stickySectionHeaderForPosition;
        int stickySectionFooterForPosition;
        int i;
        int i2;
        int adapterPosition = -1;
        int adapterPosition2 = -1;
        for (int i3 = 0; i3 < recyclerView.getChildCount(); i3++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i3);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() <= this.mStickyOffset && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom() > this.mStickyOffset) {
                adapterPosition = recyclerView.getChildViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).getAdapterPosition();
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() < recyclerView.getHeight() - this.mStickyOffset && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom() >= recyclerView.getHeight() - this.mStickyOffset) {
                adapterPosition2 = recyclerView.getChildViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).getAdapterPosition();
            }
        }
        UIListAdapter adapter = this.mUIList.getAdapter();
        if (adapter == null) {
            return;
        }
        if (this.mOldStickCategory) {
            stickySectionHeaderForPosition = adapter.getSectionHeaderForPosition(adapterPosition);
        } else {
            stickySectionHeaderForPosition = adapter.getStickySectionHeaderForPosition(adapterPosition);
        }
        if (this.mOldStickCategory) {
            stickySectionFooterForPosition = adapter.getSectionFooterForPosition(adapterPosition2);
        } else {
            stickySectionFooterForPosition = adapter.getStickySectionFooterForPosition(adapterPosition2);
        }
        if (adapter.isStickyTopItem(stickySectionHeaderForPosition)) {
            if (this.mStickyTopPosition != stickySectionHeaderForPosition) {
                this.mStickyTopPosition = stickySectionHeaderForPosition;
                if (UIList.DEBUG) {
                    LLog.i("UIList", String.format("new sticky-top position %d", Integer.valueOf(stickySectionHeaderForPosition)));
                }
            }
        } else {
            this.mStickyTopPosition = -1;
        }
        if (adapter.isStickyBottomItem(stickySectionFooterForPosition)) {
            if (this.mStickyBottomPosition != stickySectionFooterForPosition) {
                this.mStickyBottomPosition = stickySectionFooterForPosition;
                if (UIList.DEBUG) {
                    LLog.i("UIList", String.format("new sticky-bottom position %d", Integer.valueOf(stickySectionFooterForPosition)));
                }
            }
        } else {
            this.mStickyBottomPosition = -1;
        }
        StickyItemInfo stickyItemInfo = this.mStickTopInfo;
        int i4 = stickyItemInfo.mPosition;
        if (i4 != -1 && (i2 = this.mStickyTopPosition) != -1 && i4 != i2) {
            cleanOldStickyItem(stickyItemInfo);
        }
        StickyItemInfo stickyItemInfo2 = this.mStickBottomInfo;
        int i5 = stickyItemInfo2.mPosition;
        if (i5 != -1 && (i = this.mStickyBottomPosition) != -1 && i5 != i) {
            cleanOldStickyItem(stickyItemInfo2);
        }
    }

    private void restoreToHolder(StickyItemInfo stickyItemInfo, boolean z) {
        ListViewHolder listViewHolder;
        if (stickyItemInfo.mPosition == -1 || (listViewHolder = (ListViewHolder) this.mUIList.getRecyclerView().findViewHolderForAdapterPosition(stickyItemInfo.mPosition)) == null) {
            return;
        }
        restoreToHolderIfNeed(stickyItemInfo, listViewHolder, z, false);
    }

    public void updateSticky(RecyclerView recyclerView, int i) {
        if (i > 0) {
            restoreToHolder(this.mStickBottomInfo, false);
        } else if (i < 0) {
            restoreToHolder(this.mStickTopInfo, true);
        }
        updateTopAndBottomStickyPosition(recyclerView);
        moveStickyIfNeed(this.mStickTopInfo, this.mStickyTopPosition, true);
        moveStickyIfNeed(this.mStickBottomInfo, this.mStickyBottomPosition, false);
        offsetStickyItemIfNeed();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrolled(final RecyclerView recyclerView, int i, int i2) {
        if (i2 == 0) {
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: com.lynx.tasm.behavior.ui.list.ListStickyManager.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    ListStickyManager.this.updateSticky(recyclerView, 0);
                }
            });
        } else {
            updateSticky(recyclerView, i2);
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [android.view.View] */
    private void forceRestoreToHolder(StickyItemInfo stickyItemInfo, boolean z, boolean z2) {
        if (stickyItemInfo.mPosition == -1) {
            return;
        }
        ListViewHolder listViewHolder = (ListViewHolder) this.mUIList.getRecyclerView().findViewHolderForAdapterPosition(stickyItemInfo.mPosition);
        if (listViewHolder == null) {
            removeViewFromParent(stickyItemInfo.mComponent.getView());
            stickyItemInfo.mPosition = -1;
            stickyItemInfo.mComponent = null;
            return;
        }
        restoreToHolderIfNeed(stickyItemInfo, listViewHolder, z, z2);
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v15, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v21, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v24, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v28, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v7, types: [android.view.View] */
    public EventTarget hitTest(int i, int i2, boolean z) {
        if (this.mStickTopInfo.mComponent != null) {
            Rect rect = new Rect();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(this.mStickTopInfo.mComponent.getView(), rect);
            if (rect.contains(i, i2)) {
                return this.mStickTopInfo.mComponent.hitTest(i - r2.getView().getLeft(), i2 - this.mStickTopInfo.mComponent.getView().getTop(), z);
            }
        }
        if (this.mStickBottomInfo.mComponent != null) {
            Rect rect2 = new Rect();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(this.mStickBottomInfo.mComponent.getView(), rect2);
            if (rect2.contains(i, i2)) {
                return this.mStickBottomInfo.mComponent.hitTest(i - r2.getView().getLeft(), i2 - this.mStickBottomInfo.mComponent.getView().getTop(), z);
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v15, types: [android.view.View] */
    private void moveStickyIfNeed(StickyItemInfo stickyItemInfo, int i, boolean z) {
        boolean z2;
        int i2;
        int i3;
        if (i != -1 && i != stickyItemInfo.mPosition) {
            RecyclerView recyclerView = this.mUIList.getRecyclerView();
            ListViewHolder listViewHolder = (ListViewHolder) recyclerView.findViewHolderForAdapterPosition(i);
            int i4 = 0;
            if (listViewHolder == null) {
                listViewHolder = (ListViewHolder) recyclerView.getAdapter().createViewHolder(recyclerView, recyclerView.getAdapter().getItemViewType(i));
                if (this.mUIList.getAdapter().mNewArch) {
                    this.mUIList.getAdapter().bindViewHolderOnNewArch(listViewHolder, i);
                } else {
                    this.mUIList.getAdapter().bindViewHolder(listViewHolder, i);
                }
            } else if (z) {
                if (listViewHolder.mRootView.getTop() >= this.mStickyOffset) {
                    return;
                }
            } else {
                if (!z && listViewHolder.mRootView.getBottom() > this.mListContainer.getHeight() - this.mStickyOffset) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (0 == 0 && !z2) {
                    return;
                }
            }
            UIComponent uIComponent = listViewHolder.getUIComponent();
            if (uIComponent != null) {
                listViewHolder.removeUIComponent();
                if (z) {
                    i2 = 48;
                } else {
                    i2 = 80;
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, i2);
                if (z) {
                    i3 = this.mStickyOffset;
                } else {
                    i3 = 0;
                }
                layoutParams.topMargin = i3;
                if (!z) {
                    i4 = this.mStickyOffset;
                }
                layoutParams.bottomMargin = i4;
                removeViewFromParent(uIComponent.getView());
                this.mListContainer.addView((View) uIComponent.getView(), layoutParams);
                stickyItemInfo.mComponent = uIComponent;
                stickyItemInfo.mPosition = i;
                if (UIList.DEBUG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("finish moveSticky ");
                    sb.append(i);
                    LLog.i("UIList", StringBuilderCache.release(sb));
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v7, types: [android.view.View] */
    private void restoreToHolderIfNeed(StickyItemInfo stickyItemInfo, ListViewHolder listViewHolder, boolean z, boolean z2) {
        if (stickyItemInfo.mPosition == -1) {
            return;
        }
        int top = listViewHolder.mRootView.getTop();
        ?? view = stickyItemInfo.mComponent.getView();
        if (view == 0) {
            return;
        }
        if (!z ? top >= view.getTop() : top <= view.getTop()) {
            if (!z2) {
                return;
            }
        }
        if (UIList.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("restoreToHolderIfNeed stickyItem position");
            sb.append(stickyItemInfo.mPosition);
            LLog.i("UIList", StringBuilderCache.release(sb));
        }
        resetComponentViewTranslationY(stickyItemInfo);
        removeViewFromParent(stickyItemInfo.mComponent.getView());
        if (listViewHolder.getUIComponent() != null) {
            if (this.mUIList.getAdapter().mNewArch) {
                this.mUIList.recycleChild(listViewHolder.getUIComponent());
            }
            listViewHolder.removeUIComponent();
        }
        listViewHolder.setUIComponent(stickyItemInfo.mComponent);
        stickyItemInfo.mPosition = -1;
        stickyItemInfo.mComponent = null;
    }
}

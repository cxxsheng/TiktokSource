package com.bytedance.live.photoviewer.transition;

import X.AbstractC831000Wc3;
import X.C1261570ipE;
import X.C2243808jx;
import X.C818860VxZ;
import X.InterfaceC830930Wbw;
import X.InterfaceC832290We8;
import Y.ASListenerS5S0200000_20;
import android.R;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class PhotoViewerDialog extends Dialog {
    public AbstractC831000Wc3<?> adapter;
    public int animationPos;
    public boolean needEnterAnimation;
    public InterfaceC830930Wbw onPageSelectedListener;
    public RecyclerView pager;
    public FrameLayout rootContainer;

    public void com_bytedance_live_photoviewer_transition_PhotoViewerDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_live_photoviewer_transition_PhotoViewerDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_live_photoviewer_transition_PhotoViewerDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_live_photoviewer_transition_PhotoViewerDialog__onStop$___twin___() {
        super.onStop();
    }

    public final InterfaceC830930Wbw getOnPageSelectedListener() {
        return null;
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_live_photoviewer_transition_PhotoViewerDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    public void onPageSelected(int i) {
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_live_photoviewer_transition_PhotoViewerDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_live_photoviewer_transition_PhotoViewerDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final void setOnPageSelectedListener(InterfaceC830930Wbw interfaceC830930Wbw) {
    }

    public final AbstractC831000Wc3<?> getAdapter() {
        return this.adapter;
    }

    public final int getAnimationPos() {
        return this.animationPos;
    }

    public final boolean getNeedEnterAnimation() {
        return this.needEnterAnimation;
    }

    public final RecyclerView getPager() {
        return this.pager;
    }

    public final FrameLayout getRootContainer() {
        return this.rootContainer;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        AbstractC831000Wc3<?> abstractC831000Wc3;
        if (isShowing() && (abstractC831000Wc3 = this.adapter) != null) {
            abstractC831000Wc3.onDestroy();
        }
        super.dismiss();
    }

    public final void setAnimationPos(int i) {
        this.animationPos = i;
    }

    public final void setNeedEnterAnimation(boolean z) {
        this.needEnterAnimation = z;
    }

    public final void setRootContainer(FrameLayout frameLayout) {
        this.rootContainer = frameLayout;
    }

    public final void addOverFlyView(View view) {
        this.rootContainer.addView(view);
    }

    public final void removeOverFlyView(View view) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.rootContainer, view);
    }

    public final void setCacheSize(int i) {
        this.pager.setItemViewCacheSize(i);
    }

    public static void INVOKESPECIAL_com_bytedance_live_photoviewer_transition_PhotoViewerDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_live_photoviewer_transition_PhotoViewerDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(PhotoViewerDialog photoViewerDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(photoViewerDialog, false);
        }
        photoViewerDialog.com_bytedance_live_photoviewer_transition_PhotoViewerDialog__hide$___twin___();
    }

    public static void com_bytedance_live_photoviewer_transition_PhotoViewerDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(PhotoViewerDialog photoViewerDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(photoViewerDialog, true);
        }
        photoViewerDialog.com_bytedance_live_photoviewer_transition_PhotoViewerDialog__onStart$___twin___();
    }

    public static void com_bytedance_live_photoviewer_transition_PhotoViewerDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(PhotoViewerDialog photoViewerDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(photoViewerDialog, false);
        }
        photoViewerDialog.com_bytedance_live_photoviewer_transition_PhotoViewerDialog__onStop$___twin___();
    }

    public final void setAdapter(AbstractC831000Wc3<?> abstractC831000Wc3) {
        this.adapter = abstractC831000Wc3;
        this.pager.setAdapter(abstractC831000Wc3);
        AbstractC831000Wc3<?> abstractC831000Wc32 = this.adapter;
        if (abstractC831000Wc32 != null) {
            abstractC831000Wc32.c = new InterfaceC832290We8() { // from class: X.0Wbv
                @Override // X.InterfaceC832290We8
                public final void onTransitionBegin(int i) {
                }

                @Override // X.InterfaceC832290We8
                public final void onTransitionEnd(int i) {
                    if (i == 0) {
                        RecyclerView.LayoutManager layoutManager = this.LIZ.getPager().getLayoutManager();
                        if (layoutManager != null) {
                            this.LIZ.onPageSelected(((LinearLayoutManager) layoutManager).findFirstCompletelyVisibleItemPosition());
                            return;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type android.support.v7.widget.LinearLayoutManager");
                    }
                    if (i != 2) {
                        return;
                    }
                    this.LIZ.dismiss();
                }

                @Override // X.InterfaceC832290We8
                public final void onTransitionChanged(int i, float f) {
                    Drawable background = this.LIZ.getRootContainer().getBackground();
                    Intrinsics.checkExpressionValueIsNotNull(background, "rootContainer.background");
                    background.setAlpha((int) (f * 255));
                }
            };
        }
    }

    public PhotoViewerDialog(Context context) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        this.rootContainer = frameLayout;
        this.needEnterAnimation = true;
        RecyclerView recyclerView = new RecyclerView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, new ViewGroup.LayoutParams(-1, -1));
        this.pager = recyclerView;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
        RecyclerView recyclerView2 = this.pager;
        linearLayoutManager.setOrientation(0);
        recyclerView2.setLayoutManager(linearLayoutManager);
        new PagerSnapHelper().attachToRecyclerView(this.pager);
        this.rootContainer.addView(this.pager, 0);
        this.pager.addOnScrollListener(new ASListenerS5S0200000_20(this, linearLayoutManager, 1));
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(this.rootContainer);
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 2);
            FrameLayout frameLayout = this.rootContainer;
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            frameLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.black));
            if (this.needEnterAnimation) {
                Drawable background = this.rootContainer.getBackground();
                Intrinsics.checkExpressionValueIsNotNull(background, "rootContainer.background");
                background.setAlpha(0);
            } else {
                Drawable background2 = this.rootContainer.getBackground();
                Intrinsics.checkExpressionValueIsNotNull(background2, "rootContainer.background");
                background2.setAlpha(255);
            }
        }
    }

    public final void show(int i, Rect rect) {
        AbstractC831000Wc3<?> abstractC831000Wc3;
        if (!isShowing()) {
            AbstractC831000Wc3<?> abstractC831000Wc32 = this.adapter;
            if (abstractC831000Wc32 != null && i < abstractC831000Wc32.getItemCount()) {
                this.pager.scrollToPosition(i);
                if (rect != null && (abstractC831000Wc3 = this.adapter) != null && i < abstractC831000Wc3.getItemCount()) {
                    abstractC831000Wc3.a = true;
                    abstractC831000Wc3.getClass();
                    abstractC831000Wc3.b = rect;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
        }
    }

    public final void showAnimated(int i, View view, int[] iArr) {
        show(i, C2243808jx.LIZ(view, iArr));
    }

    public static /* synthetic */ void show$default(PhotoViewerDialog photoViewerDialog, int i, Rect rect, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                rect = null;
            }
            photoViewerDialog.show(i, rect);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: show");
    }
}

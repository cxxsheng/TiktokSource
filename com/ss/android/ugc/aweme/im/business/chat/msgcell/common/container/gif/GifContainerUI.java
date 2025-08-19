package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.gif;

import X.C0MZ8;
import X.C1435805cv;
import X.C1710880uVv;
import X.C2234501CQz;
import X.C579270Mh0;
import X.InterfaceC581890MlE;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMExperienceOpt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.FixWidthFrameLayout;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMFixTalkBackDetailPageSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.setting.ImCellUseOpt2Settings;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GifContainerUI extends AbsContainerUI {
    public C0MZ8 alphaAnimTouchHandle = new C0MZ8();
    public View itemView;
    public View leftFuncContainer;
    public View rightFuncContainer;
    public ConstraintLayout rootContainer;

    public final C0MZ8 getAlphaAnimTouchHandle() {
        return this.alphaAnimTouchHandle;
    }

    @Override // X.InterfaceC1710680uVb
    public int getContainerId() {
        ImCellUseOpt2Settings.LIZ();
        return R.id.c_b_res_0x7f0a1945;
    }

    public View getContainerView() {
        ConstraintLayout constraintLayout = this.rootContainer;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
            return null;
        }
        return constraintLayout;
    }

    public final void setAlphaAnimTouchHandle(C0MZ8 c0mz8) {
        Intrinsics.checkNotNullParameter(c0mz8, "<set-?>");
        this.alphaAnimTouchHandle = c0mz8;
    }

    private final void updateContentDescription(EmojiContent emojiContent) {
        View view = null;
        if (IMFixTalkBackDetailPageSetting.LIZ()) {
            if (Intrinsics.areEqual("", emojiContent.getDisplayName())) {
                ConstraintLayout constraintLayout = this.rootContainer;
                if (constraintLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
                    constraintLayout = null;
                }
                View view2 = this.itemView;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemView");
                } else {
                    view = view2;
                }
                C1435805cv.LIZIZ(constraintLayout, view.getContext().getString(R.string.__res_0x7f113d92));
                return;
            }
            ConstraintLayout constraintLayout2 = this.rootContainer;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
                constraintLayout2 = null;
            }
            View view3 = this.itemView;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemView");
            } else {
                view = view3;
            }
            C1435805cv.LIZIZ(constraintLayout2, view.getContext().getString(R.string.__res_0x7f113d93, emojiContent.getDisplayName()));
            return;
        }
        if (Intrinsics.areEqual("", emojiContent.getDisplayName())) {
            View view4 = this.itemView;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemView");
                view4 = null;
            }
            View view5 = this.itemView;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemView");
            } else {
                view = view5;
            }
            C1435805cv.LIZIZ(view4, view.getContext().getString(R.string.__res_0x7f113d92));
            return;
        }
        View view6 = this.itemView;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemView");
            view6 = null;
        }
        View view7 = this.itemView;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemView");
        } else {
            view = view7;
        }
        C1435805cv.LIZIZ(view6, view.getContext().getString(R.string.__res_0x7f113d93, emojiContent.getDisplayName()));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public void onViewCreated(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.rightFuncContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.r5__res_0x7f0a77b1);
        this.leftFuncContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.lnf);
        this.itemView = parent;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public void onBeforeBind(InterfaceC581890MlE state, int i) {
        ViewParent parent;
        FixWidthFrameLayout fixWidthFrameLayout;
        Intrinsics.checkNotNullParameter(state, "state");
        if (!C579270Mh0.LIZ()) {
            return;
        }
        View mContainerView = getMContainerView();
        ViewParent parent2 = null;
        if (mContainerView != null) {
            parent2 = mContainerView.getParent();
        }
        if ((parent2 instanceof FixWidthFrameLayout) && (fixWidthFrameLayout = (FixWidthFrameLayout) parent2) != null) {
            fixWidthFrameLayout.setNoWidthLimit(true);
        }
        View mContainerView2 = getMContainerView();
        if (mContainerView2 != null && (parent = mContainerView2.getParent()) != null) {
            parent.requestLayout();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public View onCreateView(Context context, ViewGroup parent) throws Throwable {
        ConstraintLayout constraintLayout;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (C1710880uVv.LIZ()) {
            View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d1977, parent, false, -1);
            Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            constraintLayout = (ConstraintLayout) viewLIZIZ;
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1977, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            constraintLayout = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        this.rootContainer = constraintLayout;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
            return null;
        }
        return constraintLayout;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public void onBindState(InterfaceC581890MlE state, int i) {
        EmojiContent emojiContent;
        Intrinsics.checkNotNullParameter(state, "state");
        BaseContent baseContentContent = state.content();
        if (baseContentContent instanceof EmojiContent) {
            emojiContent = (EmojiContent) baseContentContent;
        } else {
            emojiContent = null;
        }
        if (emojiContent != null) {
            if (emojiContent.getType() == 505) {
                if (IMFixTalkBackDetailPageSetting.LIZ()) {
                    ConstraintLayout constraintLayout = this.rootContainer;
                    if (constraintLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
                        constraintLayout = null;
                    }
                    View view = this.itemView;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("itemView");
                        view = null;
                    }
                    C1435805cv.LIZIZ(constraintLayout, view.getContext().getString(R.string.__res_0x7f113d94));
                } else {
                    View view2 = this.itemView;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("itemView");
                        view2 = null;
                    }
                    View view3 = this.itemView;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("itemView");
                        view3 = null;
                    }
                    C1435805cv.LIZIZ(view2, view3.getContext().getString(R.string.__res_0x7f113d94));
                }
            } else if (state.LIZLLL().getMsgType() == 5 && emojiContent.getType() == 506) {
                if (IMFixTalkBackDetailPageSetting.LIZ()) {
                    ConstraintLayout constraintLayout2 = this.rootContainer;
                    if (constraintLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
                        constraintLayout2 = null;
                    }
                    View view4 = this.itemView;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("itemView");
                        view4 = null;
                    }
                    C1435805cv.LIZIZ(constraintLayout2, view4.getContext().getString(R.string.__res_0x7f113d94));
                } else {
                    View view5 = this.itemView;
                    if (view5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("itemView");
                        view5 = null;
                    }
                    View view6 = this.itemView;
                    if (view6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("itemView");
                        view6 = null;
                    }
                    C1435805cv.LIZIZ(view5, view6.getContext().getString(R.string.__res_0x7f113d94));
                }
            } else {
                updateContentDescription(emojiContent);
            }
        }
        if (IMFixTalkBackDetailPageSetting.LIZ()) {
            View view7 = this.itemView;
            if (view7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemView");
                view7 = null;
            }
            ViewCompat.setImportantForAccessibility(view7, 2);
        }
        if (!state.isWallpaperFinalSet()) {
            if (IMExperienceOpt.LIZ(2)) {
                getHolderContext().LIZIZ(null);
                return;
            } else {
                getHolderContext().LIZIZ(this.alphaAnimTouchHandle);
                return;
            }
        }
        getHolderContext().LIZIZ(null);
    }
}

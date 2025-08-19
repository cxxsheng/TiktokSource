package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.sharevideo;

import X.C0MZ8;
import X.C1710880uVv;
import X.C1732790v5G;
import X.C2234501CQz;
import X.C579270Mh0;
import X.InterfaceC581890MlE;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMAwemeShareCardWithAuthorInfo;
import com.ss.android.ugc.aweme.im.abtest.IMExperienceOpt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.FixWidthFrameLayout;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.setting.ImCellUseOpt2Settings;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareAwemeContainerUI extends AbsContainerUI {
    public C0MZ8 alphaAnimTouchHandle = new C0MZ8();
    public View rootContainer;

    @Override // X.InterfaceC1710680uVb
    public int getContainerId() {
        ImCellUseOpt2Settings.LIZ();
        return R.id.c_b_res_0x7f0a1945;
    }

    public View getContainerView() {
        View view = this.rootContainer;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
            return null;
        }
        return view;
    }

    private final void resetContentView(InterfaceC581890MlE interfaceC581890MlE) {
        View view = null;
        if (interfaceC581890MlE.LJII(interfaceC581890MlE.isWallpaperFinalSet())) {
            getHolderContext().LIZIZ(null);
            View view2 = this.rootContainer;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
            } else {
                view = view2;
            }
            view.setBackgroundResource(R.drawable.im_bg_msg_card_wallpaper_mask);
            return;
        }
        if (IMExperienceOpt.LIZ(2)) {
            getHolderContext().LIZIZ(null);
        } else {
            getHolderContext().LIZIZ(this.alphaAnimTouchHandle);
        }
        View view3 = this.rootContainer;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
        } else {
            view = view3;
        }
        view.setBackgroundResource(0);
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
    public void onBindState(InterfaceC581890MlE state, int i) {
        Intrinsics.checkNotNullParameter(state, "state");
        BaseContent baseContentContent = state.content();
        View view = null;
        if ((baseContentContent instanceof ShareAwemeContent) && baseContentContent != null && this.rootContainer != null) {
            C1732790v5G c1732790v5G = C1732790v5G.LIZ;
            Message messageLIZLLL = state.LIZLLL();
            c1732790v5G.getClass();
            String strLJ = C1732790v5G.LJ(messageLIZLLL);
            if (TextUtils.isEmpty(strLJ)) {
                View view2 = this.rootContainer;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
                } else {
                    view = view2;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rl5);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setContentDescription("视频");
                }
            } else {
                View view3 = this.rootContainer;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
                } else {
                    view = view3;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rl5);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strLJ);
                    sb.append("视频");
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setContentDescription(StringBuilderCache.release(sb));
                }
            }
        }
        resetContentView(state);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public View onCreateView(Context context, ViewGroup parent) throws Throwable {
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        boolean zLIZ = C1710880uVv.LIZ();
        int i2 = R.layout.__res_0x7f0d1985;
        if (zLIZ) {
            if (!IMAwemeShareCardWithAuthorInfo.LIZ()) {
                i2 = R.layout.__res_0x7f0d1983;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = C2234501CQz.LIZIZ(context, i2, parent, false, -1);
        } else if (!C579270Mh0.LIZ()) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            if (!IMAwemeShareCardWithAuthorInfo.LIZ()) {
                i2 = R.layout.__res_0x7f0d1983;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i2, parent, false);
        } else {
            LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(context);
            if (IMAwemeShareCardWithAuthorInfo.LIZ()) {
                i = R.layout.__res_0x7f0d1986;
            } else {
                i = R.layout.__res_0x7f0d1984;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom2, i, parent, false);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.rootContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
            return null;
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

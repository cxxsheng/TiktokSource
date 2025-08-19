package com.ss.android.ugc.aweme.im.format.chatroom.single.aitopic;

import X.C2234501CQz;
import X.InterfaceC581890MlE;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI;
import com.ss.android.ugc.aweme.im.format.model.TopicCardStyle;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FormatTopicContainerUI extends AbsContainerUI {
    public LinearLayout rootContainer;

    @Override // X.InterfaceC1710680uVb
    public int getContainerId() {
        return R.id.qd7;
    }

    public View getContainerView() {
        LinearLayout linearLayout = this.rootContainer;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
            return null;
        }
        return linearLayout;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public void onBindState(InterfaceC581890MlE state, int i) {
        FormatTopicContent formatTopicContent;
        Intrinsics.checkNotNullParameter(state, "state");
        BaseContent baseContentContent = state.content();
        if ((baseContentContent instanceof FormatTopicContent) && (formatTopicContent = (FormatTopicContent) baseContentContent) != null && formatTopicContent.getTopicCardStyle() == TopicCardStyle.VISUAL) {
            View mContainerView = getMContainerView();
            if (mContainerView != null) {
                IMViewExtKt.LIZJ(mContainerView, DuxUnitExtensionKt.dp2px(23));
            }
            View mContainerView2 = getMContainerView();
            if (mContainerView2 != null) {
                IMViewExtKt.LJIIIIZZ(mContainerView2, DuxUnitExtensionKt.dp2px(23));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public View onCreateView(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d125b, parent, false, -1);
        Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) viewLIZIZ;
        this.rootContainer = linearLayout;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
            return null;
        }
        return linearLayout;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public void onViewCreated(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(context, parent);
        IMViewExtKt.LIZJ(getMContainerView(), com.im.infra.utils.DuxUnitExtensionKt.dp2px(12));
        IMViewExtKt.LJIIIIZZ(getMContainerView(), com.im.infra.utils.DuxUnitExtensionKt.dp2px(12));
    }
}

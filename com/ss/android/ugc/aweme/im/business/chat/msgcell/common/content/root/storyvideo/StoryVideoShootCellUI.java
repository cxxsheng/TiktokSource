package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo;

import X.C05I4;
import X.C0MZV;
import X.C1707880uR5;
import X.C2234501CQz;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class StoryVideoShootCellUI extends AbsCellUI<StoryVideoShootState> {
    public C0MZV effectLayoutView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.x75;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d17c8, itemView, false, -1);
        this.effectLayoutView = new C0MZV(viewLIZIZ);
        Intrinsics.checkNotNull(viewLIZIZ);
        return viewLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((StoryVideoShootState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(StoryVideoShootState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        C0MZV c0mzv = null;
        if (state.getMsg() == null) {
            C0MZV c0mzv2 = this.effectLayoutView;
            if (c0mzv2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("effectLayoutView");
            } else {
                c0mzv = c0mzv2;
            }
            View view = c0mzv.LIZ;
            if (view != null) {
                C1707880uR5.LIZLLL(view);
            }
        } else {
            C0MZV c0mzv3 = this.effectLayoutView;
            if (c0mzv3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("effectLayoutView");
                c0mzv3 = null;
            }
            c0mzv3.LIZ(state.getMsg(), state.getContent());
            C0MZV c0mzv4 = this.effectLayoutView;
            if (c0mzv4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("effectLayoutView");
            } else {
                c0mzv = c0mzv4;
            }
            View view2 = c0mzv.LIZ;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS16S0200000_2(view2, state, 632));
            }
        }
        if (ABIMExperienceOptPart1.LJFF()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.x75);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(ABIMExperienceOptPart1.LJIIIZ());
            gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, ABIMExperienceOptPart1.LJIIL(), ABIMExperienceOptPart1.LJIIL(), ABIMExperienceOptPart1.LJIIL(), ABIMExperienceOptPart1.LJIIL()});
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(gradientDrawable);
        }
    }
}

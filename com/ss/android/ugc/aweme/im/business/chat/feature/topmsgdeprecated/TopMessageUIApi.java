package com.ss.android.ugc.aweme.im.business.chat.feature.topmsgdeprecated;

import X.C1753150vc6;
import android.animation.Animator;
import com.ss.android.ugc.aweme.im.widget.ShadowLinearLayout;
import com.ss.android.ugc.aweme.rips.ExposeApi;
import kotlin.Deprecated;

@Deprecated(message = "辐条闭环基建实验(新容器+新链路)，已迁移至新架构，全量后删除")
/* loaded from: classes29.dex */
public interface TopMessageUIApi extends ExposeApi {
    Animator getRemoveTvFoldAnim(boolean z);

    /* synthetic */ ShadowLinearLayout getShadowLayout();

    /* synthetic */ void onFoldStatusChanged(C1753150vc6 c1753150vc6);

    /* synthetic */ boolean tryResetRemoveTv(int i);
}

package com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.mask;

import android.animation.Animator;
import com.ss.android.ugc.aweme.rips.ExposeApi;

/* loaded from: classes29.dex */
public interface TopMessageInputMaskApi extends ExposeApi {
    Animator getMaskAlphaAnimator(boolean z);

    void resetMaskLayoutParams();

    void showAsTransparent();
}

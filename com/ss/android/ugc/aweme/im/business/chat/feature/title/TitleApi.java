package com.ss.android.ugc.aweme.im.business.chat.feature.title;

import android.animation.Animator;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.rips.ExposeApi;

/* loaded from: classes29.dex */
public interface TitleApi extends ExposeApi {
    void closeHalfChatRoom();

    LiveData<Boolean> getHalfModeChange();

    Animator getTitleBgAnimator(boolean z);

    void onHalfChatExpandFinish();

    void resetTitleBg();
}

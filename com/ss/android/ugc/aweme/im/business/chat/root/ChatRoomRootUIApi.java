package com.ss.android.ugc.aweme.im.business.chat.root;

import X.C558270LoE;
import android.animation.Animator;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.rips.ExposeApi;

/* loaded from: classes29.dex */
public interface ChatRoomRootUIApi extends ExposeApi {
    LiveData<C558270LoE> getChatBgChange();

    Animator getTitleDividerColorAnimator(boolean z);

    void resetTitleDividerColor();

    void setBottomNavigationBarColor(int i);

    void setTopDividerVisible(int i);
}

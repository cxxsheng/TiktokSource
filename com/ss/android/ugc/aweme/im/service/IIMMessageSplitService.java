package com.ss.android.ugc.aweme.im.service;

import X.InterfaceC556730Llk;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;

/* loaded from: classes38.dex */
public interface IIMMessageSplitService extends IInternalMessageSplitService {
    void clearWhiteListCell();

    void clickMsgTabFromOutside(Activity activity);

    BaseAdapter<Object> createFriendTabTopAdapter(Context context);

    void enterMessagesPageFromFamiliar(Context context, long j);

    int getIMUnreadCount();

    boolean hasFamiliarTopData();

    boolean hasUnreadSessionData();

    boolean isFromMessageInFamiliar(Activity activity);

    boolean isInFragment5(Activity activity);

    void refreshFriendTabTopData();

    void removeDataChangedListener(InterfaceC556730Llk interfaceC556730Llk);

    void setDataChangedListener(InterfaceC556730Llk interfaceC556730Llk);

    void subscribe(FragmentActivity fragmentActivity);
}

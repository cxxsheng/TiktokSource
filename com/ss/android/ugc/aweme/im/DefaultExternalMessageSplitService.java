package com.ss.android.ugc.aweme.im;

import X.InterfaceC556730Llk;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.im.service.IIMMessageSplitService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DefaultExternalMessageSplitService implements IIMMessageSplitService {
    @Override // com.ss.android.ugc.aweme.im.service.IIMMessageSplitService
    public final void clearWhiteListCell() {
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMessageSplitService
    public final void clickMsgTabFromOutside(Activity activity) {
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMessageSplitService
    public final BaseAdapter<Object> createFriendTabTopAdapter(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMessageSplitService
    public final void enterMessagesPageFromFamiliar(Context context, long j) {
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMessageSplitService
    public final int getIMUnreadCount() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMessageSplitService
    public final boolean hasFamiliarTopData() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMessageSplitService
    public final boolean hasUnreadSessionData() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMessageSplitService
    public final boolean isFromMessageInFamiliar(Activity activity) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IInternalMessageSplitService
    public final boolean isImPageSplitToFamiliar() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMessageSplitService
    public final boolean isInFragment5(Activity activity) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMessageSplitService
    public final void refreshFriendTabTopData() {
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMessageSplitService
    public final void removeDataChangedListener(InterfaceC556730Llk listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMessageSplitService
    public final void setDataChangedListener(InterfaceC556730Llk listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMessageSplitService
    public final void subscribe(FragmentActivity fragmentActivity) {
    }
}

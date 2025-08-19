package com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model;

import com.ss.android.ugc.aweme.im.sdk.media.choose.model.ImConversationParam;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MediaChooseResult implements Serializable {
    public ImConversationParam imConversationParam;
    public final boolean isExchangeImage;
    public final boolean isOnceView;
    public int resultCode;
    public int scene;
    public final ArrayList<MediaModel> selectedList;
    public long sendClickTime;
    public final boolean sendRaw;
    public final ArrayList<MediaModel> unSelectedList;

    public final ImConversationParam getImConversationParam() {
        return this.imConversationParam;
    }

    public final int getResultCode() {
        return this.resultCode;
    }

    public final int getScene() {
        return this.scene;
    }

    public final ArrayList<MediaModel> getSelectedList() {
        return this.selectedList;
    }

    public final long getSendClickTime() {
        return this.sendClickTime;
    }

    public final boolean getSendRaw() {
        return this.sendRaw;
    }

    public final ArrayList<MediaModel> getUnSelectedList() {
        return this.unSelectedList;
    }

    public final boolean isExchangeImage() {
        return this.isExchangeImage;
    }

    public final boolean isOnceView() {
        return this.isOnceView;
    }

    public final boolean isConfirm() {
        if (this.resultCode == 2012) {
            return true;
        }
        return false;
    }

    public final void setImConversationParam(ImConversationParam imConversationParam) {
        this.imConversationParam = imConversationParam;
    }

    public final void setResultCode(int i) {
        this.resultCode = i;
    }

    public final void setScene(int i) {
        this.scene = i;
    }

    public final void setSendClickTime(long j) {
        this.sendClickTime = j;
    }

    public MediaChooseResult(boolean z, boolean z2, ArrayList<MediaModel> selectedList, boolean z3, ArrayList<MediaModel> unSelectedList) {
        Intrinsics.checkNotNullParameter(selectedList, "selectedList");
        Intrinsics.checkNotNullParameter(unSelectedList, "unSelectedList");
        this.sendRaw = z;
        this.isOnceView = z2;
        this.selectedList = selectedList;
        this.isExchangeImage = z3;
        this.unSelectedList = unSelectedList;
        this.resultCode = -1;
        this.scene = -1;
    }
}

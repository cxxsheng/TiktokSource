package com.im.platform.aweme.feed.sharedalbum;

import X.InterfaceC1705040uMV;
import X.InterfaceC1732030v42;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;

/* loaded from: classes44.dex */
public final class SharedAlbumFeedParam extends DetailFeedParam implements InterfaceC1732030v42 {
    public InterfaceC1705040uMV sessionInfo;

    @Override // X.InterfaceC1732030v42
    public InterfaceC1705040uMV getSessionInfo() {
        return this.sessionInfo;
    }

    public void setSessionInfo(InterfaceC1705040uMV interfaceC1705040uMV) {
        this.sessionInfo = interfaceC1705040uMV;
    }
}

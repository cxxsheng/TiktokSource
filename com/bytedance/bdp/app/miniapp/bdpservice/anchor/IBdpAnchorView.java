package com.bytedance.bdp.app.miniapp.bdpservice.anchor;

/* loaded from: classes4.dex */
public interface IBdpAnchorView {
    boolean beforeCloseCheck(Runnable runnable);

    void dismissBeforeExit(int i);

    void update();
}

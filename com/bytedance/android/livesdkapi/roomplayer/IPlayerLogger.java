package com.bytedance.android.livesdkapi.roomplayer;

import X.C0ZRS;
import X.InterfaceC903910ZRi;
import X.InterfaceC905600ZXv;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes16.dex */
public interface IPlayerLogger extends InterfaceC905600ZXv {
    InterfaceC903910ZRi appLog();

    void feedbackException(String str, String str2, Map<String, String> map);

    C0ZRS logAssembler();

    @Override // X.InterfaceC905600ZXv
    /* synthetic */ void logAudio(String str);

    @Override // X.InterfaceC905600ZXv
    /* synthetic */ void logCallStack(String str);

    @Override // X.InterfaceC905600ZXv
    /* synthetic */ void logExtraRender(String str);

    @Override // X.InterfaceC905600ZXv
    /* synthetic */ void logLifeCycle(String str, HashMap<String, Object> map, boolean z);

    @Override // X.InterfaceC905600ZXv
    /* synthetic */ void logLivePlayer(String str);

    @Override // X.InterfaceC905600ZXv
    /* synthetic */ void logPlayerClient(String str, HashMap<String, Object> map, boolean z, String str2);

    @Override // X.InterfaceC905600ZXv
    /* synthetic */ void logPlayerClientEventHub(String str, HashMap<String, Object> map);

    @Override // X.InterfaceC905600ZXv
    /* synthetic */ void logPlayerException(String str, HashMap<String, Object> map);

    @Override // X.InterfaceC905600ZXv
    /* synthetic */ void logPlayerMonitor(String str, HashMap<String, Object> map);

    @Override // X.InterfaceC905600ZXv
    /* synthetic */ void logPlayerMute(String str, HashMap<String, Object> map);

    @Override // X.InterfaceC905600ZXv
    /* synthetic */ void logPlayerView(String str, HashMap<String, Object> map, boolean z);

    @Override // X.InterfaceC905600ZXv
    /* synthetic */ void logPlayerWidget(String str, HashMap<String, Object> map);
}

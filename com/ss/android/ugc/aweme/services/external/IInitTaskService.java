package com.ss.android.ugc.aweme.services.external;

import X.InterfaceC2221041Bpb;
import com.ss.android.ugc.aweme.lego.LegoTask;
import java.util.List;
import kotlin.Deprecated;

/* loaded from: classes5.dex */
public interface IInitTaskService {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @Deprecated(message = "")
        public static /* synthetic */ void getCLEAN_STORAGE$annotations() {
        }
    }

    void avCameraInitManagerInit(int i, boolean z, boolean z2);

    void avCameraInitManagerInit(boolean z, boolean z2, int i, boolean z3, boolean z4);

    List<InterfaceC2221041Bpb> getAVStorageList();

    void init(int i, Object obj);

    LegoTask initTask(int i);

    Runnable initTask(int i, Object obj);

    LegoTask mainCleanEffectsTask();
}

package com.ss.android.ugc.aweme.port;

import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.CommonData;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public interface BridgeCallback {
    void LIZ(CameraComposer cameraComposer, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, PublishComposer publishComposer, AlbumComposer albumComposer, BizData bizData, CommonData commonData);

    Map<String, String> appendMobExtra();

    void finishCall();

    EditBridgeCallback getEditCallback();

    public static final class DefaultImpls {
        public static void finishCall(BridgeCallback bridgeCallback) {
        }

        public static Map<String, String> appendMobExtra(BridgeCallback bridgeCallback) {
            return MapsKt__MapsKt.emptyMap();
        }
    }
}

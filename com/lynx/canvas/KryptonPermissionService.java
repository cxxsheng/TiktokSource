package com.lynx.canvas;

import java.util.List;

/* loaded from: classes30.dex */
public abstract class KryptonPermissionService extends KryptonService {

    public enum PermissionType {
        CAMERA,
        RECORD_AUDIO
    }

    public interface Responder {
        void onResponse(boolean z);
    }

    public abstract boolean requestGranted(List<PermissionType> list);

    public abstract void requestPermission(List<PermissionType> list, Responder responder);
}

package com.ss.android.cert.manager.permission;

import android.content.Context;
import java.io.Serializable;

/* loaded from: classes30.dex */
public class PermissionEntity implements Serializable {
    public static final long serialVersionUID = -4489576172138345207L;
    public final String description;
    public final String group;
    public final boolean necessary;
    public final String permission;
    public final String usage;

    public interface Group {
    }

    public static PermissionEntity getCameraEntity(Context context, String str) {
        return new PermissionEntity("android.permission.CAMERA", "android.permission-group.CAMERA", str, null, true);
    }

    public static PermissionEntity getRecordAudioEntity(Context context, String str) {
        return new PermissionEntity("android.permission.RECORD_AUDIO", "android.permission-group.MICROPHONE", str, null, true);
    }

    public PermissionEntity(String str, String str2, String str3, String str4, boolean z) {
        this.group = str2;
        this.permission = str;
        this.description = str3;
        this.usage = str4;
        this.necessary = z;
    }
}

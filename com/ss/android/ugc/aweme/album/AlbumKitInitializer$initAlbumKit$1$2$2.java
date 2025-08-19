package com.ss.android.ugc.aweme.album;

import android.os.Build;
import com.ss.android.ugc.aweme.setting.EnableAndroidRDiskAdapter;
import com.ss.android.ugc.aweme.setting.StoragePermissionUseTimonOpt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class AlbumKitInitializer$initAlbumKit$1$2$2 extends FunctionReferenceImpl implements Function0<Boolean> {
    public AlbumKitInitializer$initAlbumKit$1$2$2(Object obj) {
        super(0, obj, AlbumKitInitializer.class, "needAdapterAndroidR", "needAdapterAndroidR()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        int i;
        boolean z;
        this.receiver.getClass();
        if (StoragePermissionUseTimonOpt.INSTANCE.isOpen()) {
            i = 29;
        } else {
            i = 30;
        }
        if (Build.VERSION.SDK_INT < i && !EnableAndroidRDiskAdapter.getValue()) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}

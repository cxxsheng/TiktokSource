package com.ss.android.ugc.aweme.plugin.xground.player.api;

import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

@Deprecated(message = "后续新增的权限统一使用CGPermissionListener")
/* loaded from: classes45.dex */
public interface CloudGamePermissionDelegate {
    void onRequestCameraPermission(int i, Function1<? super Boolean, Unit> function1);

    void onRequestReadPermission(int i, Function1<? super Boolean, Unit> function1);

    void onRequestWritePermission(int i, Function1<? super Boolean, Unit> function1);
}

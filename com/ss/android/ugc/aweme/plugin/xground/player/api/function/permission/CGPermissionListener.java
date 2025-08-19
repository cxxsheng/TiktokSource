package com.ss.android.ugc.aweme.plugin.xground.player.api.function.permission;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes12.dex */
public interface CGPermissionListener {
    void requestPermissionList(List<String> list, Function1<? super List<Integer>, Unit> function1);
}

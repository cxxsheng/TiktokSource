package com.bytedance.ies.ezpermission.core;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes5.dex */
public interface PermissionOnPermanentDeniedListener {
    void onPermanentDenied(List<String> list, Continuation<? super Boolean> continuation);
}

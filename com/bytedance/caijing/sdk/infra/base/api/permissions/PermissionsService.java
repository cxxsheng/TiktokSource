package com.bytedance.caijing.sdk.infra.base.api.permissions;

import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;

/* loaded from: classes35.dex */
public interface PermissionsService extends ICJService {
    void permissionsRequest(String str, PermissionsCallBack permissionsCallBack);
}

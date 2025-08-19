package com.bytedance.xbridge.cn.gen;

import X.AbstractC534350Kqk;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class xbridge3_Creator_ImGetCurrentUserInfo {
    public static final xbridge3_Creator_ImGetCurrentUserInfo INSTANCE = new xbridge3_Creator_ImGetCurrentUserInfo();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new AbstractC534350Kqk() { // from class: X.0Kqj
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                Object objFirstOrNull;
                List<String> urlList;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                boolean zLJIIL = platformAbility.getAccount().LJIIL();
                String nickname = platformAbility.getAccount().getCurUser().getNickname();
                String str = "";
                if (nickname == null) {
                    nickname = "";
                }
                UrlModel avatarThumb = platformAbility.getAccount().getCurUser().getAvatarThumb();
                if (avatarThumb == null || (urlList = avatarThumb.getUrlList()) == null || (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList)) == null) {
                    objFirstOrNull = "";
                }
                String uid = platformAbility.getAccount().getCurUser().getUid();
                if (uid == null) {
                    uid = "";
                }
                String secUid = platformAbility.getAccount().getCurUser().getSecUid();
                if (secUid != null) {
                    str = secUid;
                }
                List<Long> roleIds = IMUser.Companion.fromUser(platformAbility.getAccount().getCurUser()).getRoleIds();
                if (roleIds == null) {
                    roleIds = CollectionsKt__CollectionsKt.emptyList();
                }
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC534360Kql.class);
                ((InterfaceC534360Kql) xBaseModelCreateXModel).setUserInfo(MapsKt__MapsKt.mapOf(TuplesKt.to("is_assist_register", Boolean.valueOf(zLJIIL)), TuplesKt.to("nick_name", nickname), TuplesKt.to("avatar_url", objFirstOrNull), TuplesKt.to("user_id", uid), TuplesKt.to("sec_user_id", str), TuplesKt.to("role_ids", roleIds)));
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}

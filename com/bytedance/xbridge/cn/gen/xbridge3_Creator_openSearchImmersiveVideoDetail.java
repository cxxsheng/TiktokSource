package com.bytedance.xbridge.cn.gen;

import X.C0KBX;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.discover.model.immersive.SearchImmersiveConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.helper.immersive.SearchImmersiveHelper;
import com.ss.android.ugc.aweme.helper.immersive.delegate.SearchAdImmersiveDelegate;
import com.ss.android.ugc.aweme.search.components.media.normal.SearchSimpleVideoView;
import com.ss.android.ugc.aweme.search.detail.SearchJumpDetailTools;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class xbridge3_Creator_openSearchImmersiveVideoDetail {
    public static IDLXBridgeMethod create() {
        return new C0KBX() { // from class: X.0YQC
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                FragmentActivity fragmentActivity;
                C0YYN c0yyn;
                SearchAdImmersiveDelegate searchAdImmersiveDelegate;
                SearchImmersiveConfig searchImmersiveConfig;
                Aweme aweme;
                String playShareId;
                JSONObject logExtraJSONObject;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) ownerActivity;
                } else {
                    fragmentActivity = null;
                }
                SearchImmersiveHelper searchImmersiveHelperLIZ = C0YQD.LIZ(fragmentActivity);
                if (searchImmersiveHelperLIZ != null && (c0yyn = searchImmersiveHelperLIZ.f10360m) != null && (searchAdImmersiveDelegate = (SearchAdImmersiveDelegate) c0yyn.LIZ()) != null && (searchImmersiveConfig = searchAdImmersiveDelegate.LIZ) != null && (aweme = searchImmersiveConfig.getAweme()) != null) {
                    SearchJumpDetailTools searchJumpDetailTools = SearchJumpDetailTools.LIZ;
                    SearchSimpleVideoView searchSimpleVideoView = searchAdImmersiveDelegate.LIZIZ;
                    if (searchSimpleVideoView != null) {
                        playShareId = searchSimpleVideoView.getPlayShareId();
                    } else {
                        playShareId = null;
                    }
                    C0YDE c0ydeLIZIZ = SearchJumpDetailTools.LIZIZ(searchJumpDetailTools, null, 0, searchSimpleVideoView, playShareId, CollectionsKt__CollectionsJVMKt.listOf(aweme));
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ != null) {
                        logExtraJSONObject = awemeRawAdLIZIZ.getLogExtraJSONObject();
                    } else {
                        logExtraJSONObject = null;
                    }
                    c0ydeLIZIZ.LIZIZ = logExtraJSONObject;
                    c0ydeLIZIZ.LIZ(null);
                }
            }
        };
    }
}

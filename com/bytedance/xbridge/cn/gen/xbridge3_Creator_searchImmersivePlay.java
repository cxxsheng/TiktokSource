package com.bytedance.xbridge.cn.gen;

import X.C0KDU;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.discover.mixfeed.player.live.SearchLiveView;
import com.ss.android.ugc.aweme.discover.model.immersive.SearchImmersiveConfig;
import com.ss.android.ugc.aweme.helper.immersive.SearchImmersiveHelper;
import com.ss.android.ugc.aweme.helper.immersive.delegate.SearchAdImmersiveDelegate;
import com.ss.android.ugc.aweme.search.components.media.normal.SearchSimpleVideoView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class xbridge3_Creator_searchImmersivePlay {
    public static IDLXBridgeMethod create() {
        return new C0KDU() { // from class: X.0YQB
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                FragmentActivity fragmentActivity;
                SearchAdImmersiveDelegate searchAdImmersiveDelegate;
                SearchLiveView searchLiveView;
                String str;
                SearchLiveView searchLiveView2;
                C0YYN c0yyn;
                C0KDV params = (C0KDV) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                String type = null;
                if (ownerActivity instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) ownerActivity;
                } else {
                    fragmentActivity = null;
                }
                SearchImmersiveHelper searchImmersiveHelperLIZ = C0YQD.LIZ(fragmentActivity);
                if (searchImmersiveHelperLIZ != null && (c0yyn = searchImmersiveHelperLIZ.f10360m) != null) {
                    searchAdImmersiveDelegate = (SearchAdImmersiveDelegate) c0yyn.LIZ();
                } else {
                    searchAdImmersiveDelegate = null;
                }
                if (params.isPlay()) {
                    if (searchAdImmersiveDelegate != null) {
                        SearchImmersiveConfig searchImmersiveConfig = searchAdImmersiveDelegate.LIZ;
                        if (searchImmersiveConfig != null) {
                            type = searchImmersiveConfig.getType();
                        }
                        if (Intrinsics.areEqual(type, UGCMonitor.TYPE_VIDEO)) {
                            SearchSimpleVideoView searchSimpleVideoView = searchAdImmersiveDelegate.LIZIZ;
                            if (searchSimpleVideoView != null) {
                                searchSimpleVideoView.getMCore().LJJLIIIJLJLI();
                            }
                        } else if (Intrinsics.areEqual(type, "live") && (searchLiveView2 = searchAdImmersiveDelegate.LIZJ) != null) {
                            searchLiveView2.LJJLIIIJLJLI();
                        }
                    }
                } else if (searchAdImmersiveDelegate != null) {
                    SearchImmersiveConfig searchImmersiveConfig2 = searchAdImmersiveDelegate.LIZ;
                    if (searchImmersiveConfig2 != null) {
                        type = searchImmersiveConfig2.getType();
                    }
                    if (Intrinsics.areEqual(type, UGCMonitor.TYPE_VIDEO)) {
                        SearchSimpleVideoView searchSimpleVideoView2 = searchAdImmersiveDelegate.LIZIZ;
                        if (searchSimpleVideoView2 != null) {
                            searchSimpleVideoView2.getMCore().LJIIIZ();
                        }
                    } else if (Intrinsics.areEqual(type, "live") && (searchLiveView = searchAdImmersiveDelegate.LIZJ) != null) {
                        searchLiveView.LJIIIZ();
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("XSearchImmersivePlayMethod ");
                if (params.isPlay()) {
                    str = "play";
                } else {
                    str = "pause";
                }
                sb.append(str);
                StringBuilderCache.release(sb);
            }
        };
    }
}

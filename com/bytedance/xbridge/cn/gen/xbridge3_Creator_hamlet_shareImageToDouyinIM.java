package com.bytedance.xbridge.cn.gen;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.hamlet.impl.util.HamletPool;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.u;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public class xbridge3_Creator_hamlet_shareImageToDouyinIM {
    public static IDLXBridgeMethod create() {
        return new u() { // from class: X.12TJ
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                final C0KIU params = (C0KIU) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (!TextUtils.isEmpty(params.getImagePath())) {
                    Lazy lazy = LogUtil.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("hamlet.shareImageToDouyinIM: ");
                    sb.append(params.getImagePath());
                    sb.append(',');
                    sb.append(params.getAnchorInfo());
                    LogUtil.LIZ("HamletShareImageToDouyinIMMethod", StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("hamlet.shareImageToDouyinIM: currentActivity: ");
                    sb2.append(ApplicationHolder.getCurrentActivity());
                    LogUtil.LIZ("HamletShareImageToDouyinIMMethod", StringBuilderCache.release(sb2));
                    final Activity currentActivity = ApplicationHolder.getCurrentActivity();
                    if (currentActivity != null) {
                        HamletPool.LIZJ(new Runnable() { // from class: X.12TG
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                String string;
                                Object obj;
                                Map<String, Object> anchorInfo = params.getAnchorInfo();
                                if (anchorInfo == null || (obj = anchorInfo.get("anchor_scene_name")) == null || (string = obj.toString()) == null) {
                                    string = "";
                                }
                                if (params.getAnchorInfo() != null && string.length() != 0) {
                                    Map<String, Object> anchorInfo2 = params.getAnchorInfo();
                                    Bundle bundle = new Bundle();
                                    if (anchorInfo2 != null) {
                                        for (Map.Entry<String, Object> entry : anchorInfo2.entrySet()) {
                                            FragmentBundleDataDelegateKt.put(bundle, entry.getKey(), entry.getValue());
                                        }
                                    }
                                    C12TI.LIZIZ(currentActivity, params.getImagePath(), string, true, bundle);
                                    return;
                                }
                                if (C12TL.LIZJ()) {
                                    C12TL.LJ(C1223300hpV.LIZ(), "【仅内测显示】获取锚点信息空，图片分享不带锚点", new DuxToastCenterLocation(0, 0));
                                }
                                Bundle bundle2 = new Bundle();
                                bundle2.putString("mp_share_image_path", params.getImagePath());
                                C12TI.LIZ(currentActivity, bundle2, true);
                            }
                        });
                        return;
                    }
                    return;
                }
                LogUtil.LIZ("HamletShareImageToDouyinIMMethod", "hamlet.shareImageToDouyinIM imagePath isEmpty");
            }
        };
    }
}

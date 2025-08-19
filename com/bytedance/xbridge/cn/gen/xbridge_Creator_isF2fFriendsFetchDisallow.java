package com.bytedance.xbridge.cn.gen;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge_Creator_isF2fFriendsFetchDisallow {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0fuD
            public final String a = "isF2fFriendsFetchDisallow";

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
            public final XBridgeMethod.Access getAccess() {
                return XBridgeMethod.Access.PRIVATE;
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
                FragmentActivity fragmentActivity;
                IExternalContactService contactService;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                C1149240fu3.LIZIZ(params, this.a);
                Activity topActivity = ActivityStack.getTopActivity();
                if (topActivity instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) topActivity;
                } else {
                    fragmentActivity = null;
                }
                boolean zIsAtLeast = ProcessLifecycleOwner.Companion.get().getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED);
                if (fragmentActivity != null && zIsAtLeast) {
                    List<Fragment> fragments = fragmentActivity.getSupportFragmentManager().getFragments();
                    Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
                    Fragment fragment = (Fragment) CollectionsKt___CollectionsKt.lastOrNull((List) fragments);
                    boolean z = false;
                    IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
                    if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (contactService = iIMServiceCreateIIMServicebyMonsterPlugin.getContactService()) != null && contactService.isDialogCoverInF2fPage(fragment)) {
                        z = true;
                    }
                    zIsAtLeast = !z;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("disallow", Boolean.valueOf(!zIsAtLeast));
                C1149240fu3.LIZLLL(this.a, null, linkedHashMap);
                onSuccess(callback, linkedHashMap, "");
            }
        };
    }
}

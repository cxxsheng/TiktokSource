package com.bytedance.xbridge.cn.gen;

import X.AbstractC1835020xk9;
import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.root.group.CreateGroupJsbDialog;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class xbridge3_Creator_imCreateGroupPanel {
    public static IDLXBridgeMethod create() {
        return new AbstractC1835020xk9() { // from class: X.0xk6
            public long d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                FragmentActivity fragmentActivity;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                this.d = System.currentTimeMillis();
                C1835000xk7<?, ?> c1835000xk7 = new C1835000xk7<>(params, callback);
                long j = this.d;
                if (Intrinsics.areEqual(c1835000xk7.LJIILJJIL, "imCreateGroup")) {
                    CompletionBlock.DefaultImpls.onFailure$default(c1835000xk7.LIZIZ, 2, "uidList 为空", null, 4, null);
                    C553401yz.LIZ(1, c1835000xk7.LJIILJJIL, System.currentTimeMillis() - j, String.valueOf(c1835000xk7.LIZ.toJSON()), "v", null);
                    return;
                }
                Integer num = c1835000xk7.LIZJ;
                if (num != null) {
                    CreateGroupParams.Companion.getClass();
                    if (CreateGroupParams.allTypes.contains(num)) {
                        String str = c1835000xk7.LJ;
                        if (str != null && str.length() > 20) {
                            CompletionBlock.DefaultImpls.onFailure$default(c1835000xk7.LIZIZ, 4, "群名称过长", null, 4, null);
                            C553401yz.LIZ(1, c1835000xk7.LJIILJJIL, System.currentTimeMillis() - j, String.valueOf(c1835000xk7.LIZ.toJSON()), "群名称过长", null);
                            return;
                        }
                        String str2 = c1835000xk7.LJFF;
                        if (str2 != null && str2.length() > 30) {
                            CompletionBlock.DefaultImpls.onFailure$default(c1835000xk7.LIZIZ, 5, "群简介过长", null, 4, null);
                            C553401yz.LIZ(1, c1835000xk7.LJIILJJIL, System.currentTimeMillis() - j, String.valueOf(c1835000xk7.LIZ.toJSON()), "群简介过长", null);
                            return;
                        }
                        String str3 = c1835000xk7.LJI;
                        if (str3 != null && str3.length() != 0) {
                            String str4 = c1835000xk7.LJIIIIZZ;
                            if (str4 != null && !Intrinsics.areEqual(str4, ProfileManager.VERSION)) {
                                CompletionBlock<OUTPUT> completionBlock = c1835000xk7.LIZIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("不支持的style ");
                                sb.append(c1835000xk7.LJIIIIZZ);
                                CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 8, StringBuilderCache.release(sb), null, 4, null);
                                C553401yz.LIZ(1, c1835000xk7.LJIILJJIL, System.currentTimeMillis() - j, String.valueOf(c1835000xk7.LIZ.toJSON()), "不支持的style", null);
                                return;
                            }
                            C1834980xk5 c1834980xk5 = CreateGroupJsbDialog.Companion;
                            Activity activityLJ = C1740710vI2.LJ();
                            c1834980xk5.getClass();
                            if (!(activityLJ instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) activityLJ) == null) {
                                return;
                            }
                            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("CreateGroupJsbDialog");
                            boolean z = fragmentFindFragmentByTag instanceof CreateGroupJsbDialog;
                            Fragment fragment = fragmentFindFragmentByTag;
                            if (!z || fragmentFindFragmentByTag == null) {
                                CreateGroupJsbDialog createGroupJsbDialog = new CreateGroupJsbDialog();
                                createGroupJsbDialog.setCreateParams(c1835000xk7);
                                fragment = createGroupJsbDialog;
                            }
                            if (fragment.isAdded()) {
                                return;
                            }
                            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                            fragmentTransactionBeginTransaction.add(fragment, "CreateGroupJsbDialog");
                            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                            return;
                        }
                        CompletionBlock.DefaultImpls.onFailure$default(c1835000xk7.LIZIZ, 6, "enterFrom为空", null, 4, null);
                        C553401yz.LIZ(1, c1835000xk7.LJIILJJIL, System.currentTimeMillis() - j, String.valueOf(c1835000xk7.LIZ.toJSON()), "enterFrom为空", null);
                        return;
                    }
                }
                CompletionBlock.DefaultImpls.onFailure$default(c1835000xk7.LIZIZ, 3, "groupCreateType不存在，请检查类型", null, 4, null);
                C553401yz.LIZ(1, c1835000xk7.LJIILJJIL, System.currentTimeMillis() - j, String.valueOf(c1835000xk7.LIZ.toJSON()), "groupCreateType不存在，请检查类型", null);
            }
        };
    }
}

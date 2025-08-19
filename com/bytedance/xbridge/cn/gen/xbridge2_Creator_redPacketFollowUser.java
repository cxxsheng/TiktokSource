package com.bytedance.xbridge.cn.gen;

import X.AbstractC1124340fFt;
import android.text.TextUtils;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes19.dex */
public class xbridge2_Creator_redPacketFollowUser {
    public static IDLXBridgeMethod create() {
        return new AbstractC1124340fFt() { // from class: X.0kx8
            /* JADX WARN: Type inference failed for: r1v0, types: [T, X.10bK] */
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1124370fFw params = (InterfaceC1124370fFw) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                if (TextUtils.isEmpty(params.getUid()) && TextUtils.isEmpty(params.getSecUserId())) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "", null, 4, null);
                    return;
                }
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                ?? LIZJ = C19471010zp.LIZIZ.LIZJ();
                objectRef.element = LIZJ;
                if (LIZJ != 0) {
                    LIZJ.LJIIIZ(new InterfaceC19359610hr() { // from class: X.0kyG
                        @Override // X.InterfaceC19359610hr
                        public final void onFollowFail(Exception exc) {
                            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "", null, 4, null);
                            C819590Vyk.LJFF(AppContextManager.INSTANCE.getApplicationContext(), exc, R.string.__res_0x7f11316d);
                            InterfaceC19319110bK interfaceC19319110bK = objectRef.element;
                            if (interfaceC19319110bK != null) {
                                interfaceC19319110bK.unBindView();
                            }
                            objectRef.element = null;
                            C19424010sF.LIZIZ(0, "click");
                        }

                        @Override // X.InterfaceC19359610hr
                        public final void onFollowSuccess(FollowStatus followStatus) {
                            boolean z;
                            if (followStatus.getFollowStatus() == 4) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "", null, 4, null);
                                DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), "已请求").show();
                                C19424010sF.LIZIZ(2, "click");
                            } else {
                                CompletionBlock<InterfaceC1124360fFv> completionBlock = callback;
                                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1124360fFv.class);
                                InterfaceC1124360fFv interfaceC1124360fFv = (InterfaceC1124360fFv) xBaseModelCreateXModel;
                                interfaceC1124360fFv.setCode(1);
                                interfaceC1124360fFv.setMsg("");
                                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                                DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), "关注成功").show();
                                C19424010sF.LIZIZ(1, "click");
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("is_redpacket_video", 1);
                                eventMapBuilderNewBuilder.appendParam("redpacket_for", "usual");
                                eventMapBuilderNewBuilder.appendParam("params_for_activity", "ug_activity");
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("follow", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hybrid.XFollowUserMethod", "com.ss.android.ugc.aweme.hybrid.XFollowUserMethod$handle$1", "onFollowSuccess", "(Lcom/ss/android/ugc/aweme/profile/model/FollowStatus;)V", "0");
                            }
                            InterfaceC19319110bK interfaceC19319110bK = objectRef.element;
                            if (interfaceC19319110bK != null) {
                                interfaceC19319110bK.unBindView();
                            }
                            objectRef.element = null;
                        }
                    });
                }
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                if (!NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext())) {
                    DmtToast.makeNeutralToast(appContextManager.getApplicationContext(), R.string.network_unavailable).show();
                    return;
                }
                InterfaceC19319110bK interfaceC19319110bK = (InterfaceC19319110bK) objectRef.element;
                if (interfaceC19319110bK == null) {
                    return;
                }
                C19358810hj c19358810hj = new C19358810hj();
                c19358810hj.LIZJ(params.getUid());
                c19358810hj.LIZIZ(params.getSecUserId());
                C19358710hi c19358710hi = c19358810hj.LIZ;
                c19358710hi.LIZJ = 1;
                c19358710hi.LIZLLL = 142;
                c19358710hi.LJ = 20;
                c19358710hi.LJIJ = 300038;
                c19358710hi.LJI = "homepage_familiar";
                interfaceC19319110bK.LJIIZILJ(c19358810hj.LIZ());
            }
        };
    }
}

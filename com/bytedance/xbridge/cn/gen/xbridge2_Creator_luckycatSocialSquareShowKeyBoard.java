package com.bytedance.xbridge.cn.gen;

import X.AbstractC1495580ouf;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import kotlin.jvm.internal.AFLambdaS437S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge2_Creator_luckycatSocialSquareShowKeyBoard {
    public static IDLXBridgeMethod create() {
        return new AbstractC1495580ouf() { // from class: X.0ouh
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                boolean zBooleanValue;
                InterfaceC1495590oug params = (InterfaceC1495590oug) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                String aid = params.getAwemeId();
                String replyId = params.getReplyId();
                if (replyId == null) {
                    replyId = "";
                }
                String hint = params.getHint();
                if (hint == null) {
                    hint = "善语结善缘，恶语伤人心~";
                }
                String strategy = params.getStrategy();
                if (strategy == null) {
                    strategy = "default";
                }
                Boolean clearUserInput = params.getClearUserInput();
                if (clearUserInput != null) {
                    zBooleanValue = clearUserInput.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                C1495610oui c1495610oui = new C1495610oui();
                Intrinsics.checkNotNullParameter(aid, "aid");
                c1495610oui.LIZ = aid;
                c1495610oui.LIZIZ = replyId;
                c1495610oui.LIZLLL = strategy;
                c1495610oui.LJ = "luckyCat_socialSquare";
                c1495610oui.LJFF = zBooleanValue;
                c1495610oui.LIZJ = hint;
                C1053260dPF c1053260dPF = new C1053260dPF();
                String str = c1495610oui.LIZ;
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                c1053260dPF.LIZ = str;
                String str2 = c1495610oui.LIZIZ;
                Intrinsics.checkNotNullParameter(str2, "<set-?>");
                c1053260dPF.LIZIZ = str2;
                String str3 = c1495610oui.LIZJ;
                Intrinsics.checkNotNullParameter(str3, "<set-?>");
                c1053260dPF.LIZJ = str3;
                String str4 = c1495610oui.LIZLLL;
                Intrinsics.checkNotNullParameter(str4, "<set-?>");
                c1053260dPF.LIZLLL = str4;
                String str5 = c1495610oui.LJ;
                Intrinsics.checkNotNullParameter(str5, "<set-?>");
                c1053260dPF.LJ = str5;
                c1053260dPF.LJFF = c1495610oui.LJFF;
                CommentService.LIZ.getClass();
                CommentServiceImpl.LLLL().LJLJL(c1053260dPF, AFLambdaS437S0000000_24.get$arr$(13));
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1495560oud.class);
                InterfaceC1495560oud interfaceC1495560oud = (InterfaceC1495560oud) xBaseModelCreateXModel;
                interfaceC1495560oud.setCode(0);
                interfaceC1495560oud.setMsg("success");
                callback.onSuccess((XBaseResultModel) xBaseModelCreateXModel, "success");
            }
        };
    }
}

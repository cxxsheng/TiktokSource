package com.bytedance.xbridge.cn.gen;

import X.C0KAP;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge3_Creator_search_isMusicClipEnable {
    public static IDLXBridgeMethod create() {
        return new C0KAP() { // from class: X.0KAS
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return "search.isMusicClipEnable";
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                C0KAO params = (C0KAO) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity validTopActivity = ActivityStack.getValidTopActivity();
                Intrinsics.checkNotNull(validTopActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                ChooseMusicDataModel chooseMusicDataModelLIZ = C21420018lP.LIZ((FragmentActivity) validTopActivity);
                Music music = (Music) GsonUtil.fromJson(GsonUtil.toJson(params.getMusicInfo()), Music.class);
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0KAR.class);
                C0KAR c0kar = (C0KAR) xBaseModelCreateXModel;
                c0kar.setCode(1);
                Intrinsics.checkNotNull(music);
                chooseMusicDataModelLIZ.getClass();
                Intrinsics.checkNotNullParameter(music, "music");
                InterfaceC2258911DMw interfaceC2258911DMw = chooseMusicDataModelLIZ.c;
                if (interfaceC2258911DMw == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchHost");
                    interfaceC2258911DMw = null;
                }
                MusicBuzModel.Companion.getClass();
                c0kar.setClipEnable(Boolean.valueOf(interfaceC2258911DMw.LJJLIIIJLLLLLLLZ(C2259771DQe.LIZ(music))));
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}

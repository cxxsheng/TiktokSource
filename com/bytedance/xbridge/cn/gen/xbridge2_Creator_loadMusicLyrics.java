package com.bytedance.xbridge.cn.gen;

import X.AbstractC528180Kgn;
import Y.AConsumerS99S0100000_12;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.music.fullsong.service.FullSongServiceImpl;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge2_Creator_loadMusicLyrics {
    public static IDLXBridgeMethod create() {
        return new AbstractC528180Kgn() { // from class: X.0Kgp
            public Disposable d;

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.ies.xbridge.IDLXBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                Disposable disposable = this.d;
                if (disposable != null) {
                    disposable.dispose();
                }
                this.d = null;
                super.release();
            }

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
                Disposable disposable;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                try {
                    Disposable disposable2 = this.d;
                    if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.d) != null) {
                        disposable.dispose();
                    }
                    String strOptString = params.toJSON().optString("music");
                    if (strOptString != null && strOptString.length() != 0) {
                        Object objFromJson = GsonProtectorUtils.fromJson(GsonHolder.LIZIZ().getGson(), strOptString, new TypeToken<Music>() { // from class: X.0Kgq
                        }.getType());
                        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                        this.d = FullSongServiceImpl.LIZJ().LIZIZ((Music) objFromJson).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12(callback, (CompletionBlock<InterfaceC528190Kgo>) 221), 23), new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12(callback, (CompletionBlock<InterfaceC528190Kgo>) 222), 23));
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.sea.j.xb.id.xlo2", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    String message = th.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
                }
            }
        };
    }
}

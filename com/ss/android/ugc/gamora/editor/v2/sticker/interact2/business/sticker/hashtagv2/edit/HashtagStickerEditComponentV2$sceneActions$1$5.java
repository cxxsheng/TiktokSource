package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.edit;

import X.C2274291DtI;
import androidx.lifecycle.LifecycleOwnerKt;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.network.HashtagNetworkState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes6.dex */
public /* synthetic */ class HashtagStickerEditComponentV2$sceneActions$1$5 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public HashtagStickerEditComponentV2$sceneActions$1$5(Object obj) {
        super(1, obj, HashtagStickerEditComponentV2.class, "errorRetry", "errorRetry(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String str) {
        HashtagStickerEditComponentV2 hashtagStickerEditComponentV2 = (HashtagStickerEditComponentV2) this.receiver;
        hashtagStickerEditComponentV2.getClass();
        hashtagStickerEditComponentV2.x0(HashtagNetworkState.Loading);
        if (NetworkUtils.isNetworkAvailable(C2274291DtI.LJFF(hashtagStickerEditComponentV2))) {
            if (str != null && str.length() != 0) {
                hashtagStickerEditComponentV2.u0(str);
                return;
            } else {
                hashtagStickerEditComponentV2.t0();
                return;
            }
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(hashtagStickerEditComponentV2), null, null, new HashtagStickerEditComponentV2$errorRetry$1(hashtagStickerEditComponentV2, null), 3, null);
    }
}

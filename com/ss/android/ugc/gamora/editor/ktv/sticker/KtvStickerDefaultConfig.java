package com.ss.android.ugc.gamora.editor.ktv.sticker;

import X.C0GDR;
import X.C0S1H;
import X.C715310Ruw;
import X.InterfaceC716300RwX;
import X.InterfaceC717450RyO;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS121S0101000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class KtvStickerDefaultConfig implements InterfaceC717450RyO {
    public final VideoPublishEditModel LIZ;
    public final InterfaceC716300RwX LIZIZ;
    public final C0S1H LIZJ;
    public final Lazy LIZLLL;

    @Override // X.InterfaceC717450RyO
    public final void LIZ() {
        ((C0GDR) this.LIZLLL.getValue()).LJJJIL(new IFetchEffectChannelListener() { // from class: X.0Rv2
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
            public final void onFail(ExceptionResult exceptionResult) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final /* bridge */ /* synthetic */ void onSuccess(EffectChannelResponse effectChannelResponse) {
            }
        }, "reverberation", true, true);
    }

    @Override // X.InterfaceC717450RyO
    public final void j9(int i) {
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{16, 15, 3});
        List<StickerItemModel> stickers = this.LIZ.infoStickerModel.stickers;
        Intrinsics.checkNotNullExpressionValue(stickers, "stickers");
        ArrayList arrayList = new ArrayList();
        for (Object obj : stickers) {
            if (listListOf.contains(Integer.valueOf(((StickerItemModel) obj).type))) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            StickerItemModel stickerItemModel = (StickerItemModel) it.next();
            stickerItemModel.mLyricColor = i;
            C0S1H c0s1h = this.LIZJ;
            Intrinsics.checkNotNull(c0s1h);
            C715310Ruw.LIZLLL("", c0s1h, new ALambdaS121S0101000_17(stickerItemModel, i, 27));
        }
    }

    public KtvStickerDefaultConfig(VideoPublishEditModel mModel, InterfaceC716300RwX editPreviewApi) {
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        Intrinsics.checkNotNullParameter(editPreviewApi, "editPreviewApi");
        this.LIZ = mModel;
        this.LIZIZ = editPreviewApi;
        this.LIZJ = (C0S1H) editPreviewApi.Ll().getValue();
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(829));
    }
}

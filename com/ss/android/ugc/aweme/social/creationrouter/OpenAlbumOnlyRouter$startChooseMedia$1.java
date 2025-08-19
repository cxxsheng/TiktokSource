package com.ss.android.ugc.aweme.social.creationrouter;

import X.InterfaceC433860Gt3;
import android.app.Activity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.AvAlbumConfig;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.common.MainShootBizData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import kotlin.jvm.internal.ALambdaS24S0500000_9;
import kotlin.jvm.internal.ALambdaS89S0400000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes2.dex */
public final class OpenAlbumOnlyRouter$startChooseMedia$1 implements InterfaceC433860Gt3 {
    public final /* synthetic */ Creation LIZ;
    public final /* synthetic */ Activity LIZIZ;

    @Override // X.InterfaceC433860Gt3
    public final void LIZ() {
        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1166c4, this.LIZIZ);
    }

    @Override // X.InterfaceC433860Gt3
    public final void LIZIZ() {
        AvAlbumConfig avAlbumConfig;
        int iIntValue;
        Creation creation;
        String tabFlag;
        Integer intOrNull;
        BizDataCompat bizDataCompat;
        MainShootBizData mainShootBizData;
        BizData bizData = this.LIZ.getBizData();
        if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null && (mainShootBizData = bizDataCompat.getMainShootBizData()) != null) {
            avAlbumConfig = mainShootBizData.getAvAlbumConfig();
        } else {
            avAlbumConfig = null;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        if (avAlbumConfig != null && (tabFlag = avAlbumConfig.getTabFlag()) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(tabFlag)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = -1;
        }
        intRef.element = iIntValue;
        if (iIntValue == -1) {
            intRef.element = 10;
        }
        if (avAlbumConfig != null && avAlbumConfig.getOnlyOneKeyMv()) {
            creation = CreationDslKt.creation(new ALambdaS24S0500000_9(intRef, this.LIZIZ, avAlbumConfig, this.LIZ, avAlbumConfig, 4));
        } else {
            creation = CreationDslKt.creation(new ALambdaS89S0400000_9(this.LIZ, intRef, avAlbumConfig, avAlbumConfig, 13));
        }
        IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
        Activity activity = this.LIZIZ;
        AlbumComposer album = creation.getAlbum();
        Intrinsics.checkNotNull(album);
        iComposerServiceComposerService.startAlbum(activity, album, creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), creation.getCallback());
    }

    public OpenAlbumOnlyRouter$startChooseMedia$1(Creation creation, Activity activity) {
        this.LIZ = creation;
        this.LIZIZ = activity;
    }
}

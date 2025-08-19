package com.ss.android.ugc.aweme.services;

import X.C0G77;
import X.C0G87;
import X.C0G8B;
import X.C0GDR;
import X.C0GU1;
import X.C0RRL;
import X.C0RRM;
import X.C0RRR;
import X.C0RRT;
import X.C0RRU;
import X.C1826370xWC;
import X.C768850Tz6;
import X.InterfaceC1357870lKY;
import X.InterfaceC288860BDt;
import X.InterfaceC687550QrG;
import X.InterfaceC691960QyN;
import X.InterfaceC700130RRo;
import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.sticker.StickerMusicFetcherImpl;
import com.ss.android.ugc.aweme.sticker.fetcher.IStickerFetchWithMusic;
import com.ss.android.ugc.aweme.sticker.mob.IStickerMob;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class CreativeRecordEffectServiceImpl implements C0RRU {
    @Override // X.C0RRU
    public InterfaceC1357870lKY createStickerMusicFetcher() {
        return StickerMusicFetcherImpl.LIZ;
    }

    @Override // X.C0RRU
    public InterfaceC288860BDt createFavoriteStickerProcessor() {
        return new C768850Tz6();
    }

    @Override // X.C0RRU
    public boolean isSmartScan(Effect effect) {
        return C0RRT.LIZ(effect);
    }

    @Override // X.C0RRU
    public IStickerFetchWithMusic stickerFetcher(C0GU1 effectPlatForm) {
        Intrinsics.checkNotNullParameter(effectPlatForm, "effectPlatForm");
        return C0RRR.LIZ(effectPlatForm);
    }

    public void enableEffect(InterfaceC687550QrG cameraApiComponent, boolean z) {
        Intrinsics.checkNotNullParameter(cameraApiComponent, "cameraApiComponent");
        cameraApiComponent.l0().getEffectController().enableEffect(z);
    }

    @Override // X.C0RRU
    public C0RRM recordStickerViewFactory(C1826370xWC stickerViewConfigure, InterfaceC700130RRo stickerDataManager, InterfaceC691960QyN stickerSelectedController, C0GDR effectPlatform, IStickerMob stickerMobHelper, ObjectContainer objectContainer) {
        Intrinsics.checkNotNullParameter(stickerViewConfigure, "stickerViewConfigure");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(stickerSelectedController, "stickerSelectedController");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(stickerMobHelper, "stickerMobHelper");
        return C0RRL.LJ(stickerViewConfigure, stickerDataManager, stickerSelectedController, effectPlatform, stickerMobHelper, objectContainer);
    }

    @Override // X.C0RRU
    public C0G87 recordStickerDataManagerFactory(ObjectContainer objectContainer, AppCompatActivity activity, String str, C0G77 configure, InterfaceC1357870lKY musicFetcher, C0GDR effectPlatform, List<? extends EffectCategoryModel> defaultCategories) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(musicFetcher, "musicFetcher");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(defaultCategories, "defaultCategories");
        return C0RRL.LIZ(objectContainer, activity, configure, musicFetcher, effectPlatform, C0G8B.LIZ(activity));
    }
}

package com.ss.android.ugc.aweme.flashmob;

import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobDetailCommonData;
import com.ss.android.ugc.aweme.services.external.ui.StickerVideoConfig;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.flash.detail.FlashMobDetailViewModel;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.creative.FlashMobExtraData;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes22.dex */
public final class FlashMobDetailDefaultPresenter {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(FragmentActivity fragmentActivity, AbsFlashMobDetailBottomSheet absFlashMobDetailBottomSheet) {
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentActivity.getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.add(absFlashMobDetailBottomSheet, Reflection.getOrCreateKotlinClass(FlashMobDetailBottomSheet.class).getQualifiedName());
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    public static void LIZ(InteractStickerStruct interactStickerStruct, FlashMobDetailCommonData flashMobDetailCommonData) {
        FlashMobInfoStruct flashMobInfoStruct;
        FlashMobInfoStruct flashMobInfoStruct2;
        flashMobDetailCommonData.setShootWay("flash_mob_page_new");
        StickerVideoConfig stickerVideoConfig = new StickerVideoConfig();
        String str = null;
        FlashMobExtraData flashMobExtraData = new FlashMobExtraData(null, null, null, null, null, null, null, null, null);
        flashMobExtraData.setMode(0);
        String textStruct = null;
        if (interactStickerStruct != null && (flashMobInfoStruct2 = interactStickerStruct.flashMobInfo) != null) {
            str = flashMobInfoStruct2.id;
        }
        flashMobExtraData.setFlashMobId(str);
        if (interactStickerStruct != null && ((flashMobInfoStruct = interactStickerStruct.flashMobInfo) == null || (textStruct = flashMobInfoStruct.text) == null)) {
            textStruct = interactStickerStruct.getTextStruct();
        }
        flashMobExtraData.setFlashMobTitle(textStruct);
        flashMobExtraData.setAutoTitle(Boolean.FALSE);
        stickerVideoConfig.setFlashMobExtraData(flashMobExtraData);
        LJFF(stickerVideoConfig, true, flashMobDetailCommonData);
    }

    public static void LIZJ(InteractStickerStruct interactStickerStruct, FlashMobDetailCommonData flashMobDetailCommonData) {
        String str;
        String textStruct;
        FlashMobInfoStruct flashMobInfoStruct;
        FlashMobInfoStruct flashMobInfoStruct2;
        FlashMobInfoStruct flashMobInfoStruct3;
        FlashMobInfoStruct flashMobInfoStruct4;
        FlashMobInfoStruct flashMobInfoStruct5;
        flashMobDetailCommonData.setShootWay("flash_mob_page");
        StickerVideoConfig stickerVideoConfig = new StickerVideoConfig();
        stickerVideoConfig.setFlashMobStickerStruct(interactStickerStruct);
        InteractStickerStruct flashMobStickerStruct = stickerVideoConfig.getFlashMobStickerStruct();
        int i = 1;
        if (flashMobStickerStruct != null && (flashMobInfoStruct5 = flashMobStickerStruct.flashMobInfo) != null) {
            flashMobInfoStruct5.isJoinMode = true;
        }
        String speakId = null;
        FlashMobExtraData flashMobExtraData = new FlashMobExtraData(null, null, null, null, null, null, null, null, null);
        if (interactStickerStruct != null && (flashMobInfoStruct4 = interactStickerStruct.flashMobInfo) != null && flashMobInfoStruct4.isOnlyTitle() == 1) {
            i = 2;
        }
        flashMobExtraData.setMode(Integer.valueOf(i));
        Boolean isUseMusic = null;
        if (interactStickerStruct != null && (flashMobInfoStruct3 = interactStickerStruct.flashMobInfo) != null) {
            str = flashMobInfoStruct3.id;
        } else {
            str = null;
        }
        flashMobExtraData.setFlashMobId(str);
        if (interactStickerStruct != null) {
            FlashMobInfoStruct flashMobInfoStruct6 = interactStickerStruct.flashMobInfo;
            if (flashMobInfoStruct6 == null || (textStruct = flashMobInfoStruct6.text) == null) {
                textStruct = interactStickerStruct.getTextStruct();
            }
        } else {
            textStruct = null;
        }
        flashMobExtraData.setFlashMobTitle(textStruct);
        if (interactStickerStruct != null && (flashMobInfoStruct2 = interactStickerStruct.flashMobInfo) != null) {
            speakId = flashMobInfoStruct2.getSpeakId();
        }
        flashMobExtraData.setFlashMobSpeakId(speakId);
        if (interactStickerStruct != null && (flashMobInfoStruct = interactStickerStruct.flashMobInfo) != null) {
            isUseMusic = flashMobInfoStruct.getIsUseMusic();
        }
        flashMobExtraData.setUseMusic(isUseMusic);
        stickerVideoConfig.setFlashMobExtraData(flashMobExtraData);
        LJFF(stickerVideoConfig, false, flashMobDetailCommonData);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b4  */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(com.ss.android.ugc.aweme.services.external.ui.StickerVideoConfig r15, boolean r16, com.ss.android.ugc.aweme.flashmob.detail.FlashMobDetailCommonData r17) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.flashmob.FlashMobDetailDefaultPresenter.LJFF(com.ss.android.ugc.aweme.services.external.ui.StickerVideoConfig, boolean, com.ss.android.ugc.aweme.flashmob.detail.FlashMobDetailCommonData):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c2  */
    /* JADX WARN: Type inference failed for: r13v4, types: [T, androidx.fragment.app.Fragment, com.bytedance.dux.panel.DuxBasicPanelFragment, com.ss.android.ugc.aweme.flashmob.AbsFlashMobDetailBottomSheet, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7, types: [com.ss.android.ugc.aweme.flashmob.FlashMobDetailDefaultPresenter$updateFlashStructAndShowUI$1$1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r52, com.ss.android.ugc.aweme.feed.model.Aweme r53, java.util.HashMap<java.lang.String, java.lang.Object> r54) {
        /*
            Method dump skipped, instructions count: 1241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.flashmob.FlashMobDetailDefaultPresenter.LIZIZ(com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct, com.ss.android.ugc.aweme.feed.model.Aweme, java.util.HashMap):void");
    }

    public static void LJ(CompositeDisposable compositeDisposable, FlashMobDetailBottomSheet flashMobDetailBottomSheet, FlashMobDetailCommonData flashMobDetailCommonData, FlashMobDetailViewModel flashMobDetailViewModel) {
        String needInsertAwemeIds;
        LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
        if (flashMobDetailCommonData != null) {
            needInsertAwemeIds = flashMobDetailCommonData.getNeedInsertAwemeIds();
        } else {
            needInsertAwemeIds = null;
        }
        if (loaderUtil.isNotNullOrEmpty(needInsertAwemeIds)) {
            if (flashMobDetailViewModel != null) {
                flashMobDetailViewModel.dl1(compositeDisposable);
            }
        } else if (flashMobDetailViewModel != null) {
            flashMobDetailViewModel.bl1(compositeDisposable, false, true);
        }
        if (flashMobDetailBottomSheet != null) {
            flashMobDetailBottomSheet.showUI();
        }
    }
}

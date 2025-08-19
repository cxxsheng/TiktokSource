package com.ss.android.ugc.aweme.flashmob;

import X.C1338250kou;
import X.C1338260kov;
import X.InterfaceC1335740kkr;
import android.view.View;
import androidx.collection.RenamedLruCache;
import com.bytedance.dux.panel.DuxBasicPanelFragment;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobDetailCommonData;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;

/* loaded from: classes22.dex */
public abstract class AbsFlashMobDetailBottomSheet extends DuxBasicPanelFragment {
    public static final C1338250kou Companion = new C1338250kou();
    public static final RenamedLruCache<String, C1338260kov> callbackRef = new RenamedLruCache<>(1);

    @JvmStatic
    public static final AbsFlashMobDetailBottomSheet newInstance(InteractStickerStruct interactStickerStruct, FlashMobDetailCommonData flashMobDetailCommonData, String str) {
        Companion.getClass();
        return C1338250kou.LIZ(interactStickerStruct, flashMobDetailCommonData, str);
    }

    public abstract FlashMobDetailCommonData getCommonMobData();

    public abstract InterfaceC1335740kkr getDetailModel();

    public abstract CompositeDisposable getDisposes();

    public abstract InteractStickerParams getInteractStickerParams();

    public abstract Function1<View, Unit> getOnCreateFlashMob();

    public abstract Function1<View, Unit> getOnJoinFlashMob();

    public abstract void setCommonMobData(FlashMobDetailCommonData flashMobDetailCommonData);

    public abstract void setDetailModel(InterfaceC1335740kkr interfaceC1335740kkr);

    public abstract void setDisposes(CompositeDisposable compositeDisposable);

    public abstract void setInteractStickerParams(InteractStickerParams interactStickerParams);

    public abstract void setOnCreateFlashMob(Function1<? super View, Unit> function1);

    public abstract void setOnJoinFlashMob(Function1<? super View, Unit> function1);

    public abstract void showUI();

    public abstract void updateFlashStructAndShowUI(InteractStickerStruct interactStickerStruct);
}

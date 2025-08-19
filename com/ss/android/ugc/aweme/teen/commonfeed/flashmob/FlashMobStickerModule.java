package com.ss.android.ugc.aweme.teen.commonfeed.flashmob;

import X.C1298460jmj;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.teen.TeenCreationSticker;
import com.ss.android.ugc.aweme.teen.TeenInteractSticker;
import com.ss.android.ugc.aweme.teen.base.constants.TeenPanelType;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class FlashMobStickerModule extends QUIModule {
    public View a;
    public final FlashMobStickerPresenter b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FlashMobStickerModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.b;
    }

    public FlashMobStickerModule(@TeenPanelType int i) {
        super(R.id.z79);
        this.b = new FlashMobStickerPresenter(i);
    }

    public final void LJIIZILJ(boolean z) {
        FlashMobStickerPresenter flashMobStickerPresenter = this.b;
        if (z) {
            flashMobStickerPresenter.getClass();
            flashMobStickerPresenter.x = new CompositeDisposable();
            FlashMobDetailViewModel flashMobDetailViewModelV = flashMobStickerPresenter.V();
            if (flashMobDetailViewModelV != null) {
                TeenInteractSticker teenInteractSticker = flashMobStickerPresenter.r;
                String resourceId = null;
                if (teenInteractSticker == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("flashMobSticker");
                    teenInteractSticker = null;
                }
                TeenCreationSticker teenCreationSticker = teenInteractSticker.getTeenCreationSticker();
                if (teenCreationSticker != null) {
                    resourceId = teenCreationSticker.getResourceId();
                }
                flashMobDetailViewModelV.w = resourceId;
                flashMobDetailViewModelV.Yk1(flashMobStickerPresenter.x);
            }
            C1298460jmj.LIZ.onEvent("teen_operation_creation_sticker_show", new ALambdaS912S0100000_28(flashMobStickerPresenter, 416));
            return;
        }
        CompositeDisposable compositeDisposable = flashMobStickerPresenter.x;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        FlashMobDetailViewModel flashMobDetailViewModelV2 = flashMobStickerPresenter.V();
        if (flashMobDetailViewModelV2 == null) {
            return;
        }
        flashMobDetailViewModelV2.a.setValue(new ArrayList());
        flashMobDetailViewModelV2.v = "";
        flashMobDetailViewModelV2.c.setValue(Boolean.FALSE);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3643, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

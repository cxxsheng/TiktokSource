package com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui;

import X.InterfaceC1379840ltz;
import com.ss.android.ugc.aweme.sticker.CustomSticker;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.model.StickerListType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final /* synthetic */ class StickerPanelUIComponent$provideMyStickerListUIAction$5 extends FunctionReferenceImpl implements Function5<CustomSticker, Boolean, Integer, Integer, Function0<? extends Unit>, Unit> {
    public StickerPanelUIComponent$provideMyStickerListUIAction$5(Object obj) {
        super(5, obj, StickerPanelUIComponent.class, "selectCustomSticker", "selectCustomSticker(Lcom/ss/android/ugc/aweme/sticker/CustomSticker;ZIILkotlin/jvm/functions/Function0;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function5
    public /* bridge */ /* synthetic */ Unit invoke(CustomSticker customSticker, Boolean bool, Integer num, Integer num2, Function0<? extends Unit> function0) {
        invoke(customSticker, bool.booleanValue(), num.intValue(), num2.intValue(), (Function0<Unit>) function0);
        return Unit.INSTANCE;
    }

    public final void invoke(final CustomSticker p0, boolean z, int i, int i2, final Function0<Unit> p4) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p4, "p4");
        final StickerPanelUIComponent stickerPanelUIComponent = (StickerPanelUIComponent) this.receiver;
        stickerPanelUIComponent.B0().lI0(p0, StickerListType.MY_STICKER, z, "我的", "我的", i, i2, new InterfaceC1379840ltz() { // from class: X.0luT
            @Override // X.InterfaceC1379840ltz
            public final void onFail() {
                p0.setDownloading(false);
                p4.invoke();
            }

            @Override // X.InterfaceC1379840ltz
            public final void onStart() {
                p0.setDownloadProgress(0);
                p0.setDownloading(true);
                p4.invoke();
            }

            @Override // X.InterfaceC1379840ltz
            public final void onSuccess() {
                p0.setDownloading(false);
                p4.invoke();
                stickerPanelUIComponent.D0(true);
            }

            @Override // X.InterfaceC1379840ltz
            public final void onProgress(int i3) {
                p0.setDownloadProgress(i3);
                p4.invoke();
            }
        });
    }
}

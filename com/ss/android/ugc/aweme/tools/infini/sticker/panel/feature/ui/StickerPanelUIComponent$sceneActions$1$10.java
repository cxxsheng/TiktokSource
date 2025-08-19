package com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui;

import X.C1379120lsp;
import X.InterfaceC1379840ltz;
import X.InterfaceC1379980luD;
import com.ss.android.ugc.aweme.sticker.CustomSticker;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.model.StickerListType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS205S1100000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS966S0100000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class StickerPanelUIComponent$sceneActions$1$10 extends FunctionReferenceImpl implements Function1<String, C1379120lsp> {
    public StickerPanelUIComponent$sceneActions$1$10(Object obj) {
        super(1, obj, StickerPanelUIComponent.class, "provideIMStickerListUIAction", "provideIMStickerListUIAction(Ljava/lang/String;)Lcom/ss/android/ugc/aweme/tools/infini/sticker/panel/feature/ui/list_action/IMStickerListAction;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final C1379120lsp invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        final StickerPanelUIComponent stickerPanelUIComponent = (StickerPanelUIComponent) this.receiver;
        stickerPanelUIComponent.getClass();
        return new C1379120lsp(new ALambdaS205S1100000_29(stickerPanelUIComponent, p0, 12), new Function6<CustomSticker, Integer, Integer, String, String, Function0<? extends Unit>, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelUIComponent$provideIMStickerListUIAction$2
            {
                super(6);
            }

            @Override // kotlin.jvm.functions.Function6
            public /* bridge */ /* synthetic */ Unit invoke(CustomSticker customSticker, Integer num, Integer num2, String str, String str2, Function0<? extends Unit> function0) {
                final CustomSticker sticker = customSticker;
                int iIntValue = num.intValue();
                int iIntValue2 = num2.intValue();
                String str3 = str;
                String str4 = str2;
                final Function0<? extends Unit> cb = function0;
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                Intrinsics.checkNotNullParameter(cb, "cb");
                final StickerPanelUIComponent stickerPanelUIComponent2 = stickerPanelUIComponent;
                InterfaceC1379980luD interfaceC1379980luDB0 = stickerPanelUIComponent2.B0();
                StickerListType stickerListType = StickerListType.IM_STICKER;
                if (str3 == null) {
                    str3 = "表情";
                }
                if (str4 == null) {
                    str4 = "";
                }
                interfaceC1379980luDB0.lI0(sticker, stickerListType, true, str3, str4, iIntValue, iIntValue2, new InterfaceC1379840ltz() { // from class: X.0luU
                    @Override // X.InterfaceC1379840ltz
                    public final void onFail() {
                        sticker.setDownloading(false);
                        cb.invoke();
                    }

                    @Override // X.InterfaceC1379840ltz
                    public final void onStart() {
                        sticker.setDownloadProgress(0);
                        sticker.setDownloading(true);
                        cb.invoke();
                    }

                    @Override // X.InterfaceC1379840ltz
                    public final void onSuccess() {
                        sticker.setDownloading(false);
                        cb.invoke();
                        stickerPanelUIComponent2.D0(true);
                    }

                    @Override // X.InterfaceC1379840ltz
                    public final void onProgress(int i) {
                        sticker.setDownloadProgress(i);
                        cb.invoke();
                    }
                });
                return Unit.INSTANCE;
            }
        }, new ALambdaS860S0100000_29(stickerPanelUIComponent, 1094), new ALambdaS205S1100000_29(stickerPanelUIComponent, p0, 13), new ALambdaS966S0100000_29(stickerPanelUIComponent, 68), new StickerPanelUIComponent$provideIMStickerListUIAction$6(stickerPanelUIComponent));
    }
}

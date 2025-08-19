package com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui;

import X.C1380200luZ;
import X.C739500Ssr;
import X.InterfaceC1379850lu0;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.model.DownloadStatus;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;

/* loaded from: classes24.dex */
public final class StickerPanelUIComponent$chooseFunctionSticker$1 implements InterfaceC1379850lu0 {
    public final /* synthetic */ StickerPanelUIComponent LIZ;
    public final /* synthetic */ C1380200luZ LIZIZ;
    public final /* synthetic */ Function0<Unit> LIZJ;
    public final /* synthetic */ Effect LIZLLL;

    public final void LIZIZ() {
        this.LIZ.setState(AFLambdaS387S0000000_29.get$arr$(354));
    }

    public final void LIZJ() {
        C1380200luZ c1380200luZ = this.LIZIZ;
        c1380200luZ.LIZJ = 0;
        c1380200luZ.LIZ(DownloadStatus.DOWNLOADING);
        this.LIZJ.invoke();
    }

    @Override // X.InterfaceC1379850lu0
    public final void onFail() {
        this.LIZIZ.LIZ(DownloadStatus.DOWNLOAD_FAIL);
        this.LIZJ.invoke();
    }

    @Override // X.InterfaceC1379850lu0
    public final void LIZ() {
        boolean z;
        C1380200luZ c1380200luZ = this.LIZIZ;
        c1380200luZ.LIZJ = 100;
        c1380200luZ.LIZ(DownloadStatus.DOWNLOADED);
        this.LIZJ.invoke();
        StickerPanelUIComponent stickerPanelUIComponent = this.LIZ;
        Effect effect = this.LIZLLL;
        stickerPanelUIComponent.getClass();
        if (!C739500Ssr.LJIIJJI(effect) && !C739500Ssr.LJII(effect)) {
            z = false;
        } else {
            z = true;
        }
        stickerPanelUIComponent.D0(!z);
    }

    @Override // X.InterfaceC1379850lu0
    public final void onProgress(int i) {
        this.LIZIZ.LIZJ = i;
        this.LIZJ.invoke();
    }

    public StickerPanelUIComponent$chooseFunctionSticker$1(StickerPanelUIComponent stickerPanelUIComponent, C1380200luZ c1380200luZ, Function0<Unit> function0, Effect effect) {
        this.LIZ = stickerPanelUIComponent;
        this.LIZIZ = c1380200luZ;
        this.LIZJ = function0;
        this.LIZLLL = effect;
    }
}

package com.ss.android.ugc.aweme.sticker.panel;

import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public /* synthetic */ class AwemeStickerPanelUiComponent$onCreate$8$2$9 extends FunctionReferenceImpl implements Function0<Boolean> {
    public AwemeStickerPanelUiComponent$onCreate$8$2$9(Object obj) {
        super(0, obj, AwemeStickerPanelUiComponent.class, "checkAudioPermission", "checkAudioPermission()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(CreativePermissionManager.LIZLLL(44, ((AwemeStickerPanelUiComponent) this.receiver).f12789t));
    }
}

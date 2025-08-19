package com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui;

import kotlin.Unit;
import kotlin.jvm.functions.Function9;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final /* synthetic */ class StickerPanelUIComponent$provideInfoStickerListUIAction$1 extends FunctionReferenceImpl implements Function9<String, String, String, Integer, Boolean, String, String, String, Boolean, Unit> {
    public StickerPanelUIComponent$provideInfoStickerListUIAction$1(Object obj) {
        super(9, obj, StickerPanelUIComponent.class, "onStickerItemExposure", "onStickerItemExposure(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", 0);
    }

    public final void invoke(String str, String p1, String p2, int i, boolean z, String str2, String str3, String str4, Boolean bool) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        ((StickerPanelUIComponent) this.receiver).Q0(str, p1, p2, i, z, str2, str3, str4, bool);
    }

    @Override // kotlin.jvm.functions.Function9
    public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, String str3, Integer num, Boolean bool, String str4, String str5, String str6, Boolean bool2) {
        invoke(str, str2, str3, num.intValue(), bool.booleanValue(), str4, str5, str6, bool2);
        return Unit.INSTANCE;
    }
}

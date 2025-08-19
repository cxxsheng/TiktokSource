package com.bytedance.android.livesdkapi.depend.message;

import android.text.TextUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvDressDataKt {
    public static final boolean isAvailableMidiSkin(MidiSkinDressInfo midiSkinDressInfo) {
        Intrinsics.checkNotNullParameter(midiSkinDressInfo, "<this>");
        if (!TextUtils.isEmpty(midiSkinDressInfo.getDressId()) && !Intrinsics.areEqual(midiSkinDressInfo.getDressId(), "0")) {
            return true;
        }
        return false;
    }
}

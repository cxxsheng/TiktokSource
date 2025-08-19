package com.tt.miniapp.component.nativeview.camera.qrcode;

import java.util.Map;

/* loaded from: classes30.dex */
public interface Reader {
    Result decode(BinaryBitmap binaryBitmap);

    Result decode(BinaryBitmap binaryBitmap, Map<DecodeHintType, ?> map);

    void reset();
}

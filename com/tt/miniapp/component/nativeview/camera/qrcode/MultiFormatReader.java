package com.tt.miniapp.component.nativeview.camera.qrcode;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* loaded from: classes30.dex */
public final class MultiFormatReader implements Reader {
    public Map<DecodeHintType, ?> hints;
    public Reader[] readers;

    @Override // com.tt.miniapp.component.nativeview.camera.qrcode.Reader
    public void reset() {
        Reader[] readerArr = this.readers;
        if (readerArr != null) {
            for (Reader reader : readerArr) {
                reader.reset();
            }
        }
    }

    @Override // com.tt.miniapp.component.nativeview.camera.qrcode.Reader
    public Result decode(BinaryBitmap binaryBitmap) {
        setHints(null);
        return decodeInternal(binaryBitmap);
    }

    public Result decodeWithState(BinaryBitmap binaryBitmap) {
        if (this.readers == null) {
            setHints(null);
        }
        return decodeInternal(binaryBitmap);
    }

    private Result decodeInternal(BinaryBitmap binaryBitmap) throws NotFoundException {
        Reader[] readerArr = this.readers;
        if (readerArr != null) {
            for (Reader reader : readerArr) {
                try {
                    return reader.decode(binaryBitmap, this.hints);
                } catch (ReaderException e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.qr.mul68", "decint1", "com/tt/miniapp/component/nativeview/camera/qrcode/ReaderException", ProfileManager.VERSION);
                }
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public void setHints(Map<DecodeHintType, ?> map) {
        Collection collection;
        this.hints = map;
        if (map != null) {
            map.containsKey(DecodeHintType.TRY_HARDER);
            collection = (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
        } else {
            collection = null;
        }
        ArrayList arrayList = new ArrayList();
        if (collection != null && collection.contains(BarcodeFormat.QR_CODE)) {
            arrayList.add(new QRCodeReader());
        }
        arrayList.add(new QRCodeReader());
        this.readers = (Reader[]) arrayList.toArray(new Reader[arrayList.size()]);
    }

    @Override // com.tt.miniapp.component.nativeview.camera.qrcode.Reader
    public Result decode(BinaryBitmap binaryBitmap, Map<DecodeHintType, ?> map) {
        setHints(map);
        return decodeInternal(binaryBitmap);
    }
}

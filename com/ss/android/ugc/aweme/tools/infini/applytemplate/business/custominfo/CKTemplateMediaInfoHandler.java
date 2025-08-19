package com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo;

import X.C0TRM;
import X.C407340FrN;
import X.C409480Fup;
import X.C534330Kqi;
import android.util.LruCache;
import com.bytedance.creationkit.jni.NPCustomSlotInfo;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.com.ss.android.ugc.aweme.utils.CompatibleExifInterface;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes5.dex */
public final class CKTemplateMediaInfoHandler extends BasePhotoStringValueInfoHandler {
    public final CKTemplateBaseCustomInfoProvider LIZ;
    public final String LIZIZ;
    public final LruCache<String, CompatibleExifInterface> LIZJ;
    public final Lazy LIZLLL;

    @Override // X.InterfaceC534590Kr8
    public final String getType() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.BaseStringValueInfoHandler
    public final List<C534330Kqi> LIZJ() {
        return (List) this.LIZLLL.getValue();
    }

    public CKTemplateMediaInfoHandler(CKTemplateBaseCustomInfoProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ = provider;
        this.LIZIZ = "camera";
        this.LIZJ = new LruCache<>(5);
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 342));
    }

    public final CompatibleExifInterface LJI(NPCustomSlotInfo nPCustomSlotInfo) {
        if (C0TRM.LJII()) {
            String materialID = nPCustomSlotInfo.getMaterialID();
            if (materialID.length() <= 0) {
                materialID = nPCustomSlotInfo.getMaterialPath();
            }
            CompatibleExifInterface compatibleExifInterface = this.LIZJ.get(materialID);
            if (compatibleExifInterface != null) {
                return compatibleExifInterface;
            }
            CompatibleExifInterface compatibleExifInterfaceLJIIIZ = FileAdapterUtils.LJIIIZ(this.LIZ.LIZLLL(nPCustomSlotInfo).getSecond());
            if (compatibleExifInterfaceLJIIIZ != null) {
                this.LIZJ.put(materialID, compatibleExifInterfaceLJIIIZ);
                return compatibleExifInterfaceLJIIIZ;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.BasePhotoStringValueInfoHandler
    public final C407340FrN LJFF(C409480Fup textStickerMap, String value) {
        Object next;
        Intrinsics.checkNotNullParameter(textStickerMap, "textStickerMap");
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(textStickerMap.LIZIZ(), "e")) {
            Iterator<T> it = textStickerMap.LIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    String strLIZIZ = ((C407340FrN) next).LIZIZ();
                    if (strLIZIZ == null) {
                        strLIZIZ = "";
                    }
                    if (StringsKt__StringsJVMKt.startsWith(value, strLIZIZ, true)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            return (C407340FrN) next;
        }
        return super.LJFF(textStickerMap, value);
    }
}

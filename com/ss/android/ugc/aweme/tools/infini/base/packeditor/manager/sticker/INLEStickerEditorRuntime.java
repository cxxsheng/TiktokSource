package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker;

import X.C0S4M;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.TextTemplateParams;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public interface INLEStickerEditorRuntime extends INLEStickerEditor {
    C0S4M LIZ();

    void LJIJJLI(NLEModel nLEModel, ArrayList<TrackChangeInfo> arrayList);

    TextTemplateParams LJJI(String str);

    void LJLLILLLL(NLEModel nLEModel, ArrayList<TrackChangeInfo> arrayList);

    void LLIILZL(String str, Float f, Float f2, Float f3, Float f4, Float f5, boolean z);

    void LLILIL(String str, Float f, Float f2, Float f3, Float f4, boolean z);
}

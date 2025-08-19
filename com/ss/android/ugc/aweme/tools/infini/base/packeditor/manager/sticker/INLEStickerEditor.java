package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker;

import X.C0S1P;
import X.C713750RsQ;
import X.C713830RsY;
import X.C713850Rsa;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.INLEEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.ImageStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.InfoStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.TextTemplateParams;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes10.dex */
public interface INLEStickerEditor extends INLEEditor {
    void A5(C713750RsQ c713750RsQ);

    String D5(TextTemplateParams textTemplateParams);

    void E5(NLETrackSlot nLETrackSlot, BaseStickerParams.Type type, String str);

    int LJI(String str);

    void LJIIIZ(float f, List list);

    void LJIIJJI(String str, Float f, Float f2);

    void LJIIL(List<String> list, Float f, Float f2);

    List<String> LJIILJJIL(List<InfoStickerParams> list);

    void LJIJ();

    BaseStickerParams LJIJI(String str);

    boolean P4();

    String Q4(C713830RsY c713830RsY);

    String R4(C0S1P c0s1p);

    void S4(BaseStickerParams baseStickerParams, NLEModel nLEModel);

    void T4(int i, int i2, String str, String str2);

    void U4(String str);

    void V4(C713750RsQ c713750RsQ);

    void W4(float f, List list);

    C713750RsQ X4(String str);

    void c5(C713850Rsa c713850Rsa);

    void d5(String str);

    void i5();

    void j5(BaseStickerParams baseStickerParams);

    void k5(HashSet<String> hashSet);

    String n5(InfoStickerParams infoStickerParams);

    String t5(InfoStickerParams infoStickerParams);

    String u5(NLEModel nLEModel, String str);

    void updateList(List<InfoStickerParams> list);

    void v5(InfoStickerParams infoStickerParams);

    String w5(ImageStickerParams imageStickerParams);

    NLETrackSlot x5(NLEModel nLEModel, String str);

    void z5(List list);
}

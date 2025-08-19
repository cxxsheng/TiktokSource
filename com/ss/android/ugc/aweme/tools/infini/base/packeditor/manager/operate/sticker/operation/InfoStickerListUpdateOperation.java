package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation;

import X.C711440Roh;
import X.C713850Rsa;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentInfoSticker;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.InfoStickerParams;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfoStickerListUpdateOperation extends BaseOperation {
    public final List<InfoStickerParams> LIZLLL;

    public InfoStickerListUpdateOperation(List<InfoStickerParams> paramsList) {
        Intrinsics.checkNotNullParameter(paramsList, "paramsList");
        this.LIZLLL = paramsList;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(paramsList);
        LJFF(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        String str;
        String str2;
        String str3;
        Integer num;
        Integer num2;
        Integer num3;
        Float f;
        Float f2;
        String str4;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        for (InfoStickerParams infoStickerParams : this.LIZLLL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" 1.executeNLE ");
            sb.append(infoStickerParams);
            LJFF(StringBuilderCache.release(sb));
            if (infoStickerParams.getSlot() == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" 1.executeNLE ");
                sb2.append(infoStickerParams);
                sb2.append(" no cache");
                LJFF(StringBuilderCache.release(sb2));
                String uuid = infoStickerParams.getUuid();
                Intrinsics.checkNotNull(uuid);
                infoStickerParams.setSlot(C711440Roh.LIZ(nleModel, uuid));
            }
            NLETrackSlot slot = infoStickerParams.getSlot();
            if (slot != null) {
                if (NLESegmentInfoSticker.LJIIIZ(slot.LJJLIIIJILLIZJL()) != null) {
                    String str5 = null;
                    if (infoStickerParams.getPinFile() != null) {
                        if (slot.LJJLIIIJJIZ() == null) {
                            slot.LJLIL(new NLEResourceNode());
                        }
                        slot.LJJLIIIJJIZ().LJIILJJIL(infoStickerParams.getPinFile());
                    } else {
                        slot.LJLIL(null);
                    }
                    if (infoStickerParams.getType() == BaseStickerParams.Type.AUTO_SUBTITLE) {
                        C713850Rsa subtitleStyle = infoStickerParams.getSubtitleStyle();
                        if (subtitleStyle != null) {
                            str = subtitleStyle.LJFF;
                        } else {
                            str = null;
                        }
                        slot.setExtra("fontType", str);
                        C713850Rsa subtitleStyle2 = infoStickerParams.getSubtitleStyle();
                        if (subtitleStyle2 != null) {
                            str2 = subtitleStyle2.LJ;
                        } else {
                            str2 = null;
                        }
                        slot.setExtra("fontId", str2);
                        C713850Rsa subtitleStyle3 = infoStickerParams.getSubtitleStyle();
                        if (subtitleStyle3 != null) {
                            str3 = subtitleStyle3.LJI;
                        } else {
                            str3 = null;
                        }
                        slot.setExtra("fontPath", str3);
                        C713850Rsa subtitleStyle4 = infoStickerParams.getSubtitleStyle();
                        if (subtitleStyle4 != null) {
                            num = subtitleStyle4.LIZIZ;
                        } else {
                            num = null;
                        }
                        slot.setExtra("color", String.valueOf(num));
                        C713850Rsa subtitleStyle5 = infoStickerParams.getSubtitleStyle();
                        if (subtitleStyle5 != null) {
                            num2 = subtitleStyle5.LIZJ;
                        } else {
                            num2 = null;
                        }
                        slot.setExtra("bgMode", String.valueOf(num2));
                        C713850Rsa subtitleStyle6 = infoStickerParams.getSubtitleStyle();
                        if (subtitleStyle6 != null) {
                            num3 = subtitleStyle6.LIZLLL;
                        } else {
                            num3 = null;
                        }
                        slot.setExtra("align", String.valueOf(num3));
                        C713850Rsa subtitleStyle7 = infoStickerParams.getSubtitleStyle();
                        if (subtitleStyle7 != null) {
                            f = subtitleStyle7.LJIIIIZZ;
                        } else {
                            f = null;
                        }
                        slot.setExtra("initWidth", String.valueOf(f));
                        C713850Rsa subtitleStyle8 = infoStickerParams.getSubtitleStyle();
                        if (subtitleStyle8 != null) {
                            f2 = subtitleStyle8.LJIIIZ;
                        } else {
                            f2 = null;
                        }
                        slot.setExtra("initHeight", String.valueOf(f2));
                        C713850Rsa subtitleStyle9 = infoStickerParams.getSubtitleStyle();
                        if (subtitleStyle9 != null && (str4 = subtitleStyle9.LJII) != null && str4.length() != 0) {
                            C713850Rsa subtitleStyle10 = infoStickerParams.getSubtitleStyle();
                            if (subtitleStyle10 != null) {
                                str5 = subtitleStyle10.LJII;
                            }
                        } else {
                            str5 = "";
                        }
                        slot.setExtra(MiPushMessage.KEY_CONTENT, str5);
                    }
                }
                new BaseStickerUpdateOperation(infoStickerParams).LJIIIIZZ(slot);
            }
        }
    }
}

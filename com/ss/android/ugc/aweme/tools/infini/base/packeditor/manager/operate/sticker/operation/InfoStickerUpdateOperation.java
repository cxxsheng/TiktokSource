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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfoStickerUpdateOperation extends BaseOperation {
    public final InfoStickerParams LIZLLL;

    public InfoStickerUpdateOperation(InfoStickerParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZLLL = params;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(params);
        LJFF(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 1.executeNLE ");
        sb.append(this.LIZLLL);
        LJFF(StringBuilderCache.release(sb));
        if (this.LIZLLL.getSlot() == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" 1.executeNLE ");
            sb2.append(this.LIZLLL);
            sb2.append(" no cache");
            LJFF(StringBuilderCache.release(sb2));
            InfoStickerParams infoStickerParams = this.LIZLLL;
            String uuid = infoStickerParams.getUuid();
            Intrinsics.checkNotNull(uuid);
            infoStickerParams.setSlot(C711440Roh.LIZ(nleModel, uuid));
        }
        NLETrackSlot slot = this.LIZLLL.getSlot();
        if (slot != null) {
            LJIIIIZZ(slot);
        }
    }

    public final void LJIIIIZZ(NLETrackSlot slot) {
        String str;
        String str2;
        String str3;
        Integer num;
        Integer num2;
        Integer num3;
        String str4;
        Float f;
        String str5;
        Intrinsics.checkNotNullParameter(slot, "slot");
        if (NLESegmentInfoSticker.LJIIIZ(slot.LJJLIIIJILLIZJL()) != null) {
            Float f2 = null;
            if (this.LIZLLL.getPinFile() != null) {
                if (slot.LJJLIIIJJIZ() == null) {
                    slot.LJLIL(new NLEResourceNode());
                }
                slot.LJJLIIIJJIZ().LJIILJJIL(this.LIZLLL.getPinFile());
            } else {
                slot.LJLIL(null);
            }
            if (this.LIZLLL.getType() == BaseStickerParams.Type.AUTO_SUBTITLE) {
                C713850Rsa subtitleStyle = this.LIZLLL.getSubtitleStyle();
                if (subtitleStyle != null) {
                    str = subtitleStyle.LJFF;
                } else {
                    str = null;
                }
                slot.setExtra("fontType", str);
                C713850Rsa subtitleStyle2 = this.LIZLLL.getSubtitleStyle();
                if (subtitleStyle2 != null) {
                    str2 = subtitleStyle2.LJ;
                } else {
                    str2 = null;
                }
                slot.setExtra("fontId", str2);
                C713850Rsa subtitleStyle3 = this.LIZLLL.getSubtitleStyle();
                if (subtitleStyle3 != null) {
                    str3 = subtitleStyle3.LJI;
                } else {
                    str3 = null;
                }
                slot.setExtra("fontPath", str3);
                C713850Rsa subtitleStyle4 = this.LIZLLL.getSubtitleStyle();
                if (subtitleStyle4 != null) {
                    num = subtitleStyle4.LIZIZ;
                } else {
                    num = null;
                }
                slot.setExtra("color", String.valueOf(num));
                C713850Rsa subtitleStyle5 = this.LIZLLL.getSubtitleStyle();
                if (subtitleStyle5 != null) {
                    num2 = subtitleStyle5.LIZJ;
                } else {
                    num2 = null;
                }
                slot.setExtra("bgMode", String.valueOf(num2));
                C713850Rsa subtitleStyle6 = this.LIZLLL.getSubtitleStyle();
                if (subtitleStyle6 != null) {
                    num3 = subtitleStyle6.LIZLLL;
                } else {
                    num3 = null;
                }
                slot.setExtra("align", String.valueOf(num3));
                C713850Rsa subtitleStyle7 = this.LIZLLL.getSubtitleStyle();
                if (subtitleStyle7 != null && (str5 = subtitleStyle7.LJII) != null && str5.length() != 0) {
                    C713850Rsa subtitleStyle8 = this.LIZLLL.getSubtitleStyle();
                    if (subtitleStyle8 != null) {
                        str4 = subtitleStyle8.LJII;
                    } else {
                        str4 = null;
                    }
                } else {
                    str4 = "";
                }
                slot.setExtra(MiPushMessage.KEY_CONTENT, str4);
                C713850Rsa subtitleStyle9 = this.LIZLLL.getSubtitleStyle();
                if (subtitleStyle9 != null) {
                    f = subtitleStyle9.LJIIIIZZ;
                } else {
                    f = null;
                }
                slot.setExtra("initWidth", String.valueOf(f));
                C713850Rsa subtitleStyle10 = this.LIZLLL.getSubtitleStyle();
                if (subtitleStyle10 != null) {
                    f2 = subtitleStyle10.LJIIIZ;
                }
                slot.setExtra("initHeight", String.valueOf(f2));
            }
        }
        new BaseStickerUpdateOperation(this.LIZLLL).LJIIIIZZ(slot);
    }
}

package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation;

import X.C712000Rpb;
import X.C712020Rpd;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentInfoSticker;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.InfoStickerParams;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class InfoStickerAddOperation extends BaseOperation {
    public final InfoStickerParams LIZLLL;

    public InfoStickerAddOperation(InfoStickerParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZLLL = params;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(params);
        LJFF(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        long endTime;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 1.executeNLE ");
        sb.append(this.LIZLLL);
        LJFF(StringBuilderCache.release(sb));
        NLETrack nLETrack = new NLETrack();
        nLETrack.LJLIIL(NLETrackType.STICKER);
        nLETrack.setEnable(true);
        C712020Rpd.LJIL(nLETrack, this.LIZLLL.getType().name());
        nLETrack.setExtra("follow_max", String.valueOf(this.LIZLLL.getEditorProEnabled()));
        NLETrackSlot nLETrackSlot = new NLETrackSlot();
        NLESegmentInfoSticker nLESegmentInfoSticker = new NLESegmentInfoSticker();
        nLESegmentInfoSticker.LJIILJJIL(this.LIZLLL.getUseNewEffectProtocol());
        NLEResourceNode nLEResourceNode = new NLEResourceNode();
        nLEResourceNode.LJIILJJIL(this.LIZLLL.getPath());
        nLEResourceNode.LJIJ(NLEResType.INFO_STICKER);
        String strLIZ = C712000Rpb.LIZ(this.LIZLLL.getStickerId());
        if (strLIZ == null) {
            strLIZ = "";
        }
        nLEResourceNode.LJIILL(strLIZ);
        nLESegmentInfoSticker.LJIILIIL(nLEResourceNode);
        String[] params = this.LIZLLL.getParams();
        if (params != null && params.length != 0) {
            ArrayList<String> arrayList = new ArrayList<>();
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, params);
            nLESegmentInfoSticker.LJII(arrayList);
            int length = params.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str = params[i];
                if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "info_sticker_default_params", false, 2, (Object) null)) {
                    i++;
                } else {
                    try {
                        LJIIIIZZ(new JSONObject(str).optJSONObject("info_sticker_default_params"), nLETrackSlot, nLESegmentInfoSticker);
                        break;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ba.pac.man.ope19.st.ope3.inf131", "pastiinp", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        }
        nLETrackSlot.LJLIIL(nLESegmentInfoSticker);
        nLETrackSlot.LJJIJLIJ(0L);
        if (this.LIZLLL.getStartTime() == this.LIZLLL.getEndTime()) {
            endTime = -2;
        } else {
            endTime = this.LIZLLL.getEndTime() * 1000;
        }
        nLETrackSlot.LJJIII(endTime);
        String stickerId = this.LIZLLL.getStickerId();
        if (stickerId != null) {
            C712020Rpd.LJIJJLI(stickerId, nLETrackSlot);
        }
        nLETrackSlot.setExtra("previewIconPath", this.LIZLLL.getPreviewIconPath());
        new InfoStickerUpdateOperation(this.LIZLLL).LJIIIIZZ(nLETrackSlot);
        nLETrack.LJJJJ(nLETrackSlot);
        nleModel.LJJJI(nLETrack);
        this.LIZLLL.setUuid(nLETrackSlot.getUUID());
        this.LIZLLL.setSlot(nLETrackSlot);
    }

    public static void LJIIIIZZ(JSONObject jSONObject, NLETrackSlot nLETrackSlot, NLESegmentInfoSticker nLESegmentInfoSticker) {
        if (jSONObject != null) {
            double dOptDouble = jSONObject.optDouble("pos_x", Double.MAX_VALUE);
            if (dOptDouble != Double.MAX_VALUE) {
                nLETrackSlot.LJJIL((float) dOptDouble);
            }
            double dOptDouble2 = jSONObject.optDouble("pos_y", Double.MAX_VALUE);
            if (dOptDouble2 != Double.MAX_VALUE) {
                nLETrackSlot.LJJIZ((float) dOptDouble2);
            }
            double dOptDouble3 = jSONObject.optDouble("rotate", Double.MAX_VALUE);
            if (dOptDouble3 != Double.MAX_VALUE) {
                nLETrackSlot.LJJIJIL((float) dOptDouble3);
            }
            double dOptDouble4 = jSONObject.optDouble("alpha", Double.MAX_VALUE);
            if (dOptDouble4 != Double.MAX_VALUE) {
                nLESegmentInfoSticker.setAlpha((float) dOptDouble4);
            }
            nLETrackSlot.LJJIIZI(jSONObject.optBoolean("flip_x", false));
            nLETrackSlot.LJJIJ(jSONObject.optBoolean("flip_y", false));
        }
    }
}

package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker;

import X.C0S4M;
import X.C712020Rpd;
import X.C713950Rsk;
import X.C725320SQl;
import android.text.TextUtils;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.INLEStickerRuntime;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEPlayerState;
import com.bytedance.ies.nle.editor_jni.NLESegmentInfoSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentTextTemplate;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.TextTemplateParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation.TextTemplateTextGetOperation;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class NLEStickerEditorImplRuntime extends NLEStickerEditorImpl implements INLEStickerEditorRuntime {
    public final Function0<C725320SQl> LJIIIIZZ;
    public final Lazy LJIIIZ;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditorRuntime
    public final C0S4M LIZ() {
        return (C0S4M) this.LJIIIZ.getValue();
    }

    public final INLEPlayer LLJILJILJ() {
        return this.LJIIIIZZ.invoke().LJIIIIZZ();
    }

    public final INLEStickerRuntime LLJILLL() {
        return this.LJIIIIZZ.invoke().LJIIIZ();
    }

    public final INLEPlayer LLJJ() {
        return this.LJIIIIZZ.invoke().LJIIJ();
    }

    public final INLEStickerRuntime LLJJI() {
        return this.LJIIIIZZ.invoke().LJIIJJI();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NLEStickerEditorImplRuntime(Function0<? extends C725320SQl> nleSession) {
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        this.LJIIIIZZ = nleSession;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 478));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditorRuntime
    public final TextTemplateParams LJJI(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        BaseStickerParams baseStickerParamsLJIJI = LJIJI(uuid);
        if (baseStickerParamsLJIJI != null && (baseStickerParamsLJIJI instanceof TextTemplateParams)) {
            TextTemplateParams textTemplateParams = (TextTemplateParams) baseStickerParamsLJIJI;
            LLJILJIL().invoke(new TextTemplateTextGetOperation(textTemplateParams));
            return textTemplateParams;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditorRuntime
    public final void LJLLILLLL(NLEModel nleModel, ArrayList<TrackChangeInfo> arrayList) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        if (arrayList == null) {
            return;
        }
        Iterator<TrackChangeInfo> it = arrayList.iterator();
        while (it.hasNext()) {
            TrackChangeInfo next = it.next();
            ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
            Iterator<NLETrack> it2 = arrayListLJJLIIIJL.iterator();
            while (it2.hasNext()) {
                NLETrack next2 = it2.next();
                if (Intrinsics.areEqual(next.getTrackID(), next2.getUUID())) {
                    Intrinsics.checkNotNull(next2);
                    if (TextUtils.isEmpty(C712020Rpd.LJIIJ(next2))) {
                        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = next2.LJJLIIIJLLLLLLLZ();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                        Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                        while (it3.hasNext()) {
                            NLETrackSlot next3 = it3.next();
                            if (NLESegmentInfoSticker.LJIIIZ(next3.LJJLIIIJILLIZJL()) != null) {
                                if (TextUtils.isEmpty(C712020Rpd.LJIIJ(next2))) {
                                    C712020Rpd.LJIL(next2, "INFO");
                                }
                            } else if (NLESegmentTextTemplate.LIZJ(next3.LJJLIIIJILLIZJL()) != null && TextUtils.isEmpty(C712020Rpd.LJIIJ(next2))) {
                                C712020Rpd.LJIL(next2, "TEXT_TEMPLATE");
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:187:0x018d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0056 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x014e A[Catch: all -> 0x0159, TryCatch #2 {all -> 0x0159, blocks: (B:29:0x00df, B:31:0x00e7, B:32:0x00eb, B:34:0x00f1, B:39:0x010e, B:41:0x0116, B:42:0x0119, B:44:0x0127, B:46:0x012d, B:48:0x0133, B:50:0x0139, B:54:0x0148, B:56:0x014e, B:57:0x0153), top: B:164:0x00df }] */
    /* JADX WARN: Type inference failed for: r4v14, types: [T, java.util.ArrayList] */
    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditorRuntime
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI(com.bytedance.ies.nle.editor_jni.NLEModel r23, java.util.ArrayList<com.bytedance.creationkit.jni.TrackChangeInfo> r24) {
        /*
            Method dump skipped, instructions count: 731
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.NLEStickerEditorImplRuntime.LJIJJLI(com.bytedance.ies.nle.editor_jni.NLEModel, java.util.ArrayList):void");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditorRuntime
    public final void LLILIL(String uuid, Float f, Float f2, Float f3, Float f4, boolean z) {
        NLEPlayerState nLEPlayerStateState;
        NLEPlayerState nLEPlayerStateState2;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        BaseStickerParams baseStickerParamsLJIJI = LJIJI(uuid);
        if (baseStickerParamsLJIJI != null) {
            if (f != null) {
                baseStickerParamsLJIJI.setX(f.floatValue());
            }
            if (f2 != null) {
                baseStickerParamsLJIJI.setY(f2.floatValue());
            }
            if (f3 != null) {
                baseStickerParamsLJIJI.setScale(f3.floatValue());
            }
            if (f4 != null) {
                baseStickerParamsLJIJI.setRotation(f4.floatValue());
            }
            NLEPlayerState nLEPlayerStateState3 = null;
            if ((baseStickerParamsLJIJI instanceof TextTemplateParams) && ((TextTemplateParams) baseStickerParamsLJIJI).l) {
                INLEStickerRuntime iNLEStickerRuntimeLLJILLL = LLJILLL();
                if (iNLEStickerRuntimeLLJILLL != null) {
                    iNLEStickerRuntimeLLJILLL.LJJIL(uuid, C713950Rsk.LIZ(baseStickerParamsLJIJI.getX()), C713950Rsk.LIZIZ(baseStickerParamsLJIJI.getY()), baseStickerParamsLJIJI.getRotation(), baseStickerParamsLJIJI.getScale());
                }
                INLEPlayer iNLEPlayerLLJILJILJ = LLJILJILJ();
                if (iNLEPlayerLLJILJILJ != null) {
                    nLEPlayerStateState2 = iNLEPlayerLLJILJILJ.state();
                } else {
                    nLEPlayerStateState2 = null;
                }
                if (nLEPlayerStateState2 != NLEPlayerState.PAUSED) {
                    INLEPlayer iNLEPlayerLLJILJILJ2 = LLJILJILJ();
                    if (iNLEPlayerLLJILJILJ2 != null) {
                        nLEPlayerStateState3 = iNLEPlayerLLJILJILJ2.state();
                    }
                    if (nLEPlayerStateState3 != NLEPlayerState.SEEKING) {
                        return;
                    }
                }
                INLEPlayer iNLEPlayerLLJILJILJ3 = LLJILJILJ();
                if (iNLEPlayerLLJILJILJ3 != null) {
                    iNLEPlayerLLJILJILJ3.LLIL();
                    return;
                }
                return;
            }
            if (z) {
                INLEStickerRuntime iNLEStickerRuntimeLLJILLL2 = LLJILLL();
                if (iNLEStickerRuntimeLLJILLL2 != null) {
                    iNLEStickerRuntimeLLJILLL2.LJLI(uuid, C713950Rsk.LIZ(baseStickerParamsLJIJI.getX()), C713950Rsk.LIZIZ(baseStickerParamsLJIJI.getY()), baseStickerParamsLJIJI.getRotation(), baseStickerParamsLJIJI.getScale());
                }
                INLEPlayer iNLEPlayerLLJILJILJ4 = LLJILJILJ();
                if (iNLEPlayerLLJILJILJ4 != null) {
                    nLEPlayerStateState = iNLEPlayerLLJILJILJ4.state();
                } else {
                    nLEPlayerStateState = null;
                }
                if (nLEPlayerStateState != NLEPlayerState.PAUSED) {
                    INLEPlayer iNLEPlayerLLJILJILJ5 = LLJILJILJ();
                    if (iNLEPlayerLLJILJILJ5 != null) {
                        nLEPlayerStateState3 = iNLEPlayerLLJILJILJ5.state();
                    }
                    if (nLEPlayerStateState3 != NLEPlayerState.SEEKING) {
                        return;
                    }
                }
                INLEPlayer iNLEPlayerLLJILJILJ6 = LLJILJILJ();
                if (iNLEPlayerLLJILJILJ6 == null) {
                    return;
                }
                iNLEPlayerLLJILJILJ6.LLIL();
                return;
            }
            LLJJI().LJLI(uuid, C713950Rsk.LIZ(baseStickerParamsLJIJI.getX()), C713950Rsk.LIZIZ(baseStickerParamsLJIJI.getY()), baseStickerParamsLJIJI.getRotation(), baseStickerParamsLJIJI.getScale());
            if (LLJJ().state() != NLEPlayerState.PAUSED && LLJJ().state() != NLEPlayerState.SEEKING) {
                return;
            }
            LLJJ().LLIL();
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditorRuntime
    public final void LLIILZL(String uuid, Float f, Float f2, Float f3, Float f4, Float f5, boolean z) {
        NLEPlayerState nLEPlayerStateState;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        BaseStickerParams baseStickerParamsLJIJI = LJIJI(uuid);
        if (baseStickerParamsLJIJI != null) {
            if (f != null) {
                baseStickerParamsLJIJI.setX(f.floatValue());
            }
            if (f2 != null) {
                baseStickerParamsLJIJI.setY(f2.floatValue());
            }
            if (f3 != null) {
                baseStickerParamsLJIJI.setScale(f3.floatValue());
            }
            if (f4 != null) {
                baseStickerParamsLJIJI.setRotation(f4.floatValue());
            }
            if (f5 != null) {
                baseStickerParamsLJIJI.setAlpha(f5.floatValue());
            }
            if (z) {
                INLEStickerRuntime iNLEStickerRuntimeLLJILLL = LLJILLL();
                if (iNLEStickerRuntimeLLJILLL != null) {
                    iNLEStickerRuntimeLLJILLL.LJJLIIIJLLLLLLLZ(uuid, C713950Rsk.LIZ(baseStickerParamsLJIJI.getX()), C713950Rsk.LIZIZ(baseStickerParamsLJIJI.getY()), baseStickerParamsLJIJI.getRotation(), baseStickerParamsLJIJI.getScale(), baseStickerParamsLJIJI.getAlpha());
                }
                INLEPlayer iNLEPlayerLLJILJILJ = LLJILJILJ();
                NLEPlayerState nLEPlayerStateState2 = null;
                if (iNLEPlayerLLJILJILJ != null) {
                    nLEPlayerStateState = iNLEPlayerLLJILJILJ.state();
                } else {
                    nLEPlayerStateState = null;
                }
                if (nLEPlayerStateState != NLEPlayerState.PAUSED) {
                    INLEPlayer iNLEPlayerLLJILJILJ2 = LLJILJILJ();
                    if (iNLEPlayerLLJILJILJ2 != null) {
                        nLEPlayerStateState2 = iNLEPlayerLLJILJILJ2.state();
                    }
                    if (nLEPlayerStateState2 != NLEPlayerState.SEEKING) {
                        return;
                    }
                }
                INLEPlayer iNLEPlayerLLJILJILJ3 = LLJILJILJ();
                if (iNLEPlayerLLJILJILJ3 != null) {
                    iNLEPlayerLLJILJILJ3.LLIL();
                    return;
                }
                return;
            }
            LLJJI().LJJLIIIJLLLLLLLZ(uuid, C713950Rsk.LIZ(baseStickerParamsLJIJI.getX()), C713950Rsk.LIZIZ(baseStickerParamsLJIJI.getY()), baseStickerParamsLJIJI.getRotation(), baseStickerParamsLJIJI.getScale(), baseStickerParamsLJIJI.getAlpha());
            if (LLJJ().state() != NLEPlayerState.PAUSED && LLJJ().state() != NLEPlayerState.SEEKING) {
                return;
            }
            LLJJ().LLIL();
        }
    }
}

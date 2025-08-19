package com.ss.android.ugc.asve.editor.nlepro;

import X.AbstractC711930RpU;
import X.AbstractC712450RqK;
import X.C0S11;
import X.C0S1N;
import X.C0S1O;
import X.C712030Rpe;
import X.C713160RrT;
import X.C713200RrX;
import X.C713220RrZ;
import X.C713240Rrb;
import X.C713690RsK;
import X.C713720RsN;
import X.C713730RsO;
import X.C713740RsP;
import X.C713760RsR;
import X.C713780RsT;
import X.C713810RsW;
import X.C713820RsX;
import X.C713840RsZ;
import android.text.TextUtils;
import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEEditorJniJNI;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentImageSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentInfoSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentSubtitleSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentTextSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentTextTemplate;
import com.bytedance.ies.nle.editor_jni.NLEStyStickerAnim;
import com.bytedance.ies.nle.editor_jni.NLEStyText;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.editor.nlepro.operate.sticker.BaseStickerParams;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes10.dex */
public final class NLEStickerManagerImpl implements C0S11 {
    public final INLEMediaSession LIZ;
    public final Function1<AbstractC712450RqK, Unit> LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Boolean LJII;
    public final HashMap<String, C713810RsW> LJIIIIZZ;
    public final HashMap<String, C713840RsZ> LJIIIZ;
    public final HashMap<String, C713820RsX> LJIIJ;
    public final HashMap<String, C0S1O> LJIIJJI;
    public final HashMap<String, C713240Rrb> LJIIL;
    public final HashMap<String, C713220RrZ> LJIILIIL;
    public final Lazy LJIILJJIL;

    @Override // X.C0S11
    public final C0S1N LIZ() {
        return (C0S1N) this.LJIILJJIL.getValue();
    }

    @Override // X.C0S11
    public final void LJIJ() {
        this.LIZIZ.invoke(new AbstractC712450RqK() { // from class: X.0RmE
            @Override // X.AbstractC712450RqK
            public final void LIZJ(NLEEditor nleEditor) {
                NLETrack next;
                Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
                ArrayList<NLETrack> arrayListLJJLIIIJL = nleEditor.LJIIIZ().LJJLIIIJL();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
                Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        NLETrack nLETrack = next;
                        Intrinsics.checkNotNull(nLETrack);
                        if (Intrinsics.areEqual(C712030Rpe.LJIJI(nLETrack), "AUTO_SUBTITLE")) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                NLETrack nLETrack2 = next;
                if (nLETrack2 != null) {
                    nleEditor.LJIIIZ().LJJLIIIJLLLLLLLZ(nLETrack2);
                }
            }
        });
    }

    @Override // X.C0S11
    public final void LJJIIZI(final List<C713810RsW> infoStickers) {
        Intrinsics.checkNotNullParameter(infoStickers, "infoStickers");
        this.LIZIZ.invoke(new AbstractC712450RqK(infoStickers) { // from class: X.0RrS
            public final List<C713810RsW> LIZIZ;

            {
                Intrinsics.checkNotNullParameter(infoStickers, "paramsList");
                this.LIZIZ = infoStickers;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" 0.init ");
                sb.append(infoStickers);
                LJFF(StringBuilderCache.release(sb));
            }

            @Override // X.AbstractC712450RqK
            public final void LIZJ(NLEEditor nleEditor) {
                NLETrackSlot nLETrackSlotLIZ;
                Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
                NLEModel nLEModelLJIIIZ = nleEditor.LJIIIZ();
                Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
                for (C713810RsW c713810RsW : this.LIZIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" 1.executeNLE ");
                    sb.append(c713810RsW);
                    LJFF(StringBuilderCache.release(sb));
                    String str = c713810RsW.LIZIZ;
                    if (str != null && (nLETrackSlotLIZ = C1146840fqB.LIZ(nLEModelLJIIIZ, str)) != null) {
                        if (NLESegmentInfoSticker.LJIIIZ(nLETrackSlotLIZ.LJJLIIIJILLIZJL()) != null) {
                            if (c713810RsW.LJIILLIIL != null) {
                                if (nLETrackSlotLIZ.LJJLIIIJJIZ() == null) {
                                    nLETrackSlotLIZ.LJLIL(new NLEResourceNode());
                                }
                                nLETrackSlotLIZ.LJJLIIIJJIZ().LJIILJJIL(c713810RsW.LJIILLIIL);
                            } else {
                                nLETrackSlotLIZ.LJLIL(null);
                            }
                        }
                        new C713760RsR(c713810RsW).LJII(nLETrackSlotLIZ);
                    }
                }
            }
        });
    }

    @Override // X.C0S11
    public final String LJJIIJ(final C713220RrZ textTemplateParams) {
        Intrinsics.checkNotNullParameter(textTemplateParams, "textTemplateParams");
        this.LIZIZ.invoke(new AbstractC712450RqK(textTemplateParams) { // from class: X.0RrY
            public final C713220RrZ LIZIZ;

            {
                Intrinsics.checkNotNullParameter(textTemplateParams, "params");
                this.LIZIZ = textTemplateParams;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" 0.init ");
                sb.append(textTemplateParams);
                LJFF(StringBuilderCache.release(sb));
            }

            @Override // X.AbstractC712450RqK
            public final void LIZJ(NLEEditor nleEditor) {
                Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" 1.executeNLE ");
                sb.append(this.LIZIZ);
                LJFF(StringBuilderCache.release(sb));
                NLETrack nLETrack = new NLETrack();
                nLETrack.LJLIIL(NLETrackType.STICKER);
                nLETrack.setEnable(true);
                C712030Rpe.LJJIIZ(nLETrack, this.LIZIZ.LIZ.name());
                NLETrackSlot nLETrackSlot = new NLETrackSlot();
                NLESegmentTextTemplate nLESegmentTextTemplate = new NLESegmentTextTemplate();
                NLEResourceNode nLEResourceNode = new NLEResourceNode();
                nLEResourceNode.LJIILJJIL(this.LIZIZ.LJIIJJI);
                nLESegmentTextTemplate.LJI(nLEResourceNode);
                int i = 0;
                for (Object obj : this.LIZIZ.LJIILJJIL) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    NLEResourceNode nLEResourceNode2 = new NLEResourceNode();
                    nLEResourceNode2.LJIILJJIL((String) obj);
                    nLEResourceNode2.LJIILL(this.LIZIZ.LJIILIIL.get(i));
                    nLESegmentTextTemplate.LIZ(nLEResourceNode2);
                    i = i2;
                }
                nLETrackSlot.LJLIIL(nLESegmentTextTemplate);
                new C713720RsN(this.LIZIZ).LJII(nLETrackSlot);
                nLETrack.LJJJJ(nLETrackSlot);
                nleEditor.LJIIIZ().LJJJI(nLETrack);
                this.LIZIZ.LIZIZ = nLETrackSlot.getUUID();
            }
        });
        HashMap<String, C713220RrZ> map = this.LJIILIIL;
        String str = textTemplateParams.LIZIZ;
        Intrinsics.checkNotNull(str);
        map.put(str, textTemplateParams);
        String str2 = textTemplateParams.LIZIZ;
        Intrinsics.checkNotNull(str2);
        return str2;
    }

    @Override // X.C0S11
    public final String LJJIZ(final C713820RsX lyricStickerParams) {
        Intrinsics.checkNotNullParameter(lyricStickerParams, "lyricStickerParams");
        this.LIZIZ.invoke(new AbstractC712450RqK(lyricStickerParams) { // from class: X.0RsM
            public final C713820RsX LIZIZ;

            {
                Intrinsics.checkNotNullParameter(lyricStickerParams, "params");
                this.LIZIZ = lyricStickerParams;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" 0.init ");
                sb.append(lyricStickerParams);
                LJFF(StringBuilderCache.release(sb));
            }

            @Override // X.AbstractC712450RqK
            public final void LIZJ(NLEEditor nleEditor) {
                Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" 1.executeNLE ");
                sb.append(this.LIZIZ);
                LJFF(StringBuilderCache.release(sb));
                NLETrack nLETrack = new NLETrack();
                nLETrack.LJLIIL(NLETrackType.STICKER);
                nLETrack.setEnable(true);
                C712030Rpe.LJJIIZ(nLETrack, this.LIZIZ.LIZ.name());
                NLETrackSlot nLETrackSlot = new NLETrackSlot();
                NLESegmentSubtitleSticker nLESegmentSubtitleSticker = new NLESegmentSubtitleSticker();
                NLEResourceNode nLEResourceNode = new NLEResourceNode();
                nLEResourceNode.LJIILJJIL(this.LIZIZ.LJIIJJI);
                nLEResourceNode.LJIJ(NLEResType.SUBTITLE_STICKER);
                nLESegmentSubtitleSticker.LJIILLIIL(nLEResourceNode);
                String[] strArr = this.LIZIZ.LJIIL;
                if (strArr != null && strArr.length != 0) {
                    ArrayList<String> arrayList = new ArrayList<>();
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList, strArr);
                    nLESegmentSubtitleSticker.LJII(arrayList);
                }
                nLETrackSlot.LJLIIL(nLESegmentSubtitleSticker);
                nLETrackSlot.LJJIJLIJ(0L);
                nLETrackSlot.LJJIII(-2L);
                String str = this.LIZIZ.LJIILIIL;
                if (str != null) {
                    C712030Rpe.LJJIIJZLJL(str, nLETrackSlot);
                }
                new C713740RsP(this.LIZIZ).LJII(nLETrackSlot);
                nLETrack.LJJJJ(nLETrackSlot);
                nleEditor.LJIIIZ().LJJJI(nLETrack);
                this.LIZIZ.LIZIZ = nLETrackSlot.getUUID();
            }
        });
        HashMap<String, C713820RsX> map = this.LJIIJ;
        String str = lyricStickerParams.LIZIZ;
        Intrinsics.checkNotNull(str);
        map.put(str, lyricStickerParams);
        String str2 = lyricStickerParams.LIZIZ;
        Intrinsics.checkNotNull(str2);
        return str2;
    }

    @Override // X.C0S11
    public final String LJJJJZ(final C0S1O textStickerParams) {
        Intrinsics.checkNotNullParameter(textStickerParams, "textStickerParams");
        this.LIZIZ.invoke(new AbstractC712450RqK(textStickerParams) { // from class: X.0RrW
            public final C0S1O LIZIZ;

            {
                Intrinsics.checkNotNullParameter(textStickerParams, "params");
                this.LIZIZ = textStickerParams;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" 0.init ");
                sb.append(textStickerParams);
                LJFF(StringBuilderCache.release(sb));
            }

            @Override // X.AbstractC712450RqK
            public final void LIZJ(NLEEditor nleEditor) {
                Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" 1.executeNLE ");
                sb.append(this.LIZIZ);
                LJFF(StringBuilderCache.release(sb));
                NLETrack nLETrack = new NLETrack();
                nLETrack.LJLIIL(NLETrackType.STICKER);
                nLETrack.setEnable(true);
                C712030Rpe.LJJIIZ(nLETrack, this.LIZIZ.LIZ.name());
                NLETrackSlot nLETrackSlot = new NLETrackSlot();
                nLETrackSlot.LJLIIL(new NLESegmentTextSticker());
                new C713200RrX(this.LIZIZ).LJII(nLETrackSlot);
                nLETrack.LJJJJ(nLETrackSlot);
                nleEditor.LJIIIZ().LJJJI(nLETrack);
                this.LIZIZ.LIZIZ = nLETrackSlot.getUUID();
            }
        });
        HashMap<String, C0S1O> map = this.LJIIJJI;
        String str = textStickerParams.LIZIZ;
        Intrinsics.checkNotNull(str);
        map.put(str, textStickerParams);
        String str2 = textStickerParams.LIZIZ;
        Intrinsics.checkNotNull(str2);
        return str2;
    }

    @Override // X.C0S11
    public final int LJI(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        final BaseStickerParams baseStickerParamsLJIJI = LJIJI(uuid);
        if (baseStickerParamsLJIJI != null) {
            this.LIZIZ.invoke(new AbstractC712450RqK(baseStickerParamsLJIJI) { // from class: X.0Rof
                public final BaseStickerParams LIZIZ;

                {
                    Intrinsics.checkNotNullParameter(baseStickerParamsLJIJI, "baseStickerParams");
                    this.LIZIZ = baseStickerParamsLJIJI;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" 0.init ");
                    sb.append(baseStickerParamsLJIJI);
                    LJFF(StringBuilderCache.release(sb));
                }

                @Override // X.AbstractC712450RqK
                public final void LIZJ(NLEEditor nleEditor) {
                    Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" 1.executeNLE ");
                    sb.append(this.LIZIZ);
                    LJFF(StringBuilderCache.release(sb));
                    NLEModel nLEModelLJIIIZ = nleEditor.LJIIIZ();
                    Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
                    String str = this.LIZIZ.LIZIZ;
                    Intrinsics.checkNotNull(str);
                    Pair<NLETrack, NLETrackSlot> pairLIZIZ = C1146840fqB.LIZIZ(nLEModelLJIIIZ, str);
                    if (pairLIZIZ != null) {
                        pairLIZIZ.getFirst().LJL(pairLIZIZ.getSecond());
                        if (pairLIZIZ.getFirst().LJJLIIIJLLLLLLLZ().size() <= 0) {
                            nleEditor.LJIIIZ().LJJLIIIJLLLLLLLZ(pairLIZIZ.getFirst());
                        }
                    }
                }
            });
            this.LJIIIIZZ.remove(uuid);
            this.LJIIIZ.remove(uuid);
            this.LJIIJ.remove(uuid);
            this.LJIIJJI.remove(uuid);
            this.LJIILIIL.remove(uuid);
            this.LJIIL.remove(uuid);
            return 0;
        }
        return -1;
    }

    @Override // X.C0S11
    public final List<String> LJIILJJIL(final List<C713810RsW> infoStickerParamsList) {
        Intrinsics.checkNotNullParameter(infoStickerParamsList, "infoStickerParamsList");
        this.LIZIZ.invoke(new AbstractC712450RqK(infoStickerParamsList) { // from class: X.0RrV
            public final List<C713810RsW> LIZIZ;

            {
                Intrinsics.checkNotNullParameter(infoStickerParamsList, "paramsList");
                this.LIZIZ = infoStickerParamsList;
                LJFF(" 0.init InfoStickerListAddBufferOperation");
            }

            public static NLETrack LJII(C713810RsW c713810RsW) {
                NLETrack nLETrack = new NLETrack();
                nLETrack.LJJIII(-2L);
                nLETrack.LJLIIL(NLETrackType.STICKER);
                nLETrack.setEnable(true);
                C712030Rpe.LJJIIZ(nLETrack, c713810RsW.LIZ.name());
                return nLETrack;
            }

            @Override // X.AbstractC712450RqK
            public final void LIZJ(NLEEditor nleEditor) {
                NLETrack nLETrackLJII;
                Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
                NLEModel nLEModelLJIIIZ = nleEditor.LJIIIZ();
                Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
                for (C713810RsW c713810RsW : this.LIZIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" 1.executeNLE ");
                    sb.append(c713810RsW);
                    LJFF(StringBuilderCache.release(sb));
                    c713810RsW.LJIILIIL = true;
                    if (c713810RsW.LJIILL) {
                        nLETrackLJII = nLEModelLJIIIZ.LJJJJI("StickerTrackType", c713810RsW.LIZ.name());
                        if (nLETrackLJII == null) {
                            nLETrackLJII = LJII(c713810RsW);
                            nLEModelLJIIIZ.LJJJI(nLETrackLJII);
                        }
                    } else {
                        nLETrackLJII = LJII(c713810RsW);
                        nLEModelLJIIIZ.LJJJI(nLETrackLJII);
                    }
                    NLETrackSlot nLETrackSlot = new NLETrackSlot();
                    NLESegmentInfoSticker nLESegmentInfoSticker = new NLESegmentInfoSticker();
                    nLESegmentInfoSticker.LJIIL();
                    nLETrackSlot.LJLIIL(nLESegmentInfoSticker);
                    String str = c713810RsW.LJIILJJIL;
                    if (str != null) {
                        C712030Rpe.LJJIIJZLJL(str, nLETrackSlot);
                    }
                    new C713160RrT(c713810RsW).LJII(nLETrackSlot);
                    nLETrackLJII.LJJJJ(nLETrackSlot);
                    c713810RsW.LIZIZ = nLETrackSlot.getUUID();
                }
            }
        });
        ArrayList arrayList = new ArrayList();
        for (C713810RsW c713810RsW : infoStickerParamsList) {
            String str = c713810RsW.LIZIZ;
            if (str != null) {
                this.LJIIIIZZ.put(str, c713810RsW);
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    @Override // X.C0S11
    public final String LJJIIJZLJL(final C713810RsW infoStickerParams) {
        Intrinsics.checkNotNullParameter(infoStickerParams, "infoStickerParams");
        infoStickerParams.LJIILIIL = true;
        this.LIZIZ.invoke(new AbstractC712450RqK(infoStickerParams) { // from class: X.0RrU
            public final C713810RsW LIZIZ;

            public final NLETrack LJII() {
                NLETrack nLETrack = new NLETrack();
                nLETrack.LJJIII(-2L);
                nLETrack.LJLIIL(NLETrackType.STICKER);
                nLETrack.setEnable(true);
                C712030Rpe.LJJIIZ(nLETrack, this.LIZIZ.LIZ.name());
                return nLETrack;
            }

            {
                Intrinsics.checkNotNullParameter(infoStickerParams, "params");
                this.LIZIZ = infoStickerParams;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" 0.init ");
                sb.append(infoStickerParams);
                LJFF(StringBuilderCache.release(sb));
            }

            @Override // X.AbstractC712450RqK
            public final void LIZJ(NLEEditor nleEditor) {
                NLETrack nLETrackLJII;
                NLETrack next;
                Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" 1.executeNLE ");
                sb.append(this.LIZIZ);
                LJFF(StringBuilderCache.release(sb));
                if (this.LIZIZ.LJIILL) {
                    ArrayList<NLETrack> arrayListLJJLIIIJL = nleEditor.LJIIIZ().LJJLIIIJL();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
                    Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            NLETrack nLETrack = next;
                            Intrinsics.checkNotNull(nLETrack);
                            if (Intrinsics.areEqual(C712030Rpe.LJIJI(nLETrack), this.LIZIZ.LIZ.name())) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    nLETrackLJII = next;
                    if (nLETrackLJII == null) {
                        nLETrackLJII = LJII();
                        nleEditor.LJIIIZ().LJJJI(nLETrackLJII);
                    }
                } else {
                    nLETrackLJII = LJII();
                    nleEditor.LJIIIZ().LJJJI(nLETrackLJII);
                }
                NLETrackSlot nLETrackSlot = new NLETrackSlot();
                NLESegmentInfoSticker nLESegmentInfoSticker = new NLESegmentInfoSticker();
                nLESegmentInfoSticker.LJIIL();
                nLETrackSlot.LJLIIL(nLESegmentInfoSticker);
                String str = this.LIZIZ.LJIILJJIL;
                if (str != null) {
                    C712030Rpe.LJJIIJZLJL(str, nLETrackSlot);
                }
                new C713160RrT(this.LIZIZ).LJII(nLETrackSlot);
                nLETrackLJII.LJJJJ(nLETrackSlot);
                this.LIZIZ.LIZIZ = nLETrackSlot.getUUID();
            }
        });
        HashMap<String, C713810RsW> map = this.LJIIIIZZ;
        String str = infoStickerParams.LIZIZ;
        Intrinsics.checkNotNull(str);
        map.put(str, infoStickerParams);
        String str2 = infoStickerParams.LIZIZ;
        Intrinsics.checkNotNull(str2);
        return str2;
    }

    @Override // X.C0S11
    public final String LJJIJLIJ(C713810RsW infoStickerParams) {
        Intrinsics.checkNotNullParameter(infoStickerParams, "infoStickerParams");
        this.LIZIZ.invoke(new C713730RsO(infoStickerParams, this.LJII));
        HashMap<String, C713810RsW> map = this.LJIIIIZZ;
        String str = infoStickerParams.LIZIZ;
        Intrinsics.checkNotNull(str);
        map.put(str, infoStickerParams);
        String str2 = infoStickerParams.LIZIZ;
        Intrinsics.checkNotNull(str2);
        return str2;
    }

    @Override // X.C0S11
    public final String LJJJIL(final C713840RsZ imageStickerParams) {
        Intrinsics.checkNotNullParameter(imageStickerParams, "imageStickerParams");
        Function1<AbstractC712450RqK, Unit> function1 = this.LIZIZ;
        final Boolean bool = this.LJII;
        function1.invoke(new AbstractC712450RqK(imageStickerParams, bool) { // from class: X.0RsL
            public final C713840RsZ LIZIZ;
            public final Boolean LIZJ;

            @Override // X.AbstractC712450RqK
            public final void LIZJ(NLEEditor nleEditor) {
                Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" 1.executeNLE ");
                sb.append(this.LIZIZ);
                LJFF(StringBuilderCache.release(sb));
                NLETrack nLETrack = new NLETrack();
                nLETrack.LJLIIL(NLETrackType.STICKER);
                nLETrack.setEnable(true);
                C712030Rpe.LJJIIZ(nLETrack, this.LIZIZ.LIZ.name());
                nLETrack.setExtra("follow_max", String.valueOf(Intrinsics.areEqual(this.LIZJ, Boolean.TRUE)));
                if (C710020RmP.LIZ(nLETrack)) {
                    nLETrack.setRewind(nleEditor.LJIIIZ().getRewind());
                }
                NLETrackSlot nLETrackSlot = new NLETrackSlot();
                NLESegmentImageSticker nLESegmentImageSticker = new NLESegmentImageSticker();
                NLEResourceNode nLEResourceNode = new NLEResourceNode();
                nLEResourceNode.LJIILJJIL(this.LIZIZ.LJIIJJI);
                nLEResourceNode.LJIJ(NLEResType.IMAGE_STICKER);
                nLESegmentImageSticker.LJIIJJI(nLEResourceNode);
                nLETrackSlot.LJLIIL(nLESegmentImageSticker);
                nLETrackSlot.LJJIJIIJIL(this.LIZIZ.LJIIL);
                nLETrackSlot.LJJIJIIJI(this.LIZIZ.LJIILIIL);
                new C713690RsK(this.LIZIZ).LJII(nLETrackSlot);
                nLETrack.LJJJJ(nLETrackSlot);
                nleEditor.LJIIIZ().LJJJI(nLETrack);
                this.LIZIZ.LIZIZ = nLETrackSlot.getUUID();
            }

            {
                Intrinsics.checkNotNullParameter(imageStickerParams, "params");
                this.LIZIZ = imageStickerParams;
                this.LIZJ = bool;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" 0.init ");
                sb.append(imageStickerParams);
                LJFF(StringBuilderCache.release(sb));
            }
        });
        HashMap<String, C713840RsZ> map = this.LJIIIZ;
        String str = imageStickerParams.LIZIZ;
        Intrinsics.checkNotNull(str);
        map.put(str, imageStickerParams);
        String str2 = imageStickerParams.LIZIZ;
        Intrinsics.checkNotNull(str2);
        return str2;
    }

    @Override // X.C0S11
    public final BaseStickerParams LJIJI(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        C713810RsW c713810RsW = this.LJIIIIZZ.get(uuid);
        if (c713810RsW != null) {
            return c713810RsW;
        }
        C713840RsZ c713840RsZ = this.LJIIIZ.get(uuid);
        if (c713840RsZ != null) {
            return c713840RsZ;
        }
        C713820RsX c713820RsX = this.LJIIJ.get(uuid);
        if (c713820RsX != null) {
            return c713820RsX;
        }
        C0S1O c0s1o = this.LJIIJJI.get(uuid);
        if (c0s1o != null) {
            return c0s1o;
        }
        C713220RrZ c713220RrZ = this.LJIILIIL.get(uuid);
        if (c713220RrZ != null) {
            return c713220RrZ;
        }
        C713240Rrb c713240Rrb = this.LJIIL.get(uuid);
        if (c713240Rrb != null) {
            return c713240Rrb;
        }
        return null;
    }

    @Override // X.C0S11
    public final void LJIJJLI(BaseStickerParams stickerParams) {
        Intrinsics.checkNotNullParameter(stickerParams, "stickerParams");
        if (stickerParams instanceof C713820RsX) {
            this.LIZIZ.invoke(new C713740RsP((C713820RsX) stickerParams));
            return;
        }
        if (stickerParams instanceof C713810RsW) {
            this.LIZIZ.invoke(new C713160RrT((C713810RsW) stickerParams));
            return;
        }
        if (stickerParams instanceof C713840RsZ) {
            this.LIZIZ.invoke(new C713690RsK((C713840RsZ) stickerParams));
            return;
        }
        if (stickerParams instanceof C713240Rrb) {
            final C713240Rrb c713240Rrb = (C713240Rrb) stickerParams;
            this.LIZIZ.invoke(new AbstractC712450RqK(c713240Rrb) { // from class: X.0Roi
                public final C713240Rrb LIZIZ;

                {
                    Intrinsics.checkNotNullParameter(c713240Rrb, "params");
                    this.LIZIZ = c713240Rrb;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" 0.init ");
                    sb.append(c713240Rrb);
                    LJFF(StringBuilderCache.release(sb));
                }

                @Override // X.AbstractC712450RqK
                public final void LIZJ(NLEEditor nleEditor) {
                    Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" 1.executeNLE ");
                    sb.append(this.LIZIZ);
                    LJFF(StringBuilderCache.release(sb));
                    String str = this.LIZIZ.LIZIZ;
                    if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                        NLEModel nLEModelLJIIIZ = nleEditor.LJIIIZ();
                        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
                        String str2 = this.LIZIZ.LIZIZ;
                        Intrinsics.checkNotNull(str2);
                        NLETrackSlot nLETrackSlotLIZ = C1146840fqB.LIZ(nLEModelLJIIIZ, str2);
                        if (nLETrackSlotLIZ != null) {
                            new C713760RsR(this.LIZIZ).LJII(nLETrackSlotLIZ);
                        }
                    }
                }
            });
        } else if (stickerParams instanceof C0S1O) {
            this.LIZIZ.invoke(new C713200RrX((C0S1O) stickerParams));
        } else if (stickerParams instanceof C713220RrZ) {
            this.LIZIZ.invoke(new C713720RsN((C713220RrZ) stickerParams));
        } else {
            this.LIZIZ.invoke(new C713760RsR(stickerParams));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC710030RmQ
    public final void LJJJLL(NLEEditor editor) {
        String strLJ;
        String strLJ2;
        NLEResourceNode nLEResourceNodeLJIIJ;
        Intrinsics.checkNotNullParameter(editor, "editor");
        AbstractC711930RpU<LinkedList<BaseStickerParams>> abstractC711930RpU = new AbstractC711930RpU<LinkedList<BaseStickerParams>>() { // from class: X.0RsT
            public static void LIZIZ(BaseStickerParams baseStickerParams, NLETrackSlot nLETrackSlot) {
                baseStickerParams.LIZJ = nLETrackSlot.LIZJ();
                long j = 1000;
                baseStickerParams.LIZLLL = nLETrackSlot.LJIIJJI() / j;
                long jLIZIZ = -2;
                if (nLETrackSlot.LIZIZ() != -2) {
                    jLIZIZ = nLETrackSlot.LIZIZ() / j;
                }
                baseStickerParams.LJ = jLIZIZ;
                baseStickerParams.LJFF = C713790RsU.LIZIZ(nLETrackSlot.LJIIL());
                baseStickerParams.LJI = C713790RsU.LIZJ(nLETrackSlot.LJIILIIL());
                baseStickerParams.LJII = nLETrackSlot.LJIIIZ();
                baseStickerParams.LJIIIZ = nLETrackSlot.LJIIJ();
                NLESegmentSticker nLESegmentStickerLIZ = NLESegmentSticker.LIZ(nLETrackSlot.LJJLIIIJILLIZJL());
                if (nLESegmentStickerLIZ != null) {
                    baseStickerParams.LJIIIIZZ = nLESegmentStickerLIZ.getAlpha();
                    if (nLESegmentStickerLIZ.LIZIZ() == null) {
                        baseStickerParams.LJIIJ = null;
                    } else {
                        NLEStyStickerAnim nLEStyStickerAnimLIZIZ = nLESegmentStickerLIZ.LIZIZ();
                        if (nLEStyStickerAnimLIZIZ != null) {
                            if (baseStickerParams.LJIIJ == null) {
                                baseStickerParams.LJIIJ = new C713770RsS();
                            }
                            C713770RsS c713770RsS = baseStickerParams.LJIIJ;
                            if (c713770RsS != null) {
                                c713770RsS.LIZJ = Integer.valueOf(nLEStyStickerAnimLIZIZ.LIZJ() / 1000);
                                c713770RsS.LJ = Integer.valueOf(nLEStyStickerAnimLIZIZ.LJFF() / 1000);
                                c713770RsS.LIZ = nLEStyStickerAnimLIZIZ.LIZLLL();
                                NLEResourceNode nLEResourceNodeLIZIZ = nLEStyStickerAnimLIZIZ.LIZIZ();
                                if (nLEResourceNodeLIZIZ != null) {
                                    c713770RsS.LIZIZ = nLEResourceNodeLIZIZ.LJ();
                                }
                                NLEResourceNode nLEResourceNodeLJ = nLEStyStickerAnimLIZIZ.LJ();
                                if (nLEResourceNodeLJ != null) {
                                    c713770RsS.LIZLLL = nLEResourceNodeLJ.LJ();
                                }
                            }
                        }
                    }
                }
                baseStickerParams.LIZIZ = nLETrackSlot.getUUID();
            }
        };
        abstractC711930RpU.LIZ("fetchFromNLE:");
        LinkedList linkedList = new LinkedList();
        ArrayList<NLETrack> arrayListLJJLIIIJL = editor.LJIIIZ().LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            NLETrack nLETrack = next;
            Intrinsics.checkNotNull(nLETrack);
            if (true ^ TextUtils.isEmpty(C712030Rpe.LJIJI(nLETrack))) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            NLETrack nLETrack2 = (NLETrack) it2.next();
            Intrinsics.checkNotNull(nLETrack2);
            String strLJIJI = C712030Rpe.LJIJI(nLETrack2);
            Intrinsics.checkNotNull(strLJIJI);
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrack2.LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ.iterator();
            while (it3.hasNext()) {
                NLETrackSlot next2 = it3.next();
                NLESegmentInfoSticker nLESegmentInfoStickerLJIIIZ = NLESegmentInfoSticker.LJIIIZ(next2.LJJLIIIJILLIZJL());
                if (nLESegmentInfoStickerLJIIIZ != null) {
                    BaseStickerParams.Type typeValueOf = BaseStickerParams.Type.valueOf(strLJIJI);
                    Intrinsics.checkNotNull(next2);
                    C713810RsW c713810RsW = new C713810RsW(typeValueOf);
                    if (nLESegmentInfoStickerLJIIIZ.LJIIJ()) {
                        c713810RsW.LJIILIIL = true;
                    } else {
                        c713810RsW.LJIIJJI = nLESegmentInfoStickerLJIIIZ.LJIIJJI().LJ();
                    }
                    c713810RsW.LJIILJJIL = C712030Rpe.LJIJ(next2);
                    NLEResourceNode nLEResourceNodeLJJLIIIJJIZ = next2.LJJLIIIJJIZ();
                    if (nLEResourceNodeLJJLIIIJJIZ != null && (strLJ = nLEResourceNodeLJJLIIIJJIZ.LJ()) != null) {
                        c713810RsW.LJIILLIIL = strLJ;
                    }
                    C713780RsT.LIZIZ(c713810RsW, next2);
                    linkedList.add(c713810RsW);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("infoStickerParams ");
                    sb.append(c713810RsW);
                    abstractC711930RpU.LIZ(StringBuilderCache.release(sb));
                } else {
                    NLESegmentImageSticker nLESegmentImageStickerLJIIIZ = NLESegmentImageSticker.LJIIIZ(next2.LJJLIIIJILLIZJL());
                    if (nLESegmentImageStickerLJIIIZ != null) {
                        Intrinsics.checkNotNull(next2);
                        C713840RsZ c713840RsZ = new C713840RsZ(0);
                        c713840RsZ.LJIIJJI = nLESegmentImageStickerLJIIIZ.LJIIJ().LJ();
                        c713840RsZ.LJIIL = next2.LJIIIIZZ();
                        c713840RsZ.LJIILIIL = next2.LJII();
                        NLEResourceNode nLEResourceNodeLJJLIIIJJIZ2 = next2.LJJLIIIJJIZ();
                        if (nLEResourceNodeLJJLIIIJJIZ2 != null && (strLJ2 = nLEResourceNodeLJJLIIIJJIZ2.LJ()) != null) {
                            c713840RsZ.LJIILJJIL = strLJ2;
                        }
                        C713780RsT.LIZIZ(c713840RsZ, next2);
                        linkedList.add(c713840RsZ);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("imageStickerParams ");
                        sb2.append(c713840RsZ);
                        abstractC711930RpU.LIZ(StringBuilderCache.release(sb2));
                    } else {
                        NLESegmentSubtitleSticker nLESegmentSubtitleStickerLJIIIZ = NLESegmentSubtitleSticker.LJIIIZ(next2.LJJLIIIJILLIZJL());
                        String[] strArr = null;
                        if (nLESegmentSubtitleStickerLJIIIZ != null) {
                            Intrinsics.checkNotNull(next2);
                            if (!nLESegmentSubtitleStickerLJIIIZ.LJ().isEmpty()) {
                                ArrayList<String> arrayListLJ = nLESegmentSubtitleStickerLJIIIZ.LJ();
                                Intrinsics.checkNotNullExpressionValue(arrayListLJ, "getInfoStringList(...)");
                                strArr = (String[]) arrayListLJ.toArray(new String[0]);
                            }
                            C713820RsX c713820RsX = new C713820RsX(strArr, 1);
                            c713820RsX.LJIIJJI = nLESegmentSubtitleStickerLJIIIZ.LJIIJJI().LJ();
                            c713820RsX.LJIILIIL = C712030Rpe.LJIJ(next2);
                            NLEResourceNode nLEResourceNodeLJIIL = nLESegmentSubtitleStickerLJIIIZ.LJIIL();
                            if (nLEResourceNodeLJIIL != null) {
                                c713820RsX.LJIILJJIL = nLEResourceNodeLJIIL.LJ();
                            }
                            NLEStyText nLEStyTextLJIILIIL = nLESegmentSubtitleStickerLJIIIZ.LJIILIIL();
                            if (nLEStyTextLJIILIIL != null && (nLEResourceNodeLJIIJ = nLEStyTextLJIILIIL.LJIIJ()) != null) {
                                c713820RsX.LJIILLIIL = nLEResourceNodeLJIIJ.LJ();
                            }
                            NLEStyText nLEStyTextLJIILIIL2 = nLESegmentSubtitleStickerLJIIIZ.LJIILIIL();
                            if (nLEStyTextLJIILIIL2 != null) {
                                c713820RsX.LJIIZILJ = Integer.valueOf((int) nLEStyTextLJIILIIL2.LJIJ());
                            }
                            c713820RsX.LJIJ = nLESegmentSubtitleStickerLJIIIZ.LJIIJ();
                            long j = 1000;
                            c713820RsX.LJIJJ = nLESegmentSubtitleStickerLJIIIZ.getTimeClipStart() / j;
                            long timeClipEnd = -2;
                            if (nLESegmentSubtitleStickerLJIIIZ.getTimeClipEnd() != -2) {
                                timeClipEnd = nLESegmentSubtitleStickerLJIIIZ.getTimeClipEnd() / j;
                            }
                            c713820RsX.LJIJJLI = timeClipEnd;
                            NLEStyStickerAnim nLEStyStickerAnimLIZIZ = nLESegmentSubtitleStickerLJIIIZ.LIZIZ();
                            if (nLEStyStickerAnimLIZIZ != null) {
                                c713820RsX.LJIJI = nLEStyStickerAnimLIZIZ.LIZLLL();
                            }
                            C713780RsT.LIZIZ(c713820RsX, next2);
                            linkedList.add(c713820RsX);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("lyricStickerParams ");
                            sb3.append(c713820RsX);
                            abstractC711930RpU.LIZ(StringBuilderCache.release(sb3));
                        } else {
                            NLESegmentTextSticker nLESegmentTextStickerLJIIIZ = NLESegmentTextSticker.LJIIIZ(next2.LJJLIIIJILLIZJL());
                            if (nLESegmentTextStickerLJIIIZ != null) {
                                Intrinsics.checkNotNull(next2);
                                C0S1O c0s1o = new C0S1O(null);
                                c0s1o.LJIIJJI = nLESegmentTextStickerLJIIIZ.LJIILL();
                                NLEStyText nLEStyTextLJIIJJI = nLESegmentTextStickerLJIIIZ.LJIIJJI();
                                if (nLEStyTextLJIIJJI != null) {
                                    c0s1o.LIZ((int) nLEStyTextLJIIJJI.LJIJ());
                                }
                                C713780RsT.LIZIZ(c0s1o, next2);
                                linkedList.add(c0s1o);
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("textStickerParams ");
                                sb4.append(c0s1o);
                                abstractC711930RpU.LIZ(StringBuilderCache.release(sb4));
                            } else {
                                NLESegmentTextTemplate nLESegmentTextTemplateLIZJ = NLESegmentTextTemplate.LIZJ(next2.LJJLIIIJILLIZJL());
                                if (nLESegmentTextTemplateLIZJ != null) {
                                    Intrinsics.checkNotNull(next2);
                                    C713220RrZ c713220RrZ = new C713220RrZ(nLESegmentTextTemplateLIZJ.LIZLLL().LJ());
                                    if (nLESegmentTextTemplateLIZJ.LJFF().size() > 0) {
                                        c713220RrZ.LJIIL = nLESegmentTextTemplateLIZJ.LJFF().get(0).LIZIZ();
                                    } else {
                                        c713220RrZ.LJIIL = "";
                                    }
                                    C713780RsT.LIZIZ(c713220RrZ, next2);
                                    linkedList.add(c713220RrZ);
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("textTemplateParams ");
                                    sb5.append(c713220RrZ);
                                    abstractC711930RpU.LIZ(StringBuilderCache.release(sb5));
                                }
                            }
                        }
                    }
                }
            }
        }
        Iterator it4 = linkedList.iterator();
        Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
        while (it4.hasNext()) {
            Object next3 = it4.next();
            Intrinsics.checkNotNullExpressionValue(next3, "next(...)");
            BaseStickerParams baseStickerParams = (BaseStickerParams) next3;
            if (baseStickerParams instanceof C713810RsW) {
                HashMap<String, C713810RsW> map = this.LJIIIIZZ;
                String str = baseStickerParams.LIZIZ;
                Intrinsics.checkNotNull(str);
                map.put(str, baseStickerParams);
            } else if (baseStickerParams instanceof C713840RsZ) {
                HashMap<String, C713840RsZ> map2 = this.LJIIIZ;
                String str2 = baseStickerParams.LIZIZ;
                Intrinsics.checkNotNull(str2);
                map2.put(str2, baseStickerParams);
            } else if (baseStickerParams instanceof C713820RsX) {
                HashMap<String, C713820RsX> map3 = this.LJIIJ;
                String str3 = baseStickerParams.LIZIZ;
                Intrinsics.checkNotNull(str3);
                map3.put(str3, baseStickerParams);
            } else if (baseStickerParams instanceof C0S1O) {
                HashMap<String, C0S1O> map4 = this.LJIIJJI;
                String str4 = baseStickerParams.LIZIZ;
                Intrinsics.checkNotNull(str4);
                map4.put(str4, baseStickerParams);
            } else if (baseStickerParams instanceof C713220RrZ) {
                HashMap<String, C713220RrZ> map5 = this.LJIILIIL;
                String str5 = baseStickerParams.LIZIZ;
                Intrinsics.checkNotNull(str5);
                map5.put(str5, baseStickerParams);
            }
        }
    }

    @Override // X.C0S11
    public final void LJIIIZ(float f, List uuids) {
        Intrinsics.checkNotNullParameter(uuids, "uuids");
        LJJJJZI(uuids, f, false);
    }

    @Override // X.C0S11
    public final void LJJJ(final String str, final List uuids) {
        Intrinsics.checkNotNullParameter(uuids, "uuids");
        this.LIZIZ.invoke(new AbstractC712450RqK(uuids, str) { // from class: X.0RmS
            public final List<String> LIZIZ;
            public final String LIZJ;
            public final boolean LIZLLL;
            public final String LJ;
            public final String LJFF;
            public final String LJI;

            @Override // X.AbstractC712450RqK
            public final void LIZJ(NLEEditor nleEditor) {
                Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
                NLEModel nLEModelLJIIIZ = nleEditor.LJIIIZ();
                ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModelLJIIIZ.LJJLIIIJL();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
                ArrayList arrayList = new ArrayList();
                Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
                while (it.hasNext()) {
                    NLETrack next = it.next();
                    NLETrack nLETrack = next;
                    Intrinsics.checkNotNull(nLETrack);
                    if (true ^ TextUtils.isEmpty(C712030Rpe.LJIJI(nLETrack))) {
                        arrayList.add(next);
                    }
                }
                Iterator it2 = arrayList.iterator();
                boolean z = false;
                while (it2.hasNext()) {
                    NLETrack nLETrack2 = (NLETrack) it2.next();
                    ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrack2.LJJLIIIJLLLLLLLZ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                    Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                    while (it3.hasNext()) {
                        NLETrackSlot next2 = it3.next();
                        if (this.LIZIZ.contains(next2.getUUID())) {
                            nLETrack2.LJL(next2);
                            if (nLETrack2.LJJLIIIJLLLLLLLZ().size() <= 0) {
                                nLEModelLJIIIZ.LJJLIIIJLLLLLLLZ(nLETrack2);
                            }
                            z = true;
                        }
                    }
                }
                if (this.LIZLLL && z) {
                    NLEModel nLEModelLJIIIZ2 = nleEditor.LJIIIZ();
                    Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ2, "getModel(...)");
                    nLEModelLJIIIZ2.setTransientExtra(this.LJ, this.LJFF);
                    String str2 = this.LIZJ;
                    if (str2 != null) {
                        nLEModelLJIIIZ2.setTransientExtra(this.LJI, str2);
                    }
                }
            }

            {
                Intrinsics.checkNotNullParameter(uuids, "uuids");
                this.LIZIZ = uuids;
                this.LIZJ = str;
                this.LIZLLL = true;
                String strNLEInstantMode_Key_get = NLEEditorJniJNI.NLEInstantMode_Key_get();
                Intrinsics.checkNotNullExpressionValue(strNLEInstantMode_Key_get, "getKey(...)");
                this.LJ = strNLEInstantMode_Key_get;
                String strNLEInstantMode_InstantStickerRemove_get = NLEEditorJniJNI.NLEInstantMode_InstantStickerRemove_get();
                Intrinsics.checkNotNullExpressionValue(strNLEInstantMode_InstantStickerRemove_get, "getInstantStickerRemove(...)");
                this.LJFF = strNLEInstantMode_InstantStickerRemove_get;
                String strNLEInstantMode_PivotalStickerUUID_get = NLEEditorJniJNI.NLEInstantMode_PivotalStickerUUID_get();
                Intrinsics.checkNotNullExpressionValue(strNLEInstantMode_PivotalStickerUUID_get, "getPivotalStickerUUID(...)");
                this.LJI = strNLEInstantMode_PivotalStickerUUID_get;
            }
        });
        Iterator it = uuids.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (LJIJI(str2) != null) {
                this.LJIIIIZZ.remove(str2);
            }
        }
    }

    @Override // X.C0S11
    public final void LJJIJ(float f, String uuid) {
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Float f2 = (Float) ((HashMap) this.LJ.getValue()).get(uuid);
        float fFloatValue4 = -2.0f;
        if (f2 != null) {
            fFloatValue = f2.floatValue();
        } else {
            fFloatValue = -2.0f;
        }
        Float f3 = (Float) ((HashMap) this.LJFF.getValue()).get(uuid);
        if (f3 != null) {
            fFloatValue2 = f3.floatValue();
        } else {
            fFloatValue2 = -2.0f;
        }
        Float f4 = (Float) ((HashMap) this.LIZJ.getValue()).get(uuid);
        if (f4 != null) {
            fFloatValue3 = f4.floatValue();
        } else {
            fFloatValue3 = -2.0f;
        }
        Float f5 = (Float) ((HashMap) this.LJI.getValue()).get(uuid);
        if (f5 != null) {
            fFloatValue4 = f5.floatValue();
        }
        ((HashMap) this.LIZLLL.getValue()).put(uuid, Float.valueOf(f));
        INLEMediaSession nleSession = this.LIZ;
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        nleSession.LIZJ().LJJLIIIJLLLLLLLZ(uuid, fFloatValue, fFloatValue2, f, fFloatValue3, fFloatValue4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NLEStickerManagerImpl(INLEMediaSession nleSession, Function1<? super AbstractC712450RqK, Unit> handleOperation) {
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        Intrinsics.checkNotNullParameter(handleOperation, "handleOperation");
        this.LIZ = nleSession;
        this.LIZIZ = handleOperation;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(107));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(106));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(108));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(109));
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(105));
        this.LJII = Boolean.FALSE;
        this.LJIIIIZZ = new HashMap<>();
        this.LJIIIZ = new HashMap<>();
        this.LJIIJ = new HashMap<>();
        this.LJIIJJI = new HashMap<>();
        this.LJIIL = new HashMap<>();
        this.LJIILIIL = new HashMap<>();
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 14));
    }

    @Override // X.C0S11
    public final void LJIIL(List<String> uuids, Float f, Float f2) {
        Intrinsics.checkNotNullParameter(uuids, "uuids");
        LJJLIIIJL(uuids, f, f2, false);
    }

    @Override // X.C0S11
    public final void LJIIJJI(final String uuid, final Float f, final Float f2) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.LIZIZ.invoke(new AbstractC712450RqK(uuid, f, f2) { // from class: X.0Rog
            public final String LIZIZ;
            public final Float LIZJ;
            public final Float LIZLLL;

            @Override // X.AbstractC712450RqK
            public final void LIZJ(NLEEditor nleEditor) {
                Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
                NLEModel nLEModelLJIIIZ = nleEditor.LJIIIZ();
                Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
                NLETrackSlot nLETrackSlotLIZ = C1146840fqB.LIZ(nLEModelLJIIIZ, this.LIZIZ);
                if (nLETrackSlotLIZ != null) {
                    Float f3 = this.LIZJ;
                    if (f3 != null) {
                        nLETrackSlotLIZ.LJJIL((f3.floatValue() - 0.5f) * 2);
                    }
                    Float f4 = this.LIZLLL;
                    if (f4 != null) {
                        nLETrackSlotLIZ.LJJIZ(C713790RsU.LIZ(f4.floatValue()));
                    }
                }
            }

            {
                Intrinsics.checkNotNullParameter(uuid, "uuid");
                this.LIZIZ = uuid;
                this.LIZJ = f;
                this.LIZLLL = f2;
            }
        });
        BaseStickerParams baseStickerParamsLJIJI = LJIJI(uuid);
        if (baseStickerParamsLJIJI != null) {
            if (f != null) {
                baseStickerParamsLJIJI.LJFF = f.floatValue();
            }
            if (f2 != null) {
                baseStickerParamsLJIJI.LJI = f2.floatValue();
            }
        }
    }

    @Override // X.C0S11
    public final void LJJJJZI(final List<String> uuids, final float f, final boolean z) {
        Intrinsics.checkNotNullParameter(uuids, "uuids");
        this.LIZIZ.invoke(new AbstractC712450RqK(uuids, f, z) { // from class: X.0RmT
            public final List<String> LIZIZ;
            public final float LIZJ;
            public final boolean LIZLLL;
            public final String LJ;
            public final String LJFF;

            @Override // X.AbstractC712450RqK
            public final void LIZJ(NLEEditor nleEditor) {
                Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
                ArrayList<NLETrack> arrayListLJJLIIIJL = nleEditor.LJIIIZ().LJJLIIIJL();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
                ArrayList arrayList = new ArrayList();
                Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
                while (it.hasNext()) {
                    NLETrack next = it.next();
                    NLETrack nLETrack = next;
                    Intrinsics.checkNotNull(nLETrack);
                    if (true ^ TextUtils.isEmpty(C712030Rpe.LJIJI(nLETrack))) {
                        arrayList.add(next);
                    }
                }
                Iterator it2 = arrayList.iterator();
                boolean z2 = false;
                while (it2.hasNext()) {
                    ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ((NLETrack) it2.next()).LJJLIIIJLLLLLLLZ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                    Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                    while (it3.hasNext()) {
                        NLETrackSlot next2 = it3.next();
                        if (this.LIZIZ.contains(next2.getUUID())) {
                            next2.LJJIJL(this.LIZJ);
                            if (this.LIZLLL) {
                                Intrinsics.checkNotNull(next2);
                                next2.setTransientExtra(this.LJ, this.LJFF);
                            }
                            z2 = true;
                        }
                    }
                }
                if (this.LIZLLL && z2) {
                    NLEModel nLEModelLJIIIZ = nleEditor.LJIIIZ();
                    Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
                    nLEModelLJIIIZ.setTransientExtra(this.LJ, this.LJFF);
                }
            }

            {
                Intrinsics.checkNotNullParameter(uuids, "uuids");
                this.LIZIZ = uuids;
                this.LIZJ = f;
                this.LIZLLL = z;
                String strNLEInstantMode_Key_get = NLEEditorJniJNI.NLEInstantMode_Key_get();
                Intrinsics.checkNotNullExpressionValue(strNLEInstantMode_Key_get, "getKey(...)");
                this.LJ = strNLEInstantMode_Key_get;
                String strNLEInstantMode_InstantStickerScale_get = NLEEditorJniJNI.NLEInstantMode_InstantStickerScale_get();
                Intrinsics.checkNotNullExpressionValue(strNLEInstantMode_InstantStickerScale_get, "getInstantStickerScale(...)");
                this.LJFF = strNLEInstantMode_InstantStickerScale_get;
            }
        });
        Iterator<String> it = uuids.iterator();
        while (it.hasNext()) {
            BaseStickerParams baseStickerParamsLJIJI = LJIJI(it.next());
            if (baseStickerParamsLJIJI != null) {
                baseStickerParamsLJIJI.LJIIIZ = f;
            }
        }
    }

    @Override // X.C0S11
    public final void LJJLIIIJL(final List<String> uuids, final Float f, final Float f2, final boolean z) {
        Intrinsics.checkNotNullParameter(uuids, "uuids");
        this.LIZIZ.invoke(new AbstractC712450RqK(uuids, f, f2, z) { // from class: X.0RmU
            public final List<String> LIZIZ;
            public final Float LIZJ;
            public final Float LIZLLL;
            public final boolean LJ;
            public final String LJFF;
            public final String LJI;

            @Override // X.AbstractC712450RqK
            public final void LIZJ(NLEEditor nleEditor) {
                Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
                ArrayList<NLETrack> arrayListLJJLIIIJL = nleEditor.LJIIIZ().LJJLIIIJL();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
                ArrayList arrayList = new ArrayList();
                Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
                while (it.hasNext()) {
                    NLETrack next = it.next();
                    NLETrack nLETrack = next;
                    Intrinsics.checkNotNull(nLETrack);
                    if (true ^ TextUtils.isEmpty(C712030Rpe.LJIJI(nLETrack))) {
                        arrayList.add(next);
                    }
                }
                Iterator it2 = arrayList.iterator();
                boolean z2 = false;
                while (it2.hasNext()) {
                    ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ((NLETrack) it2.next()).LJJLIIIJLLLLLLLZ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                    Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                    while (it3.hasNext()) {
                        NLETrackSlot next2 = it3.next();
                        if (this.LIZIZ.contains(next2.getUUID())) {
                            Float f3 = this.LIZJ;
                            if (f3 != null) {
                                next2.LJJIL((f3.floatValue() - 0.5f) * 2);
                            }
                            Float f4 = this.LIZLLL;
                            if (f4 != null) {
                                next2.LJJIZ(C713790RsU.LIZ(f4.floatValue()));
                            }
                            if (this.LJ) {
                                Intrinsics.checkNotNull(next2);
                                next2.setTransientExtra(this.LJFF, this.LJI);
                            }
                            z2 = true;
                        }
                    }
                }
                if (this.LJ && z2) {
                    NLEModel nLEModelLJIIIZ = nleEditor.LJIIIZ();
                    Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
                    nLEModelLJIIIZ.setTransientExtra(this.LJFF, this.LJI);
                }
            }

            {
                Intrinsics.checkNotNullParameter(uuids, "uuids");
                this.LIZIZ = uuids;
                this.LIZJ = f;
                this.LIZLLL = f2;
                this.LJ = z;
                String strNLEInstantMode_Key_get = NLEEditorJniJNI.NLEInstantMode_Key_get();
                Intrinsics.checkNotNullExpressionValue(strNLEInstantMode_Key_get, "getKey(...)");
                this.LJFF = strNLEInstantMode_Key_get;
                String strNLEInstantMode_InstantStickerTransform_get = NLEEditorJniJNI.NLEInstantMode_InstantStickerTransform_get();
                Intrinsics.checkNotNullExpressionValue(strNLEInstantMode_InstantStickerTransform_get, "getInstantStickerTransform(...)");
                this.LJI = strNLEInstantMode_InstantStickerTransform_get;
            }
        });
        Iterator it = ((ArrayList) uuids).iterator();
        while (it.hasNext()) {
            BaseStickerParams baseStickerParamsLJIJI = LJIJI((String) it.next());
            if (baseStickerParamsLJIJI != null) {
                if (f != null) {
                    baseStickerParamsLJIJI.LJFF = f.floatValue();
                }
                if (f2 != null) {
                    baseStickerParamsLJIJI.LJI = f2.floatValue();
                }
            }
        }
    }
}

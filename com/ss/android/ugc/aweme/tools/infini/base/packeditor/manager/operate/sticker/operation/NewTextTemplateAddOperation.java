package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.operation;

import X.C712020Rpd;
import X.C713930Rsi;
import X.C713940Rsj;
import X.C713970Rsm;
import androidx.collection.RenamedArrayMap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEEditorJniJNI;
import com.bytedance.ies.nle.editor_jni.NLEError;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLERichText;
import com.bytedance.ies.nle.editor_jni.NLERichTextStyle;
import com.bytedance.ies.nle.editor_jni.NLESegmentNewTextTemplate;
import com.bytedance.ies.nle.editor_jni.NLEStickerClip;
import com.bytedance.ies.nle.editor_jni.NLEStyNewText;
import com.bytedance.ies.nle.editor_jni.NLETextClip;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.TextTemplateParams;
import com.xiaomi.mipush.sdk.Constants;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes10.dex */
public final class NewTextTemplateAddOperation extends BaseOperation {
    public final TextTemplateParams LIZLLL;

    public NewTextTemplateAddOperation(TextTemplateParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZLLL = params;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(params);
        LJFF(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        boolean z;
        String string;
        String string2;
        String str;
        ArrayList<NLEStickerClip> arrayListLIZLLL;
        ArrayList<NLERichTextStyle> arrayListLIZJ;
        String string3;
        String string4;
        String string5;
        String str2;
        C713930Rsi c713930Rsi;
        ArrayList<NLERichTextStyle> arrayListLIZJ2;
        boolean z2;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        ArrayList<NLERichTextStyle> arrayListLIZJ3;
        boolean z3;
        NLEResType nLEResTypeLJIIIIZZ;
        NLEResourceNode nLEResourceNodeLJ;
        int length;
        NLERichTextStyle nLERichTextStyle;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 1.executeNLE ");
        sb.append(this.LIZLLL);
        LJFF(StringBuilderCache.release(sb));
        NLETrack nLETrack = new NLETrack();
        nLETrack.LJLIIL(NLETrackType.STICKER);
        nLETrack.setEnable(true);
        C712020Rpd.LJIL(nLETrack, this.LIZLLL.getType().name());
        C712020Rpd.LJIJJ(nLETrack, this.LIZLLL.getPresetUUIDs());
        try {
            NLETrackSlot nLETrackSlot = new NLETrackSlot();
            String str3 = this.LIZLLL.f13186t;
            if (str3 == null || str3.length() <= 0) {
                z = false;
            } else {
                z = true;
            }
            Throwable th = null;
            if (z) {
                string = this.LIZLLL.f13186t;
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.LIZLLL.a);
                sb2.append("/content.json");
                FileReader fileReader = new FileReader(StringBuilderCache.release(sb2));
                try {
                    string = new JsonParser().parse(fileReader).toString();
                    CloseableKt.closeFinally(fileReader, null);
                } finally {
                }
            }
            try {
                NLEError.swigToEnum(NLEEditorJniJNI.NLENewTextTemplateUtil_convertTemplateJsonToNLETrackSlot(string, NLETrackSlot.LJJJJZI(nLETrackSlot), nLETrackSlot));
                new NewTextTemplateUpdateOperation(this.LIZLLL).LJIIIIZZ(nLETrackSlot);
                NLESegmentNewTextTemplate nLESegmentNewTextTemplateLIZ = NLESegmentNewTextTemplate.LIZ(nLETrackSlot.LJJLIIIJILLIZJL());
                if (nLESegmentNewTextTemplateLIZ != null) {
                    nLESegmentNewTextTemplateLIZ.setExtra("id_list", CollectionsKt___CollectionsKt.joinToString$default(this.LIZLLL.h, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                    nLESegmentNewTextTemplateLIZ.setExtra("id_path_list", CollectionsKt___CollectionsKt.joinToString$default(this.LIZLLL.i, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                    NLEResourceNode nLEResourceNode = new NLEResourceNode();
                    nLEResourceNode.LJIILJJIL(this.LIZLLL.a);
                    nLEResourceNode.LJIIL(this.LIZLLL.f);
                    nLESegmentNewTextTemplateLIZ.LJFF(nLEResourceNode);
                    ArrayList<NLETextClip> arrayListLJ = nLESegmentNewTextTemplateLIZ.LJ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJ, "getTextClips(...)");
                    Iterator<NLETextClip> it = arrayListLJ.iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        NLETextClip next = it.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        NLETextClip nLETextClip = next;
                        this.LIZLLL.c.put(Integer.valueOf(i), Boolean.valueOf(nLETextClip.LIZ()));
                        String str4 = this.LIZLLL.b.get(Integer.valueOf(i));
                        if (str4 != null && str4.length() != 0) {
                            String str5 = this.LIZLLL.b.get(Integer.valueOf(i));
                            if (str5 != null) {
                                length = str5.length();
                            } else {
                                length = 0;
                            }
                            try {
                                nLETextClip.LJ().LJ(this.LIZLLL.b.get(Integer.valueOf(i)));
                                ArrayList<NLERichTextStyle> arrayListLIZJ4 = nLETextClip.LJ().LIZJ();
                                if (arrayListLIZJ4 != null && (nLERichTextStyle = (NLERichTextStyle) CollectionsKt___CollectionsKt.last((List) arrayListLIZJ4)) != null) {
                                    long j = length;
                                    if (nLERichTextStyle.LJFF() < j) {
                                        try {
                                            nLERichTextStyle.LJIIIZ(j);
                                        } catch (Throwable th2) {
                                            th = th2;
                                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ba.pac.man.ope19.st.ope3.NewTextTemplateAddOperation", "exenle", "java/lang/Throwable", ProfileManager.VERSION);
                                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                                            return;
                                        }
                                    }
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ba.pac.man.ope19.st.ope3.NewTextTemplateAddOperation", "exenle", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                                return;
                            }
                        }
                        this.LIZLLL.p.put(Integer.valueOf(i), Boolean.FALSE);
                        NLERichText nLERichTextLJ = nLETextClip.LJ();
                        if (nLERichTextLJ != null && (arrayListLIZJ3 = nLERichTextLJ.LIZJ()) != null) {
                            RenamedArrayMap renamedArrayMap = this.LIZLLL.p;
                            Integer numValueOf = Integer.valueOf(i);
                            if (!arrayListLIZJ3.isEmpty()) {
                                Iterator<NLERichTextStyle> it2 = arrayListLIZJ3.iterator();
                                while (it2.hasNext()) {
                                    NLERichTextStyle next2 = it2.next();
                                    if (next2 != null && (nLEResourceNodeLJ = next2.LJ()) != null) {
                                        nLEResTypeLJIIIIZZ = nLEResourceNodeLJ.LJIIIIZZ();
                                    } else {
                                        nLEResTypeLJIIIIZZ = null;
                                    }
                                    if (nLEResTypeLJIIIIZZ != NLEResType.FLOWER) {
                                        z3 = false;
                                        break;
                                    }
                                }
                                z3 = true;
                                renamedArrayMap.put(numValueOf, Boolean.valueOf(z3));
                            } else {
                                z3 = true;
                                renamedArrayMap.put(numValueOf, Boolean.valueOf(z3));
                            }
                        }
                        C713940Rsj c713940Rsj = (C713940Rsj) this.LIZLLL.o.get(Integer.valueOf(i));
                        if (c713940Rsj != null && (num4 = c713940Rsj.LIZ) != null) {
                            string3 = num4.toString();
                        } else {
                            string3 = null;
                        }
                        nLETextClip.setExtra("select_text_color", string3);
                        C713940Rsj c713940Rsj2 = (C713940Rsj) this.LIZLLL.o.get(Integer.valueOf(i));
                        if (c713940Rsj2 != null && (num3 = c713940Rsj2.LIZIZ) != null) {
                            string4 = num3.toString();
                        } else {
                            string4 = null;
                        }
                        nLETextClip.setExtra("select_text_mode", string4);
                        C713940Rsj c713940Rsj3 = (C713940Rsj) this.LIZLLL.o.get(Integer.valueOf(i));
                        if (c713940Rsj3 != null && (num2 = c713940Rsj3.LIZJ) != null) {
                            string5 = num2.toString();
                        } else {
                            string5 = null;
                        }
                        nLETextClip.setExtra("select_text_align", string5);
                        C713940Rsj c713940Rsj4 = (C713940Rsj) this.LIZLLL.o.get(Integer.valueOf(i));
                        if (c713940Rsj4 != null) {
                            str2 = c713940Rsj4.LIZLLL;
                        } else {
                            str2 = null;
                        }
                        nLETextClip.setExtra("select_font_type", str2);
                        NLEStyNewText nLEStyNewTextLIZLLL = nLETextClip.LIZLLL();
                        if (nLEStyNewTextLIZLLL != null) {
                            C713940Rsj c713940Rsj5 = (C713940Rsj) this.LIZLLL.o.get(Integer.valueOf(i));
                            if (c713940Rsj5 != null && (num = c713940Rsj5.LIZJ) != null) {
                                nLEStyNewTextLIZLLL.LJIILL(num.intValue());
                            }
                            List list = (List) this.LIZLLL.n.get(Integer.valueOf(i));
                            if (list != null && (c713930Rsi = (C713930Rsi) CollectionsKt___CollectionsKt.firstOrNull(list)) != null) {
                                Boolean bool = c713930Rsi.LJIIIZ;
                                if (bool != null) {
                                    nLEStyNewTextLIZLLL.LJI(bool.booleanValue());
                                    if (Intrinsics.areEqual(c713930Rsi.LJIIIZ, Boolean.TRUE) && c713930Rsi.LJIIJ != null) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    nLEStyNewTextLIZLLL.LJIIIIZZ(z2);
                                    nLEStyNewTextLIZLLL.LJIIIZ();
                                    nLEStyNewTextLIZLLL.LJIILIIL();
                                }
                                Long l = c713930Rsi.LJIIJ;
                                if (l != null) {
                                    nLEStyNewTextLIZLLL.LJII(l.longValue());
                                }
                                nLEStyNewTextLIZLLL.LJIIJ(c713930Rsi.LJIIJJI);
                                Float f = c713930Rsi.LJIIL;
                                if (f != null) {
                                    nLEStyNewTextLIZLLL.LJIIJJI(f.floatValue());
                                }
                                Float f2 = c713930Rsi.LJIILIIL;
                                if (f2 != null) {
                                    nLEStyNewTextLIZLLL.LJIIL(f2.floatValue());
                                }
                                NLERichText nLERichTextLJ2 = nLETextClip.LJ();
                                if (nLERichTextLJ2 != null && (arrayListLIZJ2 = nLERichTextLJ2.LIZJ()) != null) {
                                    Iterator<NLERichTextStyle> it3 = arrayListLIZJ2.iterator();
                                    while (it3.hasNext()) {
                                        NLERichTextStyle next3 = it3.next();
                                        Intrinsics.checkNotNull(next3);
                                        C713970Rsm.LIZ(c713930Rsi, next3, true);
                                    }
                                }
                            }
                        }
                        i = i2;
                    }
                    if (this.LIZLLL.h.size() == this.LIZLLL.i.size()) {
                        ArrayList<NLEResourceNode> arrayListLIZIZ = nLESegmentNewTextTemplateLIZ.LIZIZ();
                        Intrinsics.checkNotNullExpressionValue(arrayListLIZIZ, "getAllResourceNode(...)");
                        Iterator<NLEResourceNode> it4 = arrayListLIZIZ.iterator();
                        while (it4.hasNext()) {
                            NLEResourceNode next4 = it4.next();
                            String strLJFF = next4.LJFF();
                            if (strLJFF != null && strLJFF.length() != 0) {
                                int iIndexOf = this.LIZLLL.h.indexOf(next4.LJFF());
                                if (iIndexOf >= 0) {
                                    next4.LJIILJJIL(this.LIZLLL.i.get(iIndexOf));
                                }
                            } else {
                                String str6 = this.LIZLLL.a;
                                if (str6 != null && str6.length() != 0) {
                                    String strLJ = next4.LJ();
                                    Intrinsics.checkNotNullExpressionValue(strLJ, "getResourceFile(...)");
                                    String str7 = this.LIZLLL.a;
                                    Intrinsics.checkNotNull(str7);
                                    if (!StringsKt__StringsKt.contains$default((CharSequence) strLJ, (CharSequence) str7, false, 2, (Object) null)) {
                                        String strLJ2 = next4.LJ();
                                        Intrinsics.checkNotNullExpressionValue(strLJ2, "getResourceFile(...)");
                                        if (!StringsKt__StringsKt.contains$default((CharSequence) strLJ2, (CharSequence) "/files", false, 2, (Object) null)) {
                                            next4.LJIILJJIL(this.LIZLLL.a + '/' + next4.LJ());
                                        }
                                    }
                                }
                            }
                        }
                    }
                    ArrayList<NLETextClip> arrayListLJ2 = nLESegmentNewTextTemplateLIZ.LJ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJ2, "getTextClips(...)");
                    NLETextClip nLETextClip2 = (NLETextClip) CollectionsKt___CollectionsKt.getOrNull(arrayListLJ2, 0);
                    if (nLETextClip2 != null && (str = this.LIZLLL.u) != null && str.length() > 0) {
                        NLEStyNewText nLEStyNewTextLIZLLL2 = nLETextClip2.LIZLLL();
                        if (nLEStyNewTextLIZLLL2 != null) {
                            nLEStyNewTextLIZLLL2.LJIILJJIL(0.7f);
                            nLEStyNewTextLIZLLL2.LJIILL(1);
                        }
                        NLERichText nLERichTextLJ3 = nLETextClip2.LJ();
                        if (nLERichTextLJ3 != null && (arrayListLIZJ = nLERichTextLJ3.LIZJ()) != null && arrayListLIZJ.size() >= 1) {
                            NLERichText nLERichTextLJ4 = nLETextClip2.LJ();
                            if (nLERichTextLJ4 != null) {
                                nLERichTextLJ4.LIZIZ();
                            }
                            NLERichTextStyle nLERichTextStyle2 = arrayListLIZJ.get(0);
                            nLERichTextStyle2.LJIIL(0L);
                            nLERichTextStyle2.LJIIIZ(1000L);
                            NLERichText nLERichTextLJ5 = nLETextClip2.LJ();
                            if (nLERichTextLJ5 != null) {
                                nLERichTextLJ5.LIZ(nLERichTextStyle2);
                            }
                            NLERichTextStyle nLERichTextStyle3 = (NLERichTextStyle) CollectionsKt___CollectionsKt.last((List) arrayListLIZJ);
                            List<Pair<Integer, Integer>> list2 = this.LIZLLL.q;
                            if (list2 != null) {
                                Iterator<T> it5 = list2.iterator();
                                while (it5.hasNext()) {
                                    Pair pair = (Pair) it5.next();
                                    NLERichTextStyle nLERichTextStyleLIZJ = NLERichTextStyle.LIZJ(nLERichTextStyle3.deepClone(true));
                                    if (nLERichTextStyleLIZJ != null) {
                                        nLERichTextStyleLIZJ.LJIIL(((Number) pair.getFirst()).intValue());
                                        nLERichTextStyleLIZJ.LJIIIZ(((Number) pair.getSecond()).intValue());
                                        NLERichText nLERichTextLJ6 = nLETextClip2.LJ();
                                        if (nLERichTextLJ6 != null) {
                                            nLERichTextLJ6.LIZ(nLERichTextStyleLIZJ);
                                        }
                                    }
                                }
                            }
                        }
                        if (this.LIZLLL.getEndTime() != -2) {
                            nLETextClip2.LIZJ((this.LIZLLL.getEndTime() - this.LIZLLL.getStartTime()) / 1000.0f);
                        }
                        if (this.LIZLLL.getEndTime() != -2 && (arrayListLIZLLL = nLESegmentNewTextTemplateLIZ.LIZLLL()) != null) {
                            Iterator<NLEStickerClip> it6 = arrayListLIZLLL.iterator();
                            while (it6.hasNext()) {
                                it6.next().LIZJ((this.LIZLLL.getEndTime() - this.LIZLLL.getStartTime()) / 1000.0f);
                            }
                        }
                    }
                }
                nLETrackSlot.setExtra("subtitlesId", this.LIZLLL.u);
                nLETrackSlot.setExtra("subtitlesTemplateId", this.LIZLLL.v);
                Integer num5 = this.LIZLLL.w;
                if (num5 != null) {
                    string2 = num5.toString();
                } else {
                    string2 = null;
                }
                nLETrackSlot.setExtra("textColor", string2);
                for (TextTemplateParams.TextTemplateBizDataKey textTemplateBizDataKey : TextTemplateParams.TextTemplateBizDataKey.values()) {
                    String str8 = this.LIZLLL.z.get(textTemplateBizDataKey);
                    if (str8 != null) {
                        nLETrackSlot.setExtra(textTemplateBizDataKey.name(), str8);
                    }
                }
                nLETrack.LJJJJ(nLETrackSlot);
                nleModel.LJJJI(nLETrack);
                this.LIZLLL.setUuid(nLETrackSlot.getUUID());
                this.LIZLLL.setSlot(nLETrackSlot);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }
}

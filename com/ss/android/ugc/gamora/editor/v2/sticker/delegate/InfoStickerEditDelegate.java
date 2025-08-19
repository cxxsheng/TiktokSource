package com.ss.android.ugc.gamora.editor.v2.sticker.delegate;

import X.C0S11;
import X.C0S1A;
import X.C0S1H;
import X.C0S1N;
import X.C0S1O;
import X.C0S1S;
import X.C1114490f00;
import X.C680150QfK;
import X.C680170QfM;
import X.C712410RqG;
import X.C713770RsS;
import X.C713810RsW;
import X.C713820RsX;
import X.C713840RsZ;
import X.C715310Ruw;
import X.C733290Siq;
import X.C737430SpW;
import X.InterfaceC680210QfQ;
import X.InterfaceC716520Rwt;
import X.InterfaceC732810Si4;
import android.text.TextUtils;
import android.text.format.DateUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.asve.editor.nlepro.operate.audio.AudioParams;
import com.ss.android.ugc.asve.editor.nlepro.operate.audio.MusicBgmParams;
import com.ss.android.ugc.asve.editor.nlepro.operate.sticker.BaseStickerParams;
import com.ss.android.ugc.aweme.dsp.DspBaseHelper;
import com.ss.android.ugc.aweme.dsp.musicforwarding.StylePart;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniImageSticker;
import com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniInfoSticker;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.tools.sticker.info.InfoStickerBizModel;
import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS240S0300000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes10.dex */
public final class InfoStickerEditDelegate implements InterfaceC680210QfQ, InterfaceC732810Si4 {
    public static final /* synthetic */ KProperty<Object>[] c;
    public final ObjectContainer a;
    public final C680150QfK b;

    @Override // X.InterfaceC732810Si4
    public final int LIZ(String str, String str2) {
        return 0;
    }

    @Override // X.InterfaceC732810Si4
    public final void LIZLLL(long j, String str, boolean z) {
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfoStickerEditDelegate.class, "editPreviewApi", "getEditPreviewApi()Lcom/ss/android/ugc/aweme/shortvideo/preview/EditPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        c = new KProperty[]{propertyReference1Impl};
    }

    public final C712410RqG LJIILLIIL() {
        C1114490f00 c1114490f00;
        C0S1H c0s1hLJIILL = LJIILL();
        if (!(c0s1hLJIILL instanceof C1114490f00) || (c1114490f00 = (C1114490f00) c0s1hLJIILL) == null) {
            return null;
        }
        return c1114490f00.LLJJIJI();
    }

    public final C0S1H LJIILL() {
        C0S1H c0s1h = (C0S1H) ((InterfaceC716520Rwt) this.b.getValue(this, c[0])).Ll().getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InfoStickerEditorVEImpl:getEditor] editor: ");
        sb.append(c0s1h);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        return c0s1h;
    }

    public InfoStickerEditDelegate(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InterfaceC716520Rwt.class);
    }

    @Override // X.InterfaceC732810Si4
    public final void LJIIJJI(StickerItemModel model) {
        C0S1O c0s1o;
        Intrinsics.checkNotNullParameter(model, "model");
        C712410RqG c712410RqGLJIILLIIL = LJIILLIIL();
        if (c712410RqGLJIILLIIL != null) {
            C0S11 c0s11LJII = c712410RqGLJIILLIIL.LJII();
            String uuid = model.uuid;
            Intrinsics.checkNotNullExpressionValue(uuid, "uuid");
            BaseStickerParams baseStickerParamsLJIJI = c0s11LJII.LJIJI(uuid);
            if ((baseStickerParamsLJIJI instanceof C0S1O) && (c0s1o = (C0S1O) baseStickerParamsLJIJI) != null) {
                c0s1o.LJIIJJI = model.extra;
                c0s1o.LIZ(model.mLyricColor);
                c0s1o.LJIIIIZZ = 1.0f;
                c712410RqGLJIILLIIL.LJII().LJIJJLI(c0s1o);
            }
        }
    }

    @Override // X.InterfaceC732810Si4
    public final String LJIIIIZZ(StickerItemModel model) {
        C0S1O c0s1o;
        Intrinsics.checkNotNullParameter(model, "model");
        C712410RqG c712410RqGLJIILLIIL = LJIILLIIL();
        if (c712410RqGLJIILLIIL != null) {
            if (TextUtils.isEmpty(model.uuid)) {
                C0S1O c0s1o2 = new C0S1O(null);
                String str = model.extra;
                if (str == null) {
                    str = "";
                }
                c0s1o2.LJIIJJI = str;
                c0s1o2.LIZ(model.mLyricColor);
                c0s1o2.LJIIIIZZ = 0.0f;
                model.uuid = c712410RqGLJIILLIIL.LJII().LJJJJZ(c0s1o2);
            } else {
                C0S11 c0s11LJII = c712410RqGLJIILLIIL.LJII();
                String uuid = model.uuid;
                Intrinsics.checkNotNullExpressionValue(uuid, "uuid");
                BaseStickerParams baseStickerParamsLJIJI = c0s11LJII.LJIJI(uuid);
                if ((baseStickerParamsLJIJI instanceof C0S1O) && (c0s1o = (C0S1O) baseStickerParamsLJIJI) != null) {
                    c0s1o.LJIIJJI = model.extra;
                    c0s1o.LIZ(model.mLyricColor);
                    c0s1o.LJIIIIZZ = 0.0f;
                    c712410RqGLJIILLIIL.LJII().LJIJJLI(c0s1o);
                }
            }
        }
        return model.uuid;
    }

    @Override // X.InterfaceC732810Si4
    public final String Ee(StickerItemModel model, String str) {
        Intrinsics.checkNotNullParameter(model, "model");
        C712410RqG c712410RqGLJIILLIIL = LJIILLIIL();
        if (c712410RqGLJIILLIIL != null) {
            C713810RsW c713810RsW = new C713810RsW(BaseStickerParams.Type.AUTO_SUBTITLE);
            c713810RsW.LJIILL = true;
            c713810RsW.LJFF = model.currentOffsetX;
            c713810RsW.LJI = model.currentOffsetY;
            c713810RsW.LJIIIZ = model.scale;
            c713810RsW.LJII = -model.rotateAngle;
            c713810RsW.LIZLLL = model.startTime;
            c713810RsW.LJ = model.endTime;
            c713810RsW.LIZJ = model.layerWeight;
            return c712410RqGLJIILLIIL.LJII().LJJIIJZLJL(c713810RsW);
        }
        return null;
    }

    @Override // X.InterfaceC732810Si4
    public final String LIZIZ(StickerItemModel model, String packUuid) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        C712410RqG c712410RqGLJIILLIIL = LJIILLIIL();
        if (c712410RqGLJIILLIIL != null && TextUtils.isEmpty(model.uuid)) {
            C713840RsZ c713840RsZ = new C713840RsZ(0);
            c713840RsZ.LJIIJJI = model.path;
            c713840RsZ.LJFF = model.x;
            c713840RsZ.LJI = model.y;
            c713840RsZ.LJIIL = model.w;
            c713840RsZ.LJIILIIL = model.h;
            if (model.isPin() && FileUtils.LIZJ(model.pinAlgorithmFile)) {
                c713840RsZ.LJIILJJIL = model.pinAlgorithmFile;
            } else {
                c713840RsZ.LJII = -model.rotateAngle;
                c713840RsZ.LJIIIZ = model.scale;
                c713840RsZ.LJFF = model.currentOffsetX;
                c713840RsZ.LJI = model.currentOffsetY;
            }
            c713840RsZ.LIZLLL = model.startTime;
            c713840RsZ.LJ = model.endTime;
            c713840RsZ.LIZJ = model.layerWeight;
            model.uuid = c712410RqGLJIILLIIL.LJII().LJJJIL(c713840RsZ);
        }
        return model.uuid;
    }

    @Override // X.InterfaceC732810Si4
    public final List LIZJ(String str, List sentenceList) {
        C0S11 c0s11LJII;
        Intrinsics.checkNotNullParameter(sentenceList, "sentenceList");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(sentenceList, 10));
        Iterator it = sentenceList.iterator();
        while (it.hasNext()) {
            UtteranceWithWords utteranceWithWords = (UtteranceWithWords) it.next();
            C713810RsW c713810RsW = new C713810RsW(BaseStickerParams.Type.AUTO_SUBTITLE);
            c713810RsW.LJIILL = true;
            c713810RsW.LJIILJJIL = null;
            c713810RsW.LIZLLL = utteranceWithWords.getStartTime();
            c713810RsW.LJ = utteranceWithWords.getEndTime();
            arrayList.add(c713810RsW);
        }
        C712410RqG c712410RqGLJIILLIIL = LJIILLIIL();
        if (c712410RqGLJIILLIIL == null || (c0s11LJII = c712410RqGLJIILLIIL.LJII()) == null) {
            return null;
        }
        return c0s11LJII.LJIILJJIL(arrayList);
    }

    @Override // X.InterfaceC732810Si4
    public final Pair<C733290Siq, InfoStickerBizModel> LJFF(InfiniInfoSticker sticker, String packUuid) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        return TuplesKt.to(new C733290Siq(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, false, false, false, false, false, false, false, false, false, false, false, false, null, null, false, 0L, false, false, false, false, 0, -1, 2047), new InfoStickerBizModel());
    }

    @Override // X.InterfaceC732810Si4
    public final String LJI(C0S1A lyricInfo, String str) {
        Intrinsics.checkNotNullParameter(lyricInfo, "lyricInfo");
        C712410RqG c712410RqGLJIILLIIL = LJIILLIIL();
        String[] strArr = null;
        if (c712410RqGLJIILLIIL == null) {
            return null;
        }
        String str2 = lyricInfo.LIZIZ;
        if (!TextUtils.isEmpty(lyricInfo.LIZJ)) {
            String str3 = lyricInfo.LIZJ;
            Intrinsics.checkNotNull(str3);
            strArr = new String[]{str3};
        }
        C713820RsX c713820RsX = new C713820RsX(str2, strArr);
        c713820RsX.LJIILJJIL = lyricInfo.LJFF;
        c713820RsX.LJIILL = Integer.valueOf(lyricInfo.LJI);
        c713820RsX.LJIILIIL = lyricInfo.LIZ;
        if (!TextUtils.isEmpty(lyricInfo.LIZLLL)) {
            c713820RsX.LJIILLIIL = lyricInfo.LIZLLL;
        }
        MusicBgmParams musicBgmParamsLJJLI = c712410RqGLJIILLIIL.LJFF().LJJLI();
        if (musicBgmParamsLJJLI != null) {
            c713820RsX.LJIJ = musicBgmParamsLJJLI.LIZJ;
        }
        return c712410RqGLJIILLIIL.LJII().LJJIZ(c713820RsX);
    }

    @Override // X.InterfaceC732810Si4
    public final void LJII(String str, List stickers) {
        C0S11 c0s11LJII;
        Intrinsics.checkNotNullParameter(stickers, "stickers");
        C712410RqG c712410RqGLJIILLIIL = LJIILLIIL();
        if (c712410RqGLJIILLIIL != null && (c0s11LJII = c712410RqGLJIILLIIL.LJII()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = stickers.iterator();
            while (it.hasNext()) {
                StickerItemModel stickerItemModel = (StickerItemModel) it.next();
                String uuid = stickerItemModel.uuid;
                Intrinsics.checkNotNullExpressionValue(uuid, "uuid");
                BaseStickerParams baseStickerParamsLJIJI = c0s11LJII.LJIJI(uuid);
                boolean z = baseStickerParamsLJIJI instanceof C713810RsW;
                if (z) {
                    if (baseStickerParamsLJIJI != null) {
                        baseStickerParamsLJIJI.LJFF = stickerItemModel.currentOffsetX;
                        baseStickerParamsLJIJI.LJI = stickerItemModel.currentOffsetY;
                        baseStickerParamsLJIJI.LIZJ = stickerItemModel.layerWeight;
                        baseStickerParamsLJIJI.LJIIIZ *= stickerItemModel.scale;
                        baseStickerParamsLJIJI.LJII = -stickerItemModel.rotateAngle;
                        baseStickerParamsLJIJI.LIZLLL = stickerItemModel.startTime;
                        baseStickerParamsLJIJI.LJ = stickerItemModel.endTime;
                    }
                    if (z && baseStickerParamsLJIJI != null) {
                        arrayList.add(baseStickerParamsLJIJI);
                    }
                }
            }
            c0s11LJII.LJJIIZI(arrayList);
        }
    }

    @Override // X.InterfaceC732810Si4
    public final Pair<C733290Siq, InfoStickerBizModel> LJIIJ(InfiniImageSticker sticker, String packUuid) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        return TuplesKt.to(new C733290Siq(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, false, false, false, false, false, false, false, false, false, false, false, false, null, null, false, 0L, false, false, false, false, 0, -1, 2047), new InfoStickerBizModel());
    }

    @Override // X.InterfaceC732810Si4
    public final String LJIILJJIL(StickerItemModel model, String packUuid) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        String[] strArr = new String[5];
        String str = model.extra;
        if (str == null) {
            str = "";
        }
        strArr[0] = str;
        String str2 = model.extra2;
        if (str2 == null) {
            str2 = "";
        }
        strArr[1] = str2;
        String str3 = model.extra3;
        if (str3 == null) {
            str3 = "";
        }
        strArr[2] = str3;
        strArr[3] = "";
        strArr[4] = C0S1S.LIZ(model);
        C0S1H c0s1hLJIILL = LJIILL();
        if (c0s1hLJIILL != null) {
            C715310Ruw.LIZLLL("addInfoSticker", c0s1hLJIILL, new ALambdaS240S0300000_17(model, this, strArr, 258));
        }
        return model.uuid;
    }

    @Override // X.InterfaceC732810Si4
    public final String X5(StickerItemModel sticker, String packUuid) {
        boolean zIsToday;
        String str = ProfileManager.VERSION;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        String strLIZ = C0S1S.LIZ(sticker);
        C712410RqG c712410RqGLJIILLIIL = LJIILLIIL();
        if (c712410RqGLJIILLIIL != null) {
            C713810RsW c713810RsW = new C713810RsW(0);
            c713810RsW.LJIIJJI = sticker.path;
            c713810RsW.LJIILJJIL = sticker.stickerId;
            String str2 = "";
            if (sticker.type == 14 && !TextUtils.isEmpty(sticker.extra)) {
                try {
                    String str3 = sticker.extra;
                    Intrinsics.checkNotNull(str3);
                    zIsToday = DateUtils.isToday(Long.parseLong(str3) * 1000);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.del.inf27", "aani1sti", "java/lang/Exception", ProfileManager.VERSION);
                    zIsToday = false;
                }
                String[] strArr = new String[5];
                String str4 = sticker.extra;
                Intrinsics.checkNotNull(str4);
                strArr[0] = str4;
                if (!zIsToday) {
                    str = "0";
                }
                strArr[1] = str;
                String str5 = sticker.extra3;
                if (str5 == null) {
                    str5 = "";
                }
                strArr[2] = str5;
                strArr[3] = "";
                strArr[4] = strLIZ;
                c713810RsW.LJIIL = strArr;
            } else {
                String[] strArr2 = new String[5];
                String str6 = sticker.extra;
                if (str6 == null) {
                    str6 = "";
                }
                strArr2[0] = str6;
                String str7 = sticker.extra2;
                if (str7 == null) {
                    str7 = "";
                }
                strArr2[1] = str7;
                String str8 = sticker.extra3;
                if (str8 == null) {
                    str8 = "";
                }
                strArr2[2] = str8;
                strArr2[3] = "";
                strArr2[4] = strLIZ;
                c713810RsW.LJIIL = strArr2;
            }
            String str9 = sticker.inPath;
            if (str9 != null) {
                C713770RsS c713770RsS = new C713770RsS();
                c713770RsS.LIZ = sticker.isAnimationLoop;
                c713770RsS.LIZIZ = str9;
                c713770RsS.LIZJ = Integer.valueOf(sticker.inDuration);
                String str10 = sticker.outPath;
                if (str10 != null) {
                    str2 = str10;
                }
                c713770RsS.LIZLLL = str2;
                c713770RsS.LJ = Integer.valueOf(sticker.outDuration);
                c713810RsW.LJIIJ = c713770RsS;
            }
            if (TextUtils.isEmpty(sticker.uuid)) {
                return c712410RqGLJIILLIIL.LJII().LJJIJLIJ(c713810RsW);
            }
            c713810RsW.LIZIZ = sticker.uuid;
            c712410RqGLJIILLIIL.LJII().LJIJJLI(c713810RsW);
            return sticker.uuid;
        }
        return null;
    }

    @Override // X.InterfaceC732810Si4
    public final String LJIILIIL(StickerItemModel model, String str, boolean z) {
        String[] strArrLIZJ;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(model, "model");
        C712410RqG c712410RqGLJIILLIIL = LJIILLIIL();
        if (c712410RqGLJIILLIIL != null) {
            if (TextUtils.isEmpty(model.uuid)) {
                String str2 = model.extra;
                String[] strArr = null;
                int duration = 0;
                if (str2 != null && StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "MusicForwardingProtocol", false, 2, (Object) null) && (strArrLIZJ = DspBaseHelper.LJIIJ().getMusicForwardingProtocolHelper().LIZJ(str2)) != null) {
                    int i = 3;
                    if (strArrLIZJ.length >= 3) {
                        try {
                            StylePart stylePart = (StylePart) GsonUtil.fromJson(strArrLIZJ[2], StylePart.class);
                            String str3 = model.mLyricInfo;
                            if (str3 != null && StringsKt__StringsKt.contains$default((CharSequence) str3, (CharSequence) "krcContent", false, 2, (Object) null)) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2) {
                                String str4 = model.mLyricInfo;
                                if (str4 != null && StringsKt__StringsKt.contains$default((CharSequence) str4, (CharSequence) MiPushMessage.KEY_CONTENT, false, 2, (Object) null)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z3) {
                                    i = 2;
                                } else {
                                    i = 1;
                                }
                            }
                            stylePart.setLyricsType(i);
                            String json = GsonUtil.toJson(stylePart);
                            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                            strArrLIZJ[2] = json;
                            model.extra = GsonUtil.toJson(strArrLIZJ);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.del.inf27", "res7lyrstitnle", "java/lang/Exception", ProfileManager.VERSION);
                            String string = e.toString();
                            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                            EnsureManager.ensureNotReachHere(e, string);
                        }
                    }
                    strArr = strArrLIZJ;
                }
                C713820RsX c713820RsX = new C713820RsX(strArr, 1);
                c713820RsX.LJIIJJI = model.path;
                model.uuid = c712410RqGLJIILLIIL.LJII().LJJIZ(c713820RsX);
                c713820RsX.LJII = -model.rotateAngle;
                c713820RsX.LJIIIZ = model.scale;
                C0S1N c0s1nLIZ = c712410RqGLJIILLIIL.LJII().LIZ();
                String uuid = model.uuid;
                Intrinsics.checkNotNullExpressionValue(uuid, "uuid");
                float[] fArrLJIIJ = c0s1nLIZ.LJIIJ(uuid);
                float f = (fArrLJIIJ[0] + fArrLJIIJ[2]) / 2;
                model.currentOffsetX = f;
                c713820RsX.LJFF = f;
                c713820RsX.LJI = model.currentOffsetY;
                c713820RsX.LIZLLL = model.startTime;
                if (!z) {
                    c713820RsX.LJ = model.endTime;
                }
                c713820RsX.LIZJ = model.layerWeight;
                c713820RsX.LJIILL = Integer.valueOf(model.mLyricStartTime);
                c713820RsX.LJIILJJIL = model.mLyricInfo;
                long j = model.mLyricStartTime;
                c713820RsX.LJIJJ = j;
                C0S1H c0s1hLJIILL = LJIILL();
                if (c0s1hLJIILL != null) {
                    duration = c0s1hLJIILL.getDuration();
                }
                c713820RsX.LJIJJLI = j + duration;
                c713820RsX.LJIJI = model.mLyricMusicLoop;
                c713820RsX.LIZLLL = model.mLyricInPoint;
                MusicBgmParams musicBgmParamsLJJLI = c712410RqGLJIILLIIL.LJFF().LJJLI();
                if (musicBgmParamsLJJLI != null) {
                    c713820RsX.LJIJ = musicBgmParamsLJJLI.LIZJ;
                }
                if (!TextUtils.isEmpty(model.mLyricFontPath)) {
                    c713820RsX.LJIILLIIL = model.mLyricFontPath;
                }
                c713820RsX.LJIIZILJ = Integer.valueOf(model.mLyricColor);
                c712410RqGLJIILLIIL.LJII().LJIJJLI(c713820RsX);
            } else {
                C0S11 c0s11LJII = c712410RqGLJIILLIIL.LJII();
                String uuid2 = model.uuid;
                Intrinsics.checkNotNullExpressionValue(uuid2, "uuid");
                boolean z4 = c0s11LJII.LJIJI(uuid2) instanceof C713820RsX;
            }
        }
        return model.uuid;
    }

    @Override // X.InterfaceC732810Si4
    public final void LJIIL(int i, long j, TextStickerModel data, String str) {
        AudioParams audioParams;
        Intrinsics.checkNotNullParameter(data, "data");
        C712410RqG c712410RqGLJIILLIIL = LJIILLIIL();
        if (c712410RqGLJIILLIIL != null && (audioParams = c712410RqGLJIILLIIL.LJFF().get(data.getNleAudioTrackUuid())) != null) {
            c712410RqGLJIILLIIL.LJFF().LJJLIIIIJ(audioParams);
            audioParams.LIZLLL = 0L;
            audioParams.LJ = data.getAudioTrackDuration();
            audioParams.LJFF = i;
            audioParams.LJI = Math.min(i + data.getAudioTrackDuration(), j);
            c712410RqGLJIILLIIL.LJFF().LJIL(audioParams, true);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Old uuid: ");
            sb.append(data.getNleAudioTrackUuid());
            sb.append(" new uuid: ");
            sb.append(audioParams.LIZJ);
            C737430SpW.LIZ(StringBuilderCache.release(sb));
            String str2 = audioParams.LIZJ;
            if (str2 != null) {
                data.setNleAudioTrackUuid(str2);
            }
        }
    }

    @Override // X.InterfaceC732810Si4
    public final void LJ(int i, int i2, long j, boolean z, TextTemplateStickerModel data, String str) {
        AudioParams audioParams;
        Intrinsics.checkNotNullParameter(data, "data");
        C712410RqG c712410RqGLJIILLIIL = LJIILLIIL();
        if (c712410RqGLJIILLIIL != null) {
            BaseStickerParams baseStickerParamsLJIJI = c712410RqGLJIILLIIL.LJII().LJIJI(data.getUuid());
            if (baseStickerParamsLJIJI != null) {
                baseStickerParamsLJIJI.LIZLLL = i;
                baseStickerParamsLJIJI.LJ = i2;
                c712410RqGLJIILLIIL.LJII().LJIJJLI(baseStickerParamsLJIJI);
            }
            if (z && (audioParams = c712410RqGLJIILLIIL.LJFF().get(data.getNleAudioTrackUuid())) != null) {
                c712410RqGLJIILLIIL.LJFF().LJJLIIIIJ(audioParams);
                audioParams.LIZLLL = 0L;
                audioParams.LJ = data.getAudioTrackDuration();
                audioParams.LJFF = i;
                audioParams.LJI = Math.min(i + data.getAudioTrackDuration(), j);
                c712410RqGLJIILLIIL.LJFF().LJIL(audioParams, true);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Old uuid: ");
                sb.append(data.getNleAudioTrackUuid());
                sb.append(" new uuid: ");
                sb.append(audioParams.LIZJ);
                C737430SpW.LIZ(StringBuilderCache.release(sb));
                String str2 = audioParams.LIZJ;
                if (str2 != null) {
                    data.setNleAudioTrackUuid(str2);
                }
            }
        }
    }

    @Override // X.InterfaceC732810Si4
    public final String LJIIIZ(String voicePath, long j, long j2, long j3, float f, String str, String str2) {
        Intrinsics.checkNotNullParameter(voicePath, "voicePath");
        C712410RqG c712410RqGLJIILLIIL = LJIILLIIL();
        if (c712410RqGLJIILLIIL != null) {
            AudioParams audioParams = new AudioParams(AudioParams.Type.TEXT_SPEAK);
            audioParams.LIZIZ = voicePath;
            audioParams.LIZLLL = 0L;
            audioParams.LJ = j;
            audioParams.LJFF = j2;
            audioParams.LJI = j3;
            audioParams.LJII = f;
            c712410RqGLJIILLIIL.LJFF().LJIL(audioParams, true);
            return audioParams.LIZJ;
        }
        return null;
    }
}

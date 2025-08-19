package com.ss.android.ugc.aweme.sticker.text2.helper;

import X.C0SIO;
import X.C0SZ5;
import X.C0T61;
import X.C1894240zHf;
import X.C2268221DjV;
import X.C420420GTt;
import X.C430240GnD;
import X.C724810SOm;
import X.C728060SaP;
import X.C728090SaS;
import X.C728100SaT;
import X.C732290ShE;
import X.C733520SjD;
import X.C733590SjK;
import X.C733600SjL;
import X.C733640SjP;
import X.C734530Skq;
import X.C734540Skr;
import X.C734550Sks;
import X.C737340SpN;
import X.C737920SqJ;
import X.C738060SqX;
import X.C744300T1l;
import X.InterfaceC497690JWy;
import X.InterfaceC727360SYh;
import X.InterfaceC730710Seg;
import X.InterfaceC732660Shp;
import X.InterfaceC732710Shu;
import X.InterfaceC732900SiD;
import X.InterfaceC733730SjY;
import X.InterfaceC733950Sju;
import X.InterfaceC734140SkD;
import X.InterfaceC734430Skg;
import X.InterfaceC734440Skh;
import X.InterfaceC734450Ski;
import X.InterfaceC737140Sp3;
import X.InterfaceC737250SpE;
import X.InterfaceC737490Spc;
import X.InterfaceC738070SqY;
import X.InterfaceC765020Tsv;
import android.content.Context;
import android.os.SystemClock;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adveditor.ADVEditorExtKt;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.model.ShortVideoCommonParams;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerAbilityApi;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.gamora.editor.sticker.read.ReadTextMobHelper;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.mob.bus.MobClickBus;
import com.ss.android.ugc.tools.sticker.boundingbox.BoundingBoxScene;
import com.ss.android.ugc.tools.sticker.bubble.BubbleItemType;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.ugc.android.editor.core.listener.ActionType;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class TextTemplateStickerCallback implements InterfaceC733730SjY<C733600SjL> {
    public final C738060SqX a;
    public final ObjectContainer b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;

    public final EditStickerAdaptApi LJIL() {
        return (EditStickerAdaptApi) this.e.getValue();
    }

    public final InterfaceC734430Skg LJJ() {
        return (InterfaceC734430Skg) this.h.getValue();
    }

    public final InterfaceC733950Sju LJJI() {
        InterfaceC732660Shp interfaceC732660Shp = (InterfaceC732660Shp) this.i.getValue();
        if (interfaceC732660Shp != null) {
            return interfaceC732660Shp.Xw0();
        }
        return null;
    }

    @Override // X.InterfaceC733730SjY
    public final boolean L9() {
        if (C0SIO.LIZ()) {
            InterfaceC733950Sju interfaceC733950SjuLJJI = LJJI();
            if (interfaceC733950SjuLJJI == null) {
                return false;
            }
            return Intrinsics.areEqual(interfaceC733950SjuLJJI.LJIIIIZZ(), Boolean.TRUE);
        }
        InterfaceC734430Skg interfaceC734430SkgLJJ = LJJ();
        if (interfaceC734430SkgLJJ == null || !interfaceC734430SkgLJJ.LJIIIIZZ()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC733730SjY
    public final boolean LIZIZ() {
        if (C0SIO.LIZ()) {
            InterfaceC733950Sju interfaceC733950SjuLJJI = LJJI();
            if (interfaceC733950SjuLJJI == null) {
                return false;
            }
            return Intrinsics.areEqual(interfaceC733950SjuLJJI.LIZIZ(), Boolean.TRUE);
        }
        InterfaceC734430Skg interfaceC734430SkgLJJ = LJJ();
        if (interfaceC734430SkgLJJ == null || !interfaceC734430SkgLJJ.LIZIZ()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC733730SjY
    public final boolean LIZJ() {
        if (C0SIO.LIZ()) {
            InterfaceC733950Sju interfaceC733950SjuLJJI = LJJI();
            if (interfaceC733950SjuLJJI == null) {
                return false;
            }
            return Intrinsics.areEqual(interfaceC733950SjuLJJI.LIZJ(), Boolean.TRUE);
        }
        InterfaceC734430Skg interfaceC734430SkgLJJ = LJJ();
        if (interfaceC734430SkgLJJ == null || !interfaceC734430SkgLJJ.LIZJ()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJI(C733600SjL c733600SjL) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIIIZ(C733600SjL c733600SjL) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIIJ(C733600SjL c733600SjL) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIIJJI(BaseSticker baseSticker) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIILLIIL(C733600SjL c733600SjL) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIJJLI(C733600SjL c733600SjL) {
    }

    @Override // X.InterfaceC733730SjY
    public final void LJIILJJIL(C733600SjL c733600SjL) {
        C733600SjL c733600SjL2 = c733600SjL;
        if (c733600SjL2 != null) {
            VideoEditPageMobHelper.LJLI(c733600SjL2);
        }
    }

    @Override // X.InterfaceC733730SjY
    public final void LJFF(C733600SjL c733600SjL) {
        C733600SjL c733600SjL2 = c733600SjL;
        if (c733600SjL2 != null) {
            VideoEditPageMobHelper.LJIILL(c733600SjL2, "rotate");
        }
    }

    @Override // X.InterfaceC733730SjY
    public final void LJIJ(C733600SjL c733600SjL) {
        C0SZ5 c0sz5 = (C0SZ5) this.g.getValue();
        if (c0sz5 != null) {
            c0sz5.hideBubble();
        }
    }

    @Override // X.InterfaceC733730SjY
    public final void LIZLLL(C733600SjL c733600SjL) {
        IEditPageEventsDelegate iEditPageEventsDelegate;
        InterfaceC737490Spc interfaceC737490SpcLJIIJ;
        C733600SjL c733600SjL2 = c733600SjL;
        if (c733600SjL2 != null && (iEditPageEventsDelegate = (IEditPageEventsDelegate) this.b.LJIILIIL(null, IEditPageEventsDelegate.class)) != null && (interfaceC737490SpcLJIIJ = iEditPageEventsDelegate.LJIIJ()) != null) {
            interfaceC737490SpcLJIIJ.LIZLLL(c733600SjL2.j);
        }
    }

    @Override // X.InterfaceC733730SjY
    public final boolean LIZ(int i) {
        List<InterfaceC734450Ski> listLJFF;
        List<InterfaceC734450Ski> listLJFF2;
        if (C0SIO.LIZ()) {
            InterfaceC733950Sju interfaceC733950SjuLJJI = LJJI();
            if (interfaceC733950SjuLJJI != null && (listLJFF2 = interfaceC733950SjuLJJI.LJFF()) != null) {
                Iterator<T> it = listLJFF2.iterator();
                if (it.hasNext()) {
                    return ((InterfaceC734450Ski) it.next()).LIZ(i);
                }
                return false;
            }
            return false;
        }
        InterfaceC734430Skg interfaceC734430SkgLJJ = LJJ();
        if (interfaceC734430SkgLJJ != null && (listLJFF = interfaceC734430SkgLJJ.LJFF()) != null) {
            Iterator<T> it2 = listLJFF.iterator();
            if (it2.hasNext()) {
                return ((InterfaceC734450Ski) it2.next()).LIZ(i);
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC733730SjY
    public final void LJII(C733600SjL c733600SjL) {
        IEditPageEventsDelegate iEditPageEventsDelegateJy;
        InterfaceC732710Shu interfaceC732710ShuLJIIIZ;
        C733600SjL c733600SjL2 = c733600SjL;
        if (c733600SjL2 != null) {
            if (StringExtKt.isNotNullOrEmpty(c733600SjL2.L.LIZIZ.getSubtitlesTemplateId())) {
                EditStickerAdaptApi editStickerAdaptApiLJIL = LJIL();
                if (editStickerAdaptApiLJIL != null && (iEditPageEventsDelegateJy = editStickerAdaptApiLJIL.jy()) != null && (interfaceC732710ShuLJIIIZ = iEditPageEventsDelegateJy.LJIIIZ()) != null) {
                    interfaceC732710ShuLJIIIZ.show();
                    return;
                }
                return;
            }
            InterfaceC727360SYh interfaceC727360SYh = (InterfaceC727360SYh) this.f.getValue();
            if (interfaceC727360SYh != null) {
                interfaceC727360SYh.cw0(c733600SjL2, new C737920SqJ(SystemClock.elapsedRealtime(), C734540Skr.LIZIZ), null);
            }
            IEditDataDelegate iEditDataDelegate = (IEditDataDelegate) this.b.LJIILIIL(null, IEditDataDelegate.class);
            if (iEditDataDelegate == null) {
                return;
            }
            VideoEditPageMobHelper.LJJJJZI(iEditDataDelegate, "double_tap_sticker");
        }
    }

    @Override // X.InterfaceC733730SjY
    public final void LJIILL(C733600SjL c733600SjL) {
        EditStickerAdaptApi editStickerAdaptApiLJIL;
        EditStickerAdaptApi editStickerAdaptApiLJIL2;
        IEditPageEventsDelegate iEditPageEventsDelegateJy;
        InterfaceC732900SiD editor;
        IEditPageEventsDelegate iEditPageEventsDelegateJy2;
        InterfaceC732900SiD editor2;
        C733600SjL c733600SjL2 = c733600SjL;
        if (ADVEditorExtKt.LJI(c733600SjL2) && (((editStickerAdaptApiLJIL = LJIL()) == null || (iEditPageEventsDelegateJy2 = editStickerAdaptApiLJIL.jy()) == null || (editor2 = iEditPageEventsDelegateJy2.getEditor()) == null || editor2.isPlaying()) && (editStickerAdaptApiLJIL2 = LJIL()) != null && (iEditPageEventsDelegateJy = editStickerAdaptApiLJIL2.jy()) != null && (editor = iEditPageEventsDelegateJy.getEditor()) != null)) {
            editor.pause();
        }
        if (c733600SjL2 != null) {
            MobClickBus.LIZ(new C728060SaP(c733600SjL2));
        }
        C0SZ5 c0sz5 = (C0SZ5) this.g.getValue();
        if (c0sz5 != null) {
            c0sz5.mr();
        }
    }

    @Override // X.InterfaceC733730SjY
    public final void LJIJJ(C733600SjL c733600SjL) {
        InterfaceC730710Seg interfaceC730710Seg;
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        ADVEditorTextStickerAbilityApi advEditorTextStickerAbilityApi;
        C733600SjL c733600SjLFh1;
        IEditPageEventsDelegate iEditPageEventsDelegateJy;
        InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ;
        IEditPageEventsDelegate iEditPageEventsDelegateJy2;
        InterfaceC732900SiD editor;
        C733600SjL c733600SjL2 = c733600SjL;
        if (c733600SjL2 != null && (interfaceC730710Seg = (InterfaceC730710Seg) this.c.getValue()) != null && (interfaceC737140Sp3Hf0 = interfaceC730710Seg.hf0()) != null && (advEditorTextStickerAbilityApi = interfaceC737140Sp3Hf0.getAdvEditorTextStickerAbilityApi()) != null && (c733600SjLFh1 = advEditorTextStickerAbilityApi.fh1(ADVEditorTextStickerAbilityApi.CopyStickerFrom.STICKER_BOX, c733600SjL2)) != null) {
            c733600SjL2.LJLIIL();
            EditStickerAdaptApi editStickerAdaptApi = (EditStickerAdaptApi) this.c.getValue();
            if (editStickerAdaptApi != null && (iEditPageEventsDelegateJy2 = editStickerAdaptApi.jy()) != null && (editor = iEditPageEventsDelegateJy2.getEditor()) != null) {
                editor.LJIIIZ(null, null, ActionType.COPY_TEXT_STICKER.getNameId());
            }
            EditStickerAdaptApi editStickerAdaptApi2 = (EditStickerAdaptApi) this.c.getValue();
            if (editStickerAdaptApi2 != null && (iEditPageEventsDelegateJy = editStickerAdaptApi2.jy()) != null && (interfaceC738070SqYLJIIIIZZ = iEditPageEventsDelegateJy.LJIIIIZZ()) != null) {
                interfaceC738070SqYLJIIIIZZ.h2(c733600SjLFh1);
            }
        }
    }

    @Override // X.InterfaceC733730SjY
    public final void LJIIZILJ(BubbleItemType itemType, C733600SjL c733600SjL) {
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        this.a.LIZ.storeBoolean("read_text_guide_shown", true);
    }

    @Override // X.InterfaceC733730SjY
    public final void LJIIL(C733600SjL c733600SjL, Float f) {
        C733600SjL c733600SjL2 = c733600SjL;
        if (f != null && c733600SjL2 != null) {
            if (f.floatValue() > 1.0f) {
                VideoEditPageMobHelper.LJIILL(c733600SjL2, "zoom_in");
            } else {
                VideoEditPageMobHelper.LJIILL(c733600SjL2, "zoom_out");
            }
        }
    }

    public TextTemplateStickerCallback(C738060SqX keva, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(keva, "keva");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = keva;
        this.b = diContainer;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 307));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 311));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 306));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 312));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 309));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 310));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 308));
    }

    @Override // X.InterfaceC733730SjY
    public final void LJIJI(C733600SjL c733600SjL, boolean z) {
        List<InterfaceC734450Ski> listLJFF;
        List<InterfaceC734450Ski> listLJFF2;
        C733600SjL c733600SjL2 = c733600SjL;
        if (c733600SjL2 != null && !z) {
            if (C0SIO.LIZ()) {
                InterfaceC733950Sju interfaceC733950SjuLJJI = LJJI();
                if (interfaceC733950SjuLJJI != null && (listLJFF2 = interfaceC733950SjuLJJI.LJFF()) != null) {
                    Iterator<T> it = listLJFF2.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC734450Ski) it.next()).LJIIJJI(c733600SjL2);
                    }
                    return;
                }
                return;
            }
            InterfaceC734430Skg interfaceC734430SkgLJJ = LJJ();
            if (interfaceC734430SkgLJJ != null && (listLJFF = interfaceC734430SkgLJJ.LJFF()) != null) {
                Iterator<T> it2 = listLJFF.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC734450Ski) it2.next()).LJIIJJI(c733600SjL2);
                }
            }
        }
    }

    @Override // X.InterfaceC733730SjY
    public final void LJ(C733600SjL c733600SjL, BoundingBoxScene boundingBoxScene) {
        List<InterfaceC734450Ski> listLJFF;
        String str;
        List<InterfaceC734450Ski> listLJFF2;
        TextTemplateStickerModel textTemplateStickerModel;
        TextTemplateStickerModel textTemplateStickerModel2;
        IEditPageEventsDelegate iEditPageEventsDelegateJy;
        InterfaceC732710Shu interfaceC732710ShuLJIIIZ;
        IEditPageEventsDelegate iEditPageEventsDelegateJy2;
        InterfaceC732710Shu interfaceC732710ShuLJIIIZ2;
        C733600SjL c733600SjL2 = c733600SjL;
        if (c733600SjL2 != null) {
            C732290ShE c732290ShE = c733600SjL2.L;
            if (c732290ShE != null && (textTemplateStickerModel2 = c732290ShE.LIZIZ) != null && C733590SjK.LIZ(textTemplateStickerModel2)) {
                if (boundingBoxScene == BoundingBoxScene.ADV) {
                    EditStickerAdaptApi editStickerAdaptApiLJIL = LJIL();
                    if (editStickerAdaptApiLJIL != null && (iEditPageEventsDelegateJy2 = editStickerAdaptApiLJIL.jy()) != null && (interfaceC732710ShuLJIIIZ2 = iEditPageEventsDelegateJy2.LJIIIZ()) != null) {
                        interfaceC732710ShuLJIIIZ2.LIZIZ(c733600SjL2);
                        return;
                    }
                    return;
                }
                EditStickerAdaptApi editStickerAdaptApiLJIL2 = LJIL();
                if (editStickerAdaptApiLJIL2 == null || (iEditPageEventsDelegateJy = editStickerAdaptApiLJIL2.jy()) == null || (interfaceC732710ShuLJIIIZ = iEditPageEventsDelegateJy.LJIIIZ()) == null) {
                    return;
                }
                interfaceC732710ShuLJIIIZ.show();
                return;
            }
            C732290ShE c732290ShE2 = c733600SjL2.L;
            if (c732290ShE2 != null && (textTemplateStickerModel = c732290ShE2.LIZIZ) != null && C733590SjK.LIZJ(textTemplateStickerModel)) {
                return;
            }
            if (C0SIO.LIZ()) {
                InterfaceC733950Sju interfaceC733950SjuLJJI = LJJI();
                if (interfaceC733950SjuLJJI != null && (listLJFF2 = interfaceC733950SjuLJJI.LJFF()) != null) {
                    Iterator<T> it = listLJFF2.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC734450Ski) it.next()).LJIIJJI(c733600SjL2);
                    }
                }
            } else {
                InterfaceC734430Skg interfaceC734430SkgLJJ = LJJ();
                if (interfaceC734430SkgLJJ != null && (listLJFF = interfaceC734430SkgLJJ.LJFF()) != null) {
                    Iterator<T> it2 = listLJFF.iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC734450Ski) it2.next()).LJIIJJI(c733600SjL2);
                    }
                }
            }
            InterfaceC727360SYh interfaceC727360SYh = (InterfaceC727360SYh) this.f.getValue();
            if (interfaceC727360SYh != null) {
                C737920SqJ c737920SqJ = new C737920SqJ(SystemClock.elapsedRealtime(), C734550Sks.LIZIZ);
                if (C724810SOm.LIZ()) {
                    str = "PAGE_TAG_KEYBOARD";
                } else {
                    str = null;
                }
                interfaceC727360SYh.cw0(c733600SjL2, c737920SqJ, str);
            }
            IEditDataDelegate iEditDataDelegate = (IEditDataDelegate) this.b.LJIILIIL(null, IEditDataDelegate.class);
            if (iEditDataDelegate == null) {
                return;
            }
            VideoEditPageMobHelper.LJJJJZI(iEditDataDelegate, "double_tap_sticker");
        }
    }

    @Override // X.InterfaceC733730SjY
    public final void LJIIIIZZ(C733600SjL c733600SjL, BoundingBoxScene boundingBoxScene) {
        List<InterfaceC734450Ski> listLJFF;
        List<InterfaceC734450Ski> listLJFF2;
        List<InterfaceC734450Ski> listLJFF3;
        List<InterfaceC734450Ski> listLJFF4;
        IEditPageEventsDelegate iEditPageEventsDelegateJy;
        InterfaceC732710Shu interfaceC732710ShuLJIIIZ;
        C733600SjL c733600SjL2 = c733600SjL;
        if (c733600SjL2 != null) {
            MobClickBus.LIZ(new C728100SaT(c733600SjL2));
            if (boundingBoxScene == BoundingBoxScene.ADV && ADVEditorExtKt.LJI(c733600SjL2)) {
                EditStickerAdaptApi editStickerAdaptApiLJIL = LJIL();
                if (editStickerAdaptApiLJIL != null && (iEditPageEventsDelegateJy = editStickerAdaptApiLJIL.jy()) != null && (interfaceC732710ShuLJIIIZ = iEditPageEventsDelegateJy.LJIIIZ()) != null) {
                    interfaceC732710ShuLJIIIZ.LIZ(c733600SjL2);
                    return;
                }
                return;
            }
            if (C0SIO.LIZ()) {
                InterfaceC733950Sju interfaceC733950SjuLJJI = LJJI();
                if (interfaceC733950SjuLJJI != null && (listLJFF4 = interfaceC733950SjuLJJI.LJFF()) != null) {
                    Iterator<T> it = listLJFF4.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC734450Ski) it.next()).LJIILJJIL(c733600SjL2, true);
                    }
                }
            } else {
                InterfaceC734430Skg interfaceC734430SkgLJJ = LJJ();
                if (interfaceC734430SkgLJJ != null && (listLJFF = interfaceC734430SkgLJJ.LJFF()) != null) {
                    Iterator<T> it2 = listLJFF.iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC734450Ski) it2.next()).LJIILJJIL(c733600SjL2, true);
                    }
                }
            }
            InterfaceC734140SkD interfaceC734140SkD = (InterfaceC734140SkD) this.d.getValue();
            if (interfaceC734140SkD != null) {
                interfaceC734140SkD.o71(c733600SjL2, 1001);
            }
            if (C0SIO.LIZ()) {
                InterfaceC733950Sju interfaceC733950SjuLJJI2 = LJJI();
                if (interfaceC733950SjuLJJI2 == null || (listLJFF3 = interfaceC733950SjuLJJI2.LJFF()) == null) {
                    return;
                }
                Iterator<T> it3 = listLJFF3.iterator();
                while (it3.hasNext()) {
                    ((InterfaceC734450Ski) it3.next()).LJIIJ();
                }
                return;
            }
            InterfaceC734430Skg interfaceC734430SkgLJJ2 = LJJ();
            if (interfaceC734430SkgLJJ2 == null || (listLJFF2 = interfaceC734430SkgLJJ2.LJFF()) == null) {
                return;
            }
            Iterator<T> it4 = listLJFF2.iterator();
            while (it4.hasNext()) {
                ((InterfaceC734450Ski) it4.next()).LJIIJ();
            }
        }
    }

    @Override // X.InterfaceC733730SjY
    public final void LJIILIIL(BubbleItemType itemType, C733600SjL c733600SjL) {
        boolean zIsLogin;
        String str;
        ImageView imageView;
        InterfaceC497690JWy accountService;
        EditStickerAdaptApi editStickerAdaptApiLJIL;
        IEditPageEventsDelegate iEditPageEventsDelegateJy;
        InterfaceC732710Shu interfaceC732710ShuLJIIIZ;
        C733600SjL c733600SjL2 = c733600SjL;
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        if (c733600SjL2 != null) {
            int i = C733640SjP.LIZ[itemType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5 && (editStickerAdaptApiLJIL = LJIL()) != null && (iEditPageEventsDelegateJy = editStickerAdaptApiLJIL.jy()) != null && (interfaceC732710ShuLJIIIZ = iEditPageEventsDelegateJy.LJIIIZ()) != null) {
                                interfaceC732710ShuLJIIIZ.show();
                                return;
                            }
                            return;
                        }
                        MobClickBus.LIZ(new C728100SaT(c733600SjL2));
                        InterfaceC734140SkD interfaceC734140SkD = (InterfaceC734140SkD) this.d.getValue();
                        if (interfaceC734140SkD == null) {
                            return;
                        }
                        interfaceC734140SkD.o71(c733600SjL2, 0);
                        return;
                    }
                    Object objLJII = this.b.LJII(null, FragmentActivity.class);
                    Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
                    Context context = (Context) objLJII;
                    InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
                    if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
                        zIsLogin = accountService.isLogin();
                    } else {
                        zIsLogin = false;
                    }
                    C420420GTt c420420GTt = new C420420GTt(zIsLogin);
                    if (!zIsLogin) {
                        CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(context, "video_edit_page", (String) null, 12));
                        return;
                    }
                    if (!C1894240zHf.LIZIZ(c733600SjL2.S.getAudioText())) {
                        CreativeStyleToastFactory.LIZJ(context, context.getString(R.string.__res_0x7f1120fa));
                        return;
                    }
                    InterfaceC737250SpE interfaceC737250SpE = (InterfaceC737250SpE) this.b.LJIILIIL(null, InterfaceC737250SpE.class);
                    C737340SpN c737340SpN = (C737340SpN) this.b.LJIILIIL(null, C737340SpN.class);
                    if (interfaceC737250SpE != null) {
                        if (c737340SpN != null) {
                            imageView = c737340SpN.LIZ;
                        } else {
                            imageView = null;
                        }
                        interfaceC737250SpE.u8(imageView);
                        interfaceC737250SpE.Rf(false, c733600SjL2, C744300T1l.LJIIZILJ(c733600SjL2.S.getReadTextList()));
                    }
                    VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) this.b.LJIILIIL(null, VideoPublishEditModel.class);
                    if (videoPublishEditModel != null) {
                        if (videoPublishEditModel.isTextMode) {
                            str = "text_mode";
                        } else {
                            str = "general_mode";
                        }
                        ReadTextMobHelper.LIZ(new ShortVideoCommonParams(videoPublishEditModel.getEditReportModel().getShootWay(), VideoPublishEditModelExtKt.LJIJJ(videoPublishEditModel), VideoPublishEditModelExtKt.LJIL(videoPublishEditModel), videoPublishEditModel.getEditContextModel().getCreationId(), videoPublishEditModel.getEditReportModel().getEnterFrom(), "text_popup", str, null, null, null, null, null, null, null, 16256));
                        if (interfaceC737250SpE == null) {
                            return;
                        }
                        interfaceC737250SpE.Zy();
                        return;
                    }
                    IEditDataDelegate iEditDataDelegate = (IEditDataDelegate) this.b.LJIILIIL(null, IEditDataDelegate.class);
                    if (iEditDataDelegate == null) {
                        return;
                    }
                    ReadTextMobHelper.LIZ(new ShortVideoCommonParams(iEditDataDelegate.getShortVideoContext().getEditReportModel().getShootWay(), iEditDataDelegate.getMobData().getContentSource(), iEditDataDelegate.getMobData().getContentType(), iEditDataDelegate.getShortVideoContext().getEditContextModel().getCreationId(), iEditDataDelegate.getShortVideoContext().getEditReportModel().getEnterFrom(), "text_popup", "general_mode", null, null, null, null, null, null, Boolean.valueOf(C0T61.LJ(iEditDataDelegate).isSocialCamera()), 8064));
                    return;
                }
                Object objLJII2 = this.b.LJII(null, InterfaceC734440Skh.class);
                Intrinsics.checkNotNullExpressionValue(objLJII2, "get(...)");
                ((InterfaceC734440Skh) objLJII2).Um(new C733520SjD(c733600SjL2));
                MobClickBus.LIZ(new C728090SaS(c733600SjL2));
                VideoPublishEditModel videoPublishEditModel2 = (VideoPublishEditModel) this.b.LJIILIIL(null, VideoPublishEditModel.class);
                if (videoPublishEditModel2 != null) {
                    VideoEditPageMobHelper.LLFII(videoPublishEditModel2, false, c733600SjL2.S.getHasReadTextAudio());
                    return;
                }
                IEditDataDelegate iEditDataDelegate2 = (IEditDataDelegate) this.b.LJIILIIL(null, IEditDataDelegate.class);
                if (iEditDataDelegate2 == null) {
                    return;
                }
                VideoEditPageMobHelper.LLFZ(iEditDataDelegate2, false, c733600SjL2.S.getHasReadTextAudio());
                return;
            }
            InterfaceC727360SYh interfaceC727360SYh = (InterfaceC727360SYh) this.f.getValue();
            if (interfaceC727360SYh != null) {
                interfaceC727360SYh.cw0(c733600SjL2, new C737920SqJ(SystemClock.elapsedRealtime(), C734530Skq.LIZIZ), null);
            }
            IEditDataDelegate iEditDataDelegate3 = (IEditDataDelegate) this.b.LJIILIIL(null, IEditDataDelegate.class);
            if (iEditDataDelegate3 == null) {
                return;
            }
            VideoEditPageMobHelper.LJJJJZI(iEditDataDelegate3, "click_edit");
        }
    }
}

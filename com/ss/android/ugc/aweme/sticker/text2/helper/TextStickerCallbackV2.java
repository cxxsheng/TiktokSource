package com.ss.android.ugc.aweme.sticker.text2.helper;

import X.C01IV;
import X.C01IW;
import X.C0SIO;
import X.C0SZ5;
import X.C0T61;
import X.C1894240zHf;
import X.C1G59;
import X.C2268221DjV;
import X.C418520GMl;
import X.C420420GTt;
import X.C430240GnD;
import X.C724810SOm;
import X.C728060SaP;
import X.C728090SaS;
import X.C733530SjE;
import X.C733850Sjk;
import X.C734410Ske;
import X.C734530Skq;
import X.C734540Skr;
import X.C737340SpN;
import X.C737920SqJ;
import X.C738060SqX;
import X.C744300T1l;
import X.InterfaceC497690JWy;
import X.InterfaceC727360SYh;
import X.InterfaceC730710Seg;
import X.InterfaceC732660Shp;
import X.InterfaceC732900SiD;
import X.InterfaceC733730SjY;
import X.InterfaceC733950Sju;
import X.InterfaceC734140SkD;
import X.InterfaceC734430Skg;
import X.InterfaceC734440Skh;
import X.InterfaceC734450Ski;
import X.InterfaceC737140Sp3;
import X.InterfaceC737250SpE;
import X.InterfaceC738070SqY;
import X.InterfaceC765020Tsv;
import android.content.Context;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.model.ShortVideoCommonParams;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerAbilityApi;
import com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerEditorApi;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.gamora.editor.sticker.read.ReadTextMobHelper;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.mob.bus.MobClickBus;
import com.ss.android.ugc.tools.sticker.boundingbox.BoundingBoxScene;
import com.ss.android.ugc.tools.sticker.bubble.BubbleItemType;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import com.ss.ugc.android.editor.core.listener.ActionType;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class TextStickerCallbackV2 implements InterfaceC733730SjY<TextStickerV2> {
    public final C738060SqX a;
    public final ObjectContainer b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;

    @Override // X.InterfaceC733730SjY
    public final boolean LIZ(int i) {
        return false;
    }

    public final InterfaceC733950Sju LJIL() {
        InterfaceC732660Shp interfaceC732660Shp = (InterfaceC732660Shp) this.j.getValue();
        if (interfaceC732660Shp != null) {
            return interfaceC732660Shp.Xw0();
        }
        return null;
    }

    @Override // X.InterfaceC733730SjY
    public final boolean L9() {
        if (C0SIO.LIZ()) {
            InterfaceC733950Sju interfaceC733950SjuLJIL = LJIL();
            if (interfaceC733950SjuLJIL == null) {
                return false;
            }
            return Intrinsics.areEqual(interfaceC733950SjuLJIL.LJIIIIZZ(), Boolean.TRUE);
        }
        InterfaceC734430Skg interfaceC734430Skg = (InterfaceC734430Skg) this.i.getValue();
        if (interfaceC734430Skg == null || !interfaceC734430Skg.LJIIIIZZ()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC733730SjY
    public final boolean LIZIZ() {
        if (C0SIO.LIZ()) {
            InterfaceC733950Sju interfaceC733950SjuLJIL = LJIL();
            if (interfaceC733950SjuLJIL == null) {
                return false;
            }
            return Intrinsics.areEqual(interfaceC733950SjuLJIL.LIZIZ(), Boolean.TRUE);
        }
        InterfaceC734430Skg interfaceC734430Skg = (InterfaceC734430Skg) this.i.getValue();
        if (interfaceC734430Skg == null || !interfaceC734430Skg.LIZIZ()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC733730SjY
    public final boolean LIZJ() {
        if (C0SIO.LIZ()) {
            InterfaceC733950Sju interfaceC733950SjuLJIL = LJIL();
            if (interfaceC733950SjuLJIL == null) {
                return false;
            }
            return Intrinsics.areEqual(interfaceC733950SjuLJIL.LIZJ(), Boolean.TRUE);
        }
        InterfaceC734430Skg interfaceC734430Skg = (InterfaceC734430Skg) this.i.getValue();
        if (interfaceC734430Skg == null || !interfaceC734430Skg.LIZJ()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC733730SjY
    public final void LIZLLL(TextStickerV2 textStickerV2) {
        C734410Ske.LJFF = false;
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJFF(TextStickerV2 textStickerV2) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJI(TextStickerV2 textStickerV2) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIIIZ(TextStickerV2 textStickerV2) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIIJJI(BaseSticker baseSticker) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIILJJIL(TextStickerV2 textStickerV2) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIILLIIL(TextStickerV2 textStickerV2) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIJJLI(TextStickerV2 textStickerV2) {
    }

    @Override // X.InterfaceC733730SjY
    public final void LJIIJ(TextStickerV2 textStickerV2) {
        TextStickerV2 textStickerV22 = textStickerV2;
        if (textStickerV22 != null) {
            ((InterfaceC734140SkD) this.c.getValue()).uk1(textStickerV22);
        }
    }

    @Override // X.InterfaceC733730SjY
    public final void LJIJ(TextStickerV2 textStickerV2) {
        C0SZ5 c0sz5 = (C0SZ5) this.e.getValue();
        if (c0sz5 != null) {
            c0sz5.hideBubble();
        }
    }

    @Override // X.InterfaceC733730SjY
    public final void LJIILL(TextStickerV2 textStickerV2) {
        TextStickerV2 textStickerV22 = textStickerV2;
        if (textStickerV22 != null) {
            MobClickBus.LIZ(new C728060SaP(textStickerV22));
        }
        C0SZ5 c0sz5 = (C0SZ5) this.e.getValue();
        if (c0sz5 != null) {
            c0sz5.mr();
        }
    }

    @Override // X.InterfaceC733730SjY
    public final void LJII(TextStickerV2 textStickerV2) {
        TextStickerV2 textStickerV22 = textStickerV2;
        if (textStickerV22 != null) {
            C737920SqJ c737920SqJ = new C737920SqJ(SystemClock.elapsedRealtime(), C734540Skr.LIZIZ);
            if (textStickerV22.a.LJJIJLIJ && !C724810SOm.LIZ()) {
                ADVEditorTextStickerEditorApi aDVEditorTextStickerEditorApi = (ADVEditorTextStickerEditorApi) this.f.getValue();
                if (aDVEditorTextStickerEditorApi != null) {
                    aDVEditorTextStickerEditorApi.h81(ADVEditorTextStickerEditorApi.ShowEditorFrom.DOUBLE_CLICK, c737920SqJ, textStickerV22, null);
                    return;
                }
                return;
            }
            InterfaceC727360SYh interfaceC727360SYh = (InterfaceC727360SYh) this.d.getValue();
            if (interfaceC727360SYh != null) {
                interfaceC727360SYh.cw0(textStickerV22, c737920SqJ, null);
            }
            IEditDataDelegate iEditDataDelegate = (IEditDataDelegate) this.b.LJIILIIL(null, IEditDataDelegate.class);
            if (iEditDataDelegate == null) {
                return;
            }
            VideoEditPageMobHelper.LJJJJZI(iEditDataDelegate, "double_tap_sticker");
        }
    }

    @Override // X.InterfaceC733730SjY
    public final void LJIJJ(TextStickerV2 textStickerV2) {
        InterfaceC730710Seg interfaceC730710Seg;
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        ADVEditorTextStickerAbilityApi advEditorTextStickerAbilityApi;
        TextStickerV2 textStickerV2Y71;
        IEditPageEventsDelegate iEditPageEventsDelegateJy;
        InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ;
        IEditPageEventsDelegate iEditPageEventsDelegateJy2;
        InterfaceC732900SiD editor;
        TextStickerV2 textStickerV22 = textStickerV2;
        if (textStickerV22 != null && (interfaceC730710Seg = (InterfaceC730710Seg) this.g.getValue()) != null && (interfaceC737140Sp3Hf0 = interfaceC730710Seg.hf0()) != null && (advEditorTextStickerAbilityApi = interfaceC737140Sp3Hf0.getAdvEditorTextStickerAbilityApi()) != null && (textStickerV2Y71 = advEditorTextStickerAbilityApi.Y71(ADVEditorTextStickerAbilityApi.CopyStickerFrom.STICKER_BOX, textStickerV22)) != null) {
            textStickerV22.LJLIIL();
            EditStickerAdaptApi editStickerAdaptApi = (EditStickerAdaptApi) this.g.getValue();
            if (editStickerAdaptApi != null && (iEditPageEventsDelegateJy2 = editStickerAdaptApi.jy()) != null && (editor = iEditPageEventsDelegateJy2.getEditor()) != null) {
                editor.LJIIIZ(null, null, ActionType.COPY_TEXT_STICKER.getNameId());
            }
            EditStickerAdaptApi editStickerAdaptApi2 = (EditStickerAdaptApi) this.g.getValue();
            if (editStickerAdaptApi2 != null && (iEditPageEventsDelegateJy = editStickerAdaptApi2.jy()) != null && (interfaceC738070SqYLJIIIIZZ = iEditPageEventsDelegateJy.LJIIIIZZ()) != null) {
                interfaceC738070SqYLJIIIIZZ.h2(textStickerV2Y71);
            }
        }
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIIL(TextStickerV2 textStickerV2, Float f) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIJI(TextStickerV2 textStickerV2, boolean z) {
    }

    @Override // X.InterfaceC733730SjY
    public final void LJIIZILJ(BubbleItemType itemType, TextStickerV2 textStickerV2) {
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        this.a.LIZ.storeBoolean("read_text_guide_shown", true);
    }

    public TextStickerCallbackV2(C738060SqX keva, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(keva, "keva");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = keva;
        this.b = diContainer;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 304));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 305));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 302));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 298));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 299));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 301));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 303));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 300));
    }

    @Override // X.InterfaceC733730SjY
    public final void LJ(TextStickerV2 textStickerV2, BoundingBoxScene boundingBoxScene) {
        TextStickerV2 textStickerV22 = textStickerV2;
        if (textStickerV22 != null) {
            C737920SqJ c737920SqJ = new C737920SqJ(SystemClock.elapsedRealtime(), C734540Skr.LIZIZ);
            if (textStickerV22.a.LJJIJLIJ && !C724810SOm.LIZ()) {
                ADVEditorTextStickerEditorApi aDVEditorTextStickerEditorApi = (ADVEditorTextStickerEditorApi) this.f.getValue();
                if (aDVEditorTextStickerEditorApi != null) {
                    aDVEditorTextStickerEditorApi.h81(ADVEditorTextStickerEditorApi.ShowEditorFrom.DOUBLE_CLICK, c737920SqJ, textStickerV22, null);
                    return;
                }
                return;
            }
            InterfaceC727360SYh interfaceC727360SYh = (InterfaceC727360SYh) this.d.getValue();
            if (interfaceC727360SYh != null) {
                interfaceC727360SYh.cw0(textStickerV22, c737920SqJ, "PAGE_TAG_KEYBOARD");
            }
            CreationData creationData = (CreationData) this.b.LJIILIIL(null, CreationData.class);
            if (creationData == null) {
                return;
            }
            VideoEditPageMobHelper.LJJJJZ(creationData, "double_tap_sticker", true, false);
        }
    }

    @Override // X.InterfaceC733730SjY
    public final void LJIIIIZZ(TextStickerV2 textStickerV2, BoundingBoxScene boundingBoxScene) {
        List<InterfaceC734450Ski> listLJFF;
        List<InterfaceC734450Ski> listLJFF2;
        TextStickerV2 textStickerV22 = textStickerV2;
        if (textStickerV22 != null) {
            if (boundingBoxScene != BoundingBoxScene.ADV) {
                ((InterfaceC734140SkD) this.c.getValue()).p41(textStickerV22, 1001);
            }
            if (C0SIO.LIZ()) {
                InterfaceC733950Sju interfaceC733950SjuLJIL = LJIL();
                if (interfaceC733950SjuLJIL != null && (listLJFF2 = interfaceC733950SjuLJIL.LJFF()) != null) {
                    Iterator<T> it = listLJFF2.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC734450Ski) it.next()).LJIIJ();
                    }
                    return;
                }
                return;
            }
            InterfaceC734430Skg interfaceC734430Skg = (InterfaceC734430Skg) this.i.getValue();
            if (interfaceC734430Skg != null && (listLJFF = interfaceC734430Skg.LJFF()) != null) {
                Iterator<T> it2 = listLJFF.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC734450Ski) it2.next()).LJIIJ();
                }
            }
        }
    }

    @Override // X.InterfaceC733730SjY
    public final void LJIILIIL(BubbleItemType itemType, TextStickerV2 textStickerV2) {
        boolean zIsLogin;
        String str;
        InterfaceC497690JWy accountService;
        TextStickerV2 textStickerV22 = textStickerV2;
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        if (textStickerV22 != null) {
            int i = C733850Sjk.LIZ[itemType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            ((InterfaceC734140SkD) this.c.getValue()).d8(textStickerV22);
                        }
                    } else {
                        C1G59.LJIILIIL(C418520GMl.LIZIZ, "[ReadText] EditStickerScene.onClickReadText!");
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
                        if (!C1894240zHf.LIZIZ(textStickerV22.R.getAudioText())) {
                            CreativeStyleToastFactory.LIZJ(context, context.getString(R.string.__res_0x7f1120fa));
                            return;
                        }
                        InterfaceC737250SpE interfaceC737250SpE = (InterfaceC737250SpE) this.b.LJIILIIL(null, InterfaceC737250SpE.class);
                        if (interfaceC737250SpE == null) {
                            return;
                        }
                        Object objLJII2 = this.b.LJII(null, C737340SpN.class);
                        Intrinsics.checkNotNullExpressionValue(objLJII2, "get(...)");
                        interfaceC737250SpE.u8(((C737340SpN) objLJII2).LIZ);
                        interfaceC737250SpE.Rf(false, textStickerV22, C744300T1l.LJIIZILJ(textStickerV22.R.getReadTextList()));
                        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) this.b.LJIILIIL(null, VideoPublishEditModel.class);
                        if (videoPublishEditModel != null) {
                            if (videoPublishEditModel.isTextMode) {
                                str = "text_mode";
                            } else {
                                str = "general_mode";
                            }
                            ReadTextMobHelper.LIZ(new ShortVideoCommonParams(videoPublishEditModel.getEditReportModel().getShootWay(), VideoPublishEditModelExtKt.LJIJJ(videoPublishEditModel), VideoPublishEditModelExtKt.LJIL(videoPublishEditModel), videoPublishEditModel.getEditContextModel().getCreationId(), videoPublishEditModel.getEditReportModel().getEnterFrom(), "text_popup", str, null, null, null, null, null, null, null, 16256));
                        } else {
                            IEditDataDelegate iEditDataDelegate = (IEditDataDelegate) this.b.LJIILIIL(null, IEditDataDelegate.class);
                            if (iEditDataDelegate != null) {
                                ReadTextMobHelper.LIZ(new ShortVideoCommonParams(iEditDataDelegate.getShortVideoContext().getEditReportModel().getShootWay(), iEditDataDelegate.getMobData().getContentSource(), iEditDataDelegate.getMobData().getContentType(), iEditDataDelegate.getShortVideoContext().getEditContextModel().getCreationId(), iEditDataDelegate.getShortVideoContext().getEditReportModel().getEnterFrom(), "text_popup", "general_mode", null, null, null, null, null, null, Boolean.valueOf(C0T61.LJ(iEditDataDelegate).isSocialCamera()), 8064));
                            }
                        }
                    }
                } else {
                    MobClickBus.LIZ(new C728090SaS(textStickerV22));
                    VideoPublishEditModel videoPublishEditModel2 = (VideoPublishEditModel) this.b.LJIILIIL(null, VideoPublishEditModel.class);
                    if (videoPublishEditModel2 != null) {
                        VideoEditPageMobHelper.LLFII(videoPublishEditModel2, false, textStickerV22.R.getHasReadTextAudio());
                    } else {
                        IEditDataDelegate iEditDataDelegate2 = (IEditDataDelegate) this.b.LJIILIIL(null, IEditDataDelegate.class);
                        if (iEditDataDelegate2 != null) {
                            VideoEditPageMobHelper.LLFZ(iEditDataDelegate2, false, textStickerV22.R.getHasReadTextAudio());
                        }
                    }
                    InterfaceC734440Skh interfaceC734440Skh = (InterfaceC734440Skh) this.b.LJIILIIL(null, InterfaceC734440Skh.class);
                    if (interfaceC734440Skh != null) {
                        interfaceC734440Skh.Um(new C733530SjE(textStickerV22));
                    }
                }
            } else {
                C737920SqJ c737920SqJ = new C737920SqJ(SystemClock.elapsedRealtime(), C734530Skq.LIZIZ);
                if (textStickerV22.a.LJJIJLIJ && !C724810SOm.LIZ()) {
                    ADVEditorTextStickerEditorApi aDVEditorTextStickerEditorApi = (ADVEditorTextStickerEditorApi) this.f.getValue();
                    if (aDVEditorTextStickerEditorApi != null) {
                        aDVEditorTextStickerEditorApi.h81(ADVEditorTextStickerEditorApi.ShowEditorFrom.EDIT_CLICK, c737920SqJ, textStickerV22, null);
                    }
                } else {
                    InterfaceC727360SYh interfaceC727360SYh = (InterfaceC727360SYh) this.d.getValue();
                    if (interfaceC727360SYh != null) {
                        interfaceC727360SYh.cw0(textStickerV22, c737920SqJ, null);
                    }
                    IEditDataDelegate iEditDataDelegate3 = (IEditDataDelegate) this.b.LJIILIIL(null, IEditDataDelegate.class);
                    if (iEditDataDelegate3 != null) {
                        VideoEditPageMobHelper.LJJJJZI(iEditDataDelegate3, "click_edit");
                    }
                }
            }
            String str2 = C734410Ske.LIZ;
            C01IV c01iv = (C01IV) ABManager.getInstance().getValueSafely(true, "AWEBubbleShowAutomaticallyABFile", 31744, C01IV.class, C01IW.LIZ);
            if (c01iv != null && c01iv.LIZ() && C734410Ske.LJFF) {
                Keva keva = C734410Ske.LJ;
                if (!keva.getBoolean(C734410Ske.LIZLLL, false)) {
                    keva.storeInt(C734410Ske.LIZ, 0);
                    keva.storeInt(C734410Ske.LIZIZ, 0);
                    keva.storeLong(C734410Ske.LIZJ, System.currentTimeMillis() / 1000);
                }
            }
        }
    }
}

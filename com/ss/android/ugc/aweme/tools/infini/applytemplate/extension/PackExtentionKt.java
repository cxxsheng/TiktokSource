package com.ss.android.ugc.aweme.tools.infini.applytemplate.extension;

import X.C731830SgU;
import X.C732690Shs;
import X.C733480Sj9;
import X.C733600SjL;
import X.InterfaceC730710Seg;
import X.InterfaceC732660Shp;
import X.InterfaceC733950Sju;
import X.InterfaceC737140Sp3;
import X.InterfaceC741680SwN;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class PackExtentionKt {
    public static final void LIZ(InterfaceC741680SwN interfaceC741680SwN, PreviewRenderInfo previewRenderInfo, InfiniWindowsPreviewApi infiniWindowApi, InterfaceC730710Seg interfaceC730710Seg, EditStickerAdaptApi editStickerAdaptApi) {
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        InterfaceC732660Shp editStickerServiceApi;
        InterfaceC733950Sju interfaceC733950SjuM6;
        List<BaseSticker> listLJLLI;
        InterfaceC732660Shp editStickerServiceApi2;
        InterfaceC733950Sju interfaceC733950SjuM62;
        List<BaseSticker> listLJLLI2;
        InterfaceC732660Shp editStickerServiceApi3;
        InterfaceC733950Sju interfaceC733950SjuM63;
        List<BaseSticker> listLJLLI3;
        InterfaceC732660Shp editStickerServiceApi4;
        InterfaceC733950Sju interfaceC733950SjuM64;
        StickerContainer container;
        Intrinsics.checkNotNullParameter(interfaceC741680SwN, "<this>");
        Intrinsics.checkNotNullParameter(infiniWindowApi, "infiniWindowApi");
        if (previewRenderInfo == null) {
            return;
        }
        Pair<Integer, Integer> pairLIZIZ = C732690Shs.LIZIZ(infiniWindowApi);
        int canvasWidthOnSurface = previewRenderInfo.getCanvasWidthOnSurface();
        int canvasHeightOnSurface = previewRenderInfo.getCanvasHeightOnSurface();
        C731830SgU c731830SgU = C731830SgU.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" canvas size : ");
        sb.append(canvasWidthOnSurface);
        sb.append(" height: ");
        sb.append(canvasHeightOnSurface);
        c731830SgU.LJIIJ(StringBuilderCache.release(sb));
        boolean z = false;
        if (interfaceC730710Seg != null) {
            InterfaceC737140Sp3 interfaceC737140Sp3Hf02 = interfaceC730710Seg.hf0();
            if (interfaceC737140Sp3Hf02 != null && (editStickerServiceApi4 = interfaceC737140Sp3Hf02.getEditStickerServiceApi()) != null && (interfaceC733950SjuM64 = editStickerServiceApi4.M6(interfaceC741680SwN.getData().getUuid())) != null && (container = interfaceC733950SjuM64.getContainer()) != null) {
                float fIntValue = (pairLIZIZ.getSecond().intValue() - canvasHeightOnSurface) / 2.0f;
                RectF rectF = new RectF(0, fIntValue, canvasWidthOnSurface, canvasHeightOnSurface + fIntValue);
                Object parent = container.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) parent, R.id.lva);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                    layoutParams2.width = (int) rectF.width();
                    layoutParams2.gravity = 1;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams2);
                }
                container.LJ(new ALambdaS848S0100000_17(rectF, 444));
            }
            if (interfaceC730710Seg != null) {
                InterfaceC737140Sp3 interfaceC737140Sp3Hf03 = interfaceC730710Seg.hf0();
                if (interfaceC737140Sp3Hf03 != null && (editStickerServiceApi3 = interfaceC737140Sp3Hf03.getEditStickerServiceApi()) != null && (interfaceC733950SjuM63 = editStickerServiceApi3.M6(interfaceC741680SwN.getData().getUuid())) != null && (listLJLLI3 = interfaceC733950SjuM63.LJLLI()) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listLJLLI3) {
                        if (obj instanceof C733480Sj9) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        C733480Sj9 c733480Sj9 = (C733480Sj9) it.next();
                        if (!c733480Sj9.L.LIZIZ.getInPixelTemplate()) {
                            c733480Sj9.f2231O.LJJIIZ().LJIIIIZZ(0.0f, 0.0f);
                        }
                        c733480Sj9.LJLIIL();
                    }
                }
                InterfaceC737140Sp3 interfaceC737140Sp3Hf04 = interfaceC730710Seg.hf0();
                if (interfaceC737140Sp3Hf04 != null && (editStickerServiceApi2 = interfaceC737140Sp3Hf04.getEditStickerServiceApi()) != null && (interfaceC733950SjuM62 = editStickerServiceApi2.M6(interfaceC741680SwN.getData().getUuid())) != null && (listLJLLI2 = interfaceC733950SjuM62.LJLLI()) != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : listLJLLI2) {
                        if (obj2 instanceof C733600SjL) {
                            arrayList2.add(obj2);
                        }
                    }
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        C733600SjL c733600SjL = (C733600SjL) it2.next();
                        if (!c733600SjL.L.LIZIZ.getInPixelTemplate()) {
                            c733600SjL.L.LIZIZ.setWidth(0.0f);
                            c733600SjL.L.LIZIZ.setHeight(0.0f);
                            c733600SjL.L0.LJJIII().LJIJJ();
                        }
                        c733600SjL.LJLIIL();
                    }
                }
            }
        }
        if (editStickerAdaptApi != null) {
            editStickerAdaptApi.QW0(true);
            editStickerAdaptApi.SI0(interfaceC741680SwN.getData().getUuid());
        }
        if (canvasHeightOnSurface != pairLIZIZ.getSecond().intValue()) {
            z = true;
        }
        if (interfaceC730710Seg != null && (interfaceC737140Sp3Hf0 = interfaceC730710Seg.hf0()) != null && (editStickerServiceApi = interfaceC737140Sp3Hf0.getEditStickerServiceApi()) != null && (interfaceC733950SjuM6 = editStickerServiceApi.M6(interfaceC741680SwN.getData().getUuid())) != null && (listLJLLI = interfaceC733950SjuM6.LJLLI()) != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : listLJLLI) {
                if (obj3 instanceof TextStickerV2) {
                    arrayList3.add(obj3);
                }
            }
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                ((BaseSticker) it3.next()).o = z;
            }
        }
    }
}

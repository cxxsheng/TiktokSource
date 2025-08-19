package com.ss.android.ugc.aweme.album.ui.mixed;

import X.C02ZB;
import X.C0QWA;
import X.C0QWI;
import X.C0QWK;
import X.C0QWL;
import X.C1879550yty;
import X.C675960QWp;
import X.InterfaceC672920QKx;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.creationkit.jni.NPDynamicSlotInfo;
import com.bytedance.creationkit.jni.NPDynamicSlotUtil;
import com.bytedance.creationkit.jni.NPFollowShootParam;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.nle.editor_jni.NLEPoint;
import com.bytedance.ies.nle.editor_jni.NLEStyClip;
import com.ss.android.ugc.aweme.album.check.MediaCheckHelper;
import com.ss.android.ugc.aweme.album.extra.CutSameVideoImageExtraData;
import com.ss.android.ugc.aweme.album.extra.CutSameVideoImageMixedAdapter;
import com.ss.android.ugc.aweme.album.importpipeline.Tarot;
import com.ss.android.ugc.aweme.album.importpipeline.TarotV2;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.template.GenericTemplateMaterialSorterMob;
import com.ss.ugc.aweme.pixelplastic.ItemCrop;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS429S0000000_16;
import kotlin.jvm.internal.ALambdaS953S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AlbumPageTemplateDragHandler extends C0QWI {
    public final InterfaceC672920QKx LIZ;
    public final Tarot LIZIZ;
    public final TarotV2 LIZJ;
    public final CutSameVideoImageMixedAdapter LIZLLL;
    public final MediaCheckHelper LJ;
    public final ArrayList<CutSameVideoImageExtraData> LJFF;
    public final AvAlbumModel LJI;

    @Override // X.C0QWI
    public final Object LIZ(int i, int i2, Continuation<? super C0QWA> continuation) {
        return LJFF(this, i, i2, continuation);
    }

    @Override // X.C0QWI
    public final void LIZLLL(int i, int i2) {
        this.LIZLLL.LLLLZLL(i, i2);
    }

    @Override // X.C0QWI
    public final C0QWK LJ(int i, int i2) {
        this.LIZLLL.LLLLZLL(i, i2);
        return C0QWL.LIZ;
    }

    @Override // X.C0QWI
    public final boolean LIZIZ(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        MediaModel mediaModel;
        String fileLocalUriPath;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        ArrayList<CutSameVideoImageExtraData> arrayList = this.LJFF;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<CutSameVideoImageExtraData> it = arrayList.iterator();
            while (it.hasNext()) {
                if (it.next().e) {
                    return false;
                }
            }
        }
        List<MyMediaModel> listLLLLLLLLL = this.LIZLLL.LLLLLLLLL();
        if (((ArrayList) listLLLLLLLLL).size() >= 2 && (mediaModel = (MediaModel) CollectionsKt___CollectionsKt.getOrNull(listLLLLLLLLL, viewHolder.getAdapterPosition())) != null && (fileLocalUriPath = mediaModel.getFileLocalUriPath()) != null && fileLocalUriPath.length() != 0) {
            return true;
        }
        return false;
    }

    @Override // X.C0QWI
    public final void LIZJ(int i, int i2, boolean z) {
        CKGenericTemplateModel cKGenericTemplateModel;
        String str;
        String template_id;
        String str2;
        String strLJIIIZ;
        AvAlbumModel avAlbumModel;
        List<PixelRequireMaterial> list;
        String strLIZIZ;
        AvAlbumModel avAlbumModel2 = this.LJI;
        Object obj = null;
        if (avAlbumModel2 != null) {
            cKGenericTemplateModel = avAlbumModel2.a5;
        } else {
            cKGenericTemplateModel = null;
        }
        if (avAlbumModel2 != null) {
            str = avAlbumModel2.c;
        } else {
            str = null;
        }
        if (cKGenericTemplateModel == null || (template_id = cKGenericTemplateModel.getTemplate_id()) == null) {
            template_id = "";
        }
        if (avAlbumModel2 != null) {
            str2 = avAlbumModel2.m4;
        } else {
            str2 = null;
        }
        if (cKGenericTemplateModel != null) {
            strLJIIIZ = ExtensionKt.LJIIIZ(cKGenericTemplateModel);
            Map<String, Object> business_data = cKGenericTemplateModel.getBusiness_data();
            if (business_data != null) {
                obj = business_data.get("provider");
            }
        } else {
            strLJIIIZ = null;
        }
        GenericTemplateMaterialSorterMob.LIZ(str, "album_page", template_id, str2, strLJIIIZ, String.valueOf(obj), z);
        if (z && (avAlbumModel = this.LJI) != null && (list = avAlbumModel.b5) != null) {
            C02ZB.LIZ(i, i2, list, new ALambdaS953S0100000_16(this, 13), AFLambdaS429S0000000_16.get$arr$(2));
            CKGenericTemplateModel cKGenericTemplateModel2 = this.LJI.a5;
            if (cKGenericTemplateModel2 != null && (strLIZIZ = C1879550yty.LIZIZ(cKGenericTemplateModel2)) != null) {
                Pair<Integer, Integer> pairLIZIZ = C02ZB.LIZIZ(i, i2);
                int iIntValue = pairLIZIZ.getFirst().intValue();
                int iIntValue2 = pairLIZIZ.getSecond().intValue() + 1;
                List<PixelRequireMaterial> listSubList = list.subList(iIntValue, iIntValue2);
                ArrayList arrayList = new ArrayList();
                if (listSubList != null) {
                    for (PixelRequireMaterial pixelRequireMaterial : listSubList) {
                        NPFollowShootParam nPFollowShootParam = new NPFollowShootParam();
                        arrayList.add(nPFollowShootParam);
                        nPFollowShootParam.setMutableSlotID(pixelRequireMaterial.getMutableSlotId());
                        if (pixelRequireMaterial.isEdit()) {
                            ItemCrop crop = pixelRequireMaterial.getCrop();
                            if (crop == null) {
                                crop = new ItemCrop(0.0f, 0.0f, 1.0f, 1.0f);
                            }
                            Pair pairLIZIZ2 = C675960QWp.LIZIZ(crop.getUpperLeftX(), crop.getUpperLeftY());
                            Pair pairLIZIZ3 = C675960QWp.LIZIZ(crop.getLowerRightX(), crop.getUpperLeftY());
                            Pair pairLIZIZ4 = C675960QWp.LIZIZ(crop.getUpperLeftX(), crop.getLowerRightY());
                            Pair pairLIZIZ5 = C675960QWp.LIZIZ(crop.getLowerRightX(), crop.getLowerRightY());
                            NLEStyClip nLEStyClip = new NLEStyClip();
                            NLEPoint nLEPoint = new NLEPoint();
                            nLEPoint.LIZLLL(((Number) pairLIZIZ2.getFirst()).floatValue());
                            nLEPoint.LJ(((Number) pairLIZIZ2.getSecond()).floatValue());
                            nLEStyClip.LJI(nLEPoint);
                            NLEPoint nLEPoint2 = new NLEPoint();
                            nLEPoint2.LIZLLL(((Number) pairLIZIZ4.getFirst()).floatValue());
                            nLEPoint2.LJ(((Number) pairLIZIZ4.getSecond()).floatValue());
                            nLEStyClip.LJFF(nLEPoint2);
                            NLEPoint nLEPoint3 = new NLEPoint();
                            nLEPoint3.LIZLLL(((Number) pairLIZIZ3.getFirst()).floatValue());
                            nLEPoint3.LJ(((Number) pairLIZIZ3.getSecond()).floatValue());
                            nLEStyClip.LJIIIIZZ(nLEPoint3);
                            NLEPoint nLEPoint4 = new NLEPoint();
                            nLEPoint4.LIZLLL(((Number) pairLIZIZ5.getFirst()).floatValue());
                            nLEPoint4.LJ(((Number) pairLIZIZ5.getSecond()).floatValue());
                            nLEStyClip.LJII(nLEPoint4);
                            nPFollowShootParam.setClip(nLEStyClip);
                            nPFollowShootParam.setTimeClipStart(pixelRequireMaterial.getSourceStartTime());
                            nPFollowShootParam.setTimeClipEnd(pixelRequireMaterial.getSourceStartTime() + pixelRequireMaterial.getDuration());
                        }
                    }
                }
                List<NPDynamicSlotInfo> listSubList2 = NPDynamicSlotUtil.getDynamicSlotInfosFromSummary(strLIZIZ).subList(iIntValue, iIntValue2);
                Intrinsics.checkNotNullExpressionValue(listSubList2, "subList(...)");
                NPDynamicSlotUtil.updateDynamicSlotFollowShootParams(new ArrayList(listSubList2), arrayList);
                Iterator it = arrayList.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    NPFollowShootParam nPFollowShootParam2 = (NPFollowShootParam) next;
                    PixelRequireMaterial pixelRequireMaterial2 = (PixelRequireMaterial) CollectionsKt___CollectionsKt.getOrNull(listSubList, i3);
                    if (pixelRequireMaterial2 != null) {
                        NLEStyClip clip = nPFollowShootParam2.getClip();
                        Intrinsics.checkNotNullExpressionValue(clip, "getClip(...)");
                        Pair pairLIZ = C675960QWp.LIZ(clip.LIZJ().LIZIZ(), clip.LIZJ().LIZJ());
                        Pair pairLIZ2 = C675960QWp.LIZ(clip.LIZLLL().LIZIZ(), clip.LIZLLL().LIZJ());
                        pixelRequireMaterial2.setCrop(new ItemCrop(((Number) pairLIZ.getFirst()).floatValue(), ((Number) pairLIZ.getSecond()).floatValue(), ((Number) pairLIZ2.getFirst()).floatValue(), ((Number) pairLIZ2.getSecond()).floatValue()));
                        pixelRequireMaterial2.setSourceStartTime(nPFollowShootParam2.getTimeClipStart());
                        pixelRequireMaterial2.setEdit(true);
                    }
                    i3 = i4;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object LJFF(com.ss.android.ugc.aweme.album.ui.mixed.AlbumPageTemplateDragHandler r10, int r11, int r12, kotlin.coroutines.Continuation<? super X.C0QWA> r13) {
        /*
            r3 = r13
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.album.ui.mixed.AlbumPageTemplateDragHandler$checkMaterialMatchResult$1
            if (r0 == 0) goto L91
            r13 = r3
            com.ss.android.ugc.aweme.album.ui.mixed.AlbumPageTemplateDragHandler$checkMaterialMatchResult$1 r13 = (com.ss.android.ugc.aweme.album.ui.mixed.AlbumPageTemplateDragHandler$checkMaterialMatchResult$1) r13
            int r2 = r13.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L91
            int r2 = r2 - r1
            r13.label = r2
        L13:
            java.lang.Object r6 = r13.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r13.label
            r3 = 1
            if (r0 == 0) goto L48
            if (r0 != r3) goto L98
            long r0 = r13.J$0
            kotlin.ResultKt.throwOnFailure(r6)
        L25:
            X.0GKw r5 = X.C418110GKw.LIZIZ
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r2 = "Check end cost:"
            r4.append(r2)
            long r2 = android.os.SystemClock.uptimeMillis()
            long r2 = r2 - r0
            r4.append(r2)
            r0 = 32
            r4.append(r0)
            r4.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.d(r5, r0)
            return r6
        L48:
            kotlin.ResultKt.throwOnFailure(r6)
            com.ss.android.ugc.aweme.album.extra.CutSameVideoImageMixedAdapter r0 = r10.LIZLLL
            java.util.List r9 = r0.LLLLLLLLL()
            long r0 = android.os.SystemClock.uptimeMillis()
            X.0GKw r6 = X.C418110GKw.LIZIZ
            java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r2 = "Check start "
            r5.append(r2)
            r11 = r11
            r5.append(r11)
            r2 = 126(0x7e, float:1.77E-43)
            r5.append(r2)
            r12 = r12
            r5.append(r12)
            java.lang.String r2 = ": "
            r5.append(r2)
            r5.append(r9)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r5)
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.d(r6, r2)
            com.ss.android.ugc.aweme.album.check.MediaCheckHelper r5 = r10.LJ
            com.ss.android.ugc.aweme.album.importpipeline.Tarot r6 = r10.LIZIZ
            com.ss.android.ugc.aweme.album.importpipeline.TarotV2 r7 = r10.LIZJ
            X.0QKx r8 = r10.LIZ
            java.util.ArrayList<com.ss.android.ugc.aweme.album.extra.CutSameVideoImageExtraData> r10 = r10.LJFF
            r13.J$0 = r0
            r13.label = r3
            java.lang.Object r6 = r5.LIZLLL(r6, r7, r8, r9, r10, r11, r12, r13)
            if (r6 != r4) goto L25
            return r4
        L91:
            com.ss.android.ugc.aweme.album.ui.mixed.AlbumPageTemplateDragHandler$checkMaterialMatchResult$1 r13 = new com.ss.android.ugc.aweme.album.ui.mixed.AlbumPageTemplateDragHandler$checkMaterialMatchResult$1
            r13.<init>(r10, r3)
            goto L13
        L98:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.ui.mixed.AlbumPageTemplateDragHandler.LJFF(com.ss.android.ugc.aweme.album.ui.mixed.AlbumPageTemplateDragHandler, int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public AlbumPageTemplateDragHandler(InterfaceC672920QKx interfaceC672920QKx, Tarot tarot, TarotV2 tarotV2, CutSameVideoImageMixedAdapter adapter, MediaCheckHelper mediaCheckHelper, ArrayList<CutSameVideoImageExtraData> arrayList, AvAlbumModel avAlbumModel) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(mediaCheckHelper, "mediaCheckHelper");
        this.LIZ = interfaceC672920QKx;
        this.LIZIZ = tarot;
        this.LIZJ = tarotV2;
        this.LIZLLL = adapter;
        this.LJ = mediaCheckHelper;
        this.LJFF = arrayList;
        this.LJI = avAlbumModel;
    }
}

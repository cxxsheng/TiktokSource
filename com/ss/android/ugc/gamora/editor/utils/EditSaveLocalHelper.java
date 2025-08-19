package com.ss.android.ugc.gamora.editor.utils;

import X.C0S82;
import X.InterfaceC716300RwX;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.ugc.aweme.creative.SaveLocalModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes10.dex */
public final class EditSaveLocalHelper {
    public final InterfaceC716300RwX LIZ;
    public final VideoPublishEditModel LIZIZ;

    public final void LIZLLL(int i, boolean z) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new EditSaveLocalHelper$showSuccessAnimation$1(i, z, this, null), 3, null);
    }

    public EditSaveLocalHelper(VideoPublishEditModel mModel, InterfaceC716300RwX editPreviewApi) {
        Intrinsics.checkNotNullParameter(editPreviewApi, "editPreviewApi");
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        this.LIZ = editPreviewApi;
        this.LIZIZ = mModel;
    }

    public final void LIZJ(int i, long j) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new EditSaveLocalHelper$saveLocalMockSuccess$1(this, j, i, false, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x014a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r7, boolean r8) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.utils.EditSaveLocalHelper.LIZ(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel, boolean):void");
    }

    public static void LIZIZ(VideoPublishEditModel mModel, VideoPublishEditModel mOriginModel, List positions) {
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        Intrinsics.checkNotNullParameter(mOriginModel, "mOriginModel");
        Intrinsics.checkNotNullParameter(positions, "positions");
        mModel.getSaveLocalModel().setHasEdit(C0S82.LIZIZ);
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        if (positions.isEmpty()) {
            int size = mModel.getImageAlbumData().getImageAlbumItems().size();
            for (int i = 0; i < size; i++) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        List list = arrayList;
        if (!positions.isEmpty()) {
            list = positions;
        }
        Iterator it = list.iterator();
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (!z && !Intrinsics.areEqual(mModel.getImageAlbumData().getImageAlbumItems().get(iIntValue).getFilterInfo().getFilterId(), "")) {
                z = true;
            }
            if (!z2 && mModel.getImageAlbumData().getImageAlbumItems().get(iIntValue).getHdrInfo().getEnableHDRNet()) {
                z2 = true;
            }
            if (!z3 && mModel.getImageAlbumData().getImageAlbumItems().get(iIntValue).hasStickers()) {
                z3 = true;
            }
            if ((!z4 && mModel.getImageAlbumData().getImageAlbumItems().get(iIntValue).hasCropped()) || mModel.getImageAlbumData().getImageAlbumItems().get(iIntValue).getImageAdjustInfo() != null) {
                z4 = true;
            }
        }
        sb.append("00");
        if (z) {
            SaveLocalModel saveLocalModel = mModel.getSaveLocalModel();
            Integer num = C0S82.LIZ;
            saveLocalModel.setHasEdit(num);
            mModel.getSaveLocalModel().setHasFilter(num);
            sb.append(1);
        } else {
            sb.append(0);
        }
        if (z2) {
            SaveLocalModel saveLocalModel2 = mModel.getSaveLocalModel();
            Integer num2 = C0S82.LIZ;
            saveLocalModel2.setHasEdit(num2);
            mModel.getSaveLocalModel().setHasAutoEnhanceOn(num2);
            sb.append(1);
        } else {
            sb.append(0);
        }
        if (VideoPublishEditModelExt.LJJI(mModel, mOriginModel)) {
            SaveLocalModel saveLocalModel3 = mModel.getSaveLocalModel();
            Integer num3 = C0S82.LIZ;
            saveLocalModel3.setHasEdit(num3);
            mModel.getSaveLocalModel().setHasMusic(num3);
            sb.append(1);
        } else {
            sb.append(0);
        }
        sb.append(0);
        if (z3) {
            SaveLocalModel saveLocalModel4 = mModel.getSaveLocalModel();
            Integer num4 = C0S82.LIZ;
            saveLocalModel4.setHasEdit(num4);
            mModel.getSaveLocalModel().setHasSticker(num4);
            sb.append(1);
        } else {
            sb.append(0);
        }
        sb.append(0);
        if (z4) {
            SaveLocalModel saveLocalModel5 = mModel.getSaveLocalModel();
            Integer num5 = C0S82.LIZ;
            saveLocalModel5.setHasEdit(num5);
            mModel.getSaveLocalModel().setHasCrop(num5);
            sb.append(1);
        } else {
            sb.append(0);
        }
        mModel.getSaveLocalModel().setEditOperations(sb.toString());
    }
}

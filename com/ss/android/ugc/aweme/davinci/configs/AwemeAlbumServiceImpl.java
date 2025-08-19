package com.ss.android.ugc.aweme.davinci.configs;

import X.C0SB0;
import X.C1900810zSG;
import X.C2268221DjV;
import X.C429360Gln;
import X.C500380Jd3;
import X.C681840Qi3;
import X.C711600Rox;
import X.C721230SAs;
import X.C721270SAw;
import X.C721290SAy;
import X.C721520SBv;
import X.C722920SHf;
import X.C724440SNb;
import X.InterfaceC744940T3x;
import Y.ACallableS52S0300000_17;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.davinci.AdvancedEditorActivity;
import com.ss.android.ugc.aweme.davinci.datastore.EditModelProvider;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.setting.AlbumImageRatio;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoConfig;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.android.editor.components.base.api.IAlbumService;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import com.ss.ugc.android.editor.core.api.params.EditMedia;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class AwemeAlbumServiceImpl implements IAlbumService {
    public static volatile AwemeAlbumServiceImpl LIZ;

    public static AwemeAlbumServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (AwemeAlbumServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AwemeAlbumServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public AwemeAlbumServiceImpl() {
        new LinkedHashMap();
        String str = ShortVideoConfig.LJJIIZI;
    }

    @Override // com.ss.ugc.android.editor.components.base.api.IAlbumService
    public final List LIZ(FragmentActivity activity, Intent intent) {
        Object data;
        EditContextModel editContextModel;
        boolean z;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (intent == null) {
            return null;
        }
        EditModelProvider.Companion.getClass();
        InterfaceC744940T3x editModel = C0SB0.LIZ(activity).getEditModel();
        ArrayList arrayList = new ArrayList();
        if (editModel != null) {
            data = editModel.getData();
        } else {
            data = null;
        }
        if (data instanceof CreationData) {
            InfiniComposer infiniComposer = (InfiniComposer) intent.getSerializableExtra("infini_composer");
            if (infiniComposer == null) {
                return null;
            }
            Iterator<T> it = infiniComposer.getPacks().iterator();
            while (it.hasNext()) {
                for (ClipComposer clipComposer : ((PackComposer) it.next()).getClips()) {
                    if (clipComposer.getType() == InfiniResourceMode.VIDEO) {
                        z = true;
                    } else {
                        z = false;
                    }
                    String strLIZ = C500380Jd3.LIZ();
                    C721230SAs.LJIIZILJ.put(strLIZ, clipComposer);
                    String fileUrl = clipComposer.getFileUrl();
                    if (!StringExtKt.isNotNullOrEmpty(fileUrl) || fileUrl == null) {
                        fileUrl = clipComposer.getFileUri();
                    }
                    arrayList.add(new EditMedia(fileUrl, z, strLIZ, clipComposer.getFileUri()));
                }
            }
        } else {
            ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("key_choose_media_data");
            if (parcelableArrayListExtra == null || parcelableArrayListExtra.isEmpty()) {
                return null;
            }
            Iterator it2 = parcelableArrayListExtra.iterator();
            while (it2.hasNext()) {
                MediaModel mediaModel = (MediaModel) it2.next();
                if (editModel != null && (editContextModel = editModel.getEditContextModel()) != null) {
                    editContextModel.getCreationId();
                }
                C429360Gln.LIZJ(mediaModel.getFileLocalUriPath());
                String fileLocalUriPath = mediaModel.getFileLocalUriPath();
                Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, "getFileLocalUriPath(...)");
                arrayList.add(new EditMedia(fileLocalUriPath, mediaModel.isVideoType(), null, null));
            }
        }
        EditModelProvider.Companion.getClass();
        InterfaceC744940T3x editModel2 = C0SB0.LIZ(activity).getEditModel();
        if (editModel2 != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("add_cnt", String.valueOf(arrayList.size()));
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                Object next = it3.next();
                if (((EditMedia) next).isVideo()) {
                    arrayList2.add(next);
                }
            }
            int size = arrayList2.size();
            linkedHashMap.put("video_cnt", String.valueOf(size));
            linkedHashMap.put("pic_cnt", String.valueOf(arrayList.size() - size));
            linkedHashMap.put("is_multi_content", ProfileManager.VERSION);
            linkedHashMap.put("enter_from", "clip_edit_page");
            AdvancedEditMobHelperKt.LJJIJIL(editModel2, linkedHashMap);
            Task.callInBackground(new ACallableS52S0300000_17(arrayList, editModel2, this, 3));
        }
        return arrayList;
    }

    @Override // com.ss.ugc.android.editor.components.base.api.IAlbumService
    public final void LIZIZ(FragmentActivity activity, int i, C724440SNb filterData) {
        ArrayList arrayList;
        Object data;
        int i2;
        boolean zSq;
        String shootWay;
        String creationId;
        EditContextModel editContextModel;
        EditReportModel editReportModel;
        EditReportModel editReportModel2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(filterData, "filterData");
        if (activity.isFinishing()) {
            C721270SAw.LIZJ("startSelectMedia::activity isFinishing");
            return;
        }
        NLEEditorContext nLEEditorContextLIZ = C721290SAy.LIZ(activity);
        NLETrack mainTrack = nLEEditorContextLIZ.getMainTrack();
        Intrinsics.checkNotNullParameter(mainTrack, "<this>");
        boolean z = true;
        Object data2 = null;
        if (!C721520SBv.LJIJJ(mainTrack)) {
            arrayList = new ArrayList();
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = mainTrack.LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ.iterator();
            while (it.hasNext()) {
                NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) it.next().LJJLIIIJILLIZJL());
                if (nLESegmentVideoDynamicCast != null) {
                    String extra = nLESegmentVideoDynamicCast.getAVFile().getExtra("original_path");
                    if (extra == null || extra.length() == 0) {
                        extra = nLESegmentVideoDynamicCast.getResource().LJ();
                    }
                    Intrinsics.checkNotNull(extra);
                    linkedHashSet.add(extra);
                }
            }
            arrayList = new ArrayList(linkedHashSet);
        }
        String str = C1900810zSG.LIZ;
        int size = 35 - arrayList.size();
        if (size <= 0) {
            C722920SHf.LJIJI(nLEEditorContextLIZ, "is_showing_album_page", Boolean.FALSE);
            CreativeStyleToastFactory.LIZJ(activity, C1900810zSG.LIZIZ(activity));
            return;
        }
        EditModelProvider.Companion.getClass();
        InterfaceC744940T3x editModel = C0SB0.LIZ(activity).getEditModel();
        String str2 = ShortVideoConfig.LJJIIZI;
        long jLJIILL = 3600000 - nLEEditorContextLIZ.getPlayer().LJIILL();
        if (editModel != null) {
            data = editModel.getData();
        } else {
            data = null;
        }
        if (data instanceof CreationData) {
            i2 = 53;
        } else if (activity instanceof AdvancedEditorActivity) {
            i2 = 59;
        } else {
            i2 = 10;
        }
        C681840Qi3 c681840Qi3 = new C681840Qi3(i2);
        c681840Qi3.LJJIIJ(AlbumSelectState.DEFAULT);
        c681840Qi3.LIZLLL = "clip_edit_page";
        if (editModel == null || (editReportModel2 = editModel.getEditReportModel()) == null || editReportModel2.getDraftId() <= 0) {
            z = false;
        }
        c681840Qi3.LJII = z;
        if (editModel != null) {
            zSq = editModel.Sq();
        } else {
            zSq = false;
        }
        c681840Qi3.LJI = zSq;
        if (editModel != null && (editReportModel = editModel.getEditReportModel()) != null) {
            shootWay = editReportModel.getShootWay();
        } else {
            shootWay = null;
        }
        c681840Qi3.LIZJ = shootWay;
        if (editModel != null && (editContextModel = editModel.getEditContextModel()) != null) {
            creationId = editContextModel.getCreationId();
        } else {
            creationId = null;
        }
        c681840Qi3.LIZIZ = creationId;
        c681840Qi3.LJFF(0, size);
        c681840Qi3.LJ(3);
        c681840Qi3.LJJI(arrayList, false);
        c681840Qi3.LJIIZILJ(AlbumItemIconMode.MODE_ICON_NUMBER);
        c681840Qi3.LJII(0L, jLJIILL);
        c681840Qi3.LJIILJJIL(AlbumImageRatio.INSTANCE.getRatioValue(), null);
        Creation creation = CreationDslKt.creation(AFLambdaS365S0000000_12.get$arr$(235));
        Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
        if (editModel != null) {
            data2 = editModel.getData();
        }
        if (data2 instanceof CreationData) {
            bundleLIZLLL.putSerializable("creation", creation);
        }
        C2268221DjV.LIZ().LJJLIIIIJ().startChooseMediaActivityForResult(activity, bundleLIZLLL, i);
        if (editModel != null) {
            Map<String, String> mapLIZ = C711600Rox.LIZ(nLEEditorContextLIZ);
            mapLIZ.put("material_cnt", String.valueOf(arrayList.size()));
            AdvancedEditMobHelperKt.LJIIZILJ(editModel, mapLIZ);
        }
    }
}

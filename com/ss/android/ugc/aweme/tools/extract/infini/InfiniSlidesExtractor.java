package com.ss.android.ugc.aweme.tools.extract.infini;

import X.C0TRS;
import X.C540660L2f;
import X.C751570TTk;
import android.app.Application;
import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayoutExtKt;
import com.ss.android.ugc.aweme.services.share_story.layout.ImageView;
import com.ss.android.ugc.aweme.services.share_story.layout.ViewContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.model.FrameItem;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.extract.ExtractFrameConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes11.dex */
public final class InfiniSlidesExtractor extends InfiniBaseExtractor {
    public final Lazy LJIIIIZZ;

    @Override // X.C0TU9
    public final String LIZ() {
        return "extract_slides";
    }

    @Override // com.ss.android.ugc.aweme.tools.extract.infini.InfiniBaseExtractor
    public final void LJIIIZ() throws JSONException {
        super.LJIIIZ();
    }

    public final HashMap<String, ArrayList<String>> LJJ() {
        return (HashMap) this.LJIIIIZZ.getValue();
    }

    public final List<String> LJJI() {
        ViewContainer container;
        List listFindAllView;
        ArrayList arrayList = null;
        if (!CreationReviewerExtKt.LLZLL(this.LJFF)) {
            return null;
        }
        DynamicLayout dynamicLayoutLJJJJIZL = CreationReviewerExtKt.LJJJJIZL(this.LJFF);
        if (dynamicLayoutLJJJJIZL != null && (container = dynamicLayoutLJJJJIZL.getContainer()) != null && (listFindAllView = DynamicLayoutExtKt.findAllView(container, ImageView.class)) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listFindAllView) {
                if (!StringsKt__StringsKt.isBlank(((ImageView) obj).getUrl())) {
                    arrayList2.add(obj);
                }
            }
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(((ImageView) it.next()).getUrl());
            }
        }
        return arrayList;
    }

    @Override // X.C0TU4
    public final List<C0TRS> LIZIZ() {
        C0TRS c0trs;
        Object next;
        boolean z;
        Boolean boolValueOf;
        ArrayList arrayList = new ArrayList();
        try {
            List<String> listLJJI = LJJI();
            if (listLJJI != null) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJJI, 10));
                for (String str : listLJJI) {
                    C0TRS c0trs2 = new C0TRS();
                    c0trs2.LIZ = str;
                    arrayList2.add(c0trs2);
                }
                boolValueOf = Boolean.valueOf(arrayList.addAll(arrayList2));
            } else {
                boolValueOf = null;
            }
            Result.m1866constructorimpl(boolValueOf);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext3.inf.inf53", "gfraili", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        List<InfiniPackData> packData = this.LJFF.getEditorData().getPackData();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : packData) {
            if (InfiniPackDataReviewerExtKt.LJJLJ((InfiniPackData) obj)) {
                arrayList3.add(obj);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            InfiniPackData infiniPackData = (InfiniPackData) it.next();
            ArrayList arrayList5 = new ArrayList();
            if (infiniPackData.getMode() == InfiniPackMode.SINGLE_IMAGE) {
                C0TRS c0trs3 = new C0TRS();
                Iterator<T> it2 = infiniPackData.getOriginDataList().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (((InfiniClipOriginalData) next).getType() == InfiniResourceMode.IMAGE) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) next;
                if (infiniClipOriginalData == null) {
                    infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPackData.getOriginDataList());
                }
                c0trs3.LIZ = infiniClipOriginalData.getDraftDirFilePath();
                arrayList5.add(c0trs3);
            } else {
                for (InfiniClipOriginalData infiniClipOriginalData2 : infiniPackData.getOriginDataList()) {
                    if (infiniClipOriginalData2.getType() == InfiniResourceMode.IMAGE) {
                        c0trs = new C0TRS();
                        c0trs.LIZ = infiniClipOriginalData2.getDraftDirFilePath();
                    } else {
                        c0trs = new C0TRS();
                        c0trs.LIZ = infiniClipOriginalData2.getDraftDirFilePath();
                        infiniClipOriginalData2.getPlayStartTime();
                        c0trs.LIZIZ = infiniClipOriginalData2.getPlayDuration();
                    }
                    arrayList5.add(c0trs);
                }
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList4, arrayList5);
        }
        arrayList.addAll(arrayList4);
        LJIL();
        HashMap<String, ArrayList<String>> mapLJJ = LJJ();
        ArrayList arrayList6 = new ArrayList();
        Iterator<Map.Entry<String, ArrayList<String>>> it3 = mapLJJ.entrySet().iterator();
        while (it3.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList6, it3.next().getValue());
        }
        List listLIZ = C751570TTk.LIZ(arrayList6);
        if (listLIZ == null) {
            listLIZ = CollectionsKt__CollectionsKt.emptyList();
        }
        arrayList.addAll(listLIZ);
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.tools.extract.infini.InfiniBaseExtractor
    public final void LJIJJ() {
        String uuid;
        Unit unit = null;
        try {
            List<String> listLJJI = LJJI();
            if (listLJJI != null) {
                Iterator<String> it = listLJJI.iterator();
                while (it.hasNext()) {
                    Bitmap bitmapLIZ = C540660L2f.LIZ(it.next(), ExtractFrameConfig.LIZ);
                    if (bitmapLIZ != null) {
                        String strLIZIZ = this.LIZIZ.LIZIZ();
                        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "generatePhotoPath(...)");
                        C540660L2f.LJII(70, Bitmap.CompressFormat.JPEG, bitmapLIZ, new File(strLIZIZ));
                        bitmapLIZ.recycle();
                        FrameItem frameItem = new FrameItem(strLIZIZ, 1, 0, false, null, null);
                        this.LIZ.addFrameAtLastSegment(frameItem);
                        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.LJFF.getEditorData().getPackData());
                        if (infiniPackData != null) {
                            LJIJI(CollectionsKt__CollectionsKt.arrayListOf(frameItem), infiniPackData);
                        }
                        String framePath = frameItem.getPath();
                        Intrinsics.checkNotNullParameter(framePath, "framePath");
                        ((ArrayList) this.LJII).add(framePath);
                    }
                }
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext3.inf.inf53", "otext7", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        String shootExtractOriginFramePath = this.LJFF.getSafeData().getShootExtractOriginFramePath();
        CreationData creationData = this.LJFF;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (((CreationReviewerExtKt.LLZLLIL(creationData) && CreationReviewerExtKt.a(creationData)) || (CreationReviewerExtKt.LLZLLIL(this.LJFF) && CreationReviewerExtKt.c(this.LJFF))) && shootExtractOriginFramePath != null && shootExtractOriginFramePath.length() != 0) {
            HashMap<String, ArrayList<String>> mapLJJ = LJJ();
            InfiniPackData infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.LJFF.getEditorData().getPackData());
            if (infiniPackData2 == null || (uuid = infiniPackData2.getUuid()) == null) {
                uuid = "";
            }
            ArrayList<String> arrayList = mapLJJ.get(uuid);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                mapLJJ.put(uuid, arrayList);
            }
            arrayList.add(shootExtractOriginFramePath);
        } else {
            int i = 0;
            for (Object obj : this.LJFF.getEditorData().getPackData()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                InfiniPackData infiniPackData3 = (InfiniPackData) obj;
                InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPackData3.getOriginDataList());
                if (infiniClipOriginalData.getOriginResourcePath().length() != 0 && InfiniPackDataReviewerExtKt.LJJLJ(infiniPackData3) && (infiniClipOriginalData.getType() != InfiniResourceMode.VIDEO || InfiniPackDataReviewerExtKt.LJJJJLL(infiniPackData3))) {
                    String draftDirFilePath = infiniClipOriginalData.getDraftDirFilePath();
                    if (draftDirFilePath.length() > 0) {
                        HashMap<String, ArrayList<String>> mapLJJ2 = LJJ();
                        String uuid2 = infiniPackData3.getUuid();
                        ArrayList<String> arrayList2 = mapLJJ2.get(uuid2);
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList<>();
                            mapLJJ2.put(uuid2, arrayList2);
                        }
                        arrayList2.add(draftDirFilePath);
                    }
                }
                i = i2;
            }
        }
        LJIL();
        if (!LJJ().isEmpty()) {
            for (InfiniPackData infiniPackData4 : this.LJFF.getEditorData().getPackData()) {
                ArrayList<String> arrayList3 = LJJ().get(infiniPackData4.getUuid());
                if (arrayList3 != null) {
                    ArrayList<FrameItem> arrayList4 = new ArrayList<>();
                    Iterator<String> it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        String strLJIIL = LJIIL(it2.next());
                        if (strLJIIL != null) {
                            FrameItem frameItem2 = new FrameItem(strLJIIL, 1, -1, false, null, null);
                            this.LIZ.addFrameAtLastSegment(frameItem2);
                            arrayList4.add(frameItem2);
                            String framePath2 = frameItem2.getPath();
                            Intrinsics.checkNotNullParameter(framePath2, "framePath");
                            ((ArrayList) this.LJII).add(framePath2);
                        }
                    }
                    if (!arrayList4.isEmpty()) {
                        LJIJI(arrayList4, infiniPackData4);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIL() {
        /*
            Method dump skipped, instructions count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.extract.infini.InfiniSlidesExtractor.LJIL():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniSlidesExtractor(Application application, CreationData creationData) {
        super(application, creationData);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(881));
    }
}

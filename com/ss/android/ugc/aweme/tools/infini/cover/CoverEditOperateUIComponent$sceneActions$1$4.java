package com.ss.android.ugc.aweme.tools.infini.cover;

import X.C0S6T;
import X.C1G59;
import X.C2274291DtI;
import X.C712820Rqv;
import X.C758380TiD;
import android.app.Activity;
import android.content.Intent;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.RequestToken;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectDataBackup;
import com.ss.android.ugc.aweme.shortvideo.infini.PackDataList;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.InfoStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.TextTemplateParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.NLEStickerEditorImpl;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.NLEStickerEditorImplRuntime;
import com.ss.android.ugc.aweme.tools.infini.cover.change.CoverChangeActivity;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import com.ss.ugc.aweme.creative.CoverClipParams;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class CoverEditOperateUIComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function0<Unit> {
    public CoverEditOperateUIComponent$sceneActions$1$4(Object obj) {
        super(0, obj, CoverEditOperateUIComponent.class, "change", "change()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        boolean z;
        NLEStickerEditorImpl nLEStickerEditorImpl;
        HashMap<String, TextTemplateParams> map;
        HashMap<String, InfoStickerParams> map2;
        PackDataList packData;
        List<InfiniPackData> list;
        CoverEditOperateUIComponent coverEditOperateUIComponent = (CoverEditOperateUIComponent) this.receiver;
        coverEditOperateUIComponent.vd0().LIZ(false);
        C712820Rqv.LIZIZ(coverEditOperateUIComponent.getCreationData());
        InfiniProjectDataBackup projectDataBackup = coverEditOperateUIComponent.getCreationData().getEditorData().getProjectDataBackup();
        if (projectDataBackup != null && (packData = projectDataBackup.getPackData()) != null && (list = CollectionsKt___CollectionsKt.toList(packData)) != null) {
            coverEditOperateUIComponent.getCreationData().getEditorData().syncPackData(list);
        }
        Iterator<T> it = coverEditOperateUIComponent.getCreationData().getEditorData().getPackData().iterator();
        while (true) {
            String draftClipImageFilePath = null;
            if (!it.hasNext()) {
                break;
            }
            InfiniPackData infiniPackData = (InfiniPackData) it.next();
            C0S6T c0s6t = C0S6T.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" change uuid:");
            sb.append(infiniPackData.getUuid());
            sb.append("  cover: ");
            CoverClipParams pickFrameInfo = infiniPackData.getCoverModel().getPickFrameInfo();
            if (pickFrameInfo != null) {
                draftClipImageFilePath = pickFrameInfo.getDraftClipImageFilePath();
            }
            sb.append(draftClipImageFilePath);
            C1G59.LJIILIIL(c0s6t, StringBuilderCache.release(sb));
        }
        if (coverEditOperateUIComponent.Q0()) {
            INLEStickerEditor iNLEStickerEditorLJIILJJIL = coverEditOperateUIComponent.I0().r5().getEditor().LJIILJJIL();
            if ((iNLEStickerEditorLJIILJJIL instanceof NLEStickerEditorImplRuntime) && (nLEStickerEditorImpl = (NLEStickerEditorImpl) iNLEStickerEditorLJIILJJIL) != null && (((map = nLEStickerEditorImpl.LJI) != null && (!map.isEmpty())) || ((map2 = nLEStickerEditorImpl.LIZIZ) != null && (!map2.isEmpty())))) {
                z = true;
            } else {
                z = false;
            }
            C758380TiD.LIZJ(C2274291DtI.LJ(coverEditOperateUIComponent), coverEditOperateUIComponent.getCreationData(), RequestToken.MIDDLE_VIDEO_CHOOSE_COVER_NEW.getUniqueCode(), "edit_page", true, false, z, 32);
        } else {
            Activity activity = C2274291DtI.LJ(coverEditOperateUIComponent);
            CreationData creationData = coverEditOperateUIComponent.getCreationData();
            int uniqueCode = RequestToken.IMAGE_GROUP_CHANGE_COVER.getUniqueCode();
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(creationData, "creationData");
            Intent intent = new Intent(activity, (Class<?>) CoverChangeActivity.class);
            intent.addFlags(603979776);
            if (intent.putExtra("creation_data", (Parcelable) creationData) != null) {
                intent.putExtra("enter_from", "cover_editor");
                if (EnableLargeTransaction.LIZ()) {
                    LargeTransaction.LIZ.getClass();
                    LargeTransaction.LJIIJ(uniqueCode, activity, intent, false);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, uniqueCode);
                }
            } else {
                "Neither VideoPublishEditModel nor CreationData is valid.".toString();
                throw new IllegalStateException("Neither VideoPublishEditModel nor CreationData is valid.");
            }
        }
        if (coverEditOperateUIComponent.T0()) {
            NoteMobUtils.LJIILIIL(coverEditOperateUIComponent.getCreationData());
            return;
        }
        CreationData creationData2 = coverEditOperateUIComponent.getCreationData();
        Intrinsics.checkNotNullParameter(creationData2, "creationData");
        CreativeMonitorExperiment.LJII("click_cover_replace_editor", new ALambdaS901S0100000_17(creationData2, 440));
    }
}

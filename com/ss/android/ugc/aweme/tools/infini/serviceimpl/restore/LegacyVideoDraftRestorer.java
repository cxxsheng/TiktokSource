package com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore;

import X.AbstractC429590GmA;
import X.C0GFS;
import X.C0GJR;
import X.C0GJT;
import X.C0TWZ;
import X.C431970Gq0;
import X.C740460SuP;
import X.C750580TPp;
import X.C751530TTg;
import X.C751760TUd;
import X.C751780TUf;
import X.C760210TlA;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension;
import com.ss.android.ugc.aweme.setting.LegacyDraftEnterInfiniConfig;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.DraftRestorerFrom;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniEditActivity;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import com.ss.ugc.aweme.creative.LivePhotoDraftModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.ShareToStoryModel;
import com.ss.ugc.aweme.live.LiveModel;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;

/* loaded from: classes11.dex */
public final class LegacyVideoDraftRestorer extends C0GJT {
    public final AwemeDraft LIZIZ;
    public final EditPreviewInfo LIZJ;

    @Override // X.C0GJT
    public final boolean LIZ() {
        int size;
        Integer numValueOf;
        List<EditVideoSegment> videoList;
        List<EditVideoSegment> videoList2;
        List<EditVideoSegment> videoList3;
        EditPreviewInfo editPreviewInfo = this.LIZJ;
        boolean z = false;
        if (editPreviewInfo != null && (videoList3 = editPreviewInfo.getVideoList()) != null) {
            size = videoList3.size();
        } else {
            size = 0;
        }
        if (size <= 0 && this.LIZIZ.LJIJJ() == null) {
            if (!LegacyDraftEnterInfiniConfig.INSTANCE.enableMv() || this.LIZIZ.LJLI() == null) {
                LivePhotoDraftModel livePhotoDraftModel = this.LIZIZ.LJJIJ().getLivePhotoDraftModel();
                if (livePhotoDraftModel != null && C0TWZ.LIZJ(livePhotoDraftModel)) {
                    return true;
                }
                StringBuilder sb = new StringBuilder();
                EditPreviewInfo editPreviewInfo2 = this.LIZJ;
                if (editPreviewInfo2 == null || (videoList2 = editPreviewInfo2.getVideoList()) == null || videoList2.size() <= 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("previewInfo is null:");
                    if (this.LIZJ == null) {
                        z = true;
                    }
                    sb2.append(z);
                    sb2.append(" videoList size:");
                    EditPreviewInfo editPreviewInfo3 = this.LIZJ;
                    if (editPreviewInfo3 != null && (videoList = editPreviewInfo3.getVideoList()) != null) {
                        numValueOf = Integer.valueOf(videoList.size());
                    } else {
                        numValueOf = null;
                    }
                    sb2.append(numValueOf);
                    sb2.append('\n');
                    sb.append(StringBuilderCache.release(sb2));
                }
                if (this.LIZIZ.LJIJJ() == null) {
                    sb.append("canvasVideoData is null \n");
                }
                if (this.LIZIZ.LLJJJ() && this.LIZIZ.LJLI() == null) {
                    sb.append("mvCreateVideoData is null");
                }
                AwemeDraft awemeDraft = this.LIZIZ;
                C751780TUf c751780TUf = C751780TUf.LIZIZ;
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                C431970Gq0.LIZ(awemeDraft, string, c751780TUf, AFLambdaS375S0000000_18.get$arr$(353));
                return false;
            }
            return true;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegacyVideoDraftRestorer(C0GJR params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        AwemeDraft awemeDraft = params.LIZIZ;
        this.LIZIZ = awemeDraft;
        this.LIZJ = AwemeDraftExtension.LJIIIZ(awemeDraft);
    }

    @Override // X.C0GJT
    public final void LIZIZ(CreationData creationData) {
        String creationId;
        if (creationData == null) {
            return;
        }
        Context context = this.LIZ.LIZ;
        Intent intent = new Intent(context, (Class<?>) InfiniEditActivity.class);
        EditContextModel editContextModel = creationData.getEditContextModel();
        if (editContextModel != null) {
            creationId = editContextModel.getCreationId();
        } else {
            creationId = null;
        }
        intent.putExtra("creation_id", creationId);
        intent.putExtra("creation_data", (Parcelable) creationData);
        LargeTransaction.LIZ.getClass();
        LargeTransaction.LJIIIIZZ(context, intent, false);
        if (context instanceof Activity) {
            ((Activity) context).overridePendingTransition(0, 0);
        }
    }

    @Override // X.C0GJT
    public final void LIZJ(final CreationData creationData, DraftRestorerFrom from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (creationData == null) {
            ToolsLogUtil.e(C0GFS.LIZIZ, "LegacyVideoDraftRestorer-processRestore: creationData fail");
            return;
        }
        InfiniProjectData editorData = creationData.getEditorData();
        final LegacyVideoDraftRestorer$processRestore$4 legacyVideoDraftRestorer$processRestore$4 = new LegacyVideoDraftRestorer$processRestore$4(new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore.LegacyVideoDraftRestorer$processRestore$5
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getLivePhotoModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setLivePhotoModel((LivePhotoDraftModel) obj);
            }
        });
        final LegacyVideoDraftRestorer$processRestore$6 legacyVideoDraftRestorer$processRestore$6 = new LegacyVideoDraftRestorer$processRestore$6(new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore.LegacyVideoDraftRestorer$processRestore$7
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getLiveModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setLiveModel((LiveModel) obj);
            }
        });
        Iterator it = CollectionsKt__CollectionsKt.arrayListOf(new C751530TTg(creationData, new LegacyVideoDraftRestorer$processRestore$1(new MutablePropertyReference0Impl(creationData) { // from class: com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore.LegacyVideoDraftRestorer$processRestore$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((CreationData) this.receiver).getShareToStoryModel();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((CreationData) this.receiver).setShareToStoryModel((ShareToStoryModel) obj);
            }
        })), new C750580TPp(creationData, new LegacyVideoDraftRestorer$processRestore$3(creationData)), new AbstractC429590GmA<LivePhotoDraftModel>(creationData, legacyVideoDraftRestorer$processRestore$4) { // from class: X.0TQ9
            public final Function1<LivePhotoDraftModel, Object> LIZ;

            @Override // X.AbstractC429590GmA
            public final Function1<LivePhotoDraftModel, Object> LIZIZ() {
                return this.LIZ;
            }

            @Override // X.AbstractC429590GmA
            public final LivePhotoDraftModel LIZ(AwemeDraft draft) {
                Intrinsics.checkNotNullParameter(draft, "draft");
                LivePhotoDraftModel livePhotoDraftModel = draft.LJJIJ().getLivePhotoDraftModel();
                if (livePhotoDraftModel != null && ((livePhotoDraftModel = (LivePhotoDraftModel) GsonProtectorUtils.fromJson(CukaieManifest.LJ(), GsonProtectorUtils.toJson(CukaieManifest.LJ(), livePhotoDraftModel), LivePhotoDraftModel.class)) == null || !C0TWZ.LIZJ(livePhotoDraftModel))) {
                    return null;
                }
                return livePhotoDraftModel;
            }

            {
                Intrinsics.checkNotNullParameter(legacyVideoDraftRestorer$processRestore$4, "impl");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZ = legacyVideoDraftRestorer$processRestore$4;
            }
        }, new AbstractC429590GmA<LiveModel>(creationData, legacyVideoDraftRestorer$processRestore$6) { // from class: X.0TOR
            public final Function1<LiveModel, Object> LIZ;
            public final CreationData LIZIZ;

            @Override // X.AbstractC429590GmA
            public final Function1<LiveModel, Object> LIZIZ() {
                return this.LIZ;
            }

            @Override // X.AbstractC429590GmA
            public final LiveModel LIZ(AwemeDraft draft) {
                Intrinsics.checkNotNullParameter(draft, "draft");
                LiveModel liveModelLJJLIIIJLLLLLLLZ = draft.LJJLIIIJLLLLLLLZ();
                if (liveModelLJJLIIIJLLLLLLLZ != null) {
                    liveModelLJJLIIIJLLLLLLLZ.setPublishChannel(0);
                    this.LIZIZ.setLiveModel(liveModelLJJLIIIJLLLLLLLZ);
                    C750090TNs.LIZ(this.LIZIZ);
                    if (!TextUtils.isEmpty(liveModelLJJLIIIJLLLLLLLZ.getPublicMissionParam())) {
                        String publicMissionParam = liveModelLJJLIIIJLLLLLLLZ.getPublicMissionParam();
                        Intrinsics.checkNotNull(publicMissionParam);
                        PublishModel publishModel = this.LIZIZ.getPublishModel();
                        Intrinsics.checkNotNullExpressionValue(publishModel, "getPublishModel(...)");
                        C757470Tgk.LIZJ(publicMissionParam, publishModel);
                        String publicMissionParam2 = liveModelLJJLIIIJLLLLLLLZ.getPublicMissionParam();
                        Intrinsics.checkNotNull(publicMissionParam2);
                        C757470Tgk.LIZ(this.LIZIZ, publicMissionParam2);
                    }
                }
                return liveModelLJJLIIIJLLLLLLLZ;
            }

            {
                Intrinsics.checkNotNullParameter(legacyVideoDraftRestorer$processRestore$6, "impl");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZ = legacyVideoDraftRestorer$processRestore$6;
                this.LIZIZ = creationData;
            }
        }, new C760210TlA(new LegacyVideoDraftRestorer$processRestore$8(editorData)), new C751760TUd(new LegacyVideoDraftRestorer$processRestore$9(editorData)), new C740460SuP(new LegacyVideoDraftRestorer$processRestore$10(editorData.getAutoEnhanceInfo()))).iterator();
        while (it.hasNext()) {
            ((AbstractC429590GmA) it.next()).LIZJ(this.LIZIZ);
        }
        creationData.getPublishMobData().setUpgradeFromLegacy(true);
    }
}

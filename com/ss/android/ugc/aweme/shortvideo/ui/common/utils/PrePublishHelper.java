package com.ss.android.ugc.aweme.shortvideo.ui.common.utils;

import X.C0GEE;
import X.C0T4E;
import X.C0TEN;
import X.C0TF3;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C416000GCt;
import X.C426320Ggt;
import X.C429050GlI;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.editpageprepublish.EditPagePrePublishController;
import com.ss.android.ugc.aweme.freeflowcard.strategy.FreeFlowStrategy;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.pitaya.PublishPitayaHelper;
import com.ss.android.ugc.aweme.pitaya.ToolsPitayaPrePublishInfiniEnable;
import com.ss.android.ugc.aweme.property.ABToolsPrePublishMobileNet;
import com.ss.android.ugc.aweme.publish.InfiniImagesPublishExperiment;
import com.ss.android.ugc.aweme.publish.InfiniSlidesPublishExperiment;
import com.ss.android.ugc.aweme.publish.InfiniVideoPublishExperiment;
import com.ss.android.ugc.aweme.services.external.draft.FunExtKt;
import com.ss.android.ugc.aweme.shortvideo.AVRecommendHashTagResponse;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.net.NetUtils;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.intentdata.OldIntentData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PrePublishHelper;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PrePublishTaskError;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishHelper;
import com.ss.android.ugc.aweme.wavepublish.infini.utils.MLVBigFileBusyTimePrePublish;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PrePublishHelper {
    public static final C0TF3 LIZ = new C0TF3("PrePublishHelper");

    public static boolean LJ(Context context) {
        if (!ABToolsPrePublishMobileNet.LIZ() && !NetUtils.LIZLLL(context)) {
            if (!NetUtils.LIZIZ(context)) {
                return false;
            }
            C2317371Fga.LJIILLIIL.getClass();
            if (!FreeFlowStrategy.LIZJ().shouldPlay(false)) {
                return false;
            }
        }
        return true;
    }

    public static Single LIZIZ(final PublishData publishData, final String scene) {
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Single singleSubscribeOn = Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PrePublishHelper$createCheckNoBusyTimeOrHighProbPublishSingle$1
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Boolean> emitter) {
                long jLIZ;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                C0TF3 c0tf3 = PrePublishHelper.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("createCheckNoBusyTimeOrHighProbPublishSingle: publishData=");
                sb.append(publishData.hashCode());
                c0tf3.LIZJ(StringBuilderCache.release(sb));
                Integer numValueOf = Integer.valueOf(((Number) MLVBigFileBusyTimePrePublish.LIZ.getValue()).intValue());
                if (numValueOf.intValue() > 0) {
                    PublishData publishData2 = publishData;
                    int iIntValue = numValueOf.intValue();
                    if (publishData2 instanceof EditModelPublishData) {
                        ((EditModelPublishData) publishData2).getEditModel();
                        jLIZ = -1;
                    } else if (publishData2 instanceof CreationDataPublishData) {
                        CreationData creationData = ((CreationDataPublishData) publishData2).getCreationData();
                        C429050GlI c429050GlI = C429050GlI.LIZ;
                        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
                        c429050GlI.getClass();
                        jLIZ = C429050GlI.LIZ(infiniPackData);
                    } else {
                        throw new IllegalStateException();
                    }
                    if (jLIZ > iIntValue) {
                        c0tf3.LIZJ("mlv skip busy time, start pre publish");
                        C0GEE.LIZIZ(emitter, Boolean.TRUE);
                        return;
                    }
                }
                if (EditPagePrePublishController.LJFF()) {
                    c0tf3.LIZJ("no busy time,can start prepublish");
                    C0GEE.LIZIZ(emitter, Boolean.TRUE);
                } else if (((Boolean) ToolsPitayaPrePublishInfiniEnable.LIZ.getValue()).booleanValue()) {
                    PublishPitayaHelper.LIZIZ(C0TEN.LIZJ(publishData), scene, new ALambdaS893S0100000_9(emitter, (SingleEmitter<Boolean>) 574));
                } else {
                    C0GEE.LIZIZ(emitter, Boolean.FALSE);
                }
            }
        }).subscribeOn(Schedulers.computation());
        Intrinsics.checkNotNullExpressionValue(singleSubscribeOn, "subscribeOn(...)");
        return singleSubscribeOn;
    }

    public static Single LIZ(final Context context, final PublishData publishData, final boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        Single singleSubscribeOn = Single.create(new SingleOnSubscribe() { // from class: X.0TCQ
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Integer> emitter) throws UnsupportedBranchException {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                C0TF3 c0tf3 = PrePublishHelper.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("createCalcPrePublishTypeSingle: publishData=");
                sb.append(publishData.hashCode());
                c0tf3.LIZJ(StringBuilderCache.release(sb));
                PublishData publishData2 = publishData;
                Context context2 = context;
                boolean z2 = z;
                C0T4E businessType = publishData2.getBusinessType();
                if (businessType instanceof C0T52) {
                    publishData2.getBusinessType().getClass();
                    if (C749200TKh.LIZIZ(context2) && z2 && PrePublishHelper.LJ(context2)) {
                        C0GEE.LIZIZ(emitter, 2);
                        return;
                    } else if (((Number) InfiniImagesPublishExperiment.LIZ.getValue()).intValue() == 1 && !C749200TKh.LJ(context2)) {
                        C0GEE.LIZIZ(emitter, 1);
                        return;
                    } else {
                        C0GEE.LIZIZ(emitter, 0);
                        return;
                    }
                }
                if (businessType instanceof C0T4G) {
                    publishData2.getBusinessType().getClass();
                    boolean z3 = publishData2 instanceof EditModelPublishData;
                    if (z3) {
                        if (((EditModelPublishData) publishData2).getEditModel().isMvThemeVideoType()) {
                            C0GEE.LIZIZ(emitter, 0);
                            return;
                        } else if (z3) {
                            ((EditModelPublishData) publishData2).getEditModel();
                            throw new UnsupportedBranchException();
                        }
                    } else if (publishData2 instanceof CreationDataPublishData) {
                        ((CreationDataPublishData) publishData2).getCreationData();
                    } else {
                        throw new IllegalStateException();
                    }
                    if (publishData2 instanceof CreationDataPublishData) {
                        if (CreationReviewerExtKt.LLZZZIL(((CreationDataPublishData) publishData2).getCreationData())) {
                            C0GEE.LIZIZ(emitter, 0);
                            return;
                        }
                        if (InfiniVideoPublishExperiment.LIZ() == 2 && C749200TKh.LIZIZ(context2) && z2 && PrePublishHelper.LJ(context2)) {
                            C0GEE.LIZIZ(emitter, 2);
                            return;
                        } else if ((InfiniVideoPublishExperiment.LIZ() == 1 || InfiniVideoPublishExperiment.LIZ() == 2) && !C749200TKh.LJ(context2)) {
                            C0GEE.LIZIZ(emitter, 1);
                            return;
                        } else {
                            C0GEE.LIZIZ(emitter, 0);
                            return;
                        }
                    }
                    throw new IllegalStateException();
                }
                if (businessType instanceof C0T53) {
                    publishData2.getBusinessType().getClass();
                    Lazy lazy = InfiniSlidesPublishExperiment.LIZ;
                    if (((Number) lazy.getValue()).intValue() == 2 && C749200TKh.LIZIZ(context2) && z2 && PrePublishHelper.LJ(context2)) {
                        C0GEE.LIZIZ(emitter, 2);
                        return;
                    } else if ((((Number) lazy.getValue()).intValue() == 1 || ((Number) lazy.getValue()).intValue() == 2) && !C749200TKh.LJ(context2)) {
                        C0GEE.LIZIZ(emitter, 1);
                        return;
                    } else {
                        C0GEE.LIZIZ(emitter, 0);
                        return;
                    }
                }
                throw new NoWhenBranchMatchedException();
            }
        }).subscribeOn(Schedulers.computation());
        Intrinsics.checkNotNullExpressionValue(singleSubscribeOn, "subscribeOn(...)");
        return singleSubscribeOn;
    }

    public static Single LIZLLL(final Context context, final PublishData publishData, final Function0 blockModifier) throws UnsupportedBranchException {
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        Intrinsics.checkNotNullParameter(blockModifier, "blockModifier");
        if (!(publishData instanceof EditModelPublishData)) {
            if (publishData instanceof CreationDataPublishData) {
                final CreationData creationData = ((CreationDataPublishData) publishData).getCreationData();
                Single singleSubscribeOn = Single.create(new SingleOnSubscribe(context, creationData, blockModifier) { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PrePublishHelper$createQueryOrSaveDraftSingle$1$1
                    public final /* synthetic */ CreationData LIZIZ;
                    public final /* synthetic */ Function0<Boolean> LIZJ;

                    {
                        this.LIZIZ = creationData;
                        this.LIZJ = blockModifier;
                    }

                    @Override // io.reactivex.SingleOnSubscribe
                    public final void subscribe(SingleEmitter<PublishData> emitter) {
                        AwemeDraft awemeDraftLJIIIZ;
                        Intrinsics.checkNotNullParameter(emitter, "emitter");
                        C0TF3 c0tf3 = PrePublishHelper.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("createQueryOrSaveDraftSingle: publishData=");
                        sb.append(this.LIZ.hashCode());
                        c0tf3.LIZJ(StringBuilderCache.release(sb));
                        if (AVExternalServiceImpl.LIZ().draftService().queryDraft(1, this.LIZ.getCreationId()) != null) {
                            c0tf3.LIZJ("已经存了草稿，不重复存草稿");
                            C0GEE.LIZIZ(emitter, this.LIZ);
                            return;
                        }
                        if (C416000GCt.LIZ()) {
                            awemeDraftLJIIIZ = (AwemeDraft) FunExtKt.syncGet(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new PrePublishHelper$createQueryOrSaveDraftSingle$1$1$draft$1(this.LIZIZ, null));
                        } else {
                            awemeDraftLJIIIZ = C2268221DjV.LIZ().LJIJI().LJIIIZ(new C426320Ggt(DraftSaveFrom.PRE_PUBLISH, null, this.LIZIZ, null), false, AFLambdaS362S0000000_9.get$arr$(382));
                        }
                        if (awemeDraftLJIIIZ == null) {
                            C0GEE.LIZ(emitter, PrePublishTaskError.SaveDraftError.INSTANCE);
                        } else if (this.LIZJ.invoke().booleanValue()) {
                            C0GEE.LIZ(emitter, PrePublishTaskError.BlockModifyCreationDataError.INSTANCE);
                        } else {
                            C2268221DjV.LIZ().LJIJI().LJ(awemeDraftLJIIIZ, this.LIZIZ, null);
                            C0GEE.LIZIZ(emitter, this.LIZ);
                        }
                    }
                }).subscribeOn(Schedulers.io());
                Intrinsics.checkNotNull(singleSubscribeOn);
                return singleSubscribeOn;
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishData).getEditModel();
        throw new UnsupportedBranchException();
    }

    public static void LJFF(final String reason, final boolean z, final C0T4E c0t4e, final boolean z2) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        CreativeMonitorExperiment.LJII("cancel_pre_publish", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PrePublishHelper$mobCancelPrePublish$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str;
                String str2;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(MiPushCommandMessage.KEY_REASON, reason);
                if (z) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                creativeMobEvent.appendParam("is_edit_page_pre_publish", str);
                C0T4E c0t4e2 = c0t4e;
                if (c0t4e2 != null) {
                    str2 = c0t4e2.LIZ;
                } else {
                    str2 = null;
                }
                creativeMobEvent.appendParam("business_type", str2);
                creativeMobEvent.appendParam("pre_publish_running", z2 ? 1 : 0);
                return Unit.INSTANCE;
            }
        });
    }

    public static Single LIZJ(final Activity activity, final PublishData publishData, final OldIntentData oldIntentData, final AVRecommendHashTagResponse aVRecommendHashTagResponse, final int i) throws UnsupportedBranchException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        if (!(publishData instanceof EditModelPublishData)) {
            if (publishData instanceof CreationDataPublishData) {
                final CreationData creationData = ((CreationDataPublishData) publishData).getCreationData();
                Single singleSubscribeOn = Single.create(new SingleOnSubscribe() { // from class: X.0Gk4
                    @Override // io.reactivex.SingleOnSubscribe
                    public final void subscribe(SingleEmitter<PublishModel> it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        C0TF3 c0tf3 = PrePublishHelper.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("createPrePublishModelSingle: publishData=");
                        sb.append(publishData.hashCode());
                        c0tf3.LIZJ(StringBuilderCache.release(sb));
                        Bundle bundleLJFF = PublishHelper.LJFF(activity, publishData, oldIntentData, aVRecommendHashTagResponse);
                        bundleLJFF.putInt("pre_publish_type", i);
                        PublishModel publishModelLIZIZ = C749690TMe.LIZIZ(bundleLJFF);
                        publishModelLIZIZ.setEditModel(creationData);
                        publishModelLIZIZ.setDraft(null);
                        C0GEE.LIZIZ(it, publishModelLIZIZ);
                    }
                }).subscribeOn(AndroidSchedulers.mainThread());
                Intrinsics.checkNotNullExpressionValue(singleSubscribeOn, "subscribeOn(...)");
                return singleSubscribeOn;
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishData).getEditModel();
        throw new UnsupportedBranchException();
    }

    public static void LJI(final boolean z, final String str, final int i, final boolean z2, final C0T4E c0t4e, final Pair mediaCount, final long j) {
        Intrinsics.checkNotNullParameter(mediaCount, "mediaCount");
        CreativeMonitorExperiment.LJII("start_pre_publish", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PrePublishHelper$mobStartPrePublish$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str2;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("is_success", z ? 1 : 0);
                creativeMobEvent.appendParam("error_msg", str);
                creativeMobEvent.appendParam("pre_publish_type", i);
                creativeMobEvent.appendParam("is_edit_page_pre_publish", Boolean.valueOf(z2));
                C0T4E c0t4e2 = c0t4e;
                if (c0t4e2 != null) {
                    str2 = c0t4e2.LIZ;
                } else {
                    str2 = null;
                }
                creativeMobEvent.appendParam("business_type", str2);
                creativeMobEvent.appendParam("video_compile_cnt", mediaCount.getFirst().intValue());
                creativeMobEvent.appendParam("image_compile_cnt", mediaCount.getSecond().intValue());
                creativeMobEvent.appendParam("duration", j);
                return Unit.INSTANCE;
            }
        });
    }
}

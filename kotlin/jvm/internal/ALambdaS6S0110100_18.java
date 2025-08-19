package kotlin.jvm.internal;

import X.C0T5L;
import X.C0TJ2;
import X.C1G59;
import X.C2274291DtI;
import X.C722060SDx;
import X.C756900Tfp;
import android.app.Activity;
import android.content.Intent;
import android.os.Parcelable;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.creation.ComposerExt;
import com.ss.android.ugc.aweme.familiar.EditActionHook;
import com.ss.android.ugc.aweme.familiar.EditNextBtnConfig;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.publish.EditorNextStepOpt;
import com.ss.android.ugc.aweme.publish.PublishPageAnimation;
import com.ss.android.ugc.aweme.search.api.absettings.AISearchPublishCustomCover;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackCoverModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.StartPublishPageFrom;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.intentdata.OldIntentData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.upload.speedprobe.UploadSpeedProbe;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.creative.AISearchCoverLocalModel;
import com.ss.ugc.aweme.creative.AISearchCoverModel;
import com.ss.ugc.aweme.creative.CoverClipParams;
import com.ss.ugc.aweme.creative.CoverImgModel;
import com.ss.ugc.aweme.creative.PublishModel;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class ALambdaS6S0110100_18 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S0110100_18 aLambdaS6S0110100_18, Object obj) {
        Long lValueOf;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("total_duration", aLambdaS6S0110100_18.j2);
        CKGenericTemplateModel genericTemplateModel = ((GenericTemplate) aLambdaS6S0110100_18.l0).getGenericTemplateModel();
        if (genericTemplateModel != null) {
            lValueOf = Long.valueOf(genericTemplateModel.getType());
        } else {
            lValueOf = null;
        }
        creativeMobEvent.appendParam("type", lValueOf);
        creativeMobEvent.appendParam("is_ready", Boolean.valueOf(aLambdaS6S0110100_18.z1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S0110100_18 aLambdaS6S0110100_18, Object obj) {
        EditActionHook actionHook;
        PublishPageAnimation publishPageAnimation;
        Creation composerData;
        String strLIZJ;
        String strLIZJ2;
        CoverImgModel coverImgModel;
        AISearchCoverModel aiSearchCoverModel;
        CoverImgModel coverImgModel2;
        CoverImgModel coverImgModel3;
        AISearchCoverModel aiSearchCoverModel2;
        AISearchCoverLocalModel aiSearchBackgroundLocal;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        CoverImgModel coverImgModel4;
        AISearchCoverModel aiSearchCoverModel3;
        AISearchCoverModel aiSearchCoverModel4;
        AISearchCoverModel aiSearchCoverModel5;
        AISearchCoverModel aiSearchCoverModel6;
        CoverImgModel coverImgModel5;
        CoverImgModel coverImgModel6;
        AISearchCoverModel aiSearchCoverModel7;
        AISearchCoverLocalModel aiSearchCoverLocal;
        int iIntValue5;
        int iIntValue6;
        int iIntValue7;
        int iIntValue8;
        CoverImgModel coverImgModel7;
        AISearchCoverModel aiSearchCoverModel8;
        AISearchCoverModel aiSearchCoverModel9;
        AISearchCoverModel aiSearchCoverModel10;
        final AISearchCoverModel aiSearchCoverModel11;
        long jLongValue;
        String resPath;
        String resPath2;
        CreationData it = (CreationData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((InfiniNextComponent) aLambdaS6S0110100_18.l0).e.setValue(InfiniNextApi.LeaveEditEvent.TO_PUBLISH_PAGE);
        InfiniNextComponent infiniNextComponent = (InfiniNextComponent) aLambdaS6S0110100_18.l0;
        infiniNextComponent.s = infiniNextComponent.z0().r5();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((InfiniNextComponent) aLambdaS6S0110100_18.l0).getCreationData().getEditorData().getTimeStamp().recordGoNextTime(aLambdaS6S0110100_18.j2, jCurrentTimeMillis);
        ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("realGoToPublish: goNext prepare cost ");
        sb.append(jCurrentTimeMillis - aLambdaS6S0110100_18.j2);
        C1G59.LJIILIIL(infiniFramework, StringBuilderCache.release(sb));
        ((InfiniNextComponent) aLambdaS6S0110100_18.l0).getCreationData().getPublishMobData().setUploadSpeedInfo(UploadSpeedProbe.LIZIZ());
        EditNextBtnConfig nextBtnConfig = ((InfiniNextComponent) aLambdaS6S0110100_18.l0).getCreationData().getUiConfigData().getNextBtnConfig();
        CreationData creationData = null;
        if (nextBtnConfig != null) {
            actionHook = nextBtnConfig.getActionHook();
        } else {
            actionHook = null;
        }
        InfiniNextComponent infiniNextComponent2 = (InfiniNextComponent) aLambdaS6S0110100_18.l0;
        infiniNextComponent2.B = false;
        if (actionHook != null) {
            Intent intent = new Intent();
            CreationData creationData2 = ((InfiniNextComponent) aLambdaS6S0110100_18.l0).getCreationData();
            if (creationData2 instanceof Parcelable) {
                creationData = creationData2;
            }
            intent.putExtra("creation_data", (Parcelable) creationData);
            Function2<Object, Object, Unit> hook = actionHook.getHook();
            if (hook != null) {
                hook.invoke(C2274291DtI.LJ((InfiniNextComponent) aLambdaS6S0110100_18.l0), intent);
            }
        } else {
            Intrinsics.checkNotNullParameter(infiniNextComponent2.getCreationData(), "<this>");
            if (((Boolean) AISearchPublishCustomCover.LIZ.getValue()).booleanValue()) {
                CoverImgModel coverImgModel8 = infiniNextComponent2.getCreationData().getPublishModel().getCoverImgModel();
                if (coverImgModel8 != null && (aiSearchCoverModel11 = coverImgModel8.getAiSearchCoverModel()) != null) {
                    Boolean hasEnterPostPage = aiSearchCoverModel11.getHasEnterPostPage();
                    Boolean bool = Boolean.TRUE;
                    if (!Intrinsics.areEqual(hasEnterPostPage, bool)) {
                        if (aiSearchCoverModel11.getAiSearchCover() != null) {
                            if (Intrinsics.areEqual(C0TJ2.LIZJ(aiSearchCoverModel11), "CoverWithoutEffect")) {
                                if (aiSearchCoverModel11.getAiSearchCoverLocal() != null) {
                                    PublishModel publishModel = infiniNextComponent2.getCreationData().getPublishModel();
                                    AISearchCoverLocalModel aiSearchCoverLocal2 = aiSearchCoverModel11.getAiSearchCoverLocal();
                                    if (aiSearchCoverLocal2 != null) {
                                        resPath2 = aiSearchCoverLocal2.getResPath();
                                    } else {
                                        resPath2 = null;
                                    }
                                    publishModel.setCoverImagePath(resPath2);
                                    aiSearchCoverModel11.setHasAllResources(bool);
                                    infiniNextComponent2.getCreationData().getPublishModel().setCoverImageEdited(true);
                                } else {
                                    aiSearchCoverModel11.setErrMsg("封面资源加载失败");
                                }
                            } else if (Intrinsics.areEqual(C0TJ2.LIZJ(aiSearchCoverModel11), "CoverWithEffect")) {
                                if (aiSearchCoverModel11.getAiSearchCoverLocal() != null && aiSearchCoverModel11.getAiSearchBackgroundLocal() != null) {
                                    PublishModel publishModel2 = infiniNextComponent2.getCreationData().getPublishModel();
                                    AISearchCoverLocalModel aiSearchCoverLocal3 = aiSearchCoverModel11.getAiSearchCoverLocal();
                                    if (aiSearchCoverLocal3 != null) {
                                        resPath = aiSearchCoverLocal3.getResPath();
                                    } else {
                                        resPath = null;
                                    }
                                    publishModel2.setCoverImagePath(resPath);
                                    aiSearchCoverModel11.setHasAllResources(bool);
                                    infiniNextComponent2.getCreationData().getPublishModel().setCoverImageEdited(true);
                                } else {
                                    aiSearchCoverModel11.setErrMsg("封面资源加载失败");
                                }
                            }
                        } else if (aiSearchCoverModel11.getErrMsg() == null) {
                            aiSearchCoverModel11.setErrMsg("读取封面请求未回来");
                        }
                        Long fetchTime = aiSearchCoverModel11.getFetchTime();
                        long jLongValue2 = 0;
                        if (fetchTime != null) {
                            jLongValue = fetchTime.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        final float f = jLongValue / 1000.0f;
                        Long downloadTime = aiSearchCoverModel11.getDownloadTime();
                        if (downloadTime != null) {
                            jLongValue2 = downloadTime.longValue();
                        }
                        final float f2 = jLongValue2 / 1000.0f;
                        CreativeMonitorExperiment.LJII("ai_cover_result", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent$mobAICoverResult$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                                String str;
                                EventMapBuilder creativeMobEvent = eventMapBuilder;
                                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                                creativeMobEvent.appendParam("generation_duration", aiSearchCoverModel11.getServerGenCost());
                                creativeMobEvent.appendParam("request_duration", Float.valueOf(f));
                                creativeMobEvent.appendParam("render_duration", Float.valueOf(f2));
                                if (Intrinsics.areEqual(aiSearchCoverModel11.getHasAllResources(), Boolean.TRUE)) {
                                    str = "success";
                                } else {
                                    str = "fail";
                                }
                                creativeMobEvent.appendParam("result_type", str);
                                creativeMobEvent.appendParam("result_reason", aiSearchCoverModel11.getErrMsg());
                                creativeMobEvent.appendParam("cover_template_id", aiSearchCoverModel11.getTemplateId());
                                creativeMobEvent.appendParam("cover_text", aiSearchCoverModel11.getText());
                                creativeMobEvent.appendParam("pre_id", aiSearchCoverModel11.getPreId());
                                return Unit.INSTANCE;
                            }
                        });
                    }
                }
                CoverImgModel coverImgModel9 = infiniNextComponent2.getCreationData().getPublishModel().getCoverImgModel();
                if (coverImgModel9 != null && coverImgModel9.getAiSearchCoverModel() != null) {
                    CoverImgModel coverImgModel10 = infiniNextComponent2.getCreationData().getPublishModel().getCoverImgModel();
                    if (coverImgModel10 != null && (aiSearchCoverModel10 = coverImgModel10.getAiSearchCoverModel()) != null) {
                        strLIZJ = C0TJ2.LIZJ(aiSearchCoverModel10);
                    } else {
                        strLIZJ = null;
                    }
                    if (Intrinsics.areEqual(strLIZJ, "CoverWithoutEffect")) {
                        CoverImgModel coverImgModel11 = infiniNextComponent2.getCreationData().getPublishModel().getCoverImgModel();
                        if (coverImgModel11 != null && (aiSearchCoverModel6 = coverImgModel11.getAiSearchCoverModel()) != null && Intrinsics.areEqual(aiSearchCoverModel6.getHasAllResources(), Boolean.TRUE) && ((coverImgModel5 = infiniNextComponent2.getCreationData().getPublishModel().getCoverImgModel()) == null || (aiSearchCoverModel9 = coverImgModel5.getAiSearchCoverModel()) == null || !Intrinsics.areEqual(aiSearchCoverModel9.getHasEnterPostPage(), Boolean.TRUE))) {
                            PublishModel publishModel3 = infiniNextComponent2.getCreationData().getPublishModel();
                            if (publishModel3 != null && (coverImgModel7 = publishModel3.getCoverImgModel()) != null && (aiSearchCoverModel8 = coverImgModel7.getAiSearchCoverModel()) != null) {
                                aiSearchCoverModel8.setHasEnterPostPage(Boolean.TRUE);
                            }
                            PublishModel publishModel4 = infiniNextComponent2.getCreationData().getPublishModel();
                            if (publishModel4 != null && (coverImgModel6 = publishModel4.getCoverImgModel()) != null && (aiSearchCoverModel7 = coverImgModel6.getAiSearchCoverModel()) != null && (aiSearchCoverLocal = aiSearchCoverModel7.getAiSearchCoverLocal()) != null) {
                                infiniNextComponent2.getCreationData().getEditorData().getPackData().get(0).setCoverUrl(aiSearchCoverLocal.getResPath());
                                InfiniPackCoverModel coverModel = infiniNextComponent2.getCreationData().getEditorData().getPackData().get(0).getCoverModel();
                                String resPath3 = aiSearchCoverLocal.getResPath();
                                Integer height = aiSearchCoverLocal.getHeight();
                                if (height != null) {
                                    iIntValue5 = height.intValue();
                                } else {
                                    iIntValue5 = 0;
                                }
                                Integer width = aiSearchCoverLocal.getWidth();
                                if (width != null) {
                                    iIntValue6 = width.intValue();
                                } else {
                                    iIntValue6 = 0;
                                }
                                String resPath4 = aiSearchCoverLocal.getResPath();
                                Integer height2 = aiSearchCoverLocal.getHeight();
                                if (height2 != null) {
                                    iIntValue7 = height2.intValue();
                                } else {
                                    iIntValue7 = 0;
                                }
                                Integer width2 = aiSearchCoverLocal.getWidth();
                                if (width2 != null) {
                                    iIntValue8 = width2.intValue();
                                } else {
                                    iIntValue8 = 0;
                                }
                                coverModel.setPickFrameInfo(new CoverClipParams(0L, true, resPath3, iIntValue6, iIntValue5, 0, resPath4, iIntValue8, iIntValue7, new ArrayList(), CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(1.0f), Float.valueOf(1.0f))));
                            }
                        }
                    } else {
                        CoverImgModel coverImgModel12 = infiniNextComponent2.getCreationData().getPublishModel().getCoverImgModel();
                        if (coverImgModel12 != null && (aiSearchCoverModel5 = coverImgModel12.getAiSearchCoverModel()) != null) {
                            strLIZJ2 = C0TJ2.LIZJ(aiSearchCoverModel5);
                        } else {
                            strLIZJ2 = null;
                        }
                        if (Intrinsics.areEqual(strLIZJ2, "CoverWithEffect") && (coverImgModel = infiniNextComponent2.getCreationData().getPublishModel().getCoverImgModel()) != null && (aiSearchCoverModel = coverImgModel.getAiSearchCoverModel()) != null && Intrinsics.areEqual(aiSearchCoverModel.getHasAllResources(), Boolean.TRUE) && ((coverImgModel2 = infiniNextComponent2.getCreationData().getPublishModel().getCoverImgModel()) == null || (aiSearchCoverModel4 = coverImgModel2.getAiSearchCoverModel()) == null || !Intrinsics.areEqual(aiSearchCoverModel4.getHasEnterPostPage(), Boolean.TRUE))) {
                            PublishModel publishModel5 = infiniNextComponent2.getCreationData().getPublishModel();
                            if (publishModel5 != null && (coverImgModel4 = publishModel5.getCoverImgModel()) != null && (aiSearchCoverModel3 = coverImgModel4.getAiSearchCoverModel()) != null) {
                                aiSearchCoverModel3.setHasEnterPostPage(Boolean.TRUE);
                            }
                            PublishModel publishModel6 = infiniNextComponent2.getCreationData().getPublishModel();
                            if (publishModel6 != null && (coverImgModel3 = publishModel6.getCoverImgModel()) != null && (aiSearchCoverModel2 = coverImgModel3.getAiSearchCoverModel()) != null && (aiSearchBackgroundLocal = aiSearchCoverModel2.getAiSearchBackgroundLocal()) != null) {
                                infiniNextComponent2.getCreationData().getEditorData().getPackData().get(0).setCoverUrl(aiSearchBackgroundLocal.getResPath());
                                InfiniPackCoverModel coverModel2 = infiniNextComponent2.getCreationData().getEditorData().getPackData().get(0).getCoverModel();
                                String resPath5 = aiSearchBackgroundLocal.getResPath();
                                Integer height3 = aiSearchBackgroundLocal.getHeight();
                                if (height3 != null) {
                                    iIntValue = height3.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                Integer width3 = aiSearchBackgroundLocal.getWidth();
                                if (width3 != null) {
                                    iIntValue2 = width3.intValue();
                                } else {
                                    iIntValue2 = 0;
                                }
                                String resPath6 = aiSearchBackgroundLocal.getResPath();
                                Integer height4 = aiSearchBackgroundLocal.getHeight();
                                if (height4 != null) {
                                    iIntValue3 = height4.intValue();
                                } else {
                                    iIntValue3 = 0;
                                }
                                Integer width4 = aiSearchBackgroundLocal.getWidth();
                                if (width4 != null) {
                                    iIntValue4 = width4.intValue();
                                } else {
                                    iIntValue4 = 0;
                                }
                                coverModel2.setPickFrameInfo(new CoverClipParams(0L, true, resPath5, iIntValue2, iIntValue, 0, resPath6, iIntValue4, iIntValue3, new ArrayList(), CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(1.0f), Float.valueOf(1.0f))));
                            }
                        }
                    }
                }
            }
            Activity activity = C2274291DtI.LJ((InfiniNextComponent) aLambdaS6S0110100_18.l0);
            StartPublishPageFrom from = StartPublishPageFrom.EDIT;
            boolean z = aLambdaS6S0110100_18.z1;
            boolean z2 = ((InfiniNextComponent) aLambdaS6S0110100_18.l0).A;
            if (EditorNextStepOpt.LIZ().getNoPageAnimation()) {
                publishPageAnimation = new PublishPageAnimation(null, null);
            } else {
                publishPageAnimation = null;
            }
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(from, "from");
            PublishPageParams publishPageParams = new PublishPageParams(C722060SDx.LIZIZ(it, null, null, 3), OldIntentData.LIZ(C0T5L.LIZ(), "infini_edit"), from, z);
            if (!z2 && (composerData = publishPageParams.a.getComposerData()) != null) {
                PublishData publishData = publishPageParams.a;
                if (publishData instanceof EditModelPublishData) {
                    VideoPublishEditModel editModel = ((EditModelPublishData) publishData).getEditModel();
                    PublishComposer publish = composerData.getPublish();
                    if (publish != null) {
                        ComposerExt.LJIIL(publish, editModel);
                    }
                    BizData bizData = composerData.getBizData();
                    if (bizData != null) {
                        ComposerExt.LJIIIZ(bizData, editModel);
                    }
                } else if (publishData instanceof CreationDataPublishData) {
                    CreationData creationData3 = ((CreationDataPublishData) publishData).getCreationData();
                    PublishComposer publish2 = composerData.getPublish();
                    if (publish2 != null) {
                        ComposerExt.LJII(creationData3, publish2);
                    }
                    BizData bizData2 = composerData.getBizData();
                    if (bizData2 != null) {
                        ComposerExt.LJI(creationData3, bizData2);
                    }
                } else {
                    throw new IllegalStateException();
                }
            }
            C756900Tfp.LIZ().LJJ(activity, publishPageParams, 1, publishPageAnimation);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S0110100_18(long j, GenericTemplate genericTemplate, boolean z, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l0 = genericTemplate;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S0110100_18(InfiniNextComponent infiniNextComponent, long j, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = infiniNextComponent;
        this.j2 = j;
        this.z1 = z;
    }
}

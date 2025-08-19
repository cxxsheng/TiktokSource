package com.ss.android.ugc.aweme.social;

import X.C01Z8;
import X.C2268221DjV;
import X.C545300LKb;
import X.C545370LKi;
import X.C701360RWh;
import X.C701690RXo;
import X.InterfaceC545290LKa;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.NullValueException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.model.TaskMentionedUser;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.MainShootBizData;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.RecordPerfData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.NoteConfig;
import com.ss.ugc.aweme.creation.base.User;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.camera.CameraMusic;
import com.ss.ugc.aweme.creation.publish.Mission;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.creative.VideoQualityParams;
import dmt.av.video.superentrance.SuperEntranceServiceImpl;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class InfiniComposerConfigParser {
    public final Context LIZ;
    public final Creation LIZIZ;

    public static void LJII(Mission mission) {
        if (mission == null) {
            return;
        }
        if (mission.getChallengeNames().isEmpty() && mission.getMentionedUsers().isEmpty()) {
            return;
        }
        C701690RXo c701690RXoLJ = C701690RXo.LJ();
        List<String> challengeNames = mission.getChallengeNames();
        List<User> mentionedUsers = mission.getMentionedUsers();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mentionedUsers, 10));
        for (User user : mentionedUsers) {
            TaskMentionedUser taskMentionedUser = new TaskMentionedUser();
            taskMentionedUser.setUserId(user.getUserId());
            taskMentionedUser.setNickname(user.getNickname());
            taskMentionedUser.setSecUid(taskMentionedUser.getSecUid());
            arrayList.add(taskMentionedUser);
        }
        c701690RXoLJ.LJFF = new C701360RWh(null, null, null, null, null, null, challengeNames, CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r4v49 */
    public final void LIZIZ(Intent initialIntent) {
        ?? r4;
        Mission mission;
        BizDataCompat bizDataCompat;
        MainShootBizData mainShootBizData;
        String effectTip;
        BizDataCompat bizDataCompat2;
        MainShootBizData mainShootBizData2;
        BizDataCompat bizDataCompat3;
        MainShootBizData mainShootBizData3;
        boolean z;
        boolean z2;
        HashMap<String, String> extraMap;
        String effectSocialData;
        NoteConfig noteConfig;
        String templateId;
        Effect customizedProp;
        String customizedPropId;
        Effect effect;
        String effectId;
        CameraMusic music;
        String id;
        Intrinsics.checkNotNullParameter(initialIntent, "initialIntent");
        String templateId2 = null;
        MusicModel musicModel = null;
        RecordPresetResource recordPresetResource = new RecordPresetResource(null, null, null, null, null, null, null, null, null, null, null, null);
        CameraComposer camera = this.LIZIZ.getCamera();
        DataConfig dataConfig = this.LIZIZ.getDataConfig();
        BizData bizData = this.LIZIZ.getBizData();
        if ((bizData instanceof BizDataCompat) && (bizDataCompat3 = (BizDataCompat) bizData) != null && (mainShootBizData3 = bizDataCompat3.getMainShootBizData()) != null) {
            if (mainShootBizData3.getAutoUseMusic() != null) {
                recordPresetResource = recordPresetResource.copy(recordPresetResource.effectId, recordPresetResource.effect, mainShootBizData3.getAutoUseMusic(), recordPresetResource.musicModel, recordPresetResource.lastGroupId, recordPresetResource.customizedPropId, recordPresetResource.customizedProp, recordPresetResource.imageTemplateId, recordPresetResource.insertPropIds, recordPresetResource.effectList, recordPresetResource.effectSocialData, recordPresetResource.extraMap);
                mainShootBizData3.setAutoUseMusic(null);
            }
            if (camera != null && (music = camera.getMusic()) != null && music.getId() != null) {
                CameraMusic music2 = camera.getMusic();
                if (music2 != null) {
                    id = music2.getId();
                } else {
                    id = null;
                }
                recordPresetResource = recordPresetResource.copy(recordPresetResource.effectId, recordPresetResource.effect, id, recordPresetResource.musicModel, recordPresetResource.lastGroupId, recordPresetResource.customizedPropId, recordPresetResource.customizedProp, recordPresetResource.imageTemplateId, recordPresetResource.insertPropIds, recordPresetResource.effectList, recordPresetResource.effectSocialData, recordPresetResource.extraMap);
                CameraMusic music3 = camera.getMusic();
                if (music3 != null) {
                    music3.setId(null);
                }
            }
            if (mainShootBizData3.getAutoUseSticker() != null) {
                recordPresetResource = recordPresetResource.copy(mainShootBizData3.getAutoUseSticker(), recordPresetResource.effect, recordPresetResource.musicId, recordPresetResource.musicModel, recordPresetResource.lastGroupId, recordPresetResource.customizedPropId, recordPresetResource.customizedProp, recordPresetResource.imageTemplateId, recordPresetResource.insertPropIds, recordPresetResource.effectList, recordPresetResource.effectSocialData, recordPresetResource.extraMap);
                mainShootBizData3.setAutoUseSticker(null);
            }
            if (mainShootBizData3.getSticker() != null) {
                recordPresetResource = recordPresetResource.copy(mainShootBizData3.getSticker(), recordPresetResource.effect, recordPresetResource.musicId, recordPresetResource.musicModel, recordPresetResource.lastGroupId, recordPresetResource.customizedPropId, recordPresetResource.customizedProp, recordPresetResource.imageTemplateId, recordPresetResource.insertPropIds, recordPresetResource.effectList, recordPresetResource.effectSocialData, recordPresetResource.extraMap);
                mainShootBizData3.setSticker(null);
            }
            if (mainShootBizData3.getCustomizedPropId() != null) {
                recordPresetResource = recordPresetResource.copy(recordPresetResource.effectId, recordPresetResource.effect, recordPresetResource.musicId, recordPresetResource.musicModel, recordPresetResource.lastGroupId, mainShootBizData3.getCustomizedPropId(), recordPresetResource.customizedProp, recordPresetResource.imageTemplateId, recordPresetResource.insertPropIds, recordPresetResource.effectList, recordPresetResource.effectSocialData, recordPresetResource.extraMap);
                mainShootBizData3.setCustomizedPropId(null);
            }
            if (mainShootBizData3.getEffectSocialData() != null) {
                recordPresetResource = recordPresetResource.copy(recordPresetResource.effectId, recordPresetResource.effect, recordPresetResource.musicId, recordPresetResource.musicModel, recordPresetResource.lastGroupId, recordPresetResource.customizedPropId, recordPresetResource.customizedProp, recordPresetResource.imageTemplateId, recordPresetResource.insertPropIds, recordPresetResource.effectList, mainShootBizData3.getEffectSocialData(), recordPresetResource.extraMap);
                mainShootBizData3.setEffectSocialData(null);
            }
            if (mainShootBizData3.getResourceExtraMap() != null) {
                recordPresetResource = recordPresetResource.copy(recordPresetResource.effectId, recordPresetResource.effect, recordPresetResource.musicId, recordPresetResource.musicModel, recordPresetResource.lastGroupId, recordPresetResource.customizedPropId, recordPresetResource.customizedProp, recordPresetResource.imageTemplateId, recordPresetResource.insertPropIds, recordPresetResource.effectList, recordPresetResource.effectSocialData, mainShootBizData3.getResourceExtraMap());
                mainShootBizData3.setResourceExtraMap(null);
            }
            if (mainShootBizData3.getRecordPresetResource() != null) {
                if (recordPresetResource.getEffectId() == null) {
                    RecordPresetResource recordPresetResource2 = mainShootBizData3.getRecordPresetResource();
                    if (recordPresetResource2 != null) {
                        effectId = recordPresetResource2.getEffectId();
                    } else {
                        effectId = null;
                    }
                    recordPresetResource = recordPresetResource.copy(effectId, recordPresetResource.effect, recordPresetResource.musicId, recordPresetResource.musicModel, recordPresetResource.lastGroupId, recordPresetResource.customizedPropId, recordPresetResource.customizedProp, recordPresetResource.imageTemplateId, recordPresetResource.insertPropIds, recordPresetResource.effectList, recordPresetResource.effectSocialData, recordPresetResource.extraMap);
                }
                if (recordPresetResource.getMusicModel() == null) {
                    RecordPresetResource recordPresetResource3 = mainShootBizData3.getRecordPresetResource();
                    if (recordPresetResource3 != null) {
                        musicModel = recordPresetResource3.getMusicModel();
                    }
                    recordPresetResource = recordPresetResource.copy(recordPresetResource.effectId, recordPresetResource.effect, recordPresetResource.musicId, musicModel, recordPresetResource.lastGroupId, recordPresetResource.customizedPropId, recordPresetResource.customizedProp, recordPresetResource.imageTemplateId, recordPresetResource.insertPropIds, recordPresetResource.effectList, recordPresetResource.effectSocialData, recordPresetResource.extraMap);
                }
                if (recordPresetResource.getEffect() == null) {
                    RecordPresetResource recordPresetResource4 = mainShootBizData3.getRecordPresetResource();
                    if (recordPresetResource4 != null) {
                        effect = recordPresetResource4.getEffect();
                    } else {
                        effect = null;
                    }
                    recordPresetResource = recordPresetResource.copy(recordPresetResource.effectId, effect, recordPresetResource.musicId, recordPresetResource.musicModel, recordPresetResource.lastGroupId, recordPresetResource.customizedPropId, recordPresetResource.customizedProp, recordPresetResource.imageTemplateId, recordPresetResource.insertPropIds, recordPresetResource.effectList, recordPresetResource.effectSocialData, recordPresetResource.extraMap);
                }
                if (recordPresetResource.getCustomizedPropId() == null) {
                    RecordPresetResource recordPresetResource5 = mainShootBizData3.getRecordPresetResource();
                    if (recordPresetResource5 != null) {
                        customizedPropId = recordPresetResource5.getCustomizedPropId();
                    } else {
                        customizedPropId = null;
                    }
                    recordPresetResource = recordPresetResource.copy(recordPresetResource.effectId, recordPresetResource.effect, recordPresetResource.musicId, recordPresetResource.musicModel, recordPresetResource.lastGroupId, customizedPropId, recordPresetResource.customizedProp, recordPresetResource.imageTemplateId, recordPresetResource.insertPropIds, recordPresetResource.effectList, recordPresetResource.effectSocialData, recordPresetResource.extraMap);
                }
                if (recordPresetResource.getCustomizedProp() == null) {
                    RecordPresetResource recordPresetResource6 = mainShootBizData3.getRecordPresetResource();
                    if (recordPresetResource6 != null) {
                        customizedProp = recordPresetResource6.getCustomizedProp();
                    } else {
                        customizedProp = null;
                    }
                    recordPresetResource = recordPresetResource.copy(recordPresetResource.effectId, recordPresetResource.effect, recordPresetResource.musicId, recordPresetResource.musicModel, recordPresetResource.lastGroupId, recordPresetResource.customizedPropId, customizedProp, recordPresetResource.imageTemplateId, recordPresetResource.insertPropIds, recordPresetResource.effectList, recordPresetResource.effectSocialData, recordPresetResource.extraMap);
                }
                if (dataConfig != null && (noteConfig = dataConfig.getNoteConfig()) != null && (templateId = noteConfig.getTemplateId()) != null && templateId.length() > 0) {
                    NoteConfig noteConfig2 = dataConfig.getNoteConfig();
                    if (noteConfig2 != null) {
                        templateId2 = noteConfig2.getTemplateId();
                    }
                    z2 = true;
                    recordPresetResource = recordPresetResource.copy(recordPresetResource.effectId, recordPresetResource.effect, recordPresetResource.musicId, recordPresetResource.musicModel, recordPresetResource.lastGroupId, recordPresetResource.customizedPropId, recordPresetResource.customizedProp, templateId2, recordPresetResource.insertPropIds, recordPresetResource.effectList, recordPresetResource.effectSocialData, recordPresetResource.extraMap);
                } else {
                    z2 = true;
                }
                if (recordPresetResource.getEffectSocialData() == null) {
                    RecordPresetResource recordPresetResource7 = mainShootBizData3.getRecordPresetResource();
                    if (recordPresetResource7 != null) {
                        effectSocialData = recordPresetResource7.getEffectSocialData();
                    } else {
                        effectSocialData = null;
                    }
                    recordPresetResource = recordPresetResource.copy(recordPresetResource.effectId, recordPresetResource.effect, recordPresetResource.musicId, recordPresetResource.musicModel, recordPresetResource.lastGroupId, recordPresetResource.customizedPropId, recordPresetResource.customizedProp, recordPresetResource.imageTemplateId, recordPresetResource.insertPropIds, recordPresetResource.effectList, effectSocialData, recordPresetResource.extraMap);
                }
                z = z2;
                if (recordPresetResource.getExtraMap() == null) {
                    RecordPresetResource recordPresetResource8 = mainShootBizData3.getRecordPresetResource();
                    if (recordPresetResource8 != null) {
                        extraMap = recordPresetResource8.getExtraMap();
                    } else {
                        extraMap = null;
                    }
                    recordPresetResource = recordPresetResource.copy(recordPresetResource.effectId, recordPresetResource.effect, recordPresetResource.musicId, recordPresetResource.musicModel, recordPresetResource.lastGroupId, recordPresetResource.customizedPropId, recordPresetResource.customizedProp, recordPresetResource.imageTemplateId, recordPresetResource.insertPropIds, recordPresetResource.effectList, recordPresetResource.effectSocialData, extraMap);
                    z = z2;
                }
            } else {
                z = true;
            }
            r4 = z;
            if (!recordPresetResource.isEmpty()) {
                mainShootBizData3.setRecordPresetResource(recordPresetResource);
                r4 = z;
            }
        } else {
            r4 = 1;
        }
        LJIIIIZZ(initialIntent);
        BizData bizData2 = this.LIZIZ.getBizData();
        if ((bizData2 instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData2) != null && (mainShootBizData = bizDataCompat.getMainShootBizData()) != null && Intrinsics.areEqual(mainShootBizData.isSuperEntrance(), Boolean.TRUE)) {
            BizData bizData3 = this.LIZIZ.getBizData();
            if ((bizData3 instanceof BizDataCompat) && (bizDataCompat2 = (BizDataCompat) bizData3) != null && (mainShootBizData2 = bizDataCompat2.getMainShootBizData()) != null) {
                mainShootBizData2.setPrepareFilter(false);
            }
            Effect effectLIZ = new C545300LKb().LIZ();
            if (effectLIZ != null) {
                try {
                    effectTip = C01Z8.LIZIZ.LIZ.getSuperEntranceConfig().getEffectTip();
                } catch (NullValueException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.inf12", "dealWithSuperEntrance", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    effectTip = "";
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(effectLIZ.getEffectId());
                initialIntent.putExtra("extra_camera_facing", (int) r4);
                initialIntent.putExtra("extra_super_entrance_pop", effectTip);
                initialIntent.putStringArrayListExtra("reuse_sticker_ids", arrayList);
                initialIntent.putExtra("first_sticker", (Parcelable) effectLIZ);
            }
            SuperEntranceServiceImpl.LIZIZ.getValue().setSuperEntranceRecordClicked(this.LIZ, r4);
            CreativeMonitorExperiment.LJII("super_entrance_icon_click", new ALambdaS896S0100000_12(this, 835));
        }
        PublishComposer publish = this.LIZIZ.getPublish();
        if (publish != null) {
            mission = publish.getMission();
        } else {
            mission = null;
        }
        LJII(mission);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:268:0x06ac  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0211  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(android.content.Intent r47) {
        /*
            Method dump skipped, instructions count: 1906
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.InfiniComposerConfigParser.LJIIIIZZ(android.content.Intent):void");
    }

    public InfiniComposerConfigParser(Context context, Creation creation) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creation, "creation");
        this.LIZ = context;
        this.LIZIZ = creation;
    }

    public static void LIZLLL(Integer num, Intent intent) {
        if (num != null && num.intValue() == 1) {
            Intrinsics.checkNotNullExpressionValue(intent.putExtra("extra_to_status", true), "putExtra(...)");
            return;
        }
        if (num == null) {
            return;
        }
        if (num.intValue() == 2) {
            intent.putExtra("to_live", true);
            Intrinsics.checkNotNull(intent.putExtra("record_default_tab", num.intValue()));
            return;
        }
        int iIntValue = num.intValue();
        if (iIntValue < 0 || iIntValue == 0) {
            return;
        }
        intent.putExtra("record_default_tab", num);
    }

    public static CreationData LIZJ(Intent intent, InfiniComposer infiniComposer) {
        String prePage;
        VideoQualityParams videoQualityParams;
        FlowConfig flowConfig;
        Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
        Intrinsics.checkNotNullParameter(intent, "intent");
        long jCurrentTimeMillis = System.currentTimeMillis();
        CreationData creationData = new CreationData();
        creationData.setRestoreType(0);
        InfiniProjectData editorData = creationData.getEditorData();
        RecordPerfData recordPerfData = (RecordPerfData) intent.getParcelableExtra("extra_record_perf_data");
        if (recordPerfData == null || (prePage = recordPerfData.getPrePage()) == null) {
            prePage = "album";
        }
        editorData.setEditorPrePage(prePage);
        Iterator<T> it = C2268221DjV.LIZ().LJJIIJ().LJIJ(creationData).iterator();
        while (it.hasNext()) {
            ((InterfaceC545290LKa) it.next()).LIZ(intent, infiniComposer);
        }
        creationData.getEditReportModel().setTodayInPast(intent.getStringExtra("today_in_past"));
        creationData.getEditReportModel().setContentSource("upload");
        EditReportModel editReportModel = creationData.getEditReportModel();
        Serializable serializableExtra = intent.getSerializableExtra("infini_video_quality_params");
        if (serializableExtra instanceof VideoQualityParams) {
            videoQualityParams = (VideoQualityParams) serializableExtra;
        } else {
            videoQualityParams = null;
        }
        editReportModel.setVideoQualityParams(videoQualityParams);
        creationData.getEditorData().getTimeStamp().recordLaunchTime(infiniComposer.getFirstFrameStartTime(), jCurrentTimeMillis, System.currentTimeMillis());
        C545370LKi.LIZ(creationData, creationData.getCreation());
        C545370LKi.LIZIZ(creationData, creationData.getCreation(), Boolean.FALSE);
        FlowConfig flowConfig2 = creationData.getFlowConfig();
        if ((flowConfig2 == null || flowConfig2.getPublishNoLandingStack() == null) && (flowConfig = creationData.getFlowConfig()) != null) {
            flowConfig.setPublishNoLandingStack(PublishNoLandingStack.Companion.getPublishNoLandingStack(null));
        }
        CreationReviewerExtKt.b0(creationData);
        return creationData;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0093 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0102 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0109  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(boolean r17, boolean r18, kotlin.coroutines.Continuation<? super android.content.Intent> r19) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.InfiniComposerConfigParser.LIZ(boolean, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJI(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r8, android.content.Intent r9, boolean r10, kotlin.coroutines.Continuation r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.social.InfiniComposerConfigParser$processCreationDataForPublish$1
            if (r0 == 0) goto Lb6
            r5 = r11
            com.ss.android.ugc.aweme.social.InfiniComposerConfigParser$processCreationDataForPublish$1 r5 = (com.ss.android.ugc.aweme.social.InfiniComposerConfigParser$processCreationDataForPublish$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lb6
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r6 = 2
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L35
            if (r0 == r2) goto L29
            if (r0 != r6) goto Lbd
            kotlin.ResultKt.throwOnFailure(r1)
        L26:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L29:
            java.lang.Object r8 = r5.L$1
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r8 = (com.ss.android.ugc.aweme.shortvideo.infini.CreationData) r8
            java.lang.Object r2 = r5.L$0
            com.ss.android.ugc.aweme.social.InfiniComposerConfigParser r2 = (com.ss.android.ugc.aweme.social.InfiniComposerConfigParser) r2
            kotlin.ResultKt.throwOnFailure(r1)
            goto La0
        L35:
            kotlin.ResultKt.throwOnFailure(r1)
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r8.getEditContextModel()
            if (r0 == 0) goto L44
            java.lang.String r0 = r0.getCreationId()
            if (r0 != 0) goto L55
        L44:
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r1 = r8.getEditContextModel()
            if (r1 == 0) goto L55
            java.util.UUID r0 = java.util.UUID.randomUUID()
            java.lang.String r0 = r0.toString()
            r1.setCreationId(r0)
        L55:
            java.lang.String r0 = "extra_publish_model"
            android.os.Parcelable r1 = r9.getParcelableExtra(r0)
            boolean r0 = r1 instanceof com.ss.ugc.aweme.creative.PublishModel
            if (r0 == 0) goto L66
            com.ss.ugc.aweme.creative.PublishModel r1 = (com.ss.ugc.aweme.creative.PublishModel) r1
            if (r1 == 0) goto L66
            r8.setPublishModel(r1)
        L66:
            com.ss.android.ugc.aweme.services.composer.common.Creation r0 = r7.LIZIZ
            com.ss.ugc.aweme.creation.publish.PublishComposer r0 = r0.getPublish()
            if (r0 == 0) goto L71
            com.ss.android.ugc.aweme.creation.ComposerExt.LJII(r8, r0)
        L71:
            com.ss.android.ugc.aweme.services.composer.common.Creation r0 = r7.LIZIZ
            com.ss.ugc.aweme.creation.BizData r0 = r0.getBizData()
            if (r0 == 0) goto L7c
            com.ss.android.ugc.aweme.creation.ComposerExt.LJI(r8, r0)
        L7c:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.b0(r8)
            if (r10 == 0) goto Lc5
            r5.L$0 = r7
            r5.L$1 = r8
            r5.label = r2
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()
            com.ss.android.ugc.aweme.social.InfiniComposerConfigParser$parseChallenge$2 r0 = new com.ss.android.ugc.aweme.social.InfiniComposerConfigParser$parseChallenge$2
            r0.<init>(r7, r8, r3)
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r5)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 == r0) goto L9c
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L9c:
            if (r1 != r4) goto L9f
            return r4
        L9f:
            r2 = r7
        La0:
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.social.InfiniComposerConfigParser$processCreationDataForPublish$3 r0 = new com.ss.android.ugc.aweme.social.InfiniComposerConfigParser$processCreationDataForPublish$3
            r0.<init>(r2, r8, r3)
            r5.L$0 = r3
            r5.L$1 = r3
            r5.label = r6
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r5)
            if (r0 != r4) goto L26
            return r4
        Lb6:
            com.ss.android.ugc.aweme.social.InfiniComposerConfigParser$processCreationDataForPublish$1 r5 = new com.ss.android.ugc.aweme.social.InfiniComposerConfigParser$processCreationDataForPublish$1
            r5.<init>(r7, r11)
            goto L12
        Lbd:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Lc5:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.InfiniComposerConfigParser.LJI(com.ss.android.ugc.aweme.shortvideo.infini.CreationData, android.content.Intent, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(android.content.Context r6, com.ss.android.ugc.aweme.services.composer.common.Creation r7, com.ss.android.ugc.aweme.social.bind.ComposerBindSourceParser.LandingPage r8, android.content.Intent r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r5 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.social.InfiniComposerConfigParser$parseBindResource$1
            if (r0 == 0) goto L24
            r4 = r10
            com.ss.android.ugc.aweme.social.InfiniComposerConfigParser$parseBindResource$1 r4 = (com.ss.android.ugc.aweme.social.InfiniComposerConfigParser$parseBindResource$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L24
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L36
            if (r0 != r1) goto L2e
            java.lang.Object r7 = r4.L$0
            com.ss.android.ugc.aweme.services.composer.common.Creation r7 = (com.ss.android.ugc.aweme.services.composer.common.Creation) r7
            goto L2a
        L24:
            com.ss.android.ugc.aweme.social.InfiniComposerConfigParser$parseBindResource$1 r4 = new com.ss.android.ugc.aweme.social.InfiniComposerConfigParser$parseBindResource$1
            r4.<init>(r5, r10)
            goto L12
        L2a:
            kotlin.ResultKt.throwOnFailure(r3)     // Catch: java.lang.Throwable -> L49
            goto La6
        L2e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L36:
            kotlin.ResultKt.throwOnFailure(r3)
            com.ss.android.ugc.aweme.social.bind.ComposerBindSourceParser r0 = new com.ss.android.ugc.aweme.social.bind.ComposerBindSourceParser
            r0.<init>(r6, r7)
            r4.L$0 = r7     // Catch: java.lang.Throwable -> L49
            r4.label = r1     // Catch: java.lang.Throwable -> L49
            java.lang.Object r0 = r0.LIZ(r8, r9, r4)     // Catch: java.lang.Throwable -> L49
            if (r0 != r2) goto La6
            return r2
        L49:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.so.inf12"
            java.lang.String r2 = "pabires2"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.ss.android.ugc.aweme.log.ToolsLogBusiness$ComposerScheme r2 = com.ss.android.ugc.aweme.log.ToolsLogBusiness.ComposerScheme.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "parseBindResource error: "
            r1.append(r0)
            java.lang.String r0 = r4.getMessage()
            if (r0 != 0) goto L68
            java.lang.String r0 = ""
        L68:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.e(r2, r0)
            java.lang.String r2 = r4.getMessage()
            com.ss.ugc.aweme.creation.BizData r1 = r7.getBizData()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat
            r4 = 0
            if (r0 == 0) goto Lad
            com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat r1 = (com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat) r1
        L81:
            if (r1 == 0) goto Lab
            java.lang.String r1 = r1.getRawSchema()
        L87:
            com.ss.android.ugc.aweme.social.log.ComposerLogUtils$LogText r3 = new com.ss.android.ugc.aweme.social.log.ComposerLogUtils$LogText
            r0 = 0
            r3.<init>(r0, r2, r1)
            com.ss.android.ugc.aweme.social.log.ComposerLogUtils$ComposerStage r2 = com.ss.android.ugc.aweme.social.log.ComposerLogUtils.ComposerStage.EDITOR_BIND_RESOURCE
            com.ss.ugc.aweme.creation.BizData r0 = r7.getBizData()
            if (r0 == 0) goto La9
            java.lang.String r1 = r0.getCreationId()
        L99:
            com.ss.ugc.aweme.creation.BizData r0 = r7.getBizData()
            if (r0 == 0) goto La3
            java.lang.String r4 = r0.getShootWay()
        La3:
            X.C0LCE.LIZ(r3, r2, r1, r4)
        La6:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        La9:
            r1 = r4
            goto L99
        Lab:
            r1 = r4
            goto L87
        Lad:
            r1 = r4
            goto L81
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.InfiniComposerConfigParser.LJ(android.content.Context, com.ss.android.ugc.aweme.services.composer.common.Creation, com.ss.android.ugc.aweme.social.bind.ComposerBindSourceParser$LandingPage, android.content.Intent, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJFF(android.content.Context r8, com.ss.android.ugc.aweme.services.composer.common.Creation r9, boolean r10, boolean r11, boolean r12, kotlin.coroutines.Continuation<? super android.content.Intent> r13) {
        /*
            Method dump skipped, instructions count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.InfiniComposerConfigParser.LJFF(android.content.Context, com.ss.android.ugc.aweme.services.composer.common.Creation, boolean, boolean, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

package com.bytedance.xbridge.cn.gen;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.model.TaskMentionedUser;
import com.ss.android.ugc.aweme.draft.DraftFileUtils;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVNationalTask;
import com.ss.android.ugc.aweme.shortvideo.PublishExternalModel;
import com.ss.android.ugc.aweme.shortvideo.TaskAnchorInfo;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.dynamic.commerce.core.DynamicRecordContext;
import com.ss.android.ugc.dynamic.network.api.ActivityInfoApi;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.poi.POIModel;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class xbridge_Creator_x_studioEnterStudioPublishPage {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0Tgn
            public final String a = "x.studioEnterStudioPublishPage";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r14v0, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r14v1, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r14v3, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r14v4, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r9v5, types: [X.0Tdd] */
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) throws JSONException {
                String strRemovePrefix;
                boolean z;
                TaskAnchorInfo anchor;
                boolean z2;
                boolean z3;
                int activityVideoType;
                String musicId;
                String activityConfig;
                ?? EmptyList;
                String activityConfig2;
                String str;
                Uri uri;
                String activityConfig3;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
                if (contextProviderFactory == null) {
                    XCoreBridgeMethod.onFailure$default(this, callback, 0, "ContextProviderFactory not found", null, 8, null);
                    return;
                }
                Activity activity = (Activity) contextProviderFactory.provideInstance(FragmentActivity.class);
                if (activity == null) {
                    XCoreBridgeMethod.onFailure$default(this, callback, 0, "Activity not found", null, 8, null);
                    return;
                }
                C0R1H c0r1h = (C0R1H) contextProviderFactory.provideInstance(InterfaceC687550QrG.class);
                if (c0r1h == null) {
                    XCoreBridgeMethod.onFailure$default(this, callback, 0, "CameraApiComponent not found", null, 8, null);
                    return;
                }
                DynamicRecordContext dynamicRecordContext = (DynamicRecordContext) contextProviderFactory.provideInstance(DynamicRecordContext.class);
                if (dynamicRecordContext == null) {
                    XCoreBridgeMethod.onFailure$default(this, callback, 0, "DynamicRecordContext not found", null, 8, null);
                    return;
                }
                if (((params.hasKey("videoID") && (strRemovePrefix = StringsKt__StringsKt.removePrefix(params.getString("videoID"), (CharSequence) "file:///")) != null) || (strRemovePrefix = dynamicRecordContext.j) != null) && strRemovePrefix.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("recordVideoPath is null or empty [path:");
                    sb.append(strRemovePrefix);
                    sb.append(']');
                    XCoreBridgeMethod.onFailure$default(this, callback, 0, StringBuilderCache.release(sb), null, 8, null);
                    return;
                }
                if (!FileUtils.LIZJ(strRemovePrefix)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("recordVideoPath not exist [path:");
                    sb2.append(strRemovePrefix);
                    sb2.append(']');
                    XCoreBridgeMethod.onFailure$default(this, callback, 0, StringBuilderCache.release(sb2), null, 8, null);
                    return;
                }
                VideoPublishEditModel videoPublishEditModelLIZ = dynamicRecordContext.f;
                if (videoPublishEditModelLIZ == null) {
                    Intent intent = activity.getIntent();
                    Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
                    String stringExtra = intent.getStringExtra("shoot_way");
                    AVChallenge aVChallenge = C701580RXd.LIZ;
                    if (aVChallenge != null) {
                        anchor = C702220RZp.LIZJ(aVChallenge).getAnchor();
                    } else {
                        anchor = null;
                    }
                    if (anchor == null && TextUtils.equals(stringExtra, "task_platform")) {
                        AVNationalTask aVNationalTask = C701690RXo.LJ().LIZLLL;
                        if (aVNationalTask != null) {
                            anchor = aVNationalTask.getAnchor();
                        } else {
                            anchor = null;
                        }
                    }
                    if (anchor != null) {
                        String stringExtra2 = intent.getStringExtra("enter_from");
                        if (stringExtra2 == null) {
                            stringExtra2 = "task_platform";
                        }
                        C702680RaZ.LJII(intent, C2268221DjV.LIZ().LJJ().LIZ(anchor, stringExtra2));
                    }
                    if (params.hasKey("needAudioAudit")) {
                        z2 = params.getBoolean("needAudioAudit");
                    } else {
                        z2 = false;
                    }
                    if (params.hasKey("needVideoAudit")) {
                        z3 = params.getBoolean("needVideoAudit");
                    } else {
                        z3 = false;
                    }
                    videoPublishEditModelLIZ = C2268221DjV.LIZ().LJIIZILJ().LIZ(intent, "DynamicVideoRecordActivity");
                    videoPublishEditModelLIZ.setDynamicRecorderNeedUploadAudio(z2);
                    videoPublishEditModelLIZ.setDynamicRecorderNeedUploadVideo(z3);
                    VideoPublishEditModelExtKt.LJJLIIIJ(videoPublishEditModelLIZ, strRemovePrefix, new IAVPublishService.EncodeSynthetiseCallback() { // from class: X.0Tgo
                        @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService.EncodeSynthetiseCallback
                        public final void onCallback(String str2, String str3) {
                        }
                    });
                    EditContextModel editContextModel = videoPublishEditModelLIZ.getEditContextModel();
                    if (editContextModel != null) {
                        activityVideoType = editContextModel.getActivityVideoType();
                    } else {
                        activityVideoType = -1;
                    }
                    VideoPublishEditModelExtKt.LJIILL(videoPublishEditModelLIZ, AwemePermissionModifierTag.OPEN_PUBLISH_BRIDGE);
                    AVMusic aVMusic = dynamicRecordContext.s;
                    if (aVMusic != null) {
                        musicId = aVMusic.getMusicId();
                    } else {
                        musicId = null;
                    }
                    videoPublishEditModelLIZ.musicId = musicId;
                    videoPublishEditModelLIZ.music = dynamicRecordContext.s;
                    videoPublishEditModelLIZ.isFromShareLink = false;
                    PublishModel publishModel = videoPublishEditModelLIZ.getPublishModel();
                    Intrinsics.checkNotNullExpressionValue(publishModel, "getPublishModel(...)");
                    ?? c755540Tdd = new C755540Tdd(publishModel);
                    ActivityInfoApi.ActivityInfo activityInfo = dynamicRecordContext.k;
                    if (activityInfo != null) {
                        activityConfig = activityInfo.getActivityConfig();
                    } else {
                        activityConfig = null;
                    }
                    ArrayList arrayList = new ArrayList();
                    ArrayList<String> arrayList2 = dynamicRecordContext.r;
                    if (arrayList2 != null) {
                        Iterator<String> it = arrayList2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(it.next());
                        }
                    } else if (activityConfig != null) {
                        String strOptString = new JSONObject(activityConfig).optString("hashTags");
                        Intrinsics.checkNotNull(strOptString);
                        if (!StringsKt__StringsKt.isBlank(strOptString)) {
                            arrayList.addAll(StringsKt__StringsKt.split$default((CharSequence) strOptString, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
                        }
                    }
                    c755540Tdd.LIZJ(null, arrayList);
                    ActivityInfoApi.ActivityInfo activityInfo2 = dynamicRecordContext.k;
                    if (activityInfo2 != null && (activityConfig3 = activityInfo2.getActivityConfig()) != null) {
                        String strOptString2 = new JSONObject(activityConfig3).optString("MentionUsers");
                        Intrinsics.checkNotNull(strOptString2);
                        if (strOptString2.length() > 0) {
                            EmptyList = new ArrayList();
                            JSONObject jSONObject = new JSONObject(strOptString2);
                            Iterator<String> itKeys = jSONObject.keys();
                            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                TaskMentionedUser taskMentionedUser = new TaskMentionedUser();
                                taskMentionedUser.setNickname(next);
                                JSONObject jSONObject2 = new JSONObject(JSONObjectProtectorUtils.getString(jSONObject, next));
                                taskMentionedUser.setUserId(JSONObjectProtectorUtils.getString(jSONObject2, "uid"));
                                taskMentionedUser.setSecUid(JSONObjectProtectorUtils.getString(jSONObject2, "sec_uid"));
                                EmptyList.add(taskMentionedUser);
                            }
                        } else {
                            EmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                    } else {
                        EmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    c755540Tdd.LJFF(EmptyList);
                    videoPublishEditModelLIZ.setPublishModel(c755540Tdd.LIZ());
                    ActivityInfoApi.ActivityInfo activityInfo3 = dynamicRecordContext.k;
                    if (activityInfo3 != null && (activityConfig2 = activityInfo3.getActivityConfig()) != null) {
                        JSONObject jSONObject3 = new JSONObject(activityConfig2);
                        if (jSONObject3.optBoolean("anchor_info.enable")) {
                            Anchor anchor2 = new Anchor(null, -1, null, null, null, 0, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), null, new LinkedHashMap(), null);
                            boolean z4 = JSONObjectProtectorUtils.getBoolean(jSONObject3, "anchor_info.need_cover_open_url");
                            anchor2.setType(JSONObjectProtectorUtils.getInt(jSONObject3, "anchor_info.type"));
                            anchor2.setSource(0);
                            anchor2.setId(JSONObjectProtectorUtils.getString(jSONObject3, "anchor_info.anchor_id"));
                            anchor2.setTitle(JSONObjectProtectorUtils.getString(jSONObject3, "anchor_info.anchor_title"));
                            UrlModel urlModel = new UrlModel();
                            urlModel.setUri(JSONObjectProtectorUtils.getString(jSONObject3, "anchor_info.icon_uri"));
                            urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(JSONObjectProtectorUtils.getString(jSONObject3, "anchor_info.anchor_icon")));
                            anchor2.setIcon(urlModel);
                            anchor2.setOpenUrl(JSONObjectProtectorUtils.getString(jSONObject3, "anchor_info.open_url"));
                            String openUrl = anchor2.getOpenUrl();
                            if ((openUrl == null || openUrl.length() == 0) && z4 && (str = dynamicRecordContext.l) != null && (uri = Uri.parse(str)) != null) {
                                Uri.Builder builderPath = new Uri.Builder().scheme(uri.getScheme()).authority(uri.getAuthority()).path(uri.getPath());
                                Set<String> queryParameterNames = uri.getQueryParameterNames();
                                Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                                for (String str2 : queryParameterNames) {
                                    if (!Intrinsics.areEqual(str2, "enter_from") && !Intrinsics.areEqual(str2, "shoot_way")) {
                                        builderPath.appendQueryParameter(str2, uri.getQueryParameter(str2));
                                    }
                                }
                                builderPath.appendQueryParameter("enter_from", "video_tag");
                                builderPath.appendQueryParameter("shoot_way", "video_tag");
                                builderPath.build();
                                anchor2.setOpenUrl(builderPath.build().toString());
                            }
                            anchor2.setWebUrl(JSONObjectProtectorUtils.getString(jSONObject3, "anchor_info.web_url"));
                            anchor2.setMpUrl(JSONObjectProtectorUtils.getString(jSONObject3, "anchor_info.mp_url"));
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("type", anchor2.getType());
                            jSONObject4.put("anchor_tag", JSONObjectProtectorUtils.getString(jSONObject3, "anchor_info.anchor_tag"));
                            jSONObject4.put("anchor_title", anchor2.getTitle());
                            jSONObject4.put("anchor_id", anchor2.getId());
                            jSONObject4.put("open_url", anchor2.getOpenUrl());
                            jSONObject4.put("mp_url", anchor2.getMpUrl());
                            jSONObject4.put("web_url", anchor2.getWebUrl());
                            anchor2.setContent(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4));
                            anchor2.setFrom("outer_add");
                            videoPublishEditModelLIZ.getCommerceModel().setAnchor(anchor2);
                        }
                    }
                    if (dynamicRecordContext.p != null && dynamicRecordContext.q != null) {
                        POIModel pOIModel = new POIModel(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0L, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), null, null);
                        pOIModel.setSelectPoiId(dynamicRecordContext.p);
                        pOIModel.setSelectPoiName(dynamicRecordContext.q);
                        videoPublishEditModelLIZ.setPOIModel(pOIModel);
                    }
                    videoPublishEditModelLIZ.setDynamicRecorder(true);
                    String stringExtra3 = intent.getStringExtra("shoot_way");
                    if (TextUtils.isEmpty(videoPublishEditModelLIZ.getEditReportModel().getShootWay()) && stringExtra3 != null) {
                        videoPublishEditModelLIZ.getEditReportModel().setShootWay(stringExtra3);
                    }
                    AVNationalTask aVNationalTask2 = C701690RXo.LJ().LIZLLL;
                    if (aVNationalTask2 != null) {
                        if (TextUtils.equals("task_platform", videoPublishEditModelLIZ.getEditReportModel().getShootWay())) {
                            videoPublishEditModelLIZ.nationalTaskId = aVNationalTask2.getId();
                            PublishModel publishModel2 = videoPublishEditModelLIZ.getPublishModel();
                            Intrinsics.checkNotNullExpressionValue(publishModel2, "getPublishModel(...)");
                            C755540Tdd c755540Tdd2 = new C755540Tdd(publishModel2);
                            c755540Tdd2.LJ(videoPublishEditModelLIZ.microAppModel);
                            c755540Tdd2.LIZJ(null, aVNationalTask2.getChallengeNames());
                            c755540Tdd2.LJFF(aVNationalTask2.getMentionedUsers());
                            C702560RaN.LJJIIJ(intent, c755540Tdd2.LIZ());
                        }
                        videoPublishEditModelLIZ.setCommerceModel(AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getCommerceService().updateMissionInfo(videoPublishEditModelLIZ.getCommerceModel(), aVNationalTask2.getMissionId(), aVNationalTask2.getMissionName(), aVNationalTask2.getMissionType(), aVNationalTask2.getStarAtlasExtra()));
                    }
                    if (!TextUtils.isEmpty(intent.getStringExtra("task_id"))) {
                        videoPublishEditModelLIZ.setCommerceModel(C2317371Fga.LJIIJJI.updateNationalTaskIdFromChallenge(videoPublishEditModelLIZ.getCommerceModel(), intent.getStringExtra("task_id")));
                    } else {
                        C701690RXo.LJ().LJFF = null;
                    }
                    String stringExtra4 = intent.getStringExtra("dynamic_record_schema");
                    if (stringExtra4 != null && videoPublishEditModelLIZ.getCommerceModel().getAnchor() == null) {
                        videoPublishEditModelLIZ.getCommerceModel().setAnchor(new Anchor(null, -1, null, null, null, 0, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), null, new LinkedHashMap(), null));
                        Anchor anchor3 = videoPublishEditModelLIZ.getCommerceModel().getAnchor();
                        if (anchor3 != null) {
                            JSONObject jSONObject5 = new JSONObject();
                            jSONObject5.put("dynamic_record_schema", stringExtra4);
                            anchor3.setContent(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject5));
                        }
                    }
                    dynamicRecordContext.f = videoPublishEditModelLIZ;
                    videoPublishEditModelLIZ.publishExternalModel = new PublishExternalModel(null, null, null, null, null, null, null, 0, null, 0, false, null, null, null, 0, 0, null, null, null, false, false, null);
                    videoPublishEditModelLIZ.extractFramesModel = ((C705360Ret) c0r1h.Ep()).LJIIZILJ;
                    videoPublishEditModelLIZ.mStickerID = VideoPublishEditModelExt.LJIILLIIL(dynamicRecordContext.a);
                    videoPublishEditModelLIZ.getEditReportModel().setDynamicActivityId(dynamicRecordContext.d);
                    videoPublishEditModelLIZ.setDynamicRecorderLastItemId(dynamicRecordContext.f13797t);
                    videoPublishEditModelLIZ.setDynamicRecorderPoiId(dynamicRecordContext.p);
                    videoPublishEditModelLIZ.voiceVolume = 1.0f;
                    videoPublishEditModelLIZ.getEditContextModel().setOrigin(1);
                    String stringExtra5 = intent.getStringExtra("creation_id");
                    if (stringExtra5 != null) {
                        videoPublishEditModelLIZ.getEditContextModel().setCreationId(stringExtra5);
                    }
                    if (videoPublishEditModelLIZ.getEditContextModel().getActivityVideoType() == -1 && activityVideoType > 0) {
                        videoPublishEditModelLIZ.getEditContextModel().setActivityVideoType(activityVideoType);
                    }
                    if (intent.hasExtra("activity_extra_json") && !TextUtils.isEmpty(intent.getStringExtra("activity_extra_json"))) {
                        videoPublishEditModelLIZ.getEditReportModel().setActivityExtraJson(intent.getStringExtra("activity_extra_json"));
                    }
                    videoPublishEditModelLIZ.setVideoEditorType(0);
                    NLEEditor nLEEditorLIZLLL = C2268221DjV.LIZ().LJJIL().LIZLLL(videoPublishEditModelLIZ);
                    nLEEditorLIZLLL.LJFF();
                    videoPublishEditModelLIZ.setNleData(nLEEditorLIZLLL.LJIIZILJ());
                }
                if (params.hasKey("needAudioAudit") && params.getBoolean("needAudioAudit")) {
                    File fileLIZ = C2268221DjV.LIZ().LJJIJL().LIZ(videoPublishEditModelLIZ.getEditContextModel().getCreationId(), DraftResourceType.DYNAMIC_RECORD);
                    ArrayList arrayList3 = new ArrayList();
                    String[] list = fileLIZ.list();
                    if (list != null) {
                        for (String str3 : list) {
                            Intrinsics.checkNotNull(str3);
                            arrayList3.add(str3);
                        }
                    }
                    List<File> list2 = C706130Rg8.LIZ;
                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    Iterator it2 = ((ArrayList) list2).iterator();
                    while (it2.hasNext()) {
                        File file = (File) it2.next();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(fileLIZ.getAbsolutePath());
                        sb3.append(File.separator);
                        sb3.append(file.getName());
                        arrayList4.add(StringBuilderCache.release(sb3));
                    }
                    Iterator it3 = CollectionsKt___CollectionsKt.minus((Iterable) arrayList3, (Iterable) arrayList4).iterator();
                    while (it3.hasNext()) {
                        FileUtils.LJIJI((String) it3.next());
                    }
                    Iterator it4 = ((ArrayList) C706130Rg8.LIZ).iterator();
                    while (it4.hasNext()) {
                        File file2 = (File) it4.next();
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(fileLIZ.getAbsolutePath());
                        sb4.append(File.separator);
                        sb4.append(file2.getName());
                        String strRelease = StringBuilderCache.release(sb4);
                        if (!FileUtils.LIZJ(strRelease)) {
                            DraftFileUtils.LIZJ(file2.getAbsolutePath(), strRelease);
                        }
                    }
                }
                C701690RXo.LJ().LJI(dynamicRecordContext.s, false);
                C0RZF c0rzfLIZ = C756900Tfp.LIZ();
                Intent intent2 = activity.getIntent();
                Intrinsics.checkNotNull(videoPublishEditModelLIZ, "null cannot be cast to non-null type java.io.Serializable");
                intent2.putExtra("args", (Serializable) videoPublishEditModelLIZ);
                intent2.putExtra("extract_model", ((C705360Ret) c0r1h.Ep()).LJIIZILJ);
                intent2.putExtra("edit_publish_session_end_together", true);
                intent2.putExtra("enter_record_from_other_platform", true);
                c0rzfLIZ.LJII(activity, intent2, null);
                XCoreBridgeMethod.onSuccess$default(this, callback, new LinkedHashMap(), null, 4, null);
            }
        };
    }
}

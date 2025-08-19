package com.ss.android.ugc.aweme.bullet.bridge.framework;

import X.AbstractC1506330pC0;
import X.C1440650nU4;
import X.C701360RWh;
import X.C811950VmQ;
import X.InterfaceC537170KvI;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.bullet.bridge.framework.RecordParamMethod;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.NationalTask;
import com.ss.android.ugc.aweme.discover.model.TaskMentionedUser;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.nationaltask.api.NationalTaskApi;
import com.ss.android.ugc.aweme.permission.Permissions;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.external.ui.PoiConfig;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVNationalTask;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.permission.PermissionUtils;
import com.ss.ugc.aweme.poi.POIModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class RecordParamMethod extends AbstractC1506330pC0 {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "openRecord";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordParamMethod(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.e = "";
    }

    public final Activity LIZIZ(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        return LIZIZ(((ContextWrapper) context).getBaseContext());
    }

    public final void LJI(JSONObject jSONObject) {
        Activity activityLIZIZ;
        try {
            Context context = getContext();
            if (((!(context instanceof Activity) || (activityLIZIZ = (Activity) context) == null) && (activityLIZIZ = LIZIZ(context)) == null) || !((AbsActivity) activityLIZIZ).isActive()) {
                return;
            }
            String strOptString = jSONObject.optString("type");
            if (StringUtils.isEmpty(strOptString)) {
                return;
            }
            Intrinsics.checkNotNull(strOptString);
            if (StringsKt__StringsKt.indexOf$default((CharSequence) strOptString, ':', 0, false, 6, (Object) null) >= 0) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C811950VmQ.LIZ().getSSLocalScheme());
            sb.append("://");
            sb.append(strOptString);
            C1440650nU4 c1440650nU4 = new C1440650nU4(StringBuilderCache.release(sb));
            LIZJ(jSONObject.optJSONObject("args"), c1440650nU4);
            C811950VmQ.LIZ().startAdsAppActivity(activityLIZIZ, c1440650nU4.LJ());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.fra1.rec13", "op", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final C701360RWh LJII(AVNationalTask aVNationalTask) {
        String str;
        AVMusic aVMusic;
        String str2 = null;
        if (aVNationalTask == null) {
            return null;
        }
        String id = aVNationalTask.getId();
        if (CollectionUtils.isEmpty(aVNationalTask.getStickerIds())) {
            str = null;
        } else {
            List<String> stickerIds = aVNationalTask.getStickerIds();
            Intrinsics.checkNotNull(stickerIds);
            str = stickerIds.get(0);
        }
        if (CollectionUtils.isEmpty(aVNationalTask.getConnectMusic())) {
            aVMusic = null;
        } else {
            List<AVMusic> connectMusic = aVNationalTask.getConnectMusic();
            Intrinsics.checkNotNull(connectMusic);
            aVMusic = connectMusic.get(0);
        }
        if (!CollectionUtils.isEmpty(aVNationalTask.getMvIds())) {
            List<String> mvIds = aVNationalTask.getMvIds();
            Intrinsics.checkNotNull(mvIds);
            str2 = mvIds.get(0);
        }
        return new C701360RWh(id, str, null, aVMusic, str2, aVNationalTask.getStickerText(), aVNationalTask.getChallengeNames(), aVNationalTask.getMentionedUsers(), aVNationalTask.getOptionalMaterials());
    }

    public final void LIZLLL(JSONObject jSONObject) {
        boolean z;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        final Activity activityLIZIZ = LIZIZ(getContext());
        if (activityLIZIZ == null) {
            return;
        }
        String strOptString = jSONObject.optString("shoot_way");
        this.b = jSONObject.optString("enter_from");
        this.c = jSONObject.optString("poi_id");
        this.d = jSONObject.optString("challenge_id");
        ALambdaS501S0200000_28 aLambdaS501S0200000_28 = new ALambdaS501S0200000_28(jSONObject, this, 10);
        final RecordConfig.Builder builder = new RecordConfig.Builder();
        builder.creationId(string);
        builder.enterFrom(this.b);
        builder.shootWay(strOptString);
        String str = this.d;
        if (str != null && str.length() != 0) {
            Intrinsics.checkNotNull(str);
            builder.challengeId(this.d);
            builder.tagId(str);
        }
        String str2 = this.c;
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            Intrinsics.checkNotNull(str2);
            POIModel pOIModel = new POIModel(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0L, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), null, null);
            aLambdaS501S0200000_28.invoke(pOIModel);
            builder.poiSticker(new PoiConfig(pOIModel, null, this.d));
            builder.tagId(this.d);
        }
        IExternalService.Companion companion = IExternalService.Companion;
        IExternalService.Companion.getOrDefault$default(companion, null, 1, null).asyncService(activityLIZIZ, "OpenRecordMethod", new SimpleServiceLoadCallback() { // from class: X.0GdQ
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                service.uiService().recordService().startRecord(activityLIZIZ, builder.build());
            }
        });
        Intrinsics.checkNotNull(strOptString);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("shoot_way", strOptString);
        eventMapBuilderNewBuilder.appendParam("creation_id", string);
        String str3 = this.b;
        if (str3 != null && str3.length() != 0) {
            Intrinsics.checkNotNull(str3);
            eventMapBuilderNewBuilder.appendParam("enter_from", str3);
        }
        String str4 = this.d;
        if (str4 != null && str4.length() != 0) {
            Intrinsics.checkNotNull(str4);
            eventMapBuilderNewBuilder.appendParam("tag_id", str4);
        }
        String str5 = this.c;
        if (str5 != null && str5.length() != 0) {
            Intrinsics.checkNotNull(str5);
            eventMapBuilderNewBuilder.appendParam("poi_id", str5);
        }
        eventMapBuilderNewBuilder.appendParam(AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams());
        IExternalService.Companion.getOrDefault$default(companion, null, 1, null).monitorService().provideMobService().onEventV3("shoot", eventMapBuilderNewBuilder.builder());
    }

    public final void LIZJ(JSONObject jSONObject, C1440650nU4 c1440650nU4) throws JSONException {
        if (jSONObject != null && jSONObject.length() > 0) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                if (obj instanceof Integer) {
                    c1440650nU4.LIZIZ(next, ((Number) obj).intValue());
                } else if (obj instanceof Long) {
                    c1440650nU4.LIZJ(next, ((Number) obj).longValue());
                } else if (obj instanceof Double) {
                    c1440650nU4.LIZ(next, ((Number) obj).doubleValue());
                } else if (obj instanceof String) {
                    c1440650nU4.LIZLLL(next, (String) obj);
                } else if (obj instanceof Boolean) {
                    c1440650nU4.LIZLLL(next, String.valueOf(((Boolean) obj).booleanValue()));
                } else if (obj instanceof JSONObject) {
                    LIZJ((JSONObject) obj, c1440650nU4);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0l2u] */
    @Override // X.AbstractC1506330pC0
    public final void handle(final JSONObject params, InterfaceC537170KvI iReturn) {
        boolean z;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        if (PermissionUtils.checkCameraPermission((Context) getContextProviderFactory().provideInstance(Context.class)) != 0) {
            z = true;
        } else {
            z = false;
        }
        final ?? r4 = new Permissions.Callback() { // from class: X.0l2u
            @Override // com.ss.android.ugc.aweme.permission.Permissions.Callback
            public final void onRequestPermissionResult(String[] strArr, int[] iArr) {
                String str;
                String str2;
                JSONObject jSONObject;
                if (iArr != null && iArr.length != 0 && iArr[0] == 0) {
                    String string = JSONObjectProtectorUtils.getString(params, "type");
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    if (TextUtils.equals("poi_shoot", string)) {
                        RecordParamMethod recordParamMethod = this;
                        JSONObject jSONObject2 = params;
                        recordParamMethod.getClass();
                        try {
                            Activity activityLIZIZ = recordParamMethod.LIZIZ(recordParamMethod.getContext());
                            if (activityLIZIZ != null && (jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "args")) != null) {
                                String strOptString = jSONObject.optString("rate_id");
                                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                                recordParamMethod.e = strOptString;
                                AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
                                asyncServiceAsyncSpi.withDialog(activityLIZIZ);
                                asyncServiceAsyncSpi.execute(new ALambdaS501S0200000_28(recordParamMethod, jSONObject, 11));
                                return;
                            }
                            return;
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.fra1.rec13", "poiopsho4", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            return;
                        }
                    }
                    JSONObject jSONObject3 = new JSONObject();
                    params.put("type", "openRecord");
                    if (params.has("args")) {
                        jSONObject3 = JSONObjectProtectorUtils.getJSONObject(params, "args");
                        Intrinsics.checkNotNullExpressionValue(jSONObject3, "getJSONObject(...)");
                        jSONObject3.put("recordOrigin", "jsBridge");
                        if (Intrinsics.areEqual("challenge", string)) {
                            jSONObject3.put("id", jSONObject3.get("challenge_id"));
                            jSONObject3.put("recordParam", "challenge");
                        } else if (Intrinsics.areEqual("music", string)) {
                            jSONObject3.put("id", jSONObject3.get("music_id"));
                            jSONObject3.put("recordParam", "music");
                        } else if (Intrinsics.areEqual("effect", string)) {
                            if (jSONObject3.has("effect_id")) {
                                jSONObject3.put("id", jSONObject3.get("effect_id"));
                            }
                            jSONObject3.put("recordParam", "sticker");
                            if (jSONObject3.has("effect_meta_info")) {
                                jSONObject3.put("effect_meta_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSONObjectProtectorUtils.getJSONObject(jSONObject3, "effect_meta_info")));
                            }
                            if (jSONObject3.has("effect_image")) {
                                jSONObject3.put("effect_image", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSONObjectProtectorUtils.getJSONObject(jSONObject3, "effect_image")));
                            }
                        } else if (Intrinsics.areEqual("donation", string)) {
                            jSONObject3.put("id", jSONObject3.get("charity_id"));
                            jSONObject3.put("recordParam", "donation");
                        } else if (Intrinsics.areEqual("star_atlas", string)) {
                            Object obj = jSONObject3.get("star_atlas_id");
                            jSONObject3.put("id", obj);
                            jSONObject3.put("recordParam", "star_atlas");
                            jSONObject3.put("star_atlas_object", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSONObjectProtectorUtils.getJSONObject(params, "args")));
                            this.getClass();
                            if (obj == null) {
                                ALog.d("StarAtlasPublish", "open_record_jsb_no_star_id");
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("event", "open_record_jsb_no_star_id");
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("star_atlas_publish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bullet.bridge.framework.RecordParamMethod", "com.ss.android.ugc.aweme.bullet.bridge.framework.RecordParamMethod", "mobStarAtlas", "(Ljava/lang/Object;)V", "0");
                            } else {
                                ALog.d("StarAtlasPublish", "open_record_jsb_has_star_id");
                                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder2.appendParam("event", "open_record_jsb_has_star_id");
                                eventMapBuilderNewBuilder2.appendParam("star_atlas_id", obj.toString());
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("star_atlas_publish", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.bullet.bridge.framework.RecordParamMethod", "com.ss.android.ugc.aweme.bullet.bridge.framework.RecordParamMethod", "mobStarAtlas", "(Ljava/lang/Object;)V", "0");
                            }
                        } else if (Intrinsics.areEqual("tcm", string)) {
                            jSONObject3.put("recordParam", "tcm");
                            jSONObject3.put("star_atlas_object", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSONObjectProtectorUtils.getJSONObject(params, "args")));
                        } else if (TextUtils.equals("task", string)) {
                            jSONObject3.put("id", jSONObject3.get("task_id"));
                            jSONObject3.put("shoot_way", jSONObject3.get("shoot_way"));
                            jSONObject3.put("enter_from", jSONObject3.get("enter_from"));
                            jSONObject3.put("recordParam", "task_platform");
                            if (jSONObject3.optBoolean("has_shopping_cart_authority", true)) {
                                str = ProfileManager.VERSION;
                            } else {
                                str = "0";
                            }
                            jSONObject3.put("has_shopping_cart_authority", str);
                            if (jSONObject3.optBoolean("is_limited", false)) {
                                str2 = ProfileManager.VERSION;
                            } else {
                                str2 = "0";
                            }
                            jSONObject3.put("is_limited", str2);
                            this.a = JSONObjectProtectorUtils.getString(jSONObject3, "task_id");
                            this.b = JSONObjectProtectorUtils.getString(jSONObject3, "enter_from");
                        }
                        jSONObject3.put("group", ProfileManager.VERSION);
                    }
                    if (TextUtils.equals("task", string)) {
                        ListenableFuture<NationalTask> nationalTask = NationalTaskApi.LIZ().getNationalTask(JSONObjectProtectorUtils.getString(jSONObject3, "task_id"));
                        final RecordParamMethod recordParamMethod2 = this;
                        final JSONObject jSONObject4 = params;
                        Futures.addCallback(nationalTask, new FutureCallback<NationalTask>() { // from class: X.0l2v
                            @Override // com.google.common.util.concurrent.FutureCallback
                            public final void onFailure(Throwable t2) {
                                Intrinsics.checkNotNullParameter(t2, "t");
                            }

                            @Override // com.google.common.util.concurrent.FutureCallback
                            public final void onSuccess(NationalTask nationalTask2) {
                                NationalTask nationalTask3 = nationalTask2;
                                if (nationalTask3 != null) {
                                    IExternalService.Companion.asyncSpi(null).execute(new ALambdaS501S0200000_28(nationalTask3, recordParamMethod2, 9));
                                    recordParamMethod2.LJI(jSONObject4);
                                }
                            }
                        }, MainThreadExecutor.INSTANCE);
                        return;
                    }
                    RecordParamMethod recordParamMethod3 = this;
                    JSONObject jSONObject5 = params;
                    recordParamMethod3.getClass();
                    if (jSONObject5.has("args")) {
                        JSONObject jSONObject6 = JSONObjectProtectorUtils.getJSONObject(jSONObject5, "args");
                        if (jSONObject6.has("mentioned_users") || jSONObject6.has("topic_names")) {
                            try {
                                NationalTask nationalTask2 = new NationalTask();
                                nationalTask2.setMentionedUsers((List) GsonUtil.fromJson(JSONObjectProtectorUtils.getString(jSONObject6, "mentioned_users"), new TypeToken<ArrayList<TaskMentionedUser>>() { // from class: X.0kaP
                                }.getType()));
                                nationalTask2.setChallengeNames((List) GsonUtil.fromJson(JSONObjectProtectorUtils.getString(jSONObject6, "topic_names"), new TypeToken<ArrayList<String>>() { // from class: X.089z
                                }.getType()));
                                IExternalService.Companion companion = IExternalService.Companion;
                                IExternalService.Companion.getOrDefault$default(companion, null, 1, null).publishService().addNationalTask(C1346810l2i.LIZIZ(nationalTask2));
                                IExternalService.Companion.getOrDefault$default(companion, null, 1, null).publishService().addAVNationalTaskTips(recordParamMethod3.LJII(C1346810l2i.LIZIZ(nationalTask2)));
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bul.br.fra1.rec13", "buildStarAtlasNationalTask", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    }
                    this.LJI(params);
                }
            }
        };
        if (z) {
            Activity activityLIZIZ = LIZIZ((Context) getContextProviderFactory().provideInstance(Context.class));
            if (activityLIZIZ != null) {
                EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activityLIZIZ, TokenCert.Companion.with("bpea-jsb_camera_request_permission"));
                ezPermissionRequestBuilderWith.permissions("android.permission.CAMERA");
                ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0L13
                    @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                    public final void onResult(boolean z2, List<String> grantedList, List<String> list) {
                        Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                        Intrinsics.checkNotNullParameter(list, "<unused var>");
                        if (z2) {
                            r4.onRequestPermissionResult((String[]) grantedList.toArray(new String[0]), new int[]{0});
                        }
                    }
                });
                return;
            }
            return;
        }
        r4.onRequestPermissionResult(new String[]{"android.permission.CAMERA"}, new int[]{0});
    }
}

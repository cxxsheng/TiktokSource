package com.ss.android.ugc.aweme.shortvideo.router;

import X.C01ZR;
import X.C0RZI;
import X.C0VSS;
import X.C1289670jYY;
import X.C1346190l1i;
import X.C1G59;
import X.C2268221DjV;
import X.C418520GMl;
import X.C432050Gq8;
import X.C530450KkS;
import X.C542960LBb;
import X.C752490TWy;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializer;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.album.AvAlbumConfig;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commercialize.model.PublishExtensionModel;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.feed.service.FeedComponentServiceImpl;
import com.ss.android.ugc.aweme.feed.service.IFeedComponentService;
import com.ss.android.ugc.aweme.feed.service.IMovieRecordService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import com.ss.android.ugc.aweme.metrics.ShootEvent;
import com.ss.android.ugc.aweme.publish.JumpType;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.EnableComposerMigrationAllSchema;
import com.ss.android.ugc.aweme.services.composer.IComposerSafeCheckService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.IOldSchemaCheckService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.MainShootBizData;
import com.ss.android.ugc.aweme.services.external.legacy.IAVRouterIntentParser;
import com.ss.android.ugc.aweme.services.external.ui.AICreationConfig;
import com.ss.android.ugc.aweme.services.external.ui.InspireConfig;
import com.ss.android.ugc.aweme.services.external.ui.PoiConfig;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.external.ui.ReshootConfig;
import com.ss.android.ugc.aweme.services.external.ui.ShootScanConfig;
import com.ss.android.ugc.aweme.services.external.ui.StickerVideoConfig;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.AVNationalTask;
import com.ss.android.ugc.aweme.shortvideo.model.CreationParamsConfig;
import com.ss.android.ugc.aweme.shortvideo.model.DuetRecordShortcutConfig;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.router.AVRouterIntentParse;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.social.util.ComposerMobUtilKt;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.tools.evaluation.VQEvaluationUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.Mission;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.base.TextExtra;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.creative.FlashMobExtraData;
import com.ss.ugc.aweme.creative.SearchParams;
import com.ss.ugc.aweme.poi.POIModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS153S1100000_28;
import kotlin.jvm.internal.ALambdaS2S4000000_12;
import kotlin.jvm.internal.ALambdaS302S0300000_28;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS67S1000000_16;
import kotlin.jvm.internal.ALambdaS87S0210000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS95S1300000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class AVRouterIntentParse implements IAVRouterIntentParser {
    public static final AVRouterIntentParse LIZ = new AVRouterIntentParse();
    public static IAVRouterIntentParser.Callback LIZIZ;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public final void LJIILIIL(Context context, Uri uri, RecordConfig.Builder builder) throws NumberFormatException, UnsupportedEncodingException {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        int iIntValue;
        String queryParameter5;
        String queryParameter6;
        String queryParameter7;
        String queryParameter8;
        String queryParameter9;
        String queryParameter10;
        String strDecode;
        GsonBuilder gsonBuilder;
        Integer intOrNull;
        String queryParameter11;
        String queryParameter12;
        String queryParameter13;
        String queryParameter14;
        String queryParameter15;
        int iIntValue2;
        String queryParameter16;
        String queryParameter17;
        String queryParameter18;
        Integer intOrNull2;
        String queryParameter19;
        String queryParameter20;
        String queryParameter21;
        String queryParameter22;
        String queryParameter23;
        String queryParameter24;
        String queryParameter25;
        String queryParameter26;
        String queryParameter27;
        String queryParameter28;
        String queryParameter29;
        String queryParameter30;
        String queryParameter31;
        Integer intOrNull3;
        String queryParameter32;
        String queryParameter33;
        String queryParameter34 = uri.getQueryParameter("from");
        if (queryParameter34 == null || queryParameter34.length() == 0) {
            queryParameter34 = "schema";
        }
        if (!TextUtils.isEmpty(uri.getQueryParameter("enter_from"))) {
            queryParameter34 = uri.getQueryParameter("enter_from");
        }
        if (!TextUtils.isEmpty(uri.getQueryParameter("shoot_way"))) {
            queryParameter34 = uri.getQueryParameter("shoot_way");
        }
        String queryParameter35 = uri.getQueryParameter("type");
        if (Intrinsics.areEqual(queryParameter35, "duet_video") && !C432050Gq8.LIZIZ(uri)) {
            queryParameter34 = "duet";
        } else if (Intrinsics.areEqual(queryParameter35, "xigua_video")) {
            queryParameter34 = "longvideo_micro_app";
        }
        builder.shootWay(queryParameter34);
        String queryParameter36 = uri.getQueryParameter("uid");
        String queryParameter37 = uri.getQueryParameter("nickname");
        if (queryParameter36 != null && queryParameter36.length() != 0 && queryParameter37 != null && queryParameter37.length() != 0) {
            builder.mentionUser(queryParameter36, queryParameter37);
        }
        if (C0RZI.LIZ()) {
            builder.recreateRecordPage(true);
        }
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        CreationParamsConfig creationParamsConfig = new CreationParamsConfig();
        if (queryParameterNames != null && !queryParameterNames.isEmpty()) {
            for (String str : queryParameterNames) {
                if (str != null) {
                    switch (str.hashCode()) {
                        case -2116416774:
                            if (str.equals("track_params")) {
                                builder.trackingParams(uri.getQueryParameter("track_params"));
                                break;
                            } else {
                                break;
                            }
                        case -1775049856:
                            if (str.equals("original_gid_distance")) {
                                String queryParameter38 = uri.getQueryParameter("original_gid_distance");
                                builder.originalGidDistance(queryParameter38 != null ? StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter38) : null);
                                break;
                            } else {
                                break;
                            }
                        case -1684513784:
                            if (!str.equals("translation_type") || (queryParameter = uri.getQueryParameter("translation_type")) == null) {
                                break;
                            } else {
                                try {
                                    builder.translationType(Integer.parseInt(queryParameter));
                                    break;
                                } catch (NumberFormatException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ro.avr", "res5comp", "java/lang/NumberFormatException", ProfileManager.VERSION);
                                    break;
                                }
                            }
                            break;
                        case -1538418218:
                            if (str.equals("not_add_hash_sticker")) {
                                creationParamsConfig.setForceNotDisplayHashSticker(StringsKt__StringsJVMKt.equals("true", uri.getQueryParameter(str), true) || Intrinsics.areEqual(ProfileManager.VERSION, uri.getQueryParameter(str)));
                                break;
                            } else {
                                break;
                            }
                        case -1512022125:
                            if (str.equals("aweme_id")) {
                                builder.awemeId(uri.getQueryParameter("aweme_id"));
                                break;
                            } else {
                                break;
                            }
                        case -1448674386:
                            if (!str.equals("activity_video_type") || (queryParameter2 = uri.getQueryParameter("activity_video_type")) == null) {
                                break;
                            } else {
                                try {
                                    builder.activityVideoType(Integer.parseInt(queryParameter2));
                                    break;
                                } catch (NumberFormatException e2) {
                                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.ro.avr", "res5comp", "java/lang/NumberFormatException", ProfileManager.VERSION);
                                    break;
                                }
                            }
                            break;
                        case -1413299531:
                            if (str.equals("anchor")) {
                                Anchor anchor = new Anchor(null, -1, null, null, null, 0, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), null, new LinkedHashMap(), null);
                                PublishExtensionModel publishExtensionModelFromString = PublishExtensionModel.fromString(URLDecoder.decode(uri.getQueryParameter(str)));
                                anchor.setId(publishExtensionModelFromString.anchorId);
                                anchor.setContent(publishExtensionModelFromString.anchorContent);
                                anchor.setType(publishExtensionModelFromString.anchorBusinessType);
                                anchor.setIcon(publishExtensionModelFromString.anchorIcon);
                                anchor.setTag(publishExtensionModelFromString.anchorTag);
                                anchor.setTitle(publishExtensionModelFromString.anchorTitle);
                                anchor.setMpUrl(publishExtensionModelFromString.mpUrl);
                                anchor.setOpenUrl(publishExtensionModelFromString.openUrl);
                                anchor.setSource(publishExtensionModelFromString.source);
                                anchor.setWebUrl(publishExtensionModelFromString.webUrl);
                                anchor.setFrom("outer_add");
                                builder.nonCommerceAnchor(anchor);
                                break;
                            } else {
                                break;
                            }
                        case -1367751899:
                            if (!str.equals("camera") || (queryParameter3 = uri.getQueryParameter("camera")) == null) {
                                break;
                            } else {
                                try {
                                    builder.cameraComposer((CameraComposer) new Gson().fromJson(URLDecoder.decode(queryParameter3, "UTF-8"), CameraComposer.class));
                                    break;
                                } catch (Exception e3) {
                                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sho.ro.avr", "res5comp", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("camera: ");
                                    sb.append(URLDecoder.decode(queryParameter3, "UTF-8"));
                                    sb.append(", ");
                                    sb.append(Log.getStackTraceString(e3));
                                    StringBuilderCache.release(sb);
                                    break;
                                }
                            }
                            break;
                        case -1166205093:
                            if (str.equals("lynx_debug_url")) {
                                builder.lynxDebugUrl(uri.getQueryParameter("lynx_debug_url"));
                                break;
                            } else {
                                break;
                            }
                        case -1146105769:
                            if (!str.equals("mv_page_style") || (queryParameter4 = uri.getQueryParameter("mv_page_style")) == null) {
                                break;
                            } else {
                                try {
                                    Integer numValueOf = Integer.valueOf(queryParameter4);
                                    Intrinsics.checkNotNullExpressionValue(numValueOf, "valueOf(...)");
                                    iIntValue = numValueOf.intValue();
                                } catch (Exception e4) {
                                    CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.sho.ro.avr", "res5comp", "java/lang/Exception", ProfileManager.VERSION);
                                    iIntValue = -1;
                                }
                                builder.mvPageStyle(iIntValue);
                                break;
                            }
                        case -1137465135:
                            if (!str.equals("shoot_enter_from") || (queryParameter5 = uri.getQueryParameter("shoot_enter_from")) == null) {
                                break;
                            } else {
                                builder.shootEnterFrom(queryParameter5);
                                break;
                            }
                        case -1030713463:
                            if (str.equals("is_quick_flash")) {
                                LJI(uri, builder);
                                break;
                            } else {
                                break;
                            }
                        case -982768848:
                            if (str.equals("poi_id")) {
                                String queryParameter39 = uri.getQueryParameter("poi_id");
                                String queryParameter40 = uri.getQueryParameter("poi_name");
                                if (!C432050Gq8.LIZJ(queryParameter39) || !C432050Gq8.LIZJ(queryParameter40)) {
                                    break;
                                } else {
                                    POIModel pOIModel = new POIModel(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0L, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), null, null);
                                    pOIModel.setSelectPoiId(queryParameter39);
                                    pOIModel.setSelectPoiName(queryParameter40);
                                    builder.poiSticker(new PoiConfig(pOIModel, null, null));
                                    break;
                                }
                            } else {
                                break;
                            }
                        case -917278645:
                            if (str.equals("activity_id")) {
                                builder.activityId(uri.getQueryParameter("activity_id"));
                                break;
                            } else {
                                break;
                            }
                        case -907155211:
                            if (str.equals("tab_name")) {
                                builder.mvpTabName(uri.getQueryParameter("tab_name"));
                                break;
                            } else {
                                break;
                            }
                        case -867519525:
                            if (str.equals("react_id")) {
                                builder.reactId(uri.getQueryParameter("react_id"));
                                break;
                            } else {
                                break;
                            }
                        case -818786127:
                            if (!str.equals("enter_from") || (queryParameter6 = uri.getQueryParameter("enter_from")) == null) {
                                break;
                            } else {
                                builder.enterFrom(queryParameter6);
                                break;
                            }
                        case -818413692:
                            if (!str.equals("enter_scan") || (queryParameter7 = uri.getQueryParameter("enter_scan")) == null || (!StringsKt__StringsJVMKt.equals("true", queryParameter7, true) && !Intrinsics.areEqual(ProfileManager.VERSION, queryParameter7))) {
                                break;
                            } else {
                                AVPerformance.a.start("shoot_scan_page_boot", "schemaBegin");
                                if (C0RZI.LIZ()) {
                                    builder.recreateRecordPage(true);
                                }
                                builder.cameraFacing(0);
                                String queryParameter41 = uri.getQueryParameter("enter_scan_from");
                                if (queryParameter41 == null) {
                                    queryParameter41 = "";
                                }
                                String queryParameter42 = uri.getQueryParameter("enter_from");
                                if (queryParameter42 == null) {
                                    queryParameter42 = uri.getQueryParameter("enter_scan_from");
                                }
                                builder.shootScanConfig(new ShootScanConfig(true, queryParameter41, queryParameter42, C432050Gq8.LIZ(uri, "enable_object", true), C432050Gq8.LIZ(uri, "enable_ar_image", true), C432050Gq8.LIZ(uri, "enable_publish", true), C432050Gq8.LIZ(uri, "enable_album", true), C432050Gq8.LIZ(uri, "enable_back_main", true), C432050Gq8.LIZ(uri, "disable_scan_auto_jump", false), uri.getQueryParameter("perception_scan_id"), uri.getQueryParameter("scan_buzi_extra"), null, false));
                                builder.contentType("reality");
                                break;
                            }
                        case -685906904:
                            if (!str.equals("enter_method") || (queryParameter8 = uri.getQueryParameter("enter_method")) == null) {
                                break;
                            } else {
                                builder.enterMethod(queryParameter8);
                                break;
                            }
                            break;
                        case -417293943:
                            if (str.equals("original_group_id")) {
                                builder.originalGroupId(uri.getQueryParameter("original_group_id"));
                                break;
                            } else {
                                break;
                            }
                        case -277665835:
                            if (!str.equals("from_special_plus") || (queryParameter9 = uri.getQueryParameter("from_special_plus")) == null || !(!TextUtils.isEmpty(queryParameter9))) {
                                break;
                            } else {
                                builder.fromSpecialPlus(TextUtils.equals(ProfileManager.VERSION, queryParameter9));
                                builder.translationType(3);
                                break;
                            }
                        case -235365105:
                            if (str.equals("publish") && (queryParameter10 = uri.getQueryParameter("publish")) != null) {
                                try {
                                    strDecode = URLDecoder.decode(queryParameter10, "UTF-8");
                                    gsonBuilder = new GsonBuilder();
                                } catch (Exception e5) {
                                    e = e5;
                                }
                                try {
                                    gsonBuilder.registerTypeAdapter(TextExtra.class, new JsonDeserializer<TextExtra>() { // from class: com.ss.android.ugc.aweme.shortvideo.router.AVRouterIntentParse$resolveCommonParams$46$gson$1
                                        /* JADX WARN: Removed duplicated region for block: B:14:0x0034 A[Catch: Exception -> 0x004c, TryCatch #0 {Exception -> 0x004c, blocks: (B:14:0x0034, B:15:0x0036, B:17:0x0046, B:18:0x0048, B:9:0x001d, B:11:0x0023, B:13:0x002b), top: B:23:0x001d }] */
                                        @Override // com.google.gson.JsonDeserializer
                                        /*
                                            Code decompiled incorrectly, please refer to instructions dump.
                                            To view partially-correct add '--show-bad-code' argument
                                        */
                                        public final com.ss.ugc.aweme.creation.base.TextExtra deserialize(com.google.gson.JsonElement r7, java.lang.reflect.Type r8, com.google.gson.JsonDeserializationContext r9) {
                                            /*
                                                r6 = this;
                                                com.google.gson.Gson r2 = new com.google.gson.Gson
                                                r2.<init>()
                                                if (r7 == 0) goto L1b
                                                com.google.gson.JsonObject r1 = r7.getAsJsonObject()
                                            Lb:
                                                java.lang.Class<com.ss.ugc.aweme.creation.base.TextExtra> r0 = com.ss.ugc.aweme.creation.base.TextExtra.class
                                                java.lang.Object r5 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r2, r1, r0)
                                                java.lang.String r0 = "fromJson(...)"
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
                                                com.ss.ugc.aweme.creation.base.TextExtra r5 = (com.ss.ugc.aweme.creation.base.TextExtra) r5
                                                if (r7 == 0) goto L34
                                                goto L1d
                                            L1b:
                                                r1 = 0
                                                goto Lb
                                            L1d:
                                                com.google.gson.JsonObject r1 = r7.getAsJsonObject()     // Catch: java.lang.Exception -> L4c
                                                if (r1 == 0) goto L34
                                                java.lang.String r0 = "type"
                                                com.google.gson.JsonElement r0 = r1.get(r0)     // Catch: java.lang.Exception -> L4c
                                                if (r0 == 0) goto L34
                                                int r0 = r0.getAsInt()     // Catch: java.lang.Exception -> L4c
                                                java.lang.Integer r2 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L4c
                                                goto L36
                                            L34:
                                                com.ss.ugc.aweme.creation.base.TextExtraType r2 = com.ss.ugc.aweme.creation.base.TextExtraType.TextExtraTypeUser     // Catch: java.lang.Exception -> L4c
                                            L36:
                                                com.ss.ugc.aweme.creation.base.TextExtraType r1 = com.ss.ugc.aweme.creation.base.TextExtraType.TextExtraTypeUser     // Catch: java.lang.Exception -> L4c
                                                int r0 = r1.getValue()     // Catch: java.lang.Exception -> L4c
                                                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L4c
                                                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)     // Catch: java.lang.Exception -> L4c
                                                if (r0 != 0) goto L48
                                                com.ss.ugc.aweme.creation.base.TextExtraType r1 = com.ss.ugc.aweme.creation.base.TextExtraType.TextExtraTypeHashTag     // Catch: java.lang.Exception -> L4c
                                            L48:
                                                r5.setType(r1)     // Catch: java.lang.Exception -> L4c
                                                return r5
                                            L4c:
                                                r4 = move-exception
                                                java.lang.String r3 = "c.s.a.u.aw.sho.ro.AVRouterIntentParse$resolveCommonParams$46$gson$1"
                                                java.lang.String r2 = "des2"
                                                java.lang.String r1 = "java/lang/Exception"
                                                java.lang.String r0 = "1"
                                                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                                                return r5
                                            */
                                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.router.AVRouterIntentParse$resolveCommonParams$46$gson$1.deserialize(com.google.gson.JsonElement, java.lang.reflect.Type, com.google.gson.JsonDeserializationContext):java.lang.Object");
                                        }
                                    });
                                    builder.publishComposer((PublishComposer) gsonBuilder.create().fromJson(strDecode, PublishComposer.class));
                                } catch (Exception e6) {
                                    e = e6;
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ro.avr", "res5comp", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("publish: ");
                                    sb2.append(URLDecoder.decode(queryParameter10, "UTF-8"));
                                    sb2.append(", ");
                                    sb2.append(Log.getStackTraceString(e));
                                    StringBuilderCache.release(sb2);
                                }
                            }
                            break;
                        case -113210593:
                            if (str.equals("edit_page_button_style")) {
                                String queryParameter43 = uri.getQueryParameter(str);
                                builder.editPageButtonStyle((queryParameter43 == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter43)) == null) ? 0 : intOrNull.intValue());
                                break;
                            } else {
                                break;
                            }
                        case -97146051:
                            if (!str.equals("bizdata") || (queryParameter11 = uri.getQueryParameter("bizdata")) == null) {
                                break;
                            } else {
                                try {
                                    BizData bizData = (BizData) new Gson().fromJson(URLDecoder.decode(queryParameter11, "UTF-8"), BizData.class);
                                    Intrinsics.checkNotNull(bizData);
                                    builder.bizData(bizData);
                                    break;
                                } catch (Exception e7) {
                                    CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.sho.ro.avr", "res5comp", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("bizdata: ");
                                    sb3.append(URLDecoder.decode(queryParameter11, "UTF-8"));
                                    sb3.append(", ");
                                    sb3.append(Log.getStackTraceString(e7));
                                    StringBuilderCache.release(sb3);
                                    break;
                                }
                            }
                            break;
                        case -77151997:
                            if (!str.equals("camera_position") || (queryParameter12 = uri.getQueryParameter("camera_position")) == null) {
                                break;
                            } else {
                                int iHashCode = queryParameter12.hashCode();
                                if (iHashCode != 3015911) {
                                    if (iHashCode != 97705513 || !queryParameter12.equals("front")) {
                                        break;
                                    } else {
                                        builder.cameraFacing(1);
                                        break;
                                    }
                                } else if (queryParameter12.equals("back")) {
                                    builder.cameraFacing(0);
                                    break;
                                } else {
                                    break;
                                }
                            }
                        case -40335985:
                            if (str.equals("auto_shoot")) {
                                builder.autoStartRecording(uri.getBooleanQueryParameter(str, false));
                                break;
                            } else {
                                break;
                            }
                        case 114581:
                            if (!str.equals("tab") || (queryParameter13 = uri.getQueryParameter("tab")) == null || queryParameter13.hashCode() != 3322092 || !queryParameter13.equals("live")) {
                                break;
                            } else {
                                builder.defaultTab(2);
                                break;
                            }
                        case 3108362:
                            if (!str.equals("edit") || (queryParameter14 = uri.getQueryParameter("edit")) == null) {
                                break;
                            } else {
                                try {
                                    builder.editComposer((VideoComposer) new Gson().fromJson(URLDecoder.decode(queryParameter14, "UTF-8"), VideoComposer.class));
                                    break;
                                } catch (Exception e8) {
                                    CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.sho.ro.avr", "res5comp", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("edit: ");
                                    sb4.append(URLDecoder.decode(queryParameter14, "UTF-8"));
                                    sb4.append(", ");
                                    sb4.append(Log.getStackTraceString(e8));
                                    StringBuilderCache.release(sb4);
                                    break;
                                }
                            }
                            break;
                        case 3575610:
                            if (str.equals("type")) {
                                builder.createType(uri.getQueryParameter("type"));
                                break;
                            } else {
                                break;
                            }
                        case 56664555:
                            if (!str.equals("present_album") || (queryParameter15 = uri.getQueryParameter("present_album")) == null) {
                                break;
                            } else {
                                try {
                                    Integer numValueOf2 = Integer.valueOf(queryParameter15);
                                    Intrinsics.checkNotNullExpressionValue(numValueOf2, "valueOf(...)");
                                    iIntValue2 = numValueOf2.intValue();
                                } catch (Exception e9) {
                                    CatcherTrace.reportThrowable(e9, "c.s.a.u.aw.sho.ro.avr", "res5comp", "java/lang/Exception", ProfileManager.VERSION);
                                    iIntValue2 = -1;
                                }
                                builder.mvPresentAlbum(Integer.valueOf(iIntValue2));
                                break;
                            }
                            break;
                        case 104273777:
                            if (!str.equals("mv_id") || (queryParameter16 = uri.getQueryParameter("mv_id")) == null) {
                                break;
                            } else {
                                builder.mvStickerId(queryParameter16);
                                break;
                            }
                            break;
                        case 110546223:
                            if (str.equals(MiPushMessage.KEY_TOPIC)) {
                                builder.topic(uri.getQueryParameter(MiPushMessage.KEY_TOPIC));
                                break;
                            } else {
                                break;
                            }
                        case 164216614:
                            if (!str.equals("from_special_plus_v2") || (queryParameter17 = uri.getQueryParameter("from_special_plus_v2")) == null) {
                                break;
                            } else {
                                builder.fromSpecialPlusV2(Intrinsics.areEqual(ProfileManager.VERSION, queryParameter17));
                                builder.translationType(3);
                                break;
                            }
                        case 165791940:
                            if (!str.equals("extra_publish_tag_names") || (queryParameter18 = uri.getQueryParameter("extra_publish_tag_names")) == null) {
                                break;
                            } else {
                                builder.extraPublishTagNames(queryParameter18);
                                break;
                            }
                            break;
                        case 176397815:
                            if (str.equals("activity_mob_json")) {
                                builder.activityMobContent(uri.getQueryParameter("activity_mob_json"));
                                break;
                            } else {
                                break;
                            }
                        case 205704779:
                            if (str.equals("new_mention")) {
                                String queryParameter44 = uri.getQueryParameter(str);
                                creationParamsConfig.setNewMention((queryParameter44 == null || (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter44)) == null || intOrNull2.intValue() != 1) ? false : true);
                                break;
                            } else {
                                break;
                            }
                        case 265693298:
                            if (!str.equals("bottom_tab_only_show") || (queryParameter19 = uri.getQueryParameter("bottom_tab_only_show")) == null) {
                                break;
                            } else {
                                builder.bottomTabOnlyShow(queryParameter19);
                                break;
                            }
                            break;
                        case 342419145:
                            if (str.equals("publish_no_landing")) {
                                String queryParameter45 = uri.getQueryParameter("publish_no_landing");
                                if (queryParameter45 != null) {
                                    Integer intOrNull4 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter45);
                                    builder.publishNoLanding(Boolean.valueOf(intOrNull4 != null && intOrNull4.intValue() == 1));
                                }
                                String queryParameter46 = uri.getQueryParameter("publish_no_landing_schema");
                                if (queryParameter46 != null) {
                                    builder.publishNoLandingSchema(queryParameter46);
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                        case 506361563:
                            if (!str.equals("group_id") || (queryParameter20 = uri.getQueryParameter("group_id")) == null) {
                                break;
                            } else {
                                builder.groupId(queryParameter20);
                                break;
                            }
                            break;
                        case 735106818:
                            if (str.equals("sticker_pannel_show")) {
                                builder.showStickerPanel(uri.getBooleanQueryParameter("sticker_pannel_show", false));
                                break;
                            } else {
                                break;
                            }
                        case 744337441:
                            if (!str.equals("prop_search_params") || (queryParameter21 = uri.getQueryParameter("prop_search_params")) == null) {
                                break;
                            } else {
                                builder.propSearchParams(queryParameter21);
                                break;
                            }
                            break;
                        case 747541373:
                            if (str.equals("extra_info")) {
                                builder.extraInfo(uri.getQueryParameter("extra_info"));
                                break;
                            } else {
                                break;
                            }
                        case 756558544:
                            if (!str.equals("enter_record_from_other_platform") || (queryParameter22 = uri.getQueryParameter("enter_record_from_other_platform")) == null) {
                                break;
                            } else {
                                Integer intOrNull5 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter22);
                                builder.fromOtherPlatform(intOrNull5 != null && intOrNull5.intValue() == 1);
                                break;
                            }
                            break;
                        case 871655009:
                            if (!str.equals("clue_id") || (queryParameter23 = uri.getQueryParameter("clue_id")) == null) {
                                break;
                            } else {
                                builder.clueId(queryParameter23);
                                break;
                            }
                        case 916737767:
                            if (!str.equals("activity_extra_json") || (queryParameter24 = uri.getQueryParameter("activity_extra_json")) == null) {
                                break;
                            } else {
                                builder.activityExtraJsonContent(queryParameter24);
                                break;
                            }
                            break;
                        case 1033782417:
                            if (str.equals("open_album_only")) {
                                builder.onlyOpenAlbum(Boolean.valueOf(uri.getBooleanQueryParameter("open_album_only", false)));
                                AvAlbumConfig avAlbumConfig = new AvAlbumConfig();
                                String queryParameter47 = uri.getQueryParameter("tab_name");
                                if (queryParameter47 != null) {
                                    avAlbumConfig.setTabName(queryParameter47);
                                }
                                String queryParameter48 = uri.getQueryParameter("tab_flag");
                                if (queryParameter48 != null) {
                                    avAlbumConfig.setTabFlag(queryParameter48);
                                }
                                String queryParameter49 = uri.getQueryParameter("only_one_key_mv");
                                if (queryParameter49 != null) {
                                    avAlbumConfig.setOnlyOneKeyMv(ProfileManager.VERSION.equals(queryParameter49));
                                }
                                String queryParameter50 = uri.getQueryParameter("force_image_mode");
                                if (queryParameter50 != null) {
                                    avAlbumConfig.setForceLandingImageMode(StringsKt__StringsJVMKt.equals("true", queryParameter50, true) || ProfileManager.VERSION.equals(queryParameter50));
                                }
                                String queryParameter51 = uri.getQueryParameter("is_image_album");
                                if (queryParameter51 != null) {
                                    avAlbumConfig.setForceLandingImageMode(StringsKt__StringsJVMKt.equals("true", queryParameter51, true) || ProfileManager.VERSION.equals(queryParameter51));
                                }
                                String queryParameter52 = uri.getQueryParameter("force_image_mode_can_switch_video");
                                if (queryParameter52 != null) {
                                    avAlbumConfig.setForceImageModeCanSwitchVideo(StringsKt__StringsJVMKt.equals("true", queryParameter52, true) || ProfileManager.VERSION.equals(queryParameter52));
                                }
                                String queryParameter53 = uri.getQueryParameter("challenge_id");
                                if (queryParameter53 != null) {
                                    avAlbumConfig.setBindChallengeId(queryParameter53);
                                }
                                String queryParameter54 = uri.getQueryParameter("music_id");
                                if (queryParameter54 != null) {
                                    avAlbumConfig.setMusicId(queryParameter54);
                                }
                                builder.avAlbumParams(avAlbumConfig);
                                break;
                            } else {
                                break;
                            }
                            break;
                        case 1046359873:
                            if (str.equals("commerce_data_in_tools_line")) {
                                builder.commerceModel(C2268221DjV.LIZ().getCommerceService().getCommerceModelFromSchema(Intrinsics.areEqual(uri.getQueryParameter("decode"), "0") ? uri.getQueryParameter(str) : URLDecoder.decode(uri.getQueryParameter(str))));
                                break;
                            } else {
                                break;
                            }
                        case 1093508708:
                            if (str.equals("last_group_id")) {
                                builder.lastGroupId(uri.getQueryParameter("last_group_id"));
                                break;
                            } else {
                                break;
                            }
                        case 1097162188:
                            if (!str.equals("reshoot") || (queryParameter25 = uri.getQueryParameter("reshoot")) == null || !Intrinsics.areEqual(ProfileManager.VERSION, queryParameter25)) {
                                break;
                            } else {
                                builder.reshootConfig(new ReshootConfig(true, Boolean.valueOf(Intrinsics.areEqual(ProfileManager.VERSION, uri.getQueryParameter("reshoot_clear")))));
                                break;
                            }
                            break;
                        case 1099603663:
                            if (!str.equals("hotspot") || (queryParameter26 = uri.getQueryParameter("hotspot")) == null) {
                                break;
                            } else {
                                builder.contributionHotSpot(queryParameter26);
                                break;
                            }
                        case 1233716250:
                            if (!str.equals("initial_tab") || (queryParameter27 = uri.getQueryParameter("initial_tab")) == null) {
                                break;
                            } else {
                                switch (queryParameter27.hashCode()) {
                                    case -2057893358:
                                        if (queryParameter27.equals("jx_upload")) {
                                            builder.defaultTab(20);
                                            break;
                                        } else {
                                            break;
                                        }
                                    case -1715212453:
                                        if (queryParameter27.equals("bottom_album")) {
                                            break;
                                        } else {
                                            break;
                                        }
                                    case -595294816:
                                        if (queryParameter27.equals("photo_m")) {
                                            builder.defaultTab(17);
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 3497:
                                        if (queryParameter27.equals("mv")) {
                                            builder.defaultTab(5);
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 109270:
                                        if (queryParameter27.equals("now")) {
                                            builder.defaultTab(14);
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 2993924:
                                        if (queryParameter27.equals("aigc")) {
                                            builder.defaultTab(18);
                                            builder.aiCreationConfig(new AICreationConfig(uri.getQueryParameter("default_ai_creation_tab_key"), uri.getBooleanQueryParameter("backed_from_ai_creation", false)));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 3322092:
                                        if (queryParameter27.equals("live")) {
                                            builder.defaultTab(2);
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 3556653:
                                        if (queryParameter27.equals("text")) {
                                            builder.defaultTab(4);
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 106642994:
                                        if (queryParameter27.equals(UGCMonitor.TYPE_PHOTO)) {
                                            builder.defaultTab(3);
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 1151385822:
                                        if (queryParameter27.equals("video_3m")) {
                                            builder.defaultTab(16);
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 1333218571:
                                        if (queryParameter27.equals("video_15s")) {
                                            builder.defaultTab(6);
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 1333223221:
                                        if (queryParameter27.equals("video_60s")) {
                                            builder.defaultTab(7);
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 1391462382:
                                        if (queryParameter27.equals("picture_album")) {
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 1463173191:
                                        if (queryParameter27.equals("sticker_theme")) {
                                            builder.defaultTab(10);
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 1697778258:
                                        if (queryParameter27.equals("quickshoot")) {
                                            builder.defaultTab(8);
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 1957458650:
                                        if (queryParameter27.equals("inspire")) {
                                            builder.defaultTab(19);
                                            builder.inspireConfig(new InspireConfig(uri.getQueryParameter("extra_inspire_category_id")));
                                            break;
                                        } else {
                                            break;
                                        }
                                }
                                builder.onlyOpenAlbum(Boolean.TRUE);
                                break;
                            }
                        case 1313495743:
                            if (str.equals("task_token")) {
                                builder.taskToken(uri.getQueryParameter("task_token"));
                                break;
                            } else {
                                break;
                            }
                        case 1322824615:
                            if (!str.equals("prefered_pick_btn_title") || (queryParameter28 = uri.getQueryParameter("prefered_pick_btn_title")) == null) {
                                break;
                            } else {
                                builder.preferedPickBtnTitle(queryParameter28);
                                break;
                            }
                            break;
                        case 1364878333:
                            if (!str.equals("search_params") || (queryParameter29 = uri.getQueryParameter("search_params")) == null) {
                                break;
                            } else {
                                builder.searchParams(queryParameter29);
                                break;
                            }
                            break;
                        case 1405093848:
                            if (str.equals("show_effect_panel")) {
                                builder.showEffectPanel(uri.getBooleanQueryParameter("show_effect_panel", false));
                                break;
                            } else {
                                break;
                            }
                        case 1482657263:
                            if (!str.equals("activity_task_token") || (queryParameter30 = uri.getQueryParameter("activity_task_token")) == null) {
                                break;
                            } else {
                                builder.activityTaskToken(queryParameter30);
                                break;
                            }
                            break;
                        case 1609518091:
                            if (!str.equals("diary_activity") || (queryParameter31 = uri.getQueryParameter("diary_activity")) == null) {
                                break;
                            } else {
                                builder.diaryActivity(queryParameter31);
                                break;
                            }
                        case 1650887245:
                            if (str.equals("display_hashtag_sticker")) {
                                String queryParameter55 = uri.getQueryParameter(str);
                                creationParamsConfig.setShouldDisplayHashSticker((queryParameter55 == null || (intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter55)) == null || intOrNull3.intValue() != 1) ? false : true);
                                break;
                            } else {
                                break;
                            }
                            break;
                        case 1681860737:
                            if (str.equals("last_gid_id")) {
                                builder.lastGidId(uri.getQueryParameter("last_gid_id"));
                                break;
                            } else {
                                break;
                            }
                        case 1811690985:
                            if (str.equals("show_in_record")) {
                                builder.showRecordDailySticker(uri.getBooleanQueryParameter(str, false));
                                break;
                            } else {
                                break;
                            }
                        case 1875586238:
                            if (!str.equals("mv_show_collect") || (queryParameter32 = uri.getQueryParameter("mv_show_collect")) == null) {
                                break;
                            } else {
                                Integer intOrNull6 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter32);
                                builder.mvShowCollectBtn(intOrNull6 != null && intOrNull6.intValue() == 1);
                                break;
                            }
                        case 1906211456:
                            if (!str.equals("music_origin") || (queryParameter33 = uri.getQueryParameter("music_origin")) == null) {
                                break;
                            } else {
                                builder.musicOrigin(queryParameter33);
                                break;
                            }
                    }
                }
            }
            builder.creationParamsConfig(creationParamsConfig);
        }
        String host = uri.getHost();
        if (host != null) {
            int iHashCode2 = host.hashCode();
            if (iHashCode2 != -891901482) {
                if (iHashCode2 != 305667899) {
                    LJIIJJI(uri, builder);
                } else {
                    LJIIJJI(uri, builder);
                }
            } else if (host.equals("studio")) {
                LJIILJJIL(uri, builder);
            }
        }
        builder.isFromSchema(true);
    }

    @JvmStatic
    public static final Map<String, Object> LIZIZ(String str) {
        boolean z;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        try {
            return C01ZR.LJ(new JSONObject(str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ro.avr", "maccon2", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static void LIZJ(Creation creation) {
        String creationId;
        BizData bizData = creation.getBizData();
        String shootWay = null;
        if (bizData != null) {
            creationId = bizData.getCreationId();
        } else {
            creationId = null;
        }
        BizData bizData2 = creation.getBizData();
        if (bizData2 != null) {
            shootWay = bizData2.getShootWay();
        }
        ComposerMobUtilKt.LIZLLL(new C542960LBb(creationId, shootWay, "composer"));
    }

    public static boolean LIZ(Uri uri) {
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (queryParameterNames != null && !queryParameterNames.isEmpty()) {
            Iterator<String> it = queryParameterNames.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next(), "enter_scan")) {
                    return false;
                }
            }
        }
        if (uri.getQueryParameter("mv_id") != null) {
            return false;
        }
        String queryParameter = uri.getQueryParameter("type");
        if (queryParameter != null) {
            int iHashCode = queryParameter.hashCode();
            if (iHashCode != -758233442) {
                if (iHashCode == -599342816 ? !queryParameter.equals("composer") : iHashCode != 465403660 || !queryParameter.equals("xigua_video_manager")) {
                }
            } else if (!queryParameter.equals("xigua_video")) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static void LJ(RecordConfig config) {
        InteractStickerStruct flashMobStickerStruct;
        FlashMobInfoStruct flashMobInfoStruct;
        int iIntValue;
        FlashMobInfoStruct flashMobInfoStruct2;
        Integer type;
        String str;
        Map<String, Object> mapLIZIZ;
        String effectId;
        Intrinsics.checkNotNullParameter(config, "config");
        ShootEvent shootEvent = new ShootEvent();
        String shootway = config.getShootway();
        if (shootway != null) {
            shootEvent.LJIJJ = shootway;
        }
        String contentType = config.getContentType();
        if (contentType != null) {
            shootEvent.LJJIFFI = contentType;
        }
        String creationId = config.getCreationId();
        if (creationId != null) {
            shootEvent.LJJIIJZLJL = creationId;
        }
        String enterFrom = config.getEnterFrom();
        if (enterFrom != null) {
            shootEvent.LJJIJIIJI = enterFrom;
        }
        String musicId = config.getMusicId();
        if (musicId != null) {
            shootEvent.LJIJJLI = musicId;
        }
        String groupId = config.getGroupId();
        if (groupId != null) {
            shootEvent.LJJI = groupId;
        }
        String challengeId = config.getChallengeId();
        if (challengeId != null) {
            shootEvent.LJIL = challengeId;
        }
        String challengeIds = config.getChallengeIds();
        if (challengeIds != null) {
            shootEvent.LJIL = challengeIds;
        }
        String sticker = config.getSticker();
        if (sticker != null) {
            shootEvent.LJJIII = sticker;
        }
        String mvStickerId = config.getMvStickerId();
        if (mvStickerId != null) {
            shootEvent.LJJIIJ = mvStickerId;
        }
        String challengeTaskKey = config.getChallengeTaskKey();
        if (challengeTaskKey != null) {
            shootEvent.LIZLLL("publish_task_key", challengeTaskKey);
        }
        shootEvent.LJJIJL = String.valueOf(config.getGrootStickerModel().isGrootNew());
        shootEvent.LJJIJLIJ = config.getGrootStickerModel().getSpeciesName();
        shootEvent.LJJIL = config.getGrootStickerModel().getBaikeId();
        shootEvent.LJJIZ = config.getGrootStickerModel().getProjectId();
        shootEvent.LJJJ = config.getGrootStickerModel().getThemeId();
        shootEvent.LJJJI = config.getGrootStickerModel().getThemeName();
        String staus = config.getStaus();
        if (staus != null) {
            shootEvent.LJJJIL = staus;
        }
        String enterMethod = config.getEnterMethod();
        if (enterMethod != null) {
            shootEvent.LJJIJIIJIL = enterMethod;
        }
        String fromParentId = config.getGrootStickerModel().getFromParentId();
        if (fromParentId != null) {
            shootEvent.LJJIJIL = fromParentId;
        }
        PoiConfig poiSticker = config.getPoiSticker();
        if (poiSticker != null) {
            shootEvent.LJJ = poiSticker.getPoiModel().getSelectPoiId();
        }
        if (config.getMagicReportData() != null) {
            shootEvent.appendExtraParams(C752490TWy.LIZIZ(config.getMagicReportData()));
        }
        RecordPresetResource recordPresetResource = config.getRecordPresetResource();
        if (recordPresetResource != null) {
            Effect effect = recordPresetResource.getEffect();
            if (effect != null && (effectId = effect.getEffectId()) != null) {
                shootEvent.LJJIII = effectId;
            }
            String effectId2 = recordPresetResource.getEffectId();
            if (effectId2 != null) {
                shootEvent.LJJIII = effectId2;
            }
            MusicModel musicModel = recordPresetResource.getMusicModel();
            if (musicModel != null) {
                shootEvent.LJIJJLI = musicModel.getMusicId();
            }
            String musicId2 = recordPresetResource.getMusicId();
            if (musicId2 != null) {
                shootEvent.LJIJJLI = musicId2;
            }
        }
        String activityMobJsonContent = config.getActivityMobJsonContent();
        if (activityMobJsonContent != null && (mapLIZIZ = LIZIZ(activityMobJsonContent)) != null && !((HashMap) mapLIZIZ).isEmpty()) {
            for (Map.Entry entry : ((HashMap) mapLIZIZ).entrySet()) {
                String str2 = (String) entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    shootEvent.LIZLLL(str2, (String) value);
                } else if (value != null) {
                    shootEvent.LIZLLL(str2, GsonProtectorUtils.toJson(new Gson(), value));
                }
            }
        }
        String templateType = config.getTemplateType();
        if (templateType != null) {
            shootEvent.LJJJJ = templateType;
        }
        String quickFlashStickerId = config.getQuickFlashStickerId();
        if (quickFlashStickerId != null) {
            shootEvent.LJJJJI = quickFlashStickerId;
        }
        String quickFlashTextInfo = config.getQuickFlashTextInfo();
        if (quickFlashTextInfo != null) {
            shootEvent.LJJJJIZL = quickFlashTextInfo;
        }
        Integer flashStyleType = config.getFlashStyleType();
        if (flashStyleType != null) {
            shootEvent.LJJJJJ = flashStyleType.intValue();
        }
        StickerVideoConfig stickerVideoConfig = config.getStickerVideoConfig();
        if (stickerVideoConfig != null) {
            FlashMobExtraData flashMobExtraData = stickerVideoConfig.getFlashMobExtraData();
            if (flashMobExtraData != null) {
                shootEvent.LIZLLL("flash_mob_id", flashMobExtraData.getFlashMobId());
            }
            InteractStickerStruct flashMobStickerStruct2 = stickerVideoConfig.getFlashMobStickerStruct();
            if (flashMobStickerStruct2 != null) {
                FlashMobInfoStruct flashMobInfoStruct3 = flashMobStickerStruct2.flashMobInfo;
                if (flashMobInfoStruct3 != null) {
                    str = flashMobInfoStruct3.text;
                } else {
                    str = null;
                }
                shootEvent.LIZLLL("flash_mob_title", str);
            }
            FlashMobExtraData flashMobExtraData2 = stickerVideoConfig.getFlashMobExtraData();
            if (flashMobExtraData2 != null && (type = flashMobExtraData2.getType()) != null) {
                iIntValue = type.intValue();
            } else {
                InteractStickerStruct flashMobStickerStruct3 = stickerVideoConfig.getFlashMobStickerStruct();
                if (flashMobStickerStruct3 != null && (flashMobInfoStruct2 = flashMobStickerStruct3.flashMobInfo) != null) {
                    iIntValue = flashMobInfoStruct2.type;
                } else {
                    iIntValue = 0;
                }
            }
            shootEvent.LIZLLL("flash_mob_type", String.valueOf(iIntValue));
        }
        String fromGroupId = config.getFromGroupId();
        if (fromGroupId != null) {
            C1289670jYY.LJ(fromGroupId);
            shootEvent.LIZLLL("from_group_id", fromGroupId);
            shootEvent.LIZLLL("group_id", fromGroupId);
        }
        SearchParams searchParams = config.getSearchParams();
        if (searchParams != null) {
            shootEvent.LIZLLL("search_params", GsonProtectorUtils.toJson(new Gson(), searchParams));
        }
        String shootEnterFrom = config.getShootEnterFrom();
        if (shootEnterFrom != null) {
            shootEvent.LIZLLL("shoot_enter_from", shootEnterFrom);
        }
        String shootEnterMethod = config.getShootEnterMethod();
        if (shootEnterMethod != null) {
            shootEvent.LIZLLL("shoot_enter_method", shootEnterMethod);
        }
        for (Map.Entry<String, String> entry2 : config.getPassThroughMobParams().entrySet()) {
            shootEvent.LIZLLL(entry2.getKey(), entry2.getValue());
        }
        StickerVideoConfig stickerVideoConfig2 = config.getStickerVideoConfig();
        if (stickerVideoConfig2 != null && (flashMobStickerStruct = stickerVideoConfig2.getFlashMobStickerStruct()) != null && (flashMobInfoStruct = flashMobStickerStruct.flashMobInfo) != null) {
            shootEvent.LIZLLL("flash_mob_title", flashMobInfoStruct.text);
            shootEvent.LIZLLL("flash_mob_id", flashMobInfoStruct.id);
        }
        shootEvent.appendExtraParams(AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams());
        shootEvent.post();
        String propSearchParams = config.getPropSearchParams();
        if (propSearchParams != null) {
            CreativeMonitorExperiment.LJII("prop_shoot", new ALambdaS153S1100000_28(config, propSearchParams, 13));
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.legacy.IAVRouterIntentParser
    public final void parserTo(Context context, Uri routeUri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(routeUri, "routeUri");
        parserTo(context, routeUri, false);
    }

    @Override // com.ss.android.ugc.aweme.services.external.legacy.IAVRouterIntentParser
    public final void parserToEdit(Context context, RouteIntent routeIntent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(routeIntent, "routeIntent");
        VQEvaluationUtils.LIZIZ(context, routeIntent);
    }

    public static void LIZLLL(CameraComposer cameraComposer, BizData bizData) {
        com.ss.ugc.aweme.creation.camera.Effect effect;
        if (bizData != null) {
            try {
                String enterFrom = bizData.getEnterFrom();
                if (enterFrom == null || (effect = cameraComposer.getEffect()) == null) {
                    return;
                }
                if (Intrinsics.areEqual(enterFrom, "yd_homepage_2023") && effect.getId() != null) {
                    Ref.IntRef intRef = new Ref.IntRef();
                    String backgroundImage = effect.getBackgroundImage();
                    if (backgroundImage == null) {
                        intRef.element = 1;
                    } else if (!new File(backgroundImage).exists()) {
                        intRef.element = 2;
                    }
                    CreativeMonitorExperiment.LJII("acc_flower_effect_image", new ALambdaS485S0200000_12(intRef, effect, 282));
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ro.avr", "mneyeef", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.legacy.IAVRouterIntentParser
    public final void parserToDraftBox(final Context context, Uri routeUri) {
        String queryParameter;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(routeUri, "routeUri");
        if (TextUtils.isEmpty(routeUri.getQueryParameter("enter_from"))) {
            queryParameter = "";
        } else {
            queryParameter = routeUri.getQueryParameter("enter_from");
            if (queryParameter == null) {
                queryParameter = "personal_homepage";
            }
        }
        final Bundle bundle = new Bundle();
        bundle.putString("enter_draft_box_from", queryParameter);
        String queryParameter2 = routeUri.getQueryParameter("enter_method");
        if (queryParameter2 == null || queryParameter2.length() == 0) {
            queryParameter2 = "other";
        }
        bundle.putString("enter_draft_box_method", queryParameter2);
        if (!AccountProxyService.get().userService().isLogin()) {
            AccountProxyService.showLogin(context, "", "click_draft");
        } else {
            ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).asyncService("DraftBox", new SimpleServiceLoadCallback() { // from class: X.0GZd
                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onLoad(AsyncAVService service, long j) {
                    Intrinsics.checkNotNullParameter(service, "service");
                    service.uiService().draftBoxService().enterDraftBoxPage(context, bundle);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJI(Uri uri, RecordConfig.Builder builder) {
        if (C432050Gq8.LIZJ(uri.getQueryParameter("is_quick_flash"))) {
            try {
                ArrayList arrayList = (ArrayList) C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().fromJson(uri.getQueryParameter("sync_stickers"), new TypeToken<ArrayList<InteractStickerStruct>>() { // from class: X.0Ff3
                }.getType());
                InteractStickerStruct interactStickerStruct = null;
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (((InteractStickerStruct) next).getType() == 24) {
                            interactStickerStruct = next;
                            break;
                        }
                    }
                    interactStickerStruct = interactStickerStruct;
                }
                LJII(uri, builder, interactStickerStruct);
                CreativeMonitorExperiment.LJII("quick_flash_schema_jump", AFLambdaS371S0000000_16.get$arr$(239));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ro.avr", "pafla1mp", "java/lang/Throwable", ProfileManager.VERSION);
                CreativeMonitorExperiment.LJII("quick_flash_schema_jump", new ALambdaS912S0100000_28(uri, 357));
                C418520GMl c418520GMl = C418520GMl.LIZIZ;
                ToolsLogUtil.e(c418520GMl, "Parse flash mob error: " + th.getMessage());
                ToolsLogUtil.e(c418520GMl, "Uri: " + uri);
            }
        }
    }

    public final void LJIILJJIL(Uri uri, RecordConfig.Builder builder) {
        String string;
        if (TextUtils.equals("retarget", uri.getQueryParameter("gd_label"))) {
            CreativeMonitorExperiment.LJII("shoot", new ALambdaS67S1000000_16("retarget", 13));
        }
        boolean z = true;
        if (uri.getQueryParameter("sticker_id") != null) {
            if (Intrinsics.areEqual(uri.getQueryParameter("preload"), ProfileManager.VERSION)) {
                String queryParameter = uri.getQueryParameter("sticker_id");
                builder.sticker(queryParameter);
                builder.autoUseSticker(queryParameter);
                builder.showPreloading(true);
            } else {
                builder.sticker(uri.getQueryParameter("sticker_id"));
                builder.usePresetSticker(Boolean.TRUE);
            }
        }
        String queryParameter2 = uri.getQueryParameter("custom_sticker_id");
        if (queryParameter2 != null) {
            builder.customPropId(queryParameter2);
        }
        String queryParameter3 = uri.getQueryParameter("answer_to_question_aweme_id");
        if (queryParameter3 != null) {
            builder.answerQuestionAwemeId(queryParameter3);
        }
        String queryParameter4 = uri.getQueryParameter("from_group_id");
        if (queryParameter4 != null) {
            builder.fromGroupId(queryParameter4);
        }
        String queryParameter5 = uri.getQueryParameter("hint_toast");
        if (queryParameter5 != null) {
            builder.hintToast(queryParameter5);
        }
        if (uri.getQueryParameter("filter_business") != null) {
            builder.filterBuinessSticker(uri.getQueryParameter("filter_business"));
        }
        if (uri.getQueryParameter("challenge_id") != null) {
            builder.challengeId(uri.getQueryParameter("challenge_id"));
        }
        if (uri.getQueryParameter("challenge_ids") != null) {
            builder.challengeIds(uri.getQueryParameter("challenge_ids"));
        }
        if (uri.getQueryParameter("music_id") != null) {
            builder.musicId(uri.getQueryParameter("music_id"));
        }
        String queryParameter6 = uri.getQueryParameter("live_duet_photo_paths");
        if (queryParameter6 != null) {
            builder.liveDuetPath(queryParameter6);
        }
        String queryParameter7 = uri.getQueryParameter("enable_mic_onstart");
        if (queryParameter7 != null) {
            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter7);
            if (intOrNull == null || intOrNull.intValue() != 1) {
                z = false;
            }
            builder.enableMicOnStart(Boolean.valueOf(z));
        }
        builder.challengeTaskKey(uri.getQueryParameter("task_key"));
        String queryParameter8 = uri.getQueryParameter("is_show_red_pack_sticker");
        if (queryParameter8 != null) {
            string = StringsKt__StringsKt.trim((CharSequence) queryParameter8).toString();
        } else {
            string = null;
        }
        builder.isShowRedPackSticker(string);
        String queryParameter9 = uri.getQueryParameter("task_id");
        if (queryParameter9 != null) {
            builder.taskId(queryParameter9);
        }
        String queryParameter10 = uri.getQueryParameter("task_name");
        if (queryParameter10 != null) {
            builder.taskName(queryParameter10);
        }
        String queryParameter11 = uri.getQueryParameter("dylite_open_album");
        if (queryParameter11 != null) {
            builder.dyliteOpenAlbum(queryParameter11);
        }
        String queryParameter12 = uri.getQueryParameter("gold_amount");
        if (queryParameter12 != null) {
            builder.goldAmount(queryParameter12);
        }
        builder.openFilterPanel(Boolean.valueOf(uri.getBooleanQueryParameter("open_filter_panel", false)));
        builder.applyFilterId(uri.getQueryParameter("apply_filter_id"));
        builder.openMusicBeats(Boolean.valueOf(uri.getBooleanQueryParameter("open_music_beats", false)));
        String queryParameter13 = uri.getQueryParameter("red_packet_coupon_id");
        if (queryParameter13 != null) {
            builder.rpCouponId(queryParameter13);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIJJI(android.net.Uri r41, com.ss.android.ugc.aweme.services.external.ui.RecordConfig.Builder r42) {
        /*
            Method dump skipped, instructions count: 586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.router.AVRouterIntentParse.LJIIJJI(android.net.Uri, com.ss.android.ugc.aweme.services.external.ui.RecordConfig$Builder):void");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x057b  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x05b5  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x05e5  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x05fc  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x018d A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.services.composer.common.Creation LJIIL(android.net.Uri r44, boolean r45) {
        /*
            Method dump skipped, instructions count: 1610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.router.AVRouterIntentParse.LJIIL(android.net.Uri, boolean):com.ss.android.ugc.aweme.services.composer.common.Creation");
    }

    @Override // com.ss.android.ugc.aweme.services.external.legacy.IAVRouterIntentParser
    public final void liveCallBack(Integer num, String str, String str2) {
        int iIntValue;
        IAVRouterIntentParser.Callback callback = LIZIZ;
        if (callback != null) {
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            if (str == null) {
                str = "";
            }
            if (str2 == null) {
                str2 = "";
            }
            callback.response(iIntValue, str, str2);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.legacy.IAVRouterIntentParser
    public final void handlePublishVideoIntent(Context context, Intent intent, IAVRouterIntentParser.Callback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LIZIZ = callback;
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//publish_video");
        smartRouteBuildRoute.withParam("jump_type", JumpType.LOCAL_VIDEO);
        smartRouteBuildRoute.withParam(intent.getExtras());
        smartRouteBuildRoute.open();
    }

    @Override // com.ss.android.ugc.aweme.services.external.legacy.IAVRouterIntentParser
    public final void handlePublishVideoRouteUri(Context context, Uri routeUri, JumpType type) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(routeUri, "routeUri");
        Intrinsics.checkNotNullParameter(type, "type");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//publish_video");
        smartRouteBuildRoute.withParam("route_uri", routeUri.toString());
        smartRouteBuildRoute.withParam("jump_type", type);
        smartRouteBuildRoute.open();
        if (context instanceof Activity) {
            ((Activity) context).overridePendingTransition(0, 0);
        }
    }

    public static void LJFF(Uri uri, MainShootBizData mainShootBizData, InteractStickerStruct interactStickerStruct) throws NumberFormatException {
        int i;
        boolean z;
        int i2;
        String str;
        FlashMobInfoStruct flashMobInfoStruct;
        String queryParameter = uri.getQueryParameter("flash_mob_type");
        if (queryParameter != null) {
            i = Integer.parseInt(queryParameter);
        } else {
            i = 0;
        }
        if (interactStickerStruct != null) {
            if (interactStickerStruct.getIsFollowEntry() == 1) {
                z = true;
            } else {
                z = false;
            }
            String str2 = null;
            if (z) {
                StickerVideoConfig stickerVideoConfig = new StickerVideoConfig();
                stickerVideoConfig.setFlashMobStickerStruct(interactStickerStruct);
                InteractStickerStruct flashMobStickerStruct = stickerVideoConfig.getFlashMobStickerStruct();
                if (flashMobStickerStruct != null) {
                    flashMobStickerStruct.setType(24);
                }
                InteractStickerStruct flashMobStickerStruct2 = stickerVideoConfig.getFlashMobStickerStruct();
                if (flashMobStickerStruct2 != null && (flashMobInfoStruct = flashMobStickerStruct2.flashMobInfo) != null) {
                    flashMobInfoStruct.isJoinMode = true;
                    flashMobInfoStruct.type = i;
                }
                FlashMobExtraData flashMobExtraData = new FlashMobExtraData(null, null, null, null, null, null, null, null, null);
                FlashMobInfoStruct flashMobInfoStruct2 = interactStickerStruct.flashMobInfo;
                if (flashMobInfoStruct2 != null && flashMobInfoStruct2.isOnlyTitle() == 1) {
                    i2 = 2;
                } else {
                    i2 = 1;
                }
                flashMobExtraData.setMode(i2);
                FlashMobInfoStruct flashMobInfoStruct3 = interactStickerStruct.flashMobInfo;
                if (flashMobInfoStruct3 != null) {
                    str = flashMobInfoStruct3.id;
                } else {
                    str = null;
                }
                flashMobExtraData.setFlashMobId(str);
                FlashMobInfoStruct flashMobInfoStruct4 = interactStickerStruct.flashMobInfo;
                if (flashMobInfoStruct4 != null) {
                    str2 = flashMobInfoStruct4.text;
                }
                flashMobExtraData.setFlashMobTitle(str2);
                flashMobExtraData.setType(Integer.valueOf(i));
                stickerVideoConfig.setFlashMobExtraData(flashMobExtraData);
                mainShootBizData.setStickerVideoConfig(stickerVideoConfig);
                return;
            }
            StickerVideoConfig stickerVideoConfig2 = new StickerVideoConfig();
            FlashMobExtraData flashMobExtraData2 = new FlashMobExtraData(null, null, null, null, null, null, null, null, null);
            flashMobExtraData2.setMode(0);
            FlashMobInfoStruct flashMobInfoStruct5 = interactStickerStruct.flashMobInfo;
            if (flashMobInfoStruct5 != null) {
                str2 = flashMobInfoStruct5.text;
            }
            flashMobExtraData2.setFlashMobTitle(str2);
            flashMobExtraData2.setAutoTitle(Boolean.TRUE);
            stickerVideoConfig2.setFlashMobExtraData(flashMobExtraData2);
            mainShootBizData.setStickerVideoConfig(stickerVideoConfig2);
            return;
        }
        String queryParameter2 = uri.getQueryParameter("flash_mob_id");
        StickerVideoConfig stickerVideoConfig3 = new StickerVideoConfig();
        FlashMobExtraData flashMobExtraData3 = new FlashMobExtraData(null, null, null, null, null, null, null, null, null);
        flashMobExtraData3.setMode(2);
        flashMobExtraData3.setFlashMobId(queryParameter2);
        flashMobExtraData3.setAutoTitle(Boolean.FALSE);
        flashMobExtraData3.setType(Integer.valueOf(i));
        stickerVideoConfig3.setFlashMobExtraData(flashMobExtraData3);
        mainShootBizData.setStickerVideoConfig(stickerVideoConfig3);
    }

    public static void LJII(Uri uri, RecordConfig.Builder builder, InteractStickerStruct interactStickerStruct) throws NumberFormatException {
        int i;
        boolean z;
        int i2;
        String str;
        FlashMobInfoStruct flashMobInfoStruct;
        String queryParameter = uri.getQueryParameter("flash_mob_type");
        if (queryParameter != null) {
            i = Integer.parseInt(queryParameter);
        } else {
            i = 0;
        }
        if (interactStickerStruct != null) {
            if (interactStickerStruct.getIsFollowEntry() == 1) {
                z = true;
            } else {
                z = false;
            }
            String str2 = null;
            if (z) {
                StickerVideoConfig stickerVideoConfig = new StickerVideoConfig();
                stickerVideoConfig.setFlashMobStickerStruct(interactStickerStruct);
                InteractStickerStruct flashMobStickerStruct = stickerVideoConfig.getFlashMobStickerStruct();
                if (flashMobStickerStruct != null) {
                    flashMobStickerStruct.setType(24);
                }
                InteractStickerStruct flashMobStickerStruct2 = stickerVideoConfig.getFlashMobStickerStruct();
                if (flashMobStickerStruct2 != null && (flashMobInfoStruct = flashMobStickerStruct2.flashMobInfo) != null) {
                    flashMobInfoStruct.isJoinMode = true;
                    flashMobInfoStruct.type = i;
                }
                FlashMobExtraData flashMobExtraData = new FlashMobExtraData(null, null, null, null, null, null, null, null, null);
                FlashMobInfoStruct flashMobInfoStruct2 = interactStickerStruct.flashMobInfo;
                if (flashMobInfoStruct2 != null && flashMobInfoStruct2.isOnlyTitle() == 1) {
                    i2 = 2;
                } else {
                    i2 = 1;
                }
                flashMobExtraData.setMode(i2);
                FlashMobInfoStruct flashMobInfoStruct3 = interactStickerStruct.flashMobInfo;
                if (flashMobInfoStruct3 != null) {
                    str = flashMobInfoStruct3.id;
                } else {
                    str = null;
                }
                flashMobExtraData.setFlashMobId(str);
                FlashMobInfoStruct flashMobInfoStruct4 = interactStickerStruct.flashMobInfo;
                if (flashMobInfoStruct4 != null) {
                    str2 = flashMobInfoStruct4.text;
                }
                flashMobExtraData.setFlashMobTitle(str2);
                flashMobExtraData.setType(Integer.valueOf(i));
                stickerVideoConfig.setFlashMobExtraData(flashMobExtraData);
                builder.stickerVideoConfig(stickerVideoConfig);
                return;
            }
            StickerVideoConfig stickerVideoConfig2 = new StickerVideoConfig();
            FlashMobExtraData flashMobExtraData2 = new FlashMobExtraData(null, null, null, null, null, null, null, null, null);
            flashMobExtraData2.setMode(0);
            FlashMobInfoStruct flashMobInfoStruct5 = interactStickerStruct.flashMobInfo;
            if (flashMobInfoStruct5 != null) {
                str2 = flashMobInfoStruct5.text;
            }
            flashMobExtraData2.setFlashMobTitle(str2);
            flashMobExtraData2.setAutoTitle(Boolean.TRUE);
            stickerVideoConfig2.setFlashMobExtraData(flashMobExtraData2);
            builder.stickerVideoConfig(stickerVideoConfig2);
            return;
        }
        String queryParameter2 = uri.getQueryParameter("flash_mob_id");
        StickerVideoConfig stickerVideoConfig3 = new StickerVideoConfig();
        FlashMobExtraData flashMobExtraData3 = new FlashMobExtraData(null, null, null, null, null, null, null, null, null);
        flashMobExtraData3.setMode(2);
        flashMobExtraData3.setFlashMobId(queryParameter2);
        flashMobExtraData3.setAutoTitle(Boolean.FALSE);
        flashMobExtraData3.setType(Integer.valueOf(i));
        stickerVideoConfig3.setFlashMobExtraData(flashMobExtraData3);
        builder.stickerVideoConfig(stickerVideoConfig3);
    }

    @Override // com.ss.android.ugc.aweme.services.external.legacy.IAVRouterIntentParser
    public final void directFromPushIntent(Activity activity, Uri uri, boolean z) throws NumberFormatException, UnsupportedEncodingException {
        BizDataCompat bizDataCompat;
        MainShootBizData mainShootBizData;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (EnableComposerMigrationAllSchema.INSTANCE.enable() && LIZ(uri)) {
            Creation creationLJIIL = LJIIL(uri, true);
            LIZJ(creationLJIIL);
            BizData bizData = creationLJIIL.getBizData();
            if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null && (mainShootBizData = bizDataCompat.getMainShootBizData()) != null) {
                mainShootBizData.setPermissionActivityRequired(Boolean.FALSE);
            }
            if (CreativeLoginDSLKt.LJIIIIZZ()) {
                boolean zIsAppHot = AppMonitor.INSTANCE.isAppHot();
                Intent intentBuildIntent = SmartRouter.buildRoute(activity, "//login").buildIntent();
                intentBuildIntent.putExtra("EXTRA_AV_RECORD_CREATION_CONFIG", creationLJIIL);
                if (zIsAppHot) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intentBuildIntent);
                    return;
                } else {
                    activity.startActivities(new Intent[]{HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getMainActivityIntent(activity), intentBuildIntent});
                    return;
                }
            }
            LJIILL(activity, uri, creationLJIIL, "push");
            return;
        }
        RecordConfig.Builder builder = new RecordConfig.Builder();
        builder.shootWay("push");
        builder.enterFrom("push");
        LJIILIIL(activity, uri, builder);
        RecordConfig recordConfigConfig = builder.config();
        ComposerMobUtilKt.LIZLLL(new C542960LBb(recordConfigConfig.getCreationId(), recordConfigConfig.getShootway(), recordConfigConfig.getType()));
        builder.permissionActivityRequired(false);
        if (CreativeLoginDSLKt.LJIIIIZZ()) {
            boolean zIsAppHot2 = AppMonitor.INSTANCE.isAppHot();
            Intent intentBuildIntent2 = SmartRouter.buildRoute(activity, "//login").buildIntent();
            intentBuildIntent2.putExtra("EXTRA_AV_RECORD_CONFIG", builder.build());
            if (zIsAppHot2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intentBuildIntent2);
                return;
            } else {
                activity.startActivities(new Intent[]{HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getMainActivityIntent(activity), intentBuildIntent2});
                return;
            }
        }
        LJIILLIIL(activity, uri, builder, "push");
    }

    @Override // com.ss.android.ugc.aweme.services.external.legacy.IAVRouterIntentParser
    public final void parserTo(Context context, Uri routeUri, Intent intent) {
        String path;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(routeUri, "routeUri");
        String str = "";
        if (Intrinsics.areEqual(routeUri.getPath(), "/")) {
            path = "";
        } else {
            path = routeUri.getPath();
        }
        String queryParameter = routeUri.getQueryParameter("shoot_way");
        if (queryParameter == null) {
            queryParameter = "";
        }
        String string = routeUri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(routeUri.getHost());
        sb.append(path);
        String strRelease = StringBuilderCache.release(sb);
        String queryParameter2 = routeUri.getQueryParameter("type");
        if (queryParameter2 == null) {
            queryParameter2 = "";
        }
        CreativeMonitorExperiment.LJII("acc_studio_schema_success", new ALambdaS2S4000000_12(queryParameter, string, strRelease, queryParameter2, 0));
        IExternalService.Companion companion = IExternalService.Companion;
        if (IExternalService.Companion.getOrDefault$default(companion, null, 1, null).composerService().getComposerSafeCheckService().needCheck()) {
            IComposerSafeCheckService composerSafeCheckService = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).composerService().getComposerSafeCheckService();
            String string2 = routeUri.toString();
            String queryParameter3 = routeUri.getQueryParameter("shoot_way");
            if (queryParameter3 != null) {
                str = queryParameter3;
            }
            composerSafeCheckService.check(string2, str, new ALambdaS95S1300000_28(routeUri, path, context, intent, 2));
            return;
        }
        LJIIIZ(context, routeUri, path, intent);
    }

    @Override // com.ss.android.ugc.aweme.services.external.legacy.IAVRouterIntentParser
    public final void parserTo(final Context context, final Uri routeUri, final boolean z) {
        final String path;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(routeUri, "routeUri");
        String str = "";
        if (Intrinsics.areEqual(routeUri.getPath(), "/")) {
            path = "";
        } else {
            path = routeUri.getPath();
        }
        String queryParameter = routeUri.getQueryParameter("shoot_way");
        if (queryParameter == null) {
            queryParameter = "";
        }
        String string = routeUri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(routeUri.getHost());
        sb.append(path);
        String strRelease = StringBuilderCache.release(sb);
        String queryParameter2 = routeUri.getQueryParameter("type");
        if (queryParameter2 == null) {
            queryParameter2 = "";
        }
        CreativeMonitorExperiment.LJII("acc_studio_schema_success", new ALambdaS2S4000000_12(queryParameter, string, strRelease, queryParameter2, 0));
        IExternalService.Companion companion = IExternalService.Companion;
        if (IExternalService.Companion.getOrDefault$default(companion, null, 1, null).composerService().getComposerSafeCheckService().needCheck()) {
            IComposerSafeCheckService composerSafeCheckService = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).composerService().getComposerSafeCheckService();
            String string2 = routeUri.toString();
            String queryParameter3 = routeUri.getQueryParameter("shoot_way");
            if (queryParameter3 != null) {
                str = queryParameter3;
            }
            composerSafeCheckService.check(string2, str, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.router.AVRouterIntentParse$parserTo$parserToWithSchemaSafeCheck$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    AVRouterIntentParse.LJIIJ(routeUri, path, context, z);
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        LJIIJ(routeUri, path, context, z);
    }

    public static final void LJIIIZ(Context context, Uri uri, String str, Intent intent) {
        IExternalService.Companion companion = IExternalService.Companion;
        IOldSchemaCheckService oldSchemaCheckService = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).composerService().getOldSchemaCheckService();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(uri.getHost());
        sb.append(str);
        if (oldSchemaCheckService.needCheckSchema(StringBuilderCache.release(sb), uri)) {
            IExternalService.Companion.getOrDefault$default(companion, null, 1, null).composerService().getOldSchemaCheckService().showCheckDialog(context, new ALambdaS302S0300000_28(context, uri, intent, 12));
        } else {
            LIZ.LJIIIIZZ(false, context, intent, uri);
        }
    }

    public static final void LJIIJ(Uri uri, String str, Context context, boolean z) {
        IExternalService.Companion companion = IExternalService.Companion;
        IOldSchemaCheckService oldSchemaCheckService = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).composerService().getOldSchemaCheckService();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(uri.getHost());
        sb.append(str);
        if (oldSchemaCheckService.needCheckSchema(StringBuilderCache.release(sb), uri)) {
            IExternalService.Companion.getOrDefault$default(companion, null, 1, null).composerService().getOldSchemaCheckService().showCheckDialog(context, new ALambdaS87S0210000_28(context, uri, z, 2));
        } else {
            LIZ.LJIIIIZZ(z, context, null, uri);
        }
    }

    public static void LJIILL(final Context context, final Uri uri, final Creation creation, String str) {
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            if (AccountProxyService.userService().isLogin()) {
                CreativeStyleToastFactory.LIZJ(context, context.getString(R.string.__res_0x7f1188ca));
                return;
            }
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("login_title", context.getString(R.string.__res_0x7f1181fe));
            AccountProxyService.showLogin(context, "schema", "schema", c0vss.LIZ);
            return;
        }
        ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).asyncServiceWithActivity(context, str, new IExternalService.ServiceLoadCallback() { // from class: X.0l1d
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
                try {
                    Context context2 = context;
                    if (context2 instanceof Activity) {
                        ((Activity) context2).finish();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ro.AVRouterIntentParse$startRecordActivity$2", "ofai", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
                try {
                    Context context2 = context;
                    if (context2 instanceof Activity) {
                        ((Activity) context2).finish();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ro.AVRouterIntentParse$startRecordActivity$2", "onOK", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:199:0x02c8  */
            /* JADX WARN: Removed duplicated region for block: B:239:0x0358  */
            /* JADX WARN: Removed duplicated region for block: B:244:0x0381  */
            /* JADX WARN: Removed duplicated region for block: B:245:0x0384  */
            /* JADX WARN: Removed duplicated region for block: B:246:0x0387  */
            /* JADX WARN: Removed duplicated region for block: B:247:0x038a  */
            /* JADX WARN: Removed duplicated region for block: B:248:0x038d  */
            /* JADX WARN: Removed duplicated region for block: B:249:0x0390  */
            /* JADX WARN: Removed duplicated region for block: B:257:0x03a7  */
            /* JADX WARN: Removed duplicated region for block: B:275:0x03dd  */
            /* JADX WARN: Removed duplicated region for block: B:278:0x03ea  */
            /* JADX WARN: Removed duplicated region for block: B:386:0x05e1  */
            /* JADX WARN: Removed duplicated region for block: B:391:0x05ef  */
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onLoad(com.ss.android.ugc.aweme.services.AsyncAVService r23, long r24) {
                /*
                    Method dump skipped, instructions count: 1541
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1346140l1d.onLoad(com.ss.android.ugc.aweme.services.AsyncAVService, long):void");
            }
        });
    }

    public static void LJIILLIIL(final Context context, final Uri uri, final RecordConfig.Builder builder, String str) {
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            if (AccountProxyService.userService().isLogin()) {
                CreativeStyleToastFactory.LIZJ(context, context.getString(R.string.__res_0x7f1188ca));
                return;
            }
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("login_title", context.getString(R.string.__res_0x7f1181fe));
            AccountProxyService.showLogin(context, "schema", "schema", c0vss.LIZ);
            return;
        }
        ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).asyncServiceWithActivity(context, str, new IExternalService.ServiceLoadCallback() { // from class: X.0l1a
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
                try {
                    Context context2 = context;
                    if (context2 instanceof Activity) {
                        ((Activity) context2).finish();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ro.AVRouterIntentParse$startRecordActivity$1", "ofai", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
                try {
                    Context context2 = context;
                    if (context2 instanceof Activity) {
                        ((Activity) context2).finish();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ro.AVRouterIntentParse$startRecordActivity$1", "onOK", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                boolean z;
                RecordPresetResource recordPresetResource;
                String effectId;
                Effect effect;
                String queryParameter;
                IComposerService iComposerServiceComposerService;
                String queryParameter2;
                IMovieRecordService iMovieRecordServiceLJIIIIZZ;
                IMovieRecordService iMovieRecordServiceLJIIIIZZ2;
                Integer taskType;
                Intrinsics.checkNotNullParameter(service, "service");
                builder.creationId(UUID.randomUUID().toString());
                final RecordConfig recordConfigBuild = builder.build();
                String queryParameter3 = uri.getQueryParameter("quick_flash_sticker_id");
                if (queryParameter3 != null) {
                    recordConfigBuild.setQuickFlashStickerId(queryParameter3);
                }
                String queryParameter4 = uri.getQueryParameter("quick_flash_text_info");
                if (queryParameter4 != null) {
                    recordConfigBuild.setQuickFlashTextInfo(queryParameter4);
                }
                String queryParameter5 = uri.getQueryParameter("flash_style_type");
                if (queryParameter5 != null) {
                    recordConfigBuild.setFlashStyleType(StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter5));
                }
                String queryParameter6 = uri.getQueryParameter("mv_id");
                if (queryParameter6 != null) {
                    Uri uri2 = uri;
                    Context context2 = context;
                    if (recordConfigBuild != null) {
                        CommerceModel commerceModel = recordConfigBuild.getCommerceModel();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[tryRecordCommerceDataForMv]: originCommerceModel = ");
                        sb.append(commerceModel);
                        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
                        if (commerceModel == null) {
                            if (!TextUtils.equals(recordConfigBuild.getShootway(), "task_platform") && recordConfigBuild.getStarAtlasConfig() == null) {
                                DraftMonitorLog.LIZIZ("[tryRecordCommerceDataForMv]: return");
                            } else {
                                if (TextUtils.equals(recordConfigBuild.getShootway(), "task_platform")) {
                                    AVNationalTask aVNationalTask = C701690RXo.LJ().LIZLLL;
                                    if (aVNationalTask != null) {
                                        CommerceModel commerceModel2 = new CommerceModel(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, new ArrayList(), false, false, null, null, null, null);
                                        Mission mission = new Mission(null, null, null, false, false, true, null);
                                        mission.setId(aVNationalTask.getMissionId());
                                        mission.setName(aVNationalTask.getMissionName());
                                        mission.setType(aVNationalTask.getMissionType());
                                        commerceModel2.setMission(mission);
                                        commerceModel2.setStarAtlasExtra(aVNationalTask.getStarAtlasExtra());
                                        commerceModel2.setTaskId(aVNationalTask.getId());
                                        commerceModel2.setCommerceChallengeWithNationalTask(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).legacyService().isFromCommerceChallengeWithNationalTask());
                                        commerceModel2.setAnchor(C1346890l2q.LIZ(aVNationalTask.getAnchor()));
                                        recordConfigBuild.setCommerceModel(commerceModel2);
                                        if (Intrinsics.areEqual(recordConfigBuild.getShootway(), "task_platform") && (taskType = aVNationalTask.getTaskType()) != null && taskType.intValue() == 5) {
                                            if (recordConfigBuild.getCommerceModel() == null) {
                                                recordConfigBuild.setCommerceModel(new CommerceModel(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, new ArrayList(), false, false, null, null, null, null));
                                            }
                                            CommerceModel commerceModel3 = recordConfigBuild.getCommerceModel();
                                            if (commerceModel3 != null) {
                                                if (commerceModel3.getMission() == null) {
                                                    commerceModel3.setMission(new Mission(null, null, null, false, false, true, null));
                                                }
                                                Mission mission2 = commerceModel3.getMission();
                                                if (mission2 != null) {
                                                    mission2.setExcludeCustomStickerEntrance(true);
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    HashMap<String, String> starAtlasConfig = recordConfigBuild.getStarAtlasConfig();
                                    if (starAtlasConfig != null && !starAtlasConfig.isEmpty()) {
                                        HashMap<String, String> starAtlasConfig2 = recordConfigBuild.getStarAtlasConfig();
                                        Intrinsics.checkNotNull(starAtlasConfig2);
                                        String str2 = starAtlasConfig2.get("star_atlas_object");
                                        if (str2 != null) {
                                            CommerceModel commerceModel4 = new CommerceModel(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, new ArrayList(), false, false, null, null, null, null);
                                            Mission mission3 = new Mission(null, null, null, false, false, true, null);
                                            mission3.setId(starAtlasConfig2.get("mission_id"));
                                            mission3.setType(starAtlasConfig2.get("mission_type"));
                                            commerceModel4.setMission(mission3);
                                            commerceModel4.setOuterStarAtlas(str2);
                                            try {
                                                commerceModel4.setStarAtlasExtra(new JSONObject(str2).optString("star_atlas_extra", ""));
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ro.avr", "trreccom7dfomv", "java/lang/Exception", ProfileManager.VERSION);
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                            }
                                            recordConfigBuild.setCommerceModel(commerceModel4);
                                        }
                                    }
                                }
                                DraftMonitorLog.LIZIZ("[tryRecordCommerceDataForMv]: config.commerceModel = " + recordConfigBuild.getCommerceModel());
                            }
                        }
                    }
                    String queryParameter7 = uri2.getQueryParameter("mv_type");
                    if (Intrinsics.areEqual(queryParameter7, "12")) {
                        service.uiService().recordService().startTemplateChooseMedia(C1280360jJX.LIZIZ(context2), queryParameter6, recordConfigBuild);
                    } else if (Intrinsics.areEqual(queryParameter7, ProfileManager.VERSION)) {
                        IFeedComponentService iFeedComponentServiceLIZ = FeedComponentServiceImpl.LIZ();
                        if (iFeedComponentServiceLIZ != null && (iMovieRecordServiceLJIIIIZZ2 = iFeedComponentServiceLIZ.LJIIIIZZ()) != null) {
                            iMovieRecordServiceLJIIIIZZ2.startRecordMovie(context2, queryParameter6, 1, recordConfigBuild);
                        }
                    } else {
                        IFeedComponentService iFeedComponentServiceLIZ2 = FeedComponentServiceImpl.LIZ();
                        if (iFeedComponentServiceLIZ2 != null && (iMovieRecordServiceLJIIIIZZ = iFeedComponentServiceLIZ2.LJIIIIZZ()) != null) {
                            iMovieRecordServiceLJIIIIZZ.startRecordMovie(context2, queryParameter6, 8, recordConfigBuild);
                        }
                    }
                    if (Intrinsics.areEqual(recordConfigBuild.getShootway(), "feed_card_mv_detail")) {
                        return;
                    }
                    AVRouterIntentParse.LJ(recordConfigBuild);
                    return;
                }
                String effect_id = null;
                if (Intrinsics.areEqual(recordConfigBuild.getShootEnterFrom(), "groot_page")) {
                    String queryParameter8 = uri.getQueryParameter("react_id");
                    if (queryParameter8 != null) {
                        recordConfigBuild.getGrootStickerModel().setReactId(queryParameter8);
                    }
                    String queryParameter9 = uri.getQueryParameter("is_groot_new");
                    if (queryParameter9 != null) {
                        recordConfigBuild.getGrootStickerModel().setGrootNew(StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter9));
                    }
                    String queryParameter10 = uri.getQueryParameter("from_parent_id");
                    if (queryParameter10 != null) {
                        recordConfigBuild.getGrootStickerModel().setFromParentId(queryParameter10);
                    }
                    String queryParameter11 = uri.getQueryParameter("baike_id");
                    if (queryParameter11 != null) {
                        recordConfigBuild.getGrootStickerModel().setBaikeId(queryParameter11);
                    }
                    String queryParameter12 = uri.getQueryParameter("species_name");
                    if (queryParameter12 != null) {
                        recordConfigBuild.getGrootStickerModel().setSpeciesName(queryParameter12);
                    }
                    String queryParameter13 = uri.getQueryParameter("project_id");
                    if (queryParameter13 != null) {
                        recordConfigBuild.getGrootStickerModel().setProjectId(queryParameter13);
                    }
                    String queryParameter14 = uri.getQueryParameter("enter_method");
                    if (queryParameter14 != null) {
                        recordConfigBuild.setEnterMethod(queryParameter14);
                    }
                    String queryParameter15 = uri.getQueryParameter("shoot_previous_page");
                    if (queryParameter15 != null) {
                        recordConfigBuild.setShootPreviousPage(queryParameter15);
                    }
                    String queryParameter16 = uri.getQueryParameter("theme_id");
                    if (queryParameter16 != null) {
                        recordConfigBuild.getGrootStickerModel().setThemeId(queryParameter16);
                    }
                    String queryParameter17 = uri.getQueryParameter("theme_name");
                    if (queryParameter17 != null) {
                        recordConfigBuild.getGrootStickerModel().setThemeName(queryParameter17);
                    }
                }
                if (Intrinsics.areEqual(recordConfigBuild.getShootEnterFrom(), "live_page") && (queryParameter2 = uri.getQueryParameter("staus")) != null) {
                    recordConfigBuild.setStaus(queryParameter2);
                }
                if (Intrinsics.areEqual(recordConfigBuild.getType(), "xigua_video_manager")) {
                    service.uiService().recordService().startXiguaVideoManager(context, recordConfigBuild);
                    recordConfigBuild.getExtraInfo();
                    return;
                }
                if (Intrinsics.areEqual(recordConfigBuild.getType(), "xigua_video")) {
                    service.uiService().recordService().startChooseMediaByXiguaLongVideo(context, recordConfigBuild);
                    return;
                }
                if (Intrinsics.areEqual(recordConfigBuild.getType(), "composer")) {
                    final CameraComposer cameraComposer = recordConfigBuild.getCameraComposer();
                    if (AccountProxyService.userService().isLogin()) {
                        if (cameraComposer != null) {
                            AVRouterIntentParse.LIZLLL(cameraComposer, recordConfigBuild.getBizData());
                            IExternalService orNull = IExternalService.Companion.getOrNull();
                            if (orNull != null && (iComposerServiceComposerService = orNull.composerService()) != null) {
                                Activity mainActivity = ActivityStack.getMainActivity();
                                if (mainActivity == null) {
                                    mainActivity = ViewUtils.getActivity(context);
                                }
                                Intrinsics.checkNotNull(mainActivity);
                                IComposerService.DefaultImpls.startCamera$default(iComposerServiceComposerService, mainActivity, cameraComposer, recordConfigBuild.getEditComposer(), recordConfigBuild.getPublishComposer(), recordConfigBuild.getBizData(), null, null, null, 224, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    Context context3 = context;
                    C0VSS c0vss2 = new C0VSS();
                    c0vss2.LIZ.putString("login_title", context.getString(R.string.__res_0x7f1181fe));
                    AccountProxyService.showLogin(context3, "schema", "schema", c0vss2.LIZ, new AccountProxyService.OnLoginCallback() { // from class: X.0l1b
                        @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                        public final void onResultCancelled(Bundle bundle) {
                        }

                        @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                        public final void onResultOK() {
                            IComposerService iComposerServiceComposerService2;
                            CameraComposer cameraComposer2 = cameraComposer;
                            if (cameraComposer2 != null) {
                                AVRouterIntentParse.LIZLLL(cameraComposer2, recordConfigBuild.getBizData());
                                Activity mainActivity2 = ActivityStack.getMainActivity();
                                if (mainActivity2 != null) {
                                    CameraComposer cameraComposer3 = cameraComposer;
                                    RecordConfig recordConfig = recordConfigBuild;
                                    IExternalService orNull2 = IExternalService.Companion.getOrNull();
                                    if (orNull2 != null && (iComposerServiceComposerService2 = orNull2.composerService()) != null) {
                                        IComposerService.DefaultImpls.startCamera$default(iComposerServiceComposerService2, mainActivity2, cameraComposer3, recordConfig.getEditComposer(), recordConfig.getPublishComposer(), recordConfig.getBizData(), null, null, null, 224, null);
                                    }
                                }
                            }
                        }
                    });
                    return;
                }
                if (Intrinsics.areEqual(recordConfigBuild.getShootway(), "prop_card") && (queryParameter = uri.getQueryParameter("template_type")) != null) {
                    recordConfigBuild.setTemplateType(queryParameter);
                }
                if (!Intrinsics.areEqual(recordConfigBuild.getShootway(), "direct_shoot") && !Intrinsics.areEqual(recordConfigBuild.getShootway(), "task_platform") && !Intrinsics.areEqual(recordConfigBuild.getType(), "duet_video")) {
                    AVRouterIntentParse.LJ(recordConfigBuild);
                }
                if (Intrinsics.areEqual(recordConfigBuild.getType(), "duet_video")) {
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    boolean zLIZIZ = C432050Gq8.LIZIZ(uri);
                    DuetRecordShortcutConfig.Builder builder2 = new DuetRecordShortcutConfig.Builder();
                    builder2.duetFromAwemeId(recordConfigBuild.getAwemeId());
                    builder2.context(C1280360jJX.LIZIZ(context));
                    builder2.enterFrom(recordConfigBuild.getEnterFrom());
                    builder2.enterMethod(recordConfigBuild.getEnterMethod());
                    builder2.creationId(string);
                    builder2.shootWay(recordConfigBuild.getShootway());
                    builder2.stickerId(recordConfigBuild.getSticker());
                    Boolean enableMicOnStart = recordConfigBuild.getEnableMicOnStart();
                    if ((enableMicOnStart == null || !enableMicOnStart.booleanValue()) && !zLIZIZ) {
                        z = false;
                    } else {
                        z = true;
                    }
                    builder2.enableMicOnStart(Boolean.valueOf(z));
                    builder2.challengeId(recordConfigBuild.getChallengeId());
                    builder2.isDuetSing(Boolean.valueOf(zLIZIZ));
                    if (!TextUtils.isEmpty(recordConfigBuild.getActivityMobJsonContent())) {
                        builder2.activityMobContent(recordConfigBuild.getActivityMobJsonContent());
                    }
                    if (!TextUtils.isEmpty(recordConfigBuild.getActivityExtraJsonContent())) {
                        builder2.activityExtraJsonContent(recordConfigBuild.getActivityExtraJsonContent());
                    }
                    Integer activityVideoType = recordConfigBuild.getActivityVideoType();
                    if (activityVideoType != null) {
                        builder2.activityVideoType(activityVideoType.intValue());
                    }
                    if (recordConfigBuild.getCommerceModel() != null) {
                        builder2.commerceModel(GsonProtectorUtils.toJson(new Gson(), recordConfigBuild.getCommerceModel()));
                    }
                    String sticker = recordConfigBuild.getSticker();
                    if ((sticker == null || StringsKt__StringsKt.isBlank(sticker)) && recordConfigBuild.getRecordPresetResource() != null && (recordPresetResource = recordConfigBuild.getRecordPresetResource()) != null && recordPresetResource.containsEffect()) {
                        RecordPresetResource recordPresetResource2 = recordConfigBuild.getRecordPresetResource();
                        if (recordPresetResource2 != null) {
                            effectId = recordPresetResource2.getEffectId();
                        } else {
                            effectId = null;
                        }
                        if (!TextUtils.isEmpty(effectId)) {
                            RecordPresetResource recordPresetResource3 = recordConfigBuild.getRecordPresetResource();
                            Intrinsics.checkNotNull(recordPresetResource3);
                            builder2.stickerId(recordPresetResource3.getEffectId());
                        } else {
                            RecordPresetResource recordPresetResource4 = recordConfigBuild.getRecordPresetResource();
                            if (recordPresetResource4 != null && recordPresetResource4.getEffect() != null) {
                                RecordPresetResource recordPresetResource5 = recordConfigBuild.getRecordPresetResource();
                                if (recordPresetResource5 != null && (effect = recordPresetResource5.getEffect()) != null) {
                                    effect_id = effect.getEffect_id();
                                }
                                if (!TextUtils.isEmpty(effect_id)) {
                                    RecordPresetResource recordPresetResource6 = recordConfigBuild.getRecordPresetResource();
                                    Intrinsics.checkNotNull(recordPresetResource6);
                                    Effect effect2 = recordPresetResource6.getEffect();
                                    Intrinsics.checkNotNull(effect2);
                                    builder2.stickerId(effect2.getEffect_id());
                                }
                            }
                        }
                    }
                    ShareDependServiceImpl.LJJLIIIJ().LIZJ(builder2.build());
                    return;
                }
                service.uiService().recordService().startRecord(context, recordConfigBuild);
            }
        });
    }

    public final void LJIIIIZZ(boolean z, Context context, Intent intent, Uri uri) {
        boolean z2;
        boolean z3;
        String stringExtra;
        BizDataCompat bizDataCompat;
        MainShootBizData mainShootBizData;
        String stringExtra2;
        BizData bizData;
        String className;
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("context=");
        sb.append(context.getClass().getName());
        C1G59.LIZLLL(c530450KkS, "AVRouterIntentParse parserTo", StringBuilderCache.release(sb));
        boolean zIsAppHot = AppMonitor.INSTANCE.isAppHot();
        Intent intentBuildIntent = SmartRouter.buildRoute(context, "aweme://deeplink/handler").buildIntent();
        ComponentName component = null;
        if (intentBuildIntent != null) {
            component = intentBuildIntent.getComponent();
        }
        if (component != null && (className = component.getClassName()) != null && className.equals(context.getClass().getName())) {
            z2 = true;
        } else {
            z2 = false;
        }
        int length = ActivityStack.getStartedActivitys().length;
        if (zIsAppHot || (!z2 && length > 0)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2 && component != null) {
            Activity[] activityStack = ActivityStack.getActivityStack();
            int length2 = activityStack.length - 1;
            if (length2 >= 0) {
                while (true) {
                    int i = length2 - 1;
                    Activity activity = activityStack[length2];
                    if (activity != null && !Intrinsics.areEqual(activity.getClass().getCanonicalName(), component.getClassName()) && !activity.isDestroyed() && !activity.isFinishing()) {
                        context = activity;
                        break;
                    } else if (i < 0) {
                        break;
                    } else {
                        length2 = i;
                    }
                }
            }
        }
        if (EnableComposerMigrationAllSchema.INSTANCE.enable() && LIZ(uri)) {
            Creation creationLJIIL = LJIIL(uri, false);
            if (intent != null && (stringExtra2 = intent.getStringExtra("enter_from")) != null && stringExtra2.length() > 0 && (bizData = creationLJIIL.getBizData()) != null) {
                bizData.setEnterFrom(stringExtra2);
            }
            BizData bizData2 = creationLJIIL.getBizData();
            if ((bizData2 instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData2) != null && (mainShootBizData = bizDataCompat.getMainShootBizData()) != null) {
                mainShootBizData.setPermissionActivityRequired(Boolean.FALSE);
            }
            LIZJ(creationLJIIL);
            if (z3) {
                LJIILL(context, uri, creationLJIIL, "route");
                return;
            }
            Intent intent2 = new Intent();
            int flags = intent2.getFlags();
            C1346190l1i.LIZ(flags, context, intent2);
            intent2.setFlags(flags);
            new Bundle();
            intent2.putExtra("EXTRA_AV_RECORD_CREATION_CONFIG", creationLJIIL);
            intent2.putExtras(intent2.putExtra("enter_record_from_other_platform", true));
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent2);
            return;
        }
        RecordConfig.Builder builder = new RecordConfig.Builder();
        LJIILIIL(context, uri, builder);
        if (intent != null && (stringExtra = intent.getStringExtra("enter_from")) != null && stringExtra.length() > 0) {
            builder.enterFrom(stringExtra);
        }
        builder.permissionActivityRequired(false);
        RecordConfig recordConfigConfig = builder.config();
        ComposerMobUtilKt.LIZLLL(new C542960LBb(recordConfigConfig.getCreationId(), recordConfigConfig.getShootway(), recordConfigConfig.getType()));
        if (z3) {
            LJIILLIIL(context, uri, builder, "route");
            return;
        }
        Intent intent3 = new Intent();
        int flags2 = intent3.getFlags();
        C1346190l1i.LIZ(flags2, context, intent3);
        intent3.setFlags(flags2);
        new Bundle();
        builder.creationId(UUID.randomUUID().toString());
        intent3.putExtra("EXTRA_AV_RECORD_CONFIG", builder.build());
        intent3.putExtras(intent3.putExtra("enter_record_from_other_platform", true));
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent3);
    }
}
